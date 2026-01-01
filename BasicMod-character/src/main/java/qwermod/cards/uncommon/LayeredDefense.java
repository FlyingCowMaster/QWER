package qwermod.cards.uncommon;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class LayeredDefense extends BaseCard {

    public static final String ID = makeID(LayeredDefense.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2 //base cost, -1 for x, -2 for unplayable
    );

    private static final int BLOCK = 5;
    private static final int BLOCK_TIMES = 3;
    private static final int UPG_TIMES = 1;

    public LayeredDefense() {
        super(ID, info); //Pass the required information to the BaseCard constructor.

        setBlock(BLOCK, 0); //Sets the card's block and how much it changes when upgraded.
        setMagic(BLOCK_TIMES, UPG_TIMES);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < magicNumber; i++) {
            addToBot(new GainBlockAction(p, block));
        }
    }


}