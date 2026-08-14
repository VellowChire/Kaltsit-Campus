package com.alibaba.ability.builder;

import com.alibaba.ability.IAbility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAbilityBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\n8&X¦\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m86443d2 = {"Lcom/alibaba/ability/builder/IAbilityBuilder;", "", "", "api", "", "canIUse", "(Ljava/lang/String;)Z", "Lcom/alibaba/ability/IAbility;", "build", "()Lcom/alibaba/ability/IAbility;", "", "getApiThreadMode", "(Ljava/lang/String;)I", "getLifeCycle", "()I", "getLifeCycle$annotations", "()V", "lifeCycle", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbilityBuilder {

    /* JADX INFO: compiled from: IAbilityBuilder.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static int getApiThreadMode(@NotNull IAbilityBuilder iAbilityBuilder, @NotNull String api) {
            Intrinsics.checkNotNullParameter(api, "api");
            return 2;
        }
    }

    @Nullable
    IAbility build();

    boolean canIUse(@NotNull String api);

    int getApiThreadMode(@NotNull String api);

    int getLifeCycle();
}
