package com.java;
import java.util.*;
public class QuizGameFreshV2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();

		// Colors
		final String GREEN = "\u001B[32m";
		final String RED = "\u001B[31m";
		final String YELLOW = "\u001B[33m";
		final String CYAN = "\u001B[36m";
		final String RESET = "\u001B[0m";
		
		// Ask player name
		System.out.println("========================================");
		System.out.println(CYAN + "       🎯 WELCOME TO THE QUIZ GAME 🎯" + RESET);
		System.out.println("========================================");
		System.out.print("Enter your name: ");
		String playerName = sc.nextLine();

		System.out.println("\nHello, " + playerName + "! Let's begin your journey to become a Quiz Champion 🏆");
		System.out.println("You have 2 lifelines: Audience Poll and 50-50 (use wisely!)");
		System.out.println("No lifeline can be used on the last question.\n");

		boolean audiencePollUsed = false;
		boolean fiftyFiftyUsed = false;
		int totalEarnings = 0;

		int[] rewards = { 1000, 2000, 5000, 10000, 20000, 40000, 80000, 160000, 320000, 640000 };
		for (int q = 1; q <= 10; q++) {
			String question = "";
			String[] options = new String[4];
			int correct = 0;

			// Choose question 
			switch (q) {
			case 1:
				question = "Which company is the parent organization of YouTube?";
				options = new String[] { "1. Meta", "2. Microsoft", "3. Google", "4. Amazon" };
				correct = 3;
				break;
			case 2:
				question = "Which device is primarily used for printing documents?";
				options = new String[] { "1. Monitor", "2. Keyboard", "3. Printer", "4. Scanner" };
				correct = 3;
				break;
			case 3:
				question = "Which gas do humans exhale during respiration?";
				options = new String[] { "1. Nitrogen", "2. Carbon Dioxide", "3. Oxygen", "4. Helium" };
				correct = 2;
				break;
			case 4:
				question = "Which Indian city is known as the 'Silicon Valley of India'?";
				options = new String[] { "1. Hyderabad", "2. Pune", "3. Bengaluru", "4. Chennai" };
				correct = 3;
				break;
			case 5:
				question = "What is the shortcut key to copy selected text in a computer?";
				options = new String[] { "1. Ctrl + C", "2. Ctrl + X", "3. Ctrl + V", "4. Ctrl + P" };
				correct = 1;
				break;
			case 6:
				question = "Which element has the chemical symbol 'Na'?";
				options = new String[] { "1. Nitrogen", "2. Sodium", "3. Nickel", "4. Neon" };
				correct = 2;
				break;
			case 7:
				question = "Which programming language is mainly used for Artificial Intelligence?";
				options = new String[] { "1. Python", "2. HTML", "3. CSS", "4. PHP" };
				correct = 1;
				break;
			case 8:
				question = "In which year did India get Independence?";
				options = new String[] { "1. 1945", "2. 1947", "3. 1950", "4. 1952" };
				correct = 2;
				break;
			case 9:
				question = "Which part of a computer is called its 'brain'?";
				options = new String[] { "1. Hard Disk", "2. RAM", "3. CPU", "4. Monitor" };
				correct = 3;
				break;
			case 10:
				question = "Which planet is closest to the Sun?";
				options = new String[] { "1. Venus", "2. Mercury", "3. Earth", "4. Mars" };
				correct = 2;
				break;
			}

			// Display question
			System.out.println("\n------------------------------------");
			System.out.println("Question " + q + ": " + question);
			for (String opt : options) {
				System.out.println(opt);
			}

			// Life line option 
			if (q != 10) {
				System.out.println("5. Use Lifeline");
			}

			System.out.print("Enter your choice (1-4" + (q != 10 ? " or 5 for lifeline" : "") + "): ");
			int choice = sc.nextInt();

			// Life line is not allowed for last question
			if (q == 10 && choice == 5) {
				System.out.println(RED + "No lifelines allowed for the last question!" + RESET);
				q--;
				continue;
			}

			// Life line logic
			if (choice == 5 && q != 10) {
				System.out.println(YELLOW + "Choose Lifeline: 1. Audience Poll  2. 50-50" + RESET);
				int lifeline = sc.nextInt();

				switch (lifeline) {
				case 1:
					if (audiencePollUsed) {
						System.out.println(RED + "Audience Poll already used!" + RESET);
						q--;
						continue;
					}
					audiencePollUsed = true;
					System.out.println(YELLOW + "\n--- Audience Poll Results ---" + RESET);

					int[] perc = new int[4];
					for (int i = 0; i < 4; i++) {
						if (i == correct - 1)
							perc[i] = 50 + rand.nextInt(21); // correct gets 50–70%
						else
							perc[i] = rand.nextInt(20); // others get random small %
					}

					int total = 0;
					for (int p : perc)
						total += p;
					for (int i = 0; i < 4; i++) {
						perc[i] = (perc[i] * 100) / total;
					}

					for (int i = 0; i < 4; i++) {
						System.out.println(options[i] + " → " + perc[i] + "%");
					}
					q--;
					continue;

				case 2:
					if (fiftyFiftyUsed) {
						System.out.println(RED + "50-50 already used!" + RESET);
						q--;
						continue;
					}
					fiftyFiftyUsed = true;
					System.out.println(YELLOW + "\n50-50 Lifeline Used: Remaining options:" + RESET);
					System.out.println(options[correct - 1]);
					int wrong;
					do {
						wrong = rand.nextInt(4);
					} while (wrong == correct - 1);
					System.out.println(options[wrong]);
					q--;
					continue;

				default:
					System.out.println(RED + "Invalid lifeline choice!" + RESET);
					q--;
					continue;
				}
			}

			// To check the answer
			if (choice == correct) {
				totalEarnings += rewards[q - 1];
				System.out.println(GREEN + "✅ Correct! You won ₹" + rewards[q - 1] + RESET);
			} else {
				System.out.println(RED + "❌ Wrong Answer! Game Over!" + RESET);
				break;
			}
		}

		// 
		System.out.println("\n------------------------------------");
		System.out.println(GREEN + "Game Over! Total Winnings: ₹" + totalEarnings + RESET);
		System.out.println(GREEN + "Thank you for playing!" + RESET);
		sc.close();
	}
}
