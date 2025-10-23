package io.github.diegosousa.libraryapi.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class databaseConfiguration {

    @Value("${spring.datasource.url}")
    private String url;
    @Value("${spring.datasource.username}")
    private String username;
    @Value("${spring.datasource.password}")
    private String password;
    @Value("${spring.datasource.driver-class-name}")
    private String driver;

    // Esse Driver não é recomendado para se usar em produção, pois pode acabar quebrando, pois ele não faz pool de conexões.
    // Resolve problemas rápidos
//    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        ds.setDriverClassName(driver);
        return ds;
    }

    // É possível encontrar a configuração do Hikari no GitHub, basta fazer uma pesquisa no google
    @Bean
    public DataSource hikariDataSource() {
        // Configuração
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driver);

        config.setMaximumPoolSize(10); // Maximo de conexões liberadas.
        config.setMinimumIdle(1); // Tamanho inicial do pool.
        config.setPoolName("library-db-pool"); // Nome do pool (Opcional)
        config.setMaxLifetime(600000); // 600 mil ms - Tempo máximo de conexão.
        config.setConnectionTimeout(100000); // Tempo máximo para estabelecer uma conexão.
        config.setConnectionTestQuery("select 1"); // Query para teste de conexão.

        // Criação do banco de dados que recebe a configuração feita anteriormente.
        return new HikariDataSource(config);
    }
}
