package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.cmic.sso.sdk.C11513a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O0O00o0 {
    private C11513a O000000o;

    private static void O000000o(O0O000o o0O000o, C11513a c11513a) {
        if (o0O000o == null || c11513a == null) {
            return;
        }
        o0O000o.O00000Oo(c11513a.m55690b("appid", ""));
        o0O000o.O00000oO(O0OO0Oo.O000000o());
        o0O000o.O0000OOo(c11513a.m55690b("interfaceType", ""));
        o0O000o.O0000O0o(c11513a.m55690b("interfaceCode", ""));
        o0O000o.O00000oo(c11513a.m55690b("interfaceElasped", ""));
        o0O000o.O0000OoO(c11513a.m55689b("timeOut"));
        o0O000o.O0000oO(c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID));
        o0O000o.O0000o00(c11513a.m55689b("simCardNum"));
        o0O000o.O0000o0(c11513a.m55689b("operatortype"));
        o0O000o.O0000o0O(c11513a.m55689b("networkOperator"));
        o0O000o.O0000o0o(O0OO0Oo.O00000Oo());
        o0O000o.O0000o(O0OO0Oo.O00000o0());
        o0O000o.O0000ooO(String.valueOf(c11513a.m55686b("networktype", 0)));
        o0O000o.O0000oOO(c11513a.m55689b("starttime"));
        o0O000o.O0000oOo(c11513a.m55689b("endtime"));
        o0O000o.O0000Ooo(String.valueOf(c11513a.m55687b("systemEndTime", 0L) - c11513a.m55687b("systemStartTime", 0L)));
        o0O000o.O00000o0(c11513a.m55689b("imsiState"));
        o0O000o.O0000ooo(O0OO0O.O00000Oo("AID", ""));
        o0O000o.O00oOooO(c11513a.m55689b("operatortype"));
        o0O000o.O00oOooo(c11513a.m55689b("scripType"));
        o0O000o.O000O00o(c11513a.m55689b("networkTypeByAPI"));
        O0O0O.O000000o("SendLog", ParamsConstants.Key.PARAM_TRACE_ID + c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID));
    }

    private void O000000o(JSONObject jSONObject) {
        O00o0000.O000000o().O000000o(jSONObject, this.O000000o, new O00o0() { // from class: com.mobile.auth.O0O00o0.1
            @Override // com.mobile.auth.O00o0
            public void O000000o(String str, String str2, JSONObject jSONObject2) {
                long jCurrentTimeMillis;
                O000o o000oM55688b = O0O00o0.this.O000000o.m55688b();
                HashMap map = new HashMap();
                if (!str.equals("103000")) {
                    if (o000oM55688b.O0000Ooo() != 0 && o000oM55688b.O0000OoO() != 0) {
                        int iO000000o = O0OO0O.O000000o("logFailTimes", 0) + 1;
                        if (iO000000o >= o000oM55688b.O0000OoO()) {
                            map.put("logFailTimes", 0);
                            jCurrentTimeMillis = System.currentTimeMillis();
                        } else {
                            map.put("logFailTimes", Integer.valueOf(iO000000o));
                        }
                    }
                    O0OO0O.O000000o(map);
                }
                map.put("logFailTimes", 0);
                jCurrentTimeMillis = 0;
                map.put("logCloseTime", Long.valueOf(jCurrentTimeMillis));
                O0OO0O.O000000o(map);
            }
        });
    }

    private void O000000o(JSONObject jSONObject, C11513a c11513a) {
        this.O000000o = c11513a;
        O000000o(jSONObject);
    }

    public void O000000o(Context context, String str, C11513a c11513a) {
        JSONArray jSONArray;
        String str2 = "";
        try {
            O0O000o o0O000oM55677a = c11513a.m55677a();
            String strO00000Oo = O0O0OOO.O00000Oo(context);
            o0O000oM55677a.O00000o(str);
            o0O000oM55677a.O0000oo(c11513a.m55690b("loginMethod", ""));
            o0O000oM55677a.O0000oO0(c11513a.m55691b("isCacheScrip", false) ? "scrip" : "pgw");
            o0O000oM55677a.O0000Oo0(O0O0OOO.O000000o(context));
            if (!TextUtils.isEmpty(strO00000Oo)) {
                str2 = strO00000Oo;
            }
            o0O000oM55677a.O0000Oo(str2);
            O000000o(o0O000oM55677a, c11513a);
            if (o0O000oM55677a.O000000o.size() > 0) {
                jSONArray = new JSONArray();
                for (Throwable th : o0O000oM55677a.O000000o) {
                    StringBuffer stringBuffer = new StringBuffer();
                    JSONObject jSONObject = new JSONObject();
                    for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                        stringBuffer.append("\n");
                        stringBuffer.append(stackTraceElement.toString());
                    }
                    jSONObject.put("message", th.toString());
                    jSONObject.put(AtomString.ATOM_stack, stringBuffer.toString());
                    jSONArray.put(jSONObject);
                }
                o0O000oM55677a.O000000o.clear();
            } else {
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                o0O000oM55677a.O000000o(jSONArray);
            }
            O0O0O.O000000o("SendLog", "登录日志");
            O000000o(o0O000oM55677a.O00000Oo(), c11513a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
