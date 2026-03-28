package com.example.repository;

import java.sql.Connection;
import java.sql.SQLException;

public interface StudentRepository {
    Connection connection() throws SQLException;
}
