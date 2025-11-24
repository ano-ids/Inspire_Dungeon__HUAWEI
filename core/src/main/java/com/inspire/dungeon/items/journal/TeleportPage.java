package com.inspire.dungeon.items.journal;

import com.inspire.dungeon.journal.Document;
import com.inspire.dungeon.messages.Messages;
import com.inspire.dungeon.sprites.ItemSpriteSheet;

public class TeleportPage extends DocumentPage {

    {
        image = ItemSpriteSheet.TP_PAGE;
    }

    @Override
    public Document document() {
        return Document.TELEPORT_GUIDE;
    }

    @Override
    public String desc() {
        return Messages.get(this, "desc", document().pageTitle(page()));
    }

}
