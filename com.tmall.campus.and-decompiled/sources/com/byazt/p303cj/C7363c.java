package com.byazt.p303cj;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 527})
public class C7363c extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31054i;

    public C7363c(Context context) {
        super(true, false);
        this.f31054i = context;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        C7367g.m31050vf(jSONObject, "sim_region", ((TelephonyManager) this.f31054i.getSystemService("phone")).getSimCountryIso());
        return true;
    }
}
