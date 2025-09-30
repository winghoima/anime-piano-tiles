package com.mp4.game;

import java.util.ArrayList;
import java.util.Date;

import javax.swing.GroupLayout.Alignment;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.*;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.mp4.game.misc.DiscordMessage;
import com.badlogic.gdx.scenes.scene2d.Action.*;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.video.*;

import com.mp4.game.misc.Quote;
import com.mp4.game.music.MusicList;

public class Introduction implements Screen {

	private ProjectEntry game;
	private Stage stage;
	
	private Texture ojisan;
	private Texture hang;
	private Texture fujie;
	
	private DiscordMessage[][] messages;
	
	private long timeElapsed;
	
	private int currentBatch;
	private int currentMessage = -1;
	
	private Group currentGroup;
	
	private boolean phaseOneFinished;
	private boolean phaseOneTransitionFinished;
	
	//phase
	
	private Label createdLabel;
	private Label authorLabel;
	private String currentText = "";
	private String currentAuthorText ="";
	private int currentQuote;
	private long elapsedTime;
	private boolean finishedQuoting;
	private long startAuthor;
	private long nextQuoteStart;
	private long cleaningStart;
	private boolean cleaning;
	
	
	private Quote[] quotes = {
			new Quote("\"i love java\"", "--hoiwing the great"),
			new Quote("\"java keeps me awake till 3 am\"", "--hoiwing the great"),
			new Quote("\"java is good for my health\"", "--hoiwing the great"),
			new Quote("\"do you love java too?\"", "--hoiwing the great"),
			new Quote("let me show you some java", "deez"),
	};
	
	private boolean musicStarted;
	private boolean phaseThree;
	
	private boolean waitingForLogo;
	private long logoTime;
	private Image logoImage;
		
	private Music suzumeMusic;
	
	//end phase
	
	private Sound discordPing;
	private Music sadMusic;
	private Sound typewriterType;
	private Sound typewriterReturn;
	
	
	private ArrayList<Label> blueLabels = new ArrayList<>();
	private ArrayList<Label> yellowLabels = new ArrayList<>();
	
	private boolean finishedMusic;
	private long finishedMusicTime;
	
	private Image niki;
	private Label myCat;
	
	private void phaseFour() {
		if(waitingForLogo && new Date().getTime() > logoTime) {
			logoImage = new Image((Texture)game.getAssets().get("name.png"));
			float height = 800f/3.952f;
			logoImage.setSize(800, height);
			logoImage.setPosition(Gdx.graphics.getWidth()/2-400, Gdx.graphics.getHeight()/2-height/2);
			
			Color c = logoImage.getColor();
			c.a = 0f;
			logoImage.setColor(c);
			Color d = niki.getColor();
			d.a = 0f;
			niki.setColor(d);
			Color e = myCat.getColor();
			e.a = 0f;
			myCat.setColor(e);
			stage.addActor(logoImage);
			stage.addActor(niki);
			stage.addActor(myCat);
			waitingForLogo = false;
			logoTime = new Date().getTime() + 3000;
			sadMusic.stop();
			suzumeMusic.play();
			logoImage.addAction(Actions.sequence(Actions.fadeIn(3f), Actions.moveBy(0, 300, 2f, Interpolation.pow3Out)));
			niki.addAction(Actions.sequence(Actions.delay(5f), Actions.fadeIn(3f)));
			myCat.addAction(Actions.sequence(Actions.delay(8f), Actions.fadeIn(1f)));
		} else if (!waitingForLogo) {
			if (new Date().getTime() > logoTime) {
				if(!finishedMusic && suzumeMusic != null && suzumeMusic.getPosition() > 11.5f) {
					finishedMusic = true;
					finishedMusicTime = new Date().getTime();
					logoImage.addAction(Actions.fadeOut(.5f));
					
					niki.addAction(Actions.parallel(Actions.sizeTo(20000f, 20000f, .5f), Actions.moveTo(-468f/828 * 20000f, -413f/802 * 20000f, .5f)));
					typewriterReturn.play();
					suzumeMusic.stop();
				}
				
			}
		}
	}
	
