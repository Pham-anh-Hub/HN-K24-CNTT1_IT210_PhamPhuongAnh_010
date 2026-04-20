package org.example._hn_k24_cntt1_phamphuonganh_010.repository;

import org.example._hn_k24_cntt1_phamphuonganh_010.model.Laptop;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class LaptopRepository {
    private final List<Laptop> laptopList;

    public LaptopRepository() {
        this.laptopList = new ArrayList<>(
                Arrays.asList(
                        new Laptop(1L, "Macbook Air 8GB", "Apple", 32000000.0, 20),
                        new Laptop(2L, "Laptop Dell Inspiron 14inch", "Dell", 15500000.0, 40),
                        new Laptop(3L, "Lenovo ThinkPad T14 Gen4", "Lenovo", 25000000.0, 20),
                        new Laptop(4L, "Macbook Pro M1 8GB", "Apple", 3000000.0, 20)
                )
        );
    }

    public List<Laptop> findAllLaptops(){
        return laptopList;
    }

    public Laptop findLaptopById(Long laptopId){
        return laptopList.stream().filter(lap -> lap.getId().equals(laptopId)).findFirst().orElse(null);
    }

    public void addNewLaptop(Laptop newLaptop){
        laptopList.add(newLaptop);
    }

    public void editLaptop(Laptop updateLaptop){
        for (Laptop laptop : laptopList){
            if(laptop.getId().equals(updateLaptop.getId())){
                laptop.setModelName(updateLaptop.getModelName());
                laptop.setBrand(updateLaptop.getBrand());
                laptop.setPrice(updateLaptop.getPrice());
                laptop.setQuantity(updateLaptop.getQuantity());
            }
        }
    }

    public void deleteLaptop(Long id){
        Laptop targetLap = laptopList.stream().filter(lap -> lap.getId().equals(id)).findFirst().orElse(null);
        laptopList.remove(targetLap);
    }


    public List<Laptop> searchLaptop(String keyword){
        return laptopList.stream().filter(lap -> lap.getModelName().toLowerCase().contains(keyword.toLowerCase()) || lap.getBrand().toLowerCase().contains(keyword.toLowerCase())).toList();
    }

}
