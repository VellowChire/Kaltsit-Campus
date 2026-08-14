package com.smartdigimkt.p1355k3;

import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.k3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18147b extends AbstractC18146a {

    /* JADX INFO: renamed from: A */
    public double f67445A;

    /* JADX INFO: renamed from: B */
    public double f67446B;

    /* JADX INFO: renamed from: C */
    public double f67447C;

    /* JADX INFO: renamed from: D */
    public String f67448D;

    /* JADX INFO: renamed from: E */
    public String f67449E;

    /* JADX INFO: renamed from: F */
    public double f67450F;

    /* JADX INFO: renamed from: G */
    public JSONObject f67451G;

    /* JADX INFO: renamed from: H */
    public String f67452H;

    /* JADX INFO: renamed from: I */
    public int f67453I;

    /* JADX INFO: renamed from: J */
    public String f67454J;

    /* JADX INFO: renamed from: K */
    public int f67455K;

    /* JADX INFO: renamed from: L */
    public String f67456L;

    /* JADX INFO: renamed from: M */
    public int f67457M;

    /* JADX INFO: renamed from: N */
    public String f67458N;

    /* JADX INFO: renamed from: O */
    public int f67459O;

    /* JADX INFO: renamed from: P */
    public String f67460P;

    /* JADX INFO: renamed from: Q */
    public JSONObject f67461Q;

    /* JADX INFO: renamed from: m */
    public int f67462m;

    /* JADX INFO: renamed from: n */
    public String f67463n;

    /* JADX INFO: renamed from: o */
    public String f67464o;

    /* JADX INFO: renamed from: p */
    public int f67465p;

    /* JADX INFO: renamed from: q */
    public long f67466q;

    /* JADX INFO: renamed from: r */
    public long f67467r;

    /* JADX INFO: renamed from: s */
    public String f67468s;

    /* JADX INFO: renamed from: t */
    public String f67469t;

    /* JADX INFO: renamed from: u */
    public boolean f67470u;

    /* JADX INFO: renamed from: v */
    public boolean f67471v;

    /* JADX INFO: renamed from: w */
    public SDMLossInfo f67472w;

    /* JADX INFO: renamed from: x */
    public String f67473x;

    /* JADX INFO: renamed from: y */
    public String f67474y;

    /* JADX INFO: renamed from: z */
    public String f67475z;

    public C18147b(boolean z, double d, String str, String str2, String str3, String str4, String str5) {
        super(z, d, str, str2, str3, str4, str5, SDMAdConst.CURRENCY.USD);
        this.f67450F = 0.0d;
        this.f67455K = -1;
        this.f67456L = "";
        this.f67457M = 0;
    }

    /* JADX INFO: renamed from: a */
    public final String m77237a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C4591p.a.f12161c, this.f67437e);
            jSONObject.put("cur", this.f67463n);
            jSONObject.put("origin_price", this.f67434b);
            jSONObject.put(C5255e.a.f18114h, this.f67435c);
            jSONObject.put("nurl", this.f67439g);
            jSONObject.put("lurl", this.f67440h);
            jSONObject.put("unit_id", this.f67464o);
            jSONObject.put("nw_firm_id", this.f67465p);
            jSONObject.put(UTConstant.Args.UT_PROPERTY_SUCCESS, this.f67433a ? 1 : 0);
            jSONObject.put("err_code", this.f67462m);
            jSONObject.put("err_msg", this.f67438f);
            jSONObject.put("expire", this.f67466q);
            jSONObject.put("out_data_time", this.f67467r);
            jSONObject.put("is_send_winurl", this.f67470u);
            jSONObject.put("tp_bid_id", this.f67468s);
            jSONObject.put("burl", this.f67441i);
            jSONObject.put("ad_source_id", this.f67475z);
            jSONObject.put("cur_rate", this.f67445A);
            jSONObject.put("ecpm_api", this.f67446B);
            jSONObject.put("cny_ecpm_api", this.f67447C);
            jSONObject.put(C4813k.f14638T, this.f67448D);
            jSONObject.put("req_url", this.f67469t);
            jSONObject.put("bd_type", this.f67443k);
            jSONObject.put(C4813k.f14687ap, this.f67436d);
            jSONObject.put("cny_price", this.f67444l);
            jSONObject.put("request_id", this.f67449E);
            jSONObject.put("a_r", this.f67450F);
            Object obj = this.f67451G;
            if (obj != null) {
                jSONObject.put("adx_ctrl", obj);
            }
            if (!TextUtils.isEmpty(this.f67452H)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(C4813k.f14665aT, this.f67452H);
                jSONObject2.put("id", this.f67453I);
                if (!TextUtils.isEmpty(this.f67454J)) {
                    jSONObject2.put("cny_e_c", this.f67454J);
                }
                jSONObject.put(C5273l.a.f18660aB, jSONObject2);
            }
            jSONObject.put("adx_mtg_mix_type", this.f67455K);
            jSONObject.put("deal_type", this.f67456L);
            jSONObject.put("deal_id", this.f67458N);
            jSONObject.put("deal_pri", this.f67459O);
            jSONObject.put("origin_request_id", this.f67442j);
            jSONObject.put("x_c", this.f67460P);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public C18147b(boolean z, double d, double d2, String str, String str2, String str3, String str4, String str5) {
        super(z, d2, str, str2, str3, str4, str5, SDMAdConst.CURRENCY.USD);
        this.f67450F = 0.0d;
        this.f67455K = -1;
        this.f67456L = "";
        this.f67457M = 0;
        this.f67436d = d;
    }
}
