package p007cj.mobile;

import android.content.Context;
import java.util.Random;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _o6 implements _ep {
    @Override // p007cj.mobile._ep
    /* JADX INFO: renamed from: _a */
    public final void mo624_a(Context context, _ck _ckVar) {
        _ej _ejVar = _du.f761_a;
        if (_ejVar == null) {
            return;
        }
        _ejVar.m613_b();
    }

    @Override // p007cj.mobile._ep
    /* JADX INFO: renamed from: _a */
    public final void mo625_a(Context context, PtgSDKConfig ptgSDKConfig) {
        Random random = C1973_a.f2662_a;
        if (!ScreenUtils.GUBED) {
            _ca.m500_f();
            if (_ca.f482_g) {
                return;
            }
            _ca.m500_f();
            if (_ca.f483_h) {
                return;
            }
            _ca.m500_f();
            if (_ca.f484_i) {
                return;
            }
        }
        _ej _ejVar = _du.f761_a;
        if (_ejVar == null) {
            return;
        }
        _ejVar.m612_a();
    }
}
