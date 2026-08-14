package p007cj.mobile;

import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _in {
    /* JADX INFO: renamed from: _a */
    public static boolean m796_a(int i) {
        if (PtgAdSdk.getContext() == null) {
            return false;
        }
        return i != 1 ? i == 2 && _gx.m727_b(PtgAdSdk.getContext()) == 1 : -1 != _gx.m727_b(PtgAdSdk.getContext());
    }
}
