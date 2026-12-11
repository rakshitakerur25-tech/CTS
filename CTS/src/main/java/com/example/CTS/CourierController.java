package com.example.CTS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/courier")
public class CourierController {
    @Autowired
    CourierService courierService;
    @PostMapping("/insert")
    public Courier insert(@RequestBody Courier courier)
    {
        return courierService.insert(courier);
    }
    @PostMapping("/insertmany")
    public List<Courier> insertmany(@RequestBody List<Courier> courier)
    {

        return courierService.insertmany(courier);
    }
    @GetMapping("/fetch")
    public List<Courier> fetch()
    {
        return  courierService.fetch();
    }
    @GetMapping("/fetch/{id}")
    public Courier fetchbyid(@PathVariable Integer id)
    {
        return courierService.fetchbyid(id);
    }
    @PutMapping ("/update/{id}")
    public Courier update(@PathVariable Integer id,@RequestBody Courier student)
    {
        return courierService.update(id,student);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return courierService.delete(id);
    }
}
