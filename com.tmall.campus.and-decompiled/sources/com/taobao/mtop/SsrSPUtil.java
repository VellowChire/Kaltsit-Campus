package com.taobao.mtop;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class SsrSPUtil {
    public static volatile SsrSPUtil sPreferencesUtil;

    /* JADX INFO: renamed from: sp */
    public SharedPreferences f71297sp;

    public static SsrSPUtil getInstance(Context context) {
        SsrSPUtil ssrSPUtil = sPreferencesUtil;
        if (ssrSPUtil == null) {
            synchronized (SsrSPUtil.class) {
                try {
                    ssrSPUtil = sPreferencesUtil;
                    if (ssrSPUtil == null) {
                        ssrSPUtil = new SsrSPUtil(context, "mtop_ssr_adapter");
                        sPreferencesUtil = ssrSPUtil;
                    }
                } finally {
                }
            }
        }
        return ssrSPUtil;
    }

    public SsrSPUtil(Context context, String str) {
        this.f71297sp = context.getSharedPreferences(str, 0);
    }

    public void putMapData(String str, Map<String, String> map) {
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                Log.e("SsrSPUtil", "SharedPreferencesUtil == putMapData === 异常了：" + e.getMessage());
            }
        }
        jSONArray.put(jSONObject);
        SharedPreferences.Editor editorEdit = this.f71297sp.edit();
        editorEdit.putString(str, jSONArray.toString());
        editorEdit.apply();
    }

    public Map<String, String> getMapData(String str) {
        HashMap map = new HashMap();
        String string = this.f71297sp.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return map;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames != null) {
                    for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                        String string2 = jSONArrayNames.getString(i2);
                        map.put(string2, jSONObject.getString(string2));
                    }
                }
            }
        } catch (Exception e) {
            Log.e("SsrSPUtil", "SharedPreferencesUtil == getMapData === 异常了：" + e.getMessage());
        }
        return map;
    }
}
