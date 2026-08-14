package com.alibaba.ability.hub;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AbilityHubStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\nR(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR(\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u000b\u0010\u0004\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\b¨\u0006\u0010"}, m86443d2 = {"Lcom/alibaba/ability/hub/AbilityHubStorage;", "", "Lcom/alibaba/ability/hub/IAbilityHub;", "abilityHub", "Lcom/alibaba/ability/hub/IAbilityHub;", "getAbilityHub", "()Lcom/alibaba/ability/hub/IAbilityHub;", "setAbilityHub", "(Lcom/alibaba/ability/hub/IAbilityHub;)V", "getAbilityHub$annotations", "()V", "rocketAbilityHub", "getRocketAbilityHub", "setRocketAbilityHub", "getRocketAbilityHub$annotations", "<init>", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class AbilityHubStorage {

    @NotNull
    public static final AbilityHubStorage INSTANCE = new AbilityHubStorage();
    public static IAbilityHub abilityHub;
    public static IAbilityHub rocketAbilityHub;

    @NotNull
    public static final IAbilityHub getAbilityHub() {
        IAbilityHub iAbilityHub = abilityHub;
        if (iAbilityHub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("abilityHub");
        }
        return iAbilityHub;
    }

    public static final void setAbilityHub(@NotNull IAbilityHub iAbilityHub) {
        Intrinsics.checkNotNullParameter(iAbilityHub, "<set-?>");
        abilityHub = iAbilityHub;
    }

    @NotNull
    public static final IAbilityHub getRocketAbilityHub() {
        IAbilityHub iAbilityHub = rocketAbilityHub;
        if (iAbilityHub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rocketAbilityHub");
        }
        return iAbilityHub;
    }
}
