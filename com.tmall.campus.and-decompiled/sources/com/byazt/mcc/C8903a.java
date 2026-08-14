package com.byazt.mcc;

import android.os.Bundle;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.mcc.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 944, 63})
public class C8903a {

    /* JADX INFO: renamed from: vf */
    public static C8903a f39447vf;

    /* JADX INFO: renamed from: a */
    public Map<Integer, Bundle> f39448a = Collections.synchronizedMap(new HashMap());

    private C8903a() {
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized C8903a m41556vf() {
        try {
            if (f39447vf == null) {
                f39447vf = new C8903a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39447vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m41559vf(int i, Bundle bundle) {
        this.f39448a.put(Integer.valueOf(i), bundle);
    }

    /* JADX INFO: renamed from: vf */
    public Bundle m41558vf(int i) {
        return this.f39448a.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m41557a(int i) {
        this.f39448a.remove(Integer.valueOf(i));
    }
}
