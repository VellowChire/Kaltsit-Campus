package com.alibaba.ability.middleware;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMiddlewareHub.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦\u0002¨\u0006\t"}, m86443d2 = {"Lcom/alibaba/ability/middleware/IMiddlewareHub;", "", "get", "", "Lcom/alibaba/ability/middleware/IAbilityMiddleware;", "Lcom/alibaba/ability/middleware/MiddlewareList;", "abilityName", "", "namespace", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IMiddlewareHub {
    @NotNull
    List<IAbilityMiddleware> get(@NotNull String abilityName, @NotNull String namespace);
}
