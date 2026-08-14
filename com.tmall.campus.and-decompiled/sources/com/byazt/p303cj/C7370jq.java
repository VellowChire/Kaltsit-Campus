package com.byazt.p303cj;

import android.content.SharedPreferences;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 181})
public class C7370jq extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final C7381y f31069i;

    public C7370jq(C7381y c7381y) {
        super(true, false, false);
        this.f31069i = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferencesM31090i = this.f31069i.m31090i();
        String string = sharedPreferencesM31090i.getString("install_id", null);
        String string2 = sharedPreferencesM31090i.getString("device_id", null);
        String string3 = sharedPreferencesM31090i.getString("ssid", null);
        C7367g.m31050vf(jSONObject, "install_id", string);
        C7367g.m31050vf(jSONObject, "device_id", string2);
        C7367g.m31050vf(jSONObject, "ssid", string3);
        long j = 0;
        long j2 = sharedPreferencesM31090i.getLong("register_time", 0L);
        if ((C7367g.m31046a(string) && C7367g.m31046a(string2)) || j2 == 0) {
            j = j2;
        } else {
            sharedPreferencesM31090i.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
