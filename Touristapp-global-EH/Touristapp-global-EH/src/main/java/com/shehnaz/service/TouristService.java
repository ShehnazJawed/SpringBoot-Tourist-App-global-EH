package com.shehnaz.service;

import com.shehnaz.entity.Tourist;
import com.shehnaz.exception.TouristNotFoundException;
import com.shehnaz.iservice.ITouristService;
import com.shehnaz.repository.ITouristRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TouristService implements ITouristService {

    @Autowired
    private ITouristRepository iTouristRepository;
    @Override
    public String addTourist(Tourist tourist) {
       Tourist touristDb=iTouristRepository.save(tourist);
        return "Tourist Info saved with id: "+touristDb.getId();
    }

    @Override
    public String updateTourist(Integer id, double budget) {
        Optional<Tourist> tourist=iTouristRepository.findById(id);
        if(tourist.isPresent()){
            Tourist touristDb=tourist.get();
            touristDb.setBudget(budget);
            iTouristRepository.save(touristDb);
            return "Tourist Budget Updated Successfully for id:"+id;
        }
        throw new TouristNotFoundException("Tourist Not Found with id"+id);
    }

    @Override
    public String updateTourist(Tourist tourist) {
        Tourist touristDb=iTouristRepository.findById(tourist.getId()).orElseThrow(()->new TouristNotFoundException("Tourist Not Found with id"+tourist.getId()));
        touristDb.setName(tourist.getName());
        touristDb.setCity(tourist.getCity());
        touristDb.setBudget(tourist.getBudget());
        touristDb.setPackageType(tourist.getPackageType());
        iTouristRepository.save(touristDb);
        return "Tourist Info Successfully save for is"+tourist.getId();
    }

    @Override
    public String deleteTourist(Integer id) {
        Optional<Tourist> tourist=iTouristRepository.findById(id);
        if(tourist.isPresent()){
            iTouristRepository.deleteById(id);
            return "Tourist Budget Updated Successfully for id:"+id;
        }
        throw new TouristNotFoundException("Tourist Not Found with id"+id);
    }

    @Override
    public Tourist getTourist(Integer id) {
        Optional<Tourist> optional=iTouristRepository.findById(id);
        if (optional.isPresent()){
            return optional.get();
        }
        throw new TouristNotFoundException("Tourist Not found with id:"+id);
      //  return iTouristRepository.findById(id).orElseThrow(()->new TouristNotFoundException("Tourist Not Found with id:"+id));
    }

    @Override
    public List<Tourist> getAllTourists() {
        return iTouristRepository.findAll();
    }
}
