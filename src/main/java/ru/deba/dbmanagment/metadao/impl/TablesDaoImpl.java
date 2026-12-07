package ru.deba.dbmanagment.metadao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.deba.dbmanagment.data.DbManager;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.exceptions.QueryExecutionException;
import ru.deba.dbmanagment.metadao.TablesDao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TablesDaoImpl implements TablesDao {
    private DbManager dbManager;

    @Autowired
    public TablesDaoImpl(DbManager dbManager) {
        this.dbManager = dbManager;
    }

    @Override
    public List<String> getTables(EntryDto entryDto, String schemaName){
        List<String> tablesList = new ArrayList<>();
        try(var connection = dbManager.open(entryDto)) {
            var metaData = connection.getMetaData();
            var tables = metaData.getTables(null, schemaName, null, new String[]{"TABLE"});

            while (tables.next()){
                String tableName = tables.getString("TABLE_NAME");
                tablesList.add(tableName);
            }
            return tablesList;

        } catch (SQLException e) {
            throw new QueryExecutionException("Таблицы не найдены", e);
        }

    }

    @Override
    public List<String> getSchemas(EntryDto entryDto){
        List<String> schemasList = new ArrayList<>();
        try(var connection = dbManager.open(entryDto)) {
            var metaData = connection.getMetaData();
            var schemas = metaData.getSchemas();

            while (schemas.next()){
                String schemaName = schemas.getString("TABLE_SCHEM");
                if(schemaName.equals("information_schema") || schemaName.startsWith("pg_")) continue;
                schemasList.add(schemaName);
            }
            return schemasList;

        } catch (SQLException e) {
            throw new QueryExecutionException("Схемы не найдены", e);
        }
    }
}
