package com.amap.api.maps.model.particle;

import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class RandomColorBetWeenTwoConstants extends ColorGenerate {

    /* JADX INFO: renamed from: a */
    private float f9272a;

    /* JADX INFO: renamed from: a1 */
    private float f9273a1;

    /* JADX INFO: renamed from: b */
    private float f9274b;

    /* JADX INFO: renamed from: b1 */
    private float f9275b1;

    /* JADX INFO: renamed from: g */
    private float f9276g;

    /* JADX INFO: renamed from: g1 */
    private float f9277g1;

    /* JADX INFO: renamed from: r */
    private float f9278r;

    /* JADX INFO: renamed from: r1 */
    private float f9279r1;

    @JBindingExclude
    private float[] color = {1.0f, 1.0f, 1.0f, 1.0f};

    @JBindingExclude
    private Random random = new Random();

    @JBindingExclude
    public RandomColorBetWeenTwoConstants(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f9278r = f / 255.0f;
        this.f9276g = f2 / 255.0f;
        this.f9274b = f3 / 255.0f;
        this.f9272a = f4 / 255.0f;
        this.f9279r1 = f5 / 255.0f;
        this.f9277g1 = f6 / 255.0f;
        this.f9275b1 = f7 / 255.0f;
        this.f9273a1 = f8 / 255.0f;
        this.type = 0;
    }

    @Override // com.amap.api.maps.model.particle.ColorGenerate
    public float[] getColor() {
        float[] fArr = this.color;
        float fNextFloat = this.random.nextFloat();
        float f = this.f9279r1;
        float f2 = this.f9278r;
        fArr[0] = (fNextFloat * (f - f2)) + f2;
        float[] fArr2 = this.color;
        float fNextFloat2 = this.random.nextFloat();
        float f3 = this.f9277g1;
        float f4 = this.f9276g;
        fArr2[1] = (fNextFloat2 * (f3 - f4)) + f4;
        float[] fArr3 = this.color;
        float fNextFloat3 = this.random.nextFloat();
        float f5 = this.f9275b1;
        float f6 = this.f9274b;
        fArr3[2] = (fNextFloat3 * (f5 - f6)) + f6;
        float[] fArr4 = this.color;
        float fNextFloat4 = this.random.nextFloat();
        float f7 = this.f9273a1;
        float f8 = this.f9272a;
        fArr4[3] = (fNextFloat4 * (f7 - f8)) + f8;
        return this.color;
    }
}
