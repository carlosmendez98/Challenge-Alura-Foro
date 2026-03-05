package com.example.foro.Service;


import com.example.foro.Model.Dto.ForoDto;
import com.example.foro.Model.Foro;
import com.example.foro.Repository.ForoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ForoService {

  private  final ForoRepository foroRepository;

    public ForoService(ForoRepository foroRepository){
        this.foroRepository = foroRepository;
    }

    public void crearForo(ForoDto foroDto) {
     Foro foro = new Foro(foroDto.title(),foroDto.message());
     foro.setFechaCreacion(LocalDate.now());
      this.foroRepository.save(foro);


    }

    public List<ForoDto> listaForo(){
        List<ForoDto> listadoForo;
        return  listadoForo = this.foroRepository.findAll().stream()
                .map(e -> new ForoDto(e.getId(), e.getTitle(), e.getMessage() , e.getFechaCreacion()) )
                .toList();

    }


}
