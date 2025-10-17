package py.una.pol.sd.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import py.una.pol.sd.model.*;
import py.una.pol.sd.repository.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ECommerceService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final PedidoRepository pedidoRepository;
    private final PedidoItemRepository pedidoItemRepository;

    public ECommerceService(CategoriaRepository categoriaRepository,
                            ProductoRepository productoRepository,
                            PedidoRepository pedidoRepository,
                            PedidoItemRepository pedidoItemRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
        this.pedidoRepository = pedidoRepository;
        this.pedidoItemRepository = pedidoItemRepository;
    }

    public List<Categoria> obtenerCategorias() {
        return categoriaRepository.findAll();
    }

    public List<Producto> obtenerProductosEnOferta() {
        return productoRepository.findByOfertaTrue();
    }

    public List<Producto> buscarProducto(String query) {
        return productoRepository.findByNombreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(query, query);
    }

    public Integer consultarStock(String sku) {
        Producto p = productoRepository.findBySku(sku);
        return p == null ? null : p.getStock();
    }

    public Producto obtenerPorSku(String sku) { return productoRepository.findBySku(sku); }

    public Producto guardarProducto(Producto p) { return productoRepository.save(p); }

    
    public Pedido crearPedido(Pedido pedido) {
        
        pedido.recalculateTotal();
        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> obtenerPedido(Long id) {
        return pedidoRepository.findById(id);
    }

    public void eliminarItem(Long pedidoId, Long itemId) {
        Pedido pedido = pedidoRepository.findById(pedidoId).orElse(null);
        if (pedido == null) return;
        PedidoItem item = pedidoItemRepository.findById(itemId).orElse(null);
        if (item == null) return;
        if ("ENVIADO".equalsIgnoreCase(pedido.getEstado())) return;
        pedido.removeItem(item);
        pedidoItemRepository.delete(item);
        pedidoRepository.save(pedido);
    }

    public void actualizarCantidadCarrito(String usuarioId, String sku, Integer cantidad) {
        Producto p = productoRepository.findBySku(sku);
        if (p != null) {
            p.setStock(cantidad);
            productoRepository.save(p);
        }
    }

    public BigDecimal calcularCostoEnvio(String cp, Double peso) {
        double base = 20000.0;
        double costo = base + peso * 1500.0;
        if (cp != null && cp.length() > 0) {
            try {
                int last = Integer.parseInt(cp.substring(cp.length()-1));
                costo += (last % 2 == 0) ? 500.0 : 0.0;
            } catch (Exception e) {}
        }
        return BigDecimal.valueOf(costo);
    }
}