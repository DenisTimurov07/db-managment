package ru.deba.dbmanagment.data;

import org.springframework.stereotype.Component;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.exceptions.DatabaseConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DbManager {

    public DbManager() {
    }

    public Connection open(EntryDto entryDto){
        try {
            return DriverManager.getConnection(entryDto.url(), entryDto.username(), entryDto.password());
        }catch (SQLException e){
            throw new DatabaseConnectionException("Ошибка подключения", e);
        }
    }
}
