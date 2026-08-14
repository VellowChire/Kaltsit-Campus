package com.kwad.sdk.core.videocache.p1131c;

import android.content.Context;
import com.kwad.sdk.core.videocache.C15197f;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15190a {
    private static C15197f baG;

    /* JADX INFO: renamed from: cm */
    public static C15197f m69351cm(Context context) {
        return m69349b(context, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static C15197f m69349b(Context context, int i, int i2) {
        C15197f c15197f = baG;
        if (c15197f != null) {
            return c15197f;
        }
        C15197f c15197fM69350c = m69350c(context, i, i2);
        baG = c15197fM69350c;
        return c15197fM69350c;
    }

    /* JADX INFO: renamed from: c */
    private static C15197f m69350c(Context context, int i, int i2) {
        return new C15197f.a(context).m69389aO(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE).m69390eN(i).m69391eO(i2).m69388OY();
    }
}
