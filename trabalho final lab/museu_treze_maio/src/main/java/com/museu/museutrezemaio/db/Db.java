package com.museu.museutrezemaio.db;


import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Db {

    public static Connection getConnection() throws SQLException {
        Properties props = carregarPropriedades();
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }

    private static Properties carregarPropriedades() throws SQLException {
        Properties props = new Properties();
        try (FileInputStream fs = new FileInputStream("db.properties")) {
            props.load(fs);
            return props;
        } catch (IOException e) {
            throw new SQLException("Arquivo 'db.properties' nao encontrado na raiz do projeto.", e);
        }
    }
}
