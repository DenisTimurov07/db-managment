package ru.deba.dbmanagment.service.impl;

import org.springframework.stereotype.Service;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.exceptions.DatabaseConnectionException;
import ru.deba.dbmanagment.exceptions.SessionExpiredException;
import ru.deba.dbmanagment.metadao.TablesDao;
import ru.deba.dbmanagment.metadao.impl.TablesDaoImpl;
import ru.deba.dbmanagment.service.TableService;

import java.util.List;

@Service
public class TablesServiceImpl implements TableService {
    private TablesDao tablesDaoImpl;

    public TablesServiceImpl(TablesDao tablesDaoImpl) {
        this.tablesDaoImpl = tablesDaoImpl;
    }

    @Override
    public List<String> getTables(EntryDto entryDto, String schemaName){
        dtoCheck(entryDto);
        return tablesDaoImpl.getTables(entryDto, schemaName);
    }

    @Override
    public List<String> getSchemas(EntryDto entryDto){
        dtoCheck(entryDto);
        return tablesDaoImpl.getSchemas(entryDto);
    }

    private void dtoCheck(EntryDto entryDto) {
        if (entryDto == null){
            throw new SessionExpiredException("Сессия истекла");
        }
        if (entryDto.url() == null || entryDto.url().isBlank()){
            throw new DatabaseConnectionException("Неверный адрес, логин или пароль");
        }
        if (entryDto.username() == null || entryDto.username().isBlank()){
            throw new DatabaseConnectionException("Неверный адрес, логин или пароль");
        }
        if (entryDto.password() == null || entryDto.password().isBlank()){
            throw new DatabaseConnectionException("Неверный адрес, логин или пароль");
        }
    }
}
