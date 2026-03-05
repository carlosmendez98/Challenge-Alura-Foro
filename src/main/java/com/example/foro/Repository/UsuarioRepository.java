package com.example.foro.Repository;


import com.example.foro.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository  extends JpaRepository<Usuario, Integer> {


    Usuario findByEmail(String username);
}
