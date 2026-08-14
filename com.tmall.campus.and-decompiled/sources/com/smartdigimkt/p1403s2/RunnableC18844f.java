package com.smartdigimkt.p1403s2;

import android.text.TextUtils;
import com.smartdigimkt.p1434x2.C19197b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.smartdigimkt.s2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18844f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18842d f68835a;

    public RunnableC18844f(C18842d c18842d) {
        this.f68835a = c18842d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C18842d c18842d = this.f68835a;
            Object obj = c18842d.f68827b;
            C19197b c19197b = c18842d.f68828c;
            if (c19197b == null || obj == null) {
                return;
            }
            Object[] objArr = {c18842d, TextUtils.isEmpty(c18842d.f68831f) ? "{}" : this.f68835a.f68831f};
            Method method = c19197b.f70772a;
            if (method == null) {
                return;
            }
            try {
                method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Throwable unused) {
        }
    }
}
