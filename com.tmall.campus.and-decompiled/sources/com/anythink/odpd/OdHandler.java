package com.anythink.odpd;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.IOdHandler;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5263b;
import com.anythink.odopt.p225b.C5577a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OdHandler implements IOdHandler {
    public static final String JSON_REQUEST_OAID = "oaid";

    @Override // com.anythink.core.api.IOdHandler
    public void initDeviceInfo(Context context) {
        C5577a.m17149a(context);
    }

    @Override // com.anythink.core.api.IOdHandler
    public String getUniqueId(Context context) {
        return C5577a.m17153b(context);
    }

    @Override // com.anythink.core.api.IOdHandler
    public boolean checkDebuggerDevice(Context context, String str) {
        String strM17147a = C5577a.m17147a();
        if (TextUtils.isEmpty(strM17147a)) {
            strM17147a = C5173ad.m14317c(context, C4570t.b.f11855a, "oaid", "");
        }
        return TextUtils.equals(str, strM17147a);
    }

    @Override // com.anythink.core.api.IOdHandler
    public void fillRequestData(JSONObject jSONObject, C5263b c5263b, int i) {
        try {
            jSONObject.put("oaid", C5577a.m17147a());
        } catch (Exception unused) {
        }
    }

    @Override // com.anythink.core.api.IOdHandler
    public void fillTestDeviceData(JSONObject jSONObject, C5263b c5263b) {
        try {
            jSONObject.put("OAID", C5577a.m17156c(C4569s.m8182b().m8317g()));
        } catch (Exception unused) {
        }
    }

    @Override // com.anythink.core.api.IOdHandler
    public String fillCDataParam(String str) {
        if (str == null) {
            return "";
        }
        String strM17147a = C5577a.m17147a();
        return str.replaceAll("at_device3", strM17147a != null ? strM17147a : "");
    }
}
