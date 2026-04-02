package com.kh.football.model.service;

import com.kh.football.fuctional.model.dto.Material;

public class RedFilter implements BinFilter{

	@Override
	public boolean test(Material m) {
		// TODO Auto-generated method stub
		return m.getColor().contains("빨");
	}

}
