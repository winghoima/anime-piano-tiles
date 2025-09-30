package com.mp4.game.music;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.mp4.game.Play;

public class SpawnedKey {
	private int aisle;
	private float position;
	private String score;
	
	private boolean pressable;
	private boolean hold;
	
	private float position2;
	
	private boolean isActive = true;
	private Color currentColor = new Color(1,0,0,1);
	private Color deadColor = new Color(180/255f, 180/255f, 180/255f, 1f);
	
	private Color rectDetailColor = new Color(222f/225, 80f/225, 80f/225, 1f);
	
	private float originalDistance;
	private final float distanceToGetPoints = 100;
	private float distanceTraveled;
	private int currentMultiple;
	
	
	public SpawnedKey(int aisle, float position, boolean hold, float seconds/*or position if split*/, boolean pressable) {
		this.aisle = aisle;
		this.position = position;
		
		this.pressable = pressable;
		this.hold = hold;
		if (pressable) {
			this.position2 = seconds * Play.keySpeed + position;
		} else {
			this.position2 = seconds;
		}
		
		originalDistance = this.position2 - this.position;
		
	}
	
	public void unActive() {
		isActive = false;
	}
	
	
	public boolean isActive() {
		return isActive;
	}
	
	public Color getColor() {
		return currentColor;
	}
	
	public void lerpColor(float delta) {
		currentColor.lerp(deadColor, delta);
		rectDetailColor.lerp(Color.WHITE, delta);
	}
	
	public Color getRectDetailColor() {
		return rectDetailColor;
	}
	
	public boolean travelDistance(float distance) {
		distanceTraveled += distance;
		//System.out.println(distanceTraveled);
		if (currentMultiple != (int)(distanceTraveled / distanceToGetPoints)) {
			currentMultiple++;
			//System.out.println("yes");
			return true;
		}
		return false;
	}
	
	public void moveBy(float delta) {
		position -= delta;
		if (hold) {
			position2 -= delta;
		}
	}
	
	public void setPosition(float position) {
		this.position = position;
	}
	
	public void movePosition2Only(float delta) {
		position2 -= delta;
	}
	
	public float getPosition() {
		return position;
	}
	
	public float getPosition2() {
		return position2;
	}
	
	public void unPress() {
		pressable = false;
	}
	
	public boolean isHoldable() {
		return hold;
	}
	
	public boolean isPressable() {
		return pressable;
	}
	
	public int getAisle() {
		return aisle;
	}
	
	public String getScore() {
		return score;
	}
	
	
	public void changeScore(String s) {
		score = s;
	}
}
