package com.inspire.dungeon.items.journal;

import com.inspire.dungeon.Assets;
import com.inspire.dungeon.actors.hero.Hero;
import com.inspire.dungeon.items.Item;
import com.inspire.dungeon.journal.Document;
import com.inspire.dungeon.scenes.GameScene;
import com.inspire.dungeon.sprites.ItemSpriteSheet;
import com.inspire.dungeon.windows.WndJournal;
import com.inspire.dungeon.windows.WndStory;
import com.inspire.dungeonclasses.noosa.Game;
import com.inspire.dungeonclasses.noosa.audio.Sample;
import com.inspire.dungeonclasses.utils.Callback;

public class Guidebook extends Item {

	{
		image = ItemSpriteSheet.GUIDEBOOK;
	}

	@Override
	public final boolean doPickUp(Hero hero) {
		GameScene.pickUpJournal(this, hero.pos);
		String page = Document.GUIDE_INTRO;
		Game.runOnRenderThread(new Callback() {
			@Override
			public void call() {
				GameScene.show(new WndStory(WndJournal.GuideTab.iconForPage(page),
						Document.ADVENTURERS_GUIDE.pageTitle(page),
						Document.ADVENTURERS_GUIDE.pageBody(page)){

					float elapsed = 0;

					@Override
					public void update() {
						elapsed += Game.elapsed;
						super.update();
					}

					@Override
					public void hide() {
						//prevents accidentally closing
						if (elapsed >= 1) {
							super.hide();
						}
					}
				});
			}
		});
		Document.ADVENTURERS_GUIDE.readPage(Document.GUIDE_INTRO);
		Sample.INSTANCE.play( Assets.Sounds.ITEM );
		hero.spendAndNext( TIME_TO_PICK_UP );
		return true;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

}
