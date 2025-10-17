package py.una.pol.sd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import py.una.pol.sd.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}