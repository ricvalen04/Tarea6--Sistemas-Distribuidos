package py.una.pol.sd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import py.una.pol.sd.model.*;
import py.una.pol.sd.service.ECommerceService;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shop")
public class ECommerceController {

    private final ECommerceService service;

    public ECommerceController(ECommerceService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        Map<String,String> m = new HashMap<>();
        m.put("status","Servicio operativo");
        return ResponseEntity.ok(m);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Categoria>> categories() {
        return ResponseEntity.ok(service.obtenerCategorias());
    }

    @GetMapping("/products/offers")
    public ResponseEntity<List<Producto>> productsOffers() {
        return ResponseEntity.ok(service.obtenerProductosEnOferta());
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Producto>> search(@RequestParam String query) {
        return ResponseEntity.ok(service.buscarProducto(query));
    }

    @GetMapping("/products/stock")
    public ResponseEntity<?> stock(@RequestParam String sku) {
        Integer s = service.consultarStock(sku);
        if (s == null) return ResponseEntity.notFound().build();
        Map<String,Object> res = new HashMap<>();
        res.put("sku", sku);
        res.put("stock", s);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/shipping")
    public ResponseEntity<?> shipping(@RequestParam String cp, @RequestParam Double peso) {
        BigDecimal costo = service.calcularCostoEnvio(cp, peso);
        Map<String,Object> res = new HashMap<>();
        res.put("costo", costo);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@RequestBody Pedido pedido) {
        Pedido p = service.crearPedido(pedido);
        return ResponseEntity.ok(p);
    }

    @PutMapping("/cart/update")
    public ResponseEntity<?> updateCart(@RequestParam String usuarioId, @RequestParam String sku, @RequestParam Integer cantidad) {
        service.actualizarCantidadCarrito(usuarioId, sku, cantidad);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/orders/{orderId}/items/{itemId}")
    public ResponseEntity<?> deleteOrderItem(@PathVariable Long orderId, @PathVariable Long itemId) {
        service.eliminarItem(orderId, itemId);
        return ResponseEntity.ok().build();
    }
}