	private void phaseThree() {
		createdLabel.addAction(Actions.parallel(Actions.fadeOut(1f),Actions.moveTo(createdLabel.getX(), Gdx.graphics.getHeight(), 2f, Interpolation.smooth)));
		authorLabel.addAction(Actions.parallel(Actions.fadeOut(1f),Actions.moveTo(authorLabel.getX(), -authorLabel.getHeight(), 2f, Interpolation.smooth)));
	
		waitingForLogo = true;
		logoTime = new Date().getTime() + 2000;
		
		
	}
	
	private void phaseTwo() {
		if (!phaseThree) {
			if (!cleaning && currentQuote < quotes.length && new Date().getTime() > nextQuoteStart) {
				if(!finishedQuoting) {
					if (createdLabel == null) {
						Label.LabelStyle labelStyle = new Label.LabelStyle();
						labelStyle.font = game.getScaryFont();
						labelStyle.fontColor = Color.WHITE;
						createdLabel = new Label("", labelStyle);
						createdLabel.setWidth(game.getCamera().viewportWidth/2);
						createdLabel.setAlignment(Align.center);
						createdLabel.setWrap(true);
						createdLabel.setPosition(game.getCamera().viewportWidth/2 - createdLabel.getWidth()/2, game.getCamera().viewportHeight/2);
						stage.addActor(createdLabel);
					} else if (new Date().getTime() - elapsedTime > 50) {
						elapsedTime = new Date().getTime();
						if (!currentText.equals(quotes[currentQuote].getContent())) {
							currentText += quotes[currentQuote].getContent().charAt(currentText.length());
							createdLabel.setText(currentText);
							typewriterType.play();
						} else {
							finishedQuoting = true;
							startAuthor = new Date().getTime() + 1500;
						}
					}
				} else if (finishedQuoting && new Date().getTime() > startAuthor) {
					if (authorLabel == null) {
						Label.LabelStyle labelStyle = new Label.LabelStyle();
						labelStyle.font = game.getScaryFont();
						labelStyle.fontColor = Color.WHITE;
						authorLabel = new Label("", labelStyle);
						authorLabel.setWidth(game.getCamera().viewportWidth/2);
						authorLabel.setAlignment(Align.center);
						authorLabel.setWrap(true);
						authorLabel.setPosition(0, game.getCamera().viewportHeight/4);
						typewriterReturn.play();
						stage.addActor(authorLabel);
						
					} else {
						if (new Date().getTime() - startAuthor > 25) {
							startAuthor = new Date().getTime();
							if (!currentAuthorText.equals(quotes[currentQuote].getAuthor())) {
								currentAuthorText += quotes[currentQuote].getAuthor().charAt(currentAuthorText.length());
								authorLabel.setText(currentAuthorText);
							} else {
								cleaningStart = new Date().getTime() + 1000;
								cleaning = true;
								currentQuote++;
							}
						}
					}
				}
			} else if (cleaning && new Date().getTime() > cleaningStart && currentQuote < quotes.length) {
				if(new Date().getTime() - startAuthor > 10) {
					if (!currentText.equals("")) {
						currentText = currentText.substring(0, currentText.length()-1);
						createdLabel.setText(currentText);
					}
					if (!currentAuthorText.equals("")) {
						currentAuthorText = currentAuthorText.substring(0, currentAuthorText.length()-1);
						authorLabel.setText(currentAuthorText);
					}
					startAuthor = new Date().getTime();
				}
				if (currentText.equals("") && currentAuthorText.equals("")) {
					cleaning = false;
					nextQuoteStart = new Date().getTime() + 500;
					createdLabel.clear();
					authorLabel.clear();
					finishedQuoting = false;
					createdLabel = null;
					authorLabel = null;
					
				}
			} else {
				if(currentQuote >= quotes.length) {
					if (!phaseThree && new Date().getTime() > cleaningStart) {
						phaseThree = true;
						//MusicList.list[0].play();
						phaseThree();
					}
				}
			}
		} else {
			phaseFour();
		}
	}
	
