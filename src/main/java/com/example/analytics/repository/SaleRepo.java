package com.example.analytics.repository;

import com.example.analytics.entity.Sale;
import org.springframework.data.jpa.repository.*;

import java.time.LocalDate;
import java.util.List;

public interface SaleRepo extends JpaRepository<Sale, Long> {

    @Query("SELECT s.product.brand, SUM(s.value) FROM Sale s WHERE s.date BETWEEN :from AND :to GROUP BY s.product.brand")
    List<Object[]> totalSalesByBrand(LocalDate from, LocalDate to);

    @Query("SELECT s.product.name, SUM(s.value) FROM Sale s WHERE s.date BETWEEN :from AND :to GROUP BY s.product.name")
    List<Object[]> totalSalesByProduct(LocalDate from, LocalDate to);

    @Query("SELECT s.product.name, SUM(s.value) as total FROM Sale s WHERE s.date BETWEEN :from AND :to GROUP BY s.product.name ORDER BY total DESC LIMIT :limit")
    List<Object[]> topProducts(LocalDate from, LocalDate to, int limit);

    @Query("SELECT s.product.brand, SUM(s.value) FROM Sale s WHERE EXTRACT(YEAR FROM s.date)=:year GROUP BY s.product.brand")
    List<Object[]> yearTotalsByBrand(int year);

    @Query("SELECT COUNT(DISTINCT s.store.id) FROM Sale s WHERE s.date BETWEEN :from AND :to")
    Long activeStoreCount(LocalDate from, LocalDate to);

    @Query("SELECT COUNT(DISTINCT s.store.id) FROM Sale s WHERE EXTRACT(YEAR FROM s.date)=:year")
    Long activeStoreYear(int year);

    @Query("SELECT SUM(s.value) FROM Sale s WHERE s.product.brand=:brand AND EXTRACT(YEAR FROM s.date)=:year")
    Double yearTotalByBrandAndBrandName(String brand, int year);

    @Query("""
    SELECT s.store.region.name, SUM(s.value)
    FROM Sale s
    WHERE s.date BETWEEN :from AND :to
    GROUP BY s.store.region.name
""")
    List<Object[]> totalSalesByRegion(LocalDate from, LocalDate to);

    @Query("""
    SELECT s.product.category, SUM(s.value)
    FROM Sale s
    WHERE s.date BETWEEN :from AND :to
    GROUP BY s.product.category
""")
    List<Object[]> totalSalesByCategory(LocalDate from, LocalDate to);


    @Query("""
    SELECT COUNT(DISTINCT s.store.id)
    FROM Sale s
    WHERE s.product.brand = :brand
      AND s.date BETWEEN :from AND :to
""")
    Long activeStoreCountByBrand(String brand, LocalDate from, LocalDate to);


    @Query("""
    SELECT EXTRACT(MONTH FROM s.date) AS monthNum, COUNT(DISTINCT s.store.id)
    FROM Sale s
    WHERE EXTRACT(YEAR FROM s.date) = :year
    GROUP BY monthNum
    ORDER BY monthNum
""")
    List<Object[]> activeStoreCountByMonth(int year);


    @Query("""
    SELECT SUM(s.value)
    FROM Sale s
    WHERE s.product.category = :category
      AND EXTRACT(YEAR FROM s.date) = :year
""")
    Double yearTotalByCategory(String category, int year);



    @Query("""
        SELECT s.store.region, COUNT(DISTINCT s.store.id)
        FROM Sale s
        WHERE s.date BETWEEN :from AND :to
        GROUP BY s.store.region
        """)
    List<Object[]> activeStoreCountByRegion(LocalDate from, LocalDate to);


    // current year totals by category
    @Query("""
    SELECT s.product.category, SUM(s.value)
    FROM Sale s
    WHERE EXTRACT(YEAR FROM s.date) = :year
    GROUP BY s.product.category
""")
    List<Object[]> totalsByCategoryYear(int year);


    @Query("""
        SELECT COUNT(DISTINCT s.store.id)
        FROM Sale s
        WHERE YEAR(s.date) = :year
        """)
    Long activeStoreCountByYear(int year);

}