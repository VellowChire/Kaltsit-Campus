package com.alibaba.ability.inject;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmDefault;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ISwitcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0017J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0017J\b\u0010\b\u001a\u00020\u0003H\u0017ø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u0091(0\u0001¨\u0006\t"}, m86443d2 = {"Lcom/alibaba/ability/inject/ISwitcher;", "", "enableParametersLog", "", "getMainThreadAbilities", "", "", "getMainThreadApis", "isConnectedAppDevTools", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface ISwitcher {
    @JvmDefault
    default boolean enableParametersLog() {
        return false;
    }

    @JvmDefault
    default boolean isConnectedAppDevTools() {
        return false;
    }

    @JvmDefault
    @NotNull
    default Set<String> getMainThreadAbilities() {
        return SetsKt__SetsKt.emptySet();
    }

    @JvmDefault
    @NotNull
    default Set<String> getMainThreadApis() {
        return SetsKt__SetsKt.emptySet();
    }
}
