package com.taobao.android.alimuise.page;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ResourceResponseCallback;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class SafeZCacheRequestCallback implements ResourceResponseCallback {
    public abstract void onFinish(ResourceResponse resourceResponse);

    @Override // com.taobao.zcache.ResourceResponseCallback
    public void finish(ResourceResponse resourceResponse) {
        try {
            onFinish(resourceResponse);
        } catch (Throwable th) {
            onFinishThrowError(th);
        }
    }

    public void onFinishThrowError(Throwable th) {
        MUSLog.m78528e(th);
    }
}
