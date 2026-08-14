package com.mobile.auth.gatewayauth.manager;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ali.user.open.core.util.ParamsConstants;
import com.kuaishou.weapon.p887p0.C13009t;
import com.mobile.auth.BuildConfig;
import com.mobile.auth.O0OOo;
import com.mobile.auth.O0Oo000;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.PnsReporter;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.mobile.auth.gatewayauth.model.UStruct;
import com.mobile.auth.gatewayauth.utils.AESUtils;
import com.mobile.auth.gatewayauth.utils.security.PackageUtils;
import com.nirvana.tools.logger.storage.LoggerIdManager;
import com.nirvana.tools.logger.utils.LocalDeviceUtil;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O00000o {
    public static String O000000o;
    public static String O00000Oo;
    public static String O00000o0;
    private Context O00000o;
    private String O0000OOo;
    private String O0000Oo;
    private String O0000Oo0;
    private Map<String, String> O0000o;
    private Map<String, String> O0000o0O;
    private Map<String, String> O0000o0o;
    private O0Oo000 O0000oO;
    private Map<String, String> O0000oO0;
    private final String O00000oO = "c78623c22e2f6513";
    private String O00000oo = UUID.randomUUID().toString();
    private boolean O0000O0o = true;
    private String O0000OoO = "";
    private String O0000Ooo = "";
    private O0OOo O0000o00 = null;
    private LoggerIdManager O0000o0 = null;

    public O00000o(Context context) {
        this.O00000o = context.getApplicationContext();
        O0000o0O();
    }

    private String O000000o(Context context) {
        try {
            try {
                String str = LocalDeviceUtil.AUTH_DEVICEID_FILE;
                Object objInvoke = LocalDeviceUtil.class.getDeclaredMethod("getUmaaId", Context.class).invoke(null, context);
                return objInvoke != null ? objInvoke.toString() : "";
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private String O000000o(JSONObject jSONObject, String str, String str2, String str3, String str4) {
        try {
            try {
                jSONObject.put("c", new JSONObject((Map<?, ?>) O000000o(this.O00000o, str2, str4)));
                jSONObject.put("action", str);
                jSONObject.put("apiLevel", str3);
                jSONObject.put(Constants.KEY_OS_TYPE, MUSConfig.ANDROID);
                Map<String, String> map = this.O0000oO0;
                if (map != null && !map.isEmpty()) {
                    for (String str5 : this.O0000oO0.keySet()) {
                        jSONObject.put(str5, this.O0000oO0.get(str5));
                    }
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return null;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return null;
                }
            }
        } catch (JSONException e) {
            this.O0000oO.O00000o("AssembleMonitorInfoError!", Log.getStackTraceString(e));
        }
        return jSONObject.toString();
    }

    private String O00000Oo(Context context) {
        try {
            try {
                String str = LocalDeviceUtil.AUTH_DEVICEID_FILE;
                Object objInvoke = LocalDeviceUtil.class.getDeclaredMethod("getDeviceId", Context.class).invoke(null, context);
                return objInvoke != null ? objInvoke.toString() : "";
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private boolean O0000o() {
        try {
            String str = LocalDeviceUtil.AUTH_DEVICEID_FILE;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private void O0000o0O() {
        try {
            this.O0000oO = O0Oo000.O000000o(this.O00000o);
            this.O0000o00 = new O0OOo(O000000o(), this);
            O0000oO0();
            this.O0000o0 = new LoggerIdManager(this.O00000o);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private String O0000o0o() {
        try {
            return O0000o() ? O000000o(this.O00000o) : "";
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private boolean O0000oO0() {
        return true;
    }

    public O0Oo000 O000000o() {
        try {
            return this.O0000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O000000o(MonitorStruct monitorStruct) {
        try {
            return O000000o(monitorStruct.getVendorKey(), monitorStruct.getAction(), new UStruct(monitorStruct), monitorStruct.getApiLevel(), monitorStruct.getPhoneNumber());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O000000o(String str, String str2, UStruct uStruct, String str3) {
        try {
            return O000000o(str, str2, uStruct, str3, "");
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O000000o(String str, String str2, UStruct uStruct, String str3, String str4) {
        String strEncrypt;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.O0000OoO)) {
                uStruct.setEt(this.O0000OoO);
            }
            try {
                JSONObject json = uStruct.toJson();
                Map<String, String> map = this.O0000o0O;
                if (map != null && !map.isEmpty()) {
                    for (String str5 : this.O0000o0O.keySet()) {
                        json.put(str5, this.O0000o0O.get(str5));
                    }
                }
                jSONObject.put(C13009t.f54748i, json);
                jSONObject.put(C13009t.f54748i, uStruct.toJson());
                if (TextUtils.isEmpty(str4)) {
                    Map<String, String> mapO00000Oo = O00000Oo(uStruct.getPrivateIp());
                    Map<String, String> map2 = this.O0000o;
                    if (map2 != null && !map2.isEmpty()) {
                        mapO00000Oo.putAll(this.O0000o);
                    }
                    strEncrypt = AESUtils.encrypt(new JSONObject((Map<?, ?>) mapO00000Oo).toString(), "c78623c22e2f6513");
                } else {
                    HashMap map3 = new HashMap();
                    map3.put("phoneNumber", str4);
                    map3.putAll(O00000Oo(uStruct.getPrivateIp()));
                    Map<String, String> map4 = this.O0000o;
                    if (map4 != null && !map4.isEmpty()) {
                        map3.putAll(this.O0000o);
                    }
                    strEncrypt = AESUtils.encrypt(new JSONObject((Map<?, ?>) map3).toString(), "c78623c22e2f6513");
                }
                jSONObject.put("s", strEncrypt);
            } catch (Exception e) {
                this.O0000oO.O00000o("BuildMonitorError!", Log.getStackTraceString(e));
            }
            return O000000o(jSONObject, str2, str, str3, uStruct.getNetworkType());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public Map<String, Object> O000000o(Context context, String str, String str2) {
        String str3;
        Map<String, String> map;
        try {
            HashMap map2 = new HashMap();
            map2.put("createTime", Long.valueOf(System.currentTimeMillis()));
            map2.put("osVersion", com.mobile.auth.gatewayauth.utils.O0000O0o.O00000Oo());
            map2.put("deviceName", com.mobile.auth.gatewayauth.utils.O0000O0o.O00000o0());
            map2.put("deviceBrand", com.mobile.auth.gatewayauth.utils.O0000O0o.O000000o());
            map2.put("packageName", PackageUtils.getPackageName(context));
            map2.put("appVersion", PackageUtils.getVersionName(context));
            map2.put(ProtocolConst.KEY_SIGNATURE, PackageUtils.getSign(context));
            if (Constant.VENDOR_CUCC.equals(str)) {
                map2.put("vendorKey", Constant.VENDOR_CUXZ);
            } else {
                map2.put("vendorKey", str);
            }
            map2.put("sdkVersion", BuildConfig.VERSION_NAME);
            map2.put("networkType", str2);
            map2.put("monitorVersion", XStateConstants.VALUE_SSR_PV);
            map2.put("utdid", O0000Ooo());
            map2.put("um_aaid", O0000o00());
            map2.put("uniqueId", O0000OoO());
            map2.put(ParamsConstants.Key.PARAM_TRACE_ID, this.O00000oo);
            map2.put("archiveName", BuildConfig.FLAVOR);
            if (!Constant.VENDOR_CMCC.equals(str)) {
                if (!Constant.VENDOR_CUCC.equals(str)) {
                    if (Constant.VENDOR_CTCC.equals(str)) {
                        str3 = BuildConfig.CTCC_SDK_VERSION;
                    } else if (!Constant.VENDOR_CUXZ.equals(str)) {
                        str3 = "";
                    }
                }
                map2.put("carrierSdkVersion", BuildConfig.CUZX_SDK_VERSION);
                map = this.O0000o0o;
                if (map != null && !map.isEmpty()) {
                    map2.putAll(this.O0000o0o);
                }
                return map2;
            }
            str3 = BuildConfig.CMCC_SDK_VERSION;
            map2.put("carrierSdkVersion", str3);
            map = this.O0000o0o;
            if (map != null) {
                map2.putAll(this.O0000o0o);
            }
            return map2;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O000000o(O0000O0o o0000O0o) {
        try {
            this.O0000o00.O000000o(o0000O0o);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(String str) {
        try {
            this.O0000Ooo = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public PnsReporter O00000Oo() {
        try {
            return this.O0000o00;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public Map<String, String> O00000Oo(String str) {
        try {
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(str)) {
                map.put("innerIP", str);
            }
            map.put(ParamsConstants.Key.PARAM_SCENE_CODE, this.O0000Ooo);
            return map;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public synchronized String O00000o() {
        try {
            if (TextUtils.isEmpty(this.O0000Oo0)) {
                return O0000O0o();
            }
            return this.O0000Oo0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public synchronized String O00000o0() {
        try {
            if (TextUtils.isEmpty(this.O0000OOo)) {
                return O00000oo();
            }
            return this.O0000OOo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O00000o0(String str) {
        if (str != null) {
            try {
                this.O0000OoO = str;
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    public synchronized String O00000oO() {
        try {
            if (TextUtils.isEmpty(this.O0000Oo)) {
                return O0000Oo();
            }
            return this.O0000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public synchronized String O00000oo() {
        String string;
        try {
            string = UUID.randomUUID().toString();
            this.O0000OOo = string;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return string;
    }

    public synchronized String O0000O0o() {
        String string;
        try {
            string = UUID.randomUUID().toString();
            this.O0000Oo0 = string;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return string;
    }

    public synchronized void O0000OOo() {
        try {
            this.O0000OOo = null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public synchronized String O0000Oo() {
        String string;
        try {
            string = UUID.randomUUID().toString();
            this.O0000Oo = string;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return string;
    }

    public synchronized void O0000Oo0() {
        try {
            this.O0000Oo0 = null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public String O0000OoO() {
        LoggerIdManager loggerIdManager;
        try {
            if (O000000o == null && (loggerIdManager = this.O0000o0) != null) {
                O000000o = loggerIdManager.getUniqueId();
            }
            return O000000o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O0000Ooo() {
        try {
            if (!this.O0000O0o) {
                return null;
            }
            if (O00000Oo == null && O0000o()) {
                O00000Oo = O00000Oo(this.O00000o);
            }
            return O00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O0000o0() {
        try {
            this.O0000O0o = false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public String O0000o00() {
        try {
            if (O00000o0 == null) {
                O00000o0 = O0000o0o();
            }
            return O00000o0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
