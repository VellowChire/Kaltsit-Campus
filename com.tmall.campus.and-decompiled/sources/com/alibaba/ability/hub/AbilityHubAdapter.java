package com.alibaba.ability.hub;

import android.os.Looper;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.InitMgr;
import com.alibaba.ability.InterfaceInjection;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.builder.IAbilityBuilder;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.callback.TrackedAbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.env.IAbilityEnv;
import com.alibaba.ability.env.PerfTracer;
import com.alibaba.ability.inject.ISwitcher;
import com.alibaba.ability.middleware.IAbilityInvoker;
import com.alibaba.ability.middleware.MiddlewareChain;
import com.alibaba.ability.middleware.MiddlewareHubStorage;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.InternalResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.ability.utils.MegaTrace;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.mobile.auth.gatewayauth.ResultCode;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityHubAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 O2\u00020\u0001:\u0002OPB\u000f\u0012\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bL\u0010MB\u0019\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u00108\u001a\u00020\u0019¢\u0006\u0004\bL\u0010NJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J_\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0004\u0018\u0001`\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)JK\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0004\u0018\u0001`\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010*JK\u0010+\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0004\u0018\u0001`\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,JS\u0010+\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0004\u0018\u0001`\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0019¢\u0006\u0004\b+\u0010.J\u0019\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b2\u0010)J\r\u00103\u001a\u00020\u0004¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0014¢\u0006\u0004\b5\u00104R\u0014\u00106\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00109\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006Q"}, m86443d2 = {"Lcom/alibaba/ability/hub/AbilityHubAdapter;", "Ljava/lang/Object;", "Lcom/alibaba/ability/env/IAbilityContext;", AtomString.ATOM_EXT_context, "", "setupContext", "(Lcom/alibaba/ability/env/IAbilityContext;)V", "", "name", "api", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "callback", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "builder", "", "threadMode", "Lcom/alibaba/ability/result/ExecuteResult;", "syncCall", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;Lcom/alibaba/ability/callback/IOnCallbackListener;Lcom/alibaba/ability/builder/IAbilityBuilder;I)Lcom/alibaba/ability/result/ExecuteResult;", "getInstanceCacheKey", "(Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;)Ljava/lang/String;", "", "removeInstance", "(Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;)Z", "Lcom/alibaba/ability/IAbility;", "getInstance", "(Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;)Lcom/alibaba/ability/IAbility;", "pBuilder", "getOrCreateAbility", "(Ljava/lang/String;Lcom/alibaba/ability/builder/IAbilityBuilder;Lcom/alibaba/ability/env/IAbilityContext;)Lcom/alibaba/ability/IAbility;", "instanceCreatable", "Lcom/alibaba/ability/result/FinishResult;", "canIUseAbility", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/alibaba/ability/result/FinishResult;", "getApiThreadMode", "(Lcom/alibaba/ability/builder/IAbilityBuilder;Ljava/lang/String;Ljava/lang/String;)I", "isMainThreadWhiteListAbility", "(Ljava/lang/String;Ljava/lang/String;)Z", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;Lcom/alibaba/ability/callback/IOnCallbackListener;)Lcom/alibaba/ability/result/ExecuteResult;", "asyncCall", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;Lcom/alibaba/ability/callback/IOnCallbackListener;)V", "unblockCurrentThread", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;Lcom/alibaba/ability/callback/IOnCallbackListener;Z)V", "getBuilder$megability_interface_withMetaRelease", "(Ljava/lang/String;)Lcom/alibaba/ability/builder/IAbilityBuilder;", "getBuilder", "canIUse", "destroy", "()V", "finalize", "TAG", "Ljava/lang/String;", "needTrackCallback", "Z", "", "instanceCache", "Ljava/util/Map;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/alibaba/ability/env/PerfTracer;", "traceCache", "Ljava/util/concurrent/ConcurrentHashMap;", "enableRocket", "getEnableRocket", "()Z", "setEnableRocket", "(Z)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "destroyed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/alibaba/ability/env/IAbilityEnv;", SignConstants.MIDDLE_PARAM_ENV, "Lcom/alibaba/ability/env/IAbilityEnv;", "<init>", "(Lcom/alibaba/ability/env/IAbilityEnv;)V", "(Lcom/alibaba/ability/env/IAbilityEnv;Z)V", "Companion", "MegaAbilityInvoker", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class AbilityHubAdapter {
    public static final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();
    public static final Map<String, Map<String, IAbility>> namespaceMaps = new HashMap();
    public final String TAG;
    public AtomicBoolean destroyed;
    public boolean enableRocket;
    public final IAbilityEnv env;
    public final Map<String, IAbility> instanceCache;
    public boolean needTrackCallback;
    public final ConcurrentHashMap<String, PerfTracer> traceCache;

    public AbilityHubAdapter(@NotNull IAbilityEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.env = env;
        this.TAG = "AbilityHubAdapter";
        this.needTrackCallback = true;
        this.instanceCache = new LinkedHashMap();
        this.traceCache = new ConcurrentHashMap<>();
        this.destroyed = new AtomicBoolean(false);
        InitMgr.init();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbilityHubAdapter(@NotNull IAbilityEnv env, boolean z) {
        this(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.needTrackCallback = z;
    }

    public final void setupContext(IAbilityContext context) {
        if (context.getEnv() == null) {
            context.setEnv(this.env);
        }
        context.getAbilityEnv().setAdapter(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.alibaba.ability.result.ExecuteResult] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.alibaba.ability.result.ErrorResult] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.alibaba.ability.result.InternalResult] */
    @NotNull
    public final ExecuteResult syncCall(@NotNull final String name, @NotNull final String api, @NotNull final IAbilityContext context, @Nullable final Map<String, ? extends Object> params, @NotNull final IOnCallbackListener callback) {
        Ref.ObjectRef objectRef;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MegaTrace megaTrace = MegaTrace.INSTANCE;
        megaTrace.beginSection("AbilityHubAdapter#syncCall", name, api);
        megaTrace.beginSection("AbilityHubAdapter#syncCall#performStart");
        context.getTracer().start$megability_interface_withMetaRelease(name, api, params, this.env.getNamespace(), "sync", this.traceCache);
        setupContext(context);
        megaTrace.end();
        final IAbilityBuilder builder$megability_interface_withMetaRelease = getBuilder$megability_interface_withMetaRelease(name);
        megaTrace.beginSection("AbilityHubAdapter#syncCall#getApiThreadMode");
        final int apiThreadMode = getApiThreadMode(builder$megability_interface_withMetaRelease, api, name);
        megaTrace.end();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new InternalResult(2, null, null, 6, null);
        if (apiThreadMode != 1) {
            if (apiThreadMode == 2 || apiThreadMode == 3) {
                objectRef2.element = syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode);
            }
            objectRef = objectRef2;
        } else {
            context.withUserData("syncCallForceMain", Boolean.TRUE);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.syncCall.1
                /* JADX WARN: Type inference failed for: r1v1, types: [T, com.alibaba.ability.result.ExecuteResult] */
                @Override // java.lang.Runnable
                public final void run() {
                    objectRef2.element = AbilityHubAdapter.this.syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode);
                    countDownLatch.countDown();
                }
            }, 0L, 2, null);
            try {
                countDownLatch.await();
                objectRef = objectRef2;
            } catch (InterruptedException e) {
                LoggingUtils.INSTANCE.logE(this.TAG, name + '.' + api + " 能力执行同步等待异常:" + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                StringBuilder sb = new StringBuilder();
                sb.append("能力执行同步等待异常。ability=");
                sb.append(name);
                sb.append(", api=");
                sb.append(api);
                ?? errorResult = new ErrorResult(199, sb.toString(), (Map) null, 4, (DefaultConstructorMarker) null);
                objectRef = objectRef2;
                objectRef.element = errorResult;
            }
        }
        context.getTracer().adapterFinish();
        MegaTrace.INSTANCE.end();
        return (ExecuteResult) objectRef.element;
    }

    public final ExecuteResult syncCall(String name, String api, IAbilityContext context, Map<String, ? extends Object> params, IOnCallbackListener callback, IAbilityBuilder builder, int threadMode) {
        ExecuteResult executeResultInvoke;
        MegaTrace megaTrace = MegaTrace.INSTANCE;
        megaTrace.beginSection("AbilityHubAdapter#PrivateSyncCall", name, api);
        String str = (String) context.getUserData("callType");
        if (str == null || str.length() == 0) {
            context.withUserData("callType", "sync");
        }
        if (Intrinsics.areEqual(name, MUSMonitor.MODULE_DIM_ABILITY) && (Intrinsics.areEqual(api, "finishTrace") || Intrinsics.areEqual(api, "batchFinishTrace"))) {
            context.getTracer().setSkipUpload(true);
            executeResultInvoke = new MegaAbilityInvoker(builder, this, threadMode).invoke(name, api, context, params != null ? params : MapsKt__MapsKt.emptyMap(), callback);
        } else {
            context.getTracer().middlewareStart();
            executeResultInvoke = MiddlewareChain.INSTANCE.makeChain(MiddlewareHubStorage.getMiddlewareHub().get(name, this.env.getNamespace()), new MegaAbilityInvoker(builder, this, threadMode)).invoke(name, api, context, params != null ? params : MapsKt__MapsKt.emptyMap(), callback);
            context.getTracer().middlewareFinish();
        }
        megaTrace.end();
        if (executeResultInvoke != null) {
            return executeResultInvoke;
        }
        return new InternalResult(2, null, null, 6, null);
    }

    public final void asyncCall(@NotNull String name, @NotNull String api, @NotNull IAbilityContext context, @Nullable Map<String, ? extends Object> params, @NotNull IOnCallbackListener callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        asyncCall(name, api, context, params, callback, false);
    }

    public final void asyncCall(@NotNull final String name, @NotNull final String api, @NotNull final IAbilityContext context, @Nullable final Map<String, ? extends Object> params, @NotNull final IOnCallbackListener callback, boolean unblockCurrentThread) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MegaTrace megaTrace = MegaTrace.INSTANCE;
        megaTrace.beginSection("AbilityHubAdapter#asyncCall", name, api);
        context.getTracer().start$megability_interface_withMetaRelease(name, api, params, this.env.getNamespace(), AtomString.ATOM_async, this.traceCache);
        setupContext(context);
        final IAbilityBuilder builder$megability_interface_withMetaRelease = getBuilder$megability_interface_withMetaRelease(name);
        String str = (String) context.getUserData("callType");
        if (str == null || str.length() == 0) {
            context.withUserData("callType", AtomString.ATOM_async);
        }
        final int apiThreadMode = getApiThreadMode(builder$megability_interface_withMetaRelease, api, name);
        LoggingUtils loggingUtils = LoggingUtils.INSTANCE;
        String str2 = this.TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append('.');
        sb.append(api);
        sb.append(" 异步调用，");
        sb.append(unblockCurrentThread ? "不阻塞" : "阻塞");
        sb.append("当前线程");
        loggingUtils.logI(str2, sb.toString());
        if (unblockCurrentThread) {
            if (apiThreadMode == 1) {
                MegaUtils.runOnMain(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.asyncCall.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onCallback(AbilityHubAdapter.this.syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode));
                    }
                }, -1L);
            } else if (apiThreadMode == 2 || apiThreadMode == 3) {
                MegaUtils.runOnMegaAbility$megability_interface_withMetaRelease(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.asyncCall.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onCallback(AbilityHubAdapter.this.syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode));
                    }
                });
            }
            context.getTracer().adapterFinish();
        } else {
            if (apiThreadMode == 1) {
                MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.asyncCall.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onCallback(AbilityHubAdapter.this.syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode));
                    }
                }, 0L, 2, null);
            } else if (apiThreadMode == 2) {
                callback.onCallback(syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode));
            } else if (apiThreadMode == 3) {
                MegaUtils.runOnNonMainAbility$megability_interface_withMetaRelease(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.asyncCall.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onCallback(AbilityHubAdapter.this.syncCall(name, api, context, params, callback, builder$megability_interface_withMetaRelease, apiThreadMode));
                    }
                });
            }
            context.getTracer().adapterFinish();
        }
        megaTrace.end();
    }

    /* JADX INFO: compiled from: AbilityHubAdapter.kt */
    @Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"JK\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m86443d2 = {"Lcom/alibaba/ability/hub/AbilityHubAdapter$MegaAbilityInvoker;", "Lcom/alibaba/ability/middleware/IAbilityInvoker;", "", MUSMonitor.MODULE_DIM_ABILITY, "api", "Lcom/alibaba/ability/env/IAbilityContext;", AtomString.ATOM_EXT_context, "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "callback", "Lcom/alibaba/ability/result/ExecuteResult;", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;Lcom/alibaba/ability/callback/IOnCallbackListener;)Lcom/alibaba/ability/result/ExecuteResult;", "TAG", "Ljava/lang/String;", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "builder", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "getBuilder", "()Lcom/alibaba/ability/builder/IAbilityBuilder;", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "hubAdapter", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "getHubAdapter", "()Lcom/alibaba/ability/hub/AbilityHubAdapter;", "", "threadMode", "I", "getThreadMode", "()I", "<init>", "(Lcom/alibaba/ability/builder/IAbilityBuilder;Lcom/alibaba/ability/hub/AbilityHubAdapter;I)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class MegaAbilityInvoker implements IAbilityInvoker {
        public final String TAG;

        @Nullable
        public final IAbilityBuilder builder;

        @NotNull
        public final AbilityHubAdapter hubAdapter;
        public final int threadMode;

        public MegaAbilityInvoker(@Nullable IAbilityBuilder iAbilityBuilder, @NotNull AbilityHubAdapter hubAdapter, int i) {
            Intrinsics.checkNotNullParameter(hubAdapter, "hubAdapter");
            this.builder = iAbilityBuilder;
            this.hubAdapter = hubAdapter;
            this.threadMode = i;
            this.TAG = "MegaAbilityInvoker";
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01e0 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:3:0x0027, B:5:0x003a, B:10:0x0066, B:13:0x0072, B:15:0x0077, B:18:0x0082, B:22:0x0090, B:25:0x0099, B:26:0x00ab, B:78:0x01e0, B:79:0x01fa, B:28:0x00b0, B:30:0x00b8, B:31:0x00c5, B:33:0x00cd, B:35:0x00d7, B:36:0x00e3, B:39:0x00f3, B:41:0x0101, B:42:0x0108, B:43:0x010f, B:45:0x0117, B:46:0x0126, B:48:0x012e, B:50:0x0138, B:51:0x0144, B:54:0x014f, B:56:0x0153, B:57:0x015e, B:58:0x0165, B:60:0x016d, B:62:0x0173, B:65:0x0184, B:67:0x018c, B:70:0x019d, B:74:0x01c0, B:75:0x01d0, B:77:0x01d8, B:82:0x0205, B:85:0x020b, B:87:0x0211, B:90:0x0233, B:95:0x023d, B:97:0x0252, B:128:0x0326, B:100:0x0273, B:102:0x0284, B:132:0x034d, B:106:0x02a8, B:116:0x02cc, B:118:0x02e0, B:120:0x02eb, B:124:0x02fd, B:123:0x02f2, B:119:0x02e6, B:109:0x02b1, B:114:0x02c4, B:125:0x0308), top: B:138:0x0027, inners: #0 }] */
        @Override // com.alibaba.ability.middleware.IAbilityInvoker
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ExecuteResult invoke(@NotNull String ability, @NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull IOnCallbackListener callback) {
            boolean z;
            ExecuteResult errorResult;
            IAbility orCreateAbility;
            ExecuteResult executeResultCanIUseAbility;
            PerfTracer perfTracer;
            Intrinsics.checkNotNullParameter(ability, "ability");
            Intrinsics.checkNotNullParameter(api, "api");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(callback, "callback");
            try {
                MegaTrace megaTrace = MegaTrace.INSTANCE;
                megaTrace.beginSection("MegaAbilityInvoker#invoke", ability, api);
                if (this.hubAdapter.destroyed.get()) {
                    ErrorResult errorResult2 = new ErrorResult(198, "ability=" + ability + ", api=" + api, (Map) null, 4, (DefaultConstructorMarker) null);
                    megaTrace.end();
                    return errorResult2;
                }
                Object obj = params.get("__mega_context__");
                Map map = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                Object[] objArr4 = 0;
                Object[] objArr5 = 0;
                Object[] objArr6 = 0;
                Object[] objArr7 = 0;
                Object[] objArr8 = 0;
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map map2 = (Map) obj;
                if (map2 != null) {
                    Object obj2 = map2.get("instanceID");
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    context.setBindingID((String) obj2);
                    z = context.getBindingID() != null;
                }
                int i = 3;
                if (!Intrinsics.areEqual(ability, MUSMonitor.MODULE_DIM_ABILITY)) {
                    IAbilityBuilder iAbilityBuilder = this.builder;
                    if (iAbilityBuilder == null) {
                        ErrorResult errorResult3 = new ErrorResult(404, "Ability=" + ability, (Map) null, 4, (DefaultConstructorMarker) null);
                        megaTrace.end();
                        return errorResult3;
                    }
                    if (!iAbilityBuilder.canIUse(api)) {
                        ErrorResult errorResult4 = new ErrorResult(405, "api=" + api, (Map) null, 4, (DefaultConstructorMarker) null);
                        megaTrace.end();
                        return errorResult4;
                    }
                    int i2 = this.threadMode;
                    if (i2 == 1) {
                        Thread threadCurrentThread = Thread.currentThread();
                        Looper mainLooper = Looper.getMainLooper();
                        Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
                        if (threadCurrentThread != mainLooper.getThread()) {
                            ErrorResult errorResult5 = new ErrorResult(200, api + " 必须在主线程执行", (Map) null, 4, (DefaultConstructorMarker) null);
                            megaTrace.end();
                            return errorResult5;
                        }
                    } else if (i2 == 3) {
                        Thread threadCurrentThread2 = Thread.currentThread();
                        Looper mainLooper2 = Looper.getMainLooper();
                        Intrinsics.checkNotNullExpressionValue(mainLooper2, "Looper.getMainLooper()");
                        if (Intrinsics.areEqual(threadCurrentThread2, mainLooper2.getThread())) {
                            ErrorResult errorResult6 = new ErrorResult(201, api + " 必须在子线程执行", (Map) null, 4, (DefaultConstructorMarker) null);
                            megaTrace.end();
                            return errorResult6;
                        }
                    }
                    try {
                        if (z) {
                            orCreateAbility = this.hubAdapter.getInstance(ability, context);
                            if (orCreateAbility == null) {
                                ErrorResult errorResult7 = new ErrorResult(406, "多实例能力未初始化或已销毁", (Map) null, 4, (DefaultConstructorMarker) null);
                                megaTrace.end();
                                return errorResult7;
                            }
                        } else {
                            orCreateAbility = this.hubAdapter.getOrCreateAbility(ability, iAbilityBuilder, context);
                            if (orCreateAbility == null) {
                                ErrorResult errorResult8 = new ErrorResult(404, "Ability=" + ability, (Map) null, 4, (DefaultConstructorMarker) null);
                                megaTrace.end();
                                return errorResult8;
                            }
                        }
                        context.getTracer().abilityStart();
                        megaTrace.beginSection("abilityImpl#execute", ability, api);
                        errorResult = orCreateAbility.execute(api, context, params, this.hubAdapter.needTrackCallback ? new TrackedAbilityCallback(callback) : new AbilityCallback(callback));
                        if (errorResult == null) {
                            errorResult = new InternalResult(2, null, null, 6, null);
                        }
                        megaTrace.end();
                        context.getTracer().abilityFinish();
                    } catch (Throwable th) {
                        errorResult = new ErrorResult(SecExceptionCode.SEC_ERROR_DYN_ENC_UNKNOWN_ERROR, "stack : " + ExceptionsKt__ExceptionsKt.stackTraceToString(th), (Map) null, 4, (DefaultConstructorMarker) null);
                    }
                    return errorResult;
                }
                context.getTracer().abilityStart();
                String stringValue = MegaUtils.getStringValue(params, MUSMonitor.MODULE_DIM_ABILITY, "");
                Intrinsics.checkNotNull(stringValue);
                switch (api.hashCode()) {
                    case -1484624460:
                        if (api.equals("instanceAvailable")) {
                            executeResultCanIUseAbility = this.hubAdapter.canIUseAbility(stringValue, "", true);
                        } else {
                            executeResultCanIUseAbility = ErrorResult.StandardError.INSTANCE.apiNotFound("api=" + api + " not found");
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    case -1352294148:
                        if (api.equals(AtomString.ATOM_EXT_create)) {
                            if (context.getBindingID() == null) {
                                ErrorResult errorResult9 = new ErrorResult(408, "多实例能力创建或销毁失败，缺失 bindingID", (Map) null, 4, (DefaultConstructorMarker) null);
                                megaTrace.end();
                                return errorResult9;
                            }
                            if (this.hubAdapter.getInstance(stringValue, context) != null) {
                                ErrorResult errorResult10 = new ErrorResult(407, "多实例能力缓存已存在，请勿重复创建", (Map) null, 4, (DefaultConstructorMarker) null);
                                megaTrace.end();
                                return errorResult10;
                            }
                            IAbility orCreateAbility2 = this.hubAdapter.getOrCreateAbility(stringValue, null, context);
                            LoggingUtils loggingUtils = LoggingUtils.INSTANCE;
                            String str = this.TAG;
                            StringBuilder sb = new StringBuilder();
                            sb.append("多实例 ");
                            sb.append(stringValue);
                            sb.append(" 能力创建");
                            sb.append(orCreateAbility2 == null ? ResultCode.MSG_FAILED : ResultCode.MSG_SUCCESS);
                            loggingUtils.logI(str, sb.toString());
                            executeResultCanIUseAbility = new FinishResult(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    case -831176488:
                        if (api.equals("batchFinishTrace")) {
                            String traceId = context.getTracer().getTraceId();
                            if (traceId != null) {
                            }
                            List<Object> listValue = MegaUtils.getListValue(params, "traceList");
                            if (!(listValue instanceof JSONArray)) {
                                listValue = null;
                            }
                            JSONArray jSONArray = (JSONArray) listValue;
                            if (jSONArray != null) {
                                PerfTracer.INSTANCE.batchUpload(jSONArray, this.hubAdapter.traceCache);
                            }
                            executeResultCanIUseAbility = new FinishResult(objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, i, objArr4 == true ? 1 : 0);
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    case -733902135:
                        if (api.equals("available")) {
                            String stringValue2 = MegaUtils.getStringValue(params, "api", "");
                            Intrinsics.checkNotNull(stringValue2);
                            executeResultCanIUseAbility = this.hubAdapter.canIUseAbility(stringValue, stringValue2, false);
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    case 1337677938:
                        if (api.equals("finishTrace")) {
                            String traceId2 = context.getTracer().getTraceId();
                            if (traceId2 != null) {
                            }
                            String stringValue3 = MegaUtils.getStringValue(params, ParamsConstants.Key.PARAM_TRACE_ID, null);
                            Long longValue = MegaUtils.getLongValue(params, "finishTime", null);
                            if (stringValue3 != null && longValue != null && (perfTracer = (PerfTracer) this.hubAdapter.traceCache.remove(stringValue3)) != null) {
                                perfTracer.finish$megability_interface_withMetaRelease(longValue.longValue());
                            }
                            executeResultCanIUseAbility = new FinishResult(map, objArr8 == true ? 1 : 0, i, objArr7 == true ? 1 : 0);
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    case 1557372922:
                        if (api.equals("destroy")) {
                            executeResultCanIUseAbility = new FinishResult(this.hubAdapter.removeInstance(stringValue, context));
                        }
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                    default:
                        executeResultCanIUseAbility = ErrorResult.StandardError.INSTANCE.apiNotFound("api=" + api + " not found");
                        context.getTracer().abilityFinish();
                        megaTrace.end();
                        return executeResultCanIUseAbility;
                }
            } finally {
                MegaTrace.INSTANCE.end();
            }
        }
    }

    public final String getInstanceCacheKey(String name, IAbilityContext context) {
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append("||");
        sb.append(context != null ? context.getBindingID() : null);
        return sb.toString();
    }

    public final boolean removeInstance(String name, IAbilityContext context) {
        if (this.destroyed.get()) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = cacheLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            IAbility iAbilityRemove = this.instanceCache.remove(getInstanceCacheKey(name, context));
            if (iAbilityRemove == null) {
                iAbilityRemove = null;
            } else if (iAbilityRemove instanceof AbsBaseAbility) {
                ((AbsBaseAbility) iAbilityRemove).onDestroy();
            }
            return iAbilityRemove != null;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final IAbility getInstance(String name, IAbilityContext context) {
        ReentrantReadWriteLock.ReadLock lock = cacheLock.readLock();
        lock.lock();
        try {
            return this.instanceCache.get(getInstanceCacheKey(name, context));
        } finally {
            lock.unlock();
        }
    }

    @Nullable
    public final IAbilityBuilder getBuilder$megability_interface_withMetaRelease(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!this.enableRocket) {
            return AbilityHubStorage.getAbilityHub().get(name, this.env.getNamespace(), this.env.getBusinessID());
        }
        IAbilityBuilder iAbilityBuilder = AbilityHubStorage.getRocketAbilityHub().get(name, this.env.getNamespace(), this.env.getBusinessID());
        return iAbilityBuilder != null ? iAbilityBuilder : AbilityHubStorage.getAbilityHub().get(name, this.env.getNamespace(), this.env.getBusinessID());
    }

    @JvmOverloads
    public final boolean canIUse(@NotNull String name, @NotNull String api) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        if (Intrinsics.areEqual(name, MUSMonitor.MODULE_DIM_ABILITY) && (Intrinsics.areEqual(api, "finishTrace") || Intrinsics.areEqual(api, "batchFinishTrace"))) {
            return true;
        }
        IAbilityBuilder builder$megability_interface_withMetaRelease = getBuilder$megability_interface_withMetaRelease(name);
        if (api.length() == 0) {
            return getOrCreateAbility$default(this, name, builder$megability_interface_withMetaRelease, null, 4, null) != null;
        }
        if (builder$megability_interface_withMetaRelease != null) {
            return builder$megability_interface_withMetaRelease.canIUse(api);
        }
        return false;
    }

    public static /* synthetic */ IAbility getOrCreateAbility$default(AbilityHubAdapter abilityHubAdapter, String str, IAbilityBuilder iAbilityBuilder, IAbilityContext iAbilityContext, int i, Object obj) {
        if ((i & 4) != 0) {
            iAbilityContext = null;
        }
        return abilityHubAdapter.getOrCreateAbility(str, iAbilityBuilder, iAbilityContext);
    }

    public final IAbility getOrCreateAbility(String name, IAbilityBuilder pBuilder, IAbilityContext context) {
        String namespace;
        Map<String, IAbility> map;
        Map<String, IAbility> map2;
        IAbility iAbility;
        if (this.destroyed.get()) {
            return null;
        }
        String instanceCacheKey = getInstanceCacheKey(name, context);
        ReentrantReadWriteLock reentrantReadWriteLock = cacheLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            IAbility iAbility2 = this.instanceCache.get(instanceCacheKey);
            if (iAbility2 != null) {
                return iAbility2;
            }
            if (pBuilder == null) {
                pBuilder = getBuilder$megability_interface_withMetaRelease(name);
            }
            if (pBuilder == null) {
                return null;
            }
            if (pBuilder.getLifeCycle() == 4) {
                return pBuilder.build();
            }
            int lifeCycle = pBuilder.getLifeCycle();
            if (lifeCycle == 1) {
                namespace = "";
            } else {
                namespace = lifeCycle != 2 ? null : this.env.getNamespace();
            }
            if (namespace != null && (map2 = namespaceMaps.get(namespace)) != null && (iAbility = map2.get(name)) != null) {
                return iAbility;
            }
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                IAbility iAbility3 = this.instanceCache.get(instanceCacheKey);
                if (iAbility3 == null) {
                    iAbility3 = (namespace == null || (map = namespaceMaps.get(namespace)) == null) ? null : map.get(name);
                }
                if (iAbility3 != null) {
                    return iAbility3;
                }
                IAbility iAbilityBuild = pBuilder.build();
                if (iAbilityBuild == null) {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return null;
                }
                if (namespace != null) {
                    Map<String, Map<String, IAbility>> map3 = namespaceMaps;
                    if (map3.get(namespace) == null) {
                        map3.put(namespace, new LinkedHashMap());
                    }
                    Map<String, IAbility> map4 = map3.get(namespace);
                    if (map4 != null) {
                        map4.put(name, iAbilityBuild);
                    }
                }
                this.instanceCache.put(instanceCacheKey, iAbilityBuild);
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                return iAbilityBuild;
            } finally {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
            }
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FinishResult canIUseAbility(String name, String api, boolean instanceCreatable) {
        boolean zCanIUse;
        String str;
        int i = 1;
        if (instanceCreatable) {
            zCanIUse = getBuilder$megability_interface_withMetaRelease(name) != null;
            LoggingUtils.INSTANCE.logI(this.TAG, "多实例 canIUseAbility 判断结果：" + zCanIUse);
        } else {
            zCanIUse = canIUse(name, api);
            LoggingUtils.INSTANCE.logI(this.TAG, "canIUseAbility 判断结果：" + zCanIUse);
        }
        if (zCanIUse) {
            str = "YES";
        } else {
            str = "NO";
        }
        return new FinishResult(null, str, i, 0 == true ? 1 : 0);
    }

    public final void destroy() {
        if (this.destroyed.compareAndSet(false, true)) {
            final Map map = MapsKt__MapsKt.toMap(this.instanceCache);
            MegaUtils.runOnMain(new Runnable() { // from class: com.alibaba.ability.hub.AbilityHubAdapter.destroy.1
                @Override // java.lang.Runnable
                public final void run() {
                    for (IAbility iAbility : map.values()) {
                        if (iAbility instanceof AbsBaseAbility) {
                            ((AbsBaseAbility) iAbility).onDestroy();
                        }
                    }
                    LoggingUtils.INSTANCE.logI(AbilityHubAdapter.this.TAG, "AbilityHubAdapter 销毁，释放能力缓存资源");
                }
            }, -1L);
        }
    }

    public final int getApiThreadMode(IAbilityBuilder builder, String api, String name) {
        if (builder == null) {
            LoggingUtils.INSTANCE.logI(this.TAG, "builder 为 null，" + name + '.' + api + " 线程模式为 any");
            return 2;
        }
        if (isMainThreadWhiteListAbility(name, api)) {
            LoggingUtils.INSTANCE.logI(this.TAG, name + '.' + api + " 为主线程白名单能力");
            return 1;
        }
        int apiThreadMode = builder.getApiThreadMode(api);
        LoggingUtils.INSTANCE.logI(this.TAG, name + '.' + api + " 线程模式为 " + apiThreadMode);
        return apiThreadMode;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public final boolean isMainThreadWhiteListAbility(String name, String api) {
        ISwitcher switcher = InterfaceInjection.INSTANCE.getSwitcher();
        if (switcher == null) {
            return false;
        }
        Set<String> mainThreadApis = switcher.getMainThreadApis();
        if (!switcher.getMainThreadAbilities().contains(name)) {
            if (!(!mainThreadApis.isEmpty())) {
                return false;
            }
            if (!mainThreadApis.contains(name + '.' + api)) {
                return false;
            }
        }
        return true;
    }
}
