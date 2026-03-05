package com.ptah.ptah.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.Model.MensajesModel;

@Repository
public interface MensajesRepository extends JpaRepository<MensajesModel, Long>{

}
