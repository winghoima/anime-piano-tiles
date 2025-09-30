package com.mp4.game;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Date;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.SnapshotArray;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.video.VideoPlayer;
import com.badlogic.gdx.video.VideoPlayerCreator;
import com.mp4.game.music.Key;

import external_lib.GifDecoder;

public class Selector implements Screen {
	private ProjectEntry game;
	
	private int currentVideo = -1;
	
	public static String[] videoList = {"TokyoGhoul.webm", "revengersScene.webm", "fireForceScene.webm", "aotScene.webm", "blackCloverScene.webm",
										"saoScene.webm", "doraemonScene.webm", "jjkScene.webm", "opScene.webm", "demonSlayerScene.webm",
										"mhaScene.webm", "narutoScene.webm"};
	public static String[] musicList = {"tokyoMusic.mp3", "revengersMusic.mp3", "fireForceMusic.mp3", "aotMusic.mp3", "blackCloverMusic.mp3",
										"saoMusic.mp3", "doraemonMusic.mp3", "jjkMusic.mp3", "opMusic.mp3", "demonSlayerMusic.mp3",
										"mhaMusic.mp3", "narutoMusic.mp3"};
	public static String[] logoList = {"tokyoGhoulLogo.png", "revengersLogo.png", "fireForceLogo.png", "aotLogo.png", "blackCloverLogo.png",
									   "saoLogo.png", "doraemonLogo.png", "jjkLogo.png", "opLogo.png", "demonSlayerLogo.png",
									   "mhaLogo.png", "narutoLogo.png"};
	public static float[] speeds = {700, 700, 700, 700, 700,
									700, 700, 700, 700, 700,
									800, 800};
	
	public static VideoPlayer[] videoPlayer = new VideoPlayer[videoList.length];
	public static Music[] music = new Music[musicList.length];
	public static ArrayList<Key>[] keyLists = (ArrayList<Key>[]) new ArrayList[videoList.length];
	
	private int currentPlaying = 0;
	
	private SpriteBatch batch;
	private Stage stage;
	
	private Table selectionTable;
	private Table descTable;
	private Table screenTable;
	
	private ScrollPane scroll;
	private ImageButton currentPressed;
	
	Animation<TextureRegion> anime2;
	Animation<TextureRegion> anime1;
	
	Image anime2Image = new Image();
	Image anime1Image = new Image();
	
	Texture fingerLeft;
	Texture fingerRight;
	
	float gifElapsed;
	
	long showTime;
	
