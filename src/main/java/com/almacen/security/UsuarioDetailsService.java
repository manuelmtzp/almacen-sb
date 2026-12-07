package com.almacen.security;

import com.almacen.entity.Usuario;
import com.almacen.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        List<Usuario> usuarios = usuarioRepository.findAllByUsername(username);
        if (usuarios.size() != 1) {
            throw new UsernameNotFoundException("Credenciales invalidas.");
        }

        Usuario usuario = usuarios.get(0);
        if (!Boolean.TRUE.equals(usuario.getActivo()) || usuario.getFechaBaja() != null) {
            throw new UsernameNotFoundException("Credenciales invalidas.");
        }
        return new UsuarioPrincipal(usuario);
    }
}