	private void createMessages(DiscordMessage message, Texture texture) {
		discordPing.stop();
		discordPing.play();

		Label.LabelStyle labelStyle = new Label.LabelStyle();
		labelStyle.font = DiscordMessage.getFontName();
		if (texture != null) {
			yellowLabels.clear();
			blueLabels.clear();
			
			stage.clear();
			currentGroup = new Group();
			
			currentGroup.setPosition(game.getCamera().viewportWidth/2 - 250, game.getCamera().viewportHeight/2-180);
			stage.addActor(currentGroup);
			
			Image img = new Image(texture);
			img.setOrigin(160f, 160f);
			img.setPosition(-50, -10);
			img.setSize(160, 160);
			currentGroup.addActor(img);
			String name = "hoiwing";
			if (texture == fujie) {
				name = "jie";
			} else if (texture == hang){
				name = "hang";
			}
			
			Label labelName = new Label(name, labelStyle);
			labelName.setPosition(150, 80);
			labelName.setSize(100, 100);
			currentGroup.addActor(labelName);
		}
		
		if(message.getPing() == DiscordMessage.YELLOW_PING) {
			labelStyle.font = DiscordMessage.getFontBlue();
		} else {
			labelStyle.font = DiscordMessage.getFont();
		}
		currentGroup.moveBy(0, 90);
		Label label = new Label(message.getMessage(), labelStyle);
		label.setPosition(150, -90 * currentMessage);
		
		//label.setSize(100, 100);
		currentGroup.addActor(label);
		
		if (message.getPing() == DiscordMessage.BLUE_PING) {
			blueLabels.add(label);
			System.out.println("added");
		} else if(message.getPing() == DiscordMessage.YELLOW_PING) {
			yellowLabels.add(label);
			//blueLabels.add(label);
			
		}
	}
	
