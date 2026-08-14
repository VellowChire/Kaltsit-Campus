package com.baidu.oauth.sdkbqt.auth;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.oauth.sdkbqt.callback.BdOauthCallback;
import com.baidu.oauth.sdkbqt.dto.BdOauthDTO;
import com.baidu.oauth.sdkbqt.p233a.C5830b;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5833f;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.baidu.oauth.sdkbqt.result.BdOauthResult;
import com.baidu.oauth.sdkbqt.view.WebViewActivity;
import com.kuaishou.weapon.p887p0.C12995g;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BdSsoHandler {

    /* JADX INFO: renamed from: a */
    public static final String f21940a = "BdSsoHandler";

    /* JADX INFO: renamed from: i */
    public Activity f21941i;

    /* JADX INFO: renamed from: j */
    public BdOauthCallback f21942j;

    /* JADX INFO: renamed from: k */
    public BdOauthDTO f21943k;

    /* JADX INFO: renamed from: l */
    public BdOauthResult f21944l;

    /* JADX INFO: renamed from: m */
    public boolean f21945m;

    /* JADX INFO: renamed from: n */
    public boolean f21946n;

    public BdSsoHandler(Activity activity) {
        C5835h.m18741a((Object) activity, "activity is null");
        this.f21941i = activity;
    }

    /* JADX INFO: renamed from: a */
    public final HashMap<String, String> m18752a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return C5830b.f21923d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C5830b.f21923d.size());
        Object[] array = C5830b.f21923d.keySet().toArray();
        if (!"0".equals(C5835h.m18746b(list.get(0)))) {
            linkedHashMap.put(array[0].toString(), C5830b.f21923d.get(array[0]));
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strM18746b = C5835h.m18746b(it.next());
            Iterator<String> it2 = C5830b.f21923d.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    String next = it2.next();
                    if (next.equals(strM18746b)) {
                        linkedHashMap.put(next, C5830b.f21923d.get(next));
                        break;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public void authorize(BdOauthDTO bdOauthDTO, BdOauthCallback bdOauthCallback) {
        C5835h.m18741a(bdOauthDTO, "please set auth dto params");
        if (m18757a(bdOauthCallback)) {
            this.f21943k = bdOauthDTO;
            HashMap<String, String> mapM18752a = m18752a(bdOauthDTO.authorizedPkgs);
            String str = f21940a;
            C5832d.m18729a(str, "authorize isSlient:" + bdOauthDTO.isSilent);
            if (mapM18752a.size() > 0) {
                Object[] array = mapM18752a.keySet().toArray();
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("authorize first package=");
                sb.append(array.length > 0 ? array[0] : "null");
                sb.append(", dto.authorizedPkgs.size=");
                List<String> list = bdOauthDTO.authorizedPkgs;
                sb.append(list == null ? 0 : list.size());
                sb.append(", final authorizedPkgs.size=");
                sb.append(mapM18752a.size());
                objArr[0] = sb.toString();
                C5832d.m18729a(str, objArr);
            } else {
                Object[] objArr2 = new Object[1];
                StringBuilder sb2 = new StringBuilder();
                sb2.append("authorize  to.authorizedPkgs.size=");
                List<String> list2 = bdOauthDTO.authorizedPkgs;
                sb2.append(list2 == null ? 0 : list2.size());
                sb2.append(", final authorizedPkgs.size=");
                sb2.append(mapM18752a.size());
                objArr2[0] = sb2.toString();
                C5832d.m18729a(str, objArr2);
            }
            Intent intentM18769a = new C5845h().m18769a(this.f21941i, mapM18752a, bdOauthDTO.isSilent);
            if (intentM18769a != null) {
                this.f21946n = true;
            }
            char c = bdOauthDTO.oauthType;
            if (c != 0) {
                if (c == 1) {
                    if (intentM18769a == null) {
                        C5832d.m18729a(str, "authorize oauthType=OAUTH_TYPE_SSO, ERROR_CODE_NOT_INSTALL_BAIDU_APP");
                        BdOauthResult bdOauthResult = new BdOauthResult();
                        bdOauthResult.setResultCode(ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR);
                        bdOauthCallback.onFailure(bdOauthResult);
                        return;
                    }
                    C5832d.m18729a(str, "authorize oauthType=OAUTH_TYPE_SSO, intent not null");
                    m18753a(intentM18769a, bdOauthDTO.state);
                    return;
                }
                if (c == 2) {
                    C5832d.m18729a(str, "authorize oauthType=OAUTH_TYPE_WEB");
                    m18754a(bdOauthDTO.state);
                    return;
                } else if (c != 3) {
                    return;
                }
            }
            String str2 = c == 3 ? "OAUTH_TYPE_BOTH_V2" : "OAUTH_TYPE_BOTH";
            if (intentM18769a == null) {
                Intent intentM18769a2 = new C5845h().m18769a(this.f21941i, mapM18752a, false);
                if (intentM18769a2 != null) {
                    C5832d.m18729a(str, "authorize oauthType=" + str2 + ", intent is null, but intent2 not null");
                    this.f21946n = true;
                    m18753a(intentM18769a2, bdOauthDTO.state);
                    return;
                }
                C5832d.m18729a(str, "authorize oauthType=" + str2 + ", intent is null, then OAUTH_TYPE_WEB");
                if (bdOauthDTO.isSilent) {
                    m18756a(bdOauthDTO.state, true, true);
                    return;
                } else {
                    m18754a(bdOauthDTO.state);
                    return;
                }
            }
            C5832d.m18729a(str, "authorize oauthType=" + str2 + ", intent not null");
            m18753a(intentM18769a, bdOauthDTO.state);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18757a(BdOauthCallback bdOauthCallback) {
        C5835h.m18741a(bdOauthCallback, "please set auth listener");
        this.f21942j = bdOauthCallback;
        if (!C5835h.m18743a(C12995g.f54640a, this.f21941i)) {
            throw new IllegalArgumentException("Application requires permission to access the Internet");
        }
        if (BdOauthSdk.getAuthInfo() != null) {
            return true;
        }
        BdOauthResult bdOauthResult = new BdOauthResult();
        bdOauthResult.setResultCode(ZipError.MZ_ZIP_UNSUPPORTED_FEATURE);
        bdOauthCallback.onFailure(bdOauthResult);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m18753a(Intent intent, String str) {
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        intent.putExtra("extra_calling_app_id", authInfo.getAppKey());
        intent.putExtra("extra_redirect_url", authInfo.getRedirectUrl());
        intent.putExtra("extra_scope", authInfo.getScope());
        intent.putExtra("extra_oauth_state", str);
        intent.putExtra("extra_oauth_sdk_version", "2.0.6.10");
        intent.putExtra("extra_use_sha1_auth", authInfo.isUseSha1());
        intent.putExtra("extra_pass_sdk_version", "8.8.8");
        this.f21941i.startActivityForResult(intent, 1001);
        HashMap map = new HashMap();
        map.put("oauth_type", "sso");
        C5833f.m18734a("bdoauth_open", map);
    }

    /* JADX INFO: renamed from: a */
    public final void m18754a(String str) {
        m18755a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m18755a(String str, boolean z) {
        m18756a(str, z, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m18756a(String str, boolean z, boolean z2) {
        new C5837a().m18762a(this.f21941i, BdOauthSdk.getAuthInfo().getDeviceId());
        Intent intent = new Intent(this.f21941i, (Class<?>) WebViewActivity.class);
        intent.putExtra("extra_oauth_state", str);
        intent.putExtra("extra_degrade_h5_auth", z);
        intent.putExtra("extra_degrade_exempt_auth_page", z2);
        this.f21941i.startActivityForResult(intent, 1002);
        HashMap map = new HashMap();
        map.put("oauth_type", "web");
        map.put("isDegrade", z ? "1" : "0");
        C5833f.m18734a("bdoauth_open", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01e4 A[Catch: Exception -> 0x01f1, TryCatch #7 {Exception -> 0x01f1, blocks: (B:74:0x01c3, B:76:0x01e4, B:79:0x01f3, B:83:0x0201), top: B:156:0x01c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void authorizeCallBack(int i, int i2, Intent intent) {
        String str;
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strOptString;
        String strOptString2;
        String str2;
        String str3 = "0";
        String stringExtra = intent == null ? "" : intent.getStringExtra("extra_oauth_result_json");
        String str4 = f21940a;
        C5832d.m18729a(str4, "authorizeCallBack, requestCode is " + i + " code is " + i2 + " and result is " + stringExtra + ", isInstallBDApp: " + this.f21946n);
        if (i != 1001 && i != 1002 && i != 1003) {
            return;
        }
        if (!this.f21945m) {
            BdOauthResult bdOauthResult = new BdOauthResult();
            this.f21944l = bdOauthResult;
            bdOauthResult.isVisibleAuth = !this.f21943k.isSilent;
        }
        BdOauthResult bdOauthResult2 = this.f21944l;
        bdOauthResult2.isInstallBdApp = this.f21946n;
        String str5 = "code";
        if (i2 == 0 || intent == null) {
            String str6 = stringExtra;
            if (TextUtils.isEmpty(str6)) {
                C5832d.m18729a(str4, "isInstallBDApp: " + this.f21946n + ", ERROR_CODE_USER_REJECT_OPEN_APP");
                BdOauthResult bdOauthResult3 = this.f21944l;
                bdOauthResult3.resultSubCode = ZipError.MZ_ZIP_INVALID_HEADER_OR_CORRUPTED;
                bdOauthResult3.resultSubMsg = "用户拒绝打开APP";
                bdOauthResult3.allowLaunchAuthApp = false;
                bdOauthResult3.setResultMsg("");
                this.f21944l.isDegrade = true;
                this.f21945m = true;
                m18755a(this.f21943k.state, true);
                return;
            }
            try {
                JSONObject jSONObject3 = new JSONObject(str6);
                this.f21944l.setResultCode(jSONObject3.optInt("code"));
                if (jSONObject3.has("msg")) {
                    this.f21944l.setResultMsg(jSONObject3.optString("msg"));
                }
            } catch (JSONException e) {
                C5832d.m18732d(f21940a, "isInstallBDApp: " + this.f21946n + ", RESULT_CANCELED || json == null, " + e);
                this.f21944l.setResultCode(!this.f21946n ? ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR : ZipError.MZ_ZIP_INVALID_HEADER_OR_CORRUPTED);
            }
            if (!this.f21945m && i == 1001 && this.f21943k.oauthType == 3 && this.f21944l.getResultCode() != -205) {
                try {
                    JSONObject jSONObject4 = new JSONObject(str6);
                    this.f21944l.resultSubCode = jSONObject4.optInt("code");
                    if (jSONObject4.has("msg")) {
                        this.f21944l.resultSubMsg = jSONObject4.optString("msg");
                    }
                    if (jSONObject4.has("showLogin")) {
                        this.f21944l.isVisibleAuth = "1".equals(jSONObject4.optString("showLogin"));
                    }
                    this.f21944l.setResultMsg("");
                } catch (JSONException e2) {
                    C5832d.m18732d(f21940a, "first InProgress," + e2);
                    BdOauthResult bdOauthResult4 = this.f21944l;
                    boolean z = this.f21946n;
                    bdOauthResult4.resultSubCode = !z ? ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR : ZipError.MZ_ZIP_INVALID_HEADER_OR_CORRUPTED;
                    bdOauthResult4.resultSubMsg = z ? "用户拒绝打开APP" : "当前设备未安装百度APP";
                }
                this.f21944l.isDegrade = true;
                m18755a(this.f21943k.state, true);
                this.f21945m = true;
                return;
            }
            this.f21942j.onFailure(this.f21944l);
            this.f21945m = false;
            HashMap map = new HashMap();
            if (i == 1001) {
                map.put("oauth_type", "sso");
            } else if (i == 1002) {
                map.put("oauth_type", "web");
            } else {
                map.put("oauth_type", "qr_code");
            }
            map.put("code", this.f21944l.getResultCode() + "");
            map.put("msg", this.f21944l.getResultMsg());
            C5833f.m18734a("bdoauth_err", map);
            C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_CANCELED, onFailure, result " + this.f21944l.toString());
            return;
        }
        if (i2 != -1) {
            return;
        }
        if (i == 1001 && this.f21943k.oauthType == 3) {
            bdOauthResult2.isVisibleAuth = true;
        }
        try {
            jSONObject2 = new JSONObject(stringExtra);
            strOptString = jSONObject2.optString(XStateConstants.KEY_ACCESS_TOKEN);
            strOptString2 = jSONObject2.optString("code");
            str = stringExtra;
        } catch (JSONException e3) {
            e = e3;
            str = stringExtra;
        }
        if (i == 1001) {
            try {
                str2 = "code";
                if (this.f21943k.oauthType == 3) {
                    try {
                        this.f21944l.isPassNewVersion = jSONObject2.has("showLogin");
                    } catch (JSONException e4) {
                        e = e4;
                        obj = "qr_code";
                        str5 = str2;
                        C5832d.m18730a(e);
                        jSONObject = new JSONObject(str);
                        this.f21944l.setCode(jSONObject.optString(str5));
                        this.f21944l.setState(jSONObject.optString("state"));
                        if (jSONObject.has("showLogin")) {
                        }
                        BdOauthResult bdOauthResult5 = this.f21944l;
                        if ("1".equals(jSONObject.optString("showLogin"))) {
                        }
                        bdOauthResult5.loginStateBeforeAuth = str3;
                        this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
                        this.f21944l.appVersion = jSONObject.optString("app_version");
                        this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
                        this.f21944l.setResultCode(0);
                        this.f21942j.onSuccess(this.f21944l);
                        C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
                        HashMap map2 = new HashMap();
                        if (i != 1001) {
                        }
                        C5833f.m18734a("bdoauth_suc", map2);
                    }
                }
            } catch (JSONException e5) {
                e = e5;
                obj = "qr_code";
                C5832d.m18730a(e);
                jSONObject = new JSONObject(str);
                this.f21944l.setCode(jSONObject.optString(str5));
                this.f21944l.setState(jSONObject.optString("state"));
                if (jSONObject.has("showLogin")) {
                }
                BdOauthResult bdOauthResult52 = this.f21944l;
                if ("1".equals(jSONObject.optString("showLogin"))) {
                }
                bdOauthResult52.loginStateBeforeAuth = str3;
                this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
                this.f21944l.appVersion = jSONObject.optString("app_version");
                this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
                this.f21944l.setResultCode(0);
                this.f21942j.onSuccess(this.f21944l);
                C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
                HashMap map22 = new HashMap();
                if (i != 1001) {
                }
                C5833f.m18734a("bdoauth_suc", map22);
            }
            try {
                jSONObject = new JSONObject(str);
                this.f21944l.setCode(jSONObject.optString(str5));
                this.f21944l.setState(jSONObject.optString("state"));
                if (jSONObject.has("showLogin")) {
                    this.f21944l.isVisibleAuth = "1".equals(jSONObject.optString("showLogin"));
                }
                BdOauthResult bdOauthResult522 = this.f21944l;
                if ("1".equals(jSONObject.optString("showLogin"))) {
                    str3 = "1";
                }
                bdOauthResult522.loginStateBeforeAuth = str3;
                this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
                this.f21944l.appVersion = jSONObject.optString("app_version");
                this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
                this.f21944l.setResultCode(0);
                this.f21942j.onSuccess(this.f21944l);
            } catch (Exception e6) {
                C5832d.m18730a(e6);
                this.f21944l.setResultCode(ZipError.MZ_ZIP_UNDEFINED_ERROR);
                this.f21942j.onFailure(this.f21944l);
            }
            C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
            HashMap map222 = new HashMap();
            if (i != 1001) {
                map222.put("oauth_type", "sso");
            } else if (i == 1002) {
                map222.put("oauth_type", "web");
            } else {
                map222.put("oauth_type", obj);
            }
            C5833f.m18734a("bdoauth_suc", map222);
        }
        str2 = "code";
        if (jSONObject2.has("showLogin")) {
            this.f21944l.isVisibleAuth = "1".equals(jSONObject2.optString("showLogin"));
        }
        if ("1".equals(jSONObject2.optString("showLogin"))) {
            this.f21944l.loginStateBeforeAuth = "0";
        } else {
            this.f21944l.loginStateBeforeAuth = "1";
        }
        this.f21944l.loginStateAfterAuth = jSONObject2.optString("finishLogin");
        this.f21944l.appVersion = jSONObject2.optString("app_version");
        this.f21944l.passSdkVersion = jSONObject2.optString("pass_sdk_version");
        if (!TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
            this.f21944l.setResultCode(ZipError.MZ_ZIP_NOT_AN_ARCHIVE);
            this.f21942j.onFailure(this.f21944l);
            HashMap map3 = new HashMap();
            try {
                if (i == 1001) {
                    map3.put("oauth_type", "sso");
                } else if (i == 1002) {
                    map3.put("oauth_type", "web");
                } else {
                    obj = "qr_code";
                    try {
                        map3.put("oauth_type", obj);
                        str5 = str2;
                        map3.put(str5, this.f21944l.getResultCode() + "");
                        map3.put("msg", this.f21944l.getResultMsg());
                        C5833f.m18734a("bdoauth_err", map3);
                        C5832d.m18729a(str4, "authorizeCallBack, Activity.RESULT_OK, onFailure lowPass, result " + this.f21944l.toString());
                        return;
                    } catch (JSONException e7) {
                        e = e7;
                        str5 = str2;
                        C5832d.m18730a(e);
                        jSONObject = new JSONObject(str);
                        this.f21944l.setCode(jSONObject.optString(str5));
                        this.f21944l.setState(jSONObject.optString("state"));
                        if (jSONObject.has("showLogin")) {
                        }
                        BdOauthResult bdOauthResult5222 = this.f21944l;
                        if ("1".equals(jSONObject.optString("showLogin"))) {
                        }
                        bdOauthResult5222.loginStateBeforeAuth = str3;
                        this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
                        this.f21944l.appVersion = jSONObject.optString("app_version");
                        this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
                        this.f21944l.setResultCode(0);
                        this.f21942j.onSuccess(this.f21944l);
                        C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
                        HashMap map2222 = new HashMap();
                        if (i != 1001) {
                        }
                        C5833f.m18734a("bdoauth_suc", map2222);
                    }
                }
                map3.put(str5, this.f21944l.getResultCode() + "");
                map3.put("msg", this.f21944l.getResultMsg());
                C5833f.m18734a("bdoauth_err", map3);
                C5832d.m18729a(str4, "authorizeCallBack, Activity.RESULT_OK, onFailure lowPass, result " + this.f21944l.toString());
                return;
            } catch (JSONException e8) {
                e = e8;
                C5832d.m18730a(e);
                jSONObject = new JSONObject(str);
                this.f21944l.setCode(jSONObject.optString(str5));
                this.f21944l.setState(jSONObject.optString("state"));
                if (jSONObject.has("showLogin")) {
                }
                BdOauthResult bdOauthResult52222 = this.f21944l;
                if ("1".equals(jSONObject.optString("showLogin"))) {
                }
                bdOauthResult52222.loginStateBeforeAuth = str3;
                this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
                this.f21944l.appVersion = jSONObject.optString("app_version");
                this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
                this.f21944l.setResultCode(0);
                this.f21942j.onSuccess(this.f21944l);
                C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
                HashMap map22222 = new HashMap();
                if (i != 1001) {
                }
                C5833f.m18734a("bdoauth_suc", map22222);
            }
            obj = "qr_code";
            str5 = str2;
        } else {
            obj = "qr_code";
            str5 = str2;
            jSONObject = new JSONObject(str);
            this.f21944l.setCode(jSONObject.optString(str5));
            this.f21944l.setState(jSONObject.optString("state"));
            if (jSONObject.has("showLogin")) {
            }
            BdOauthResult bdOauthResult522222 = this.f21944l;
            if ("1".equals(jSONObject.optString("showLogin"))) {
            }
            bdOauthResult522222.loginStateBeforeAuth = str3;
            this.f21944l.loginStateAfterAuth = jSONObject.optString("finishLogin");
            this.f21944l.appVersion = jSONObject.optString("app_version");
            this.f21944l.passSdkVersion = jSONObject.optString("pass_sdk_version");
            this.f21944l.setResultCode(0);
            this.f21942j.onSuccess(this.f21944l);
            C5832d.m18729a(f21940a, "authorizeCallBack, Activity.RESULT_OK, code = " + this.f21944l.toString());
            HashMap map222222 = new HashMap();
            if (i != 1001) {
            }
            C5833f.m18734a("bdoauth_suc", map222222);
        }
    }
}
