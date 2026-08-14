package com.alibaba.android.bindingx.core;

import com.alibaba.android.bindingx.core.internal.JSFunctionInterface;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXJSFunctionRegister {
    public static final BindingXJSFunctionRegister sInstance = new BindingXJSFunctionRegister();
    public final LinkedHashMap<String, JSFunctionInterface> mJSFunctionMap = new LinkedHashMap<>(8);

    public static BindingXJSFunctionRegister getInstance() {
        return sInstance;
    }

    public Map<String, JSFunctionInterface> getJSFunctions() {
        return this.mJSFunctionMap;
    }
}
