package com.taobao.android.rocket;

import com.alibaba.ability.builder.IAbilityBuilder;
import com.alibaba.ability.hub.IAbilityHub;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RocketAbilityHubWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class RocketAbilityHubWrapper implements IAbilityHub {

    @Nullable
    private IAbilityHub abilityHub;

    @Nullable
    public final IAbilityHub getAbilityHub() {
        return this.abilityHub;
    }

    public final void setAbilityHub(@Nullable IAbilityHub iAbilityHub) {
        this.abilityHub = iAbilityHub;
    }

    @Override // com.alibaba.ability.hub.IAbilityHub
    @Nullable
    public IAbilityBuilder get(@NotNull String name, @NotNull String namespace, @NotNull String businessId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (this.abilityHub == null) {
            try {
                Method method = Class.forName("com.alibaba.rocket.ability.RocketEntrance").getMethod("getAbilityHub", new Class[0]);
                Object objInvoke = method != null ? method.invoke(null, new Object[0]) : null;
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.alibaba.ability.hub.IAbilityHub");
                }
                this.abilityHub = (IAbilityHub) objInvoke;
            } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException unused) {
            }
        }
        IAbilityHub iAbilityHub = this.abilityHub;
        if (iAbilityHub != null) {
            return iAbilityHub.get(name, namespace, businessId);
        }
        return null;
    }
}
