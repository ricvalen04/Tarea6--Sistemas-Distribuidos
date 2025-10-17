package py.una.pol.sd.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clienteNombre;
    private BigDecimal total;
    private String estado; 
    private LocalDateTime creado = LocalDateTime.now();

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pedido", orphanRemoval = true)
    private List<PedidoItem> items = new ArrayList<>();

    protected Pedido() {}

    public Pedido(String clienteNombre, String estado) {
        this.clienteNombre = clienteNombre;
        this.estado = estado;
        this.total = BigDecimal.ZERO;
    }

    public Long getId() { return id; }
    public String getClienteNombre() { return clienteNombre; }
    public BigDecimal getTotal() { return total; }
    public String getEstado() { return estado; }
    public LocalDateTime getCreado() { return creado; }
    public List<PedidoItem> getItems() { return items; }

    public void addItem(PedidoItem item) {
        items.add(item);
        item.setPedido(this);
        recalculateTotal();
    }

    public void removeItem(PedidoItem item) {
        items.remove(item);
        recalculateTotal();
    }

    public void recalculateTotal() {
        total = items.stream()
                .map(i -> i.getPrecioUnitario().multiply(java.math.BigDecimal.valueOf(i.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void setEstado(String estado) { this.estado = estado; }
}