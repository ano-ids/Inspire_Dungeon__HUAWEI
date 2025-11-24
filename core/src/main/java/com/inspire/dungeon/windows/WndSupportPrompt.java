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

package com.inspire.dungeon.windows;

import com.inspire.dungeon.PDSettings;
import com.inspire.dungeon.messages.Messages;
import com.inspire.dungeon.scenes.PixelScene;
import com.inspire.dungeon.scenes.FeedbackScene;
import com.inspire.dungeon.sprites.ItemSprite;
import com.inspire.dungeon.sprites.ItemSpriteSheet;
import com.inspire.dungeon.ui.Icons;
import com.inspire.dungeon.ui.RedButton;
import com.inspire.dungeon.ui.RenderedTextBlock;
import com.inspire.dungeon.ui.Window;
import com.inspire.dungeonclasses.noosa.Game;

public class WndSupportPrompt extends Window {

	protected static final int WIDTH_P    = 120;
	protected static final int WIDTH_L    = 200;

	public WndSupportPrompt(){

		int width = PixelScene.landscape() ? WIDTH_L : WIDTH_P;

		IconTitle title = new IconTitle(new ItemSprite( ItemSpriteSheet.CARBON_STEEL ), Messages.get(WndSupportPrompt.class, "title"));
		title.setRect( 0, 0, width, 0 );
		add(title);

		String message = Messages.get(WndSupportPrompt.class, "intro");
		message += "\n\n" + Messages.get(FeedbackScene.class, "sponsor_msg");
		message += "\n\n" + Messages.get(FeedbackScene.class, "thanks");
		message += "\n- Tianscar          & serggray";

		RenderedTextBlock text = PixelScene.renderTextBlock( 6 );
		text.text( message, width );
		text.setPos( title.left(), title.bottom() + 4 );
		add( text );

		RedButton link = new RedButton(Messages.get(FeedbackScene.class, "sponsor_link")){
			@Override
			protected void onClick() {
				super.onClick();
				String link = "https://sponsor.tianscar.com";
				Game.platform.openURI(link);
				PDSettings.supportNagged(true);
				WndSupportPrompt.super.hide();
			}
		};
		link.setRect(0, text.bottom() + 4, (width - 2) * 0.5f, 18);
		add(link);

		RedButton close = new RedButton(Messages.get(this, "close")){
			@Override
			protected void onClick() {
				super.onClick();
				PDSettings.supportNagged(true);
				WndSupportPrompt.super.hide();
			}
		};
		close.setRect(link.right() + 2, text.bottom() + 4, (width - 2) * 0.5f, 18);
		add(close);

		resize(width, (int)close.bottom());

	}

	@Override
	public void hide() {
		//do nothing, have to close via the close button
	}
}
