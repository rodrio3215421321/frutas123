package com.onepiece.fruits.ability.hie;
import com.onepiece.fruits.ability.*;
import com.onepiece.fruits.particle.ModParticles;
import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class IceAwakening extends FruitAbility {
    private static final int MAX=600;
    public IceAwakening() { super(FruitType.HIE_HIE, "ice_awakening", "Ice Awakening", 3600, 200, AbilityType.TOGGLE); }
    @Override public boolean canActivate(PlayerEntity p){if(!super.canActivate(p))return false;FruitPlayerData d=FruitPlayerData.get(p);return d!=null&&d.getMasteryLevel()>=60;}
    @Override public void onActivate(PlayerEntity p, World w, AbilityContext ctx) { FruitPlayerData d=FruitPlayerData.get(p); if(d!=null){d.setAwakened(true);d.triggerAnimation("ice_awakening_activate",60);}
        if(w instanceof ServerWorld sw){Vec3d c=p.getPos().add(0,p.getEyeHeight(p.getPose())*0.5,0);for(int r=0;r<5;r++){double rr=1.0+r*0.4;for(int i=0;i<25;i++){double th=i/25.0*Math.PI*2;double x=c.x+rr*Math.cos(th);double z=c.z+rr*Math.sin(th);double y=c.y+(Math.random()-0.5)*p.getHeight();sw.spawnParticles(ModParticles.ICE_SHARD,x,y,z,1,0,0,0,0);sw.spawnParticles(ParticleTypes.SNOWFLAKE,x,y,z,1,0.1,0.2,0.1,0.05);}}
        w.playSound(null,p.getBlockPos(),SoundEvents.ENTITY_ENDER_DRAGON_GROWL,SoundCategory.PLAYERS,2.0f,0.3f);w.playSound(null,p.getBlockPos(),SoundEvents.BLOCK_BEACON_ACTIVATE,SoundCategory.PLAYERS,1.5f,0.4f);
        }
    }
    @Override public void onTick(PlayerEntity p, World w, int t) { FruitPlayerData d=FruitPlayerData.get(p); if(d==null||!d.isAwakened()){deactivate(p,w);return;} if(t>=MAX){deactivate(p,w);return;}
        if(t%10==0){d.consumeStamina(5);if(d.getStamina()<=0){deactivate(p,w);return;}}
        if(t%2==0&&w instanceof ServerWorld sw){Vec3d c=p.getPos().add(0,p.getEyeHeight(p.getPose())*0.5,0);for(int i=0;i<4;i++){double th=Math.random()*Math.PI*2;double r=0.6+Math.random()*0.8;double y=c.y+Math.random()*p.getHeight();double x=c.x+r*Math.cos(th);double z=c.z+r*Math.sin(th);sw.spawnParticles(ModParticles.ICE_SHARD,x,y,z,1,0,0.1,0,0.02);sw.spawnParticles(ParticleTypes.SNOWFLAKE,x,y,z,1,0.05,0.15,0.05,0.02);}}
    } @Override public void onDeactivate(PlayerEntity p, World w) { FruitPlayerData d=FruitPlayerData.get(p); if(d!=null){d.setAwakened(false);d.triggerAnimation("ice_awakening_deactivate",40);}
        if(w instanceof ServerWorld sw){Vec3d c=p.getPos().add(0,p.getEyeHeight(p.getPose())*0.5,0);for(int i=0;i<30;i++){double th=Math.random()*Math.PI*2;double r=1.0+Math.random();double x=c.x+r*Math.cos(th);double z=c.z+r*Math.sin(th);double y=c.y+Math.random()*p.getHeight();sw.spawnParticles(ParticleTypes.SNOWFLAKE,x,y,z,1,0.2,0.2,0.2,0.05);}}
        w.playSound(null,p.getBlockPos(),SoundEvents.BLOCK_GLASS_BREAK,SoundCategory.PLAYERS,1.5f,0.5f);
    }
}
