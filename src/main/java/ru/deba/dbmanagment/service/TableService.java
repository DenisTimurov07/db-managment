package ru.deba.dbmanagment.service;

import ru.deba.dbmanagment.dto.EntryDto;

import java.util.List;

public interface TableService {
    List<String> getTables(EntryDto entryDto, String schemaName);
    List<String> getSchemas(EntryDto entryDto);
}
