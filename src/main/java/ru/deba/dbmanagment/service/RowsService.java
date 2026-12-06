package ru.deba.dbmanagment.service;

import ru.deba.dbmanagment.dto.EntryDto;

import java.util.List;
import java.util.Map;

public interface RowsService {
    List<Map<String, Object>> getData(EntryDto entryDto, String tableName, String schemaName);
}
