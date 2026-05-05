package by.zavodchenkov.by.zavodchenkov.repository;

import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SerialRepository extends JpaRepository<Serial, Integer> {

    @Query  (value = """
            SELECT * FROM SERIAL
            WHERE name ILIKE concat('%',:name,'%')
            ORDER BY id ASC
            lIMIT :pageSize OFFSET :offSet
            """, nativeQuery = true)
    List<Serial> searchSerial(String name, Integer pageSize, Long offSet);

    @Query (value = """
            Select COUNT(*) FROM SERIAL
            WHERE name ILIKE concat('%',:name,'%')
            """, nativeQuery = true)
    Long totalPageSize(String name);


}
