package ru.deba.dbmanagment.metadao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.deba.dbmanagment.data.DbManager;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.exceptions.QueryExecutionException;
import ru.deba.dbmanagment.exceptions.ResourceNotFoundException;
import ru.deba.dbmanagment.metadao.RowsDao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class RowsDaoImpl implements RowsDao {
    private DbManager dbManager;

    @Autowired
    public RowsDaoImpl(DbManager dbManager) {
        this.dbManager = dbManager;
    }

    @Override
    public List<Map<String, Object>> getData(EntryDto entryDto, String tableName, String schemaName){
        try(
                var conn = dbManager.open(entryDto)
        ) {

            var metaDataTable = conn.getMetaData();
            var tables = metaDataTable.getTables(null, schemaName, null, new String[]{"TABLE"});
            boolean isHasTable = false;

            while(tables.next()){
                String table = tables.getString("TABLE_NAME");

                if(table.equals(tableName)) {
                    isHasTable = true;
                    break;
                }
            }
            if(!isHasTable){
                throw new ResourceNotFoundException("Такой таблицы не существует");
            }

            var stmt = conn.prepareStatement("select * from \"" + schemaName + "\".\"" + tableName + "\" limit 100");
            var data = stmt.executeQuery();
            var metaData = data.getMetaData();
            List<Map<String, Object>> rows = new ArrayList<>();

            while(data.next()){
                LinkedHashMap<String, Object> row = new LinkedHashMap<>();
                for (int i = 1; i <= metaData.getColumnCount(); i++) {
                    row.put(metaData.getColumnLabel(i), data.getObject(i));
                }
                rows.add(row);
            }

            tables.close();
            data.close();
            stmt.close();

            return rows;

        } catch (SQLException e) {
            throw new QueryExecutionException("При выполнении запроса произошла ошибка", e);
        }

    }
}
