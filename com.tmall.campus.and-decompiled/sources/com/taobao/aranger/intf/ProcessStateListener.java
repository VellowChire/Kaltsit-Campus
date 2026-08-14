package com.taobao.aranger.intf;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface ProcessStateListener {
    void onProcessStart(String str);

    void onProcessStop(String str);
}
