package com.almacen.security;

import com.almacen.entity.Usuario;
import com.almacen.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Component
@ConditionalOnProperty(name = "app.auth.password-migration.enabled", havingValue = "true")
public class PasswordMigrationRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(PasswordMigrationRunner.class);
    private static final Pattern BCRYPT_HASH =
        Pattern.compile("^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$");

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public PasswordMigrationRunner(
            UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        List<Usuario> usuarios = usuarioRepository.findAll();
        int migrated = 0;
        for (Usuario usuario : usuarios) {
            if (usuario.getPclave() != null
                    && !BCRYPT_HASH.matcher(usuario.getPclave()).matches()) {
                usuario.setPclave(passwordEncoder.encode(usuario.getPclave()));
                migrated++;
            }
        }
        usuarioRepository.saveAll(usuarios);
        logger.info("Migracion de contrasenas completada; cuentas actualizadas: {}", migrated);
    }
}
