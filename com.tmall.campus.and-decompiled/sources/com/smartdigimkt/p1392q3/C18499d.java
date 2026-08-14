package com.smartdigimkt.p1392q3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.q3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18499d {

    /* JADX INFO: renamed from: d */
    public static volatile C18499d f68351d;

    /* JADX INFO: renamed from: b */
    public String f68353b;

    /* JADX INFO: renamed from: a */
    public final String f68352a = C18499d.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f68354c = new AtomicBoolean(false);

    public C18499d() {
        C19202e.m78157a().m78163a(new RunnableC18496a(this), 0L, 7);
    }

    /* JADX INFO: renamed from: a */
    public static C18499d m77493a() {
        if (f68351d == null) {
            synchronized (C17534a0.class) {
                try {
                    if (f68351d == null) {
                        f68351d = new C18499d();
                    }
                } finally {
                }
            }
        }
        return f68351d;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m77494a(Context context) {
        try {
            if (TextUtils.isEmpty(this.f68353b)) {
                this.f68353b = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "app_default_h5_zip_url");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f68353b;
    }
}
