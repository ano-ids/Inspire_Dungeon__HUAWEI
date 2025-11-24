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

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.inspire.dungeon.ConfirmInterface;
import com.inspire.dungeon.InspireDungeon;
import com.inspire.dungeon.effects.Flare;
import com.inspire.dungeon.sprites.ItemSprite;
import com.inspire.dungeon.sprites.ItemSpriteSheet;
import com.inspire.dungeon.ui.Archs;
import com.inspire.dungeon.ui.ExitButton;
import com.inspire.dungeon.ui.Icons;
import com.inspire.dungeon.ui.RenderedTextBlock;
import com.inspire.dungeon.ui.ScrollPane;
import com.inspire.dungeon.ui.Window;
import com.inspire.dungeonclasses.input.PointerEvent;
import com.inspire.dungeonclasses.noosa.*;
import com.inspire.dungeonclasses.noosa.ui.Component;

//import android.app.AlertDialog;

//import android.content.DialogInterface;

public class AboutScene extends PixelScene {
	public BitmapFont font;
	private Stage stage;
	@Override
	public void create() {
		font = buildFont("fonts/DenneAliens.ttf", 180, "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890\"!`?'.,;:()[]{}<>|/@\\^$-%+=#_&~*");//new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
		Viewport viewport = new Viewport() {};
		viewport.setWorldSize(Game.width, Game.height);
		viewport.setScreenBounds(0, Game.bottomInset, Game.width, Game.height);
		viewport.setCamera(new OrthographicCamera());
		stage = new Stage(viewport);

		//quitGameConfirm();
		super.create();

		final float colWidth = 120;
		final float fullWidth = colWidth * (landscape() ? 2 : 1);

		int w = Camera.main.width;
		int h = Camera.main.height;

		Archs archs = new Archs();
		archs.setSize( w, h );
		add( archs );

		//darkens the arches
		add(new ColorBlock(w, h, 0x88000000));

		ScrollPane list = new ScrollPane( new Component() );
		add( list );

		Component content = list.content();
		content.clear();

		//*** Inspire-Dungeon Credits ***

		final int TIANS_COLOR = 0xBBBBBB;
		CreditsBlock tians = new CreditsBlock(true, TIANS_COLOR,
				"Inspire-Dungeon",
				new ItemSprite( ItemSpriteSheet.CARBON_STEEL ),
				"Developed by: _Tianscar_\nBased on Inspire-Dungeon's open source\n" +
						"Inspired by Cocoa's ARranged Inspire-Dungeon",
				"cbpd.tianscar.com",
				"https://cbpd.tianscar.com");
		if (landscape()){
			tians.setRect((w - fullWidth)/2f - 6, 6, 120, 0);
		} else {
			tians.setRect((w - fullWidth)/2f, 2, 120, 0);
		}
		content.add(tians);

		CreditsBlock ptr = new CreditsBlock(false, TIANS_COLOR,
				"Music:",
				Icons.PTR.get(),
				"Progressive Tune/Jason",
				"progressive-tune.github.io/ptr",
				"https://progressive-tune.github.io/ptr");
		ptr.setSize(colWidth/2f, 0);
		if (landscape()){
			ptr.setPos(tians.right() + colWidth/4f, tians.top() + (tians.height() - ptr.height())/2f);
		} else {
			ptr.setRect(w / 2f - colWidth/4f, tians.bottom() + 5, colWidth/2f, 0);
		}
		content.add(ptr);

		//*** Inspire-Dungeon Credits ***

		String shpxLink = "https://ShatteredPixel.com";
		//tracking codes, so that the website knows where this pageview came from
		shpxLink += "?utm_source=shatteredpd";
		shpxLink += "&utm_medium=about_page";
		shpxLink += "&utm_campaign=ingame_link";

		CreditsBlock shpx = new CreditsBlock(true, Window.SHPX_COLOR,
				"Inspire-Dungeon",
				Icons.SHPX.get(),
				"Developed by: _Evan Debenham_\nBased on Inspire-Dungeon's open source",
				"ShatteredPixel.com",
				shpxLink);
		if (landscape()){
			shpx.setRect(tians.left(), tians.bottom() + 13, colWidth, 0);
		} else {
			shpx.setRect(tians.left(), ptr.bottom() + 12, colWidth, 0);
		}
		content.add(shpx);

		CreditsBlock alex = new CreditsBlock(false, Window.SHPX_COLOR,
				"Hero Art & Design:",
				Icons.ALEKS.get(),
				"Aleksandar Komitov",
				"alekskomitov.com",
				"https://www.alekskomitov.com");
		alex.setSize(colWidth/2f, 0);
		if (landscape()){
			alex.setPos(shpx.right(), shpx.top() + (shpx.height() - alex.height()*2)/2f);
		} else {
			alex.setPos(w/2f - colWidth/2f, shpx.bottom()+5);
		}
		content.add(alex);

		addLine((landscape() ? alex.top() : shpx.top()) - 4, content);

		CreditsBlock charlie = new CreditsBlock(false, Window.SHPX_COLOR,
				"Sound Effects:",
				Icons.CHARLIE.get(),
				"Charlie",
				"s9menine.itch.io",
				"https://s9menine.itch.io");
		charlie.setRect(alex.right(), alex.top(), colWidth/2f, 0);
		content.add(charlie);

		CreditsBlock kristjan = new CreditsBlock(false, Window.SHPX_COLOR,
				"Music:",
				Icons.KRISTJAN.get(),
				"Kristjan Haaristo",
				"youtube.com/user/...",
				"https://www.youtube.com/channel/UCL1e7SgzSWbD_DQxB_5YcLA");
		kristjan.setRect(alex.right() - colWidth/4f, alex.bottom() + 5, colWidth/2f, 0);
		content.add(kristjan);

		//*** Inspire-Dungeon Credits ***

		final int WATA_COLOR = 0x55AAFF;
		CreditsBlock wata = new CreditsBlock(true, WATA_COLOR,
				"Inspire-Dungeon",
				Icons.WATA.get(),
				"Developed by: _Watabou_\nInspired by Brian Walker's Brogue",
				"pixeldungeon.watabou.ru",
				"http://pixeldungeon.watabou.ru");
		if (landscape()){
			wata.setRect(shpx.left(), kristjan.bottom() + 8, colWidth, 0);
		} else {
			wata.setRect(shpx.left(), kristjan.bottom() + 8, colWidth, 0);
		}
		content.add(wata);

		addLine(wata.top() - 4, content);

		CreditsBlock cube = new CreditsBlock(false, WATA_COLOR,
				"Music:",
				Icons.CUBE_CODE.get(),
				"Cube Code",
				null,
				null);
		cube.setSize(colWidth/2f, 0);
		if (landscape()){
			cube.setPos(wata.right() + colWidth/4f, wata.top() + (wata.height() - cube.height())/2f);
		} else {
			cube.setPos(alex.left() + colWidth/4f, wata.bottom()+5);
		}
		content.add(cube);

		//*** libGDX Credits ***

		final int GDX_COLOR = 0xE44D3C;
		CreditsBlock gdx = new CreditsBlock(true,
				GDX_COLOR,
				"libGDX",
				Icons.LIBGDX.get(),
				"ShatteredPD is powered by _libGDX_!",
				"libGDX.com",
				"https://libGDX.com/");
		if (landscape()){
			gdx.setRect(wata.left(), wata.bottom() + 8, colWidth, 0);
		} else {
			gdx.setRect(wata.left(), cube.bottom() + 8, colWidth, 0);
		}
		content.add(gdx);

		addLine(gdx.top() - 4, content);

		CreditsBlock arcnor = new CreditsBlock(false, GDX_COLOR,
				"Inspire-Dungeon GDX:",
				Icons.ARCNOR.get(),
				"Edu García",
				"twitter.com/arcnor",
				"https://twitter.com/arcnor");
		arcnor.setSize(colWidth/2f, 0);
		if (landscape()){
			arcnor.setPos(gdx.right(), gdx.top() + (gdx.height() - arcnor.height())/2f);
		} else {
			arcnor.setPos(alex.left(), gdx.bottom()+5);
		}
		content.add(arcnor);

		CreditsBlock purigro = new CreditsBlock(false, GDX_COLOR,
				"Shattered GDX Help:",
				Icons.PURIGRO.get(),
				"Kevin MacMartin",
				"github.com/prurigro",
				"https://github.com/prurigro/");
		purigro.setRect(arcnor.right()+2, arcnor.top(), colWidth/2f, 0);
		content.add(purigro);

		//*** Transifex Credits ***

		CreditsBlock transifex = new CreditsBlock(true,
				Window.TITLE_COLOR,
				null,
				null,
				"ShatteredPD is community-translated via _Transifex_! Thank you so much to all of Shattered's volunteer translators!",
				"www.transifex.com/shattered-pixel/",
				"https://www.transifex.com/shattered-pixel/shattered-pixel-dungeon/");
		transifex.setRect((Camera.main.width - colWidth)/2f, purigro.bottom() + 12, colWidth, 0);
		content.add(transifex);

		addLine(transifex.top() - 4, content);

		addLine(transifex.bottom() + 4, content);

		//*** Freesound Credits ***

		CreditsBlock freesound = new CreditsBlock(true,
				Window.TITLE_COLOR,
				null,
				null,
				"Inspire-Dungeon uses the following sound samples from _freesound.org_:\n\n" +

				"Creative Commons Attribution License:\n" +
				"_SFX ATTACK SWORD 001.wav_ by _JoelAudio_\n" +
				"_Pack: Slingshots and Longbows_ by _saturdaysoundguy_\n" +
				"_Cracking/Crunching, A.wav_ by _InspectorJ_\n" +
				"_Extracting a sword.mp3_ by _Taira Komori_\n" +
				"_Pack: Uni Sound Library_ by _timmy h123_\n\n" +

				"Creative Commons Zero License:\n" +
				"_Pack: Movie Foley: Swords_ by _Black Snow_\n" +
				"_machine gun shot 2.flac_ by _qubodup_\n" +
				"_m240h machine gun burst 4.flac_ by _qubodup_\n" +
				"_Pack: Onomatopoeia_ by _Adam N_\n" +
				"_Pack: Watermelon_ by _lolamadeus_\n" +
				"_metal chain_ by _Mediapaja2009_\n" +
				"_Pack: Sword Clashes Pack_ by _JohnBuhr_\n" +
				"_Pack: Metal Clangs and Pings_ by _wilhellboy_\n" +
				"_Pack: Stabbing Stomachs & Crushing Skulls_ by _TheFilmLook_\n" +
				"_Sheep bleating_ by _zachrau_\n" +
				"_Lemon,Juicy,Squeeze,Fruit.wav_ by _Filipe Chagas_\n" +
				"_Lemon,Squeeze,Squishy,Fruit.wav_ by _Filipe Chagas_",
				"www.freesound.org",
				"https://www.freesound.org");
		freesound.setRect(transifex.left()-10, transifex.bottom() + 8, colWidth+20, 0);
		content.add(freesound);

		content.setSize( fullWidth, freesound.bottom()+10 );

		list.setRect( 0, 0, w, h );
		list.scrollTo(0, 0);

		ExitButton btnExit = new ExitButton();
		btnExit.setPos( Camera.main.width - btnExit.width(), 0 );
		add( btnExit );

		//fadeIn();
	}
	
