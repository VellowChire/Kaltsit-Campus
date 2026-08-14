package com.unicom.online.account.shield;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.auth.OO0O00o;
import com.mobile.auth.OO0O0O;
import com.mobile.auth.OO0O0o0;
import com.mobile.auth.OO0o0;
import com.mobile.auth.OO0o00;
import com.mobile.auth.OO0o000;
import com.mobile.auth.OOO00O0;
import com.mobile.auth.OOO00Oo;
import com.mobile.auth.OOO0OO0;
import com.mobile.auth.OOO0o00;
import com.mobile.auth.OOO0oO;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.oOo00;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.unionpay.tsmservice.mini.data.Constant;
import java.net.URLDecoder;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class UniAccountHelper {
    public static final int CU_GET_TOKEN_IT = 2;
    private static final int SUCCESS = 100;
    private static volatile UniAccountHelper s_instance;
    private Context mContext = null;

    private UniAccountHelper() {
    }

    public static /* synthetic */ boolean access$000(UniAccountHelper uniAccountHelper) {
        try {
            return uniAccountHelper.getUseCacheFlag();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static /* synthetic */ Context access$100(UniAccountHelper uniAccountHelper) {
        try {
            return uniAccountHelper.mContext;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private void cuPreGetToken(int i, final int i2, final String str, final ResultListener resultListener) {
        try {
            Context context = this.mContext;
            if (context == null) {
                initFail(i2, resultListener, "sdk未初始化");
                return;
            }
            if (!oOo00.O00000o(context.getApplicationContext())) {
                initFail(i2, resultListener, "数据网络未开启");
                return;
            }
            if (getUseCacheFlag()) {
                oOo00.O000000o();
                String strO000000o = oOo00.O000000o(this.mContext, "type".concat(String.valueOf(i2)), str);
                if (OO0O0O.O00000oO(strO000000o).booleanValue()) {
                    try {
                        JSONObject jSONObject = new JSONObject(strO000000o);
                        int i3 = jSONObject.getInt(Constant.KEY_RESULT_CODE);
                        jSONObject.getInt("type");
                        long j = jSONObject.getJSONObject("resultData").getLong(AtomString.ATOM_EXT_exp);
                        if (i3 == 100 && j > System.currentTimeMillis()) {
                            resultListener.onResult(strO000000o);
                            return;
                        }
                    } catch (Exception unused) {
                    }
                }
                oOo00.O000000o();
                oOo00.O00000oO(this.mContext);
            }
            oOo00.O000000o();
            if (!oOo00.O000000o(this.mContext)) {
                initFail(i2, resultListener, "操作频繁,请稍后再试");
                return;
            }
            if (!str.equals("cuPreGetToken")) {
                initFail(i2, resultListener, "sdk参数错误");
                return;
            }
            if (i2 != 2) {
                initFail(i2, resultListener, "sdk type 参数错误");
                return;
            }
            oOo00 ooo00O000000o = oOo00.O000000o();
            OO0O0o0 oO0O0o0 = new OO0O0o0() { // from class: com.unicom.online.account.shield.UniAccountHelper.1
                @Override // com.mobile.auth.OO0O0o0
                public void onResult(String str2) {
                    try {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            OO0O0O.O00000o(jSONObject2.optString("seq"));
                            int i4 = jSONObject2.getInt(Constant.KEY_RESULT_CODE);
                            jSONObject2.getString("resultMsg");
                            if (i4 == 100) {
                                JSONObject jSONObject3 = jSONObject2.getJSONObject("resultData");
                                OO0O0O.O00000Oo(jSONObject3.optString("fakeMobile"));
                                OO0O0O.O00000o0(jSONObject3.optString("accessCode"));
                                OO0O0O.O00000Oo(jSONObject3.getLong(AtomString.ATOM_EXT_exp));
                                OO0O0O.O000000o(System.currentTimeMillis());
                                String strOptString = jSONObject2.optString(ProtocolConst.KEY_OPERATOR);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    OO0O0O.O000000o(strOptString);
                                }
                                if (UniAccountHelper.access$000(UniAccountHelper.this)) {
                                    oOo00.O000000o();
                                    oOo00.O00000oO(UniAccountHelper.access$100(UniAccountHelper.this));
                                    oOo00.O000000o();
                                    oOo00.O000000o(UniAccountHelper.access$100(UniAccountHelper.this), "type" + i2, str, jSONObject2.toString());
                                }
                                oOo00.O000000o();
                                oOo00.O00000Oo(UniAccountHelper.access$100(UniAccountHelper.this));
                            } else {
                                oOo00.O000000o();
                                oOo00.O00000o0(UniAccountHelper.access$100(UniAccountHelper.this));
                            }
                            resultListener.onResult(jSONObject2.toString());
                        } catch (JSONException unused2) {
                            OO0O00o.O000000o();
                        }
                    } catch (Throwable th) {
                        ExceptionProcessor.processException(th);
                    }
                }
            };
            if (ooo00O000000o.O000000o != null && !TextUtils.isEmpty(OOO0oO.O00000o0()) && !TextUtils.isEmpty(OOO0oO.O00000o())) {
                OOO0o00.O00000Oo();
                OOO0o00.O00000o0("cuPreGetToken");
                OOO0o00.O00000o0();
                OOO0oO.O00000Oo(i);
                OO0o000 oO0o000 = new OO0o000();
                Context context2 = ooo00O000000o.O000000o;
                OO0o00 oO0o00 = new OO0o00();
                oO0o000.O00000Oo = oO0o00;
                oO0o00.O000000o = oO0O0o0;
                try {
                    oO0o000.O000000o.schedule(new Runnable() { // from class: com.mobile.auth.OO0o000.1
                        final /* synthetic */ int O000000o;

                        public RunnableC167961(final int i22) {
                            i = i22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                synchronized (OO0o000.this) {
                                    try {
                                        OO0o00 oO0o002 = OO0o000.this.O00000Oo;
                                        if (oO0o002 != null) {
                                            oO0o002.O000000o(i, 410000, "请求超时", "", "");
                                            OO0o000 oO0o0002 = OO0o000.this;
                                            oO0o0002.O00000Oo = null;
                                            OO0o000.O000000o(oO0o0002);
                                        }
                                    } finally {
                                    }
                                }
                            } catch (Throwable th) {
                                ExceptionProcessor.processException(th);
                            }
                        }
                    }, i, TimeUnit.MILLISECONDS);
                    OO0o000.C167972 c167972 = new OO0o0() { // from class: com.mobile.auth.OO0o000.2
                        public C167972() {
                        }

                        @Override // com.mobile.auth.OO0o0
                        public final void O000000o(int i4, int i5, String str2) {
                            String str3;
                            try {
                                synchronized (OO0o000.this) {
                                    if (OO0o000.this.O00000Oo == null) {
                                        return;
                                    }
                                    if (i5 == 1) {
                                        try {
                                            JSONObject jSONObject2 = new JSONObject(str2);
                                            int iOptInt = jSONObject2.optInt("code");
                                            String strOptString = jSONObject2.optString("msg");
                                            String strOptString2 = jSONObject2.optString("data");
                                            String strOptString3 = jSONObject2.optString("seq");
                                            if (iOptInt == 100) {
                                                String strO000000o2 = OOO0o00.O000000o();
                                                String strDecode = URLDecoder.decode(OOO0o00.O00000Oo(strOptString2, strO000000o2.substring(0, 16), strO000000o2.substring(16, 32)), "UTF-8");
                                                if (TextUtils.isEmpty(strDecode)) {
                                                    OOO0OO0.O00000Oo("\nmsg=" + strOptString + "\ndata=" + strOptString2 + "\nseq=" + strOptString3 + "\n");
                                                    OO0o000.this.O00000Oo.O000000o(i4, 410002, "数据异常", strOptString2, strOptString3);
                                                } else {
                                                    OOO0OO0.O00000Oo("\nmsg=" + strOptString + "\ncontent=" + strDecode + "\nseq=" + strOptString3 + "\n");
                                                    OO0o00 oO0o002 = OO0o000.this.O00000Oo;
                                                    try {
                                                        if (oO0o002.O000000o != null) {
                                                            JSONObject jSONObject3 = new JSONObject();
                                                            jSONObject3.put(Constant.KEY_RESULT_CODE, 100);
                                                            jSONObject3.put("resultMsg", strOptString);
                                                            jSONObject3.put("seq", strOptString3);
                                                            if (TextUtils.isEmpty(strDecode)) {
                                                                jSONObject3.put("resultData", "");
                                                            } else {
                                                                try {
                                                                    jSONObject3.put("resultData", new JSONObject(strDecode));
                                                                } catch (JSONException unused2) {
                                                                    jSONObject3.put("resultData", strDecode);
                                                                }
                                                            }
                                                            oO0o002.O000000o.onResult(jSONObject3.toString());
                                                            oO0o002.O000000o = null;
                                                        }
                                                    } catch (Exception unused3) {
                                                        OOO0OO0.O00000Oo();
                                                    }
                                                }
                                            } else {
                                                if (iOptInt != -2 || TextUtils.isEmpty(OOO0oO.O00000oo())) {
                                                    str3 = strOptString;
                                                } else {
                                                    str3 = strOptString + "apn is " + OOO0oO.O00000oo();
                                                }
                                                OOO0OO0.O00000Oo("\nmsg=" + str3 + "\ndata=" + strOptString2 + "\nseq=" + strOptString3 + "\n");
                                                OO0o000.this.O00000Oo.O000000o(i4, iOptInt, str3, strOptString2, strOptString3);
                                            }
                                        } catch (Exception e) {
                                            OOO0OO0.O00000Oo("\nresponse=" + str2 + "\n");
                                            OO0o000.this.O00000Oo.O000000o(i4, 410002, "异常" + e.getMessage(), str2, "");
                                        }
                                    } else {
                                        OOO0OO0.O00000Oo("\nresponse=" + str2 + "\n");
                                        OO0o000.this.O00000Oo.O000000o(i4, i5, str2, "", "seqAndroidEmpty");
                                    }
                                    OO0o000 oO0o0002 = OO0o000.this;
                                    oO0o0002.O00000Oo = null;
                                    OO0o000.O000000o(oO0o0002);
                                }
                            } catch (Throwable th) {
                                ExceptionProcessor.processException(th);
                            }
                        }
                    };
                    OOO0OO0.O00000o0("\n■★■★■★■★■★■★■★■★■★■\nrequestPreCheck()\n■★■★■★■★■★■★■★■★■★■\n");
                    try {
                        int iO00000Oo = OOO0o00.O00000Oo(context2.getApplicationContext());
                        OOO0oO.O00000o0(iO00000Oo);
                        OOO0OO0.O00000o0("-1=NULL; 0=流量; 1=双开; 2=WIFI; networkType = ".concat(String.valueOf(iO00000Oo)));
                        if (iO00000Oo == 1) {
                            OOO00Oo.O000000o().O000000o(context2, new OOO00Oo.O000000o() { // from class: com.mobile.auth.OO0o000.3
                                final /* synthetic */ long O000000o;
                                final /* synthetic */ Context O00000Oo;
                                final /* synthetic */ OO0o0 O00000o;
                                final /* synthetic */ int O00000o0;

                                public C167983(long j2, Context context22, final int i22, OO0o0 c1679722) {
                                    j = j2;
                                    context = context22;
                                    i = i22;
                                    oO0o0 = c1679722;
                                }

                                @Override // com.mobile.auth.OOO00Oo.O000000o
                                public final void O000000o(boolean z, Object obj) {
                                    try {
                                        if (!z) {
                                            oO0o0.O000000o(i, 410003, "无法切换至数据网络");
                                        } else {
                                            OOO0OO0.O00000o0("selectDataChannel:".concat(String.valueOf(System.currentTimeMillis() - j)));
                                            OO0o000.this.O000000o(context, i, obj, oO0o0);
                                        }
                                    } catch (Throwable th) {
                                        ExceptionProcessor.processException(th);
                                    }
                                }
                            });
                            return;
                        } else if (iO00000Oo == 0) {
                            oO0o000.O000000o(context22, i22, null, c1679722);
                            return;
                        } else {
                            c1679722.O000000o(i22, 410004, "数据网络未开启");
                            return;
                        }
                    } catch (Exception e) {
                        OOO0OO0.O00000Oo();
                        c1679722.O000000o(i22, 410005, "网络判断异常" + e.getMessage());
                        return;
                    }
                } catch (Exception unused2) {
                    OOO0OO0.O00000Oo();
                    return;
                }
            }
            oOo00.O000000o(i22, oO0O0o0, "sdk未初始化");
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    private String getHostName() {
        try {
            oOo00.O000000o();
            return oOo00.O00000o();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static UniAccountHelper getInstance() {
        try {
            if (s_instance == null) {
                synchronized (UniAccountHelper.class) {
                    try {
                        if (s_instance == null) {
                            s_instance = new UniAccountHelper();
                        }
                    } finally {
                    }
                }
            }
            return s_instance;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private String getSdkVersion() {
        try {
            oOo00.O000000o();
            return oOo00.O00000Oo();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private boolean getUseCacheFlag() {
        try {
            return OOO00O0.O000000o;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    private void initFail(int i, ResultListener resultListener, String str) {
        try {
            OO0O00o.O000000o("type:" + i + "\nmsg:" + str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constant.KEY_RESULT_CODE, 410021);
                jSONObject.put("resultMsg", str);
                jSONObject.put("resultData", "");
                jSONObject.put("seq", "");
                if (resultListener != null) {
                    resultListener.onResult(jSONObject.toString());
                }
            } catch (Exception unused) {
                OO0O00o.O000000o();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    private UniAccountHelper initHostName(String str) {
        try {
            oOo00.O000000o();
            if (oOo00.O00000Oo(str)) {
                return s_instance;
            }
            OO0O00o.O000000o("初始化参数错误");
            return null;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private UniAccountHelper setUseCacheFlag(boolean z) {
        try {
            OOO00O0.O000000o = z;
            return s_instance;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public String cuDebugInfo(String str) {
        try {
            return this.mContext == null ? "sdk 未初始化, context 为空" : oOo00.O000000o().O000000o(str);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public void cuGetToken(int i, ResultListener resultListener) {
        try {
            cuPreGetToken(i, 2, "cuPreGetToken", resultListener);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public UniAccountHelper init(Context context, String str) {
        try {
            return init(context, str, false);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public UniAccountHelper init(Context context, String str, boolean z) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
                    this.mContext = context.getApplicationContext();
                    oOo00 ooo00O000000o = oOo00.O000000o();
                    OOO0o00.O00000Oo();
                    OOO0o00.O00000o0("cuPreGetToken");
                    OOO0o00.O00000o0();
                    try {
                        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
                            OOO0OO0.O00000oO("初始化参数不能为空");
                        } else {
                            OOO00O0.O000000o = false;
                            ooo00O000000o.O000000o = context.getApplicationContext();
                            OOO0oO.O00000Oo(str);
                            OOO0oO.O00000o0(str);
                            OOO0oO.O00000oo(OOO0o00.O00000o0(ooo00O000000o.O000000o));
                            OOO0oO.O00000oO();
                            OOO0OO0.O00000o0("backupIp=" + OOO0oO.O000000o);
                            oOo00.O00000Oo("ali.wosms.cn");
                            oOo00.O00000oo();
                            oOo00.O00000o0();
                        }
                    } catch (Exception unused) {
                        OOO0OO0.O00000Oo();
                    }
                    OO0O0O.O000000o = str;
                    setLogEnable(false);
                    return s_instance;
                }
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
                return null;
            }
        }
        OO0O00o.O000000o("初始化参数不能为空");
        return null;
    }

    public void releaseNetwork() {
        try {
            oOo00.O000000o();
            oOo00.O0000O0o();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public UniAccountHelper setApiKey(Context context, String str) {
        try {
            return setAppid(context, str);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public UniAccountHelper setAppid(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.mContext = context.getApplicationContext();
                    oOo00 ooo00O000000o = oOo00.O000000o();
                    try {
                        ooo00O000000o.O000000o = context.getApplicationContext();
                        OOO0oO.O00000Oo(str);
                        OOO0oO.O00000oo(OOO0o00.O00000o0(ooo00O000000o.O000000o));
                    } catch (Exception unused) {
                        OOO0OO0.O00000Oo();
                    }
                    OO0O0O.O000000o = str;
                    return s_instance;
                }
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
                return null;
            }
        }
        OO0O00o.O000000o("初始化参数不能为空");
        return null;
    }

    public UniAccountHelper setCertFingerType(String str) {
        try {
            if (!str.equalsIgnoreCase("MD5") && !str.equalsIgnoreCase("SHA1") && !str.equalsIgnoreCase("SHA256") && !str.equalsIgnoreCase("sm3")) {
                return null;
            }
            OOO00O0.O00000Oo = str.toLowerCase();
            return s_instance;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public void setLogEnable(boolean z) {
        try {
            OO0O00o.O000000o(z);
            oOo00.O000000o();
            oOo00.O000000o(z);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
