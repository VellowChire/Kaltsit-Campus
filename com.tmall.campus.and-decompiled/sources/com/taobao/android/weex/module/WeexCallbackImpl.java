package com.taobao.android.weex.module;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexCallbackImpl implements WeexCallback {
    private final int callbackId;

    @NonNull
    private final WeakReference<WeexInstance> instance;
    private volatile boolean released = false;

    public WeexCallbackImpl(@NonNull WeexInstance weexInstance, long j) {
        this.instance = new WeakReference<>(weexInstance);
        this.callbackId = Long.valueOf(j).intValue();
    }

    @Override // com.taobao.android.weex.WeexCallback
    @AnyThread
    public void invoke(Object... objArr) {
        WeexInstance weexInstance;
        if (this.released || (weexInstance = this.instance.get()) == null || this.released) {
            return;
        }
        ((WeexInstanceImpl) weexInstance).invokeCallback(this.callbackId, transform(objArr), false);
    }

    @Override // com.taobao.android.weex.WeexCallback
    public void invokeAndKeepAlive(Object... objArr) {
        WeexInstance weexInstanceCheckInstance;
        if (this.released || (weexInstanceCheckInstance = checkInstance()) == null) {
            return;
        }
        ((WeexInstanceImpl) weexInstanceCheckInstance).invokeCallback(this.callbackId, transform(objArr), true);
    }

    @Override // com.taobao.android.weex.WeexCallback
    public void release() {
        WeexInstance weexInstanceCheckInstance;
        if (this.released || (weexInstanceCheckInstance = checkInstance()) == null || this.released) {
            return;
        }
        ((WeexInstanceImpl) weexInstanceCheckInstance).removeCallback(this.callbackId);
    }

    private WeexInstance checkInstance() {
        WeexInstance weexInstance = this.instance.get();
        if (weexInstance != null) {
            return weexInstance;
        }
        MUSLog.m78533w("[WeexCallbackImpl] WeexCallbackImpl is not valid because it is not alive");
        return null;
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
            ((WeexInstanceImpl) this.instance.get()).removeCallback(this.callbackId);
        } catch (Throwable unused) {
        }
    }
}
