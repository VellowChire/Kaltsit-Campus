package p007cj.mobile.adsdk.lib;

import android.content.Context;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._be;
import p007cj.mobile._cf;
import p007cj.mobile._cg;
import p007cj.mobile._ck;
import p007cj.mobile._g3;
import p007cj.mobile._g4;
import p007cj.mobile._hw;
import p007cj.mobile._ic;
import p007cj.mobile._lt;
import p007cj.mobile._o3;
import p007cj.mobile._o4;
import p007cj.mobile._om;
import p007cj.mobile._or;
import p007cj.mobile._os;
import p007cj.mobile._ou;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.provider.C1948_b;
import p007cj.mobile.adsdk.lib.provider.C1949_c;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib._e */
/* JADX INFO: loaded from: classes.dex */
public final class C1928_e implements _hw {

    /* JADX INFO: renamed from: _a */
    public final AtomicBoolean f2458_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2459_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cf f2460_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ C1949_c f2461_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ PtgAdNative f2462_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ PtgSDKConfig f2463_f;

    public C1928_e(Context context, _cf _cfVar, C1949_c c1949_c, C1948_b c1948_b, PtgSDKConfig ptgSDKConfig) {
        this.f2459_b = context;
        this.f2460_c = _cfVar;
        this.f2461_d = c1949_c;
        this.f2462_e = c1948_b;
        this.f2463_f = ptgSDKConfig;
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo503_a(_cg _cgVar, _ck _ckVar) {
        PtgAdSdk.mergeCustomController();
        C1924_a.m1150_a(this.f2459_b, this.f2460_c);
        C1924_a.m1152_a(this.f2460_c);
        AtomicBoolean atomicBoolean = _ou.f2292_a;
        PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
        int fdRule = PtgAdSdk.getConfig().getFdRule();
        boolean z = ptgCustomController != null && ptgCustomController.isAllowSDKInstallList();
        if (fdRule <= 0 && !z) {
            C1976_d.m1230_b(new _or());
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            C1976_d.m1230_b(new _os(true));
        } else {
            _ou.m1064_b(_ou.m1063_a(true));
        }
        _ic _icVar = _ic.f1384_f;
        HashMap map = this.f2461_d.f2570_a;
        Set setEmptySet = map == null ? Collections.emptySet() : map.keySet();
        _icVar.f1387_c.clear();
        if (setEmptySet != null) {
            _icVar.f1387_c.addAll(setEmptySet);
        }
        C1949_c c1949_c = this.f2461_d;
        c1949_c.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1949_c.f2571_b.values());
        _icVar.f1388_d.clear();
        _icVar.f1388_d.addAll(arrayList);
        if (this.f2458_a.compareAndSet(false, true)) {
            this.f2462_e.init(this.f2459_b);
            this.f2463_f.setInitEndTime();
            _om _omVarM1056_a = _om.m1056_a();
            long initTime = this.f2463_f.getInitTime();
            _lt _ltVar = _omVarM1056_a.f2282_b;
            if (_ltVar != null) {
                _ltVar.m904_a(initTime);
            } else {
                _lt _ltVar2 = new _lt();
                _omVarM1056_a.f2282_b = _ltVar2;
                _ltVar2.m904_a(initTime);
            }
            CopyOnWriteArraySet<String> copyOnWriteArraySet = _g4.f1052_h;
            _g4 _g4Var = _g4.C1540_b.f1060_a;
            _g4Var.getClass();
            int lin = PtgAdSdk.getConfig().getLin();
            _g4Var.f1053_a = PtgAdSdk.getConfig().getBlin() == 1;
            int delayLin = PtgAdSdk.config.getDelayLin();
            if (lin != 0 && !_g4Var.f1058_f) {
                _g4Var.f1059_g.removeCallbacksAndMessages(null);
                _g4Var.f1059_g.postDelayed(new _g3(_g4Var), ((long) delayLin) * 1000);
            }
            Context context = PtgAdSdk.getContext();
            if (PtgAdSdk.getConfig().getSlin() == 1) {
                C1976_d.f2672_b.postDelayed(new C1976_d._c(new _be(context)), ((long) PtgAdSdk.config.getDelayLin()) * 1000);
            }
            ActionTrackManager.m1198_a().m1201_b();
            Context context2 = this.f2459_b;
            ArrayList arrayList2 = _o4.f2226_a;
            C1976_d.m1230_b(new _o3(context2, _ckVar));
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo504_a(String str) {
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _b */
    public final void mo505_b(String str) {
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _c */
    public final void mo506_c(String str) {
        Logger.m1205e(str);
        _ic _icVar = _ic.f1384_f;
        HashMap map = this.f2461_d.f2570_a;
        Set setEmptySet = map == null ? Collections.emptySet() : map.keySet();
        _icVar.f1387_c.clear();
        if (setEmptySet != null) {
            _icVar.f1387_c.addAll(setEmptySet);
        }
        C1949_c c1949_c = this.f2461_d;
        c1949_c.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1949_c.f2571_b.values());
        _icVar.f1388_d.clear();
        _icVar.f1388_d.addAll(arrayList);
    }
}
