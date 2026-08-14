package com.byazt.p536na;

import android.text.TextUtils;
import com.byazt.p303cj.C7367g;
import com.byazt.p479kg.C8607vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p656sl.C9946a;
import com.byazt.p656sl.C9947t;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p694uc.C10199a;
import com.byazt.p775xr.C10823vf;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.na.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 73})
public class C9081i extends AbstractC9079a {

    /* JADX INFO: renamed from: i */
    public boolean f40247i;

    /* JADX INFO: renamed from: a */
    public static final long[] f40244a = {920000};

    /* JADX INFO: renamed from: t */
    public static final long[] f40246t = {920000};

    /* JADX INFO: renamed from: dt */
    public static final long[] f40245dt = {10000, 10000, 20000, 20000, 60000, 6000, 180000, 180000, 540000, 540000};

    public C9081i(C9080dt c9080dt) {
        super(c9080dt);
        this.f40247i = true;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: vf */
    public long mo42567vf() {
        return this.f40228vf.m42579dt().m31059ju() + ((long) (this.f40228vf.m42586w().m42594t() ? 21600000 : 43200000));
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: a */
    public long[] mo42562a() {
        int iM31060l = this.f40228vf.m42579dt().m31060l();
        if (iM31060l == 0) {
            return f40245dt;
        }
        if (iM31060l == 1) {
            return f40246t;
        }
        if (iM31060l == 2) {
            return f40244a;
        }
        C9549fo.m45783a((Throwable) null);
        return f40246t;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: t */
    public boolean mo42566t() throws JSONException {
        JSONObject jSONObjectM45809vf;
        JSONObject jSONObject = new JSONObject();
        C7367g c7367gM42579dt = this.f40228vf.m42579dt();
        JSONObject jSONObjectM31064vf = c7367gM42579dt.m31064vf();
        JSONObject jSONObject2 = null;
        if (jSONObjectM31064vf != null) {
            jSONObject.put("magic_tag", "ss_app_log");
            synchronized (c7367gM42579dt) {
                jSONObjectM45809vf = C9552ju.m45809vf(jSONObjectM31064vf);
            }
            jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, jSONObjectM45809vf);
            jSONObject.put("_gen_time", System.currentTimeMillis());
            if (!TextUtils.isEmpty(jSONObjectM45809vf.optString("device_id")) && C9552ju.m45802t() && this.f40247i) {
                this.f40247i = false;
                return false;
            }
            JSONObject jSONObjectM31064vf2 = this.f40228vf.m42579dt().m31064vf();
            C9947t c9947tM48028vf = C9948vf.m48028vf(C9946a.m48017vf(this.f40228vf.getContext(), jSONObjectM31064vf2, this.f40228vf.m42582mj().m45838vf(), true, C8607vf.m39832dt()), jSONObject);
            if (c9947tM48028vf != null && c9947tM48028vf.m48020vf() != null) {
                try {
                    jSONObject2 = new JSONObject(c9947tM48028vf.m48020vf());
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
            if (jSONObject2 != null) {
                String strOptString = jSONObject2.optString("device_id", "");
                boolean zM31067vf = this.f40228vf.m42579dt().m31067vf(jSONObject2, strOptString, jSONObject2.optString("install_id", ""), jSONObject2.optString("ssid", ""));
                JSONObject jSONObject3 = new JSONObject(jSONObject2.toString());
                jSONObject3.put("headers", c9947tM48028vf.m48019a());
                C9552ju.m45795a(jSONObject, jSONObject3);
                C10823vf.m52888a("__kite", "start:" + C9552ju.m45798i());
                try {
                    if (C9552ju.m45798i()) {
                        new C10199a(this.f40228vf.getContext()).m49825vf(jSONObjectM31064vf2, strOptString);
                    }
                } catch (Throwable th) {
                    C10823vf.m52895vf("__kite", "error:" + C9552ju.m45798i(), th);
                }
                return zM31067vf;
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("headers", c9947tM48028vf.m48019a());
            C9552ju.m45795a(jSONObject, jSONObject4);
        } else {
            C9549fo.m45783a((Throwable) null);
        }
        return false;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: dt */
    public String mo42563dt() {
        return C13009t.f54750k;
    }
}
