package io.noties.prism4j;

import io.noties.prism4j.Prism4j;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface GrammarLocator {
    @Nullable
    Prism4j.Grammar grammar(@NotNull Prism4j prism4j, @NotNull String str);

    @NotNull
    Set<String> languages();
}
