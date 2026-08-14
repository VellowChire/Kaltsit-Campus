package com.byazt.p417hp;

import android.text.TextUtils;
import com.byazt.p271az.C7125y;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 80})
public class C8147w {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, vf> f35471vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static vf m36811vf(String str, C7125y.dt dtVar) {
        if (TextUtils.isEmpty(str)) {
            return new vf(dtVar);
        }
        Map<String, vf> map = f35471vf;
        vf vfVar = map.get(str);
        if (vfVar != null) {
            return vfVar;
        }
        vf vfVar2 = new vf(dtVar);
        map.put(str, vfVar2);
        return vfVar2;
    }

    /* JADX INFO: renamed from: com.byazt.hp.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 100, 480})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public final int f35472vf;

        public vf(C7125y.dt dtVar) {
            this.f35472vf = dtVar.m29050mj();
        }

        /* JADX INFO: renamed from: vf */
        public int m36813vf(int i, C7125y.dt dtVar) {
            int i2 = this.f35472vf - i;
            if (i2 < 0) {
                return 0;
            }
            LinkedHashMap<Integer, Integer> linkedHashMapM29053w = dtVar.m29053w();
            int i3 = -1;
            if (linkedHashMapM29053w == null) {
                return -1;
            }
            for (Map.Entry<Integer, Integer> entry : linkedHashMapM29053w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                if (entry.getValue().intValue() + i2 <= 0 && iIntValue > i3) {
                    i3 = iIntValue;
                }
            }
            return i3;
        }

        /* JADX INFO: renamed from: vf */
        public void m36814vf(final int i, final C7762a c7762a, final C7125y.dt dtVar, final String str, final String str2) {
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.hp.w.vf.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("slot_type", Integer.valueOf(i));
                    jSONObject.putOpt("rit", c7762a.mo28810dt());
                    jSONObject.putOpt("reason", str);
                    jSONObject.putOpt("reason_value", str2);
                    jSONObject.putOpt("score", Integer.valueOf(vf.this.f35472vf));
                    jSONObject.putOpt("score_threshold", Integer.valueOf(dtVar.m29048dt()));
                    return C10935a.m53374a().m53397vf("load_score_cache").m53378a(jSONObject.toString());
                }
            }, "load_score_cache");
        }
    }
}
