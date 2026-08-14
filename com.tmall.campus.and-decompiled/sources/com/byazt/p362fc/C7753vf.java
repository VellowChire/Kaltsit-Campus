package com.byazt.p362fc;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.fc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 963, 16})
public class C7753vf {

    /* JADX INFO: renamed from: vf */
    public static Map<String, vf> f33125vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static void m34058vf(C10105a c10105a, C9711fo c9711fo, Map<String, Object> map) {
        vf vfVar;
        if (c10105a == null || c9711fo == null || map == null || !c9711fo.m46715s() || !"baidu".equals(c9711fo.m46702lg()) || (vfVar = f33125vf.get(c10105a.mo49178c())) == null) {
            return;
        }
        map.put(MediationConstant.BIDDING_WIN_ADN, vfVar.f33129vf);
        map.put(MediationConstant.BIDDING_WIN_PRICE, Double.valueOf(vfVar.f33128t));
        boolean zM41501or = C8155a.m36855a().m41501or();
        map.put(MediationConstant.BIDDING_IS_OPEN_ECPM, Boolean.valueOf(zM41501or));
        if (zM41501or) {
            map.put(MediationConstant.BIDDING_REQUEST_ID_MAP, vfVar.f33127dt);
            map.put(MediationConstant.BIDDING_WIN_ADN_ID, vfVar.f33126a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m34057vf(C10105a c10105a, C9709a c9709a, List<AbstractC10288t> list, List<AbstractC10288t> list2) {
        HashMap map;
        AbstractC10288t next;
        if (c10105a == null || c9709a == null || list == null || list.size() == 0 || !c10105a.mo49215s() || !m34059vf(c9709a)) {
            return;
        }
        Iterator<AbstractC10288t> it = list.iterator();
        while (true) {
            map = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && "baidu".equals(next.getAdNetWorkName())) {
                break;
            }
        }
        if (next == null) {
            next = list.get(0);
        }
        if (next != null) {
            if (C8155a.m36855a().m41501or() && (list2 != null || list2.size() != 0)) {
                map = new HashMap();
                for (AbstractC10288t abstractC10288t : list2) {
                    map.put(abstractC10288t.getAdNetworkSlotId(), abstractC10288t.getReqId());
                }
            }
            f33125vf.put(c9709a.m46629po(), new vf(next.getAdNetworkSlotId(), next.getAdNetWorkName(), next.getCpm(), map));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m34059vf(C9709a c9709a) {
        if (c9709a == null) {
            return false;
        }
        for (C9711fo c9711fo : c9709a.m46663yq()) {
            if (TextUtils.equals(c9711fo.m46702lg(), "baidu") && c9711fo.m46715s()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.fc.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 963, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f33126a;

        /* JADX INFO: renamed from: dt */
        public Map<String, String> f33127dt;

        /* JADX INFO: renamed from: t */
        public double f33128t;

        /* JADX INFO: renamed from: vf */
        public String f33129vf;

        public vf(String str, String str2, double d, Map<String, String> map) {
            this.f33129vf = str2;
            this.f33128t = d;
            this.f33127dt = map;
            this.f33126a = str;
        }
    }
}
