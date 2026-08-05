package net.yourmod.power;

import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.type.CooldownPower;
import io.github.apace100.apoli.power.type.active.ActivePower;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class FullMoonBoostPower extends Power implements ActivePower, CooldownPower {

    private static final double RADIUS = 15.0; // blocks — adjust to taste
    private static final int COOLDOWN_TICKS = 3 * 60 * 20; // 3 min, same in all cases

    private int cooldown = 0;

    public FullMoonBoostPower(PowerType<?> type, LivingEntity entity) {
        super(type, entity);
    }

    @Override
    public void usePower() {
        if (entity.level().isClientSide) return;
        if (isOnCooldown()) return;

        ServerLevel world = (ServerLevel) entity.level();
        boolean fullMoon = world.getMoonPhase() == 0;
        boolean isDay = world.isDay();

        int durationTicks;
        if (fullMoon) {
            durationTicks = ticksUntilDaybreak(world);
        } else if (isDay) {
            durationTicks = 30 * 20;       // 30 sec
        } else {
            durationTicks = 3 * 60 * 20;   // 3 min
        }

        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, durationTicks, 0, false, true, true));
        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, durationTicks, 0, false, true, true));

        // Highlight nearby players with the spectral/glowing outline
        AABB area = entity.getBoundingBox().inflate(RADIUS);
        List<Player> nearby = world.getEntitiesOfClass(Player.class, area, p -> p != entity);
        for (Player p : nearby) {
            p.addEffect(new MobEffectInstance(MobEffects.GLOWING, durationTicks, 0, false, false, false));
        }

        setCooldown(COOLDOWN_TICKS);
    }

    private int ticksUntilDaybreak(ServerLevel world) {
        long time = world.getDayTime() % 24000;
        return (int) (24000 - time); // ticks remaining until time wraps back to 0 (dawn)
    }

    private boolean isOnCooldown() {
        return cooldown > 0;
    }

    private void setCooldown(int ticks) {
        this.cooldown = ticks;
    }

    @Override
    public int getCooldownPeriod() {
        return COOLDOWN_TICKS;
    }

    @Override
    public int getRemainingCooldown() {
        return cooldown;
    }

    @Override
    public void tickCooldown() {
        if (cooldown > 0) cooldown--;
    }
}
