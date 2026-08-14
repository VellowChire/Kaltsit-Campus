package com.alibaba.ability.middleware;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MiddlewareHubStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/alibaba/ability/middleware/MiddlewareHubStorage;", "", "()V", "middlewareHub", "Lcom/alibaba/ability/middleware/IMiddlewareHub;", "getMiddlewareHub$annotations", "getMiddlewareHub", "()Lcom/alibaba/ability/middleware/IMiddlewareHub;", "setMiddlewareHub", "(Lcom/alibaba/ability/middleware/IMiddlewareHub;)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MiddlewareHubStorage {

    @NotNull
    public static final MiddlewareHubStorage INSTANCE = new MiddlewareHubStorage();
    public static IMiddlewareHub middlewareHub;

    @NotNull
    public static final IMiddlewareHub getMiddlewareHub() {
        IMiddlewareHub iMiddlewareHub = middlewareHub;
        if (iMiddlewareHub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middlewareHub");
        }
        return iMiddlewareHub;
    }

    public static final void setMiddlewareHub(@NotNull IMiddlewareHub iMiddlewareHub) {
        Intrinsics.checkNotNullParameter(iMiddlewareHub, "<set-?>");
        middlewareHub = iMiddlewareHub;
    }
}
