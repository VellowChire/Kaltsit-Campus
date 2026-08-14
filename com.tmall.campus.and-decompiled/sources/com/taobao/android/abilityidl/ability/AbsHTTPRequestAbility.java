package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsHTTPRequestAbility extends AbsAbilityLifecycle {
    public abstract void send(@NotNull IAbilityContext iAbilityContext, @NotNull HTTPRequestParams hTTPRequestParams, @NotNull IHTTPRequestRequestEvents iHTTPRequestRequestEvents);
}
