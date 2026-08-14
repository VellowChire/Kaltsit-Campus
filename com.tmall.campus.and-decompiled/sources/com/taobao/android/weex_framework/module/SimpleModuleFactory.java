package com.taobao.android.weex_framework.module;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.bridge.MUSInvokable;
import com.taobao.android.weex_framework.bridge.MUSMethodInvokable;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleModuleFactory<T extends MUSModule> implements ModuleFactory<T> {
    private final Class<T> clazz;
    private volatile Map<String, MUSInvokable<T>> methods;

    public SimpleModuleFactory(Class<T> cls) {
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

    private void retrieveInvoker(@NonNull Method method, @Nullable Annotation[] annotationArr, Map<String, MUSInvokable<T>> map) {
        if (annotationArr == null) {
            return;
        }
        for (Annotation annotation : annotationArr) {
            if (annotation != null && (annotation instanceof MUSMethod)) {
                MUSMethod mUSMethod = (MUSMethod) annotation;
                String strAlias = mUSMethod.alias();
                if (TextUtils.equals(mUSMethod.alias(), "_")) {
                    strAlias = method.getName();
                }
                map.put(strAlias, new MUSMethodInvokable(method, mUSMethod.uiThread() ? MUSThreadStrategy.UI : MUSThreadStrategy.JS));
                return;
            }
        }
    }

    @Override // com.taobao.android.weex_framework.module.ModuleFactory
    public T buildModule(String str, MUSDKInstance mUSDKInstance) throws Exception {
        return this.clazz.getConstructor(String.class, MUSDKInstance.class).newInstance(str, mUSDKInstance);
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getMethods() {
        if (this.methods == null) {
            generateMethods();
        }
        Set<String> setKeySet = this.methods.keySet();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.addAll(setKeySet);
            return jSONArray.toJSONString();
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return "[]";
        }
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public MUSInvokable<T> getMethodInvoker(String str) {
        if (this.methods == null) {
            generateMethods();
        }
        return this.methods.get(str);
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getSyncMethods() {
        StringBuilder sb = new StringBuilder();
        for (Method method : this.clazz.getMethods()) {
            MUSMethod mUSMethod = (MUSMethod) method.getAnnotation(MUSMethod.class);
            if (mUSMethod != null && mUSMethod.uiThread()) {
                sb.append(method.getName());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getAsyncMethods() {
        StringBuilder sb = new StringBuilder();
        for (Method method : this.clazz.getMethods()) {
            MUSMethod mUSMethod = (MUSMethod) method.getAnnotation(MUSMethod.class);
            if (mUSMethod != null && !mUSMethod.uiThread()) {
                sb.append(method.getName());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }
}
