package com.taobao.zcache.core;

import androidx.annotation.Keep;
import com.taobao.zcache.Error;
import com.taobao.zcache.PackUpdateFinishedCallback;
import com.taobao.zcache.PackUpdateResultCallback;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public class PackUpdateCallback {
    public PackUpdateFinishedCallback finishedCallback = null;
    public PackUpdateResultCallback resultCallback;

    public void finish(String str, boolean z, int i, String str2) {
        Error error = i != 0 ? new Error(i, str2) : null;
        PackUpdateFinishedCallback packUpdateFinishedCallback = this.finishedCallback;
        if (packUpdateFinishedCallback != null) {
            packUpdateFinishedCallback.finish(str, error);
        }
    }
}
