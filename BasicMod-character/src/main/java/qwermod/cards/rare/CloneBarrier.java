package qwermod.cards.rare;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.NextTurnBlockPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class CloneBarrier extends BaseCard {

    public static final String ID = makeID(CloneBarrier.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            2 //base cost, -1 for x, -2 for unplayable
    );

    private static final int BLOCK = 0;
    private static final int MAGIC = 0;
    private static final int UPG_COST = 1;

    public CloneBarrier() {
        super(ID, info); //Pass the required information to the BaseCard constructor.

        setBlock(BLOCK); //Sets the card's block and how much it changes when upgraded.
        setMagic(MAGIC);
        setCostUpgrade(UPG_COST);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int b = p.currentBlock;
        addToBot(new ApplyPowerAction(p, p, new NextTurnBlockPower(p, b), b));
    }
}