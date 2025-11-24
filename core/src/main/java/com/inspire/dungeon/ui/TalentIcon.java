package com.inspire.dungeon.ui;

import com.inspire.dungeon.Assets;
import com.inspire.dungeon.actors.hero.Talent;
import com.inspire.dungeonclasses.noosa.Image;
import com.inspire.dungeonclasses.noosa.TextureFilm;

public class TalentIcon extends Image {

	private static TextureFilm film;
	private static final int SIZE = 16;

	public TalentIcon(Talent talent){
		this(talent.icon());
	}

	public TalentIcon(int icon){
		super( Assets.Interfaces.TALENT_ICONS );

		if (film == null) film = new TextureFilm(texture, SIZE, SIZE);

		frame(film.get(icon));
	}

}
