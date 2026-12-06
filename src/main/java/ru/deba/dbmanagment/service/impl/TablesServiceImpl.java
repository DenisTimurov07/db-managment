package ru.deba.dbmanagment.service.impl;

import org.springframework.stereotype.Service;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.metadao.impl.TablesDaoImpl;
import ru.deba.dbmanagment.service.TableService;

import java.util.List;

@Service
public class TablesServiceImpl implements TableService {
    private TablesDaoImpl tablesDaoImpl;

    public TablesServiceImpl(TablesDaoImpl tablesDaoImpl) {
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
            throw new IllegalArgumentException("Сессия истекла");
        }
        if (entryDto.url() == null || entryDto.url().isBlank()){
            throw new IllegalArgumentException("Адрес не может быть пустым");
        }
        if (entryDto.username() == null || entryDto.username().isBlank()){
            throw new IllegalArgumentException("Логин не может быть пустым");
        }
        if (entryDto.password() == null || entryDto.password().isBlank()){
            throw new IllegalArgumentException("Пароль не может быть пустым");
        }
    }
}
