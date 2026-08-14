package com.taobao.android.ultron.common.utils;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.DMRequestBuilder;

/* JADX INFO: loaded from: classes6.dex */
public class ApiModifyUtils {
    public static final String KET_API_MODIFY_CONFIG = "apiModifyConfig";

    public static String processSwitch(Activity activity, Uri uri) {
        String queryParameter;
        JSONArray array = null;
        if (activity == null || uri == null || (queryParameter = uri.getQueryParameter(KET_API_MODIFY_CONFIG)) == null) {
            return null;
        }
        try {
            array = JSON.parseArray(queryParameter);
        } catch (Exception unused) {
        }
        if (array == null || array.size() == 0) {
            clearApiConfig(activity);
            Toast.makeText(activity.getApplicationContext(), "已清除所有apiconfig", 0).show();
            return "已清除所有apiconfig";
        }
        SharedPreferences.Editor editorEdit = activity.getApplication().getSharedPreferences(DMRequestBuilder.NAMESPACE, 0).edit();
        for (int i = 0; i < array.size(); i++) {
            JSONObject jSONObject = (JSONObject) array.get(i);
            String string = jSONObject.getString("source");
            if (!TextUtils.isEmpty(string)) {
                editorEdit.putString(string, jSONObject.getString("modifyApi"));
                editorEdit.putString(string + ".version", jSONObject.getString("modifyVersion"));
            }
        }
        editorEdit.apply();
        return "当前config： " + array.toJSONString();
    }

    private static void clearApiConfig(Activity activity) {
        activity.getApplication().getSharedPreferences(DMRequestBuilder.NAMESPACE, 0).edit().clear().apply();
    }
}
