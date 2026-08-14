package com.taobao.android.weex.musadapter;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AdapterMUSCallback implements MUSCallback {
    private final int callbackId;

    @NonNull
    private final WeakReference<MUSDKAdapterInstance> instance;
    private volatile boolean released = false;

    public AdapterMUSCallback(@NonNull MUSDKAdapterInstance mUSDKAdapterInstance, int i, Object obj) {
        this.instance = new WeakReference<>(mUSDKAdapterInstance);
        this.callbackId = i;
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSCallback
    @AnyThread
    public void invoke(Object... objArr) {
        MUSDKAdapterInstance mUSDKAdapterInstance;
        if (this.released || (mUSDKAdapterInstance = this.instance.get()) == null || mUSDKAdapterInstance.isDestroyed()) {
            return;
        }
        ((WeexInstanceImpl) mUSDKAdapterInstance.getWeexInstance()).invokeCallback(this.callbackId, transform(objArr), false);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSCallback
    public void invokeAndKeepAlive(Object... objArr) {
        MUSDKAdapterInstance mUSDKAdapterInstanceCheckInstance;
        if (this.released || (mUSDKAdapterInstanceCheckInstance = checkInstance()) == null || mUSDKAdapterInstanceCheckInstance.isDestroyed()) {
            return;
        }
        ((WeexInstanceImpl) mUSDKAdapterInstanceCheckInstance.getWeexInstance()).invokeCallback(this.callbackId, transform(objArr), true);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSCallback
    public void release() {
        MUSDKAdapterInstance mUSDKAdapterInstanceCheckInstance;
        if (this.released || (mUSDKAdapterInstanceCheckInstance = checkInstance()) == null || mUSDKAdapterInstanceCheckInstance.isDestroyed()) {
            return;
        }
        ((WeexInstanceImpl) mUSDKAdapterInstanceCheckInstance.getWeexInstance()).removeCallback(this.callbackId);
    }

    private MUSDKAdapterInstance checkInstance() {
        MUSDKAdapterInstance mUSDKAdapterInstance = this.instance.get();
        if (mUSDKAdapterInstance == null) {
            MUSLog.m78533w("[MUSCallback] MUSCallback is not valid because it is not alive");
            return null;
        }
        if (mUSDKAdapterInstance.isDestroyed()) {
            return null;
        }
        return mUSDKAdapterInstance;
    }

    @Nullable
    private WeexValue[] transform(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        WeexValue[] weexValueArr = new WeexValue[objArr.length];
        int i = 0;
        for (Object obj : objArr) {
            if (obj == null) {
                weexValueArr[i] = null;
                i++;
            } else {
                if (!WeexUtils.isValueTypeSupported(obj)) {
                    MUSLog.m78527e("[WeexCallbackImpl] input data is not supported", new Exception());
                    return new WeexValue[0];
                }
                weexValueArr[i] = WeexValueImpl.convert(obj);
                i++;
            }
        }
        return weexValueArr;
    }

    public void finalize() throws Throwable {
        try {
            if (this.released || this.instance.get() == null) {
                return;
            }
            ((WeexInstanceImpl) this.instance.get().getWeexInstance()).removeCallback(this.callbackId);
        } catch (Throwable unused) {
        }
    }
}
