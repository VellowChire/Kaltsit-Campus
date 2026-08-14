package com.alibaba.ability.env;

import android.content.Context;
import com.alibaba.ability.env.IAbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityEnv.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010 ¨\u0006$"}, m86443d2 = {"Lcom/alibaba/ability/env/AbilityEnv;", "Lcom/alibaba/ability/env/IAbilityEnv;", "", "namespace", "Ljava/lang/String;", "getNamespace", "()Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "contextRef", "Ljava/lang/ref/WeakReference;", "getContextRef", "()Ljava/lang/ref/WeakReference;", "setContextRef", "(Ljava/lang/ref/WeakReference;)V", "", "userEnvRef", "Ljava/lang/Object;", "getUserEnvRef", "()Ljava/lang/Object;", "setUserEnvRef", "(Ljava/lang/Object;)V", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "adapter", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "getAdapter", "()Lcom/alibaba/ability/hub/AbilityHubAdapter;", "setAdapter", "(Lcom/alibaba/ability/hub/AbilityHubAdapter;)V", "businessID", "getBusinessID", "setBusinessID", "(Ljava/lang/String;)V", "nsp", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public class AbilityEnv implements IAbilityEnv {

    @Nullable
    public AbilityHubAdapter adapter;

    @NotNull
    public String businessID;

    @Nullable
    public WeakReference<Context> contextRef;

    @NotNull
    public final String namespace;

    @Nullable
    public Object userEnvRef;

    @JvmOverloads
    public AbilityEnv(@NotNull String businessID, @NotNull String nsp) {
        Intrinsics.checkNotNullParameter(businessID, "businessID");
        Intrinsics.checkNotNullParameter(nsp, "nsp");
        this.businessID = businessID;
        String lowerCase = nsp.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.namespace = lowerCase;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @Nullable
    public Context getContext() {
        return IAbilityEnv.DefaultImpls.getContext(this);
    }

    @Nullable
    public <T> T getUserEnv() {
        return (T) IAbilityEnv.DefaultImpls.getUserEnv(this);
    }

    @NotNull
    public IAbilityEnv withContext(@Nullable Context context) {
        return IAbilityEnv.DefaultImpls.withContext(this, context);
    }

    @NotNull
    public IAbilityEnv withUserEnv(@Nullable Object obj) {
        return IAbilityEnv.DefaultImpls.withUserEnv(this, obj);
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @NotNull
    public String getBusinessID() {
        return this.businessID;
    }

    public /* synthetic */ AbilityEnv(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @NotNull
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @Nullable
    public WeakReference<Context> getContextRef() {
        return this.contextRef;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    public void setContextRef(@Nullable WeakReference<Context> weakReference) {
        this.contextRef = weakReference;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @Nullable
    public Object getUserEnvRef() {
        return this.userEnvRef;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    public void setUserEnvRef(@Nullable Object obj) {
        this.userEnvRef = obj;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    @Nullable
    public AbilityHubAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.alibaba.ability.env.IAbilityEnv
    public void setAdapter(@Nullable AbilityHubAdapter abilityHubAdapter) {
        this.adapter = abilityHubAdapter;
    }
}
