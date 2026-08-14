package com.alibaba.analytics.core.config;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTConfigMgr {
    public static Map<String, String> configMap = new HashMap();

    public static synchronized void postServerConfig(String str, String str2) {
        try {
            Context context = Variables.getInstance().getContext();
            if (context == null) {
                context = ClientVariables.getInstance().getContext();
            }
            if (context == null) {
                return;
            }
            if (!TextUtils.isEmpty(str2) && str2.length() > 100000) {
                return;
            }
            configMap.put(str, str2);
            String packageName = context.getPackageName();
            Logger.m1865d("UTConfigMgr", "postServerConfig packageName", packageName, "key", str, "value", str2);
            Intent intent = new Intent("com.alibaba.analytics.config.change");
            intent.setPackage(packageName);
            intent.putExtra("key", str);
            intent.putExtra("value", str2);
            context.sendBroadcast(intent);
        } finally {
        }
    }

    public static synchronized void postAllServerConfig() {
        for (Map.Entry<String, String> entry : configMap.entrySet()) {
            postServerConfig(entry.getKey(), entry.getValue());
        }
    }
}
