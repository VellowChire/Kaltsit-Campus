package com.beizi.fusion;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.f1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6185f1 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC6196fc m21132a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "complain":
                return new C6156e1();
            case "conditionclose":
                return new C6352l1();
            case "close":
                return new C6129d1();
            case "voiceswitch":
                return new C6324k1();
            case "downloadInfo":
                return new C6241h1();
            default:
                if (i == 0) {
                    return new C6213g1();
                }
                if (i == 1) {
                    return new C6269i1();
                }
                if (i == 2) {
                    return new C6296j1();
                }
                return null;
        }
    }
}
