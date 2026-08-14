package com.taobao.android.abilitykit.mega;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.builder.IAbilityBuilder;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaHubBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class Mega2AKBuilder<DATA> implements AKIBuilderAbility<DATA> {
    private final String megaApi;
    private final IAbilityBuilder megaBuilder;

    public Mega2AKBuilder(@NotNull IAbilityBuilder megaBuilder, @NotNull String megaApi) {
        Intrinsics.checkNotNullParameter(megaBuilder, "megaBuilder");
        Intrinsics.checkNotNullParameter(megaApi, "megaApi");
        this.megaBuilder = megaBuilder;
        this.megaApi = megaApi;
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @Nullable
    public AKBaseAbility<?> build(@Nullable DATA data) {
        IAbility iAbilityBuild = this.megaBuilder.build();
        if (iAbilityBuild == null) {
            return null;
        }
        return new MegaWrapper(iAbilityBuild, null, this.megaApi, null, 8, null);
    }
}
