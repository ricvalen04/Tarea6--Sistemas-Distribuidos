package py.una.pol.sd;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import py.una.pol.sd.model.*;
import py.una.pol.sd.repository.*;
import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public DataLoader(CategoriaRepository categoriaRepository, ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoriaRepository.count() == 0) {
            Categoria c1 = new Categoria("Electrónica");
            Categoria c2 = new Categoria("Hogar");
            Categoria c3 = new Categoria("Moda");
            categoriaRepository.save(c1);
            categoriaRepository.save(c2);
            categoriaRepository.save(c3);
        }

        if (productoRepository.count() == 0) {
            productoRepository.save(new Producto("SKU-001","Zapatillas Deportivas","Zapatillas color rojo, talle 42", BigDecimal.valueOf(150.50), 10, false, "Moda"));
            productoRepository.save(new Producto("SKU-002","Smartphone X","Teléfono inteligente con 64GB", BigDecimal.valueOf(999.99), 5, true, "Electrónica"));
            productoRepository.save(new Producto("SKU-003","Aspiradora 2000","Aspiradora potente para el hogar", BigDecimal.valueOf(250.00), 7, true, "Hogar"));
            productoRepository.save(new Producto("SKU-004","Auriculares","Auriculares bluetooth", BigDecimal.valueOf(45.99), 20, false, "Electrónica"));
        }
    }
}