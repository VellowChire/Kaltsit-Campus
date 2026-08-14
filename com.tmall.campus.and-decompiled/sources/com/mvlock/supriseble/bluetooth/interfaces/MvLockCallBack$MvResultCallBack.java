package com.mvlock.supriseble.bluetooth.interfaces;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MvLockCallBack.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m86443d2 = {"com/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack", "", "", "result", "", "onSuccess", "(Ljava/lang/String;)V", "onFail", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface MvLockCallBack$MvResultCallBack {
    void onFail(@NotNull String result);

    void onSuccess(@NotNull String result);
}
