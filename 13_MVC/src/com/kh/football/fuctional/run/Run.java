package com.kh.football.fuctional.run;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import com.kh.football.fuctional.model.dto.Material;
import com.kh.football.model.service.BinFilter;
import com.kh.football.model.service.RedFilter;

public class Run {

	public static void main(String[] args) {
		List<Material> bin = new ArrayList<Material>(List.of(
				new Material("건두부",1000,"흰색"),
				new Material("새우완자",3000,"빨강색"),	
				new Material("청경채",1500,"초록색"),
				new Material("분모자",4000,"흰색"),
				new Material("소고기",10000,"빨간색"),
				new Material("옥수수면",3500,"노란색")
				));
		BinFilter bf = new RedFilter();
		for(Material m: bin) {
		if(bf.test(m)) {
			
			System.out.println(m.getName());
		} }
		
		// 익명 클래스
				BinFilter priceFilter = m -> m.getPrice() >= 5500;
			for(Material m: bin) {
				if(priceFilter.test(m)) {
					
					System.out.println(m.getName());
				} }
				
			// Predicate<T>
			Predicate<Material> isRed = m -> m.getColor().contains("흰");
			for(Material m: bin) {
				if(isRed.test(m)) {
					System.out.println(m.getName());
				} }
		
			// Function<T> - 변환 T(아무거나) R(Return 타입)
			
		
		
		
		
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

