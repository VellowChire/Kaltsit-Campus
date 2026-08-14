package com.mobile.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.utils.Constants;
import com.ali.user.open.core.util.ParamsConstants;
import com.cmic.sso.sdk.C11513a;
import com.cmic.sso.sdk.C11515c;
import com.mobile.auth.O0OOO00;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.unionpay.tsmservice.mini.data.Constant;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O00O00o0 {

    @SuppressLint({"StaticFieldLeak"})
    private static O00O00o0 O00000o0;
    private final O00O0O0o O000000o;
    private final Context O00000Oo;
    private long O00000o = 8000;
    private final Handler O00000oO;
    private String O00000oo;
    private final C11515c O0000O0o;

    public class O000000o implements Runnable {
        private final C11513a O00000Oo;

        public O000000o(C11513a c11513a) {
            this.O00000Oo = c11513a;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectO000000o = (O0OOOOO.O000000o(O00O00o0.this.O00000Oo).O000000o() || !this.O00000Oo.m55691b("doNetworkSwitch", false)) ? O00O0Oo0.O000000o("200023", SsrErrorConstant.MSG_SSRE_LOGIN_TIMEOUT) : O00O0Oo0.O000000o("102508", "数据网络切换失败");
            O00O00o0.this.O000000o(jSONObjectO000000o.optString(Constant.KEY_RESULT_CODE, "200023"), jSONObjectO000000o.optString("desc", SsrErrorConstant.MSG_SSRE_LOGIN_TIMEOUT), this.O00000Oo, jSONObjectO000000o);
        }
    }

    private O00O00o0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.O00000Oo = applicationContext;
        this.O00000oO = new Handler(applicationContext.getMainLooper());
        this.O000000o = O00O0O0o.O000000o(applicationContext);
        O0OOOOO.O000000o(applicationContext);
        O0OO0O.O000000o(applicationContext);
        O0OO00O.O000000o(applicationContext);
        this.O0000O0o = new C11515c();
        O0OOO00.O000000o(new O0OOO00.O000000o() { // from class: com.mobile.auth.O00O00o0.1
            @Override // com.mobile.auth.O0OOO00.O000000o
            public void O000000o() {
                String strO00000Oo = O0OO0O.O00000Oo("AID", "");
                O0O0O.O00000Oo("AuthnHelper", "aid = " + strO00000Oo);
                if (TextUtils.isEmpty(strO00000Oo)) {
                    O00O00o0.this.O00000Oo();
                }
                O0O0O.O00000Oo("AuthnHelper", O0O0O0o.O000000o(O00O00o0.this.O00000Oo, true) ? "生成androidkeystore成功" : "生成androidkeystore失败");
            }
        });
    }

    private C11513a O000000o(O00O00o o00O00o) {
        C11513a c11513a = new C11513a(64);
        String strO00000o0 = OO0oO.O00000o0();
        c11513a.m55679a(new O0O000o());
        c11513a.m55682a(ParamsConstants.Key.PARAM_TRACE_ID, strO00000o0);
        O0O0O.O000000o(ParamsConstants.Key.PARAM_TRACE_ID, strO00000o0);
        if (o00O00o != null) {
            O0O0OO.O000000o(strO00000o0, o00O00o);
        }
        return c11513a;
    }

    public static O00O00o0 O000000o(Context context) {
        if (O00000o0 == null) {
            synchronized (O00O00o0.class) {
                try {
                    if (O00000o0 == null) {
                        O00000o0 = new O00O00o0(context);
                    }
                } finally {
                }
            }
        }
        return O00000o0;
    }

    private void O000000o(final Context context, final String str, final C11513a c11513a) {
        O0OOO00.O000000o(new O0OOO00.O000000o() { // from class: com.mobile.auth.O00O00o0.8
            @Override // com.mobile.auth.O0OOO00.O000000o
            public void O000000o() {
                if ("200023".equals(str)) {
                    SystemClock.sleep(10000L);
                }
                new O0O00o0().O000000o(context, str, c11513a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O000000o(C11513a c11513a, final O000000o o000000o) {
        this.O000000o.O000000o(c11513a, new O00O0OOo() { // from class: com.mobile.auth.O00O00o0.5
            @Override // com.mobile.auth.O00O0OOo
            public void O000000o(String str, String str2, C11513a c11513a2, JSONObject jSONObject) {
                O00O00o0.this.O00000oO.removeCallbacks(o000000o);
                O00O00o0.this.O000000o(str, str2, c11513a2, jSONObject);
            }
        });
    }

    public static void O000000o(boolean z) {
        O0O0O.O000000o(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean O000000o(C11513a c11513a, String str, String str2, String str3, int i, O00O00o o00O00o) {
        try {
            O000o o000oO000000o = O00O000o.O000000o(this.O00000Oo).O000000o();
            O0O0O.O00000Oo("AuthnHelper", "umcConfigBean = " + o000oO000000o.toString());
            c11513a.m55678a(o000oO000000o);
            c11513a.m55683a("use2048PublicKey", "rsa2048".equals(this.O00000oo));
            c11513a.m55681a("systemStartTime", SystemClock.elapsedRealtime());
            c11513a.m55682a("starttime", O0OOO0.O000000o());
            c11513a.m55682a("loginMethod", str3);
            c11513a.m55682a("appkey", str2);
            c11513a.m55682a("appid", str);
            c11513a.m55682a("timeOut", String.valueOf(this.O00000o));
            boolean zO000000o = O0OO0Oo.O000000o(this.O00000Oo);
            O00O0o00.O000000o().O000000o(this.O00000Oo, zO000000o);
            String strO00000Oo = O0OO00O.O000000o().O00000Oo();
            String strO000000o = O0OO00O.O000000o().O000000o(zO000000o);
            String strO000000o2 = O0OO00O.O000000o().O000000o(strO000000o, zO000000o);
            O0OO00O.O000000o().O000000o(c11513a);
            c11513a.m55682a(ProtocolConst.KEY_OPERATOR, strO000000o);
            c11513a.m55682a("operatortype", strO000000o2);
            c11513a.m55680a("logintype", i);
            O0O0O.O00000Oo("AuthnHelper", "subId = " + strO00000Oo);
            if (!TextUtils.isEmpty(strO00000Oo)) {
                O0O0O.O000000o("AuthnHelper", "使用subId作为缓存key = " + strO00000Oo);
                c11513a.m55682a("scripType", "subid");
                c11513a.m55682a("scripKey", strO00000Oo);
            } else if (!TextUtils.isEmpty(strO000000o)) {
                O0O0O.O000000o("AuthnHelper", "使用operator作为缓存key = " + strO000000o);
                c11513a.m55682a("scripType", ProtocolConst.KEY_OPERATOR);
                c11513a.m55682a("scripKey", strO000000o);
            }
            int iO000000o = O0OO0Oo.O000000o(this.O00000Oo, zO000000o, c11513a);
            c11513a.m55680a("networktype", iO000000o);
            if (!zO000000o) {
                c11513a.m55682a(Constants.AUTH_TYPE, String.valueOf(0));
                O000000o("200010", "无法识别sim卡或没有sim卡", c11513a, null);
                return false;
            }
            if (o00O00o == null) {
                O000000o("102203", "listener不能为空", c11513a, null);
                return false;
            }
            if (o000oO000000o.O0000O0o()) {
                O000000o("200082", "服务器繁忙，请稍后重试", c11513a, null);
                return false;
            }
            if (TextUtils.isEmpty(str == null ? "" : str.trim())) {
                O000000o("102203", "appId 不能为空", c11513a, null);
                return false;
            }
            if (TextUtils.isEmpty(str2 == null ? "" : str2.trim())) {
                O000000o("102203", "appkey不能为空", c11513a, null);
                return false;
            }
            if (iO000000o == 0) {
                O000000o("102101", "未检测到网络", c11513a, null);
                return false;
            }
            if ("2".equals(strO000000o2) && o000oO000000o.O00000oo()) {
                O000000o("200082", "服务器繁忙，请稍后重试", c11513a, null);
                return false;
            }
            if (!"3".equals(strO000000o2) || !o000oO000000o.O00000oO()) {
                return true;
            }
            O000000o("200082", "服务器繁忙，请稍后重试", c11513a, null);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O00000Oo() {
        String str = "%" + OO0oO.O00000Oo();
        O0O0O.O00000Oo("AuthnHelper", "generate aid = " + str);
        O0OO0O.O000000o("AID", str);
    }

    public void O000000o() {
        try {
            O0O0o0.O000000o(true, true);
            O0O0O.O00000Oo("AuthnHelper", "删除scrip");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void O000000o(long j) {
        this.O00000o = j;
    }

    public void O000000o(String str, String str2, C11513a c11513a, JSONObject jSONObject) {
        final JSONObject jSONObjectO000000o;
        try {
            String strM55689b = c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID);
            if (O0O0OO.O000000o(strM55689b)) {
                return;
            }
            synchronized (this) {
                try {
                    final O00O00o o00O00oO00000o0 = O0O0OO.O00000o0(strM55689b);
                    O0O0OO.O00000Oo(strM55689b);
                    if (o00O00oO00000o0 == null) {
                        return;
                    }
                    c11513a.m55681a("systemEndTime", SystemClock.elapsedRealtime());
                    c11513a.m55682a("endtime", O0OOO0.O000000o());
                    int iM55692c = c11513a.m55692c("logintype");
                    if (jSONObject == null) {
                        jSONObject = O00O0Oo0.O000000o(str, str2);
                    }
                    if (iM55692c == 3) {
                        jSONObjectO000000o = O00O0Oo0.O000000o(str, c11513a, jSONObject);
                        this.O0000O0o.m55693a();
                    } else {
                        jSONObjectO000000o = O00O0Oo0.O000000o(str, str2, c11513a, jSONObject);
                    }
                    jSONObjectO000000o.put("scripExpiresIn", String.valueOf(O0O0o0.O000000o()));
                    this.O00000oO.post(new Runnable() { // from class: com.mobile.auth.O00O00o0.6
                        @Override // java.lang.Runnable
                        public void run() {
                            o00O00oO00000o0.O000000o(jSONObjectO000000o);
                        }
                    });
                    O00O000o.O000000o(this.O00000Oo).O000000o(c11513a);
                    if (!c11513a.m55688b().O0000Oo() && !OO0oO.O000000o(c11513a.m55688b())) {
                        O000000o(this.O00000Oo, str, c11513a);
                    }
                    if (O0O0OO.O000000o()) {
                        O0OOO00.O000000o(new O0OOO00.O000000o() { // from class: com.mobile.auth.O00O00o0.7
                            @Override // com.mobile.auth.O0OOO00.O000000o
                            public void O000000o() {
                                SystemClock.sleep(10000L);
                                if (O0O0OO.O000000o()) {
                                    O0OOOOO.O000000o(O00O00o0.this.O00000Oo).O00000Oo();
                                }
                            }
                        });
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void O000000o(final String str, final String str2, final O00O00o o00O00o) {
        final C11513a c11513aO000000o = O000000o(o00O00o);
        final O000000o o000000o = new O000000o(c11513aO000000o);
        this.O00000oO.postDelayed(o000000o, this.O00000o);
        O0OOO00.O000000o(new O0OOO00.O000000o(this.O00000Oo, c11513aO000000o) { // from class: com.mobile.auth.O00O00o0.2
            @Override // com.mobile.auth.O0OOO00.O000000o
            public void O000000o() {
                if (O00O00o0.this.O000000o(c11513aO000000o, str, str2, "loginAuth", 1, o00O00o)) {
                    O00O00o0.this.O000000o(c11513aO000000o, o000000o);
                }
            }
        });
    }

    public JSONObject O00000Oo(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                boolean zO000000o = O0OO0Oo.O000000o(this.O00000Oo);
                O00O0o00.O000000o().O000000o(context, zO000000o);
                String strO000000o = O0OO00O.O000000o().O000000o(null, zO000000o);
                int iO000000o = O0OO0Oo.O000000o(context, zO000000o, new C11513a(1));
                jSONObject.put("operatortype", strO000000o);
                jSONObject.put("networktype", iO000000o + "");
                O0O0O.O00000Oo("AuthnHelper", "网络类型: " + iO000000o);
                O0O0O.O00000Oo("AuthnHelper", "运营商类型: " + strO000000o);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        } catch (Exception unused) {
            jSONObject.put("errorDes", "发生未知错误");
            return jSONObject;
        }
    }

    public void O00000Oo(final String str, final String str2, final O00O00o o00O00o) {
        final C11513a c11513aO000000o = O000000o(o00O00o);
        final O000000o o000000o = new O000000o(c11513aO000000o);
        this.O00000oO.postDelayed(o000000o, this.O00000o);
        O0OOO00.O000000o(new O0OOO00.O000000o(this.O00000Oo, c11513aO000000o) { // from class: com.mobile.auth.O00O00o0.3
            @Override // com.mobile.auth.O0OOO00.O000000o
            public void O000000o() {
                if (O00O00o0.this.O000000o(c11513aO000000o, str, str2, "mobileAuth", 0, o00O00o)) {
                    O00O00o0.this.O000000o(c11513aO000000o, o000000o);
                }
            }
        });
    }

    public void O00000o0(final String str, final String str2, final O00O00o o00O00o) {
        final C11513a c11513aO000000o = O000000o(o00O00o);
        final O000000o o000000o = new O000000o(c11513aO000000o);
        this.O00000oO.postDelayed(o000000o, this.O00000o);
        O0OOO00.O000000o(new O0OOO00.O000000o(this.O00000Oo, c11513aO000000o) { // from class: com.mobile.auth.O00O00o0.4
            @Override // com.mobile.auth.O0OOO00.O000000o
            public void O000000o() {
                if (O00O00o0.this.O000000o(c11513aO000000o, str, str2, "preGetMobile", 3, o00O00o)) {
                    O00O00o0.this.O0000O0o.m55694a(O00O00o0.this.O00000o);
                    O00O00o0.this.O000000o(c11513aO000000o, o000000o);
                }
            }
        });
    }
}
