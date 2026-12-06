package ru.deba.dbmanagment.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.deba.dbmanagment.data.DbManager;
import ru.deba.dbmanagment.dto.EntryDto;

import java.sql.SQLException;

@RestController
@RequestMapping("/dbmanagment")
public class ConnectionController {

    private final DbManager dbManager;

    public ConnectionController(DbManager dbManager) {
        this.dbManager = dbManager;
    }

    @PostMapping("/connect")
    public ResponseEntity<Void> getConnection(@RequestBody EntryDto entryDto , HttpSession session){
        try (var connection = dbManager.open(entryDto)){
            if(connection.isValid(2)){
                session.setAttribute("credentials", entryDto);
                return ResponseEntity.accepted().build();
            }
        }catch (IllegalArgumentException | SQLException e){
            System.err.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/disconnect")
    public ResponseEntity<Void> disconnect(HttpSession session){
        try {
            session.invalidate();
            return ResponseEntity.status(HttpStatus.OK).build();
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

}
