package com.baidu.mobads.sdk.internal.p231a;

import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5689a extends IOAdEvent {
    @NonNull
    IAdInterListener getDelegator();

    Object handleEvent(String str, String str2, Object[] objArr);
}