	public Introduction(ProjectEntry g) {
		this.game = g;
		this.stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), g.getCamera()));
		Gdx.input.setInputProcessor(stage);
		
		niki = new Image(game.getAssets().get("niki.jpg", Texture.class));
		float height = 0.96856f * 400;
		niki.setSize(400, height);
		niki.setPosition(Gdx.graphics.getWidth()/2-200, Gdx.graphics.getHeight()/2-height/2);
		LabelStyle myCatLabelStyle = new LabelStyle();
		myCatLabelStyle.font = game.myCatFont;
		myCat = new Label("my cat", myCatLabelStyle);
		myCat.setPosition(niki.getX() + niki.getWidth()/2 - myCat.getWidth()/2, niki.getY() - myCat.getHeight());
		
		
		discordPing = Gdx.audio.newSound(Gdx.files.internal("discordping.wav"));
		typewriterReturn = Gdx.audio.newSound(Gdx.files.internal("typewriter return.mp3"));
		typewriterType = Gdx.audio.newSound(Gdx.files.internal("typewriter type.mp3"));
		
		ojisan = g.getAssets().get("ojisan.png");
		hang = g.getAssets().get("hang.png");
		fujie = g.getAssets().get("fujie.png");
		
		sadMusic = Gdx.audio.newMusic(Gdx.files.internal("sad music.mp3"));
		suzumeMusic = Gdx.audio.newMusic(Gdx.files.internal("suzume.mp3"));
		
		DiscordMessage[][] xMessages = {
			{
				new DiscordMessage("guys", 1000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("wanna play roblox", 2000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("@jie", 3000, ojisan, DiscordMessage.BLUE_PING),
			},
			{
				new DiscordMessage("OK", 1000, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("i love roblox", 2500, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("did u finish ur project tho", 2500, fujie, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("yea", 1000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("ig", 3000, ojisan, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("u lost already", 1000, hang, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("look at daniels project", 2000, hang, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("hes dogging on u", 3000, hang, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("TRUE", 2000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("i cant win against that", 2000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("nothing i could do bout it", 3000, ojisan, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("bro made gta", 3000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("a whole 3d cinematic", 2000, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("a whole website", 3000, ojisan, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("dont forget the robotic hand", 3000, hang, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("i love tao's dating sim", 3000, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("that girl was mad hot", 1000, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("like", 3000, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("if he is ever gonna sell it", 2000, fujie, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("i aint hesitating yfm", 2000, fujie, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("ok", 1500, hang, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("ight", 1500, hang, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("@hoiwing", 1500, hang, DiscordMessage.BLUE_PING),
				new DiscordMessage("hop on roblox", 2000, hang, DiscordMessage.NORMAL_TEXT),
			},
			{
				new DiscordMessage("ok", 1500, ojisan, DiscordMessage.NORMAL_TEXT),
				new DiscordMessage("lets play adopt me", 1500, hang, DiscordMessage.NORMAL_TEXT),
			},
			
		};
		messages = xMessages;
	}
	
	@Override
	public void show() {
		timeElapsed = new Date().getTime();
		sadMusic.play();
		System.out.println(sadMusic.isPlaying());
		
	}

	@Override
	public void render(float delta) {
		
		if (!finishedMusic) {
			Gdx.gl.glClearColor(0, 0, 0, 1);
		}
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		Gdx.gl.glEnable(GL20.GL_BLEND);
		Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
		
		if(waitingForLogo && new Date().getTime() < logoTime) {
			sadMusic.setVolume(Math.max(0f, sadMusic.getVolume()-.5f * delta));
		}
		
		game.getShapes().begin(ShapeType.Filled);
		
		game.getShapes().setColor(1f, 215f/255, 0f, .5f);
		for(Label label : yellowLabels) {
			if (currentGroup != null) {
				game.getShapes().rect(currentGroup.getX() + label.getX()-10, currentGroup.getY()+label.getY()-5, label.getWidth()+20, label.getHeight()+5);
			}
		}
		
		game.getShapes().setColor(0, 0, 1f, .5f);
		for(Label label : blueLabels) {
			if (currentGroup != null) {
				game.getShapes().rect(currentGroup.getX() + label.getX(), currentGroup.getY()+label.getY(), label.getWidth(), label.getHeight());
			}
		}
		
		
		game.getShapes().end();
		
		stage.draw();
		stage.act(delta);
		
		
		if (finishedMusic) {
			Gdx.gl.glEnable(GL20.GL_BLEND);
			Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
			game.getShapes().begin(ShapeType.Filled);
			float whiteness = Math.min(1f, (float)((double)new Date().getTime() - (double)finishedMusicTime)/500);
			game.getShapes().setColor(1f, 1f, 1f, whiteness);
			game.getShapes().rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
			if (whiteness >= 1f) {
				game.setScreen(game.getSelector());
			}
			game.getShapes().end();
		}
		
		if(false) phaseTwo();
		else {
			if(currentMessage == -1 || !phaseOneFinished && new Date().getTime() - timeElapsed > messages[currentBatch][currentMessage].getDelay()) {
				currentMessage++;
				if (currentMessage >= messages[currentBatch].length) {
					currentMessage = 0;
					currentBatch++;
				}
				if (currentBatch < messages.length) {
					if (currentMessage == 0) {
						createMessages(messages[currentBatch][currentMessage], messages[currentBatch][currentMessage].getTexture());
					} else {
						createMessages(messages[currentBatch][currentMessage], null);
					}
				} else {
					phaseOneFinished = true;
				}
				timeElapsed = new Date().getTime();
			}
			
			if(!phaseOneTransitionFinished && phaseOneFinished && new Date().getTime() - timeElapsed > messages[messages.length-1][messages[messages.length-1].length-1].getDelay()) {
				phaseOneTransitionFinished = true;
				timeElapsed = new Date().getTime();
				currentGroup.addAction(Actions.fadeOut(3f));
			} else if (phaseOneTransitionFinished && phaseOneFinished && new Date().getTime() - timeElapsed > 3000) {
				phaseTwo();
			}
		}
		
		Gdx.gl.glDisable(GL20.GL_BLEND);
	}

	@Override
	public void resize(int width, int height) {
		stage.getViewport().update(width, height);
		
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
		sadMusic.dispose();
		suzumeMusic.dispose();
		stage.dispose();
	}

}
