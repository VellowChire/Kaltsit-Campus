package p007cj.mobile;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.PtgLaunchActivity;
import p007cj.mobile.p012fw.activity.PtgWebActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _oh {

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f2255_a = new AtomicBoolean();

    /* JADX INFO: renamed from: _a */
    public static void m1017_a(Context context, C1522_f c1522_f, AdSlot adSlot) {
        int i;
        if (c1522_f.f885_Q) {
            try {
                AtomicBoolean atomicBoolean = _cl.f623_a;
                atomicBoolean.set(false);
                _cl.m527_b();
                if (_cl.f624_b) {
                    int iCheckConfigApply = Doodle.checkConfigApply(PtgAdSdk.getContext());
                    atomicBoolean.set(iCheckConfigApply == 0);
                    i = iCheckConfigApply;
                } else {
                    i = -3;
                }
            } catch (Throwable unused) {
                _cl.f623_a.set(false);
                i = -4;
            }
            m1018_a(c1522_f, adSlot, i);
        }
        if (!TextUtils.isEmpty(c1522_f.f895_d)) {
            int i2 = PtgLaunchActivity.f2740_b;
            try {
                String strM834_a = _k5.m834_a(new _k3(c1522_f, adSlot));
                Intent intent = new Intent(context, (Class<?>) PtgLaunchActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("cache_id", strM834_a);
                context.startActivity(intent);
            } catch (Exception unused2) {
            }
        } else if (!TextUtils.isEmpty(c1522_f.f900_i)) {
            PtgWebActivity.m1244_a(context, c1522_f);
        }
        _cl.m526_a();
    }

    /* JADX INFO: renamed from: _a */
    public static void m1018_a(C1522_f c1522_f, AdSlot adSlot, int i) {
        _ci _ciVarMo1127_i;
        if (c1522_f == null || !c1522_f.f886_R || adSlot == null || (_ciVarMo1127_i = adSlot.mo1127_i()) == null || !f2255_a.compareAndSet(false, true)) {
            return;
        }
        try {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
            _okVar.f2260_c = "acs";
            _oj _ojVarM1053_b = _okVar.m1053_b();
            _ojVarM1053_b.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _ojVarM1053_b.m1035_f(_ciVarMo1127_i.f529_c);
            _ojVarM1053_b.m1033_e(_ciVarMo1127_i.m515_e());
            _ojVarM1053_b.m1026_b(_ciVarMo1127_i.f534_h);
            _ojVarM1053_b.m1022_a(_ciVarMo1127_i.f535_i);
            _ojVarM1053_b.m1045_n(adSlot.getUserID());
            _ojVarM1053_b.m1044_m(adSlot.getPtgSlotID());
            _ojVarM1053_b.m1028_c(_ciVarMo1127_i.f525_S);
            _ojVarM1053_b.m1030_d(_ciVarMo1127_i.f531_e);
            try {
                synchronized (_ojVarM1053_b.f2256_a) {
                    _ojVarM1053_b.f2256_a.put("applyResult", i);
                }
            } catch (Exception e) {
                Error error = _ojVarM1053_b.f2257_b;
                if (error != null) {
                    error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                }
            }
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        } catch (Exception unused) {
        }
    }
}
