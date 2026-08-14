package p007cj.mobile;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryManger;

/* JADX INFO: loaded from: classes.dex */
public final class _o5 implements _ep {

    /* JADX INFO: renamed from: _a */
    public final AtomicBoolean f2228_a = new AtomicBoolean();

    @Override // p007cj.mobile._ep
    /* JADX INFO: renamed from: _a */
    public final void mo624_a(Context context, _ck _ckVar) {
        C1694_u c1694_uM776_b;
        if (this.f2228_a.get()) {
            return;
        }
        this.f2228_a.set(true);
        if (_a9.f234_a == 0 && (c1694_uM776_b = _i7.m776_b()) != null && c1694_uM776_b.f2381_f) {
            _a9.m386_a(context, c1694_uM776_b);
        }
    }

    @Override // p007cj.mobile._ep
    /* JADX INFO: renamed from: _a */
    public final void mo625_a(Context context, PtgSDKConfig ptgSDKConfig) {
        ArbitraryManger.identifyPlatform();
    }
}
