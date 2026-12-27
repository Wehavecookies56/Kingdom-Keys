package online.kingdomkeys.kingdomkeys.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;

public class GummiEngineSoundInstance extends AbstractTickableSoundInstance {
	private final GummiShipEntity ship;

	// The ship the player is riding is heard from inside: following it around in the world makes the sound choppy
	private final boolean own;

	public GummiEngineSoundInstance(GummiShipEntity ship) {
		super(ModSounds.gummiEngine.get(), SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
		this.ship = ship;
		this.looping = true;
		this.delay = 0;
		this.volume = 0.01F;
		this.pitch = 0.8F;
		this.own = isOwn();
		if (own) {
			this.relative = true;
			this.attenuation = SoundInstance.Attenuation.NONE;
		} else {
			follow();
		}
	}

	@Override
	public boolean canStartSilent() {
		return true;
	}

	private boolean isOwn() {
		return Minecraft.getInstance().player != null && Minecraft.getInstance().player.getVehicle() == ship;
	}

	private void follow() {
		x = ship.getX();
		y = ship.getY();
		z = ship.getZ();
	}

	@Override
	public void tick() {
		// Getting on or off starts the sound over, as the other kind
		if (ship.isRemoved() || own != isOwn() || (!ship.isVehicle() && volume <= 0.02F)) {
			stop();
			return;
		}
		if (!own) {
			follow();
		}
		// Position delta, since only the pilot's client has a velocity for the ship
		double speed = Math.sqrt(ship.distanceToSqr(ship.xo, ship.yo, ship.zo));
		boolean running = ship.isVehicle() && ship.getFuel() > 0;
		float targetVolume = !running ? 0F : ship.isThrusting() ? (own ? 0.45F : 0.6F) : (own ? 0.15F : 0.2F);
		volume = Mth.lerp(0.15F, volume, targetVolume);
		pitch = Mth.lerp(0.1F, pitch, 0.75F + (float) Math.min(speed * 0.5, 0.9));
	}
}
