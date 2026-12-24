package net.numerikal.meo.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class KnappingSparkParticle extends SimpleAnimatedParticle{
    public KnappingSparkParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z, sprites, 0f);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.quadSize *= 2f;
        this.lifetime = 9;
        this.setFadeColor(0xF3CB21);
        this.setSpriteFromAge(sprites);
    }
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(final SimpleParticleType options, final ClientLevel level, final double x, final double y, final double z, final double xAux, final double yAux, final double zAux, final RandomSource random) {
            return new KnappingSparkParticle(level, x, y, z, this.sprites);
        }
    }
}
