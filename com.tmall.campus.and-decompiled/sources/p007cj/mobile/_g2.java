package p007cj.mobile;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _g2 {

    /* JADX INFO: renamed from: _a */
    public HashMap f1050_a = new HashMap(100);

    /* JADX INFO: renamed from: _a */
    public final void m700_a(String str) {
        this.f1050_a.remove(str);
    }

    /* JADX INFO: renamed from: _b */
    public final _ds m701_b(String str) {
        return (_ds) this.f1050_a.get(str);
    }
}
