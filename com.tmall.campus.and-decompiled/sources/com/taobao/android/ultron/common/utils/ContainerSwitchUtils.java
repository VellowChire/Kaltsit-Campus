package com.taobao.android.ultron.common.utils;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.android.ultron.vfw.util.ConfigUtils;
import com.taobao.android.ultron.utils.DebugUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
public class ContainerSwitchUtils {
    public static String toggleContainerDownloadSwitch(Context context, boolean z) {
        String str = "";
        if (!DebugUtils.isDebuggable(context)) {
            return "";
        }
        try {
            boolean z2 = ConfigUtils.sForceDownloadRefresh;
            Field declaredField = ConfigUtils.class.getDeclaredField("sForceDownloadRefresh");
            declaredField.setAccessible(true);
            declaredField.setBoolean(null, z);
            str = "downloadRefresh开关" + z;
            Toast.makeText(context, str, 0).show();
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
