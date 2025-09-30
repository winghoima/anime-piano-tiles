package com.mp4.game;

import java.util.ArrayList;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.mp4.game.ProjectEntry;

// Please note that on macOS your application needs to be started with the -XstartOnFirstThread JVM argument
public class DesktopLauncher {
	public static void main (String[] arg) {
		ArrayList<Integer> test = new ArrayList<>();
		test.add(3);
		test.add(2);
		int[] test2 = {3,1};
		Requirements.recursiveMethod(5);
		Requirements.recursiveArray(test2, 2);
		Requirements.recursiveString("xy", 2);
		Requirements.recursiveArrayList(test, 0);
		Requirements.iterativeBinarySearch(test2, 1);
		Requirements.mergeSortArray(test2);
		Requirements.mergeSortArrayList(test);
		
		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setForegroundFPS(60);
		config.setTitle("weeb rhythm");
		
		config.setFullscreenMode(Lwjgl3ApplicationConfiguration.getDisplayMode());
		
		new Lwjgl3Application(new ProjectEntry(), config);
	}
}
