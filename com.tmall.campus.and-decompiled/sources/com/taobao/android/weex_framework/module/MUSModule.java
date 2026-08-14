package com.taobao.android.weex_framework.module;

import android.content.Intent;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public class MUSModule implements Serializable {
    private MUSInstance mAdapterInstance;
    private final MUSDKInstance mInstance;
    private Set<String> mModuleMethods = new HashSet();
    private final String mModuleName;

    public boolean isGenerated() {
        return false;
    }

    @MainThread
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public Object onDispatchMethod(MUSModule mUSModule, String str, MUSValue[] mUSValueArr, Object obj) {
        return null;
    }

    public void onModuleCreate(MUSModule mUSModule) {
    }

    public void onModuleDestroy(MUSModule mUSModule) {
    }

    @WorkerThread
    public MUSModule(String str, MUSDKInstance mUSDKInstance) {
        this.mModuleName = str;
        this.mInstance = mUSDKInstance;
        onModuleCreate(this);
    }

    public String getModuleName() {
        return this.mModuleName;
    }

    public MUSInstance getInstance() {
        MUSInstance mUSInstance = this.mAdapterInstance;
        return mUSInstance != null ? mUSInstance : this.mInstance;
    }

    @MainThread
    public final void destroy() {
        onDestroy();
    }

    @MainThread
    public void onDestroy() {
        onModuleDestroy(this);
    }

    public Object dispatchMethod(String str, MUSValue[] mUSValueArr, Object obj) {
        return onDispatchMethod(this, str, mUSValueArr, obj);
    }

    public Object dispatchMethodToMain(Runnable runnable) {
        if (getInstance() != null && !getInstance().isDestroyed()) {
            WeexTracing.flowBegin("Inst#callModule/post", WeexTracing.tracingID());
            ((MUSDKInstance) getInstance()).postTaskToMain(runnable);
        }
        return null;
    }

    public MUSValue getArgument(MUSValue[] mUSValueArr, int i) {
        if (i >= mUSValueArr.length) {
            return null;
        }
        return mUSValueArr[i];
    }

    public Set<String> getMethods() {
        return this.mModuleMethods;
    }

    public void setAdapterInstance(MUSInstance mUSInstance) {
        this.mAdapterInstance = mUSInstance;
    }
}
