package com.example.Sistema_Libreria.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // 1. Mostrar la pantalla de Login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // Buscará login.html
    }

    // 2. Procesar el usuario y contraseña
    @PostMapping("/iniciarSesion")
    public String iniciarSesion(@RequestParam String usuario, 
                                @RequestParam String password, 
                                HttpSession session, 
                                Model model) {
        
        // Validación manual (simple)
        if ("admin".equals(usuario) && "admin123".equals(password)) {
            // Si es correcto, guardamos al usuario en la "Sesión" (memoria temporal)
            session.setAttribute("usuarioLogueado", usuario);
            return "redirect:/inventario"; // Lo mandamos al sistema
        } else {
            // Si falla, volvemos al login con un error
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }
    }

    // 3. Cerrar Sesión (Logout)
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate(); // Borramos la memoria
        return "redirect:/"; // Lo mandamos a la tienda pública
    }
}