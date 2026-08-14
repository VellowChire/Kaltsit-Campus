package com.smartdigimkt.odpd;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1381p.AbstractC18425f;
import com.smartdigimkt.p1381p.RunnableC18420a;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.IOdHandler;
import com.smartdigimkt.sdk.core.bridge.entity.DeviceInfoEntity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class OdHandler implements IOdHandler {
    public static final String JSON_REQUEST_OAID = "oaid";

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public boolean checkDebuggerDevice(Context context, String str) {
        String strM77405a = AbstractC18425f.m77405a();
        if (TextUtils.isEmpty(strM77405a)) {
            strM77405a = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "oaid");
        }
        return TextUtils.equals(str, strM77405a);
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public void fillRequestData(JSONObject jSONObject, C19181a c19181a, int i) {
        try {
            jSONObject.put("oaid", AbstractC18425f.m77405a());
        } catch (Exception unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public void fillTestDeviceData(JSONObject jSONObject, C19181a c19181a) {
        try {
            jSONObject.put("OAID", AbstractC18425f.m77406a(C19229g.m78213f().m78225d()));
        } catch (Exception unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public String getUniqueId(Context context) {
        String strM77406a = AbstractC18425f.m77406a(context);
        return !TextUtils.isEmpty(strM77406a) ? strM77406a : "";
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public void initDeviceInfo(Context context) {
        String str = AbstractC18425f.f68131a;
        DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
        if (deviceInfoEntity != null) {
            AbstractC18425f.m77408a(context, deviceInfoEntity.getOaid(), true);
            return;
        }
        String strM78366b = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "oaid");
        AbstractC18425f.m77408a(context, strM78366b, false);
        AbstractC18425f.f68135e.set(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strM78366b) || C19229g.m78213f().m78221a("oaid")) {
            return;
        }
        C19202e.m78157a().m78165c(new RunnableC18420a(context));
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public String fillCDataParam(String str) {
        if (str == null) {
            return "";
        }
        String strM77405a = AbstractC18425f.m77405a();
        return str.replaceAll("at_device3", strM77405a != null ? strM77405a : "");
    }
}
