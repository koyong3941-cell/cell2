package com.kh.chap02.run;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.kh.chap02.model.vo.Plant;

public class Run {

		public static void main(String[] args) {
			/*
			 * 자바의 컬렉션(Collection FrameWork)
			 * =>
			 * 추상자료형(Abstarct Data Type) => 인터페이스로 구현
			 * +
			 * 구현체 > Class
			 * +
			 * 알고리즘 > Method
			 * 
			 * 배열
			 * 1. 배열을 사용하려면 무조건 크기를 할당해야함 > 한번 지정된 크기는 못 바꿈
			 * 2. 배열 중간 위치에 새로운 요소를 추가하거나 삭제 시 기존 값을 밀거나 댕기는 코드를 써야함
			 * 
			 * 컬렉션
			 * 1. 크기의 제약으로부터 자유로움 = > 컬렉션 사용 시 크기를 지정하지 않아도 됨.만약 요소가 추가되면서 크기를 넘어서는 상황이 발생하면 알아서 확장됨
			 * 2. 중간에 요소를 추가하거나 삭제하는 경우 기존값을 밀거나 당겨내는 코드가 이미 구현되어있음.> 그때그때 메소드를 호출해서 사용하면됨.
			 * 
			 * - 중립 
			 * - 배열의 경우 같은 타입의 자료형만 사용할 수 있음
			 * - 컬렉션의 경우 여러 타입의 데이터들을 사용할 수 있음(장점이자 단점 : 같은 타입의 데이터만 묶어도 사용가능)
			 * 
			 *  사용할 데이터의 개수가 명확하게 정해져있고 조회 목적 > 배열
			 *  데이터들의 추가, 수정, 삭제가 빈번하게 일어난다 > 컬렉션(데이터 갯수 크기가 정해지지 않기 때문에 사용빈도가 더 높다.)
			 *  
			 *  - List 계열 : 다루려고 하는 값(Value)만 저장 / 저장 시 순서 유지(index), 중복값 허용
			 *   > LinkedList, ArrayList, Vector..
			 *   -> ArrayList > 개발 시 기본적인 사용을 전제로 한다.
			 *  - Set 게열 : 다루려고 하는 값(Value)만 저장 / 저장 시 우선순위 유지 X, 중복 값 허용 X
			 *   > TreeSet, HashSet	 
			 * 
			 *  - Map 계열 : 키(Key) 값(value)을 세트로 저장 / 저장 시 순서 유지 X, 키 중복 X / 값 중복 O
			 *   > HashMap, TreeMaP, MultiValueMap..
			 *   -> HashMap 
			 */
			
			// ArrayList
			// ArrayList 생성방법
			// ArrayList 식별자 = new ArrayList(); *기본크기 10칸
			// ArrayList 식별자 = new ArrayList(정수); *크기가 파라미터의 값으로 정해짐
			// List > 추상자료형
			ArrayList plants = new ArrayList(4);
			Plant[] plantss = new Plant[4];
			
	
			
			plantss[0] = new Plant("서양란","호접란");
			plantss[1] = new Plant("동양란","황룡란");
			plantss[2] = new Plant("나무","버드나무");
			plantss[3] = new Plant("나무","참나무");
			

			System.out.println(Arrays.toString(plantss));
			// 자바에서 메서드 호출 시 전달할 수 있는 것은 오로지 값
			plants.add(new Plant("서양란","호접란"));
			plants.add(new Plant("동양란","황룡란"));
			plants.add(new Plant("나무","홍콩야자"));
			plants.add(new Plant("나무","참나무"));
			
			System.out.println(plants);
			//기존 Object[] 크기를 넘어서는 요소를 추가할 경우 System.arraycopy를 호출해서 깊은 복사로 더 큰 배열을 할당함
			// Object 타입으로 요소를 관리하기 때문에 여러 자료형의 요소를 하나의 리스트에 요소로 사용할 수 있음
			
			// 1. add메소드 오버로딩 엄청 잘되어있음.
			// add(int index, E e): List의 index의 전달한 요소 추가
			
			plants.add(0, "식물시작!");
			plants.add(4, new Plant("나무", "야자나무"));
			System.out.println(plants);
			
			
			// 2. 요소를 수정하는 메소드
			// set(int index, E e) : List의 index 위치에 값을 전달할 요소로(e)로 set해주는 메소드
			plants.set(0, "다시 세팅 시작!");
			System.out.println(plants);
			
			// 3. 요소 삭제
			// remove(int index) : List의 index 위치에 담긴 요소를 삭제하는 메소드
			plants.remove(0); // 인덱스 범위 넘어가면 터짐;
			System.out.println(plants);
			
			// 4. 리스트의 크기를 반환 받기
			// size() : 리스트에 담겨있는 요소의 개수	
			System.out.println(plants.size());
			
			// 5. List의 해당 index 위치에 담긴 요소를 반환 받는 메소드
			// get(int index) : E
			System.out.println(plants.get(0));
			
			
			
			String hongKongTree = ((Plant)plants.get(2)).getType();
			System.out.println(hongKongTree);
			
			
			for(int i = 0; i < plants.size(); i++){
				
				System.out.println(((Plant)plants.get(i)).getType());
			}
			
			for(Object plant : plants) {
				System.out.println(plant.toString());
			} // 동적바인딩
			
			// 6. 리스트 자르기
			// subList(int index1, int index2) : List
			// index1부터 index2 까지의 요소를 추출해서 새로운 리스트를 반환
			List sub = plants.subList(0, 1);
			System.out.println(sub);
			
			// 7. 리스트에다 요소를 추가하기
			// addAll(collection c) : 해당 리스트에 다른 컬렉션에 있는 요소들을 몽땅 추가해주는 메소드
			
			plants.addAll(sub);
			System.out.println(plants); // 리스트는 데이터 값이 중복될 수 있음
			
			// 8. 리스트에 현재 요소가 있는지 없는지 판별하는 메소드
			// isEmpty() : 리스트에 요소가 존재하지 않으면 true 있으면 false 반환
			System.out.println(plants.isEmpty());
			
			plants.clear();
			
			System.out.println(plants.isEmpty());
			
		}
	
	
}
