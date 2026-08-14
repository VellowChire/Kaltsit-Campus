package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;

/* JADX INFO: loaded from: classes.dex */
public final class _o2 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f2222_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgSDKConfig f2223_b;

    public _o2(Context context, PtgSDKConfig ptgSDKConfig) {
        this.f2222_a = context;
        this.f2223_b = ptgSDKConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ArrayList arrayList = _o4.f2226_a;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((_ep) it.next()).mo625_a(this.f2222_a, this.f2223_b);
            }
            if (_o4.f2227_b != null) {
                Context context = this.f2222_a;
                PtgSDKConfig ptgSDKConfig = this.f2223_b;
                try {
                    if (PtgAdSdk.getConfig().getSdkLogoId() == 0) {
                        String sdkLogoUrl = PtgAdSdk.getConfig().getSdkLogoUrl();
                        if (!TextUtils.isEmpty(sdkLogoUrl)) {
                            _ev.m636_a(sdkLogoUrl, (_id) null);
                        }
                    }
                } catch (Exception unused) {
                }
                new _hp().mo625_a(context, ptgSDKConfig);
            }
        } catch (Exception unused2) {
        }
    }
}
