package p007cj.mobile;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public interface _en {
    /* JADX INFO: renamed from: _a */
    void mo617_a();

    /* JADX INFO: renamed from: _a */
    void mo618_a(Context context, C1522_f c1522_f, AtomicBoolean atomicBoolean);

    /* JADX INFO: renamed from: _a */
    void mo619_a(ViewGroup viewGroup);

    /* JADX INFO: renamed from: _a */
    void mo620_a(_dj _djVar);

    /* JADX INFO: renamed from: _a */
    void mo621_a(PtgNativeExpressAd.AdInteractionListener adInteractionListener);

    /* JADX INFO: renamed from: _b */
    void mo622_b();

    /* JADX INFO: renamed from: _c */
    View mo623_c();

    PtgNativeExpressAd.CustomizeVideo getCustomizeVideo();

    void pauseVideo();

    void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener);

    void startVideo();
}
