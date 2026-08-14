package p007cj.mobile;

import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _de {
    /* JADX INFO: renamed from: _a */
    public static void m560_a(C1522_f c1522_f) {
        C1587_i c1587_i;
        if (c1522_f == null || (c1587_i = c1522_f.f910_s) == null) {
            return;
        }
        String str = "0";
        if (!c1587_i.f1344_d) {
            c1587_i.f1365_y = "0";
            c1587_i.f1366_z = "0";
            c1587_i.f1338_A = "0";
            c1587_i.f1339_B = "0";
        } else if (C1973_a.m1216_a(c1587_i.f1357_q)) {
            boolean z = _kj.m838_a("sdk_local_enhance_limit", "enhanceLimit") < ((long) c1587_i.f1345_e);
            boolean z2 = System.currentTimeMillis() - _kj.m838_a("sdk_local_enhance_last_time", "enhanceLastTime") > ((long) c1587_i.f1346_f) * 1000;
            if (z && z2) {
                c1587_i.f1365_y = "2";
                c1587_i.f1366_z = "0";
                c1587_i.f1340_C = c1587_i.m764_a(true);
                if (!c1587_i.f1349_i) {
                    c1587_i.f1338_A = "0";
                } else if (_kj.m838_a("sdk_local_enhance_f_click_limit", "fClickLimit") < c1587_i.f1352_l) {
                    c1587_i.f1338_A = "2";
                } else {
                    c1587_i.f1338_A = "1";
                    str = "3";
                }
                c1587_i.f1339_B = str;
                return;
            }
            if (z) {
                c1587_i.f1365_y = "1";
                c1587_i.f1366_z = "2";
                c1587_i.f1338_A = "1";
                c1587_i.f1339_B = "2";
            } else {
                c1587_i.f1365_y = "1";
                c1587_i.f1366_z = "3";
                c1587_i.f1338_A = "1";
                c1587_i.f1339_B = "3";
            }
        } else {
            c1587_i.f1365_y = "1";
            c1587_i.f1366_z = "1";
            c1587_i.f1338_A = "1";
            c1587_i.f1339_B = "1";
        }
        c1587_i.f1340_C = c1587_i.m764_a(false);
    }
}
