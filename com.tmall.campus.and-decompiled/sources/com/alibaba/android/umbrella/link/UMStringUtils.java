package com.alibaba.android.umbrella.link;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class UMStringUtils {
    public static boolean isEmpty(@Nullable CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean isNotEmpty(@Nullable CharSequence charSequence) {
        return !isEmpty(charSequence);
    }
}
