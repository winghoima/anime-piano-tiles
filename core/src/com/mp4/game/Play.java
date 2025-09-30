package com.mp4.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

import javax.swing.GroupLayout.Alignment;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.video.VideoPlayer;
import com.badlogic.gdx.video.VideoPlayerCreator;
import com.mp4.game.music.Key;
import com.mp4.game.music.SpawnedKey;
//TODO: MAKE ALL FOUND INSTANCES " FALSE "
public class Play implements Screen, InputProcessor {

	private ProjectEntry game;
	
	private Music currentMusic;
	private VideoPlayer currentVideo;
	
	private Table screenTable;
	private Image videoImage;
	
	private VideoPlayer bufferingVideo;
	
	private int musicIndex;
	
	
	private Stage stage;
	private Stage stage2;
	private boolean editing;
	
	private ArrayList<Key> keys;
	private ArrayList<SpawnedKey> keysSpawned = new ArrayList<SpawnedKey>();
	private int currentKey = 0;
	private int keysPressed = 0;
	private boolean leaving;
	
	public static float keySpeed = 700;
	
	private long delay;
	private long startTime;
	private boolean musicStarted;
	
	private AtomicInteger pressedA = new AtomicInteger(0);
	private AtomicInteger pressedS = new AtomicInteger(0);
	private AtomicInteger pressedK = new AtomicInteger(0);
	private AtomicInteger pressedL = new AtomicInteger(0);
	
	
	private Color currentColorA = new Color(0.13f, 0.13f, 0.13f, 0.13f);
	private Color desiredColorA;
	private long expireTimeColorA;
	
	private Color currentColorS = new Color(0.18f, 0.18f, 0.18f, 18f);
	private Color desiredColorS;
	private long expireTimeColorS;
	
	private Color currentColorK = new Color(0.18f, 0.18f, 0.18f, 18f);
	private Color desiredColorK;
	private long expireTimeColorK;
	
	private Color currentColorL = new Color(0.13f, 0.13f, 0.13f, 0.13f);
	private Color desiredColorL;
	private long expireTimeColorL;
	
	private Label streakLabel;
	private float currentStreakAlpha = 1f;
	private float streakX;
	private float streakY;
	private int currentStreak = 0;
	private int highestStreak = 0;
	
	private int points;
	private float correctPressed;
	private GlyphLayout accuracyTemp = new GlyphLayout();
	
	
	private final short idPerfect = 1; private Color colorPerfect = new Color(90f/255, 180f/255, 225f/255, 1f);
	private final short idGood = 2; private Color colorGood = new Color(90f/255, 180f/255, 110f/255, 1f);
	private final short idMeh = 3; private Color colorMeh = new Color(180f/255, 123f/255, 0f, 1f);
	private final short idMissed = 4; private Color colorMissed = new Color(150f/255, 32f/255, 35f/255, 1f);
	private final short idLate = 5;
	
	private Key previousKeyHeldA; private long keyHeldTimeA; private SpawnedKey currentHoldingA;
	private Key previousKeyHeldS; private long keyHeldTimeS; private SpawnedKey currentHoldingS;
	private Key previousKeyHeldK; private long keyHeldTimeK; private SpawnedKey currentHoldingK;
	private Key previousKeyHeldL; private long keyHeldTimeL; private SpawnedKey currentHoldingL;
	
	private boolean holdingATemp = false;
	private boolean holdingSTemp = false;
	private boolean holdingKTemp = false;
	private boolean holdingLTemp = false;
	
	private long leaveTime;
	private final float timeToLeave = 2000;
	
	private String finalAccuracy;
	
	//private Sound hitSound;
	
	private final float HOLD_THRESHOLD = .4f;
	
	
	private boolean phaseTwo;
	private Table phaseTwoTable;
	private Label p2_accuracyLabel; private String p2_accuracyIntended = "accuracy: ";
	private Label p2_streakLabel; private String p2_streakIntended = "streak: ";
	private Label p2_highestStreakLabel; private String p2_highestStreakIntended = "highest streak: ";
	private Label p2_message; private String p2_messageIntended = "do whatever with this information";
	
	private Label p2_accuracyLabel_value;
	private Label p2_streakLabel_value;
	private Label p2_highestStreakLabel_value;
	private Label p2_message_value;
	
	private final long timeTypewrite = 500;
	private final long delayTypewrite = 40;
	private final long digestTypewrite = 2000;
	private int currentRow = 1;
	private long doTypewrite;
	
	private String p2_accuracyCurrent = "";
	private String p2_streakCurrent = "";
	private String p2_highestStreakCurrent = "";
	private String p2_messageCurrent = "";
	
	private String p2_accuracyValueCurrent = "";
	private String p2_streakValueCurrent = "";
	private String p2_highestValueStreakCurrent = "";
	
	private boolean leaving2;
	private long leaving2Time;
	private final float leaving2Wait = 2000;
	
