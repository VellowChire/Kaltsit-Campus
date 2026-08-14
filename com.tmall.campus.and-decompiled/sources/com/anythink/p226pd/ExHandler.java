package com.anythink.p226pd;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.anythink.china.p097a.C4420a;
import com.anythink.china.p098b.C4424a;
import com.anythink.china.p099c.C4431e;
import com.anythink.china.p099c.C4432f;
import com.anythink.china.p100d.C4434b;
import com.anythink.china.p101e.C4435a;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.IExHandler;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p144k.InterfaceC4817d;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5263b;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ExHandler implements IExHandler {
    public static final String JSON_REQUEST_BOOT_MARK = "boot_mark";
    public static final String JSON_REQUEST_BTTS = "btts";
    public static final String JSON_REQUEST_COMMON_DENY_PLAD = "deny_plad";
    public static final String JSON_REQUEST_COMMON_IMSI = "imsi";
    public static final String JSON_REQUEST_CPU = "cpu";
    public static final String JSON_REQUEST_IMEI = "imei";
    public static final String JSON_REQUEST_INSTALL_TS = "install_ts";
    public static final String JSON_REQUEST_ISAGENT = "isagent";
    public static final String JSON_REQUEST_ISROOT = "isroot";
    public static final String JSON_REQUEST_MAC = "mac";
    public static final String JSON_REQUEST_SSID = "wifi_name";
    public static final String JSON_REQUEST_UPDATE_MARK = "update_mark";
    public static final String JSON_REQUEST_UPDATE_TS = "update_ts";
    int macOpen = 1;
    int imeiOpen = 1;

    @Override // com.anythink.core.api.IExHandler
    public ATEventInterface createDataFetchListener(ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd, ATEventInterface aTEventInterface) {
        return null;
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public void initDeviceInfo(Context context) {
        C4435a.m7278a(context);
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public String getUniqueId(Context context) {
        return C4435a.m7279b(context);
    }

    @Override // com.anythink.core.api.IExHandler
    public JSONObject getCnDInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextM8317g = C4569s.m8182b().m8317g();
            jSONObject.put("mac", C4435a.m7282c(contextM8317g));
            jSONObject.put("imei", C4435a.m7284d(contextM8317g));
            jSONObject.put("imsi", C4435a.m7281c());
            jSONObject.put("wifi_name", C4435a.m7277a());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.anythink.core.api.IExHandler
    public void fillRequestData(JSONObject jSONObject, C5263b c5263b) {
        fillRequestData(jSONObject, c5263b, -1);
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public void fillRequestData(JSONObject jSONObject, C5263b c5263b, int i) {
        String strM15182I = c5263b != null ? c5263b.m15182I() : "";
        try {
            if (TextUtils.isEmpty(strM15182I)) {
                jSONObject.put("mac", C4435a.m7282c(C4569s.m8182b().m8317g()));
                jSONObject.put("imei", C4435a.m7284d(C4569s.m8182b().m8317g()));
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(strM15182I);
                    this.macOpen = jSONObject2.optInt(C13009t.f54752m);
                    this.imeiOpen = jSONObject2.optInt("i");
                } catch (Exception unused) {
                }
                jSONObject.put("mac", this.macOpen == 1 ? C4435a.m7282c(C4569s.m8182b().m8317g()) : "");
                jSONObject.put("imei", this.imeiOpen == 1 ? C4435a.m7284d(C4569s.m8182b().m8317g()) : "");
            }
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put("btts", C4435a.m7290i());
        } catch (Throwable unused3) {
        }
        if (i == -1 || (i & 64) != 64) {
            return;
        }
        try {
            jSONObject.put("imsi", C4435a.m7281c());
        } catch (Throwable unused4) {
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public void fillRequestDeviceData(JSONObject jSONObject, int i) {
        if ((i & 1) == 1) {
            try {
                if (!TextUtils.isEmpty(C4435a.m7283d())) {
                    jSONObject.put("isroot", Integer.parseInt(C4435a.m7283d()));
                }
            } catch (Throwable unused) {
            }
            try {
                if (!TextUtils.isEmpty(C4435a.m7285e())) {
                    jSONObject.put("isagent", Integer.parseInt(C4435a.m7285e()));
                }
            } catch (Throwable unused2) {
            }
            try {
                jSONObject.put("wifi_name", C4435a.m7277a());
            } catch (Throwable unused3) {
            }
            try {
                if (!TextUtils.isEmpty(C4435a.m7287f())) {
                    jSONObject.put("install_ts", Long.parseLong(C4435a.m7287f()));
                }
            } catch (Throwable unused4) {
            }
            try {
                if (!TextUtils.isEmpty(C4435a.m7288g())) {
                    jSONObject.put("update_ts", Long.parseLong(C4435a.m7288g()));
                }
            } catch (Throwable unused5) {
            }
        }
        if ((i & 2) == 2) {
            try {
                jSONObject.put("update_mark", C4435a.m7289h());
            } catch (Throwable unused6) {
            }
        }
        if ((i & 64) == 64) {
            try {
                jSONObject.put("wifi_name", C4435a.m7277a());
                jSONObject.put("deny_plad", ATSDK.getPersionalizedAdStatus());
            } catch (Throwable unused7) {
            }
        }
        try {
            jSONObject.put(C4902f.f15194bQ, C4434b.m7271a().m7276b());
        } catch (Exception unused8) {
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public void fillTestDeviceData(JSONObject jSONObject, C5263b c5263b) {
        Object obj = "";
        String strM15182I = c5263b != null ? c5263b.m15182I() : "";
        if (TextUtils.isEmpty(strM15182I)) {
            try {
                String strM7284d = C4435a.m7284d(C4569s.m8182b().m8317g());
                if (!TextUtils.isEmpty(strM7284d)) {
                    obj = strM7284d;
                }
                jSONObject.put(SecureSignatureDefine.SG_KEY_SIGN_IMEI, obj);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strM15182I);
            this.macOpen = jSONObject2.optInt(C13009t.f54752m);
            this.imeiOpen = jSONObject2.optInt("i");
        } catch (Exception unused2) {
        }
        try {
            String strM7284d2 = C4435a.m7284d(C4569s.m8182b().m8317g());
            if (this.imeiOpen == 1 && !TextUtils.isEmpty(strM7284d2)) {
                obj = strM7284d2;
            }
            jSONObject.put(SecureSignatureDefine.SG_KEY_SIGN_IMEI, obj);
        } catch (Exception unused3) {
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public String fillCDataParam(String str) {
        if (str == null) {
            return "";
        }
        String strM7284d = this.imeiOpen == 1 ? C4435a.m7284d(C4569s.m8182b().m8317g()) : "";
        String strM7282c = this.macOpen == 1 ? C4435a.m7282c(C4569s.m8182b().m8317g()) : "";
        if (strM7284d == null) {
            strM7284d = "";
        }
        return str.replaceAll("at_device1", strM7284d).replaceAll("at_device2", strM7282c != null ? strM7282c : "");
    }

    @Override // com.anythink.core.api.IExHandler
    public String getAid(Context context) {
        return C4435a.m7286e(context);
    }

    @Override // com.anythink.core.api.IExHandler
    public boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        try {
            callback.invoke(str, true, false);
        } catch (Throwable unused) {
        }
        return true;
    }

    @Override // com.anythink.core.api.IExHandler
    public void resetSSID() {
        C4435a.m7280b();
    }

    @Override // com.anythink.core.api.IExHandler
    public void startPlugin(Context context) {
        C4432f.m7248a().m7255a(context);
    }

    @Override // com.anythink.core.api.IExHandler
    public void startUpDateUPID(Context context) {
        C4434b.m7271a().m7275a(context);
    }

    @Override // com.anythink.core.api.IExHandler
    public void startRefreshes(long j) {
        C4431e.m7229a().m7237a(j);
    }

    @Override // com.anythink.core.api.IExHandler
    public void addPlLoadStateListener(InterfaceC4817d interfaceC4817d) {
        C4432f.m7248a().m7256a(interfaceC4817d);
    }

    @Override // com.anythink.core.api.IExHandler
    public boolean isContainsPlStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(C4424a.f10216a) || str.contains(C4424a.f10217b);
    }

    @Override // com.anythink.core.api.IExHandler
    public String getDefaultMarketSchemePackageName() {
        return C4435a.m7291j();
    }

    @Override // com.anythink.core.api.IExHandler
    public void uploadAegisData(C5263b c5263b) {
        if (c5263b != null) {
            C4420a.m7169a().m7176a(c5263b);
        }
    }
}
