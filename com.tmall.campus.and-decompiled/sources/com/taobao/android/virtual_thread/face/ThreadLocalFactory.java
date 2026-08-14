package com.taobao.android.virtual_thread.face;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface ThreadLocalFactory {

    public interface Supplier<T> {
        T get();
    }

    @NonNull
    <T> ThreadLocal<T> newThreadLocalWithInitial(@Nullable Supplier<? extends T> supplier);
}
