package com.smartdigimkt.p1387pd;

import android.content.Context;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.kuaishou.weapon.p887p0.C13009t;
import com.smartdigimkt.p1293b.AbstractC17517a;
import com.smartdigimkt.p1300c.C17563a;
import com.smartdigimkt.p1300c.C17570h;
import com.smartdigimkt.p1307d.AbstractC17624a;
import com.smartdigimkt.p1318e3.C17794a;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19252p;
import com.smartdigimkt.sdk.api.IExHandler;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.math.BigDecimal;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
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

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public void fillRequestData(JSONObject jSONObject, C19181a c19181a) {
        fillRequestData(jSONObject, c19181a, -1);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public void fillRequestDeviceData(JSONObject jSONObject, int i) {
        if ((i & 1) == 1) {
            try {
                if (!TextUtils.isEmpty(AbstractC17624a.f65349c)) {
                    jSONObject.put("isroot", Integer.parseInt(AbstractC17624a.f65349c));
                }
            } catch (Throwable unused) {
            }
            try {
                String strM78351b = "";
                if (!TextUtils.isEmpty(AbstractC19244h.m78265b("isagent") ? "" : AbstractC19252p.m78351b(C19229g.m78213f().m78225d()))) {
                    Context contextM78225d = C19229g.m78213f().m78225d();
                    if (!AbstractC19244h.m78265b("isagent")) {
                        strM78351b = AbstractC19252p.m78351b(contextM78225d);
                    }
                    jSONObject.put("isagent", Integer.parseInt(strM78351b));
                }
            } catch (Throwable unused2) {
            }
            try {
                jSONObject.put("wifi_name", AbstractC17624a.m76598c());
            } catch (Throwable unused3) {
            }
            try {
                if (!TextUtils.isEmpty(AbstractC17624a.f65350d)) {
                    jSONObject.put("install_ts", Long.parseLong(AbstractC17624a.f65350d));
                }
            } catch (Throwable unused4) {
            }
            try {
                if (!TextUtils.isEmpty(AbstractC17624a.f65351e)) {
                    jSONObject.put("update_ts", Long.parseLong(AbstractC17624a.f65351e));
                }
            } catch (Throwable unused5) {
            }
        }
        if ((i & 2) == 2) {
            try {
                jSONObject.put("update_mark", AbstractC17624a.f65352f);
            } catch (Throwable unused6) {
            }
        }
        if ((i & 64) == 64) {
            try {
                jSONObject.put("wifi_name", AbstractC17624a.m76598c());
                jSONObject.put("deny_plad", AbstractC19230h.f70892a);
            } catch (Throwable unused7) {
            }
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public void fillTestDeviceData(JSONObject jSONObject, C19181a c19181a) {
        Object obj = "";
        String str = c19181a != null ? c19181a.f70680t : "";
        try {
            if (TextUtils.isEmpty(str)) {
                String strM76597b = AbstractC17624a.m76597b(C19229g.m78213f().m78225d());
                if (!TextUtils.isEmpty(strM76597b)) {
                    obj = strM76597b;
                }
                jSONObject.put(SecureSignatureDefine.SG_KEY_SIGN_IMEI, obj);
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                this.macOpen = jSONObject2.optInt(C13009t.f54752m);
                this.imeiOpen = jSONObject2.optInt("i");
            } catch (Exception unused) {
            }
            String strM76597b2 = AbstractC17624a.m76597b(C19229g.m78213f().m78225d());
            if (this.imeiOpen == 1 && !TextUtils.isEmpty(strM76597b2)) {
                obj = strM76597b2;
            }
            jSONObject.put(SecureSignatureDefine.SG_KEY_SIGN_IMEI, obj);
        } catch (Exception unused2) {
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public String getAid(Context context) {
        return AbstractC17624a.m76595a(context);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public String getDefaultMarketSchemePackageName() {
        return AbstractC17624a.m76594a();
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public String getUniqueId(Context context) {
        AbstractC17624a.m76597b(context);
        return !TextUtils.isEmpty(AbstractC17624a.f65348b) ? AbstractC17624a.f65348b : "";
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public void initDeviceInfo(Context context) {
        AbstractC17624a.m76600d(context);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public boolean initPlugin(Context context) {
        C17570h c17570hM76520a = C17570h.m76520a();
        if (context == null) {
            c17570hM76520a.getClass();
            return false;
        }
        C17563a c17563a = c17570hM76520a.f65192b;
        if (c17563a != null) {
            context.unregisterReceiver(c17563a);
        }
        c17570hM76520a.f65192b = new C17563a();
        IntentFilter intentFilter = new IntentFilter();
        String packageName = context.getPackageName();
        intentFilter.addAction(AbstractC19245i.m78313a(AbstractC19240d.m78252e(packageName + packageName)));
        C17794a.m76777a(context).m76778a(c17570hM76520a.f65192b, intentFilter);
        return true;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public boolean isContainsPlStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(AbstractC17517a.f65070a) || str.contains(AbstractC17517a.f65071b);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        try {
            callback.invoke(str, true, false);
        } catch (Throwable unused) {
        }
        return true;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public void resetSSID() {
        synchronized (AbstractC17624a.class) {
            AbstractC17624a.f65358l = null;
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public void startRefreshes(long j) {
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public void fillRequestData(JSONObject jSONObject, C19181a c19181a, int i) {
        String string = "";
        String str = c19181a != null ? c19181a.f70680t : "";
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject.put("mac", AbstractC17624a.m76599c(C19229g.m78213f().m78225d()));
                jSONObject.put("imei", AbstractC17624a.m76597b(C19229g.m78213f().m78225d()));
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    this.macOpen = jSONObject2.optInt(C13009t.f54752m);
                    this.imeiOpen = jSONObject2.optInt("i");
                } catch (Exception unused) {
                }
                jSONObject.put("mac", this.macOpen == 1 ? AbstractC17624a.m76599c(C19229g.m78213f().m78225d()) : "");
                jSONObject.put("imei", this.imeiOpen == 1 ? AbstractC17624a.m76597b(C19229g.m78213f().m78225d()) : "");
            }
        } catch (Exception unused2) {
        }
        try {
            string = new BigDecimal((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d).setScale(6, 4).toString();
        } catch (Throwable unused3) {
        }
        try {
            jSONObject.put("btts", string);
        } catch (Throwable unused4) {
        }
        if (i == -1 || (i & 64) != 64) {
            return;
        }
        try {
            jSONObject.put("imsi", AbstractC17624a.m76596b());
        } catch (Throwable unused5) {
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public String fillCDataParam(String str) {
        if (str == null) {
            return "";
        }
        String strM76597b = this.imeiOpen == 1 ? AbstractC17624a.m76597b(C19229g.m78213f().m78225d()) : "";
        String strM76599c = this.macOpen == 1 ? AbstractC17624a.m76599c(C19229g.m78213f().m78225d()) : "";
        if (strM76597b == null) {
            strM76597b = "";
        }
        return str.replaceAll("at_device1", strM76597b).replaceAll("at_device2", strM76599c != null ? strM76599c : "");
    }
}
