package ru.deba.dbmanagment.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.deba.dbmanagment.dto.EntryDto;
import ru.deba.dbmanagment.service.impl.TablesServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/dbmanagment")
public class MetadataController {

    private final TablesServiceImpl tablesServiceImpl;

    public MetadataController(TablesServiceImpl tablesServiceImpl) {
        this.tablesServiceImpl = tablesServiceImpl;
    }

    @GetMapping("/tables")
    public ResponseEntity<List<String>> getTables(HttpSession session, @RequestParam(defaultValue = "public") String schema){
        EntryDto entryDto = (EntryDto) session.getAttribute("credentials");
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(tablesServiceImpl.getTables(entryDto, schema));
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/schemas")
    public ResponseEntity<List<String>> getSchemas(HttpSession session){
        EntryDto entryDto = (EntryDto) session.getAttribute("credentials");
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(tablesServiceImpl.getSchemas(entryDto));
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
