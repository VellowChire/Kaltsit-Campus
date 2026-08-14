package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.p012fw.PtgAdProxy;
import p007cj.mobile.p012fw.activity.PtgWebActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _b3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r26v0, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX INFO: renamed from: _a */
    public static void m447_a(Context context, _an _anVar, C1522_f c1522_f, FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, InterfaceC1577_h interfaceC1577_h) {
        String str;
        boolean z;
        C1587_i c1587_i;
        _o0 _o0Var;
        String str2;
        C1587_i c1587_i2;
        _o0 _o0Var2;
        _o0 _o0Var3 = new _o0();
        if (c1522_f == null) {
            return;
        }
        C1587_i c1587_i3 = c1522_f.f910_s;
        if (c1587_i3 != null) {
            int i = c1587_i3.f1341_a;
            _o0Var3.f2211_a = i == 0 || i == 2;
            _o0Var3.f2213_c = c1587_i3.m767_c();
            List<Integer> list = c1587_i3.f1347_g;
            _o0Var3.f2216_f = list != null && list.contains(5);
            _o0Var3.f2215_e = c1587_i3.f1350_j;
            boolean zM769_d = c1587_i3.m769_d();
            _o0Var3.f2217_g = c1587_i3.f1354_n;
            _o0Var3.f2212_b = c1587_i3.m770_d(zM769_d);
            _o0Var3.f2214_d = c1587_i3.m766_b(zM769_d);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(c1522_f.hashCode());
        if (textView != null) {
            _mt.m975_a(frameLayout, textView, (View) null);
            textView.setVisibility(_o0Var3.f2211_a ? 0 : 4);
            str = strValueOf;
            z = false;
            textView.setOnClickListener(new _nv(_o0Var3, _anVar, c1522_f, strValueOf, interfaceC1577_h, linearLayout));
        } else {
            str = strValueOf;
            z = false;
        }
        if (frameLayout != null) {
            _mt.m975_a(frameLayout, frameLayout, textView);
            frameLayout.setEnabled(_o0Var3.f2212_b);
            if (_o0Var3.f2212_b) {
                frameLayout.setOnClickListener(new _nw(_o0Var3, _anVar, c1522_f, str, interfaceC1577_h, linearLayout));
            }
        }
        if (linearLayout != 0) {
            linearLayout.setVisibility(_o0Var3.f2213_c ? z : 8);
        }
        if (!_o0Var3.m1011_a(c1587_i3)) {
            c1587_i = c1587_i3;
            _o0Var = _o0Var3;
            str2 = str;
            if (_o0Var.f2216_f || _o0Var.f2214_d) {
                _n7 _n7VarM997_a = _n7.m997_a(str2, z, c1587_i);
                str = str2;
                c1587_i2 = c1587_i;
                _n8.m998_a(context, new _ny(_o0Var, linearLayout, _n7VarM997_a, jCurrentTimeMillis, _anVar, c1522_f, str2, c1587_i, false, interfaceC1577_h), _n7VarM997_a);
                _o0Var2 = _o0Var;
            }
            str = str2;
            _o0Var2 = _o0Var;
            c1587_i2 = c1587_i;
        } else if (1 == _o0Var3.f2215_e) {
            String str3 = str;
            _n7 _n7VarM997_a2 = _n7.m997_a(str3, true, c1587_i3);
            _o0Var = _o0Var3;
            _n8.m998_a(context, new _ny(_o0Var3, linearLayout, _n7VarM997_a2, jCurrentTimeMillis, _anVar, c1522_f, str3, c1587_i3, true, interfaceC1577_h), _n7VarM997_a2);
            c1587_i2 = c1587_i3;
            _o0Var2 = _o0Var;
        } else {
            c1587_i = c1587_i3;
            _o0Var = _o0Var3;
            str2 = str;
            if (c1587_i != null) {
                if (_o0Var.f2220_j == null) {
                    _o0Var.f2220_j = new _nz(_o0Var, c1587_i, textView);
                }
                _o0Var.f2219_i.removeCallbacks(_o0Var.f2220_j);
                _o0Var.f2219_i.postDelayed(_o0Var.f2220_j, c1587_i.m763_a());
            }
            str = str2;
            _o0Var2 = _o0Var;
            c1587_i2 = c1587_i;
        }
        if (_anVar != null) {
            _anVar.setVisibilityChanged(new _nx(_o0Var2, c1587_i2, context, c1522_f, _anVar, linearLayout, interfaceC1577_h, str, jCurrentTimeMillis));
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m448_a(Context context, C1522_f c1522_f, AdSlot adSlot) {
        int i;
        if (c1522_f.f869_A) {
            PtgAdProxy.onAdClicked(c1522_f, adSlot);
        }
        int i2 = c1522_f.f892_a;
        boolean z = true;
        if (i2 == 1) {
            _oh.m1017_a(context, c1522_f, adSlot);
            return;
        }
        if (i2 == 2) {
            if (c1522_f.f885_Q) {
                try {
                    AtomicBoolean atomicBoolean = _cl.f623_a;
                    atomicBoolean.set(false);
                    _cl.m527_b();
                    if (_cl.f624_b) {
                        int iCheckConfigApply = Doodle.checkConfigApply(PtgAdSdk.getContext());
                        if (iCheckConfigApply != 0) {
                            z = false;
                        }
                        atomicBoolean.set(z);
                        i = iCheckConfigApply;
                    } else {
                        i = -3;
                    }
                } catch (Throwable unused) {
                    _cl.f623_a.set(false);
                    i = -4;
                }
                _oh.m1018_a(c1522_f, adSlot, i);
            }
            if (!_p0.m1080_a(context, c1522_f, adSlot) && !TextUtils.isEmpty(c1522_f.f900_i)) {
                PtgWebActivity.m1244_a(context, c1522_f);
            }
            _cl.m526_a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (p007cj.mobile._c9.m493_a(r3, (r0 == null || android.text.TextUtils.isEmpty(r0.getPackage_name())) ? "" : r4.f894_c.getPackage_name()) != false) goto L18;
     */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m449_a(Context context, C1522_f c1522_f, AdSlot adSlot, _eq _eqVar) {
        int i;
        if (c1522_f.f869_A) {
            PtgAdProxy.onAdClicked(c1522_f, adSlot);
        }
        int i2 = c1522_f.f892_a;
        boolean z = true;
        if (i2 != 1) {
            if (i2 == 0) {
                if (context != null) {
                    try {
                        AppInfo appInfo = c1522_f.f894_c;
                    } catch (Exception unused) {
                    }
                }
                _cv.m542_a(context, c1522_f, adSlot, _eqVar);
                return;
            }
            if (i2 == 2) {
                _eqVar.mo626_a();
                if (c1522_f.f885_Q) {
                    try {
                        AtomicBoolean atomicBoolean = _cl.f623_a;
                        atomicBoolean.set(false);
                        _cl.m527_b();
                        if (_cl.f624_b) {
                            int iCheckConfigApply = Doodle.checkConfigApply(PtgAdSdk.getContext());
                            if (iCheckConfigApply != 0) {
                                z = false;
                            }
                            atomicBoolean.set(z);
                            i = iCheckConfigApply;
                        } else {
                            i = -3;
                        }
                    } catch (Throwable unused2) {
                        _cl.f623_a.set(false);
                        i = -4;
                    }
                    _oh.m1018_a(c1522_f, adSlot, i);
                }
                if (!_p0.m1080_a(context, c1522_f, adSlot) && !TextUtils.isEmpty(c1522_f.f900_i)) {
                    PtgWebActivity.m1244_a(context, c1522_f);
                }
                _cl.m526_a();
                return;
            }
            _eqVar.mo628_a(PtgErrorCode.SDK_CLICK_ERR_MSG1);
            return;
        }
        _eqVar.mo626_a();
        _oh.m1017_a(context, c1522_f, adSlot);
    }
}
