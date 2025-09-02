package com.example.demo.config;

import com.azure.core.credential.AccessToken;
import com.azure.core.credential.TokenRequestContext;
import com.azure.identity.DefaultAzureCredentialBuilder;
import org.postgresql.ds.PGSimpleDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class PasswordlessDataSourceConfig {

    @Bean
    public DataSource passwordlessDataSource() {
        try {
            TokenRequestContext trc = new TokenRequestContext()
                    .addScopes("https://ossrdbms-aad.database.windows.net/.default");

            AccessToken token = new DefaultAzureCredentialBuilder()
                    .build()
                    .getToken(trc)
                    .block();

            PGSimpleDataSource ds = new PGSimpleDataSource();
            ds.setServerNames(new String[]{"xxxxxx"});
            ds.setPortNumbers(new int[]{5432});
            ds.setDatabaseName("xxxxx");
            ds.setUser("xxxxxx"); // Replace with actual AAD user
            ds.setPassword(token.getToken());
            ds.setSslMode("require");

            return ds;
        } catch (Exception ex) {
            throw new RuntimeException("Failed to create passwordless datasource", ex);
        }
    }
}