	public Selector(ProjectEntry g) {
		game = g;
		stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), g.getCamera()));
		batch = new SpriteBatch();
		
		for(int i = 0; i < videoList.length; i++) {
			
			try {
				FileInputStream fis = new FileInputStream(i + ".ser");
				ObjectInputStream ois = new ObjectInputStream(fis);
				
				keyLists[i] = (ArrayList<Key>) ois.readObject();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		for(int i = 0; i < videoList.length; i++) {
			videoPlayer[i] = VideoPlayerCreator.createVideoPlayer();
			try {
				videoPlayer[i].play(Gdx.files.internal(videoList[i]));
				music[i] = Gdx.audio.newMusic(Gdx.files.internal(musicList[i]));
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			music[i] = Gdx.audio.newMusic(Gdx.files.internal(musicList[i]));
		}
		
		anime2 = GifDecoder.loadGIFAnimation(Animation.PlayMode.LOOP, Gdx.files.internal("anime2.gif").read());
		anime1 = GifDecoder.loadGIFAnimation(Animation.PlayMode.LOOP, Gdx.files.internal("anime1.gif").read());
		
		selectionTable = new Table();
		descTable = new Table();
		screenTable = new Table();
		
		
		//screenTable.debug();
		screenTable.setFillParent(true);
		
		
		//descTable.debug();
		Label.LabelStyle labelStyle = new Label.LabelStyle();
		labelStyle.font = game.getScaryFont();
		labelStyle.fontColor = Color.WHITE;
		
		Pixmap bgPixmap = new Pixmap(1,1, Pixmap.Format.RGB565);
		bgPixmap.setColor(Color.RED);
		bgPixmap.fill();
		
		for(int i = 0; i < logoList.length; i++) {
			ImageButton x = new ImageButton(new TextureRegionDrawable((Texture)game.getAssets().get(logoList[i])));
			
			selectionTable.add(x).width(900).row();
		}
		
		
		scroll = new ScrollPane(selectionTable);
		scroll.setFlickScroll(false);
		scroll.setFlingTime(0.1f);
		
		//screenTable.add(descTable).expand();
		
		Image weeb = new Image((Texture)game.getAssets().get("weeb.png"));
		Image rhythm = new Image((Texture)game.getAssets().get("rhythm.png"));
		
		Table row1 = new Table();
		Table row2 = new Table();
		
		screenTable.add(row1).top();
		screenTable.pad(30f);
		screenTable.add(scroll).expand().height(800f);
		screenTable.add(row2).top();
		
		row1.add(weeb).row();
		row1.add(anime2Image);
		row2.add(rhythm).row();
		row2.add(anime1Image);
		//row1.debug();
		
		//screenTable.add(anime2Image);
		//descTable.setFillParent(true);
		//descTable.setPosition(0, 0);
		//descTable.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		
		descTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture(bgPixmap))));
		
		
		
		Label nameLabel = new Label("Name:", labelStyle);
	    
		bgPixmap.dispose();
		
		descTable.add(nameLabel);
		
		stage.addActor(screenTable);
		fingerLeft = game.getAssets().get("fingerLeft.png");
		fingerRight = game.getAssets().get("fingerRight.png");
		
	}
	
	@Override
	public void show() {
		Gdx.input.setInputProcessor(stage);
		
		SnapshotArray<Actor> children = selectionTable.getChildren();
		Actor[] buttons = children.begin();
		for(int i = 0, n = children.size; i < n; i++) {
			final ImageButton button = (ImageButton)buttons[i];
			final int tempI = i;
			button.addListener(new ClickListener() {
				@Override
				public void clicked(InputEvent event, float x, float y){
					game.play.initiate(tempI);
					game.setScreen(game.play);
			    }
				@Override
				public void enter (InputEvent event, float x, float y, int pointer, @Null Actor fromActor) {
					currentPressed = button;
				}
				@Override
				public void exit (InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
					//currentPressed = null;
				}
			});
		}
		children.end();
		Gdx.gl20.glLineWidth(5f);
		stage.setScrollFocus(scroll);
		showTime = new Date().getTime();
	}

	@Override
	public void render(float delta) {
		gifElapsed += delta;
		Gdx.gl.glClearColor(90f/255, 226f/255, 1f, 1);
		
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		
		anime2Image.setDrawable(new TextureRegionDrawable(new TextureRegion(anime2.getKeyFrame(gifElapsed))));
		anime1Image.setDrawable(new TextureRegionDrawable(new TextureRegion(anime1.getKeyFrame(gifElapsed))));
		
		
		if (currentPressed != null) {
			Vector2 screenPosition = currentPressed.localToScreenCoordinates(new Vector2(0f,0f));
			if (screenPosition.y < (selectionTable.localToScreenCoordinates(new Vector2(0f, 0f)).y + screenTable.getHeight())) {
				game.getShapes().setProjectionMatrix(game.getCamera().combined);
				
				game.getShapes().begin(ShapeType.Line);
					game.getShapes().setColor(Color.RED);
					game.getShapes().rect(screenPosition.x, Gdx.graphics.getHeight() - screenPosition.y, currentPressed.getWidth(), currentPressed.getHeight());
				game.getShapes().end();
				
				game.getBatch().setProjectionMatrix(game.getCamera().combined);
				
				game.getBatch().begin();
					game.getBatch().draw(fingerLeft, screenPosition.x - currentPressed.getHeight(), Gdx.graphics.getHeight() - screenPosition.y, currentPressed.getHeight(), currentPressed.getHeight()/2);
					game.getBatch().draw(fingerRight, screenPosition.x + currentPressed.getWidth(), Gdx.graphics.getHeight() - screenPosition.y, currentPressed.getHeight(), currentPressed.getHeight()/2);
				game.getBatch().end();
			}
		}
		
		
		stage.act(delta);
		stage.draw();
		
		Gdx.gl.glEnable(GL20.GL_BLEND);
		Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
		
		long elapsedShowTime = new Date().getTime() - showTime;
		if (elapsedShowTime < 3000) {
			float whiteness = (3000 - elapsedShowTime)/3000f;
			game.getShapes().begin(ShapeType.Filled);
				game.getShapes().setColor(new Color(1f, 1f, 1f, whiteness));
				game.getShapes().rect(0,0,Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
			game.getShapes().end();
		}
		
		Gdx.gl.glDisable(GL20.GL_BLEND);
	}

	@Override
	public void resize(int width, int height) {
		
	}

	@Override
	public void pause() {
		
	}

	@Override
	public void resume() {
		
	}

	@Override
	public void hide() {
		
	}

	@Override
	public void dispose() {
		batch.dispose();
		for(int i = 0; i < musicList.length; i++) {
			videoPlayer[i].dispose();
			music[0].dispose();
		}
		stage.dispose();
	}

}
