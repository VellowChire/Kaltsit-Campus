package com.beizi.fusion;

import android.util.Log;

/* JADX INFO: renamed from: com.beizi.fusion.ak */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6007ak {

    /* JADX INFO: renamed from: a */
    private static boolean f22790a = false;

    /* JADX INFO: renamed from: a */
    public static void m19535a(Object obj) {
        if (f22790a) {
            if (obj == null) {
                obj = "<null>";
            }
            Log.d("OAID", obj.toString());
        }
    }
}
