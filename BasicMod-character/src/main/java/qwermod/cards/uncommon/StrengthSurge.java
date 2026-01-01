package qwermod.cards.uncommon;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.LoseStrengthPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class StrengthSurge extends BaseCard {

    public static final String ID = makeID(ConjureArmor.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            0 //base cost, -1 for x, -2 for unplayable
    );

    private static final int MAGIC = 0;
    private static final int UPG_MAGIC = 1;

    public StrengthSurge() {
        super(ID, info); //Pass the required information to the BaseCard constructor.
        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int s = p.getPower("Strength").amount;
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, s), s));
        addToBot(new ApplyPowerAction(p, p, new LoseStrengthPower(p, s), s));
        addToBot(new GainEnergyAction(magicNumber));
    }

}