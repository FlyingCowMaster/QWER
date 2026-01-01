package qwermod.cards.uncommon;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class ConjureArmor extends BaseCard {

    public static final String ID = makeID(ConjureArmor.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            0 //base cost, -1 for x, -2 for unplayable
    );

    private static final int MAGIC = 5;
    private static final int UPG_MAGIC = -2;

    public ConjureArmor() {
        super(ID, info); //Pass the required information to the BaseCard constructor.
        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int b = p.currentBlock / magicNumber;
        addToBot(new DamageAction(p, new DamageInfo(p, b * magicNumber)));
        addToBot(new ApplyPowerAction(p, p, new PlatedArmorPower(p, b), b));
    }

}