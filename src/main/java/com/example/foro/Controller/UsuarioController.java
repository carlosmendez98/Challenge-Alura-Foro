package com.example.foro.Controller;


import com.example.foro.Model.Dto.UsuarioDto;
import com.example.foro.Security.TokenService;
import com.example.foro.Service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public UsuarioController(UsuarioService usuarioService, AuthenticationManager authenticationManager, TokenService tokenService) {
        this.usuarioService = usuarioService;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/registrar")
    public ResponseEntity<?> guardarUsuario(@RequestBody UsuarioDto usuarioDto) {

        this.usuarioService.RegistrarUsuario(usuarioDto);
        var usernameToken = new UsernamePasswordAuthenticationToken(usuarioDto.email(), usuarioDto.password());

        var authentication =
                authenticationManager.authenticate(usernameToken);




        return ResponseEntity.ok("Usuario Registrado con exito ");
    }

    @PostMapping("/login")
    public ResponseEntity<?> iniciarSesion(@RequestBody UsuarioDto usuarioDto){
        var usernameToken = new UsernamePasswordAuthenticationToken(usuarioDto.email(), usuarioDto.password());
        var authentication =
                authenticationManager.authenticate(usernameToken);

        var  usuarioAutenticado = (UserDetails) authentication.getPrincipal()  ;
   var token = tokenService.crearToken(usuarioAutenticado.getUsername());
        return ResponseEntity.ok(token);


    }


}
