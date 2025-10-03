package com.javaDemo.demo.services;

import com.javaDemo.demo.models.userProfileModel;
import com.javaDemo.demo.repository.profileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Component
public class profileServices {

    @Autowired
    private profileRepository profileRepository;


    public List<userProfileModel> showProfile() {
        return profileRepository.findAll();
    }

    public Optional<userProfileModel> getProfileById(Integer id) {
        return profileRepository.findById(id);
    }

    public userProfileModel addProfile(userProfileModel user) {
        return profileRepository.saveAndFlush(user);
    }

    public void deleteProfile(Integer id) {
        profileRepository.deleteById(id);
    }

    public Optional<userProfileModel> updateProfileField(Integer id, userProfileModel user) {
        return profileRepository.findById(id).map(existing -> {
            if (user.getFirstName() != null) existing.setFirstName(user.getFirstName());
            if (user.getLastName() != null) existing.setLastName(user.getLastName());
            if (user.getBirthDate() != null) existing.setBirthDate(user.getBirthDate());
            if (user.getGender() != null) existing.setGender(user.getGender());
            return profileRepository.save(existing);
        });
    }

    public Optional<userProfileModel> updateProfile(Integer id, userProfileModel user) {
        return profileRepository.findById(id).map(existing -> {
            existing.setFirstName(user.getFirstName() != null ? user.getFirstName() : "");
            existing.setLastName(user.getLastName() != null ? user.getLastName() : "");
            existing.setBirthDate(user.getBirthDate() != null ? user.getBirthDate() : LocalDate.now());
            existing.setGender(user.getGender() != null ? user.getGender() : "");
            return profileRepository.save(existing);
        });
    }

}
