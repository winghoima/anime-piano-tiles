package com.mp4.game.misc;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class DiscordMessage {
	private String message;
	private long delay;
	private static BitmapFont fontName;
	private static BitmapFont fontBlue;
	private static BitmapFont font;
	private Texture texture;
	private int getPing;
	
	public static final int NORMAL_TEXT = 0;
	public static final int YELLOW_PING = 1;
	public static final int BLUE_PING = 2;
	
	public DiscordMessage(String message, long delay, Texture t, int type) {
		this.message = message;
		this.delay = delay;
		this.texture = t;
		this.getPing = type;
	}

	public String getMessage() {
		return message;
	}

	public long getDelay() {
		return delay;
	}
	
	public Texture getTexture() {
		return texture;
	}
	
	public int getPing() {
		return getPing;
	}
	
	public static void initFont() {
		FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Uni Sans Regular.ttf"));
		FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
		
		params.size = 64;
		params.color = Color.WHITE;
		
		fontName = generator.generateFont(params);
		params.color = new Color(180f/255, 180f/255, 180f/255, 1.f);
		font = generator.generateFont(params);
		params.color = new Color(0, 0, 1f, 1.f);
		fontBlue = generator.generateFont(params);
		generator.dispose();
	}
	
	public static BitmapFont getFont() {
		return font;
	}

	public static BitmapFont getFontName() {
		
		return fontName;
	}
	
public static BitmapFont getFontBlue() {
		
		return fontBlue;
	}
	
}
