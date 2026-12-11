package com.example.CTS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourierService {
    @Autowired
    CourierRepository courierRepository;
    public Courier insert(Courier courier) {return (Courier) courierRepository.save(courier);}

    public List<Courier> insertmany(List<Courier> courier) {return courierRepository.saveAll(courier);}

    public List<Courier> fetch() {return courierRepository.findAll();}

    public Courier fetchbyid(Integer id) {return courierRepository.findById(id).orElse(null);

    }

    public Courier update(Integer id, Courier student) {
        Courier courier1=courierRepository.findById(id).orElse(null);
        if(courier1 !=null)
        {
            courier1.setSenderName(student.getSenderName());
            courier1.setReceiverNAme(student.getReceiverNAme());
            courier1.setPickupAddress(student.getPickupAddress());
            courier1.setDeliveryAddress(student.getDeliveryAddress());
            courier1.setParcelWeight(student.getParcelWeight());
            courier1.setDeliveryStatus(student.getDeliveryStatus());
            return courierRepository.save(courier1);
        }
        return courier1;
    }

    public String delete(Integer id) {
        if(courierRepository.existsById(id))
        {
            courierRepository.deleteById(id);
            return "data deleted successfully";
        }
        return "id not exist";
    }
}

