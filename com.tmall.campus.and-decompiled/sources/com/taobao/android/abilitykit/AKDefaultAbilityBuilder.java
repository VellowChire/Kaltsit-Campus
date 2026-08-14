package com.taobao.android.abilitykit;

import com.taobao.android.abilitykit.AKBaseAbility;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AKDefaultAbilityBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AKDefaultAbilityBuilder<T extends AKBaseAbility<?>> implements AKIBuilderAbility<T> {
    private final Class<T> abilityClass;

    public AKDefaultAbilityBuilder(@NotNull Class<T> abilityClass) {
        Intrinsics.checkNotNullParameter(abilityClass, "abilityClass");
        this.abilityClass = abilityClass;
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @Nullable
    public AKBaseAbility<?> build(@Nullable T t) {
        try {
            return this.abilityClass.newInstance();
        } catch (Exception unused) {
            return null;
        }
    }
}
