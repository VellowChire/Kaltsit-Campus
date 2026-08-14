package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface HashFunction {
    <T> HashCode hashObject(T t, Funnel<? super T> funnel);

    Hasher newHasher();
}
