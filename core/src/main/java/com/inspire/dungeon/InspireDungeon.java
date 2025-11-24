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

package com.inspire.dungeon;

import com.badlogic.gdx.Gdx;
import com.inspire.dungeon.scenes.GameScene;
import com.inspire.dungeon.scenes.PixelScene;
import com.inspire.dungeon.scenes.TitleScene;
import com.inspire.dungeon.scenes.WelcomeScene;
import com.inspire.dungeonclasses.noosa.Game;
import com.inspire.dungeonclasses.noosa.audio.Music;
import com.inspire.dungeonclasses.noosa.audio.Sample;
import com.inspire.dungeonclasses.utils.Bundle;
import com.inspire.dungeonclasses.utils.PlatformSupport;
//import com.sun.tools.sjavac.server.RequestHandler;

public class InspireDungeon extends Game {

	boolean alertBeingShown = false;

	private RequestHandler requestHandler;

	public static final int v0_0_6   = 16;
	public static final int v0_0_5   = 12;
	public static final int v0_0_4   = 9;
	
	public InspireDungeon(PlatformSupport platform , RequestHandler requestHandler) {
		super( sceneClass == null ? WelcomeScene.class : sceneClass, platform );

		this.requestHandler = requestHandler;
		//CBPD v0.0.6
		Bundle.addAlias(
				com.inspire.dungeon.items.weapon.melee.ranged.Crossbow.class,
				"com.inspire.dungeon.items.weapon.melee.Crossbow" );

		//CBPD v0.0.4
		Bundle.addAlias(
				com.inspire.dungeon.items.weapon.melee.Pickaxe.class,
				"com.inspire.dungeon.items.quest.Pickaxe" );

		//SHPD v1.0.0
		Bundle.addAlias(
				com.inspire.dungeon.items.stones.StoneOfFear.class,
				"com.inspire.dungeon.items.stones.StoneOfAffection" );
		Bundle.addAlias(
				com.inspire.dungeon.items.stones.StoneOfDeepSleep.class,
				"com.inspire.dungeon.items.stones.StoneOfDeepenedSleep" );

		//SHPD v0.9.3
		Bundle.addAlias(
				com.inspire.dungeon.actors.mobs.Tengu.class,
				"com.inspire.dungeon.actors.mobs.NewTengu" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.PrisonBossLevel.class,
				"com.inspire.dungeon.levels.NewPrisonBossLevel" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.PrisonBossLevel.ExitVisual.class,
				"com.inspire.dungeon.levels.NewPrisonBossLevel$exitVisual" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.PrisonBossLevel.ExitVisualWalls.class,
				"com.inspire.dungeon.levels.NewPrisonBossLevel$exitVisualWalls" );
		Bundle.addAlias(
				com.inspire.dungeon.actors.mobs.DM300.class,
				"com.inspire.dungeon.actors.mobs.NewDM300" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CavesBossLevel.class,
				"com.inspire.dungeon.levels.NewCavesBossLevel" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CavesBossLevel.PylonEnergy.class,
				"com.inspire.dungeon.levels.NewCavesBossLevel$PylonEnergy" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CavesBossLevel.ArenaVisuals.class,
				"com.inspire.dungeon.levels.NewCavesBossLevel$ArenaVisuals" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CavesBossLevel.CityEntrance.class,
				"com.inspire.dungeon.levels.NewCavesBossLevel$CityEntrance" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CavesBossLevel.EntranceOverhang.class,
				"com.inspire.dungeon.levels.NewCavesBossLevel$EntranceOverhang" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CityBossLevel.class,
				"com.inspire.dungeon.levels.NewCityBossLevel" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CityBossLevel.CustomGroundVisuals.class,
				"com.inspire.dungeon.levels.NewCityBossLevel$CustomGroundVisuals" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.CityBossLevel.CustomWallVisuals.class,
				"com.inspire.dungeon.levels.NewCityBossLevel$CustomWallVisuals" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.HallsBossLevel.class,
				"com.inspire.dungeon.levels.NewHallsBossLevel" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.HallsBossLevel.CenterPieceVisuals.class,
				"com.inspire.dungeon.levels.NewHallsBossLevel$CenterPieceWalls" );
		Bundle.addAlias(
				com.inspire.dungeon.levels.HallsBossLevel.CenterPieceWalls.class,
				"com.inspire.dungeon.levels.NewHallsBossLevel$CenterPieceWalls" );
		Bundle.addAlias(
				com.inspire.dungeon.items.Waterskin.class,
				"com.inspire.dungeon.items.DewVial" );
		Bundle.addAlias(
				com.inspire.dungeon.items.TengusMask.class,
				"com.inspire.dungeon.items.TomeOfMastery" );
		Bundle.addAlias(
				com.inspire.dungeon.items.KingsCrown.class,
				"com.inspire.dungeon.items.ArmorKit" );
		
	}
	
	@Override
	public void create() {
		super.create();

		updateSystemUI();
		PDAction.loadBindings();
		
		Music.INSTANCE.enable( PDSettings.music() );
		Music.INSTANCE.volume( PDSettings.musicVol()* PDSettings.musicVol()/100f );
		Sample.INSTANCE.enable( PDSettings.soundFx() );
		Sample.INSTANCE.volume( PDSettings.SFXVol()* PDSettings.SFXVol()/100f );

		Sample.INSTANCE.load( Assets.Sounds.all );
		
	}

	@Override
	public void finish() {
		if (!Game.platform.isiOS()) {showConfirmDialog();
			//super.finish();
		} else {
			//can't exit on iOS (Apple guidelines), so just go to title screen
			switchScene(TitleScene.class);
		}
	}

	public static void switchNoFade(Class<? extends PixelScene> c){
		switchNoFade(c, null);
	}

	public static void switchNoFade(Class<? extends PixelScene> c, SceneChangeCallback callback) {
		PixelScene.noFade = true;
		switchScene( c, callback );
	}
	
	public static void seamlessResetScene(SceneChangeCallback callback) {
		if (scene() instanceof PixelScene){
			((PixelScene) scene()).saveWindows();
			switchNoFade((Class<? extends PixelScene>) sceneClass, callback );
		} else {
			resetScene();
		}
	}
	
	public static void seamlessResetScene(){
		seamlessResetScene(null);
	}
	
	@Override
	protected void switchScene() {
		super.switchScene();
		if (scene instanceof PixelScene){
			((PixelScene) scene).restoreWindows();
		}
	}
	
	@Override
	public void resize( int width, int height ) {
		if (width == 0 || height == 0){
			return;
		}

		if (scene instanceof PixelScene &&
				(height != Game.height || width != Game.width)) {
			PixelScene.noFade = true;
			((PixelScene) scene).saveWindows();
		}

		super.resize( width, height );

		updateDisplaySize();

	}
	
	@Override
	public void destroy(){
		super.destroy();
		GameScene.endActorThread();
	}
	
	public void updateDisplaySize(){
		platform.updateDisplaySize();
	}

	public static void updateSystemUI() {
		platform.updateSystemUI();
	}

	/////////////////

	public void showConfirmDialog(){
		alertBeingShown = true;
		requestHandler.confirm(new ConfirmInterface(){
			@Override
			public void yes() {
				Gdx.app.exit();
				alertBeingShown = false;
			}


			@Override
			public void no() {
				alertBeingShown = false;

			}
		});
	}
}