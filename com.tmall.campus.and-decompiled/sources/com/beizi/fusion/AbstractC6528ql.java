package com.beizi.fusion;

import java.util.Random;

/* JADX INFO: renamed from: com.beizi.fusion.ql */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6528ql {

    /* JADX INFO: renamed from: a */
    private static final Random f25955a = new Random();

    /* JADX INFO: renamed from: a */
    public static float m24018a(float f) {
        float f2 = 1.05f * f;
        float fNextFloat = ((1.0f - f25955a.nextFloat()) * (f2 - f)) + f;
        return fNextFloat <= f ? f + Float.MIN_NORMAL : fNextFloat > f2 ? f2 : fNextFloat;
    }
}
