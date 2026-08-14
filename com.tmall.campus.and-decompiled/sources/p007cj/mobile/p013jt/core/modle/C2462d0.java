package p007cj.mobile.p013jt.core.modle;

import java.util.HashMap;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2462d0 {

    /* JADX INFO: renamed from: c */
    public static volatile C2462d0 f3669c;

    /* JADX INFO: renamed from: a */
    public boolean f3670a = true;

    /* JADX INFO: renamed from: b */
    public HashMap f3671b;

    /* JADX INFO: renamed from: a */
    public static C2462d0 m1686a() {
        if (f3669c == null) {
            synchronized (C2462d0.class) {
                try {
                    if (f3669c == null) {
                        f3669c = new C2462d0();
                    }
                } finally {
                }
            }
        }
        return f3669c;
    }
}
