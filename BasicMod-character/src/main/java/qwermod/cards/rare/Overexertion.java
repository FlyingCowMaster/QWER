package qwermod.cards.rare;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.LoseDexterityPower;
import com.megacrit.cardcrawl.powers.LoseStrengthPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class Overexertion extends BaseCard {

    public static final String ID = makeID(qwermod.cards.rare.Overexertion.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            0 //base cost, -1 for x, -2 for unplayable
    );

    private static final int MAGIC = 1;
    private static final int UPG_MAGIC = 1;
    private static final int STAT_DEC = 1;
    private static final int DRAW = 3;

    public Overexertion() {
        super(ID, info); //Pass the required information to the BaseCard constructor.
        setMagic(MAGIC, UPG_MAGIC);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new LoseDexterityPower(p, STAT_DEC), STAT_DEC));
        addToBot(new ApplyPowerAction(p, p, new LoseStrengthPower(p, STAT_DEC), STAT_DEC));
        addToBot(new DrawCardAction(p, DRAW));
        addToBot(new GainEnergyAction(MAGIC));
    }

}