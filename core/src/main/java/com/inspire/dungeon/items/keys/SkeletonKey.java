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

package com.inspire.dungeon.items.keys;

import com.inspire.dungeon.InspireDungeon;
import com.inspire.dungeon.Dungeon;
import com.inspire.dungeon.PDSettings;
import com.inspire.dungeon.actors.hero.Hero;
import com.inspire.dungeon.sprites.ItemSpriteSheet;
import com.inspire.dungeon.windows.WndSupportPrompt;
import com.inspire.dungeonclasses.noosa.Game;
import com.inspire.dungeonclasses.utils.Callback;

import java.io.IOException;

public class SkeletonKey extends Key {
	
	{
		image = ItemSpriteSheet.SKELETON_KEY;
	}
	
	public SkeletonKey() {
		this( 0 );
	}
	
	public SkeletonKey( int depth ) {
		super();
		this.depth = depth;
	}

	@Override
	public boolean doPickUp(Hero hero) {
		if(!PDSettings.supportNagged()){
			try {
				Dungeon.saveAll();
				Game.runOnRenderThread(new Callback() {
					@Override
					public void call() {
						InspireDungeon.scene().add(new WndSupportPrompt());
					}
				});
			} catch (IOException e) {
				InspireDungeon.reportException(e);
			}
			
		}
		
		return super.doPickUp(hero);
	}

}
