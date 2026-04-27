package ort.edu.pnt.service;

import org.springframework.stereotype.Service;
import ort.edu.pnt.body.UsuarioBody;
import ort.edu.pnt.model.Usuario;
import ort.edu.pnt.repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> getAllUsuarios() {
        return repository.findAll();
    }
    public Usuario crearUsuario(UsuarioBody user) {
        repository.findByEmail(user.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("El usuario ya existe");
                });

        Usuario nuevo = Usuario.builder()
                .nombreCompleto(user.getNombreCompleto())
                .email(user.getEmail())
                .clave(user.getClave())
                .build();

        return repository.save(nuevo);
    }
    public Usuario modificarUsuario(UsuarioBody user) {
        Usuario usuario = repository.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombreCompleto(user.getNombreCompleto());
        usuario.setEmail(user.getEmail());
        usuario.setClave(user.getClave());

        return repository.save(usuario);
    }

    public Usuario modificarParteUsuario(String nombre, String email) {
        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombreCompleto(nombre);
        return repository.save(usuario);
    }

    /**
     *
     * @param email
     * @return
     */
    public boolean borrarUsuario(String email) {
        Optional<Usuario> usuario = repository.findByEmail(email);

        if (usuario.isPresent()) {
            repository.delete(usuario.get());
            return true;
        }

        return false;
    }

    public boolean validar(String email, String clave) {
        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Simulación de usuario válido
      //  return email.equals("admin@mail.com") && clave.equals("1234");
        return email.equals(usuario.getEmail()) && clave.equals(usuario.getClave());
    }

}
