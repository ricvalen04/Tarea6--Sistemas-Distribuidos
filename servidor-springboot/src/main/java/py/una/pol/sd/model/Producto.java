package py.una.pol.sd.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String sku;
    private String nombre;

    @Column(length=1000)
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private Boolean oferta;

    private String categoria;

    protected Producto() {}

    public Producto(String sku, String nombre, String descripcion, BigDecimal precio, Integer stock, Boolean oferta, String categoria) {
        this.sku = sku;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.oferta = oferta;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public Boolean getOferta() { return oferta; }
    public String getCategoria() { return categoria; }

    public void setStock(Integer stock) { this.stock = stock; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public void setOferta(Boolean oferta) { this.oferta = oferta; }
}