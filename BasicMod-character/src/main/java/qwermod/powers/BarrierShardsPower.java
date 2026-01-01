package qwermod.powers;

import com.evacipated.cardcrawl.mod.stslib.powers.interfaces.OnMyBlockBrokenPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageRandomEnemyAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

import static qwermod.QwerMod.makeID;

public class BarrierShardsPower extends BasePower implements OnMyBlockBrokenPower {
    public static final String POWER_ID = makeID(BarrierShardsPower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    private int BLOCK_TRACKER = 0;

    public BarrierShardsPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, owner, amount, true);
        BLOCK_TRACKER = owner.currentBlock;
    }

    @Override
    public void onGainedBlock(float block) {
        int b = owner.currentBlock + (int) block;
        if (b > BLOCK_TRACKER) {
            BLOCK_TRACKER = b;
            updateDescription();
        }
    }

    @Override
    public void atStartOfTurnPostDraw() {
        int b = owner.currentBlock;
        if (b == 0) {
            BLOCK_TRACKER = b;
        }
        updateDescription();
    }

    @Override
    public void onMyBlockBroken() {
        int d = BLOCK_TRACKER * amount;
        addToBot(new DamageRandomEnemyAction(new DamageInfo(owner, d, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        BLOCK_TRACKER = 0;
    }

    @Override
    public void updateDescription() {
        int d = BLOCK_TRACKER * amount;
        this.description = this.DESCRIPTIONS[0] + d + this.DESCRIPTIONS[1];
    }

}
