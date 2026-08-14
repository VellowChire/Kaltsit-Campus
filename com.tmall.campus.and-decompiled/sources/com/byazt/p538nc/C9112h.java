package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 417})
public class C9112h {

    /* JADX INFO: renamed from: vf */
    public static volatile C9112h f40400vf;

    /* JADX INFO: renamed from: a */
    public Map<String, List<C9108a>> f40401a;

    /* JADX INFO: renamed from: t */
    public Map<String, ConcurrentHashMap<String, C9118vf>> f40402t = new ConcurrentHashMap();

    private C9112h() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9112h m42763vf() {
        if (f40400vf == null) {
            synchronized (C9112h.class) {
                try {
                    if (f40400vf == null) {
                        f40400vf = new C9112h();
                    }
                } finally {
                }
            }
        }
        return f40400vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42766vf(ConcurrentHashMap<String, List<C9108a>> concurrentHashMap) {
        this.f40401a = concurrentHashMap;
        if (concurrentHashMap == null) {
            C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "mRitAdnControlConfigMap is null ");
            return;
        }
        C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "mRitAdnControlConfigMap = " + this.f40401a);
    }

    /* JADX INFO: renamed from: vf */
    public void m42765vf(String str, String str2, String str3, String str4) {
        List<C9108a> list;
        C9108a next;
        C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "setRitAdnError rit_level adnName = " + str2 + " slotId = " + str3 + " error = " + str4);
        Map<String, List<C9108a>> map = this.f40401a;
        if (map == null || (list = map.get(str2)) == null || list.size() == 0) {
            return;
        }
        Iterator<C9108a> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.m42737t().contains(str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            for (String str5 : next.m42735a()) {
                if (TextUtils.equals(str5, str4)) {
                    C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "setAdnError rit_level 命中errorCode = ".concat(String.valueOf(str5)));
                    long time = new Date().getTime() + next.m42738vf();
                    C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "setRitAdnError rit_level 更新时间 = " + C9119w.m42824a(time));
                    C9118vf c9118vf = new C9118vf(str2, str3, time, str4);
                    Map<String, ConcurrentHashMap<String, C9118vf>> map2 = this.f40402t;
                    if (map2 != null) {
                        ConcurrentHashMap<String, C9118vf> concurrentHashMap = map2.get(str2);
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap<>();
                        }
                        concurrentHashMap.put(str + "_" + str3, c9118vf);
                        this.f40402t.put(str2, concurrentHashMap);
                        StringBuilder sb = new StringBuilder("setRitAdnError rit_level mAdnControlMap = ");
                        sb.append(this.f40402t);
                        C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", sb.toString());
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7303vf m42764vf(String str, String str2, String str3) {
        C9118vf c9118vf;
        ConcurrentHashMap<String, C9118vf> concurrentHashMap;
        C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level adnName = " + str2 + " slotId = " + str3 + " primeRit = " + str);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Map<String, ConcurrentHashMap<String, C9118vf>> map = this.f40402t;
            if (map == null || (concurrentHashMap = map.get(str2)) == null) {
                c9118vf = null;
            } else {
                c9118vf = concurrentHashMap.get(str + "_" + str3);
                C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 取出的showBean = ".concat(String.valueOf(c9118vf)));
            }
            if (c9118vf != null && c9118vf.m42823vf() != 0) {
                long time = new Date().getTime();
                if (time <= c9118vf.m42823vf()) {
                    C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 当前时间 = " + C9119w.m42824a(time));
                    C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 规则有效时间 = " + C9119w.m42824a(c9118vf.m42823vf()));
                    return new C7343vf(40064, C7303vf.m30599vf(40064) + ", " + c9118vf.m42822a());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42767vf(String str, String str2) {
        Map<String, List<C9108a>> map;
        List<C9108a> list;
        C8651a.m40009vf("TTMediationSDK_RitAdnShowControl", "hasRitAdnConfig rit_level adnName = " + str2 + " primeRit = " + str);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && (map = this.f40401a) != null && map.size() != 0 && (list = this.f40401a.get(str2)) != null && list.size() != 0) {
            Iterator<C9108a> it = list.iterator();
            while (it.hasNext()) {
                List<String> listM42737t = it.next().m42737t();
                if (listM42737t != null && listM42737t.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