	public Play(ProjectEntry g) {
		game = g;
		
		//hitSound = Gdx.audio.newSound(Gdx.files.internal("hitSound.mp3"));
		
		screenTable = new Table();
		screenTable.setFillParent(true);
		
		videoImage = new Image();
		
		
		screenTable.add().width(200f);
		screenTable.add(videoImage).expand();
		screenTable.add().width(200f);
		screenTable.row();
		screenTable.add();
		screenTable.add().height(120f);
		screenTable.add();

		//screenTable.debug();
		
		LabelStyle labelStyle = new LabelStyle();
		labelStyle.font = game.streakFont;
		streakLabel = new Label("", labelStyle);
		
		stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), g.getCamera()));
		stage2 = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), g.getCamera()));
		stage.addActor(screenTable);
		stage.addActor(streakLabel);
		
		phaseTwoTable = new Table();
		phaseTwoTable.setFillParent(true);
		
		labelStyle.font = game.p2_font;
		p2_accuracyLabel = new Label("", labelStyle);
		p2_streakLabel = new Label("", labelStyle);
		p2_highestStreakLabel = new Label("", labelStyle);
		p2_message = new Label("", labelStyle);
		
		p2_accuracyLabel_value = new Label("", labelStyle);
		p2_streakLabel_value = new Label("", labelStyle);
		p2_highestStreakLabel_value = new Label("", labelStyle);
		p2_message_value = new Label("", labelStyle);
		
		p2_accuracyLabel.setAlignment(Align.right);
		p2_streakLabel.setAlignment(Align.right);
		p2_highestStreakLabel.setAlignment(Align.right);
		p2_message.setAlignment(Align.center);
		
		p2_accuracyLabel_value.setAlignment(Align.left);
		p2_streakLabel_value.setAlignment(Align.left);
		p2_highestStreakLabel_value.setAlignment(Align.left);
		
		phaseTwoTable.add(p2_message).colspan(2).width(p2_message.getPrefWidth()).row();
		
		phaseTwoTable.add(p2_accuracyLabel).width(p2_accuracyLabel.getPrefWidth());
		phaseTwoTable.add(p2_accuracyLabel_value).width(p2_accuracyLabel_value.getPrefWidth()).row();
		
		phaseTwoTable.add(p2_streakLabel).width(p2_streakLabel.getPrefWidth());
		phaseTwoTable.add(p2_streakLabel_value).width(p2_streakLabel_value.getPrefWidth()).row();
		
		phaseTwoTable.add(p2_highestStreakLabel).width(p2_highestStreakLabel.getPrefWidth());
		phaseTwoTable.add(p2_highestStreakLabel_value).width(p2_highestStreakLabel_value.getPrefWidth());
		
		
		
		stage2.addActor(phaseTwoTable);
		
		//phaseTwoTable.debug();
		
		
	}
	
	public void reset() {
		keysSpawned.clear();
		currentKey = 0;
		keysPressed = 0;
		delay = 0;
		startTime = 0;
		musicStarted = false;

		pressedA.set(0);
		pressedS.set(0);
		pressedK.set(0);
		pressedL.set(0);

		expireTimeColorA = 0;
		expireTimeColorS = 0;
		expireTimeColorK = 0;
		expireTimeColorL = 0;

		currentStreakAlpha = 1f;

		currentStreak = 0;
		highestStreak = 0;

		points = 0;
		correctPressed = 0;

		previousKeyHeldA = null;
		previousKeyHeldS = null;
		previousKeyHeldK = null;
		previousKeyHeldL = null;

		keyHeldTimeA = 0;
		keyHeldTimeS = 0;
		keyHeldTimeK = 0;
		keyHeldTimeL = 0;

		currentHoldingA = null;
		currentHoldingS = null;
		currentHoldingK = null;
		currentHoldingL = null;

		holdingATemp = false;
		holdingSTemp = false;
		holdingKTemp = false;
		holdingLTemp = false;
		
		p2_accuracyLabel.setText(null);
		p2_streakLabel.setText(null);
		p2_highestStreakLabel.setText(null);
		p2_message.setText(null);
		
		p2_accuracyLabel_value.setText(null);
		p2_streakLabel_value.setText(null);
		p2_highestStreakLabel_value.setText(null);
		p2_message_value.setText(null);
		
		p2_accuracyCurrent = "";
		p2_streakCurrent = "";
		p2_highestStreakCurrent = "";
		p2_messageCurrent = "";
		
		p2_accuracyValueCurrent = "";
		p2_streakValueCurrent = "";
		p2_highestValueStreakCurrent = "";
		
		doTypewrite = 0;
		currentRow = 1;
		
		leaving2 = false;
		leaving2Time = 0;
		
	}
	
	private long calculateSpawnTime() {
		return (long)(keys.get(currentKey).getTimeStamp() * 1000 + delay - (Gdx.graphics.getHeight() - 100f)/keySpeed * 1000);
	}
	
	private void spawnPoint(int points, int aisle, String suffix, BitmapFont font) {
		float randX = (float)(Math.random() * 40);
		float randY = (float)(Math.random() * 40);
		Label labelActor = null;
		LabelStyle labelStyle = new LabelStyle();
		this.points += points;
		if (points >= 0) {
			labelStyle.font = font;
			labelActor = new Label(suffix + " +" + points, labelStyle);
		} else {
			labelStyle.font = font;
			labelActor = new Label(suffix + " -" + -points, labelStyle);
		}
		
		
		stage.addActor(labelActor);
		
		float aislePosition = 0;
		if (aisle == 2) {
			aislePosition = 100;
		} else if(aisle == 3) {
			aislePosition = Gdx.graphics.getWidth() - 220;
		} else if (aisle == 4) {
			aislePosition = Gdx.graphics.getWidth() - 120;
		}
		
		labelActor.setPosition(aislePosition + randX, 100f + randY);
		labelActor.addAction(Actions.sequence(Actions.parallel(Actions.moveBy(0f, 100f, .5f), Actions.fadeOut(.5f)), Actions.removeActor()));
		
	}
	
	private void leave() {
		leaveTime = new Date().getTime() + (long)timeToLeave;
		leaving = true;
		currentMusic.stop();
		//currentVideo.dispose();
		Selector.videoPlayer[musicIndex] = bufferingVideo;
		
		if (editing) {
			try{
			
			    FileOutputStream writeData = new FileOutputStream(musicIndex + ".ser");
			    ObjectOutputStream writeStream = new ObjectOutputStream(writeData);
	
			    writeStream.writeObject(keys);
			    writeStream.flush();
			    writeStream.close();
	
			}catch (IOException e) {
			    e.printStackTrace();
			}
		}
		
	}
	
	public void initiate(int index) {
		musicIndex = index;
		keySpeed = game.getSelector().speeds[index];
		this.editing = !new File(index + ".ser").isFile();
		if (!editing) {
			keys = Selector.keyLists[musicIndex];
			
			delay = Math.max(0, -(long)((keys.get(0).getTimeStamp() - (Gdx.graphics.getHeight() - 100f)/keySpeed) * 1000));
		} else {
			keys = new ArrayList<>();
		}
		
	}
	
	@Override
	public void show() {
		Gdx.input.setInputProcessor(this);
		leaving = false;
		phaseTwo = false;
		startTime = new Date().getTime();
		videoImage.setDrawable(null);
		streakLabel.setText(null);
		
		try {
			bufferingVideo = VideoPlayerCreator.createVideoPlayer();
			bufferingVideo.play(Gdx.files.internal(Selector.videoList[musicIndex]));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		currentMusic = Selector.music[musicIndex];
		currentVideo = Selector.videoPlayer[musicIndex];
		
		currentMusic.setPosition(0);
		
		p2_accuracyLabel.setText("");
		p2_streakLabel.setText("");
		p2_highestStreakLabel.setText("");
		p2_message.setText("");
		
		
	}

	private void startMusic() {
		currentMusic.play();
		//currentMusic.
	}
	
	

	
	
	private void leave2() {
		leaving2 = true;
		leaving2Time = new Date().getTime() + (long)leaving2Wait;
	}
	public void phaseTwo(long nowTime) {
		phaseTwo = true;
		Gdx.gl.glClearColor(0f, 0f, 0f, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		stage2.act();
		stage2.draw();
		if (nowTime > doTypewrite) {
			System.out.println(currentRow);
			switch (currentRow) {	
			case 1:
				if (!p2_messageCurrent.equals(p2_messageIntended)) {
					p2_messageCurrent += p2_messageIntended.charAt(p2_messageCurrent.length());
					p2_message.setText(p2_messageCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else {
					doTypewrite = nowTime + timeTypewrite;
					currentRow = 2;
				}
				break;
			case 2:
				if (!p2_accuracyCurrent.equals(p2_accuracyIntended)) {
					p2_accuracyCurrent += p2_accuracyIntended.charAt(p2_accuracyCurrent.length());
					p2_accuracyLabel.setText(p2_accuracyCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else if(!p2_accuracyValueCurrent.equals(finalAccuracy)) {
					p2_accuracyValueCurrent += finalAccuracy.charAt(p2_accuracyValueCurrent.length());
					p2_accuracyLabel_value.setText(p2_accuracyValueCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else {
					doTypewrite = nowTime + timeTypewrite;
					currentRow = 3;
				}
				break;
			case 3:
				String streak = String.valueOf(currentStreak);
				if (!p2_streakCurrent.equals(p2_streakIntended)) {
					p2_streakCurrent += p2_streakIntended.charAt(p2_streakCurrent.length());
					p2_streakLabel.setText(p2_streakCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else if(!p2_streakValueCurrent.equals(streak)) {
					p2_streakValueCurrent += streak.charAt(p2_streakValueCurrent.length());
					p2_streakLabel_value.setText(p2_streakValueCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else {
					doTypewrite = nowTime + timeTypewrite;
					currentRow = 4;
				}
				break;
			case 4:
				String higheststreak = String.valueOf(highestStreak);
				if (!p2_highestStreakCurrent.equals(p2_highestStreakIntended)) {
					p2_highestStreakCurrent += p2_highestStreakIntended.charAt(p2_highestStreakCurrent.length());
					p2_highestStreakLabel.setText(p2_highestStreakCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else if(!p2_highestValueStreakCurrent.equals(higheststreak)) {
					p2_highestValueStreakCurrent += higheststreak.charAt(p2_highestValueStreakCurrent.length());
					p2_highestStreakLabel_value.setText(p2_highestValueStreakCurrent);
					doTypewrite = nowTime + delayTypewrite;
				} else {
					doTypewrite = nowTime + digestTypewrite;
					currentRow = 5;

				}
				break;
			case 5:
				if (!leaving2) leave2();
				Gdx.gl.glEnable(GL20.GL_BLEND);
				Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
				float alpha = Math.min(1f, ((long)leaving2Wait - leaving2Time + nowTime)/leaving2Wait);
				game.getShapes().begin(ShapeType.Filled);
				game.getShapes().setColor(1f, 1f, 1f, alpha);
				game.getShapes().rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
				game.getShapes().end();
				System.out.println(alpha);
				if (alpha >= 1f) {
					currentRow = 6;
					reset();
					game.setScreen(game.getSelector());
				}
			}
			
		}
	}
	
	private int convertKeyToAisle(int keyCode) {
		switch(keyCode) {
		case Keys.A:
			return 1;
		case Keys.S:
			return 2;
		case Keys.K:
			return 3;
		case Keys.L:
			return 4;
		}
		return -1;
	}
	
	private void congratulate(int id, int aisle) {
		Color desiredColor = null;
		long nowTime = new Date().getTime();
		int points = 0;
		String suffix = "";
		keysPressed++;
		if (id < idMissed) {
			highestStreak = Math.max(highestStreak, ++currentStreak);
			currentStreakAlpha = 1f;
			streakX = (float)(Math.random() * (Gdx.graphics.getWidth() - 500) + 200);
			streakY = (float)(Math.random() * (Gdx.graphics.getHeight() - 200));
			streakLabel.setText(currentStreak + "x");
			streakLabel.setPosition(streakX, streakY);
			
			
			correctPressed++;
		} else {
			currentStreak = 0;
		}
		BitmapFont tempFont = game.pointLostFont;
		
		switch(id) {
			case idPerfect:
				desiredColor = colorPerfect;
				points = (int)(Math.random() * 6) + 10;
				suffix = "perfect\n";
				tempFont = game.perfectFont;
				break;
			case idGood:
				desiredColor = colorGood;
				points = (int)(Math.random() * 6) + 5;
				suffix = "good\n";
				tempFont = game.goodFont;
				break;
			case idMeh:
				desiredColor = colorMeh;
				points = (int)(Math.random() * 6);
				suffix = "meh\n";
				tempFont = game.mehFont;
				break;
			case idMissed:
				desiredColor = colorMissed;
				points = -(int)(Math.random() * 8) - 3;
				suffix = "missed\n";
				tempFont = game.pointLostFont;
				break;
		}
		
		switch(aisle) {
		case 1:
			desiredColorA = desiredColor;
			expireTimeColorA = nowTime + 100;
			spawnPoint(points, 1, suffix, tempFont);
			break;
		case 2:
			desiredColorS = desiredColor;
			expireTimeColorS = nowTime + 100;
			spawnPoint(points, 2, suffix, tempFont);
			break;
		case 3:
			desiredColorK = desiredColor;
			expireTimeColorK = nowTime + 100;
			spawnPoint(points, 3, suffix, tempFont);
			break;
		case 4:
			desiredColorL = desiredColor;
			expireTimeColorL = nowTime + 100;
			spawnPoint(points, 4, suffix, tempFont);
			break;
		}
	
	//	tempFont.dispose();
	}
	
	@Override
	public void render(float delta) {
		long nowTime = new Date().getTime();
		Gdx.gl.glClearColor(0f, 0f, 0f, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		if (!phaseTwo) {
			if (nowTime - startTime >= delay) {
				
				if (!musicStarted) {
					musicStarted = true;
					startMusic();
				}
				
				currentVideo.update();
				//System.out.println(currentVideo.isPlaying());
				if (!leaving && currentVideo.isPlaying()) {
					videoImage.setDrawable(new TextureRegionDrawable(new TextureRegionDrawable(new TextureRegion(currentVideo.getTexture()))));
	//				
					//videoImage.setScaling(Scaling.fit);
	//				float scale = (Gdx.graphics.getWidth() - 400)/videoImage.getWidth();
	//				if (videoImage.getHeight() * scale > Gdx.graphics.getHeight() - 400) {
	//					scale = (Gdx.graphics.getHeight()-200)/videoImage.getHeight();
	//					//System.out.println(Gdx.graphics.getHeight()-200);
	//				}
	//				//videoImage.setsc
	//				
	//				videoCell.setActorHeight(videoImage.getHeight() * scale);
	//				videoCell.setActorWidth(videoImage.getWidth() * scale);
					//videoImage.setScale(scale);
					
				} else if (!leaving) {
					leave();
				}
				
				
				
			}
			
			if (!editing && currentKey < keys.size() && nowTime >= calculateSpawnTime() + startTime) {
				keysSpawned.add(new SpawnedKey(convertKeyToAisle(keys.get(currentKey).getKeyCode()), Gdx.graphics.getHeight(), keys.get(currentKey).isHold(), keys.get(currentKey).getSeconds(), true));
				currentKey++;
			}
			for (int i = keysSpawned.size() - 1; i >= 0; i--) {
				SpawnedKey key = keysSpawned.get(i);
				key.moveBy(keySpeed * delta);
				float distance = key.getPosition() + 50 - 160;
				if (distance < -100) {
					key.unPress();
				}
			}
			if (currentStreakAlpha > 0) {
				currentStreakAlpha = (float) Math.max(0, currentStreakAlpha - delta);
				streakLabel.addAction(Actions.alpha(currentStreakAlpha));
				streakLabel.addAction(Actions.moveBy(0, 100 * delta));
			}
			
			game.getShapes().begin(ShapeType.Filled);
			game.getShapes().setColor(new Color(0.05f, 0.05f, 0.05f, 1f));
			game.getShapes().rect(0, 0, 100f, Gdx.graphics.getHeight());
			game.getShapes().rect(Gdx.graphics.getWidth()-100f, 0, 100f, Gdx.graphics.getHeight());
			game.getShapes().setColor(new Color(0.1f, 0.1f, 0.1f, 1f));
			game.getShapes().rect(100f, 0, 100f, Gdx.graphics.getHeight());
			game.getShapes().rect(Gdx.graphics.getWidth()-200f, 0, 100f, Gdx.graphics.getHeight());
			
			if (nowTime > expireTimeColorA || desiredColorA == null) {
				currentColorA.lerp(0.13f, 0.13f, 0.13f, 1f, .2f);
			} else {
				currentColorA.lerp(desiredColorA, .2f);
			}
			
			if (nowTime > expireTimeColorS || desiredColorS == null) {
				currentColorS.lerp(0.18f, 0.18f, 0.18f, 1f, .2f);
			} else {
				currentColorS.lerp(desiredColorS, .2f);
			}
			
			if (nowTime > expireTimeColorK || desiredColorK == null) {
				currentColorK.lerp(0.18f, 0.18f, 0.18f, 1f, .2f);
			} else {
				currentColorK.lerp(desiredColorK, .2f);
			}
			
			if (nowTime > expireTimeColorL || desiredColorL == null) {
				currentColorL.lerp(0.13f, 0.13f, 0.13f, 1f, .2f);
			} else {
				currentColorL.lerp(desiredColorL, .2f);
			}
			
			game.getShapes().setColor(currentColorA); //new Color(0.13f, 0.13f, 0.13f, 0.13f)
			game.getShapes().rect(0, 100f, 100f, 120f); //A
			game.getShapes().setColor(currentColorL);
			game.getShapes().rect(Gdx.graphics.getWidth()-100f, 100f, 100f, 120f);//L
			game.getShapes().setColor(currentColorS); //new Color(0.18f, 0.18f, 0.18f, 18f)
			game.getShapes().rect(100f, 100f, 100f, 120f); //S
			game.getShapes().setColor(currentColorK);
			game.getShapes().rect(Gdx.graphics.getWidth()-200f, 100f, 100f, 120f); //K
			
			for (int i = 0; i < keysSpawned.size(); i++) {
				SpawnedKey key = keysSpawned.get(i);
				if (key.isHoldable()) {
					game.getShapes().setColor(key.getColor());
					switch (key.getAisle()) {
					case 1:
						game.getShapes().rect(30, key.getPosition()+50, 40, key.getPosition2() - key.getPosition());
						break;
					case 2:
						game.getShapes().rect(130, key.getPosition()+50, 40, key.getPosition2() - key.getPosition());
						break;
					case 3:
						game.getShapes().rect(Gdx.graphics.getWidth() - 200 + 30, key.getPosition() + 50, 40 , key.getPosition2() - key.getPosition());
						break;
					case 4:
						game.getShapes().rect(Gdx.graphics.getWidth() - 100 + 30, key.getPosition() + 50, 40 , key.getPosition2() - key.getPosition());
						break;
					}
				}
			}
			
			game.getShapes().end();
			
			game.getBatch().begin();
			
			for (int i = 0; i < keysSpawned.size(); i++) {
				SpawnedKey key = keysSpawned.get(i);
				
				if (key.isHoldable()) {
					Texture fillerTemp = game.getAssets().get("rectDetail.png", Texture.class);
					fillerTemp.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
					TextureRegion filler = new TextureRegion(game.getAssets().get("rectDetail.png", Texture.class), 40, (int)(key.getPosition2() - key.getPosition()) );
					
					game.getBatch().setColor(key.getRectDetailColor());
					
					switch (key.getAisle()) {
					case 1:
						game.getBatch().draw(filler, 30, key.getPosition()+50);
						//game.getBatch().draw
						//game.getBatch().draw(filler, 30, key.getPosition()+50, 40, key.getPosition2() - key.getPosition());
						break;
					case 2:
						game.getBatch().draw(filler, 130, key.getPosition()+50, 40, key.getPosition2() - key.getPosition());
						break;
					case 3:
						game.getBatch().draw(filler, Gdx.graphics.getWidth() - 200 + 30, key.getPosition() + 50, 40 , key.getPosition2() - key.getPosition());
						break;
					case 4:
						game.getBatch().draw(filler, Gdx.graphics.getWidth() - 100 + 30, key.getPosition() + 50, 40 , key.getPosition2() - key.getPosition());
						break;
					}
					
				}
			}
			
			game.getBatch().setColor(Color.WHITE);
			
			boolean foundA = false;
			boolean foundS = false;
			boolean foundK = false;
			boolean foundL = false;
			
			boolean holdingA = false;
			boolean holdingS = false;
			boolean holdingK = false;
			boolean holdingL = false;
			
			int tempA = pressedA.get();
			int tempS = pressedS.get();
			int tempK = pressedK.get();
			int tempL = pressedL.get();
			
			
			
			for (int i = keysSpawned.size() - 1; i >= 0; i--) {
				SpawnedKey key = keysSpawned.get(i);
				if (!key.isPressable()) {
					key.lerpColor(.08f);
				}
			}
			
			for(int i = keysSpawned.size() - 1; i >= 0; i--) {
				SpawnedKey key = keysSpawned.get(i);
				float distance = Math.abs(key.getPosition() + 50 - 160);
				switch (key.getAisle()) {
				case 1:
					if (key.isPressable() && !foundA && tempA > 0) {
						//if (distance <= 100f) {
							foundA = true;
							if (distance <= 50f) {
								
								
								if (key.isHoldable()) {
									if (!holdingATemp || key.travelDistance(delta * keySpeed)) {
										//System.out.println(holdingA);
										congratulate(idPerfect, 1);
									}
									key.setPosition(160 - 50);
									holdingA = true;
									currentHoldingA = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										
										holdingA = false;
									}
								}
								else {
									congratulate(idPerfect, 1);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 80f) {
								
								
								if (key.isHoldable()) {
									if (!holdingATemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idGood, 1);
									}
									key.setPosition(160 - 50);
									holdingA = true;
									currentHoldingA = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingA = false;
									}
								}
								else {
									congratulate(idGood, 1);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 100f) {
								
	
								if (key.isHoldable()) {
									if (!holdingATemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idMeh, 1);
									}
									key.setPosition(160 - 50);
									holdingA = true;
									currentHoldingA = key;
									if (key.getPosition2() < 230) {
										
										key.unActive();
										keysSpawned.remove(i);
										holdingA = false;
									}
								}
								else {
									congratulate(idMeh, 1);
									keysSpawned.remove(i);
								}
								
							} else {
								foundA = false;
							}
						//}
					}
					if (key.isHoldable()) {
						game.getBatch().setColor(key.getColor());
						game.getBatch().draw(game.getAssets().get("letterA-bubble.png", Texture.class), 0, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterA-bubble.png", Texture.class), 0, key.getPosition2(), 100f, 100f);
						game.getBatch().setColor(Color.WHITE);
						game.getBatch().draw(game.getAssets().get("letterA-bubble-detail.png", Texture.class), 0, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterA-bubble-detail.png", Texture.class), 0, key.getPosition2(), 100f, 100f);
					} else {
						game.getBatch().draw(game.getAssets().get("letterA.png", Texture.class), 0, key.getPosition(), 100f, 100f);
					}
					break;
				case 2:
					if (key.isPressable() && !foundS && tempS > 0) {
						if (distance <= 100f) {
							foundS = true;
							if (distance <= 50f) {
								
								
								if (key.isHoldable()) {
									if (!holdingSTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idPerfect, 2);
									}
									key.setPosition(160 - 50);
									holdingS = true;
									currentHoldingS = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingS = false;
									}
								}
								else {
									congratulate(idPerfect, 2);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 80f) {
								
								
								if (key.isHoldable()) {
									if (!holdingSTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idGood, 2);
									}
									key.setPosition(160);
									holdingS = true;
									currentHoldingS = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingS = false;
									}
								}
								else {
									congratulate(idGood, 2);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 100f) {
								
	
								if (key.isHoldable()) {
									if (!holdingSTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idMeh, 2);
									}
									key.setPosition(160);
									holdingS = true;
									currentHoldingS = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingS = false;
									}
								}
								else {
									congratulate(idMeh, 2);
									keysSpawned.remove(i);
								}
								
							} else {
								foundS = false;
							}
						}
					}
					
					if (key.isHoldable()) {
						game.getBatch().setColor(key.getColor());
						game.getBatch().draw(game.getAssets().get("letterS-bubble.png", Texture.class), 100f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterS-bubble.png", Texture.class), 100f, key.getPosition2(), 100f, 100f);
						game.getBatch().setColor(Color.WHITE);
						game.getBatch().draw(game.getAssets().get("letterS-bubble-detail.png", Texture.class), 100f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterS-bubble-detail.png", Texture.class), 100f, key.getPosition2(), 100f, 100f);
					} else {
						game.getBatch().draw(game.getAssets().get("letterS.png", Texture.class), 100f, key.getPosition(), 100f, 100f);
					}
					break;
				case 3:
					if (key.isPressable() && !foundK && tempK > 0) {
						if (distance <= 100f) {
							foundK = true;
							if (distance <= 50f) {
								
								
								if (key.isHoldable()) {
									if (!holdingKTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idPerfect, 3);
									}
									key.setPosition(160 - 50);
									holdingK = true;
									currentHoldingK = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingK = false;
									}
								}
								else {
									congratulate(idPerfect, 3);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 80f) {
								
								
								if (key.isHoldable()) {
									if (!holdingKTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idGood, 3);
									}
									key.setPosition(160 - 50);
									holdingK = true;
									currentHoldingK = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingK = false;
									}
								}
								else {
									congratulate(idGood, 3);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 100f) {
								
	
								if (key.isHoldable()) {
									if (!holdingKTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idMeh, 3);
									}
									key.setPosition(160 - 50);
									holdingK = true;
									currentHoldingK = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingK = false;
									}
								}
								else {
									congratulate(idMeh, 3);
									keysSpawned.remove(i);
								}
								
							} else {
								foundK = false;
							}
						}
					}
					
					if (key.isHoldable()) {
						game.getBatch().setColor(key.getColor());
						game.getBatch().draw(game.getAssets().get("letterK-bubble.png", Texture.class), Gdx.graphics.getWidth()-200f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterK-bubble.png", Texture.class), Gdx.graphics.getWidth()-200f, key.getPosition2(), 100f, 100f);
	
						game.getBatch().setColor(Color.WHITE);
						game.getBatch().draw(game.getAssets().get("letterK-bubble-detail.png", Texture.class), Gdx.graphics.getWidth()-200f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterK-bubble-detail.png", Texture.class), Gdx.graphics.getWidth()-200f, key.getPosition2(), 100f, 100f);
					} else {
						game.getBatch().draw(game.getAssets().get("letterK.png", Texture.class), Gdx.graphics.getWidth()-200f, key.getPosition(), 100f, 100f);
					}
					break;
				case 4:
					if (key.isPressable() && !foundL && tempL > 0) {
						if (distance <= 100f) {
							foundL = true;
							if (distance <= 50f) {
								
								
								if (key.isHoldable()) {
									if (!holdingLTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idPerfect, 4);
									}
									key.setPosition(160 - 50);
									holdingL = true;
									currentHoldingL = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingL = false;
									}
								}
								else {
									congratulate(idPerfect, 4);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 80f) {
								
								
								if (key.isHoldable()) {
									if (!holdingLTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idGood, 4);
									}
									key.setPosition(160 - 50);
									currentHoldingL = key;
									holdingL = true;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingL = false;
									}
								}
								else {
									congratulate(idGood, 4);
									keysSpawned.remove(i);
								}
								
							} else if (distance <= 100f) {
								
	
								if (key.isHoldable()) {
									if (!holdingLTemp || key.travelDistance(delta * keySpeed)) {
										congratulate(idMeh, 4);
									}
									key.setPosition(160 - 50);
									holdingL = true;
									currentHoldingL = key;
									if (key.getPosition2() < 230) {
										key.unActive();
										keysSpawned.remove(i);
										holdingL = false;
									}
								}
								else {
									congratulate(idMeh, 4);
									keysSpawned.remove(i);
								}
								
							} else {
								foundL = false;
							}
						}
					}
					if (key.isHoldable()) {
						game.getBatch().setColor(key.getColor());
						game.getBatch().draw(game.getAssets().get("letterL-bubble.png", Texture.class), Gdx.graphics.getWidth()-100f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterL-bubble.png", Texture.class), Gdx.graphics.getWidth()-100f, key.getPosition2(), 100f, 100f);
						game.getBatch().setColor(Color.WHITE);
						game.getBatch().draw(game.getAssets().get("letterL-bubble-detail.png", Texture.class), Gdx.graphics.getWidth()-100f, key.getPosition(), 100f, 100f);
						game.getBatch().draw(game.getAssets().get("letterL-bubble-detail.png", Texture.class), Gdx.graphics.getWidth()-100f, key.getPosition2(), 100f, 100f);
					} else {
						game.getBatch().draw(game.getAssets().get("letterL.png", Texture.class), Gdx.graphics.getWidth()-100f, key.getPosition(), 100f, 100f);
					}
					break;
				}
				if (key.getPosition() <= -50) {
					if (key.isHoldable() && key.getPosition2() <= -50 || !key.isHoldable()) {
						congratulate(idLate, -1);
						//System.out.println("xd");
						if (key.isHoldable()) {
							key.unActive();
						}
						keysSpawned.remove(i);
					}
				}
			}
			
			holdingATemp = holdingA;
			holdingSTemp = holdingS;
			holdingKTemp = holdingK;
			holdingLTemp = holdingL;
			
			for(int i = 0; i < keysSpawned.size(); i++) {
				SpawnedKey key = keysSpawned.get(i);
				if (key.isHoldable() && !key.isPressable()) {
					if (key.travelDistance(delta * keySpeed)) {
						congratulate(idLate, -1);
					}
				}
			}
			if (tempA > 0) {
				if (!foundA) {
					congratulate(idMissed, 1);
				}
				if (!holdingA || !Gdx.input.isKeyPressed(Keys.A)) {
					pressedA.getAndDecrement();
				}
			}
			
			if (tempS > 0) {
				if (!foundS) {
					congratulate(idMissed, 2);
				}
				if (!holdingS || !Gdx.input.isKeyPressed(Keys.S)) {
					pressedS.getAndDecrement();
				}
			}
			if (tempK > 0) {
				if (!foundK) {
					congratulate(idMissed, 3);
				}
				if (!holdingK || !Gdx.input.isKeyPressed(Keys.K)) {
					pressedK.getAndDecrement();
				}
			}
			if (tempL > 0) {
				if (!foundL) {
					congratulate(idMissed, 4);
				}
				if (!holdingL || !Gdx.input.isKeyPressed(Keys.L)) {
					pressedL.getAndDecrement();
				}
			}
			
			game.scoreFont.draw(game.getBatch(), "score: " + points, 200, 100);
			
			if (keysPressed > 0) {
				finalAccuracy = round(100*correctPressed/keysPressed, 2) + "%";
				accuracyTemp.setText(game.scoreFont, finalAccuracy);
			}
			else {
				finalAccuracy = "0.0%";
				accuracyTemp.setText(game.scoreFont, finalAccuracy);
			}
			game.scoreFont.draw(game.getBatch(), accuracyTemp, Gdx.graphics.getWidth() - 200 - accuracyTemp.width, 100);
			
			game.getBatch().end();
			
			stage.act(delta);
			stage.draw();
			
			
			if (leaving && nowTime < leaveTime) {
				Gdx.gl.glEnable(GL20.GL_BLEND);
				Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
				float alpha = Math.min(1f, ((long)timeToLeave - leaveTime + nowTime)/timeToLeave);
				game.getShapes().begin(ShapeType.Filled);
				game.getShapes().setColor(0f, 0f, 0f, alpha);
				game.getShapes().rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
				game.getShapes().end();
			} else if (leaving) {
				phaseTwo(nowTime);
				//reset();
				//game.setScreen(game.getSelector());
				//System.out.println("test");
			}
		} else {
			phaseTwo(nowTime);
		}
	}
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    BigDecimal bd = BigDecimal.valueOf(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	
	private Key writeKey(float timeStamp, int keyCode) {
		Key newKey = new Key(timeStamp, keyCode);
		keys.add(newKey);
		return newKey;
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
		//hitSound.dispose();
		stage.dispose();
		stage2.dispose();
	}

	@Override
	public boolean keyDown(int keycode) {
		if (keycode == Keys.A) {
			//hitSound.play(.1f);
			if (editing) {
				previousKeyHeldA = writeKey(currentMusic.getPosition(), keycode);
				keyHeldTimeA = new Date().getTime();
			} else {
				pressedA.addAndGet(1);
			}
		} else if (keycode == Keys.S) {
			if (editing) {
				previousKeyHeldS = writeKey(currentMusic.getPosition(), keycode);
				keyHeldTimeS = new Date().getTime();
			} else {
				pressedS.addAndGet(1);
			}
		} else if (keycode == Keys.K) {
			if (editing) {
				previousKeyHeldK = writeKey(currentMusic.getPosition(), keycode);
				keyHeldTimeK = new Date().getTime();
			} else {
				pressedK.addAndGet(1);
			}
		} else if (keycode == Keys.L) {
			if (editing) {
				previousKeyHeldL = writeKey(currentMusic.getPosition(), keycode);
				keyHeldTimeL = new Date().getTime();
			} else {
				pressedL.addAndGet(1);				
			}
		}
		return true;
	}

	@Override
	public boolean keyUp(int keycode) {
		if (keycode == Keys.A) {
			
			if (editing) {
				if (previousKeyHeldA != null) {
					float temp = (float)(new Date().getTime() - keyHeldTimeA)/1000;
					if (temp > HOLD_THRESHOLD) {
						previousKeyHeldA.setHolding(temp);
						return true;
					}
				}
				//writeKey(currentMusic.getPosition(), keycode);
			} else {
				if (currentHoldingA != null && currentHoldingA.isActive()) {
					currentHoldingA.unPress();
				}
			}
		} else if (keycode == Keys.S) {
			if (editing) {
				if (previousKeyHeldS != null) {
					float temp = (float)(new Date().getTime() - keyHeldTimeS)/1000;
					if (temp > HOLD_THRESHOLD) {
						previousKeyHeldS.setHolding(temp);
						return true;
					}
				}
				//writeKey(currentMusic.getPosition(), keycode);
			}else {
				if (currentHoldingS != null && currentHoldingS.isActive()) {
					currentHoldingS.unPress();
				}
			}
		} else if (keycode == Keys.K) {
			if (editing) {
				
				if (previousKeyHeldK != null) {
					float temp = (float)(new Date().getTime() - keyHeldTimeK)/1000;
					if (temp > HOLD_THRESHOLD) {
						previousKeyHeldK.setHolding(temp);
						return true;
					}
				}
				//writeKey(currentMusic.getPosition(), keycode);
			} else {
				if (currentHoldingK != null && currentHoldingK.isActive()) {
					currentHoldingK.unPress();
				}
			}
		} else if (keycode == Keys.L) {
			if (editing) {
				if (previousKeyHeldL != null) {
					float temp = (float)(new Date().getTime() - keyHeldTimeL)/1000;
					if (temp > HOLD_THRESHOLD) {
						previousKeyHeldL.setHolding(temp);
						return true;
					}
				}
				//writeKey(currentMusic.getPosition(), keycode);			
			} else {
				if (currentHoldingL != null && currentHoldingL.isActive()) {
					currentHoldingL.unPress();
				}
			}
		}
		return false;
	}

	@Override
	public boolean keyTyped(char character) {
		
		return false;
	}

	@Override
	public boolean touchDown(int screenX, int screenY, int pointer, int button) {
		
		return false;
	}

	@Override
	public boolean touchUp(int screenX, int screenY, int pointer, int button) {
		
		return false;
	}

	@Override
	public boolean touchDragged(int screenX, int screenY, int pointer) {
		
		return false;
	}

	@Override
	public boolean mouseMoved(int screenX, int screenY) {
		
		return false;
	}

	@Override
	public boolean scrolled(float amountX, float amountY) {
		
		return false;
	}

}
