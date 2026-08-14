package com.alibaba.ability.builder;

import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityBuilderBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/alibaba/ability/builder/AbilityBuilderBox;", "", "", "nsp", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "get", "(Ljava/lang/String;)Lcom/alibaba/ability/builder/IAbilityBuilder;", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "abilityBuilder", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "getAbilityBuilder", "()Lcom/alibaba/ability/builder/IAbilityBuilder;", "", "namespaces", "Ljava/util/Set;", "getNamespaces", "()Ljava/util/Set;", "<init>", "(Lcom/alibaba/ability/builder/IAbilityBuilder;Ljava/util/Set;)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class AbilityBuilderBox {

    @NotNull
    public final IAbilityBuilder abilityBuilder;

    @NotNull
    public final Set<String> namespaces;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbilityBuilderBox)) {
            return false;
        }
        AbilityBuilderBox abilityBuilderBox = (AbilityBuilderBox) other;
        return Intrinsics.areEqual(this.abilityBuilder, abilityBuilderBox.abilityBuilder) && Intrinsics.areEqual(this.namespaces, abilityBuilderBox.namespaces);
    }

    public int hashCode() {
        IAbilityBuilder iAbilityBuilder = this.abilityBuilder;
        int iHashCode = (iAbilityBuilder != null ? iAbilityBuilder.hashCode() : 0) * 31;
        Set<String> set = this.namespaces;
        return iHashCode + (set != null ? set.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AbilityBuilderBox(abilityBuilder=" + this.abilityBuilder + ", namespaces=" + this.namespaces + ")";
    }

    @JvmOverloads
    public AbilityBuilderBox(@NotNull IAbilityBuilder abilityBuilder, @NotNull Set<String> namespaces) {
        Intrinsics.checkNotNullParameter(abilityBuilder, "abilityBuilder");
        Intrinsics.checkNotNullParameter(namespaces, "namespaces");
        this.abilityBuilder = abilityBuilder;
        this.namespaces = namespaces;
    }

    public /* synthetic */ AbilityBuilderBox(IAbilityBuilder iAbilityBuilder, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iAbilityBuilder, (i & 2) != 0 ? SetsKt__SetsKt.emptySet() : set);
    }

    @Nullable
    public final IAbilityBuilder get(@Nullable String nsp) {
        if (TextUtils.isEmpty(nsp)) {
            return this.abilityBuilder;
        }
        if (this.namespaces.isEmpty() || CollectionsKt___CollectionsKt.contains(this.namespaces, nsp)) {
            return this.abilityBuilder;
        }
        return null;
    }
}
