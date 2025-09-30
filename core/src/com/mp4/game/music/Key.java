package com.mp4.game.music;

import java.io.Serializable;

public class Key implements Serializable {
	private float timeStamp;
	private int keyCode;
	private boolean hold;
	private float seconds;
	
	public Key(float timeStamp, int keyCode) {
		this.timeStamp = timeStamp;
		this.keyCode = keyCode;
	}

	public boolean isHold() {
		return hold;
	}
	
	public void setHolding(float seconds) {
		hold = true;
		this.seconds = seconds;
	}

	public float getSeconds() {
		return seconds;
	}

	public float getTimeStamp() {
		return timeStamp;
	}

	public int getKeyCode() {
		return keyCode;
	}
}
