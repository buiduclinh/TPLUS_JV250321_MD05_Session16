package com.example.ra.Service;

import com.example.ra.Model.dto.ServiceDTO;
import com.example.ra.Model.entity.Service;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ServiceService {
    List<Service> saveListAnimal();
    Page<Service> getListAnimals(Integer page, Integer size);
    Page<Service> getAnimalsByName(String name, Integer page, Integer size);
    List<ServiceDTO> top5AnimalWithServices();
    boolean addService(Service service);
    boolean updateService(Service service);
    boolean deleteService(Long id);
    Service serviceById(Long id);
}
