package com.example.foro.Controller;


import com.example.foro.Model.Dto.ForoDto;
import com.example.foro.Service.ForoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foroapi")
public class ForoController {


    private final ForoService foroService;

    public ForoController (ForoService foroService){
        this.foroService = foroService;

    }


    @GetMapping()
    public List<ForoDto> listadoForo(){
        return  this.foroService.listaForo();
    }

    @PutMapping()
    public ResponseEntity<?> registrarForo(@RequestBody ForoDto foroDto){
        this.foroService.crearForo(foroDto);
        return  ResponseEntity.ok().body("Foro Creado con exito " );
    }




}
