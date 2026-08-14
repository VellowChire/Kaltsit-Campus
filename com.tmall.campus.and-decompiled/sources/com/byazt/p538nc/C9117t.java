package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 15})
public class C9117t {

    /* JADX INFO: renamed from: a */
    public Map<String, ConcurrentHashMap<String, C9118vf>> f40430a;

    /* JADX INFO: renamed from: vf */
    public Map<String, C9108a> f40431vf;

    private C9117t() {
        this.f40430a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static C9117t m42817vf() {
        return vf.f40432vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9117t f40432vf = new C9117t();
    }

    /* JADX INFO: renamed from: vf */
    public void m42820vf(ConcurrentHashMap<String, C9108a> concurrentHashMap) {
        this.f40431vf = concurrentHashMap;
        if (concurrentHashMap != null) {
            C8651a.m40009vf("TTMediationSDK_AdnShowControl", "mAdnControlMap = ".concat(String.valueOf(concurrentHashMap)));
        } else {
            C8651a.m40009vf("TTMediationSDK_AdnShowControl", "mAdnControlMap is null ");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42819vf(String str, String str2, String str3) {
        C8651a.m40009vf("TTMediationSDK_AdnShowControl", "setAdnError adnName = " + str + " slotId = " + str2 + " error = " + str3);
        Map<String, C9108a> map = this.f40431vf;
        C9108a c9108a = map != null ? map.get(str) : null;
        if (c9108a != null) {
            for (String str4 : c9108a.m42735a()) {
                if (TextUtils.equals(str4, str3)) {
                    C8651a.m40009vf("TTMediationSDK_AdnShowControl", "setAdnError 命中errorCode = ".concat(String.valueOf(str4)));
                    long time = new Date().getTime() + c9108a.m42738vf();
                    C8651a.m40009vf("TTMediationSDK_AdnShowControl", "setAdnError 更新时间 = " + C9119w.m42824a(time));
                    C9118vf c9118vf = new C9118vf(str, str2, time);
                    if (this.f40430a != null) {
                        ConcurrentHashMap<String, C9118vf> concurrentHashMap = new ConcurrentHashMap<>();
                        concurrentHashMap.put(str2, c9118vf);
                        this.f40430a.put(str, concurrentHashMap);
                        C8651a.m40009vf("TTMediationSDK_AdnShowControl", "setAdnError mAdnControlMap = " + this.f40430a);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7303vf m42818vf(String str, String str2) {
        C9118vf c9118vf;
        ConcurrentHashMap<String, C9118vf> concurrentHashMap;
        C8651a.m40009vf("TTMediationSDK_AdnShowControl", "checkLoad adnName = " + str + " slotId = " + str2);
        Map<String, ConcurrentHashMap<String, C9118vf>> map = this.f40430a;
        if (map == null || (concurrentHashMap = map.get(str)) == null) {
            c9118vf = null;
        } else {
            c9118vf = concurrentHashMap.get(str2);
            C8651a.m40009vf("TTMediationSDK_AdnShowControl", "checkLoad 取出的showBean = ".concat(String.valueOf(c9118vf)));
        }
        if (c9118vf != null && c9118vf.m42823vf() != 0) {
            long time = new Date().getTime();
            if (time <= c9118vf.m42823vf()) {
                C8651a.m40009vf("TTMediationSDK_AdnShowControl", "checkLoad 当前时间 = " + C9119w.m42824a(time));
                C8651a.m40009vf("TTMediationSDK_AdnShowControl", "checkLoad 规则有效时间 = " + C9119w.m42824a(c9118vf.m42823vf()));
                return new C7343vf(40044, C7303vf.m30599vf(40044));
            }
        }
        return null;
    }
}
