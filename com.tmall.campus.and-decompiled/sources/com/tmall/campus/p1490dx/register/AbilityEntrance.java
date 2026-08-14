package com.tmall.campus.p1490dx.register;

import com.alibaba.ability.InterfaceInjection;
import com.alibaba.ability.builder.AbilityBuilderBox;
import com.alibaba.ability.builder.AbilityBuilderBoxMap;
import com.alibaba.ability.builder.IAbilityBuilder;
import com.alibaba.ability.hub.AbilityHubStorage;
import com.alibaba.ability.hub.IAbilityHub;
import com.alibaba.ability.inject.ILogging;
import com.alibaba.ability.inject.ISwitcher;
import com.alibaba.ability.middleware.MiddlewareHubStorage;
import com.tmall.campus.logger.Logger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityEntrance.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/dx/register/AbilityEntrance;", "", "", "init", "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "gInitiated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<init>", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AbilityEntrance {

    @NotNull
    public static final AbilityEntrance INSTANCE = new AbilityEntrance();

    @NotNull
    public static AtomicBoolean gInitiated = new AtomicBoolean(false);

    @JvmStatic
    public static final void init() {
        if (gInitiated.compareAndSet(false, true)) {
            AbilityHubStorage.setAbilityHub(new IAbilityHub() { // from class: com.tmall.campus.dx.register.AbilityEntrance.init.1

                @NotNull
                public final String STATIC_ABILITY_MAP = "staticAbilityMap";

                {
                    AbilityBuilderBoxMap.INSTANCE.putMapBuilder("staticAbilityMap", AbilityStaticMap.class);
                }

                @Override // com.alibaba.ability.hub.IAbilityHub
                @Nullable
                public IAbilityBuilder get(@NotNull String name, @NotNull String namespace, @NotNull String businessId) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(namespace, "namespace");
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    AbilityBuilderBox abilityBuilderBox = AbilityBuilderBoxMap.INSTANCE.get(name, this.STATIC_ABILITY_MAP);
                    if (abilityBuilderBox != null) {
                        return abilityBuilderBox.get(namespace);
                    }
                    return null;
                }
            });
            MiddlewareHubStorage.setMiddlewareHub(new AbilityMiddlewareHub());
            InterfaceInjection interfaceInjection = InterfaceInjection.INSTANCE;
            interfaceInjection.setSwitcher(new ISwitcher() { // from class: com.tmall.campus.dx.register.AbilityEntrance.init.2
                @Override // com.alibaba.ability.inject.ISwitcher
                public boolean isConnectedAppDevTools() {
                    return false;
                }
            });
            interfaceInjection.setLogging(new ILogging() { // from class: com.tmall.campus.dx.register.AbilityEntrance.init.3
                @Override // com.alibaba.ability.inject.ILogging
                public void rvLog(int level, @NotNull String module, @NotNull String eventName, @Nullable String traceId, @Nullable String parentId, @Nullable Map<String, ? extends Object> ext) {
                    Intrinsics.checkNotNullParameter(module, "module");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Logger.i$default(Logger.INSTANCE, "Megability", "level : " + level + ", module: " + module + ", eventName: " + eventName + ", traceId: " + traceId + ", parentId: " + parentId + ", ext: " + ext, null, 4, null);
                }

                @Override // com.alibaba.ability.inject.ILogging
                public void tLogE(@NotNull String module, @NotNull String tag, @NotNull String msg) {
                    Intrinsics.checkNotNullParameter(module, "module");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Logger.e$default(Logger.INSTANCE, "Megability", "module: " + module + ", tag: " + tag + ", msg: " + msg, null, 4, null);
                }

                @Override // com.alibaba.ability.inject.ILogging
                public void tLogI(@NotNull String module, @NotNull String tag, @NotNull String msg) {
                    Intrinsics.checkNotNullParameter(module, "module");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Logger.i$default(Logger.INSTANCE, "Megability", "module: " + module + ", tag: " + tag + ", msg: " + msg, null, 4, null);
                }
            });
        }
    }
}
