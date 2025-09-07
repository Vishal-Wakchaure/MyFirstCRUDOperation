package com.company.serviceimpl;

import com.company.entity.Developer;
import com.company.exception.DeveloperNotFoundException;
import com.company.helper.DeveloperIdGenerator;
import com.company.repository.DeveloperRepository;
import com.company.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    @Autowired
    private DeveloperRepository developerRepository;


    @Override
    public String saveDeveloper(Developer developer) {
        //we need to call method from here
       String developerId = DeveloperIdGenerator.generateDeveloperId(developer);
        developer.setDeveloperId(developerId);
       Developer saveDeveloper = developerRepository.save(developer);
           return "developer saved";
       }

    @Override
    public List<Developer> getAllDevelopers() {
        List<Developer> developerList = developerRepository.findAll();
        return developerList;
    }

    @Override
    public Developer getDeveloperById(int id) {

       Developer developer =  developerRepository.findById(id).
               orElseThrow(() -> new DeveloperNotFoundException("Developer With id not found" +id));
        return developer;
    }

    @Override
    public String deleteDeveloperById(int id) {
        developerRepository.deleteById(id);
        return "developer deleted";
    }

    @Override
    public Developer upDateDeveloper(int id, Developer newData) {

        Developer developer = developerRepository.findById(id).orElseThrow(() -> new NullPointerException("No data found for update in db with id : " +id));
        System.err.println("old developer from db " +developer);
        System.err.println("Developer object with values to be updated" +newData );
        developer.setFName(newData.getFName());
        developer.setLName(newData.getLName());
        developer.setAge(newData.getAge());
        developer.setCity(newData.getCity());
        developer.setSalary(newData.getSalary());

        Developer updateDeveloper = developerRepository.save(developer);
        System.err.println("Developer with updated value " + updateDeveloper);
        return updateDeveloper;
    }

    @Override
    public List<Developer> filterDataByCity(String city) {
        List<Developer> developerList = developerRepository.findAll();

        List<Developer> filteredList = developerList.stream()
                .filter(list -> list.getCity().equalsIgnoreCase(city)) // use list.getCity()
                .collect(Collectors.toList());

        return filteredList; // return list, not a method call
    }
    public List<Developer> filterDataByGender(String gender) {
        List<Developer> developerList = developerRepository.findAll();

        List<Developer> filteredList = developerList.stream()
                .filter(list -> list.getGender().equalsIgnoreCase(gender)) // use list.getCity()
                .collect(Collectors.toList());

        return filteredList; // return list, not a method call
    }

    }


