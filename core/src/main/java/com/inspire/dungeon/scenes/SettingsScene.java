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

import com.inspire.dungeon.Assets;
import com.inspire.dungeon.InspireDungeon;
import com.inspire.dungeon.ui.Archs;
import com.inspire.dungeon.ui.ExitButton;
import com.inspire.dungeon.windows.WndSettings;
import com.inspire.dungeonclasses.noosa.Camera;
import com.inspire.dungeonclasses.noosa.audio.Music;

public class SettingsScene extends PixelScene {

	private WndSettings wndSettings;

	@Override
	public void create() {
		super.create();

		Music.INSTANCE.playTracks(
				new String[]{Assets.Music.THEME},
				new float[]{1},
				false);

		wndSettings = new WndSettings() {
			@Override
			public void onBackPressed() {
				//super.onBackPressed();
			}
		};
		add(wndSettings);

		ExitButton btnExit = new ExitButton();
		btnExit.setPos( Camera.main.width - btnExit.width(), 0 );
		add( btnExit );

		Archs archs = new Archs();
		archs.setSize( Camera.main.width, Camera.main.height );
		addToBack( archs );

		fadeIn();
	}
	
	@Override
	protected void onBackPressed() {
		if (wndSettings != null) {
			wndSettings.hide();
			wndSettings = null;
		}
		InspireDungeon.switchNoFade(TitleScene.class);
	}

}
