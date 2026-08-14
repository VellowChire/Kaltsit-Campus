package com.mobile.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.utils.Constants;
import com.ali.user.open.core.util.ParamsConstants;
import com.cmic.sso.sdk.C11513a;
import com.cmic.sso.sdk.C11514b;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O00O0O0o {

    @SuppressLint({"StaticFieldLeak"})
    private static O00O0O0o O00000o0;
    private final Context O00000Oo;
    private final Object O00000o = new Object();
    private final O00o0000 O000000o = O00o0000.O000000o();

    private O00O0O0o(Context context) {
        this.O00000Oo = context.getApplicationContext();
    }

    public static O00O0O0o O000000o(Context context) {
        if (O00000o0 == null) {
            synchronized (O00O0O0o.class) {
                try {
                    if (O00000o0 == null) {
                        O00000o0 = new O00O0O0o(context);
                    }
                } finally {
                }
            }
        }
        return O00000o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void O000000o(C11513a c11513a, O00O0OOo o00O0OOo, String str, String str2, JSONObject jSONObject) {
        JSONObject jSONObjectO00000Oo;
        JSONException jSONException;
        String str3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject2;
        if ("103000".equals(str)) {
            String strOptString3 = jSONObject.optString("resultdata");
            String string = TextUtils.isEmpty(strOptString3) ? jSONObject.toString() : O0O00o.O00000Oo(c11513a.m55685a(C11514b.a.f52460a), strOptString3, c11513a.m55685a(C11514b.a.f52461b));
            JSONObject jSONObject3 = null;
            String strOptString4 = null;
            try {
                jSONObject2 = new JSONObject(string);
                try {
                    strOptString = jSONObject2.optString("phonescrip");
                } catch (JSONException e) {
                    e = e;
                    strOptString = null;
                    strOptString2 = null;
                }
            } catch (JSONException e2) {
                jSONException = e2;
                str3 = null;
                strOptString = null;
                strOptString2 = null;
            }
            try {
                strOptString2 = jSONObject2.optString("securityphone");
            } catch (JSONException e3) {
                e = e3;
                strOptString2 = null;
                jSONObject3 = jSONObject2;
                jSONException = e;
                str3 = strOptString2;
                jSONException.printStackTrace();
                jSONObject2 = jSONObject3;
                strOptString4 = str3;
                String str4 = strOptString2;
                String str5 = strOptString;
                O0O0O.O00000Oo("AuthnBusiness", "securityPhone  = " + str4);
                c11513a.m55682a("openId", strOptString4);
                c11513a.m55682a("phonescrip", str5);
                c11513a.m55682a("securityphone", str4);
                if (jSONObject2 != null) {
                }
            }
            try {
                strOptString4 = jSONObject2.optString("openId");
                if (TextUtils.isEmpty(strOptString4)) {
                    strOptString4 = jSONObject2.optString("pcid");
                }
                O0OO0O.O000000o("securityphone", strOptString2);
            } catch (JSONException e4) {
                jSONException = e4;
                str3 = strOptString4;
                jSONObject3 = jSONObject2;
                jSONException.printStackTrace();
                jSONObject2 = jSONObject3;
                strOptString4 = str3;
            }
            String str42 = strOptString2;
            String str52 = strOptString;
            O0O0O.O00000Oo("AuthnBusiness", "securityPhone  = " + str42);
            c11513a.m55682a("openId", strOptString4);
            c11513a.m55682a("phonescrip", str52);
            c11513a.m55682a("securityphone", str42);
            if (jSONObject2 != null) {
                O0O0O.O000000o("AuthnBusiness", "返回103000，但是数据解析出错");
                o00O0OOo.O000000o(String.valueOf(102223), "数据解析异常", c11513a, O00O0Oo0.O000000o(String.valueOf(102223), "数据解析异常"));
                return;
            }
            if (!c11513a.m55691b("isRisk", false)) {
                O0O0o0.O000000o(this.O00000Oo, str52, Long.parseLong(jSONObject2.optString("scripExpiresIn", "0")), c11513a.m55690b("scripKey", ""), c11513a.m55690b("scripType", ""));
            }
            if (c11513a.m55692c("logintype") != 3) {
                if (!c11513a.m55691b("isRisk", false)) {
                    o00O0OOo.O000000o(str, str2, c11513a, jSONObject2);
                    return;
                }
                c11513a.m55683a("isRisk", false);
                c11513a.m55683a("isGotScrip", true);
                O00000Oo(c11513a, o00O0OOo);
                return;
            }
            jSONObjectO00000Oo = O00O0Oo0.O000000o(str42);
        } else {
            if (c11513a.m55692c("logintype") != 3) {
                o00O0OOo.O000000o(str, str2, c11513a, jSONObject);
                return;
            }
            jSONObjectO00000Oo = O00O0Oo0.O00000Oo(str, str2);
        }
        o00O0OOo.O000000o(str, "true", c11513a, jSONObjectO00000Oo);
    }

    private boolean O000000o(C11513a c11513a) {
        boolean zO000000o;
        synchronized (this.O00000o) {
            try {
                zO000000o = O0O0o0.O000000o(c11513a);
                if (zO000000o) {
                    c11513a.m55682a("securityphone", O0OO0O.O00000Oo("securityphone", ""));
                    if (3 != c11513a.m55692c("logintype")) {
                        String strO000000o = O0O0o0.O000000o(this.O00000Oo);
                        StringBuilder sb = new StringBuilder();
                        sb.append("解密phoneScript ");
                        sb.append(!TextUtils.isEmpty(strO000000o));
                        O0O0O.O00000Oo("AuthnBusiness", sb.toString());
                        if (TextUtils.isEmpty(strO000000o)) {
                            zO000000o = false;
                        } else {
                            c11513a.m55682a("phonescrip", strO000000o);
                        }
                        O0O0o0.O000000o(true, false);
                    }
                }
                c11513a.m55683a("isCacheScrip", zO000000o);
                O0O0O.O00000Oo("AuthnBusiness", "isCachePhoneScrip = " + zO000000o);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c11513a.m55692c("networktype") == 2) {
            return zO000000o;
        }
        return true;
    }

    private void O00000Oo(C11513a c11513a) {
        String packageName = this.O00000Oo.getPackageName();
        String strO000000o = O0O0OO0.O000000o(O0Oo0o0.O000000o(this.O00000Oo, packageName));
        c11513a.m55682a("apppackage", packageName);
        c11513a.m55682a("appsign", strO000000o);
    }

    private void O00000Oo(final C11513a c11513a, final O00O0OOo o00O0OOo) {
        String str;
        O0O0O.O00000Oo("AuthnBusiness", "getScripAndToken start");
        boolean zM55691b = c11513a.m55691b("isGotScrip", false);
        O0O0O.O00000Oo("AuthnBusiness", "isGotScrip = " + zM55691b);
        if (!zM55691b) {
            O00000Oo(c11513a);
            if (!c11513a.m55691b("isCacheScrip", false)) {
                O00000o0(c11513a);
                if (c11513a.m55692c("networktype") == 3 && c11513a.m55692c("logintype") != 3) {
                    c11513a.m55683a("isRisk", true);
                }
            }
            if (c11513a.m55692c("logintype") == 1) {
                str = BasicPushStatus.SUCCESS_CODE;
            } else if (c11513a.m55692c("logintype") == 0) {
                str = "50";
            }
            c11513a.m55682a("userCapaid", str);
        }
        this.O000000o.O000000o(c11513a, new O00o0() { // from class: com.mobile.auth.O00O0O0o.1
            @Override // com.mobile.auth.O00o0
            public void O000000o(String str2, String str3, JSONObject jSONObject) {
                O00O0O0o.this.O000000o(c11513a, o00O0OOo, str2, str3, jSONObject);
            }
        });
    }

    private void O00000o0(C11513a c11513a) {
        byte[] bytes = new byte[0];
        if (c11513a.m55691b("use2048PublicKey", false)) {
            O0O0O.O000000o("AuthnBusiness", "使用2048公钥对应的对称秘钥生成方式");
            bytes = O0O00o.O000000o();
        } else {
            O0O0O.O000000o("AuthnBusiness", "使用1024公钥对应的对称秘钥生成方式");
            try {
                bytes = UUID.randomUUID().toString().substring(0, 16).getBytes(SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        byte[] bArrO000000o = O0O00o.O000000o();
        c11513a.m55684a(C11514b.a.f52460a, bytes);
        c11513a.m55684a(C11514b.a.f52461b, bArrO000000o);
        c11513a.m55682a(Constants.AUTH_TYPE, "3");
    }

    public void O000000o(C11513a c11513a, O00O0OOo o00O0OOo) {
        if (O0O0OO.O000000o(c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID))) {
            return;
        }
        O0O0O.O00000Oo("AuthnBusiness", "LoginCheck method start");
        if (!O000000o(c11513a)) {
            o00O0OOo.O000000o("102103", "无数据网络", c11513a, null);
            return;
        }
        O0O0O.O00000Oo("AuthnBusiness", "LoginCheck method start");
        int iM55692c = c11513a.m55692c("logintype");
        if (!c11513a.m55691b("isCacheScrip", false)) {
            O00000Oo(c11513a, o00O0OOo);
            return;
        }
        String strM55690b = c11513a.m55690b("securityphone", "");
        if (iM55692c == 3) {
            o00O0OOo.O000000o("103000", "true", c11513a, O00O0Oo0.O000000o(strM55690b));
        } else {
            O00000Oo(c11513a, o00O0OOo);
        }
    }
}
