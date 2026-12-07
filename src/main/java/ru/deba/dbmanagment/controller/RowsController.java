package ru.deba.dbmanagment.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.service.impl.RowsServiceImpl;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dbmanagment")
public class RowsController {

    private final RowsServiceImpl rowsServiceImpl;

    public RowsController(RowsServiceImpl rowsServiceImpl) {
        this.rowsServiceImpl = rowsServiceImpl;
    }

    @GetMapping("/tables/{tableName}")
    public ResponseEntity<List<Map<String, Object>>> getData
            (
            @PathVariable("tableName") String tableName,
            @RequestParam(defaultValue = "public") String schema,
            HttpSession session
            ) {

        var entryDto = (EntryDto) session.getAttribute("credentials");
        return ResponseEntity.ok(rowsServiceImpl.getData(entryDto, tableName, schema));
    }
}
