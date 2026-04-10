package com.coffee.service;

import com.coffee.entity.Product;
import com.coffee.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository ;

    public List<Product> getProductList() {
        return this.productRepository.findProductByOrderByIdDesc();
    }

    @Value("${productImageLocation}")
    private String productImageLocation;

    public boolean deleteProduct(Long id){
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return false;
        }
        // 2. 이미지 삭제 (있으면)
        String fileName = product.getImage(); //이미지 이름이 유의미하다.
        if (fileName != null && !fileName.isEmpty()) {
            File file = new File(productImageLocation + fileName);

            System.out.println("삭제될 이미지 이름" );
            System.out.println(file.getAbsolutePath());

            if (file.exists()) {
                boolean deleted = file.delete();

                if (!deleted) {
                    System.out.println("이미지 삭제 실패: " + fileName);
                }
            }
        }

        // 3. DB 삭제 (항상 실행)
        productRepository.deleteById(id);

        return true;
    }

    private String saveProductImage(String base64Image) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        String formattedNow = LocalDateTime.now().format(formatter);

        // 데이터 베이스와 이미지 경로에 저장될 이미지의 이름
        String imageFileName = "product_" + formattedNow + ".jpg";


        File imageFile = new File(productImageLocation  + imageFileName);
        System.out.println("이미지 이름");
        System.out.println(imageFile.getName());

        byte[] decodedImage = Base64.getDecoder().decode(base64Image.split(",")[1]);

        try (FileOutputStream fos = new FileOutputStream(imageFile)) {
            fos.write(decodedImage);
            return imageFileName;
        } catch (Exception e) {
            throw new IllegalStateException("이미지 파일 저장 중 오류가 발생했습니다.");
        }
    }


    public Product insertProduct(Product product){ //여기가 이해가 안되네
        if(product.getImage() != null && product.getImage().startsWith("data:image")){
            String imageFileName = this.saveProductImage(product.getImage());

            //데이터 베이스에는 product_년월일시분초.jpg 형식으로 저장되어야 합니다.
            product.setImage(imageFileName);

            product.setInputdate(LocalDate.now());
            System.out.println("서비스)상품 등록 정보");
            System.out.println(product);

            // save() 메소드는 CrudRepository에 포함되어 있습니다.
            return this.productRepository.save(product);
        }
        return null;
    }

}
