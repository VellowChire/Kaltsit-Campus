package com.amap.api.maps.model.animation;

import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.animation.GLTranslateAnimation;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class TranslateAnimation extends Animation {

    /* JADX INFO: renamed from: x */
    @JBindingInclude
    private double f9267x;

    /* JADX INFO: renamed from: y */
    @JBindingInclude
    private double f9268y;

    public TranslateAnimation(LatLng latLng) {
        this.glAnimation = new GLTranslateAnimation(latLng);
        this.f9267x = latLng.latitude;
        this.f9268y = latLng.longitude;
    }

    @Override // com.amap.api.maps.model.animation.Animation
    public String getAnimationType() {
        return "TranslateAnimation";
    }
}
