package com.byazt.p358ex;

import com.byazt.p271az.C7088k;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9745vf;
import com.byazt.ryk.C9854vf;
import com.byazt.whp.C10446a;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.ubixnow.ooooo.oO00OOOo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ex.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1288, 15})
public class C7720t {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static JSONObject m33712t(C7718a c7718a, C7088k c7088k, AbstractC9745vf abstractC9745vf) {
        if (c7718a != null && abstractC9745vf != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                String strM33685a = c7718a.m33685a();
                String strM33689vf = c7718a.m33689vf();
                jSONObject.putOpt("lifecycle_id", abstractC9745vf.m46979vf());
                jSONObject.putOpt("type", strM33685a + "-" + strM33689vf);
                jSONObject.putOpt("l_type", strM33685a);
                jSONObject.putOpt("state", strM33689vf);
                jSONObject.putOpt("state_num", C7719dt.m33702vf(c7718a));
                if (c7718a.m33686dt() != -1) {
                    jSONObject.putOpt("source", Integer.valueOf(c7718a.m33686dt()));
                }
                jSONObject.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(c7718a.m33688t()));
                if (c7088k != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt(oO00OOOo.OooO0OO, c7088k.mo28171dt());
                    jSONObject2.putOpt(InnoMain.INNO_KEY_CID, c7088k.mo28335p());
                    jSONObject2.putOpt("req_id", c7088k.mo28151cp());
                    int i = abstractC9745vf.f43823mj;
                    if (i > 0) {
                        jSONObject2.putOpt("ad_type", Integer.valueOf(i));
                    }
                    jSONObject.putOpt("material", jSONObject2);
                }
                return jSONObject;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33713vf(final C7718a c7718a, final C7088k c7088k, final AbstractC9745vf abstractC9745vf) {
        if (C9390c.m44357a().m52258fb()) {
            C10446a.m50992vf().post(new Runnable() { // from class: com.byazt.ex.t.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObjectM33712t = C7720t.m33712t(c7718a, c7088k, abstractC9745vf);
                        if (jSONObjectM33712t != null) {
                            C9854vf.m47342vf().m47352vf(jSONObjectM33712t);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
