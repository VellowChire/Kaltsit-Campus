package com.byazt.p791yk;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p551nt.C9223cp;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 120})
public class C10920mj extends C10922vf {

    /* JADX INFO: renamed from: dt */
    public static final SimpleDateFormat f49559dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public C10920mj(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static C10920mj m53270vf(Context context, C10916dt c10916dt, JSONObject jSONObject) {
        return new C10920mj(UUID.randomUUID().toString(), m53269a(context, c10916dt, jSONObject));
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m53269a(Context context, C10916dt c10916dt, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("event", c10916dt.f49544vf);
            jSONObject2.putOpt("params", jSONObject);
            jSONObject2.putOpt("nt", Integer.valueOf(C9223cp.m43484a()));
            jSONObject2.putOpt(MUSConstants.DATETIME, f49559dt.format(new Date()));
        } catch (Exception e) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("event_extra");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject3 = new JSONObject(strOptString);
                        jSONObject3.putOpt("v3_err_msg", e.toString());
                        jSONObjectOptJSONObject.putOpt("event_extra", jSONObject3.toString());
                    }
                }
                if (c10916dt != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putOpt("v3_eventId", c10916dt.f49540p.get(UTDataCollectorNodeColumn.EVENT_ID));
                    jSONObject4.putOpt("v3_err_msg", e.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    @Override // com.byazt.p791yk.C10922vf
    public String toString() {
        return "AdEventV3{localId='" + this.f49565vf + DinamicTokenizer.TokenSQ + ", event=" + this.f49564a + DinamicTokenizer.TokenRBR;
    }
}
