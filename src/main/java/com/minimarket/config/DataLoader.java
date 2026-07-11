package com.minimarket.config;

import com.minimarket.entity.*;
import com.minimarket.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Carga datos de prueba al iniciar la aplicacion para que los endpoints
 * devuelvan informacion real (con sus enlaces HATEOAS) al probarlos en
 * Swagger UI o Postman. Solo se ejecuta si la base de datos esta vacia.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(RolRepository rolRepo,
                               UsuarioRepository usuarioRepo,
                               CategoriaRepository categoriaRepo,
                               ProductoRepository productoRepo,
                               InventarioRepository inventarioRepo,
                               CarritoRepository carritoRepo,
                               VentaRepository ventaRepo,
                               DetalleVentaRepository detalleVentaRepo,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepo.count() > 0) {
                return; // Datos ya sembrados
            }

            // ----- Roles -----
            Rol rolAdmin = rolRepo.save(new Rol("ADMIN"));
            Rol rolUser = rolRepo.save(new Rol("USER"));

            // ----- Usuarios (contrasena cifrada con BCrypt) -----
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRoles(new HashSet<>(Set.of(rolAdmin, rolUser)));
            usuarioRepo.save(admin);

            Usuario cliente = new Usuario();
            cliente.setUsername("cliente");
            cliente.setPassword(passwordEncoder.encode("cliente123"));
            cliente.setRoles(new HashSet<>(Set.of(rolUser)));
            usuarioRepo.save(cliente);

            // ----- Categorias -----
            Categoria bebidas = new Categoria();
            bebidas.setNombre("Bebidas");
            categoriaRepo.save(bebidas);

            Categoria abarrotes = new Categoria();
            abarrotes.setNombre("Abarrotes");
            categoriaRepo.save(abarrotes);

            // ----- Productos -----
            Producto cocaCola = new Producto();
            cocaCola.setNombre("Coca-Cola 1.5L");
            cocaCola.setPrecio(1490.0);
            cocaCola.setStock(50);
            cocaCola.setCategoria(bebidas);
            productoRepo.save(cocaCola);

            Producto arroz = new Producto();
            arroz.setNombre("Arroz Grado 1 - 1kg");
            arroz.setPrecio(1290.0);
            arroz.setStock(120);
            arroz.setCategoria(abarrotes);
            productoRepo.save(arroz);

            // ----- Movimiento de inventario -----
            Inventario movimiento = new Inventario();
            movimiento.setProducto(cocaCola);
            movimiento.setCantidad(50);
            movimiento.setTipoMovimiento("Entrada");
            movimiento.setFechaMovimiento(new Date());
            inventarioRepo.save(movimiento);

            // ----- Carrito -----
            Carrito carrito = new Carrito();
            carrito.setUsuario(cliente);
            carrito.setProducto(cocaCola);
            carrito.setCantidad(2);
            carritoRepo.save(carrito);

            // ----- Venta + Detalle de venta -----
            Venta venta = new Venta();
            venta.setUsuario(cliente);
            venta.setFecha(new Date());
            ventaRepo.save(venta);

            DetalleVenta detalle = new DetalleVenta();
            detalle.setVenta(venta);
            detalle.setProducto(cocaCola);
            detalle.setCantidad(2);
            detalle.setPrecio(1490.0);
            detalleVentaRepo.save(detalle);
        };
    }
}
