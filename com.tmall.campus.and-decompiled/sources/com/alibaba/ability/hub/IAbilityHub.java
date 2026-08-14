package com.alibaba.ability.hub;

import com.alibaba.ability.builder.IAbilityBuilder;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityHubStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, m86443d2 = {"Lcom/alibaba/ability/hub/IAbilityHub;", "", "get", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "name", "", "namespace", Constants.KEY_BUSINESSID, "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbilityHub {
    @Nullable
    IAbilityBuilder get(@NotNull String name, @NotNull String namespace, @NotNull String businessId);
}
