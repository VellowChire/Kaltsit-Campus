package com.alibaba.ability.env;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAbilityContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010'\u001a\u0004\u0018\u00010\u00018&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010(8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m86443d2 = {"Lcom/alibaba/ability/env/IAbilityContext;", "", "Lcom/alibaba/ability/env/IAbilityEnv;", "getAbilityEnv", "()Lcom/alibaba/ability/env/IAbilityEnv;", "Landroid/view/View;", "getInvokeView", "()Landroid/view/View;", "", "key", "data", "withUserData", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/alibaba/ability/env/IAbilityContext;", "T", "getUserData", "(Ljava/lang/String;)Ljava/lang/Object;", "Lcom/alibaba/ability/env/PerfTracer;", "getTracer", "()Lcom/alibaba/ability/env/PerfTracer;", "tracer", "getEnv", "setEnv", "(Lcom/alibaba/ability/env/IAbilityEnv;)V", SignConstants.MIDDLE_PARAM_ENV, "getBindingID", "()Ljava/lang/String;", "setBindingID", "(Ljava/lang/String;)V", "bindingID", "Ljava/lang/ref/WeakReference;", "getInvokeViewRef", "()Ljava/lang/ref/WeakReference;", "setInvokeViewRef", "(Ljava/lang/ref/WeakReference;)V", "invokeViewRef", "getUserContext", "()Ljava/lang/Object;", "setUserContext", "(Ljava/lang/Object;)V", "userContext", "", "getUserDataMap", "()Ljava/util/Map;", "setUserDataMap", "(Ljava/util/Map;)V", "userDataMap", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IAbilityContext {
    @NotNull
    IAbilityEnv getAbilityEnv();

    @Nullable
    String getBindingID();

    @Nullable
    IAbilityEnv getEnv();

    @Nullable
    View getInvokeView();

    @Nullable
    WeakReference<View> getInvokeViewRef();

    @NotNull
    PerfTracer getTracer();

    @Nullable
    Object getUserContext();

    @Nullable
    <T> T getUserData(@NotNull String key);

    @Nullable
    Map<String, Object> getUserDataMap();

    void setBindingID(@Nullable String str);

    void setEnv(@Nullable IAbilityEnv iAbilityEnv);

    void setInvokeViewRef(@Nullable WeakReference<View> weakReference);

    void setUserContext(@Nullable Object obj);

    void setUserDataMap(@Nullable Map<String, Object> map);

    @NotNull
    IAbilityContext withUserData(@NotNull String key, @NotNull Object data);

    /* JADX INFO: compiled from: IAbilityContext.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class DefaultImpls {
        @NotNull
        public static IAbilityContext withInvokeView(@NotNull IAbilityContext iAbilityContext, @Nullable View view) {
            if (view != null) {
                iAbilityContext.setInvokeViewRef(new WeakReference<>(view));
            }
            return iAbilityContext;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static IAbilityEnv getAbilityEnv(@NotNull IAbilityContext iAbilityContext) {
            IAbilityEnv env = iAbilityContext.getEnv();
            if (env != null) {
                return env;
            }
            AbilityEnv abilityEnv = new AbilityEnv("unknown", null, 2, 0 == true ? 1 : 0);
            iAbilityContext.setEnv(abilityEnv);
            return abilityEnv;
        }

        @Nullable
        public static View getInvokeView(@NotNull IAbilityContext iAbilityContext) {
            WeakReference<View> invokeViewRef = iAbilityContext.getInvokeViewRef();
            if (invokeViewRef != null) {
                return invokeViewRef.get();
            }
            return null;
        }

        @NotNull
        public static IAbilityContext withUserData(@NotNull IAbilityContext iAbilityContext, @NotNull String key, @NotNull Object data) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(data, "data");
            if (iAbilityContext.getUserDataMap() == null) {
                iAbilityContext.setUserDataMap(new LinkedHashMap());
            }
            Map<String, Object> userDataMap = iAbilityContext.getUserDataMap();
            Intrinsics.checkNotNull(userDataMap);
            userDataMap.put(key, data);
            return iAbilityContext;
        }

        @Nullable
        public static <T> T getUserData(@NotNull IAbilityContext iAbilityContext, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Map<String, Object> userDataMap = iAbilityContext.getUserDataMap();
            Object obj = userDataMap != null ? userDataMap.get(key) : null;
            if (obj instanceof Object) {
                return (T) obj;
            }
            return null;
        }
    }
}
