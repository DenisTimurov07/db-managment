package ru.deba.dbmanagment.service.impl;

import org.springframework.stereotype.Service;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.metadao.impl.RowsDaoImpl;
import ru.deba.dbmanagment.service.RowsService;

import java.util.List;
import java.util.Map;

@Service
public class RowsServiceImpl implements RowsService {

    private final RowsDaoImpl rowsDaoImpl;

    public RowsServiceImpl(RowsDaoImpl rowsDaoImpl) {
        this.rowsDaoImpl = rowsDaoImpl;
    }

    @Override
    public List<Map<String, Object>> getData(EntryDto entryDto, String tableName, String schemaName){
        if (entryDto == null){
            throw new IllegalArgumentException("Сессия истекла");
        }
        if(tableName == null || tableName.isBlank()){
            throw new IllegalArgumentException("Имя таблицы не должно быть пустым");
        }

        return rowsDaoImpl.getData(entryDto, tableName, schemaName);
    }
}
