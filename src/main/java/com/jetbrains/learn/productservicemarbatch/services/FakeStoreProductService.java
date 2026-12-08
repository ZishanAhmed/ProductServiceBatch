package com.jetbrains.learn.productservicemarbatch.services;

import com.jetbrains.learn.productservicemarbatch.dtos.FakeStoreProductDTO;
import com.jetbrains.learn.productservicemarbatch.exceptions.ProductNotFoundException;
import com.jetbrains.learn.productservicemarbatch.models.Category;
import com.jetbrains.learn.productservicemarbatch.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreProductService implements ProductService{

    private RestClient restClient;

    FakeStoreProductService(RestClient restClient){
        this.restClient = restClient;
    }

    @Override
    public Product getProductById(Long id)
            throws ProductNotFoundException {
        FakeStoreProductDTO fakeStoreProductDTO = restClient.get()
                .uri("https://fakestoreapi.com/products/" + id)
                .retrieve()
                .body(FakeStoreProductDTO.class);

        if(fakeStoreProductDTO == null)
            throw new ProductNotFoundException(id, "Product with id " + id + "not found");
        // convert DTO into product object
        return convertFakeStoreProductDtoToProduct(fakeStoreProductDTO);
    }

    @Override
    public List<Product> getAllProduct() {
        FakeStoreProductDTO[] fakeStoreProductDTOList = restClient.get()
                .uri("https://fakestoreapi.com/products")
                .retrieve()
                .body(FakeStoreProductDTO[].class);

        // convert list of fakestoreDTOS to product
        List<Product> response = new ArrayList<>();
        for(FakeStoreProductDTO fakeStoreProductDTO: fakeStoreProductDTOList){
            response.add(convertFakeStoreProductDtoToProduct(fakeStoreProductDTO));
        }
        return response;
    }


    @Override
    public Product replaceProduct(Long id, Product product) {
        FakeStoreProductDTO response = restClient.put()
                .uri("https://fakestoreapi.com/products/" + id)
                .body(convertProductToFakeStoreProductDto(product))
                .retrieve()
                .body(FakeStoreProductDTO.class);

        return convertFakeStoreProductDtoToProduct(response);
    }

    private FakeStoreProductDTO convertProductToFakeStoreProductDto(Product product){
        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
        fakeStoreProductDTO.setId(product.getId());
        fakeStoreProductDTO.setTitle(product.getTitle());
        fakeStoreProductDTO.setImage(product.getImage());
        fakeStoreProductDTO.setDescription(product.getDescription());
        fakeStoreProductDTO.setPrice(product.getPrice());
        fakeStoreProductDTO.setCategory(product.getCategory().getDesc());
        return fakeStoreProductDTO;
    }

    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDTO fakeStoreProductDTO){
        Product product = new Product();
        product.setId(fakeStoreProductDTO.getId());
        product.setTitle(fakeStoreProductDTO.getTitle());
        product.setPrice(fakeStoreProductDTO.getPrice());
        product.setDescription(fakeStoreProductDTO.getDescription());
        product.setImage(fakeStoreProductDTO.getImage());

        Category category = new Category();
        category.setDesc(fakeStoreProductDTO.getCategory());
        product.setCategory(category);

        return product;
    }
}
