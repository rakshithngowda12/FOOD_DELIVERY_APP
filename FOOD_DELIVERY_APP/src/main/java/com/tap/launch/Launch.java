package com.tap.launch;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOImple.MenuDAOImple;
import com.tap.DAOImple.UserDAOImple;
import com.tap.Model.Menu;
import com.tap.Model.User;

public class Launch {
	
	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		
		
		System.out.println("Enter the userId");
		int userId = scan.nextInt();
		scan.nextLine();
		
		System.out.println("Enter the userName");
		String userName = scan.nextLine();
		
		System.out.println("Enter the password");
		String password=scan.nextLine();
		
		System.out.println("Enter the email");
		String email = scan.nextLine();
		
		System.out.println("Enter the address");
		String address=scan.nextLine();
		
		System.out.println("Enter the phoneNumber");
		String phoneNumber=scan.nextLine();
		
		
		System.out.println("Enter the role");
		String role=scan.nextLine();
		
		
		User menu = new User(userName,password,email,address,phoneNumber,role);
		
		UserDAOImple dao = new UserDAOImple();
		
		int res=dao.addUser(menu);
		
		System.out.println(res);
		
		
		
		
		
//		System.out.println("Enter the Menu id");
//		int id = scan.nextInt();
//		
//		
//		MenuDAOImple menuDAOImple = new MenuDAOImple();
//		
//		Menu user = menuDAOImple.getMenu(id);
//		
//		System.out.println(user);
//		
		
		
//		MenuDAOImple menuDAOImple = new MenuDAOImple();
//		
//		List<Menu> users = menuDAOImple.getAllMenu();
//		
//		for(Menu u :users)
//		{
//			System.out.println(u);
//		}
//		
//		
		
//		
//		
//		System.out.println("Enter the Menu id");
//		int id = scan.nextInt();
//		scan.nextLine();
//		
//		MenuDAOImple menuDAOImple = new MenuDAOImple();
//		
//		Menu menu = menuDAOImple.getMenu(id);
//		
//		System.out.println(menu);
//		
//		
//		System.out.println("Enter the new Price");
//		String Price=scan.nextLine();
//		
//
//		menu.setPrice(Price);
//		
//		menuDAOImple.updateMenu(menu);
//		
//		Menu user1 = menuDAOImple.getMenu(id);
//		
//		System.out.println(user1);
//		
//		
		
		
//		System.out.println("Enter the Menu Id");
//		int id = scan.nextInt();
//		
//		
//		MenuDAOImple menuDAOImple = new MenuDAOImple();
//		
//		menuDAOImple.deleteMenu(id);
//		
////		
//		System.out.println("Enter the restaurant Id");
//		int id = scan.nextInt();
//		
//		MenuDAOImple menuDAOImple = new MenuDAOImple();
//		
//		List<Menu> users = menuDAOImple.getAllMenuByRestaurantId(id);
//		
//		for(Menu u :users)
//		{
//			System.out.println(u);
//		}
//		
		
		
		
		
	}

}
