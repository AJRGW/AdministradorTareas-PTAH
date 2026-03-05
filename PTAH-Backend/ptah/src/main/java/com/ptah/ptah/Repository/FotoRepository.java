package com.ptah.ptah.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.Model.FotoModel;

@Repository
public interface FotoRepository extends JpaRepository<FotoModel, Long>{

}
