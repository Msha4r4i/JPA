package com.example.capstone_jpa.Service;

import com.example.capstone_jpa.Model.MerchantStock;
import com.example.capstone_jpa.Repository.MerchantStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.capstone_jpa.Repository.MerchantStockRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final MerchantStockRepository merchantStockRepository;


    public List<MerchantStock> getAllMerchantStock(){
        return merchantStockRepository.findAll();
    }
    public void addMerchantStock(MerchantStock merchantStock){
        merchantStockRepository.save(merchantStock);
    }
    public Boolean upMerchantStock (Integer id , MerchantStock merchantStock){
        MerchantStock oldMerchantStock= merchantStockRepository.getById(id);
        if (oldMerchantStock == null ){
            return false;
        }
        oldMerchantStock.setMerchantId(merchantStock.getMerchantId());
        oldMerchantStock.setProductId(merchantStock.getProductId());
        oldMerchantStock.setStock(merchantStock.getStock());
        merchantStockRepository.save(oldMerchantStock);
        return true;
    }
    public Boolean deleteMerchantStock(Integer id){
        MerchantStock merchantStock = merchantStockRepository.getById(id);
        if (merchantStock == null){
            return false;
        }
        merchantStockRepository.delete(merchantStock);
        return true;
    }
    public Boolean addStock (Integer productId ,Integer merchantId, Integer amount ){
        MerchantStock merchantStock = merchantStockRepository.findByProductIdAndMerchantId(productId, merchantId);
        if (merchantStock == null){
        return false;
    }
    merchantStock.setStock(merchantStock.getStock() + amount);
    merchantStockRepository.save(merchantStock);
    return true;
    }
    public MerchantStock getByProductId(Integer productId) {
        return merchantStockRepository.findByProductId(productId);
    }
}
