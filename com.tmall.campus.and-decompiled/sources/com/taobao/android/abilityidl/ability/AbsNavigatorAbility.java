package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsNavigatorAbility extends AbsAbilityLifecycle {
    public abstract void close(@NotNull IAbilityContext iAbilityContext, @NotNull NavigatorCloseParams navigatorCloseParams, @NotNull INavigatorActionEvents iNavigatorActionEvents);

    public abstract void openExternalURL(@NotNull IAbilityContext iAbilityContext, @NotNull NavigatorOpenURLParams navigatorOpenURLParams, @NotNull INavigatorOpenExternalURLEvents iNavigatorOpenExternalURLEvents);

    public abstract void openURL(@NotNull IAbilityContext iAbilityContext, @NotNull NavigatorOpenURLParams navigatorOpenURLParams, @NotNull INavigatorActionEvents iNavigatorActionEvents);

    public abstract void removeSystemBackBlockListener(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void replace(@NotNull IAbilityContext iAbilityContext, @NotNull NavigatorOpenURLParams navigatorOpenURLParams, @NotNull INavigatorActionEvents iNavigatorActionEvents);

    public abstract void setSystemBackBlockListener(@NotNull IAbilityContext iAbilityContext, @NotNull INavigatorSystemBackBlockListener iNavigatorSystemBackBlockListener);
}
