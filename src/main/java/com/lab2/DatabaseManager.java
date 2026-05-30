package com.lab2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private Connection connection;
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/lab_db";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "asdf";

    public void connect() {
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Подключение к PostgreSQL установлено.");
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к БД: " + e.getMessage());
            System.exit(1);
        }
    }

    public void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Подключение закрыто.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    public void createAllTables() {
        String[] sqls = {
                "CREATE TABLE IF NOT EXISTS stringbuffer_ops (" +
                        "id SERIAL PRIMARY KEY, operation_type VARCHAR(50), " +
                        "input_data TEXT, result TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS matrices (" +
                        "id SERIAL PRIMARY KEY, matrix_name VARCHAR(50), " +
                        "matrix_data TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS arrays_1d (" +
                        "id SERIAL PRIMARY KEY, array_name VARCHAR(50), " +
                        "array_data TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS workers (" +
                        "id SERIAL PRIMARY KEY, name VARCHAR(100), age INTEGER, " +
                        "salary DOUBLE PRECISION, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
        };
        try (Statement stmt = connection.createStatement()) {
            for (String sql : sqls) stmt.execute(sql);
            System.out.println("Таблицы созданы.");
        } catch (SQLException e) {
            System.err.println("Ошибка создания таблиц: " + e.getMessage());
        }
    }

    public void saveStringBufferOp(String operationType, String inputData, String result) {
        String sql = "INSERT INTO stringbuffer_ops (operation_type, input_data, result) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, operationType);
            ps.setString(2, inputData);
            ps.setString(3, result);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void saveMatrix(String matrixName, String matrixData) {
        String sql = "INSERT INTO matrices (matrix_name, matrix_data) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, matrixName);
            ps.setString(2, matrixData);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void saveArray(String arrayName, String arrayData) {
        String sql = "INSERT INTO arrays_1d (array_name, array_data) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, arrayName);
            ps.setString(2, arrayData);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void saveWorker(String name, int age, double salary) {
        String sql = "INSERT INTO workers (name, age, salary) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setDouble(3, salary);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public List<String> getAllTables() {
        List<String> tables = new ArrayList<>();
        String sql = "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) tables.add(rs.getString("table_name"));
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        return tables;
    }

    public ResultSet getTableData(String tableName) {
        try {
            return connection.createStatement().executeQuery("SELECT * FROM " + tableName + " ORDER BY id");
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
            return null;
        }
    }
}