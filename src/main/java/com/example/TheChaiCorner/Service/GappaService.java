package com.example.TheChaiCorner.Service;

import com.example.TheChaiCorner.Repository.GappaRepository;
import com.example.TheChaiCorner.model.Gappa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class GappaService {
    @Autowired
    private GappaRepository gappaRepository;

    public Gappa addGappa(Gappa gappa){
        return gappaRepository.save(gappa);
    }

    public List<Gappa> getAll() {
        return gappaRepository.findAll();
    }

    public List<Gappa> getByCategory(String category) {
        return gappaRepository.findByCategory(category);
    }

    public Optional<Gappa> getRandomGappa() {
        List<Gappa> all = gappaRepository.findAll();
        if (all.isEmpty()) return Optional.empty();
        return Optional.of(all.get(new Random().nextInt(all.size())));
    }
}
