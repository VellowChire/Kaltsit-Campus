package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes4.dex */
public interface Supplier<T> {
    @CanIgnoreReturnValue
    T get();
}
