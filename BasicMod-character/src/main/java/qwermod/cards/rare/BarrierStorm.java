package qwermod.cards.rare;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import qwermod.cards.BaseCard;
import qwermod.character.Qwer;
import qwermod.util.CardStats;

public class BarrierStorm extends BaseCard {

    public static final String ID = makeID(qwermod.cards.rare.BarrierStorm.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Qwer.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            2 //base cost, -1 for x, -2 for unplayable
    );

    private static final int DAMAGE = 0;
    private static final int UPG_COST = 1;

    public BarrierStorm() {
        super(ID, info); //Pass the required information to the BaseCard constructor.
        setDamage(DAMAGE); //Sets the card's damage and how much it changes when upgraded.
        setCostUpgrade(UPG_COST);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractPower dex = AbstractDungeon.player.getPower("Dexterity");
        if (dex != null) {
            for (int i = 0; i < dex.amount; i++) {
                addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SHIELD));
            }
        }
    }

}