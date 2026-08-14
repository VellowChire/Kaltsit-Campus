package com.amap.api.maps.model.particle;

import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class RandomVelocityBetweenTwoConstants extends VelocityGenerate {

    @JBindingExclude
    private Random random = new Random();

    /* JADX INFO: renamed from: x1 */
    private float f9280x1;

    /* JADX INFO: renamed from: x2 */
    private float f9281x2;

    /* JADX INFO: renamed from: y1 */
    private float f9282y1;

    /* JADX INFO: renamed from: y2 */
    private float f9283y2;

    /* JADX INFO: renamed from: z1 */
    private float f9284z1;

    /* JADX INFO: renamed from: z2 */
    private float f9285z2;

    public RandomVelocityBetweenTwoConstants(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f9280x1 = f;
        this.f9282y1 = f2;
        this.f9284z1 = f3;
        this.f9281x2 = f4;
        this.f9283y2 = f5;
        this.f9285z2 = f6;
        this.type = 0;
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getX() {
        float fNextFloat = this.random.nextFloat();
        float f = this.f9281x2;
        float f2 = this.f9280x1;
        return (fNextFloat * (f - f2)) + f2;
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getY() {
        float fNextFloat = this.random.nextFloat();
        float f = this.f9283y2;
        float f2 = this.f9282y1;
        return (fNextFloat * (f - f2)) + f2;
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getZ() {
        float fNextFloat = this.random.nextFloat();
        float f = this.f9285z2;
        float f2 = this.f9284z1;
        return (fNextFloat * (f - f2)) + f2;
    }
}
