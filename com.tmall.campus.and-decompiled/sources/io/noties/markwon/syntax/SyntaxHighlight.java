package io.noties.markwon.syntax;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface SyntaxHighlight {
    @NonNull
    CharSequence highlight(@Nullable String str, @NonNull String str2, StringBuilder sb);
}
