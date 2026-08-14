package com.taobao.android.weex.module;

import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexInnerModuleFactory<T extends WeexModule> implements WeexModuleFactory<T> {
    private final Class<T> mClazz;
    private volatile boolean mMethodBuild;
    private volatile JSONArray mMethods;

    @Override // com.taobao.android.weex.module.WeexJavascriptInvokable
    public WeexInvokable<T> getMethodInvoker(String str) {
        return null;
    }

    public WeexInnerModuleFactory(Class<T> cls, String[] strArr) {
        this.mClazz = cls;
        this.mMethods = new JSONArray();
        for (String str : strArr) {
            this.mMethods.add(str);
        }
        this.mMethodBuild = true;
    }

    public WeexInnerModuleFactory(Class<T> cls) {
        this.mClazz = cls;
        this.mMethodBuild = false;
    }

    @Override // com.taobao.android.weex.module.WeexModuleFactory
    public T buildModule(String str, WeexInstance weexInstance) throws Exception {
        return this.mClazz.getConstructor(new Class[0]).newInstance(new Object[0]);
    }

    @Override // com.taobao.android.weex.module.WeexJavascriptInvokable
    public JSONArray getMethods() {
        if (!this.mMethodBuild) {
            this.mMethods = makeMethodsFromClass();
            this.mMethodBuild = true;
        }
        return this.mMethods;
    }

    private JSONArray makeMethodsFromClass() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str : (String[]) this.mClazz.getDeclaredField("METHODS").get(null)) {
                jSONArray.add(str);
            }
            return jSONArray;
        } catch (Throwable th) {
            MUSLog.m78528e(th);
            return jSONArray;
        }
    }
}
