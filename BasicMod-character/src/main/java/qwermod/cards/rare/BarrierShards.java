package qwermod.cards.rare;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.powers.BarrierShardsPower;
import qwermod.util.CardStats;

public class BarrierShards extends BaseCard {

    public static final String ID = makeID(qwermod.cards.rare.BarrierShards.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            1 //base cost, -1 for x, -2 for unplayable
    );

    private static final int UPG_COST = 0;

    public BarrierShards() {
        super(ID, info); //Pass the required information to the BaseCard constructor.
        setCostUpgrade(UPG_COST);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new BarrierShardsPower(p, 1),1));
    }

}