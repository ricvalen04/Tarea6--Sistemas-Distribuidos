package py.una.pol.sd.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class PedidoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;
    private String nombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    @ManyToOne
    @JoinColumn(name="pedido_id")
    private Pedido pedido;

    protected PedidoItem() {}

    public PedidoItem(String sku, String nombre, Integer cantidad, BigDecimal precioUnitario) {
        this.sku = sku;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public Integer getCantidad() { return cantidad; }
    public java.math.BigDecimal getPrecioUnitario() { return precioUnitario; }
    public Pedido getPedido() { return pedido; }

    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}