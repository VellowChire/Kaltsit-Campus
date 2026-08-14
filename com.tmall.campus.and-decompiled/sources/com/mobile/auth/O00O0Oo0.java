package com.mobile.auth;

import android.text.TextUtils;
import com.ali.user.mobile.utils.Constants;
import com.cmic.sso.sdk.C11513a;
import com.unionpay.tsmservice.mini.data.Constant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O00O0Oo0 {
    public static JSONObject O000000o(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constant.KEY_RESULT_CODE, "103000");
            jSONObject.put("desc", "true");
            jSONObject.put("securityphone", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject O000000o(String str, C11513a c11513a, JSONObject jSONObject) {
        String[] strArr = {"未知", "移动", "联通", "电信"};
        try {
            String strM55690b = c11513a.m55690b("operatortype", "0");
            jSONObject.put("operatorType", ("0".equals(strM55690b) || TextUtils.isEmpty(strM55690b)) ? "103000".equals(str) ? strArr[1] : strArr[0] : strArr[Integer.parseInt(strM55690b)]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject O000000o(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constant.KEY_RESULT_CODE, str);
            jSONObject.put("desc", str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject O000000o(String str, String str2, C11513a c11513a, JSONObject jSONObject) {
        String str3;
        String str4;
        String str5;
        String str6 = "0";
        JSONObject jSONObject2 = new JSONObject();
        try {
            int i = Integer.parseInt(c11513a.m55690b(Constants.AUTH_TYPE, "0"));
            int iM55692c = c11513a.m55692c("networktype");
            if (i == 3) {
                if (iM55692c == 3) {
                    str4 = "WIFI下网关鉴权";
                    str5 = "1";
                } else {
                    str4 = "网关鉴权";
                    str5 = "2";
                }
                String str7 = str5;
                str3 = str4;
                str6 = str7;
            } else {
                str3 = "其他";
            }
            jSONObject2.put(Constant.KEY_RESULT_CODE, str);
            jSONObject2.put(Constants.AUTH_TYPE, str6);
            jSONObject2.put("authTypeDes", str3);
            if ("103000".equals(str)) {
                if (1 == c11513a.m55692c("logintype")) {
                    jSONObject2.put("openId", c11513a.m55689b("openId"));
                    jSONObject2.put("securityphone", c11513a.m55689b("securityphone"));
                }
                jSONObject2.put("token", jSONObject.optString("token"));
                jSONObject2.put("tokenExpiresIn", jSONObject.optString("tokenExpiresIn"));
            } else {
                jSONObject2.put("desc", str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        O0O0O.O00000Oo("AuthnResult", "返回参数:" + jSONObject2.toString());
        return jSONObject2;
    }

    public static JSONObject O00000Oo(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constant.KEY_RESULT_CODE, str);
            jSONObject.put("desc", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
