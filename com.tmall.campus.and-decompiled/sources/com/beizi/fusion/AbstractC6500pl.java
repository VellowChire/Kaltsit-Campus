package com.beizi.fusion;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.pl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6500pl {
    /* JADX INFO: renamed from: a */
    public static boolean m23798a(int i) {
        return i >= ((int) (Math.random() * 100.0d)) + 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m23799a(int i, String str) {
        return !TextUtils.isEmpty(str) && i >= AbstractC6530qn.m24023a(str);
    }
}
