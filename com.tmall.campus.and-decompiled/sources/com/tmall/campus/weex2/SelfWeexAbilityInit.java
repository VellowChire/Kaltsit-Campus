package com.tmall.campus.weex2;

import android.annotation.SuppressLint;
import android.app.Application;
import com.taobao.android.weex.WeexEngineConfig;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"RestrictedApi"})
public class SelfWeexAbilityInit {
    public static void setupWeexFrameworkConfig(Application application) {
        WeexEngineConfig.apmAdapter = null;
        WeexEngineConfig.exceptionAdapter = null;
    }
}
