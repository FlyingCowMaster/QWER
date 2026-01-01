package qwermod.cards.uncommon;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.powers.HystericalPower;
import qwermod.util.CardStats;

public class HystericalStrength extends BaseCard {

    public static final String ID = makeID(HystericalStrength.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1 //base cost, -1 for x, -2 for unplayable
    );

    private static final int MAGIC = 5;
    private static final int UPG_MAGIC = 3;

    public HystericalStrength() {
        super(ID, info); //Pass the required information to the BaseCard constructor.

        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, MAGIC), MAGIC));
        addToBot(new ApplyPowerAction(p, p, new HystericalPower(p, 1), 1));
    }
}