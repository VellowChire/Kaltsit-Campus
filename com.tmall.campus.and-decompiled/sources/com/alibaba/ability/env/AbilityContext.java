package com.alibaba.ability.env;

import android.view.View;
import com.alibaba.ability.env.IAbilityContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b.\u0010/B\u0013\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b.\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00061"}, m86443d2 = {"Lcom/alibaba/ability/env/AbilityContext;", "Lcom/alibaba/ability/env/IAbilityContext;", "Lcom/alibaba/ability/env/PerfTracer;", "tracer", "Lcom/alibaba/ability/env/PerfTracer;", "getTracer", "()Lcom/alibaba/ability/env/PerfTracer;", "", "pageId", "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "bindingID", "getBindingID", "setBindingID", "Lcom/alibaba/ability/env/IAbilityEnv;", SignConstants.MIDDLE_PARAM_ENV, "Lcom/alibaba/ability/env/IAbilityEnv;", "getEnv", "()Lcom/alibaba/ability/env/IAbilityEnv;", "setEnv", "(Lcom/alibaba/ability/env/IAbilityEnv;)V", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "invokeViewRef", "Ljava/lang/ref/WeakReference;", "getInvokeViewRef", "()Ljava/lang/ref/WeakReference;", "setInvokeViewRef", "(Ljava/lang/ref/WeakReference;)V", "", "userContext", "Ljava/lang/Object;", "getUserContext", "()Ljava/lang/Object;", "setUserContext", "(Ljava/lang/Object;)V", "", "userDataMap", "Ljava/util/Map;", "getUserDataMap", "()Ljava/util/Map;", "setUserDataMap", "(Ljava/util/Map;)V", "<init>", "()V", "pEnv", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class AbilityContext implements IAbilityContext {

    @Nullable
    public String bindingID;

    @Nullable
    public IAbilityEnv env;

    @Nullable
    public WeakReference<View> invokeViewRef;

    @Nullable
    public String pageId;

    @NotNull
    public final PerfTracer tracer;

    @Nullable
    public Object userContext;

    @Nullable
    public Map<String, Object> userDataMap;

    public AbilityContext() {
        this.tracer = new PerfTracer();
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @NotNull
    public IAbilityEnv getAbilityEnv() {
        return IAbilityContext.DefaultImpls.getAbilityEnv(this);
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public View getInvokeView() {
        return IAbilityContext.DefaultImpls.getInvokeView(this);
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public <T> T getUserData(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) IAbilityContext.DefaultImpls.getUserData(this, key);
    }

    @NotNull
    public IAbilityContext withInvokeView(@Nullable View view) {
        return IAbilityContext.DefaultImpls.withInvokeView(this, view);
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @NotNull
    public IAbilityContext withUserData(@NotNull String key, @NotNull Object data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        return IAbilityContext.DefaultImpls.withUserData(this, key, data);
    }

    public AbilityContext(@Nullable IAbilityEnv iAbilityEnv) {
        this();
        setEnv(iAbilityEnv);
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @NotNull
    public PerfTracer getTracer() {
        return this.tracer;
    }

    public void setPageId(@Nullable String str) {
        this.pageId = str;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public String getBindingID() {
        return this.bindingID;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    public void setBindingID(@Nullable String str) {
        this.bindingID = str;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public IAbilityEnv getEnv() {
        return this.env;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    public void setEnv(@Nullable IAbilityEnv iAbilityEnv) {
        this.env = iAbilityEnv;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public WeakReference<View> getInvokeViewRef() {
        return this.invokeViewRef;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    public void setInvokeViewRef(@Nullable WeakReference<View> weakReference) {
        this.invokeViewRef = weakReference;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public Object getUserContext() {
        return this.userContext;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    public void setUserContext(@Nullable Object obj) {
        this.userContext = obj;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    @Nullable
    public Map<String, Object> getUserDataMap() {
        return this.userDataMap;
    }

    @Override // com.alibaba.ability.env.IAbilityContext
    public void setUserDataMap(@Nullable Map<String, Object> map) {
        this.userDataMap = map;
    }
}
