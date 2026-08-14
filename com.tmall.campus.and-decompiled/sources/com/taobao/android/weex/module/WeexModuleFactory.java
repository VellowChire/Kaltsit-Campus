package com.taobao.android.weex.module;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexModule;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface WeexModuleFactory<T extends WeexModule> extends WeexJavascriptInvokable<T> {
    T buildModule(String str, WeexInstance weexInstance) throws Exception;
}
