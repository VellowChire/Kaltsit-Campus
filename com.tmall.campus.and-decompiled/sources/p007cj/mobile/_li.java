package p007cj.mobile;

import android.content.Intent;
import java.util.Map;
import p007cj.mobile.adsdk.lib.helper.imp.C1946_a;

/* JADX INFO: loaded from: classes.dex */
public final class _li {

    /* JADX INFO: renamed from: _a */
    public C1946_a f1792_a;

    /* JADX INFO: renamed from: _b */
    public String f1793_b;

    /* JADX INFO: renamed from: _c */
    public String f1794_c;

    /* JADX INFO: renamed from: _d */
    public Map<String, Object> f1795_d;

    public _li(Intent intent) {
        C1692_s c1692_s = (C1692_s) intent.getSerializableExtra("playerInfo");
        if (c1692_s != null) {
            this.f1793_b = c1692_s.m1099_a();
            this.f1794_c = c1692_s.m1100_b();
            this.f1795_d = c1692_s.m1101_c();
        }
    }
}
