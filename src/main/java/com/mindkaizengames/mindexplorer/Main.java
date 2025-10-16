package com.mindkaizengames.mindexplorer;

import io.nadron.app.Game;
import io.nadron.app.Session;

public class Main {
	public static void main(String[] args) {
		System.out.println("Hello world!");
		System.out.println("Nadron integration successful!");
		System.out.println("Available classes: " + Game.class.getName() + ", " + Session.class.getName());
	}
}
