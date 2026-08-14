package com.alibaba.android.common;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public interface ServiceProxy {
    Context getApplicationContext();

    Object getService(String str);
}
