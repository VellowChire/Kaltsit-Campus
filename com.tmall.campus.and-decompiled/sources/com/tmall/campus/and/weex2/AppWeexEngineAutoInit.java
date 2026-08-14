package com.tmall.campus.and.weex2;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.Keep;
import com.taobao.android.weex.WeexEngineInit;
import com.taobao.android.weex_ability.WeexAbilityInit;
import com.tmall.campus.weex2.SelfWeexAbilityInit;
import com.tmall.campus.weex2.SelfWeexPluginInit;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@SuppressLint({"RestrictedApi"})
public class AppWeexEngineAutoInit implements Serializable {
    public static void initUIKit(Application application) {
    }

    public static void initFramework(Application application) {
        WeexAbilityInit.setupWeexFrameworkConfig(application);
        SelfWeexAbilityInit.setupWeexFrameworkConfig(application);
        SelfWeexPluginInit.setupWeexFrameworkConfig(application);
        WeexEngineInit.initWeexFramework(application);
        WeexAbilityInit.initWeexFramework(application);
        SelfWeexPluginInit.initWeexFramework(application);
    }

    public static void initUnicorn(Application application) {
        WeexAbilityInit.setupUnicornConfig(application);
        SelfWeexPluginInit.setupUnicornConfig(application);
        WeexEngineInit.initUnicorn(application);
        WeexAbilityInit.initUnicorn(application);
        SelfWeexPluginInit.initUnicorn(application);
    }
}
