package com.capgemini.vaccine.service;

import java.util.List;import org.aspectj.weaver.NewConstructorTypeMunger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.capgemini.secure.model.User;
import com.capgemini.secure.repository.UserRepository;
import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.repository.DoseRepository;
@Component
public class DoseServiceImpl implements DoseService{
	@Autowired
private UserRepository userRepository;
	@Autowired
DoseRepository doseRepository;
	@Override
	public Dose getDose(String userName) {
		// TODO Auto-generated method stub
		System.out.println("finding dose by "+userName);
		User user=userRepository.findByUsername(userName);
		List<Dose> doseList=doseRepository.searchingDoseByUserId(user.getId());
		System.out.println("doses :"+doseList.size());
		if(doseList.size()>0)
			return doseList.get(0);
		Dose d= new Dose();
		d.setUser(user);
		Dose dose= addNewDose(d);
		
		return dose;
	}
	@Override
	public List<Dose> searchingDoseByUserId(long userId) {
		return doseRepository.searchingDoseByUserId(userId);
	}

	//@Override
	public Dose addNewDose(Dose dose) {
		return doseRepository.save(dose);
	}

}
