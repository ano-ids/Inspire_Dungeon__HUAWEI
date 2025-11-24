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

package com.inspire.dungeon.items.armor.glyphs;

import com.inspire.dungeon.actors.Char;
import com.inspire.dungeon.actors.buffs.Buff;
import com.inspire.dungeon.actors.buffs.Charm;
import com.inspire.dungeon.effects.Speck;
import com.inspire.dungeon.items.armor.Armor;
import com.inspire.dungeon.items.armor.Armor.Glyph;
import com.inspire.dungeon.sprites.ItemSprite;
import com.inspire.dungeon.sprites.ItemSprite.Glowing;
import com.inspire.dungeonclasses.utils.Random;

public class Affection extends Glyph {
	
	private static ItemSprite.Glowing PINK = new ItemSprite.Glowing( 0xFF4488 );
	
	@Override
	public int proc( Armor armor, Char attacker, Char defender, int damage) {

		int level = Math.max(0, armor.buffedLvl());
		
		// lvl 0 - 15%
		// lvl 1 ~ 19%
		// lvl 2 ~ 23%
		if (Random.Int( level + 20 ) >= 17) {

			Buff.affect( attacker, Charm.class, Charm.DURATION ).object = defender.id();
			attacker.sprite.centerEmitter().start( Speck.factory( Speck.HEART ), 0.2f, 5 );

		}
		
		return damage;
	}

	@Override
	public Glowing glowing() {
		return PINK;
	}
}
