package com.taobao.android.weex.module;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexMethod;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexSimpleModuleFactory<T extends WeexModule> implements WeexModuleFactory<T> {
    private final Class<T> clazz;
    private volatile JSONArray mMethods;
    private volatile Map<String, WeexInvokable<T>> methods;

    public WeexSimpleModuleFactory(Class<T> cls) {
        this.clazz = cls;
    }

    private void generateMethods() {
        HashMap map = new HashMap();
        for (Method method : this.clazz.getMethods()) {
            try {
                retrieveInvoker(method, method.getDeclaredAnnotations(), map);
            } catch (Exception e) {
                MUSLog.m78527e("[MUSModuleManager] extractMethodNames:", e);
            }
        }
        this.methods = map;
    }

    private void retrieveInvoker(@NonNull Method method, @Nullable Annotation[] annotationArr, Map<String, WeexInvokable<T>> map) {
        if (annotationArr == null) {
            return;
        }
        for (Annotation annotation : annotationArr) {
            if (annotation != null && (annotation instanceof WeexMethod)) {
                WeexMethod weexMethod = (WeexMethod) annotation;
                String strAlias = weexMethod.alias();
                if (TextUtils.equals(weexMethod.alias(), "_")) {
                    strAlias = method.getName();
                }
                map.put(strAlias, new WeexMethodInvokable(method, weexMethod.uiThread() ? MUSThreadStrategy.UI : MUSThreadStrategy.JS));
                return;
            }
        }
    }

    @Override // com.taobao.android.weex.module.WeexModuleFactory
    public T buildModule(String str, WeexInstance weexInstance) throws Exception {
        return this.clazz.getConstructor(new Class[0]).newInstance(new Object[0]);
    }

    @Override // com.taobao.android.weex.module.WeexJavascriptInvokable
    public JSONArray getMethods() {
        if (this.mMethods != null) {
            return this.mMethods;
        }
        if (this.methods == null) {
            generateMethods();
        }
        Set<String> setKeySet = this.methods.keySet();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.addAll(setKeySet);
            this.mMethods = jSONArray;
            return jSONArray;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return jSONArray;
        }
    }

    @Override // com.taobao.android.weex.module.WeexJavascriptInvokable
    public WeexInvokable<T> getMethodInvoker(String str) {
        if (this.methods == null) {
            generateMethods();
        }
        return this.methods.get(str);
    }
}
