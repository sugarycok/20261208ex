package com.office.center;

import java.util.Scanner;

public class MainClass {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CenterDB centerDB = new CenterDB();
		
		while (systemFlag) {
			System.out.println("1.회원등원    2.회원조회   99.종료");
			int selectedMenuMun = scanner.nextInt();
			
			String memId;
			String memPw;
			
			switch (selectedMenuMun) {
			case 1:
				//회원등록
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
	
				System.out.println("Input new member MAIL!!");
				String memMail = scanner.next();
	
				System.out.println("Input new member PHONE!!");
				String memPhone = scanner.next();
				
				Member newMember = new Member(memId, memPw, memMail, memPhone);
				
				//CenterDB centerDB = new CenterDB();
				centerDB.addNewMember(newMember);
	
				// 배열: 크기가 한번 정해지면 절대 수정 불가
				// 배열 단점 보완하기 위해 탄생한 클래스가 있다. ==> ArratList
				
				
				break;
	
			case 2:
				//회원조회
				System.out.println("Input current member ID!!");
				memId = scanner.next();
				
				System.out.println("Input current member PW!!");
				memPw = scanner.next();
				
				Member currentMember = new Member(memId, memPw, null, null);
				
				CenterDB centerDB2 = new CenterDB();
				centerDB2.searchMember(currentMember);
				
				break;
				
			case 99:
				System.out.println("System out! Good bye~");
				systemFlag = false;
				break;
			}
			
		}
		
		scanner.close();
		
	}

}
