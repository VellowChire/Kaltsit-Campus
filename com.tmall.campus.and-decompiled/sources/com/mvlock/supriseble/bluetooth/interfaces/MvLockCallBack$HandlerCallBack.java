package com.mvlock.supriseble.bluetooth.interfaces;

import com.clj.fastble.exception.BleException;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MvLockCallBack.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m86443d2 = {"com/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$HandlerCallBack", "", "", AtomString.ATOM_EXT_current, "total", "", "justWrite", "", "onWriteSuccess", "(II[B)V", "Lcom/clj/fastble/exception/BleException;", "exception", "onWriteFailure", "(Lcom/clj/fastble/exception/BleException;)V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface MvLockCallBack$HandlerCallBack {
    void onWriteFailure(@Nullable BleException exception);

    void onWriteSuccess(int current, int total, @NotNull byte[] justWrite);
}
