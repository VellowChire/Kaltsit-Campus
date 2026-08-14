package com.kwad.sdk.utils.p1170a;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15637y;
import com.kwad.sdk.utils.p1170a.C15540c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15542e {
    static ExecutorService biO = Executors.newSingleThreadExecutor();
    static boolean bpr = init();

    private static boolean init() {
        C15541d.setExecutor(biO);
        C15541d.m70773a(new C15540c.d() { // from class: com.kwad.sdk.utils.a.e.1
            @Override // com.kwad.sdk.utils.p1170a.C15540c.d
            /* JADX INFO: renamed from: i */
            public final void mo70771i(String str, String str2) {
                C14994c.m68254i("UnionKv", "name:" + str + " msg:" + str2);
            }

            @Override // com.kwad.sdk.utils.p1170a.C15540c.d
            /* JADX INFO: renamed from: a */
            public final void mo70769a(String str, Exception exc) {
                C14994c.m68256w("UnionKv", "name:" + str + " msg:" + Log.getStackTraceString(exc));
            }

            @Override // com.kwad.sdk.utils.p1170a.C15540c.d
            /* JADX INFO: renamed from: e */
            public final void mo70770e(String str, Throwable th) {
                C14994c.m68249e("UnionKv", "name:" + str + " msg:" + Log.getStackTraceString(th));
            }
        });
        bpr = true;
        return true;
    }

    /* JADX INFO: renamed from: aF */
    public static C15540c m70774aF(@NonNull Context context, String str) {
        if (!bpr) {
            init();
        }
        return new C15540c.a(C15637y.m71448T(context, "ks_union"), str).m70762XC();
    }
}
