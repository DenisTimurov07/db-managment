package ru.deba.dbmanagment.metadao;

import ru.deba.dbmanagment.dto.EntryDto;

import java.util.List;
import java.util.Map;

public interface RowsDao {
    List<Map<String, Object>> getData(EntryDto entryDto, String tableName, String schemaName);
}
