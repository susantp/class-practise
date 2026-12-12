package uk.ac.westminster.productapi;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class DatabaseProductRepository implements ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Product> productMapper = (rs, rowNum) -> {

        int id = rs.getInt("id");
        String name = rs.getString("name");
        int qty = rs.getInt("qty");
        boolean inStock = rs.getBoolean("in_stock");
        Double unitPrice = rs.getDouble("unit_price");

        return switch (rs.getString("type")) {

            case "digital" -> new DigitalProduct(
                    id,
                    name,
                    qty,
                    inStock,
                    unitPrice,
                    rs.getString("download_url"),
                    rs.getDouble("file_size_mb")
            );

            case "physical" -> new PhysicalProduct(
                    id,
                    name,
                    qty,
                    inStock,
                    unitPrice,
                    rs.getDouble("weight_kg"),
                    rs.getString("dimensions")
            );

            default -> throw new IllegalStateException(
                    "Unknown product type"
            );
        };
    };

    @Override
    public List<Product> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM products",
                productMapper
        );
    }

    @Override
    public List<Product> findByName(String name) {
        return jdbcTemplate.query(
                "SELECT * FROM products WHERE name = ?",
                productMapper,
                name
        );
    }

    @Override
    public Optional<Product> findById(int id) {
        return jdbcTemplate.query(
                "SELECT * FROM products WHERE id = ?",
                productMapper,
                id
        ).stream().findFirst();
    }

    @Override
    public Product save(Product product) {
        jdbcTemplate.update("""
        INSERT INTO products (
            name, qty, in_stock, unit_price,
            type, download_url, file_size_mb,
            weight_kg, dimensions
        )
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """,
                product.getName(),
                product.getQty(),
                product.getInStock(),
                product.getUnitPrice(),

                product instanceof DigitalProduct ? "digital" : "physical",

                product instanceof DigitalProduct d ? d.getDownloadUrl() : null,
                product instanceof DigitalProduct d ? d.getFileSizeMB() : null,

                product instanceof PhysicalProduct p ? p.getWeightKg() : null,
                product instanceof PhysicalProduct p ? p.getDimensions() : null
        );

        return product;
    }

    @Override
    public Product update(Product product) {
        jdbcTemplate.update("""
        UPDATE products SET
            name = ?,
            qty = ?,
            in_stock = ?,
            unit_price = ?,
            type = ?,
            download_url = ?,
            file_size_mb = ?,
            weight_kg = ?,
            dimensions = ?
        WHERE id = ?
        """,
                product.getName(),
                product.getQty(),
                product.getInStock(),
                product.getUnitPrice(),

                product instanceof DigitalProduct ? "digital" : "physical",

                product instanceof DigitalProduct d ? d.getDownloadUrl() : null,
                product instanceof DigitalProduct d ? d.getFileSizeMB() : null,

                product instanceof PhysicalProduct p ? p.getWeightKg() : null,
                product instanceof PhysicalProduct p ? p.getDimensions() : null,

                product.getId()
        );

        return product;
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update(
                "DELETE FROM products WHERE id = ?",
                id
        );
    }
}
