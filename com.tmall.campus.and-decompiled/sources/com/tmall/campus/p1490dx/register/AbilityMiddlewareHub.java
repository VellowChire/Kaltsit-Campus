package com.tmall.campus.p1490dx.register;

import com.alibaba.ability.middleware.IAbilityMiddleware;
import com.alibaba.ability.middleware.IMiddlewareHub;
import com.alibaba.ability.middleware.ProfileExtractorMiddleware;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AbilityMiddlewareHub.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/dx/register/AbilityMiddlewareHub;", "Lcom/alibaba/ability/middleware/IMiddlewareHub;", "()V", "get", "", "Lcom/alibaba/ability/middleware/IAbilityMiddleware;", "Lcom/alibaba/ability/middleware/MiddlewareList;", "abilityName", "", "namespace", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AbilityMiddlewareHub implements IMiddlewareHub {
    @Override // com.alibaba.ability.middleware.IMiddlewareHub
    @NotNull
    public List<IAbilityMiddleware> get(@NotNull String abilityName, @NotNull String namespace) {
        Intrinsics.checkNotNullParameter(abilityName, "abilityName");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        return CollectionsKt__CollectionsJVMKt.listOf(new ProfileExtractorMiddleware());
    }
}
