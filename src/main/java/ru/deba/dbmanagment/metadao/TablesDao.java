package ru.deba.dbmanagment.metadao;

import ru.deba.dbmanagment.dto.EntryDto;

import java.util.List;

public interface TablesDao {
    public List<String> getTables(EntryDto entryDto, String schemaName);
    public List<String> getSchemas(EntryDto entryDto);
}
