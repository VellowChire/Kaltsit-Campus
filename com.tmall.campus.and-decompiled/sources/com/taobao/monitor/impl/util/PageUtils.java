package com.taobao.monitor.impl.util;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class PageUtils {
    public static String getPageName(Object obj) {
        if (obj == null) {
            return "";
        }
        return obj.getClass().getName();
    }

    public static String getSimpleName(Object obj) {
        if (obj == null) {
            return "";
        }
        return obj.getClass().getSimpleName();
    }

    public static String getSchemaUrl(Activity activity) {
        Intent intent;
        if (activity != null && (intent = activity.getIntent()) != null) {
            String dataString = intent.getDataString();
            return !TextUtils.isEmpty(dataString) ? dataString : "";
        }
        return "";
    }
}
