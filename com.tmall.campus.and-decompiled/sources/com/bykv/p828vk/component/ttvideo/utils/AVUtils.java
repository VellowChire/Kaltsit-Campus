package com.bykv.p828vk.component.ttvideo.utils;

/* JADX INFO: loaded from: classes4.dex */
public class AVUtils {

    public static class ScaleInfo {

        /* JADX INFO: renamed from: h */
        public int f51879h;

        /* JADX INFO: renamed from: w */
        public int f51880w;

        /* JADX INFO: renamed from: x */
        public int f51881x;

        /* JADX INFO: renamed from: y */
        public int f51882y;
    }

    public static final ScaleInfo getScaleInfoFromSize(float f, float f2, float f3, float f4) {
        ScaleInfo scaleInfo = new ScaleInfo();
        float f5 = f / f2;
        scaleInfo.f51880w = (int) f3;
        int i = (int) (f3 / f5);
        scaleInfo.f51879h = i;
        if (i < f4) {
            scaleInfo.f51879h = (int) f4;
            scaleInfo.f51880w = (int) (f5 * f4);
        }
        int i2 = scaleInfo.f51879h;
        int i3 = ((int) (i2 - f4)) >> 1;
        scaleInfo.f51882y = i3;
        int i4 = scaleInfo.f51880w;
        int i5 = ((int) (i4 - f3)) >> 1;
        scaleInfo.f51881x = i5;
        if (i2 > f4) {
            scaleInfo.f51882y = 0 - i3;
        }
        if (i4 > f3) {
            scaleInfo.f51881x = 0 - i5;
        }
        return scaleInfo;
    }
}
