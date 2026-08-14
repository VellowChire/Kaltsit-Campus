package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.abilitykit.utils.AKConst;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Loading.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LoadingAbilityWrapper extends AbsAbilityWrapper<AbsLoadingAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingAbilityWrapper(@NotNull AbsLoadingAbility impl) {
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
        int iHashCode = api.hashCode();
        if (iHashCode != 3202370) {
            if (iHashCode != 3529469 || !api.equals("show")) {
                return null;
            }
            try {
                getAbilityImpl().show(context, new LoadingParams(params), new DefaultAbilityCallback(callback));
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (!api.equals(AKConst.API_HIDE)) {
            return null;
        }
        getAbilityImpl().hide(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
