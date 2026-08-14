package com.alibaba.ability.middleware;

import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.utils.MegaTrace;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MiddlewareChain.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005JD\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000ej\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/alibaba/ability/middleware/MiddlewareChain;", "Lcom/alibaba/ability/middleware/IAbilityInvoker;", "middleware", "Lcom/alibaba/ability/middleware/IAbilityMiddleware;", "next", "(Lcom/alibaba/ability/middleware/IAbilityMiddleware;Lcom/alibaba/ability/middleware/IAbilityInvoker;)V", "invoke", "Lcom/alibaba/ability/result/ExecuteResult;", MUSMonitor.MODULE_DIM_ABILITY, "", "api", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "", "", "Lcom/alibaba/ability/AbilityData;", "callback", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "Companion", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MiddlewareChain implements IAbilityInvoker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final IAbilityMiddleware middleware;
    public final IAbilityInvoker next;

    public MiddlewareChain(@NotNull IAbilityMiddleware middleware, @NotNull IAbilityInvoker next) {
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        Intrinsics.checkNotNullParameter(next, "next");
        this.middleware = middleware;
        this.next = next;
    }

    /* JADX INFO: compiled from: MiddlewareChain.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007¨\u0006\t"}, m86443d2 = {"Lcom/alibaba/ability/middleware/MiddlewareChain$Companion;", "", "()V", "makeChain", "Lcom/alibaba/ability/middleware/IAbilityInvoker;", "middlewares", "", "Lcom/alibaba/ability/middleware/IAbilityMiddleware;", "final", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final IAbilityInvoker makeChain(@NotNull List<? extends IAbilityMiddleware> middlewares, @NotNull IAbilityInvoker iAbilityInvoker) {
            Intrinsics.checkNotNullParameter(middlewares, "middlewares");
            Intrinsics.checkNotNullParameter(iAbilityInvoker, "final");
            try {
                MegaTrace.INSTANCE.beginSection("MiddlewareChain#makeChain");
                Iterator it = CollectionsKt___CollectionsKt.reversed(middlewares).iterator();
                while (it.hasNext()) {
                    iAbilityInvoker = new MiddlewareChain((IAbilityMiddleware) it.next(), iAbilityInvoker);
                }
                return iAbilityInvoker;
            } finally {
                MegaTrace.INSTANCE.end();
            }
        }
    }

    @Override // com.alibaba.ability.middleware.IAbilityInvoker
    @Nullable
    public ExecuteResult invoke(@NotNull String ability, @NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull IOnCallbackListener callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            MegaTrace megaTrace = MegaTrace.INSTANCE;
            megaTrace.beginSection("MiddlewareChain#invoke", ability, api, this.middleware);
            ExecuteResult executeResultInvoke = this.middleware.invoke(ability, api, context, params, callback, this.next);
            megaTrace.end();
            return executeResultInvoke;
        } catch (Throwable th) {
            MegaTrace.INSTANCE.end();
            throw th;
        }
    }
}
