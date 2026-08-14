package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.anythink.core.common.p117d.C4559i;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.O000000o;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.nirvana.tools.core.ExecutorManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class OoO0o extends com.mobile.auth.gatewayauth.manager.O000000o {
    private volatile String O0000Oo;
    private O00O00o0 O0000Oo0;
    private volatile boolean O0000OoO;

    public OoO0o(Context context, com.mobile.auth.gatewayauth.manager.O00000o o00000o) {
        super(context, o00000o, Constant.VENDOR_CMCC, null);
        this.O0000OoO = false;
        this.O0000Oo0 = O00O00o0.O000000o(this.O00000o);
        this.O0000OOo = o00000o.O000000o();
    }

    public static /* synthetic */ O0Oo000 O000000o(OoO0o ooO0o) {
        try {
            return ooO0o.O0000OOo;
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

    public static /* synthetic */ void O000000o(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(OoO0o ooO0o, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            ooO0o.O000000o(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ Context O00000Oo(OoO0o ooO0o) {
        try {
            return ooO0o.O00000o;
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

    public static /* synthetic */ void O00000Oo(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000Oo(OoO0o ooO0o, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            ooO0o.O000000o(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000o(OoO0o ooO0o) {
        try {
            return ooO0o.O0000OOo;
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

    public static /* synthetic */ void O00000o(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ String O00000o0(OoO0o ooO0o) {
        try {
            return ooO0o.O0000Oo;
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

    public static /* synthetic */ void O00000o0(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000o0(OoO0o ooO0o, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            ooO0o.O000000o(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ Context O00000oO(OoO0o ooO0o) {
        try {
            return ooO0o.O00000o;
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

    public static /* synthetic */ void O00000oO(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000oo(OoO0o ooO0o) {
        try {
            return ooO0o.O0000OOo;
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

    public static /* synthetic */ void O00000oo(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O0000O0o(OoO0o ooO0o) {
        try {
            return ooO0o.O0000OOo;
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

    public static /* synthetic */ void O0000O0o(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O0000OOo(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O0000Oo(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O0000Oo0(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O0000OoO(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O0000Ooo(OoO0o ooO0o, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            ooO0o.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O000000o(long j) {
        try {
            super.O000000o(j);
            this.O0000Oo0.O000000o(this.O00000o0);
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
            this.O0000Oo = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O000000o(boolean z) {
        try {
            O00O00o0.O000000o(z);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String O00000Oo(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                int i = Integer.parseInt(str);
                if (i >= 10000 && i <= 40000) {
                    return str2;
                }
            } catch (Exception unused) {
            }
            switch (str) {
                case "102203":
                    return "600025";
                case "102101":
                case "102103":
                    return Constant.CODE_ERROR_NO_MOBILE_NETWORK_FAIL;
                case "102507":
                case "200023":
                case "200024":
                    return ResultCode.CODE_ERROR_FUNCTION_TIME_OUT;
                case "103119":
                    return ResultCode.CODE_ERROR_OPEATOR_APPID_ERROR;
                default:
                    return str2;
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

    public void O00000Oo(boolean z) {
        try {
            this.O0000OoO = z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public String O00000o() {
        try {
            return this.O000000o;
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

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000o(final RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            this.O0000Oo0.O000000o();
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_CODE);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.O0000OoO ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            this.O0000Oo0.O00000o0(this.O000000o, this.O00000Oo, new O00O00o() { // from class: com.mobile.auth.OoO0o.1
                @Override // com.mobile.auth.O00O00o
                public void O000000o(JSONObject jSONObject) {
                    String string;
                    String strOptString = "";
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (!TextUtils.isEmpty("")) {
                            O0Oo000 o0Oo000O000000o = OoO0o.O000000o(OoO0o.this);
                            String[] strArr = new String[3];
                            strArr[0] = "cmcc：";
                            strArr[1] = "getLoginInfo:";
                            strArr[2] = jSONObject == null ? "" : jSONObject.toString();
                            o0Oo000O000000o.O000000o(strArr);
                        }
                        if (jSONObject == null || TextUtils.isEmpty(jSONObject.toString())) {
                            OoO0o.O00000o(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CMCC 获得的手机授权码结果为空", "", Constant.VENDOR_CMCC, monitorStruct, ResultCode.MSG_GET_MASK_FAIL);
                            return;
                        }
                        String strOptString2 = null;
                        try {
                            string = jSONObject.getString(com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE);
                        } catch (JSONException e) {
                            com.mobile.auth.gatewayauth.utils.O0000Oo.O00000o0(ExecutorManager.getErrorInfoFromException(e));
                            O0Oo000.O000000o(OoO0o.O00000Oo(OoO0o.this)).O00000o("Cmcc GetLoginInfo failed!", ExecutorManager.getErrorInfoFromException(e));
                            string = null;
                        }
                        if (TextUtils.isEmpty(string)) {
                            OoO0o.O000000o(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CMCC 获得的手机授权码结果为空", string, Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_MASK_FAIL);
                            return;
                        }
                        if (!"103000".equals(string)) {
                            if (jSONObject.has("resultDesc")) {
                                strOptString = jSONObject.optString("resultDesc");
                            } else if (jSONObject.has("desc")) {
                                strOptString = jSONObject.optString("desc");
                            } else if (jSONObject.has("resultString")) {
                                strOptString = jSONObject.optString("resultString");
                            }
                            OoO0o.O00000Oo(OoO0o.this, requestCallback, string, strOptString, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_MASK_FAIL);
                            return;
                        }
                        if (jSONObject.has("desc") && jSONObject.has("securityphone") && "true".equals(jSONObject.optString("desc"))) {
                            strOptString2 = jSONObject.optString("securityphone");
                        }
                        monitorStruct.setCarrierTraceId(jSONObject.optString(ParamsConstants.Key.PARAM_TRACE_ID));
                        if (!TextUtils.isEmpty(strOptString2)) {
                            requestCallback.onSuccess(O000000o.C26198O000000o.O000000o().O00000o0(Constant.CMCC_PROTOCOL).O000000o(!TextUtils.isEmpty(OoO0o.O00000o0(OoO0o.this))).O00000oO(OoO0o.O00000o0(OoO0o.this)).O00000o(Constant.CMCC_PROTOCOL_URL).O000000o(strOptString2).O000000o());
                            monitorStruct.setPhoneNumber(strOptString2);
                            OoO0o.O000000o(OoO0o.this, string, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                        } else {
                            OoO0o.O00000o0(OoO0o.this, requestCallback, string, "CMCC 获得的手机授权码失败：" + jSONObject.toString(), string, Constant.VENDOR_CMCC, monitorStruct, ResultCode.MSG_GET_MASK_FAIL);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O00000o0() {
        try {
            this.O0000Oo0.O000000o();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000oO(final RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_TOKEN);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.O0000OoO ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            this.O0000Oo0.O000000o(this.O000000o, this.O00000Oo, new O00O00o() { // from class: com.mobile.auth.OoO0o.2
                @Override // com.mobile.auth.O00O00o
                public void O000000o(JSONObject jSONObject) {
                    String string;
                    String strOptString = "";
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (!TextUtils.isEmpty("")) {
                            O0Oo000 o0Oo000O00000o = OoO0o.O00000o(OoO0o.this);
                            String[] strArr = new String[3];
                            strArr[0] = "cmcc：";
                            strArr[1] = "getLoginToken:";
                            strArr[2] = jSONObject == null ? "" : jSONObject.toString();
                            o0Oo000O00000o.O000000o(strArr);
                        }
                        if (jSONObject == null || TextUtils.isEmpty(jSONObject.toString())) {
                            OoO0o.O0000OOo(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CMCC 获得的Token结果为空", "", Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        try {
                            string = jSONObject.getString(com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE);
                        } catch (JSONException e) {
                            com.mobile.auth.gatewayauth.utils.O0000Oo.O00000o0(ExecutorManager.getErrorInfoFromException(e));
                            O0Oo000.O000000o(OoO0o.O00000oO(OoO0o.this)).O00000o("Cmcc GetLoginToken failed!", ExecutorManager.getErrorInfoFromException(e));
                            string = null;
                        }
                        if (TextUtils.isEmpty(string)) {
                            OoO0o.O00000oO(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CMCC 获得的Token结果为空", string, Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        if (!"103000".equals(string)) {
                            if (jSONObject.has("resultDesc")) {
                                strOptString = jSONObject.optString("resultDesc");
                            } else if (jSONObject.has("desc")) {
                                strOptString = jSONObject.optString("desc");
                            } else if (jSONObject.has("resultString")) {
                                strOptString = jSONObject.optString("resultString");
                            }
                            OoO0o.O00000oo(OoO0o.this, requestCallback, string, strOptString, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        String strOptString2 = jSONObject.has("token") ? jSONObject.optString("token") : null;
                        monitorStruct.setCarrierTraceId(jSONObject.optString(ParamsConstants.Key.PARAM_TRACE_ID));
                        if (!TextUtils.isEmpty(strOptString2)) {
                            monitorStruct.setAccessCode(jSONObject.optString("token"));
                            OoO0o.O00000Oo(OoO0o.this, string, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                            requestCallback.onSuccess(O000000o.C26198O000000o.O000000o().O00000Oo(jSONObject.optString("token")).O000000o(!TextUtils.isEmpty(OoO0o.O00000o0(OoO0o.this))).O00000oO(OoO0o.O00000o0(OoO0o.this)).O000000o(System.currentTimeMillis() + C4559i.l.f11441c).O000000o());
                        } else {
                            OoO0o.O0000O0o(OoO0o.this, requestCallback, string, "CMCC 获得Token失败：" + jSONObject.toString(), string, Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000oo(final RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_AUTH_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.O0000OoO ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            this.O0000Oo0.O00000Oo(this.O000000o, this.O00000Oo, new O00O00o() { // from class: com.mobile.auth.OoO0o.3
                @Override // com.mobile.auth.O00O00o
                public void O000000o(JSONObject jSONObject) {
                    String string;
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (jSONObject == null || TextUtils.isEmpty(jSONObject.toString())) {
                            OoO0o.O0000Ooo(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常", "", Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        if (!TextUtils.isEmpty("")) {
                            OoO0o.O00000oo(OoO0o.this).O000000o("cmcc：", "getAccessCode:", jSONObject.toString());
                        }
                        String strOptString = null;
                        try {
                            string = jSONObject.getString(com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE);
                            try {
                                strOptString = jSONObject.optString("resultDesc");
                            } catch (JSONException e) {
                                e = e;
                                OoO0o.O0000O0o(OoO0o.this).O00000o("CMCCValidManager init exception:", ExecutorManager.getErrorInfoFromException(e));
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            string = null;
                        }
                        String strOptString2 = strOptString;
                        String str = string;
                        monitorStruct.setCarrierTraceId(jSONObject.optString(ParamsConstants.Key.PARAM_TRACE_ID));
                        if (TextUtils.isEmpty(str)) {
                            OoO0o.O0000Oo0(OoO0o.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CMCC 获得验证token为空", str, Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        if (!"103000".equals(str)) {
                            if (TextUtils.isEmpty(strOptString2) && jSONObject.has("desc")) {
                                strOptString2 = jSONObject.optString("desc");
                            } else if (TextUtils.isEmpty(strOptString2) && jSONObject.has("resultString")) {
                                strOptString2 = jSONObject.optString("resultString");
                            }
                            OoO0o.O0000Oo(OoO0o.this, requestCallback, str, strOptString2, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        if (jSONObject.has("token")) {
                            String strOptString3 = jSONObject.optString("token");
                            if (!TextUtils.isEmpty(strOptString3)) {
                                monitorStruct.setAccessCode(strOptString3);
                                OoO0o.O00000o0(OoO0o.this, str, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                                requestCallback.onSuccess(O000000o.C26198O000000o.O000000o().O00000Oo(strOptString3).O000000o(!TextUtils.isEmpty(OoO0o.O00000o0(OoO0o.this))).O00000oO(OoO0o.O00000o0(OoO0o.this)).O000000o(System.currentTimeMillis() + C4559i.l.f11441c).O000000o());
                                return;
                            }
                        }
                        OoO0o.O0000OoO(OoO0o.this, requestCallback, str, strOptString2, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
