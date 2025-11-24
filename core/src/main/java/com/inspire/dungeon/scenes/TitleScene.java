/*
 * Inspire-Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Inspire-Dungeon
 * Copyright (C) 2014-2021 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.inspire.dungeon.scenes;

import static com.badlogic.gdx.Input.Keys.R;
//import static android.content.ContentValues.TAG;

///import android.app.AlertDialog;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.inspire.dungeon.*;
import com.inspire.dungeon.InspireDungeon;
import com.inspire.dungeon.effects.BannerSprites;
import com.inspire.dungeon.effects.Fireball;
import com.inspire.dungeon.messages.Languages;
import com.inspire.dungeon.messages.Messages;
import com.inspire.dungeon.services.news.News;
import com.inspire.dungeon.services.updates.AvailableUpdateData;
import com.inspire.dungeon.services.updates.Updates;
import com.inspire.dungeon.sprites.CharSprite;
import com.inspire.dungeon.sprites.ItemSprite;
import com.inspire.dungeon.sprites.ItemSpriteSheet;
import com.inspire.dungeon.ui.Archs;
import com.inspire.dungeon.ui.Icons;
import com.inspire.dungeon.ui.StyledButton;
import com.inspire.dungeon.ui.Window;
import com.inspire.dungeon.windows.WndOptions;
import com.inspire.dungeon.windows.WndSettings;
import com.inspire.dungeonclasses.glwrap.Blending;
import com.inspire.dungeonclasses.noosa.BitmapText;
import com.inspire.dungeonclasses.noosa.Camera;
import com.inspire.dungeonclasses.noosa.Game;
import com.inspire.dungeonclasses.noosa.Image;
import com.inspire.dungeonclasses.noosa.audio.Music;
import com.inspire.dungeonclasses.utils.ColorMath;
//import com.badlogic.gdx.graphics.Texture;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;


import java.util.Date;

import com.badlogic.gdx.scenes.scene2d.ui.Dialog;

//import android.view.ContextThemeWrapper;
//import de.psdev.licensesdialog.*;
//import android.view.ContextThemeWrapper;

import com.inspire.dungeon.ConfirmInterface;
import com.inspire.dungeon.RequestHandler;
//import com.inspire.dungeon.hw.AndroidGame;


///import android.app.AlertDialog;

//import android.app.SearchManager;
//import android.content.DialogInterface;
import com.inspire.dungeon.ConfirmInterface;

//import  com.inspire.dungeon.;

public class TitleScene extends PixelScene {
	static BitmapFont font;
	private Stage stage;
	private InspireDungeon game;
	@Override
	public void create() {
		
		super.create();
		this.game = game;
		font = buildFont("fonts/DenneAliens.ttf", 180, "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890\"!`?'.,;:()[]{}<>|/@\\^$-%+=#_&~*");//new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
		Viewport viewport = new Viewport() {};
		viewport.setWorldSize(Game.width, Game.height);
		viewport.setScreenBounds(0, Game.bottomInset, Game.width, Game.height);
		viewport.setCamera(new OrthographicCamera());
		stage = new Stage(viewport);


		Music.INSTANCE.playTracks(
				new String[]{Assets.Music.THEME},
				new float[]{1},
				false);

		uiCamera.visible = false;
		
		int w = Camera.main.width;
		int h = Camera.main.height;
		
		Archs archs = new Archs();
		archs.setSize( w, h );
		add( archs );
		
		Image title = BannerSprites.get( BannerSprites.Type.PIXEL_DUNGEON );
		add( title );

		float topRegion = Math.max(title.height - 6, h*0.45f);

		title.x = (w - title.width()) / 2f;
		title.y = 2 + (topRegion - title.height()) / 2f;

		align(title);

		placeTorch(title.x + 28, title.y + 46);
		placeTorch(title.x + title.width - 28, title.y + 46);

		Image signs = new Image( BannerSprites.get( BannerSprites.Type.PIXEL_DUNGEON_SIGNS ) ) {
			private float time = 0;
			@Override
			public void update() {
				super.update();
				am = Math.max(0f, (float)Math.sin( time += Game.elapsed ));
				if (time >= 1.5f*Math.PI) time = 0;
			}
			@Override
			public void draw() {
				Blending.setLightMode();
				super.draw();
				Blending.setNormalMode();
			}
		};
		signs.x = title.x + (title.width() - signs.width())/2f;
		signs.y = title.y;
		add( signs );

		final Chrome.Type GREY_TR = Chrome.Type.GREY_BUTTON_TR;
		
		StyledButton btnPlay = new StyledButton(GREY_TR, Messages.get(this, "enter")){
			@Override
			protected void onClick() {
				if (GamesInProgress.checkAll().size() == 0){
					GamesInProgress.selectedClass = null;
					GamesInProgress.curSlot = 1;
					InspireDungeon.switchScene(HeroSelectScene.class);
				} else {
					InspireDungeon.switchNoFade( StartScene.class );
				}
			}
			
			@Override
			protected boolean onLongClick() {
				//making it easier to start runs quickly while debugging
				if (Game.platform.isDebug()) {
					GamesInProgress.selectedClass = null;
					GamesInProgress.curSlot = 1;
					InspireDungeon.switchScene(HeroSelectScene.class);
					return true;
				}
				return super.onLongClick();
			}
		};
		btnPlay.icon(Icons.get(Icons.ENTER));
		add(btnPlay);

		StyledButton btnFeedback = new FeedbackButton(GREY_TR, Messages.get(this, "feedback"));
		add(btnFeedback);

		StyledButton btnRankings = new StyledButton(GREY_TR,Messages.get(this, "rankings")){
			@Override
			protected void onClick() {
				InspireDungeon.switchNoFade( RankingsScene.class );
			}
		};
		btnRankings.icon(Icons.get(Icons.RANKINGS));
		add(btnRankings);

		StyledButton btnBadges = new StyledButton(GREY_TR, Messages.get(this, "badges")){
			@Override
			protected void onClick() {
				InspireDungeon.switchNoFade( BadgesScene.class );
			}
		};
		btnBadges.icon(Icons.get(Icons.BADGES));
		add(btnBadges);


		StyledButton btnSettings = new SettingsButton(GREY_TR, Messages.get(this, "settings"));
		add(btnSettings);

		StyledButton btnAbout = new StyledButton(GREY_TR, Messages.get(this, "about")){
			@Override
			protected void onClick() {
                //InspireDungeon.switchNoFade();
				game.showConfirmDialog();
				///quitGameConfirm();

				///InspireDungeon.switchScene( AboutScene.class );
				/*new LicensesDialog.Builder(new ContextThemeWrapper(this, R.style.LicenseDialogStyle))
						.setNotices(R.raw.notices)
						.setTitle("Inspire  - simple and FREE player, based on Phonograph and Music-Player github sources")//R.string.licenses)
						// .setNoticesCssStyle(getString(R.string.license_dialog_style)
						//         .replace("{bg-color}", ThemeSingleton.get().darkTheme ? "434343" : "ffffff")
						//         .replace("{text-color}", ThemeSingleton.get().darkTheme ? "ffffff" : "000000")
						//         .replace("{license-bg-color}", ThemeSingleton.get().darkTheme ? "545454" : "eeeeee")
						// )
						.setIncludeOwnLicense(true)
						.build()
						.show();*/
			}
		};
		btnAbout.icon( new ItemSprite(ItemSpriteSheet.CARBON_STEEL) );
		///add(btnAbout);


		StyledButton btnNews = new NewsButton(GREY_TR, Messages.get(this, "news"));
		btnNews.icon(Icons.get(Icons.NEWS));
		///add(btnNews);

		StyledButton btnChanges = new ChangesButton(GREY_TR, Messages.get(this, "changes"));
		btnChanges.icon(Icons.get(Icons.CHANGES));
		///add(btnChanges);


		
		final int BTN_HEIGHT = 20;
		int GAP = (int)(h - topRegion - (landscape() ? 3 : 4)*BTN_HEIGHT)/3;
		GAP /= landscape() ? 3 : 5;
		GAP = Math.max(GAP, 2);

		if (landscape()) {
			btnPlay.setRect(title.x-50, topRegion+GAP, ((title.width()+100)/2)-1, BTN_HEIGHT);
			align(btnPlay);
			btnFeedback.setRect(btnPlay.right()+2, btnPlay.top(), btnPlay.width(), BTN_HEIGHT);
			btnRankings.setRect(btnPlay.left(), btnPlay.bottom()+ GAP, (btnPlay.width()*.67f)-1, BTN_HEIGHT);
			btnBadges.setRect(btnRankings.left(), btnRankings.bottom()+GAP, btnRankings.width(), BTN_HEIGHT);
			btnSettings.setRect(btnRankings.right()+2, btnRankings.top(), btnRankings.width(), BTN_HEIGHT);
			btnAbout.setRect(btnSettings.left(), btnSettings.bottom() + GAP, btnRankings.width(), BTN_HEIGHT);


			///btnNews.setRect(btnRankings.right()+2, btnRankings.top(), btnRankings.width(), BTN_HEIGHT);
			///btnChanges.setRect(btnNews.left(), btnNews.bottom() + GAP, btnRankings.width(), BTN_HEIGHT);

		} else {
			btnPlay.setRect(title.x, topRegion+GAP, title.width(), BTN_HEIGHT);
			align(btnPlay);
			btnFeedback.setRect(btnPlay.left(), btnPlay.bottom()+ GAP, btnPlay.width(), BTN_HEIGHT);
			btnRankings.setRect(btnPlay.left(), btnFeedback.bottom()+ GAP, (btnPlay.width()/2)-1, BTN_HEIGHT);
			btnBadges.setRect(btnRankings.right()+2, btnRankings.top(), btnRankings.width(), BTN_HEIGHT);
			btnSettings.setRect(btnRankings.left(), btnRankings.bottom()+GAP, btnRankings.width(), BTN_HEIGHT);
			btnAbout.setRect(btnSettings.right()+2, btnSettings.top(), btnSettings.width(), BTN_HEIGHT);


			///btnNews.setRect(btnRankings.left(), btnRankings.bottom()+ GAP, btnRankings.width(), BTN_HEIGHT);
			///btnChanges.setRect(btnNews.right()+2, btnNews.top(), btnNews.width(), BTN_HEIGHT);

		}

		BitmapText version = new BitmapText( "v" + Game.version, pixelFont);
		version.measure();
		version.hardlight( 0x888888 );
		version.x = w - version.width() - 4;
		version.y = h - version.height() - 2;
		add( version );

		fadeIn();
	}
	
	private void placeTorch( float x, float y ) {
		Fireball fb = new Fireball();
		fb.setPos( x, y );
		add( fb );
	}

	private static class NewsButton extends StyledButton {

		public NewsButton(Chrome.Type type, String label ){
			super(type, label);
			if (PDSettings.news()) News.checkForNews();
		}

		int unreadCount = -1;

		@Override
		public void update() {
			super.update();

			if (unreadCount == -1 && News.articlesAvailable()){
				long lastRead = PDSettings.newsLastRead();
				if (lastRead == 0){
					if (News.articles().get(0) != null) {
						PDSettings.newsLastRead(News.articles().get(0).date.getTime());
					}
				} else {
					unreadCount = News.unreadArticles(new Date(PDSettings.newsLastRead()));
					if (unreadCount > 0) {
						unreadCount = Math.min(unreadCount, 9);
						text(text() + "(" + unreadCount + ")");
					}
				}
			}

			if (unreadCount > 0){
				textColor(ColorMath.interpolate( 0xFFFFFF, Window.SHPX_COLOR, 0.5f + (float)Math.sin(Game.timeTotal*5)/2f));
			}
		}

		@Override
		protected void onClick() {
			super.onClick();
			InspireDungeon.switchNoFade( NewsScene.class );
		}
	}

	private static class ChangesButton extends StyledButton {

		public ChangesButton( Chrome.Type type, String label ){
			super(type, label);
			if (PDSettings.updates()) Updates.checkForUpdate();
		}

		boolean updateShown = false;

		@Override
		public void update() {
			super.update();

			if (!updateShown && (Updates.updateAvailable() || Updates.isInstallable())){
				updateShown = true;
				if (Updates.isInstallable())    text(Messages.get(TitleScene.class, "install"));
				else                            text(Messages.get(TitleScene.class, "update"));
			}

			if (updateShown){
				textColor(ColorMath.interpolate( 0xFFFFFF, Window.SHPX_COLOR, 0.5f + (float)Math.sin(Game.timeTotal*5)/2f));
			}
		}

		@Override
		protected void onClick() {
			if (Updates.isInstallable()){
				Updates.launchInstall();

			} else if (Updates.updateAvailable()){
				AvailableUpdateData update = Updates.updateData();

				InspireDungeon.scene().addToFront(new WndOptions(
						Icons.get(Icons.CHANGES),
						update.versionName == null ? Messages.get(this,"title") : Messages.get(this,"versioned_title", update.versionName),
						update.desc == null ? Messages.get(this,"desc") : update.desc,
						Messages.get(this,"update"),
						Messages.get(this,"changes")
				) {
					@Override
					protected void onSelect(int index) {
						if (index == 0) {
							Updates.launchUpdate(Updates.updateData());
						} else if (index == 1){
							NewChangesScene.changesSelected = 0;
							NewChangesScene.fromChangesScene = false;
							InspireDungeon.switchNoFade( NewChangesScene.class );
						}
					}
				});

			} else {
				NewChangesScene.changesSelected = 0;
				NewChangesScene.fromChangesScene = false;
				InspireDungeon.switchNoFade( NewChangesScene.class );
			}
		}

	}

	private static class SettingsButton extends StyledButton {

		public SettingsButton( Chrome.Type type, String label ){
			super(type, label);
			if (Messages.lang().status() == Languages.Status.INCOMPLETE){
				icon(Icons.get(Icons.LANGS));
				icon.hardlight(1.5f, 0, 0);
			} else {
				icon(Icons.get(Icons.PREFS));
			}
		}

		@Override
		public void update() {
			super.update();

			if (Messages.lang().status() == Languages.Status.INCOMPLETE){
				textColor(ColorMath.interpolate( 0xFFFFFF, CharSprite.NEGATIVE, 0.5f + (float)Math.sin(Game.timeTotal*5)/2f));
			}
		}

		@Override
		protected void onClick() {
			if (Messages.lang().status() == Languages.Status.INCOMPLETE){
				WndSettings.last_index = 4;
			}
			InspireDungeon.switchNoFade(SettingsScene.class);
		}
	}

	private static class FeedbackButton extends StyledButton{

		public FeedbackButton( Chrome.Type type, String label ){
			super(type, label);
			icon(Icons.get(Icons.WARNING));
			textColor(Window.TITLE_COLOR);
		}

		@Override
		protected void onClick() {
			InspireDungeon.switchNoFade(FeedbackScene.class);
		}
	}

	public void quitGameConfirm() {

		Label.LabelStyle style = new Label.LabelStyle( font, Color.WHITE);
		Label label1 = new Label("Are you sure that you want to exit?", style);
		label1.setAlignment(Align.center);
		//style.font.setScale(1, -1);
		style.fontColor = Color.WHITE;

		Skin tileSkin = new Skin();
		Texture tex = new Texture(Gdx.files.internal("sprites/appchemy.png"));
		//Texture tex = new Texture(splashTexture);
		tex.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
		tileSkin.add("white", tex);
		tileSkin.add("default", new BitmapFont());

		TextButton.TextButtonStyle textButtonStyle = new TextButton.TextButtonStyle();
		textButtonStyle.up = tileSkin.newDrawable("white");
		textButtonStyle.down = tileSkin.newDrawable("white", Color.DARK_GRAY);
		textButtonStyle.checked = tileSkin.newDrawable("white",
				Color.LIGHT_GRAY);
		textButtonStyle.over = tileSkin.newDrawable("white", Color.LIGHT_GRAY);
		textButtonStyle.font = font;
		//textButtonStyle.font.setScale(1, -1);
		textButtonStyle.fontColor = Color.WHITE;
		tileSkin.add("default", textButtonStyle);

		TextButton btnYes = new TextButton("Exit", tileSkin);
		TextButton btnNo = new TextButton("Cancel", tileSkin);

		// /////////////////
		Skin skinDialog = new Skin(Gdx.files.internal("data/uiskin.json"));
		final Dialog dialog = new Dialog("", skinDialog) {
			@Override
			public float getPrefWidth() {
				// force dialog width
				 return Gdx.graphics.getWidth() / 2;
				//return 700f;
			}

			@Override
			public float getPrefHeight() {
				// force dialog height
				 return Gdx.graphics.getHeight() / 2;
				//return 400f;
			}
		};
		dialog.setModal(true);
		dialog.setMovable(false);
		dialog.setResizable(false);

		btnYes.addListener(new InputListener() {
			@Override
			public boolean touchDown(InputEvent event, float x, float y,
									 int pointer, int button) {

				// Do whatever here for exit button

				///_parent.changeState("StateMenu");
				dialog.hide();
				dialog.cancel();
				dialog.remove();

				return true;
			}

		});

		btnNo.addListener(new InputListener() {
			@Override
			public boolean touchDown(InputEvent event, float x, float y,
									 int pointer, int button) {

				//Do whatever here for cancel

				dialog.cancel();
				dialog.hide();

				return true;
			}

		});

		TextureRegion myTex = new TextureRegion(tex, 0, 0, 272, 296);//new TextureRegion(_dialogBackgroundTextureRegion);
		myTex.flip(false, true);
		myTex.getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
		Drawable drawable = new TextureRegionDrawable(myTex);
		dialog.setBackground(drawable);

		float btnSize = 80f;
		Table t = new Table();
		 t.debug();

		dialog.getContentTable().add(label1).padTop(40f);

		t.add(btnYes).width(btnSize).height(btnSize);
		t.add(btnNo).width(btnSize).height(btnSize);

		dialog.getButtonTable().add(t).center().padBottom(80f);
		dialog.show(stage).setPosition(
				(Game.width / 2) - (720 / 2),
				(Game.height) - (Game.height - 40));

		dialog.setName("quitDialog");
		stage.addActor(dialog);

	}

	private static BitmapFont buildFont(String filename, int size, String characters) {
		FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal(filename));
		FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
		parameter.size = size;
		parameter.borderStraight = true;
		parameter.flip = true;
		parameter.characters = characters;
		parameter.kerning = true;
		parameter.magFilter = Texture.TextureFilter.Linear;
		parameter.minFilter = Texture.TextureFilter.Linear;
		BitmapFont font = generator.generateFont(parameter);
		font.getData().markupEnabled = true;
		generator.dispose();
		return font;
	}


	/*
	@Override
	public void confirm(final ConfirmInterface confirmInterface) {
		runOnUiThread(new Runnable(){
			@Override
			public void run() {
				AlertDialog.Builder bld;

				if (android.os.Build.VERSION.SDK_INT <= 10) {
					//With default theme looks perfect:
					bld = new AlertDialog.Builder(AndroidLauncher.this);
				} else {
					//With Holo theme appears the double Dialog:
					bld = new AlertDialog.Builder(new ContextThemeWrapper(AndroidLauncher.this, android.R.style.Theme_Holo_Dialog_MinWidth));
				}

				//if (interstitial.isLoaded()) {interstitial.show();};////
				//new AlertDialog.Builder(AndroidLauncher.this)
				bld.setIcon(R.drawable.ic_launcher)
						.setTitle("Inspire Fish!")
						.setMessage("Are you sure you want to quit?!")
						.setOnCancelListener(new DialogInterface.OnCancelListener() {


							@Override
							public void onCancel(DialogInterface dialog) {
								confirmInterface.no();
								//if (interstitial.isLoaded()) {interstitial.show();}
								//else{if(MTtrigger==true){MTinterstitial.show(); }}
							}
						})
						.setPositiveButton("Quit", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface dialog, int which) {
								confirmInterface.yes();
								dialog.cancel();
							}
						})
						.setNegativeButton("Return", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface dialog, int which) {
								//if (interstitial.isLoaded()) {interstitial.show();}
								//else{if(MTtrigger==true){MTinterstitial.show(); }}
								dialog.cancel();
							}
						})
						.create().show();
			}
		});
	}*/
}
