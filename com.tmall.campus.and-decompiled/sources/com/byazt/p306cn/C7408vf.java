package com.byazt.p306cn;

import android.text.TextUtils;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.cn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 79, 16})
public class C7408vf {
    /* JADX INFO: renamed from: vf */
    public static C9709a m31190vf(C9709a c9709a, String str) {
        if (c9709a == null || TextUtils.isEmpty(str) || c9709a.m46663yq() == null || c9709a.m46663yq().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C9711fo> it = c9709a.m46663yq().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C9711fo next = it.next();
            if (str.equals(next.m46698jq())) {
                arrayList.add(next.m46695i());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        C9711fo c9711fo = arrayList.get(0);
        if (c9711fo != null && c9711fo.m46714r() && !MediationConstant.ADN_PANGLE.equals(c9711fo.m46702lg())) {
            Iterator<C9711fo> it2 = c9709a.m46663yq().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C9711fo next2 = it2.next();
                if (next2.m46714r() && MediationConstant.ADN_PANGLE.equals(next2.m46702lg())) {
                    arrayList.add(next2.m46695i());
                    break;
                }
            }
        }
        C9709a c9709aM46608jq = c9709a.m46608jq();
        if (c9709aM46608jq.m46601h()) {
            c9709aM46608jq.m46575a(arrayList);
        } else {
            c9709aM46608jq.m46651vf(arrayList);
        }
        C9711fo c9711fo2 = arrayList.get(0);
        c9711fo2.m46696i(0);
        if (c9711fo2.m46720tn() == 0) {
            c9709aM46608jq.m46587dt(c9711fo2.m46684e());
        }
        if (c9711fo2.m46720tn() == 2) {
            c9709aM46608jq.m46653vf(true);
        }
        if (c9711fo2.m46720tn() == 1 || c9711fo2.m46720tn() == 3) {
            c9709aM46608jq.m46576a(true);
        }
        c9709aM46608jq.m46600h(0);
        C11182dt.m54866vf().m54890vf(c9709aM46608jq.m46629po(), 0);
        C10954vf.m53508vf().m53522t(c9709aM46608jq.m46629po(), str, 0);
        return c9709aM46608jq;
    }

    /* JADX INFO: renamed from: vf */
    public static String m31191vf(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("gm_test_slot_")) {
                return str.substring(13);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
