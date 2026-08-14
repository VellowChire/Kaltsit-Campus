package com.anythink.core.common.inner.p136ui.p142e;

import android.content.Context;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4789c {

    /* JADX INFO: renamed from: a */
    public static final int f14450a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f14451b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f14452c = 3;

    /* JADX INFO: renamed from: d */
    public static final int f14453d = 4;

    /* JADX INFO: renamed from: e */
    public static final int f14454e = 6;

    /* JADX INFO: renamed from: f */
    public static final int f14455f = 7;

    /* JADX INFO: renamed from: a */
    public static int m11226a(Context context, AbstractC4681w abstractC4681w) {
        int iM10529v = abstractC4681w.m10529v();
        if (iM10529v == 1 || iM10529v == 4) {
            return C5202p.m14641a(context, "myoffer_cta_install_now", "string");
        }
        return C5202p.m14641a(context, "myoffer_cta_learn_more", "string");
    }

    /* JADX INFO: renamed from: a */
    private static int m11225a(Context context, int i) {
        return (i == 1 || i == 4) ? C5202p.m14641a(context, "myoffer_shake_full_title_download_type", "string") : C5202p.m14641a(context, "myoffer_shake_full_title", "string");
    }
}
