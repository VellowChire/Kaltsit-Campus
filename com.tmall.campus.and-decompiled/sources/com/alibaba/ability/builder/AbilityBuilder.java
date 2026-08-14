package com.alibaba.ability.builder;

import com.alibaba.ability.IAbility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B5\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\u0010\fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, m86443d2 = {"Lcom/alibaba/ability/builder/AbilityBuilder;", "T", "Lcom/alibaba/ability/IAbility;", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "abilityClass", "Ljava/lang/Class;", "lifeCycle", "", "apiSpecs", "", "", "Lcom/alibaba/ability/builder/ApiSpec;", "(Ljava/lang/Class;ILjava/util/Map;)V", "getApiSpecs", "()Ljava/util/Map;", "getLifeCycle", "()I", "build", "()Lcom/alibaba/ability/IAbility;", "canIUse", "", "api", "getApiThreadMode", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public class AbilityBuilder<T extends IAbility> implements IAbilityBuilder {
    private final Class<T> abilityClass;

    @NotNull
    private final Map<String, ApiSpec> apiSpecs;
    private final int lifeCycle;

    @JvmOverloads
    public AbilityBuilder(@NotNull Class<T> cls) {
        this(cls, 0, null, 6, null);
    }

    @JvmOverloads
    public AbilityBuilder(@NotNull Class<T> cls, int i) {
        this(cls, i, null, 4, null);
    }

    @JvmOverloads
    public AbilityBuilder(@NotNull Class<T> abilityClass, int i, @NotNull Map<String, ApiSpec> apiSpecs) {
        Intrinsics.checkNotNullParameter(abilityClass, "abilityClass");
        Intrinsics.checkNotNullParameter(apiSpecs, "apiSpecs");
        this.abilityClass = abilityClass;
        this.lifeCycle = i;
        this.apiSpecs = apiSpecs;
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public int getLifeCycle() {
        return this.lifeCycle;
    }

    public /* synthetic */ AbilityBuilder(Class cls, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i2 & 2) != 0 ? 4 : i, (i2 & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    @NotNull
    public Map<String, ApiSpec> getApiSpecs() {
        return this.apiSpecs;
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public boolean canIUse(@NotNull String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (getApiSpecs().isEmpty()) {
            return true;
        }
        return getApiSpecs().containsKey(api);
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    @Nullable
    public T build() {
        try {
            return this.abilityClass.newInstance();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public int getApiThreadMode(@NotNull String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        ApiSpec apiSpec = getApiSpecs().get(api);
        if (apiSpec != null) {
            return apiSpec.getThreadMode();
        }
        return 1;
    }
}
