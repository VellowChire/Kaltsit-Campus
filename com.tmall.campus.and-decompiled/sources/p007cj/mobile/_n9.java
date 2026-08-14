package p007cj.mobile;

import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.p011ot.LruDiskUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _n9 implements _hw {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ boolean f2094_a = true;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _hw f2095_b;

    public _n9(_hw _hwVar) {
        this.f2095_b = _hwVar;
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo503_a(_cg _cgVar, _ck _ckVar) {
        if (this.f2094_a) {
            this.f2095_b.mo503_a(_cgVar, _ckVar);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo504_a(String str) {
        if (this.f2094_a) {
            this.f2095_b.mo504_a(str);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _b */
    public final void mo505_b(String str) {
        ConcurrentHashMap<String, SharedPreferences> concurrentHashMap = _kj.f1635_a;
        _kj.m840_a(PtgAdSdk.getContext(), "c_u_t", System.currentTimeMillis());
        LruDiskUtils.get(PtgAdSdk.getContext()).put(LruDiskUtils.CACHE_CONFIG_KEY, str);
        if (this.f2094_a) {
            this.f2095_b.mo505_b(str);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _c */
    public final void mo506_c(String str) {
        if (this.f2094_a) {
            this.f2095_b.mo506_c(str);
        }
    }
}
