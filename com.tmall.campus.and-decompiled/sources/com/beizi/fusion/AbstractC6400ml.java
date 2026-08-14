package com.beizi.fusion;

import java.util.Random;

/* JADX INFO: renamed from: com.beizi.fusion.ml */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6400ml {
    /* JADX INFO: renamed from: a */
    public static boolean m23030a(int i) {
        float fNextInt = new Random().nextInt(100);
        AbstractC6440nh.m23344c("BeiZisAd", "ratio = " + fNextInt + ",ratioCheckNum = " + i);
        return fNextInt < ((float) i);
    }
}
