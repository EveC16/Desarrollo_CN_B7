package duoc.cl.eventoscl.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import duoc.cl.eventoscl.dto.SaleDataDto;
import duoc.cl.eventoscl.entity.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long>{

    @Query("""
        SELECT new duoc.cl.eventoscl.dto.SaleDataDto(
            e.id,
            e.nombre,
            e.fechaHora,
            COUNT(c.id),
            COALESCE(SUM(c.cantidadEntradas), 0L),
            COALESCE(SUM(c.precioTotal), 0)
        )
        FROM Compra c
        RIGHT JOIN c.evento e
        GROUP BY e.id, e.nombre, e.fechaHora
        ORDER BY e.id ASC
    """)
    List<SaleDataDto> obtenerReportePorEvento();

    @Query("""
        SELECT new duoc.cl.eventoscl.dto.SaleDataDto(
            e.id,
            e.nombre,
            e.fechaHora,
            COUNT(c.id),
            COALESCE(SUM(c.cantidadEntradas), 0L),
            COALESCE(SUM(c.precioTotal), 0)
        )
        FROM Compra c
        RIGHT JOIN c.evento e
        WHERE e.id = :eventoId
        GROUP BY e.id, e.nombre, e.fechaHora
    """)
    Optional<SaleDataDto> obtenerReportePorEvento(@Param("eventoId") Long eventoId);
}
