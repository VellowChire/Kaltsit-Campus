package com.alibaba.ability.env;

import android.content.Context;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.hub.AbilityHubAdapter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAbilityEnv.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\f\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00018&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m86443d2 = {"Lcom/alibaba/ability/env/IAbilityEnv;", "", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "getNamespace", "()Ljava/lang/String;", "namespace", "getBusinessID", "setBusinessID", "(Ljava/lang/String;)V", "businessID", "Ljava/lang/ref/WeakReference;", "getContextRef", "()Ljava/lang/ref/WeakReference;", "setContextRef", "(Ljava/lang/ref/WeakReference;)V", "contextRef", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "getAdapter", "()Lcom/alibaba/ability/hub/AbilityHubAdapter;", "setAdapter", "(Lcom/alibaba/ability/hub/AbilityHubAdapter;)V", "adapter", "getUserEnvRef", "()Ljava/lang/Object;", "setUserEnvRef", "(Ljava/lang/Object;)V", "userEnvRef", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbilityEnv {
    @Nullable
    AbilityHubAdapter getAdapter();

    @NotNull
    String getBusinessID();

    @Nullable
    Context getContext();

    @Nullable
    WeakReference<Context> getContextRef();

    @NotNull
    String getNamespace();

    @Nullable
    Object getUserEnvRef();

    void setAdapter(@Nullable AbilityHubAdapter abilityHubAdapter);

    void setContextRef(@Nullable WeakReference<Context> weakReference);

    void setUserEnvRef(@Nullable Object obj);

    /* JADX INFO: compiled from: IAbilityEnv.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class DefaultImpls {
        @Nullable
        public static Context getContext(@NotNull IAbilityEnv iAbilityEnv) {
            Context context;
            WeakReference<Context> contextRef = iAbilityEnv.getContextRef();
            return (contextRef == null || (context = contextRef.get()) == null) ? MegaUtils.getAppContext() : context;
        }

        @NotNull
        public static IAbilityEnv withContext(@NotNull IAbilityEnv iAbilityEnv, @Nullable Context context) {
            if (context != null) {
                iAbilityEnv.setContextRef(new WeakReference<>(context));
            }
            return iAbilityEnv;
        }

        @NotNull
        public static IAbilityEnv withUserEnv(@NotNull IAbilityEnv iAbilityEnv, @Nullable Object obj) {
            iAbilityEnv.setUserEnvRef(obj);
            return iAbilityEnv;
        }

        @Nullable
        public static <T> T getUserEnv(@NotNull IAbilityEnv iAbilityEnv) {
            T t = (T) iAbilityEnv.getUserEnvRef();
            if (t instanceof Object) {
                return t;
            }
            return null;
        }
    }
}
