package com.mp4.game.music;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

public class MusicList {
	public static Music[] list = new Music[5];
	
	public MusicList() {
		Music suzume = Gdx.audio.newMusic(Gdx.files.internal("suzume.mp3"));
		list[0] = suzume;
	}
}
