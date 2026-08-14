package com.taobao.android.ultron.common.utils;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
public class WriteRenderDataSwitch {
    public static final String KEY_WRITE_RENDER_DATA = "writeRenderData";

    public static String processSwitch(Context context, Uri uri) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter(KEY_WRITE_RENDER_DATA)) == null) {
            return null;
        }
        boolean zEquals = Boolean.TRUE.toString().equals(queryParameter);
        String str = "开关状态: writeRenderData is " + queryParameter;
        try {
            boolean z = ViewEngine.mUseRenderErrorAlert;
            Field declaredField = ViewEngine.class.getDeclaredField("sWriteRenderData");
            declaredField.setAccessible(true);
            declaredField.setBoolean(null, zEquals);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
        return str;
    }
}
