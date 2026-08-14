package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nt.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 434})
public class C9250yz {
    /* JADX INFO: renamed from: vf */
    public static void m43640vf(AbstractC10288t abstractC10288t, C9711fo c9711fo, C10105a c10105a, boolean z) {
        if (abstractC10288t == null || !abstractC10288t.isMultiBiddingAd()) {
            return;
        }
        if (c9711fo == null) {
            abstractC10288t.setCpm(0.0d);
        }
        String levelTag = abstractC10288t.getLevelTag();
        Map<String, String> mapM46708n = c9711fo.m46708n();
        if (TextUtils.isEmpty(levelTag)) {
            if (z) {
                C10923w.m53301vf(c9711fo, c10105a, abstractC10288t, 40061, C7303vf.m30599vf(40061));
            }
            abstractC10288t.setErrorMsg(C7303vf.m30599vf(40061));
            abstractC10288t.setCpm(0.0d);
            return;
        }
        if (mapM46708n == null) {
            if (z) {
                C10923w.m53301vf(c9711fo, c10105a, abstractC10288t, 40062, C7303vf.m30599vf(40062));
            }
            abstractC10288t.setErrorMsg(C7303vf.m30599vf(40062));
            abstractC10288t.setCpm(0.0d);
            return;
        }
        String str = mapM46708n.get(levelTag);
        if (TextUtils.isEmpty(str)) {
            if (z) {
                C10923w.m53301vf(c9711fo, c10105a, abstractC10288t, 40062, C7303vf.m30599vf(40062));
            }
            abstractC10288t.setCpm(0.0d);
        } else {
            try {
                abstractC10288t.setCpm(Double.valueOf(str).doubleValue());
            } catch (Exception unused) {
                abstractC10288t.setCpm(0.0d);
            }
        }
    }
}
