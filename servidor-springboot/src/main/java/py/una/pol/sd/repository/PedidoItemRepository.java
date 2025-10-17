package py.una.pol.sd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import py.una.pol.sd.model.PedidoItem;

public interface PedidoItemRepository extends JpaRepository<PedidoItem, Long> {
}