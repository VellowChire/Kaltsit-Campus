package com.taobao.android.preview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes6.dex */
public class DXPreviewUtil {
    public static void showPreview(Context context, String str) {
        String strDecode;
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Log.e(DXTemplatePreviewActivity.PREVIEW_TAG, "url--->" + str);
            if (TextUtils.isEmpty(str)) {
                strDecode = "";
            } else {
                strDecode = URLDecoder.decode(str, "UTF-8");
            }
            Log.e(DXTemplatePreviewActivity.PREVIEW_TAG, "result--->" + strDecode);
            if (!TextUtils.isEmpty(strDecode) && strDecode.contains("DinamicXTemplateDebug=")) {
                try {
                    Class<?> cls = Class.forName("com.taobao.android.dinamicx.dinamicx_debug_plugin.DXDebugController");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("DXUrl", (Object) str);
                    cls.getDeclaredMethod("show", Context.class, JSONObject.class).invoke(null, context, jSONObject);
                    return;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (TextUtils.isEmpty(strDecode) || !strDecode.contains("templateMock=")) {
                return;
            }
            String queryParameter = Uri.parse(strDecode).getQueryParameter("previewParam");
            String strSubstring = queryParameter.substring(queryParameter.indexOf("=") + 1);
            Log.e(DXTemplatePreviewActivity.PREVIEW_TAG, "info-->:" + strSubstring);
            Intent intent = new Intent(context, (Class<?>) DXTemplatePreviewActivity.class);
            intent.putExtra(DXTemplatePreviewActivity.PREVIEW_INFO, strSubstring);
            context.startActivity(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
