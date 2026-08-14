package com.taobao.android.weex.module;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex.WeexModuleInterface;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WeexInnerModule implements WeexModule {
    private WeexInstanceImpl mWeexInstance;

    public abstract WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception;

    @Override // com.taobao.android.weex.WeexModule
    public void onJSThreadDestroy() {
    }

    @Override // com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
    }

    @Override // com.taobao.android.weex.WeexModule
    @CallSuper
    public void onInit(String str, WeexModuleInterface weexModuleInterface) {
        this.mWeexInstance = (WeexInstanceImpl) weexModuleInterface.getInstance();
    }

    public WeexInstance getWeexInstance() {
        return this.mWeexInstance;
    }

    public final void executeInMain(RunnableEx runnableEx) {
        MUSThreadUtil.postMainThread(runnableEx);
    }

    @NonNull
    public WeexValue getArg(WeexValue[] weexValueArr, int i) {
        if (i >= weexValueArr.length) {
            return WeexValueImpl.ofUndefined();
        }
        return weexValueArr[i];
    }

    @Nullable
    public WeexCallback getCallback(WeexValue[] weexValueArr, int i) throws Exception {
        return getArg(weexValueArr, i).toFunctionOrNull(getWeexInstance());
    }

    @NonNull
    public void argCount(WeexValue[] weexValueArr, int i) {
        while (i < weexValueArr.length) {
            WeexValue weexValue = weexValueArr[i];
            if (weexValue.getType() == WeexValue.Type.FUNCTION) {
                this.mWeexInstance.removeCallback(weexValue.getFunctionID());
            }
            i++;
        }
    }
}
