package com.kh.chap03.run;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.kh.chap03.model.vo.Shop;

public class Run {

	public static void main(String[] args) {
		
		// HashSet
		// Value 값만 저장, index 개념이 없음(순서 보장이 안 됨, 중복을 허용하지 않음)
		// 문자열만 담을 수 있는 HashSet
		
		Set<String> set = new HashSet();
		System.out.println(set);
		
		set.add("ohio");
		set.add("good to see ya");
		set.add("good bye");
		set.add("안녕하세요");
		set.add("안녕하세요");
		set.add("ohio");
		
		System.out.println(set);
		System.out.println(set); // 저장 순서 보장 X, 중복 허용 X
		
		System.out.println(set.size());
		
		// vo 생성 후 
		
		Set<Shop> shops = new HashSet(); //(String name, String menu, int price)
		
		Shop gostin = new Shop("food","food1",1);
		Shop Adik = new Shop("adikdas","shoes",1);
		Shop avokado = new Shop("clotes","clotes",100);
		
		shops.add(gostin);
		shops.add(Adik);
		shops.add(avokado);
		shops.add(new Shop("clotes","clotes",100));
		
		System.out.println(shops.hashCode());
		System.out.println(shops);

			
		// HashSet > Set에 새로운 요소를 추가할 때마다 eqauls()와 hashCode()의 반환 값을 기준으로 일치하는 요소가 있는지 판별함
		/*
		 * equals()의 호출 결과가 true이고 hashCode()의 반환값을 동등비교 연산자를 비교했을 때 값이 일치한다면 ==> 동일 객체로 판단
		 * VO클래스는 일반적으로 반드시 내부에 equals()와 hashCode()를 오버라이딩
		 * 
		 * 
		 */
		System.out.println("------------------------------------------------------");
		for(Shop shop : shops) {
			
			System.out.println(shop);
			
		System.out.println("------------------------------------------------------");
		
		// Set의 요소를 List로 옮기기
		List list = new ArrayList(shops);
		
		System.out.println(list);
		
		System.out.println("------------------------------------------------------");
			
		// Iterator(반복자), StringTokenizer랑 비슷
		// hasNext(), next()
		
		// ArrayList > 배열로 만듦
		// LinkedList > 노드를 연결
		// HashSet > 해시테이블
		// TreeSet > 트리
		// 개발자가 구체적인 자료구조를 모르더라도 반복을 시킬 수 있는 방법
		
		Iterator it = shops.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}

		// list, Set 계열 전부다 iterator()로 호출해서 반복시킬 수 있음
		// Map => 바로 사용이 불가능
		
		
		
		
		
		
		
		
		}

	}

}
