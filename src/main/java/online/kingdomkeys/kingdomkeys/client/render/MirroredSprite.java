package online.kingdomkeys.kingdomkeys.client.render;

import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

/** Sprite upside down, so an animation that scrolls down scrolls up */
public class MirroredSprite extends TextureAtlasSprite {

	private final TextureAtlasSprite sprite;

	@SuppressWarnings("deprecation")
	public MirroredSprite(TextureAtlasSprite sprite) {
		super(TextureAtlas.LOCATION_BLOCKS, sprite.contents(), 1, 1, sprite.getX(), sprite.getY());
		this.sprite = sprite;
	}

	@Override
	public float getU0() {
		return sprite.getU0();
	}

	@Override
	public float getU1() {
		return sprite.getU1();
	}

	@Override
	public float getU(float u) {
		return sprite.getU(u);
	}

	@Override
	public float getV0() {
		return sprite.getV1();
	}

	@Override
	public float getV1() {
		return sprite.getV0();
	}

	@Override
	public float getV(float v) {
		return sprite.getV(1 - v);
	}

	@Override
	public float uvShrinkRatio() {
		return sprite.uvShrinkRatio();
	}
}