	@Override
	protected void onBackPressed() {
		InspireDungeon.switchScene(TitleScene.class);
	}

	private void addLine( float y, Group content ){
		ColorBlock line = new ColorBlock(Camera.main.width, 1, 0xFF333333);
		line.y = y;
		content.add(line);
	}

	private static class CreditsBlock extends Component {

		boolean large;
		RenderedTextBlock title;
		Image avatar;
		Flare flare;
		RenderedTextBlock body;

		RenderedTextBlock link;
		ColorBlock linkUnderline;
		PointerArea linkButton;

		//many elements can be null, but body is assumed to have content.
		private CreditsBlock(boolean large, int highlight, String title, Image avatar, String body, String linkText, String linkUrl){
			super();

			this.large = large;

			if (title != null) {
				this.title = PixelScene.renderTextBlock(title, large ? 8 : 6);
				if (highlight != -1) this.title.hardlight(highlight);
				add(this.title);
			}

			if (avatar != null){
				this.avatar = avatar;
				add(this.avatar);
			}

			if (large && highlight != -1 && this.avatar != null){
				this.flare = new Flare( 7, 24 ).color( highlight, true ).show(this.avatar, 0);
				this.flare.angularSpeed = 20;
			}

			this.body = PixelScene.renderTextBlock(body, 6);
			if (highlight != -1) this.body.setHightlighting(true, highlight);
			if (large) this.body.align(RenderedTextBlock.CENTER_ALIGN);
			add(this.body);

			if (linkText != null && linkUrl != null){

				int color = 0xFFFFFFFF;
				if (highlight != -1) color = 0xFF000000 | highlight;
				this.linkUnderline = new ColorBlock(1, 1, color);
				add(this.linkUnderline);

				this.link = PixelScene.renderTextBlock(linkText, 6);
				if (highlight != -1) this.link.hardlight(highlight);
				add(this.link);

				linkButton = new PointerArea(0, 0, 0, 0){
					@Override
					protected void onClick( PointerEvent event ) {
						Game.platform.openURI( linkUrl );
					}
				};
				add(linkButton);
			}

		}

