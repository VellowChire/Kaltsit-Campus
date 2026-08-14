package p007cj.mobile;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _fg {

    /* JADX INFO: renamed from: _g */
    public static _fg f986_g;

    /* JADX INFO: renamed from: _a */
    public final ConcurrentHashMap<String, _fi> f987_a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _b */
    public final ConcurrentHashMap<String, C1522_f> f988_b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _c */
    public final ConcurrentHashMap<String, AdSlot> f989_c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _d */
    public final ConcurrentHashMap<String, PtgInteractionAd.AdInteractionListener> f990_d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _e */
    public final ConcurrentHashMap<String, PtgVideoAdListener> f991_e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _f */
    public final ConcurrentHashMap<String, PtgInteractionPortraitActivity.InterfaceC2064_d> f992_f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _a */
    public static _fg m667_a() {
        if (f986_g == null) {
            synchronized (_fg.class) {
                try {
                    if (f986_g == null) {
                        f986_g = new _fg();
                    }
                } finally {
                }
            }
        }
        return f986_g;
    }

    /* JADX INFO: renamed from: _a */
    public final void m668_a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f987_a.remove(str);
        this.f988_b.remove(str);
        this.f989_c.remove(str);
        this.f990_d.remove(str);
        this.f991_e.remove(str);
        this.f992_f.remove(str);
    }

    /* JADX INFO: renamed from: _a */
    public final void m669_a(String str, String str2) {
        PtgInteractionAd.AdInteractionListener adInteractionListener;
        if (TextUtils.isEmpty(str) || (adInteractionListener = this.f990_d.get(str)) == null) {
            return;
        }
        AdErrorImpl adErrorImpl = new AdErrorImpl();
        adErrorImpl.f2472_c = PtgApiProvider.providerName;
        adErrorImpl.f2473_d = 10016;
        adErrorImpl.f2474_e = str2;
        adErrorImpl.f2470_a = 10016;
        adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_1;
        adInteractionListener.onRenderError(adErrorImpl);
    }
}
