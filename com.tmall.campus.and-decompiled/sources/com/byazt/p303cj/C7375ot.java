package com.byazt.p303cj;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9557w;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 5})
public class C7375ot extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31077i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31078w;

    public C7375ot(Context context, C7381y c7381y) {
        super(true, false);
        this.f31077i = context;
        this.f31078w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException, SecurityException {
        TelephonyManager telephonyManager = (TelephonyManager) this.f31077i.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                C7367g.m31050vf(jSONObject, "carrier", telephonyManager.getNetworkOperatorName());
                C7367g.m31050vf(jSONObject, "mcc_mnc", telephonyManager.getNetworkOperator());
                C7367g.m31050vf(jSONObject, "udid", this.f31078w.m31096m() ? C9557w.m45831vf(telephonyManager) : this.f31078w.m31099mp());
                return true;
            } catch (Exception e) {
                C9549fo.m45783a(e);
            }
        }
        return false;
    }
}
