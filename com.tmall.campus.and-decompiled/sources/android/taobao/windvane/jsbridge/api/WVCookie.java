package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.WVCookieManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.anythink.core.p215e.C5263b;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class WVCookie extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("readCookies".equals(str)) {
            readCookies(wVCallBackContext, str2);
            return true;
        }
        if ("writeCookies".equals(str)) {
            writeCookies(wVCallBackContext, str2);
            return true;
        }
        if ("read".equals(str)) {
            read(wVCallBackContext, str2);
            return true;
        }
        if (!"write".equals(str)) {
            return false;
        }
        write(wVCallBackContext, str2);
        return true;
    }

    public void readCookies(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception unused) {
                TaoLog.m19e("WVCookie", "readCookies: param decode error, param=" + str);
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                TaoLog.m19e("WVCookie", "readCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String cookie = WVCookieManager.getCookie(string);
        if (cookie == null) {
            TaoLog.m25w("WVCookie", "readCookies: cookieStr is null");
            cookie = "";
        }
        String strReplace = cookie.replace("\"", "\\\\\"");
        strReplace.split(";");
        wVResult.addData("value", strReplace);
        wVCallBackContext.success(wVResult);
    }

    public void writeCookies(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception unused) {
                TaoLog.m19e("WVCookie", "writeCookies: param decode error, param=" + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string2 = jSONObject.getString("name");
                String string3 = jSONObject.getString("value");
                try {
                    string3 = URLEncoder.encode(string3, SymbolExpUtil.CHARSET_UTF8);
                } catch (UnsupportedEncodingException unused2) {
                    TaoLog.m19e("WVCookie", "writeCookies: URLEncoder.encode error: value=" + string3);
                }
                string = jSONObject.getString(C5263b.a.f18272H);
                String strOptString = jSONObject.optString("expires");
                String strOptString2 = jSONObject.optString(FileProvider.ATTR_PATH);
                String strOptString3 = jSONObject.optString("secure");
                sb.append(string2);
                sb.append("=");
                sb.append(string3);
                sb.append("; ");
                sb.append("Domain=");
                sb.append(string);
                if (!TextUtils.isEmpty(strOptString2)) {
                    sb.append("; ");
                    sb.append("Path=");
                    sb.append(strOptString2);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    sb.append("; ");
                    sb.append("Expires=");
                    sb.append(strOptString);
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    sb.append("; ");
                    sb.append("Secure");
                }
            } catch (JSONException unused3) {
                TaoLog.m19e("WVCookie", "writeCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string4 = sb.toString();
        if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string)) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m25w("WVCookie", "writeCookies: Illegal param: cookieStr=" + string4 + ";domain=" + string);
            }
            wVCallBackContext.error(wVResult);
            return;
        }
        WVCookieManager.setCookie(string, string4);
        wVCallBackContext.success(wVResult);
    }

    public void read(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception unused) {
                TaoLog.m19e("WVCookie", "readCookies: param decode error, param=" + str);
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                TaoLog.m19e("WVCookie", "readCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String cookie = WVCookieManager.getCookie(string);
        if (cookie == null) {
            TaoLog.m25w("WVCookie", "readCookies: cookieStr is null");
            cookie = "";
        }
        String[] strArrSplit = cookie.replace("\"", "\\\\\"").split(";");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            if (strArrSplit2 != null && strArrSplit2.length > 1) {
                try {
                    jSONObject2.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        try {
            if (!EnvUtil.isAppDebug()) {
                jSONObject.put(AtomString.ATOM_values, jSONObject2);
            }
            jSONObject.put("value", jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        wVResult.addData("value", jSONObject);
        wVCallBackContext.success(wVResult);
    }

    public void write(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception unused) {
                TaoLog.m19e("WVCookie", "writeCookies: param decode error, param=" + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string2 = jSONObject.getString(next);
                    sb.append(next);
                    sb.append("=");
                    sb.append(string2);
                    if (itKeys.hasNext()) {
                        sb.append("; ");
                    }
                }
                string = jSONObject.getString(C5263b.a.f18272H);
            } catch (JSONException unused2) {
                TaoLog.m19e("WVCookie", "writeCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string3 = sb.toString();
        if (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string)) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m25w("WVCookie", "writeCookies: Illegal param: cookieStr=" + string3 + ";domain=" + string);
            }
            wVCallBackContext.error(wVResult);
            return;
        }
        WVCookieManager.setCookie(string, string3);
        wVCallBackContext.success(wVResult);
    }
}
