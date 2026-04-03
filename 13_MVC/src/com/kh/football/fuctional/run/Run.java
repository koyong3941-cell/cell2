package com.kh.football.fuctional.run;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.kh.football.fuctional.model.dto.Material;
import com.kh.football.model.service.BinFilter;
import com.kh.football.model.service.RedFilter;

public class Run {

	public static void main(String[] args) {
		List<Material> bin = new ArrayList<Material>(List.of(
				new Material("건두부",1000,"흰색"),
				new Material("새우완자",3000,"빨간색"),	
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

			// Function<T, R> - 변환 T(아무거나) R(Return 타입)
			
			Function<Material, String> getName = m -> m.getName();
			System.out.println(getName.apply(new Material("돼지고기",4000,"빨간색")));
			
			// Consumer<T> - 소비 T(아무거나)
			Consumer<Material> print = m -> System.out.println(m.getName());
			print.accept(new Material("양고기",4500,"빨간색"));
			
			// Supplier<T> - 공급
			Supplier<Material> defaultM = () -> new Material("닭고기",2500,"빨간색");
			Material chicken = defaultM.get();
		
		
		
			List<String> firstFilter = bin.stream().map(Material::getColor)
												.distinct()
												.toList();	
			System.out.println(firstFilter);
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

