package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.ag */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6003ag {
    /* JADX INFO: renamed from: a */
    public static InterfaceC6815zc m19520a(Context context, String str, boolean z) {
        str.getClass();
        switch (str) {
            case "invoke":
                return new C6171eg(context);
            case "sensor":
                if (z) {
                    return new C6598t8(context);
                }
                return null;
            case "clickslide":
                return new C6459o8(context, true);
            case "opt":
                return new C6795yk(context);
            case "opts":
                return new C6208fo(context);
            case "optt":
                return new C6180ep(context);
            case "click":
                return new C6179eo(context);
            case "mixed":
                if (z) {
                    return new C6090bi(context);
                }
                return null;
            case "shake":
                if (z) {
                    return new C6101c1(context);
                }
                return null;
            case "slide":
                return new C6459o8(context, false);
            default:
                return null;
        }
    }
}
