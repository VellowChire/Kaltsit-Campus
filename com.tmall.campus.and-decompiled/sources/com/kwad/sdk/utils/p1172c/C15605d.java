package com.kwad.sdk.utils.p1172c;

import android.content.Context;
import com.kwad.sdk.core.request.model.C15125b;
import com.kwad.sdk.p1157k.p1158a.C15377d;
import com.kwad.sdk.utils.C15613cf;
import com.kwad.sdk.utils.p1172c.C15603b;
import com.kwad.sdk.utils.p1172c.C15607f;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15605d {
    private static boolean bsN = true;
    private static C15607f bsO;
    private static C15606e bsP;
    private static C15603b bsQ;
    private static C15604c bsR;

    /* JADX INFO: renamed from: p */
    public static List<C15613cf.a> m71308p(Context context, int i) {
        if (bsO == null) {
            bsO = new C15607f();
        }
        C15607f.a aVar = new C15607f.a();
        aVar.mContext = context;
        aVar.maxSize = i;
        return bsO.m71294a(aVar, false);
    }

    /* JADX INFO: renamed from: eI */
    public static String m71305eI(Context context) {
        if (bsP == null) {
            bsP = new C15606e();
        }
        return bsP.m71294a(context, bsN);
    }

    /* JADX INFO: renamed from: k */
    public static C15125b m71307k(boolean z, int i) {
        if (bsQ == null) {
            bsQ = new C15603b();
        }
        C15603b.a aVar = new C15603b.a();
        aVar.bsM = z;
        aVar.aXf = i;
        return bsQ.m71294a(aVar, bsN);
    }

    /* JADX INFO: renamed from: eJ */
    public static C15377d m71306eJ(Context context) {
        if (bsR == null) {
            bsR = new C15604c();
        }
        return bsR.m71294a(context, bsN);
    }
}