		@Override
		protected void layout() {
			super.layout();

			float topY = top();

			if (title != null){
				title.maxWidth((int)width());
				title.setPos( x + (width() - title.width())/2f, topY);
				topY += title.height() + (large ? 2 : 1);
			}

			if (large){

				if (avatar != null){
					avatar.x = x + (width()-avatar.width())/2f;
					avatar.y = topY;
					PixelScene.align(avatar);
					if (flare != null){
						flare.point(avatar.center());
					}
					topY = avatar.y + avatar.height() + 2;
				}

				body.maxWidth((int)width());
				body.setPos( x + (width() - body.width())/2f, topY);
				topY += body.height() + 2;

			} else {

				if (avatar != null){
					avatar.x = x;
					body.maxWidth((int)(width() - avatar.width - 1));

					if (avatar.height() > body.height()){
						avatar.y = topY;
						body.setPos( avatar.x + avatar.width() + 1, topY + (avatar.height() - body.height())/2f);
						topY += avatar.height() + 1;
					} else {
						avatar.y = topY + (body.height() - avatar.height())/2f;
						PixelScene.align(avatar);
						body.setPos( avatar.x + avatar.width() + 1, topY);
						topY += body.height() + 2;
					}

				} else {
					topY += 1;
					body.maxWidth((int)width());
					body.setPos( x, topY);
					topY += body.height()+2;
				}

			}

			if (link != null){
				if (large) topY += 1;
				link.maxWidth((int)width());
				link.setPos( x + (width() - link.width())/2f, topY);
				topY += link.height() + 2;

				linkButton.x = link.left()-1;
				linkButton.y = link.top()-1;
				linkButton.width = link.width()+2;
				linkButton.height = link.height()+2;

				linkUnderline.size(link.width(), PixelScene.align(0.49f));
				linkUnderline.x = link.left();
				linkUnderline.y = link.bottom()+1;

			}

			topY -= 2;

			height = Math.max(height, topY - top());
		}
	}

	public void quitGameConfirm() {
		//Label.LabelStyle.font = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));;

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

	////////////////
/*	@Override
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
