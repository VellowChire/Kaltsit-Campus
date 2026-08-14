package com.smartdigimkt.p1320e5;

import com.anythink.core.common.C4813k;
import com.anythink.network.baidu.BaiduATConst;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1440y2.C19229g;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.e5.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17804f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17620a f65917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19186f f65918b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17806h f65919c;

    public RunnableC17804f(C17806h c17806h, C17620a c17620a, C19186f c19186f) {
        this.f65919c = c17806h;
        this.f65917a = c17620a;
        this.f65918b = c19186f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18238a c18238aM77290a = this.f65917a.f65338s.m77290a();
        String str = this.f65919c.f65921c;
        JSONArray jSONArray = new JSONArray();
        C17724a c17724a = this.f65917a.f65328i;
        if (c17724a != null) {
            c18238aM77290a.f67727n = c17724a.f65613d;
        }
        c18238aM77290a.f67728o = System.currentTimeMillis();
        c18238aM77290a.f67721i = 2;
        C19186f c19186f = this.f65918b;
        if (c19186f.f70732b == 67 || c19186f.f70737g != 1 || c19186f.f70731a == null) {
            return;
        }
        try {
            int i = c19186f.f70740j;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sorttype", i);
            jSONObject.put("unit_id", this.f65918b.f70741k);
            jSONObject.put("bidresult", this.f65918b.f70731a.f67433a ? "1" : "0");
            if (c17724a != null) {
                jSONObject.put("bid_token_succ_t", c17724a.f65614e);
                jSONObject.put("bid_start_t", c17724a.f65613d);
            }
            C19186f c19186f2 = this.f65918b;
            jSONObject.put("bidprice", c19186f2.f70743m == 2 ? String.valueOf(c19186f2.f70736f) : "0");
            C19186f c19186f3 = this.f65918b;
            jSONObject.put("bidprice_cny", c19186f3.f70743m == 2 ? String.valueOf(c19186f3.f70729B) : "0");
            C19186f c19186f4 = this.f65918b;
            jSONObject.put(C4813k.f14687ap, c19186f4.f70743m == 2 ? String.valueOf(c19186f4.f70749s) : "0");
            jSONObject.put("nw_firm_id", String.valueOf(this.f65918b.f70732b));
            C18147b c18147b = this.f65918b.f70731a;
            String str2 = null;
            jSONObject.put("tp_bid_id", c18147b != null ? c18147b.f67468s : null);
            this.f65918b.getClass();
            jSONObject.put("rl_bid_status", 2);
            jSONObject.put("errormsg", this.f65918b.f70739i);
            jSONObject.put("ad_type", -1);
            jSONObject.put("ads_list_type", this.f65918b.f70745o);
            jSONObject.put("unit_type", this.f65918b.f70752v);
            C18147b c18147b2 = this.f65918b.f70731a;
            jSONObject.put("dd_ori_price", c18147b2 != null ? String.valueOf(c18147b2.f67434b) : "0");
            jSONObject.put(C4813k.f14660aO, this.f65918b.f70753w);
            jSONObject.put(C4813k.f14663aR, this.f65918b.f70754x);
            jSONObject.put("bid_floor", this.f65918b.f70748r);
            if (c18147b2 == null) {
                str2 = "";
            }
            jSONObject.put(BaiduATConst.EN_P_KEY, str2);
            if (c18147b2 != null && c18147b2.f67457M != 0) {
                jSONObject.put("deal_id", c18147b2.f67458N);
                jSONObject.put("deal_type", c18147b2.f67456L);
                c18238aM77290a.f67687I = c18147b2.f67456L;
                c18238aM77290a.f67688J = c18147b2.f67458N;
            }
            jSONObject.put(C4813k.f14712bj, this.f65918b.f70756z);
            jSONObject.put(C4813k.f14713bk, this.f65918b.f70755y);
            jSONObject.put("network_pl_id", c18238aM77290a.f67705a);
            jSONArray.put(jSONObject);
        } catch (Exception unused) {
        }
        c18238aM77290a.f67709c = this.f65917a.f65338s.f67709c;
        c18238aM77290a.f67729p = jSONArray.toString();
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(11, c18238aM77290a);
    }
}
