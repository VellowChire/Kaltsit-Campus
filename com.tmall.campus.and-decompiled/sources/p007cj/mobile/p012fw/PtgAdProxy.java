package p007cj.mobile.p012fw;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import p007cj.mobile.C1440_1;
import p007cj.mobile.C1522_f;
import p007cj.mobile.C1691_r;
import p007cj.mobile.InterfaceC1698_y;
import p007cj.mobile._al;
import p007cj.mobile._b4;
import p007cj.mobile._bs;
import p007cj.mobile._f1;
import p007cj.mobile._gz;
import p007cj.mobile._lt;
import p007cj.mobile._om;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public class PtgAdProxy {
    private static _bs core;

    public static void getBannerAd(Context context, AdSlot adSlot, _b4<C1691_r> _b4Var) {
        if (core != null) {
            adSlot.mo1106_a(5);
            InterfaceC1698_y[] interfaceC1698_yArr = {new _gz()};
            ArrayList arrayList = new ArrayList();
            _al _alVar = new _al();
            _alVar.m403_a();
            arrayList.add(interfaceC1698_yArr[0]);
            C1440_1 c1440_1 = new C1440_1(_alVar, arrayList.size(), _b4Var);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1698_y) it.next()).mo728_a(adSlot, c1440_1);
            }
        }
    }

    public static void getFeedAd(Context context, AdSlot adSlot, _b4<C1691_r> _b4Var) {
        if (core != null) {
            adSlot.mo1106_a(adSlot.mo1132_n() == 1 ? 6 : 8);
            InterfaceC1698_y[] interfaceC1698_yArr = {new _gz()};
            ArrayList arrayList = new ArrayList();
            _al _alVar = new _al();
            _alVar.m403_a();
            arrayList.add(interfaceC1698_yArr[0]);
            C1440_1 c1440_1 = new C1440_1(_alVar, arrayList.size(), _b4Var);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1698_y) it.next()).mo728_a(adSlot, c1440_1);
            }
        }
    }

    public static void getInteractionAd(Context context, AdSlot adSlot, _b4<C1691_r> _b4Var) {
        if (core != null) {
            adSlot.mo1106_a(7);
            InterfaceC1698_y[] interfaceC1698_yArr = {new _gz()};
            ArrayList arrayList = new ArrayList();
            _al _alVar = new _al();
            _alVar.m403_a();
            arrayList.add(interfaceC1698_yArr[0]);
            C1440_1 c1440_1 = new C1440_1(_alVar, arrayList.size(), _b4Var);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1698_y) it.next()).mo728_a(adSlot, c1440_1);
            }
        }
    }

    public static void getRewardVideoAd(Context context, AdSlot adSlot, _b4<C1691_r> _b4Var) {
        if (core != null) {
            adSlot.mo1106_a(100);
            InterfaceC1698_y[] interfaceC1698_yArr = {new _gz()};
            ArrayList arrayList = new ArrayList();
            _al _alVar = new _al();
            _alVar.m403_a();
            arrayList.add(interfaceC1698_yArr[0]);
            C1440_1 c1440_1 = new C1440_1(_alVar, arrayList.size(), _b4Var);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1698_y) it.next()).mo728_a(adSlot, c1440_1);
            }
        }
    }

    public static void getSplashAd(Context context, AdSlot adSlot, _b4<C1691_r> _b4Var) {
        if (core != null) {
            adSlot.mo1106_a(6);
            InterfaceC1698_y[] interfaceC1698_yArr = {new _gz()};
            ArrayList arrayList = new ArrayList();
            _al _alVar = new _al();
            _alVar.m403_a();
            arrayList.add(interfaceC1698_yArr[0]);
            C1440_1 c1440_1 = new C1440_1(_alVar, arrayList.size(), _b4Var);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1698_y) it.next()).mo728_a(adSlot, c1440_1);
            }
        }
    }

    public static void initialize(Context context) {
        if (context == null) {
            throw new IllegalArgumentException();
        }
        core = new _f1();
    }

    public static void onAdClicked(C1522_f c1522_f, AdSlot adSlot) {
        if (core == null || c1522_f == null) {
            return;
        }
        _om _omVarM1056_a = _om.m1056_a();
        _lt _ltVar = _omVarM1056_a.f2282_b;
        if (_ltVar != null) {
            _ltVar.m907_a(c1522_f, adSlot);
            return;
        }
        _lt _ltVar2 = new _lt();
        _omVarM1056_a.f2282_b = _ltVar2;
        _ltVar2.m907_a(c1522_f, adSlot);
    }
}
