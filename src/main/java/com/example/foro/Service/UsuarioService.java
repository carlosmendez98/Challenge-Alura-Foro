package com.example.foro.Service;


import com.example.foro.Model.Dto.UsuarioDto;
import com.example.foro.Model.Usuario;
import com.example.foro.Repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;

        this.passwordEncoder = passwordEncoder;
    }

    public void RegistrarUsuario(UsuarioDto usuarioDto){
        Usuario usuario = new Usuario(usuarioDto.email(), passwordEncoder.encode(usuarioDto.password()));
        this.usuarioRepository.save(usuario);
    }



}
