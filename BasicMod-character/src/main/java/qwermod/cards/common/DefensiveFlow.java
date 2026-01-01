package qwermod.cards.common;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.LoseDexterityPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class DefensiveFlow extends BaseCard {

    public static final String ID = makeID(DefensiveFlow.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1 //base cost, -1 for x, -2 for unplayable
    );

    private static final int BLOCK = 5;
    private static final int MAGIC = 2;
    private static final int UPG_MAGIC = 2;

    public DefensiveFlow() {
        super(ID, info); //Pass the required information to the BaseCard constructor.

        setBlock(BLOCK); //Sets the card's block and how much it changes when upgraded.
        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, block));
        addToBot(new ApplyPowerAction(p, p, new DexterityPower(p, magicNumber), magicNumber));
        addToBot(new ApplyPowerAction(p, p, new LoseDexterityPower(p, magicNumber), magicNumber));
    }


}