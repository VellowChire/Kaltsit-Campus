package com.taobao.android.weex_framework.util;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Output<T> {
    private boolean set = false;

    @Nullable
    private T value;

    public void set(@Nullable T t) {
        this.value = t;
        this.set = true;
    }

    public boolean isSet() {
        return this.set;
    }

    @Nullable
    public T get() {
        return this.value;
    }
}
