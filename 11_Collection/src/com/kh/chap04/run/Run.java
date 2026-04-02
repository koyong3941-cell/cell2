package com.kh.chap04.run;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

import com.kh.chap04.model.vo.Sandwich;

public class Run {

	public static void main(String[] args) {
		
		// Map > Mapping 
		// Key + Value 세트로 저장 , ex: 멤버키(중복 불가) + 멤버의 상태
		
		// Key > 식별자 > 샌드위치 이름
		// Value > 샌드위치 객체
		
		Map<String, Sandwich> subWay = new HashMap();
		// HashMap > put() key+value 함께 요소로 추가
		// put(key, value)
		subWay.put("에그마요", new Sandwich("담백한 맛","에그랑 마요") );
		subWay.put("K바비큐", new Sandwich("자극적인 맛","풀드포크 바비큐") );
		subWay.put("스파이시 쉬림프", new Sandwich("해산물 맛","새우") );
		// 순서보장 X
		subWay.put("매콤달콤 쉬림프", new Sandwich("해산물 맛","새우") );
		System.out.println(subWay);
		// value의 경우 중복 저장 허용.
		subWay.put("매콤달콤 쉬림프", new Sandwich("수상한 맛","새우?") );
		System.out.println(subWay);
		
		
		// 2. get(object key) : object
		// 인자로 전달된 key 값에 해당하는 value값을 반환해주는 메서드
		// key로 value를 찾아옴
		System.out.println(subWay.get("매콤달콤 쉬림프"));
		System.out.println(subWay.get("no=null"));
		System.out.println(subWay.size());
		
		// replace(key, value) key로 값 찾고 value 변경 키 값이 없을경우 아무것도 반환하지 않음.
		
		subWay.replace("에그마요", new Sandwich("슈퍼맛","슈퍼에그랑 마요"));
		
		System.out.println(subWay);
		
		// remove(object key)
		subWay.remove("에그마요");
		
		System.out.println(subWay);
		
		System.out.println("========================================================");
		
		// Map에 들어있는 모든 요소들에 순차적으로 접근해야 한다면
		// addAll > 컬렉션 상속이 아니라 불가능
		// for loop x, while x, for(Iterator) x
		
		/* Sandwich.forEach((key, value) ->{
			System.out.println(key + ":" + value);
		}); */
		
		// key만 set으로 만들기
		Set<String> subSet = subWay.keySet();
		
		Iterator<String> itkey = subSet.iterator();
		
		while(itkey.hasNext()) {
			
			String key = itkey.next();
			System.out.println(key + "" + subWay.get(key));
			
		}

		

	}

}
