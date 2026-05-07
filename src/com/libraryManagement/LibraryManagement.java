package com.libraryManagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Stream;

public class LibraryManagement {
	 static final String file1 = "Library.txt";
	 static Scanner fi=new Scanner(System.in);
	 static void saveToFile(String data) {
	        try (FileWriter fw = new FileWriter(file1, true);
	             BufferedWriter bw = new BufferedWriter(fw)) {

	            bw.write(data);
	            bw.newLine();

	        } catch (IOException e) {
	            System.out.println("File writing error.");
	        }
	    }
	 
	   static void displayRecords() {
	        try (BufferedReader br = new BufferedReader(new FileReader(file1))) {

	            String line;
	            System.out.println("\n--- Book Records ---");
	            while ((line = br.readLine()) != null) {
	                System.out.println(line);
	            }

	        } catch (FileNotFoundException e) {
	            System.out.println("File not found.");
	        } catch (IOException e) {
	            System.out.println("Error reading file.");
	        }
	    }
	   
	  

	public static void main(String[] args) {
		
		 
		 Scanner sc = new Scanner(System.in);

		HashMap<Long,String> RegMem = new HashMap<>();
		HashMap<String, LocalDateTime> Ibook = new HashMap<>();
		ArrayList<String> book = new ArrayList<>();

		book.add("DSA");
		book.add("JAVA");
		book.add("OS");
		book.add("FDS");
		book.add("AI");
		
		HashMap<String, Integer> bookCount = new HashMap<>();

		bookCount.put("DSA", 3);
		bookCount.put("JAVA", 5);
		bookCount.put("OS", 2);
		bookCount.put("FDS", 4);
		bookCount.put("AI", 6);

		

		
		

		int Choice;

		do {

			System.out.println("=========LIBRARY MANAGEMENT MENU========");
			System.out.println("1.Register in library");
			System.out.println("2.Add books in Library");
			System.out.println("3.show Available books");
			System.out.println("4.Search for the book");
			System.out.println("5.Issue book");
			System.out.println("6.Show Issued books");
			System.out.println("7.Return book");
			System.out.println("8.Show book records");
			System.out.println("9.Exit.....!");

			System.out.println("Enter the choice: ");
			Choice = sc.nextInt();

			switch (Choice) {

			case 1:
				System.out.println("Register using name and Phone number");

				try {
					System.out.println("Enter your 10-digit Phone number: ");
					String phone = sc.next();
					System.out.println("Enter your name: ");
					String name = sc.next();

					if (!phone.matches("\\d{10}")) {
						throw new IllegalArgumentException("Phone number must contain exactly 10 digits.");
					}

					long Pno = Long.parseLong(phone);

					if (RegMem.containsKey(Pno)) {
						throw new Exception("This phone number is already registered!");
					}

					RegMem.put(Pno,name);
				
					System.out.println("Registered successfully!!");

				} catch (IllegalArgumentException e) {
					System.out.println(e.getMessage());
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				break;

			case 2:
				System.out.println("enter the book name to be added : ");
				 System.out.println("enter the book:");
				String Bname = sc.next();
				System.out.println("enter the count:");
				int count = sc.nextInt();
				sc.nextLine();
                
				//book.add(Bname);
				
				bookCount.put(Bname, count);
				break;

			case 3:
				System.out.println("available books ");

				for (String b : book) {
					System.out.println(b + " : " + bookCount.get(b));
				}

				break;

			case 4:
				System.out.println("Enter the book name: ");
				String Sname = sc.next();
				if (book.contains(Sname)) {
					System.out.println("book found!!");

				} else {
					System.err.println("book not found");
				}

				break;

			case 5:
				
				System.out.println("Enter your registered Phone number: ");
				long phone = sc.nextLong();
				System.out.println("Enter your name: ");
				String name = sc.next();
				if(RegMem.containsKey(phone)) {
					System.out.println("Enter the book name to be issued: ");
				    String iname = sc.next();

				    Stream.of(iname)
				          .filter(b -> book.contains(b) && bookCount.get(b) > 0)
				          .forEach(b -> {
				              bookCount.put(b, bookCount.get(b) - 1);
				              Ibook.put(b, LocalDateTime.now());
				              System.out.println("Book issued successfully on: " +
				                      LocalDateTime.now().format(
				                              DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
				          });

				    if (!book.contains(iname) || bookCount.get(iname) <= 0) {
				        System.err.println("Book not available!");
				    }
				    
				    String entry = LocalDateTime.now().format(
	                        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) +
		                    " | Name: " + name +" | Phone: "+phone+
		                    " | Purpose: " + iname+" issued";

		            // Pass data to file module
		            saveToFile(entry);
		            System.out.println(" entry added successfully.");
				}
				else {
					System.err.println("Register first !!");
				}
				
			    break;

			case 6:
				
				System.out.println("Issued books with date & time:");

			    Ibook.entrySet().stream().forEach(e -> System.out.println( "Book: " + e.getKey() + " | Issued On: " +e.getValue().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))));
				
				break;

			case 7:
				System.out.println("Enter your registered Phone number: ");
				long phone1 = sc.nextLong();
				System.out.println("Enter your name: ");
				String name1 = sc.next();
				if(RegMem.containsKey(phone1)) {
				System.out.println("Enter the book to be return: ");
				String Rbook = sc.next();

				
				if (Ibook.containsKey(Rbook)) {
				    Ibook.remove(Rbook);
				    bookCount.put(Rbook, bookCount.get(Rbook) + 1);
				    System.out.println("Book returned successfully!");
				} else {
				    System.err.println("This book was not issued!");
				}
				 String entry = LocalDateTime.now().format(
	                        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) +
		                    " | Name: " + name1 +" | Phone: "+phone1+
		                    " | Purpose: " + Rbook+" returned";

		            // Pass data to file module
		            saveToFile(entry);
		            System.out.println(" entry added successfully.");
				}
				else {
					System.err.println("Register first !!");
				}
				break;
				
			case 8:
				displayRecords();
                break;
                
			


			case 9:
				System.out.println("Exit....!!");
				break;
				
				

			default:
				System.out.println("Invalid Choice!!");
			}

		} while (Choice != 9);
		sc.close();

	}

}
