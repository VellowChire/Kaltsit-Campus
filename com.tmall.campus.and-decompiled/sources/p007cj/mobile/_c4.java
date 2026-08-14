package p007cj.mobile;

import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class _c4 {
    /* JADX INFO: renamed from: _a */
    public static void m488_a(int i, String str, Object obj, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        nativeExpressAdListener.onError(new AdErrorImpl(i, str, obj));
    }
}
