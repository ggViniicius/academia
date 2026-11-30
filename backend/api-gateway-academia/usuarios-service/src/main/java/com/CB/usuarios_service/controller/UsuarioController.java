package com.CB.usuarios_service.controller;

import com.CB.usuarios_service.dto.UsuarioDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping
    public String teste() {
        return "USARIO SERVICE OK";
    }

    @GetMapping("/{id}")
    public EntityModel<UsuarioDTO> buscarUsuario(@PathVariable Long id) {

        UsuarioDTO usuario = new UsuarioDTO();
        usuario.id = id;
        usuario.nome = "Vinicius";
        usuario.status = (id % 2 == 0) ? "ATIVO" : "BLOQUEADO";


        return EntityModel.of(usuario,
                linkTo(methodOn(UsuarioController.class).buscarUsuario(id)).withSelfRel(),
                Link.of("http://localhost:8082/pagamentos/" + id).withRel("pagamentos")
        );
    }
}