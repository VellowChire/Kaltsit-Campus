package com.amap.api.maps.model.particle;

import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class CurveSizeOverLife extends SizeOverLife {

    /* JADX INFO: renamed from: x */
    private float f9269x;

    /* JADX INFO: renamed from: y */
    private float f9270y;

    /* JADX INFO: renamed from: z */
    private float f9271z;

    @Override // com.amap.api.maps.model.particle.SizeOverLife
    public float getSizeX(float f) {
        return 0.0f;
    }

    @Override // com.amap.api.maps.model.particle.SizeOverLife
    public float getSizeY(float f) {
        return 0.0f;
    }

    @Override // com.amap.api.maps.model.particle.SizeOverLife
    public float getSizeZ(float f) {
        return 0.0f;
    }

    public CurveSizeOverLife(float f, float f2, float f3) {
        this.f9269x = f;
        this.f9270y = f2;
        this.f9271z = f3;
        this.type = 0;
    }
}
