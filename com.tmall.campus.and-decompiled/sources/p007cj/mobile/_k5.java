package p007cj.mobile;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class _k5 {

    /* JADX INFO: renamed from: _a */
    public static final ConcurrentHashMap f1575_a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _b */
    public static final AtomicLong f1576_b = new AtomicLong();

    /* JADX INFO: renamed from: _a */
    public static String m834_a(_k3 _k3Var) {
        StringBuilder sbM779_a = _ib.m779_a("cache_");
        sbM779_a.append(f1576_b.incrementAndGet());
        sbM779_a.append("_");
        sbM779_a.append(System.currentTimeMillis());
        String string = sbM779_a.toString();
        f1575_a.put(string, _k3Var);
        return string;
    }
}
