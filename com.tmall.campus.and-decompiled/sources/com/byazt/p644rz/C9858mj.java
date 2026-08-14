package com.byazt.p644rz;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.rz.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 120})
public final class C9858mj {

    /* JADX INFO: renamed from: a */
    public static HashMap<Integer, C9857i> f44272a;

    /* JADX INFO: renamed from: t */
    public static HashMap<Integer, C9860vf> f44273t;

    /* JADX INFO: renamed from: vf */
    public static volatile C9858mj f44274vf;

    private C9858mj() {
        f44272a = new HashMap<>();
        f44273t = new HashMap<>();
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized C9858mj m47384vf() {
        try {
            if (f44274vf == null) {
                synchronized (C9858mj.class) {
                    try {
                        if (f44274vf == null) {
                            f44274vf = new C9858mj();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f44274vf;
    }

    /* JADX INFO: renamed from: vf */
    public C9857i m47385vf(int i) {
        C9857i c9857i = f44272a.get(Integer.valueOf(i));
        if (c9857i != null) {
            return c9857i;
        }
        C9857i c9857i2 = new C9857i(i);
        f44272a.put(Integer.valueOf(i), c9857i2);
        return c9857i2;
    }

    /* JADX INFO: renamed from: vf */
    public C9860vf m47386vf(int i, Context context) {
        C9860vf c9860vf = f44273t.get(Integer.valueOf(i));
        if (c9860vf != null) {
            return c9860vf;
        }
        C9860vf c9860vf2 = new C9860vf(context, i);
        f44273t.put(Integer.valueOf(i), c9860vf2);
        return c9860vf2;
    }
}
