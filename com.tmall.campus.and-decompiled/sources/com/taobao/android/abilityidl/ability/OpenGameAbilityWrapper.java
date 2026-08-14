package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OpenGame.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenGameAbilityWrapper extends AbsAbilityWrapper<AbsOpenGameAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameAbilityWrapper(@NotNull AbsOpenGameAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (api.hashCode() != -1138330660 || !api.equals("onFirstFrame")) {
            return null;
        }
        getAbilityImpl().onFirstFrame(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
