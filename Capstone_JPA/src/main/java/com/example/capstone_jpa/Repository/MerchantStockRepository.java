package com.example.capstone_jpa.Repository;

import com.example.capstone_jpa.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantStockRepository extends JpaRepository<MerchantStock,Integer> {
    MerchantStock findByProductId(Integer productId);

    MerchantStock findByProductIdAndMerchantId(Integer productId, Integer merchantId);

}
