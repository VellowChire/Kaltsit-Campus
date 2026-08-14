package com.taobao.android.dinamicx.template.loader;

import android.util.Log;
import com.taobao.android.dinamicx.config.DXConfigCenter;

/* JADX INFO: loaded from: classes6.dex */
public class DXLanguageLogUtil {
    public static void loge(String str) {
        if (DXConfigCenter.isDinamicOptLanguageLogSwitch()) {
            Log.e("DXLanguageLogUtil", str);
        }
    }
}
