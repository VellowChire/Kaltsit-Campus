package com.anythink.core.common.p191u;

import android.content.Context;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p200c.C5157b;

/* JADX INFO: renamed from: com.anythink.core.common.u.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5159e {

    /* JADX INFO: renamed from: b */
    private static volatile C5159e f17379b;

    /* JADX INFO: renamed from: a */
    protected Context f17380a;

    private C5159e(Context context) {
        this.f17380a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C5159e m14054a(Context context) {
        if (f17379b == null) {
            synchronized (C5159e.class) {
                try {
                    if (f17379b == null) {
                        f17379b = new C5159e(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17379b;
    }

    /* JADX INFO: renamed from: a */
    public static void m14055a(int i, AbstractC4651bw abstractC4651bw) {
        m14057a(i, abstractC4651bw, null, -1L);
    }

    /* JADX INFO: renamed from: a */
    public static void m14056a(int i, AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        m14057a(i, abstractC4651bw, c4652bx, -1L);
    }

    /* JADX INFO: renamed from: a */
    public static void m14057a(int i, AbstractC4651bw abstractC4651bw, C4652bx c4652bx, long j) {
        if (abstractC4651bw == null) {
            return;
        }
        synchronized (abstractC4651bw) {
            C5157b.m14030a(i, c4652bx, true);
            C5157b.m14027a(i, abstractC4651bw);
        }
        C5133a.m13904a().m13910a(i, abstractC4651bw, c4652bx, j);
    }
}
