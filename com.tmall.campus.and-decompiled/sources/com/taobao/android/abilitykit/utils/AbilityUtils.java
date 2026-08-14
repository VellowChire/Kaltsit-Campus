package com.taobao.android.abilitykit.utils;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.builder.AbilityBuilder;
import com.alibaba.ability.builder.ApiSpec;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.ExecutingResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityEngineConfig;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKUserContext;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AbilityUtils {

    @NotNull
    public static final AbilityUtils INSTANCE = new AbilityUtils();
    private static SoftReference<AKAbilityEngine> engineSoft;

    @JvmStatic
    private static /* synthetic */ void getEngineSoft$annotations() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final ExecuteResult toMegaResult(@Nullable AKAbilityExecuteResult<?> aKAbilityExecuteResult) {
        return toMegaResult$default(aKAbilityExecuteResult, null, 2, null);
    }

    private AbilityUtils() {
    }

    @JvmStatic
    private static final AKAbilityEngine getDefaultEngine() {
        AKAbilityEngine aKAbilityEngine;
        SoftReference<AKAbilityEngine> softReference = engineSoft;
        if (softReference != null && (aKAbilityEngine = softReference.get()) != null) {
            return aKAbilityEngine;
        }
        AKAbilityEngine aKAbilityEngine2 = new AKAbilityEngine(new AbilityEnv("AbilityKit", "AbilityKit"), (AKAbilityEngineConfig) null);
        engineSoft = new SoftReference<>(aKAbilityEngine2);
        return aKAbilityEngine2;
    }

    public static /* synthetic */ AKAbilityExecuteResult exeAbility$default(String str, JSONObject jSONObject, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            aKAbilityRuntimeContext = null;
        }
        if ((i & 8) != 0) {
            aKIAbilityCallback = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        return exeAbility(str, jSONObject, aKAbilityRuntimeContext, aKIAbilityCallback, z);
    }

    @JvmStatic
    @Nullable
    public static final AKAbilityExecuteResult<?> exeAbility(@NotNull String type, @NotNull JSONObject params, @Nullable AKAbilityRuntimeContext aKAbilityRuntimeContext, @Nullable AKIAbilityCallback aKIAbilityCallback, boolean z) {
        AKAbilityEngine defaultEngine;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        if (aKAbilityRuntimeContext == null || (defaultEngine = aKAbilityRuntimeContext.getAbilityEngine()) == null) {
            defaultEngine = getDefaultEngine();
        }
        return defaultEngine.executeAbility(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("type", type), TuplesKt.m86450to("params", params), TuplesKt.m86450to(AKConst.KEY_IS_MAIN, Boolean.valueOf(z)))), aKAbilityRuntimeContext, aKIAbilityCallback);
    }

    @JvmStatic
    @NotNull
    public static final String getStackTrace(@Nullable Throwable th) {
        String strStackTraceToString;
        return (th == null || (strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th)) == null) ? "" : strStackTraceToString;
    }

    @JvmStatic
    @NotNull
    public static final AKAbilityRuntimeContext toAkCtx(@NotNull IAbilityContext megaCtx) {
        Intrinsics.checkNotNullParameter(megaCtx, "megaCtx");
        Object userContext = megaCtx.getUserContext();
        if (!(userContext instanceof AKAbilityRuntimeContext)) {
            userContext = null;
        }
        AKAbilityRuntimeContext aKAbilityRuntimeContext = (AKAbilityRuntimeContext) userContext;
        if (aKAbilityRuntimeContext != null) {
            return aKAbilityRuntimeContext;
        }
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(megaCtx.getAbilityEnv().getContext());
        aKUIAbilityRuntimeContext.setView(megaCtx.getInvokeView());
        AKUserContext aKUserContext = new AKUserContext();
        aKUserContext.set(megaCtx.getUserContext());
        Unit unit = Unit.INSTANCE;
        aKUIAbilityRuntimeContext.setUserContext(aKUserContext);
        return aKUIAbilityRuntimeContext;
    }

    public static /* synthetic */ ExecuteResult toMegaResult$default(AKAbilityExecuteResult aKAbilityExecuteResult, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return toMegaResult(aKAbilityExecuteResult, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final ExecuteResult toMegaResult(@Nullable AKAbilityExecuteResult<?> akRet, @Nullable String str) {
        if (akRet instanceof AKAbilityErrorResult) {
            Intrinsics.checkNotNullExpressionValue(akRet, "akRet");
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) akRet;
            AKAbilityError result = aKAbilityErrorResult.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "akRet.result");
            String strValueOf = String.valueOf(result.getErrorId());
            AKAbilityError result2 = aKAbilityErrorResult.getResult();
            Intrinsics.checkNotNullExpressionValue(result2, "akRet.result");
            String errorMsg = result2.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(errorMsg, "akRet.result.errorMsg");
            return new ErrorResult(strValueOf, errorMsg, (Map) null, 4, (DefaultConstructorMarker) null);
        }
        int i = 2;
        String str2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        if (akRet instanceof AKAbilityExecutingResult) {
            Intrinsics.checkNotNullExpressionValue(akRet, "akRet");
            return new ExecutingResult(((AKAbilityExecutingResult) akRet).getResult(), str2, i, objArr6 == true ? 1 : 0);
        }
        if (!(akRet instanceof AKAbilityFinishedResult)) {
            return new ExecutingResult(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        if (str == null) {
            Intrinsics.checkNotNullExpressionValue(akRet, "akRet");
            return new FinishResult(((AKAbilityFinishedResult) akRet).getResult(), objArr5 == true ? 1 : 0, i, objArr4 == true ? 1 : 0);
        }
        Intrinsics.checkNotNullExpressionValue(akRet, "akRet");
        return new FinishResult(((AKAbilityFinishedResult) akRet).getResult(), str);
    }

    @JvmStatic
    @NotNull
    public static final AKIAbilityCallback genMega2AkCallback(@NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new AKIAbilityCallback() { // from class: com.taobao.android.abilitykit.utils.AbilityUtils.genMega2AkCallback.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public final void callback(String str, AKAbilityExecuteResult<Object> aKAbilityExecuteResult) {
                ExecuteResult megaResult = AbilityUtils.toMegaResult(aKAbilityExecuteResult, str);
                if (megaResult instanceof ErrorResult) {
                    callback.errorCallback((ErrorResult) megaResult);
                } else if (megaResult instanceof FinishResult) {
                    callback.finishCallback((FinishResult) megaResult);
                }
            }
        };
    }

    /* JADX INFO: compiled from: AbilityUtils.kt */
    public static final class Ak2MegaAbility implements IAbility {
        private final Map<String, AKBaseAbility<AKAbilityRuntimeContext>> apiMap;

        /* JADX WARN: Multi-variable type inference failed */
        public Ak2MegaAbility(@NotNull Map<String, ? extends AKBaseAbility<AKAbilityRuntimeContext>> apiMap) {
            Intrinsics.checkNotNullParameter(apiMap, "apiMap");
            this.apiMap = apiMap;
        }

        @Override // com.alibaba.ability.IAbility
        @Nullable
        public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
            Intrinsics.checkNotNullParameter(api, "api");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(callback, "callback");
            AKBaseAbility<AKAbilityRuntimeContext> aKBaseAbility = this.apiMap.get(api);
            if (aKBaseAbility == null) {
                return ErrorResult.StandardError.INSTANCE.apiNotFound(api + " not found");
            }
            JSONObject jSONObject = new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("type", api), TuplesKt.m86450to("params", new JSONObject(params))));
            AKAbilityRuntimeContext akCtx = AbilityUtils.toAkCtx(context);
            if (akCtx.getAbilityEngine() == null) {
                return new ErrorResult("DX_ENGINE_EMPTY", "dx 引擎为空", (Map) null, 4, (DefaultConstructorMarker) null);
            }
            Unit unit = Unit.INSTANCE;
            return AbilityUtils.toMegaResult$default(aKBaseAbility.executeWithData(jSONObject, akCtx, AbilityUtils.genMega2AkCallback(callback)), null, 2, null);
        }
    }

    /* JADX INFO: compiled from: AbilityUtils.kt */
    public static final class Ak2MegaBuilder extends AbilityBuilder<Ak2MegaAbility> {
        private final Map<String, AKIBuilderAbility<?>> akBuilderMap;

        /* JADX WARN: Multi-variable type inference failed */
        public Ak2MegaBuilder(@NotNull Map<String, ? extends AKIBuilderAbility<?>> akBuilderMap) {
            Intrinsics.checkNotNullParameter(akBuilderMap, "akBuilderMap");
            HashMap map = new HashMap(akBuilderMap.size());
            Iterator it = akBuilderMap.keySet().iterator();
            while (it.hasNext()) {
                map.put((String) it.next(), new ApiSpec(1));
            }
            Unit unit = Unit.INSTANCE;
            super(Ak2MegaAbility.class, 0, map, 2, null);
            this.akBuilderMap = akBuilderMap;
        }

        @Override // com.alibaba.ability.builder.AbilityBuilder, com.alibaba.ability.builder.IAbilityBuilder
        @NotNull
        public Ak2MegaAbility build() {
            HashMap map = new HashMap(this.akBuilderMap.size());
            for (Map.Entry<String, AKIBuilderAbility<?>> entry : this.akBuilderMap.entrySet()) {
                String key = entry.getKey();
                AKBaseAbility aKBaseAbilityBuild = entry.getValue().build(null);
                Intrinsics.checkNotNullExpressionValue(aKBaseAbilityBuild, "value.build(null)");
                map.put(key, aKBaseAbilityBuild);
            }
            return new Ak2MegaAbility(map);
        }
    }
}
