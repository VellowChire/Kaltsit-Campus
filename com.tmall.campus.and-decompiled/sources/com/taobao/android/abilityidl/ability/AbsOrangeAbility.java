package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Orange.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsOrangeAbility extends AbsAbilityLifecycle {
    public abstract void downloadConfigWithParams(@NotNull IAbilityContext iAbilityContext, @NotNull OrangeBetaParams orangeBetaParams, @NotNull IAbilityCallback iAbilityCallback);

    @NotNull
    public abstract Result<String, ErrorResult> get(@NotNull IAbilityContext iAbilityContext, @NotNull OrangeGetParams orangeGetParams);

    @NotNull
    public abstract Result<String, ErrorResult> getCustomGroup(@NotNull IAbilityContext iAbilityContext, @NotNull OrangeGetGroupParams orangeGetGroupParams);

    @NotNull
    public abstract Result<Map<String, Object>, ErrorResult> getIndexAndConfigs(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Map<String, Object>, ErrorResult> getStandardGroup(@NotNull IAbilityContext iAbilityContext, @NotNull OrangeGetGroupParams orangeGetGroupParams);
}
