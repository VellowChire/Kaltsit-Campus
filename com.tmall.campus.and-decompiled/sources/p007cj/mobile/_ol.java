package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ol implements Error {

    /* JADX INFO: renamed from: _a */
    public static final _ol f2278_a = new _ol();

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        Logger.m1205e(adError.getMessage());
    }
}
