package com.mp4.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mp4.game.misc.DiscordMessage;
import com.mp4.game.music.MusicList;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class ProjectEntry extends Game {
	private SpriteBatch batch;
	private Texture img;
	private OrthographicCamera camera;
	
	private Introduction introduction;
	private Selector selector;
	public static Play play;
	
	private AssetManager assets;
	private ShapeRenderer shapes;
	
	private BitmapFont scaryFont;
	public static BitmapFont pointsFont;
	public static BitmapFont pointLostFont;
	public static BitmapFont mehFont;
	public static BitmapFont perfectFont;
	public static BitmapFont goodFont;
	public static BitmapFont p2_font;
	public static BitmapFont myCatFont;
	
	public static BitmapFont streakFont;
	public static BitmapFont scoreFont;
	
	private MusicList musicList;
	
	@Override
	public void create () {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, 784, 432);
		
		shapes = new ShapeRenderer();
		
		
		
		assets = new AssetManager();
		assets.load("fujie.png", Texture.class);
		assets.load("hang.png", Texture.class);
		assets.load("ojisan.png", Texture.class);
		assets.load("name.png", Texture.class);
		assets.load("suzumeLogo.png", Texture.class);
		assets.load("tokyoGhoulLogo.png", Texture.class);
		assets.load("blackCloverLogo.png", Texture.class);
		assets.load("doraemonLogo.png", Texture.class);
		assets.load("opLogo.png", Texture.class);
		assets.load("demonSlayerLogo.png", Texture.class);
		assets.load("narutoLogo.png", Texture.class);
		assets.load("mhaLogo.png", Texture.class);
		assets.load("jjkLogo.png", Texture.class);
		assets.load("revengersLogo.png", Texture.class);
		assets.load("saoLogo.png", Texture.class);
		assets.load("aotLogo.png", Texture.class);
		assets.load("weeb.png", Texture.class);
		assets.load("niki.jpg", Texture.class);
		assets.load("rhythm.png", Texture.class);
		assets.load("fingerLeft.png", Texture.class);
		assets.load("fingerRight.png", Texture.class);
		assets.load("letterA.png", Texture.class);
		assets.load("letterS.png", Texture.class);
		assets.load("letterK.png", Texture.class);
		assets.load("letterL.png", Texture.class);
		assets.load("fireForceLogo.png", Texture.class);
		assets.load("letterA-bubble.png", Texture.class);
		assets.load("letterA-bubble-detail.png", Texture.class);
		assets.load("letterS-bubble.png", Texture.class);
		assets.load("letterS-bubble-detail.png", Texture.class);
		assets.load("letterL-bubble.png", Texture.class);
		assets.load("letterL-bubble-detail.png", Texture.class);
		assets.load("letterK-bubble.png", Texture.class);
		assets.load("letterK-bubble-detail.png", Texture.class);
		assets.load("rectDetail.png", Texture.class);
		
		DiscordMessage.initFont();
		
		FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("NoScary-regular.ttf"));
		FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
		params.size = 100;
		params.color = Color.WHITE;
		scaryFont = generator.generateFont(params);
		
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("WixMadeforDisplay-Medium.ttf"));
		params.size = 30;
		pointsFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("WixMadeforDisplay-Medium.ttf"));
		params.color = new Color(177f/255, 40f/255, 85f/255, 1f);
		pointLostFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("WixMadeforDisplay-Medium.ttf"));
		params.size = 30;
		params.color = new Color(180f/255, 123f/255, 0f, 1f);
		mehFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("WixMadeforDisplay-Medium.ttf"));
		params.size = 30;
		params.color = new Color(90f/255, 180f/255, 110f/255, 1f);
		goodFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("WixMadeforDisplay-Medium.ttf"));
		params.size = 30;
		params.color = new Color(90f/255, 180f/255, 225f/255, 1f);
		perfectFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("DarumadropOne-Regular.ttf"));
		params.size = 100;
		params.color = new Color(251f/255, 6f/255, 1f, 1f);
		streakFont = generator.generateFont(params);
		
		params.size = 100;
		params.color = Color.WHITE;
		myCatFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("GloriaHallelujah-Regular.ttf"));
		params.size = 100;
		params.color = new Color(1f, 1f, 1f, 1f);
		scoreFont = generator.generateFont(params);
		generator.dispose();
		
		generator = new FreeTypeFontGenerator(Gdx.files.internal("NothingYouCouldDo-Regular.ttf"));
		params.size = 80;
		params.color = new Color(1f, 1f, 1f, 1f);
		p2_font = generator.generateFont(params);
		generator.dispose();
		
		assets.finishLoading();
		System.out.println("finished");
		introduction = new Introduction(this);
		
		musicList = new MusicList();
		play = new Play(this);
		selector = new Selector(this);
		
		this.setScreen(introduction);
		
	}
	
	public MusicList getMusicList() {
		return musicList;
	}
	
	public SpriteBatch getBatch() {
		return batch;
	}
	
	public Selector getSelector() {
		return selector;
	}
	
	public BitmapFont getScaryFont() {
		return scaryFont;
	}
	
	public Texture getImg() {
		return img;
	}
	
	public ShapeRenderer getShapes() {
		return shapes;
	}

	public OrthographicCamera getCamera() {
		return camera;
	}

	public Introduction getIntroduction() {
		return introduction;
	}

	public AssetManager getAssets() {
		return assets;
	}

	@Override
	public void render () {
		super.render();
	}
	
	@Override
	public void dispose () {
		batch.dispose();
		//img.dispose();
		scaryFont.dispose();
		pointsFont.dispose();
		pointLostFont.dispose();
		mehFont.dispose();
		perfectFont.dispose();
		goodFont.dispose();
		p2_font.dispose();
		myCatFont.dispose();
		
		streakFont.dispose();
		scoreFont.dispose();
		introduction.dispose();
	}
}
