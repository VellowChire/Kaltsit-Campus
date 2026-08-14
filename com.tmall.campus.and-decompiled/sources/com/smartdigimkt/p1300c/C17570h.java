package com.smartdigimkt.p1300c;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C17570h {

    /* JADX INFO: renamed from: n */
    public static volatile C17570h f65190n;

    /* JADX INFO: renamed from: b */
    public C17563a f65192b;

    /* JADX INFO: renamed from: i */
    public final JSONObject f65199i;

    /* JADX INFO: renamed from: a */
    public final String f65191a = C17570h.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final Object f65196f = new Object();

    /* JADX INFO: renamed from: g */
    public String f65197g = null;

    /* JADX INFO: renamed from: h */
    public String f65198h = null;

    /* JADX INFO: renamed from: j */
    public String f65200j = "";

    /* JADX INFO: renamed from: k */
    public int f65201k = 0;

    /* JADX INFO: renamed from: l */
    public boolean f65202l = false;

    /* JADX INFO: renamed from: m */
    public boolean f65203m = false;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f65193c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f65194d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f65195e = new AtomicBoolean(false);

    public C17570h() {
        this.f65199i = null;
        this.f65199i = new JSONObject();
    }

    /* JADX INFO: renamed from: a */
    public static C17570h m76520a() {
        if (f65190n == null) {
            synchronized (C17570h.class) {
                try {
                    if (f65190n == null) {
                        f65190n = new C17570h();
                    }
                } finally {
                }
            }
        }
        return f65190n;
    }

    /* JADX INFO: renamed from: a */
    public final void m76522a(Context context, int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i2 = this.f65201k;
        if (i == i2 || i2 == 0) {
            synchronized (this.f65196f) {
                try {
                    this.f65200j = new JSONObject(str).getString("ua");
                    String strM78249b = AbstractC19240d.m78249b(str);
                    this.f65197g = strM78249b;
                    this.f65199i.put(C3719b.f5133m, strM78249b);
                } catch (Throwable unused) {
                }
                m76521a(context);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76521a(Context context) {
        synchronized (this.f65196f) {
            try {
                if (this.f65195e.get()) {
                    if (TextUtils.isEmpty(this.f65197g)) {
                        return;
                    }
                    if (TextUtils.isEmpty(this.f65198h)) {
                        return;
                    }
                    if (this.f65194d.get()) {
                        return;
                    }
                    this.f65194d.set(true);
                    C19202e.m78157a().m78165c(new RunnableC17569g(this, context));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
