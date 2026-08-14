package com.taobao.android.abilitykit.mega;

import android.content.Context;
import android.os.Looper;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.ExecutingResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityFinishedErrorResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaHubBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaWrapper extends AKBaseAbility<AKAbilityRuntimeContext> {
    private final Mapper mapper;
    private final String megaApi;
    private final String megaName;
    private final IAbility megability;

    public /* synthetic */ MegaWrapper(IAbility iAbility, String str, String str2, Mapper mapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iAbility, str, str2, (i & 8) != 0 ? null : mapper);
    }

    public MegaWrapper(@Nullable IAbility iAbility, @Nullable String str, @NotNull String megaApi, @Nullable Mapper mapper) {
        Intrinsics.checkNotNullParameter(megaApi, "megaApi");
        this.megability = iAbility;
        this.megaName = str;
        this.megaApi = megaApi;
        this.mapper = mapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @NotNull AKAbilityRuntimeContext akCtx, @NotNull final AKIAbilityCallback callback) {
        Map<String, ? extends Object> mapEmptyMap;
        ExecuteResult errorResult;
        ExecuteResult executeResultConvertResultWithSyncCall;
        AbilityHubAdapter megaAdapter;
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AKAbilityEngine abilityEngine = akCtx.getAbilityEngine();
        Intrinsics.checkNotNullExpressionValue(abilityEngine, "akCtx.abilityEngine");
        AbilityEnv megaEnv = abilityEngine.getMegaEnv();
        Intrinsics.checkNotNullExpressionValue(megaEnv, "akCtx.abilityEngine.megaEnv");
        Context context = akCtx.getContext();
        if (context != null) {
            megaEnv.setContextRef(new WeakReference<>(context));
        }
        AbilityContext abilityContext = new AbilityContext(megaEnv);
        abilityContext.setUserContext(akCtx);
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = (AKUIAbilityRuntimeContext) (!(akCtx instanceof AKUIAbilityRuntimeContext) ? null : akCtx);
        IAbilityContext iAbilityContextWithInvokeView = abilityContext.withInvokeView(aKUIAbilityRuntimeContext != null ? aKUIAbilityRuntimeContext.getView() : null);
        Mapper mapper = this.mapper;
        if (mapper != null) {
            mapEmptyMap = mapper.convertParams(aKBaseAbilityData != null ? aKBaseAbilityData.getParams() : null);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        } else if (aKBaseAbilityData == null || (mapEmptyMap = aKBaseAbilityData.getParams()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, ? extends Object> map = mapEmptyMap;
        IOnCallbackListener iOnCallbackListener = new IOnCallbackListener() { // from class: com.taobao.android.abilitykit.mega.MegaWrapper$onExecuteWithData$megaCallback$1
            @Override // com.alibaba.ability.callback.IOnCallbackListener
            public void onCallback(@NotNull ExecuteResult result) {
                AKAbilityExecuteResult aKAbilityExecutingResult;
                ExecuteResult executeResultConvertResultWithAsyncCall;
                Intrinsics.checkNotNullParameter(result, "result");
                Mapper mapper2 = this.this$0.mapper;
                if (mapper2 != null && (executeResultConvertResultWithAsyncCall = mapper2.convertResultWithAsyncCall(result)) != null) {
                    result = executeResultConvertResultWithAsyncCall;
                }
                if (result instanceof FinishResult) {
                    Map<String, Object> data = result.getData();
                    aKAbilityExecutingResult = new AKAbilityFinishedResult(data != null ? new JSONObject(data) : null);
                } else if (!(result instanceof ErrorResult)) {
                    Map<String, Object> data2 = result.getData();
                    aKAbilityExecutingResult = new AKAbilityExecutingResult(data2 != null ? new JSONObject(data2) : null);
                } else {
                    ErrorResult errorResult2 = (ErrorResult) result;
                    String code = errorResult2.getCode();
                    String msg = errorResult2.getMsg();
                    JSONObject jSONObject = new JSONObject(2);
                    jSONObject.put("code", (Object) code);
                    jSONObject.put("msg", (Object) msg);
                    aKAbilityExecutingResult = new AKAbilityFinishedErrorResult(jSONObject);
                }
                callback.callback(result.getType(), aKAbilityExecutingResult);
            }
        };
        if (this.megaName != null) {
            AKAbilityEngine abilityEngine2 = akCtx.getAbilityEngine();
            if (abilityEngine2 != null && (megaAdapter = abilityEngine2.getMegaAdapter()) != null) {
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    errorResult = megaAdapter.syncCall(this.megaName, this.megaApi, iAbilityContextWithInvokeView, map, iOnCallbackListener);
                } else {
                    megaAdapter.asyncCall(this.megaName, this.megaApi, iAbilityContextWithInvokeView, map, iOnCallbackListener);
                    errorResult = new ExecutingResult(null, null, 3, null);
                }
                if (errorResult == null) {
                }
            } else {
                errorResult = new ErrorResult("400", "NoEngine or NoAdapter", (Map) null, 4, (DefaultConstructorMarker) null);
            }
        } else {
            IAbility iAbility = this.megability;
            if (iAbility == null || (errorResult = iAbility.execute(this.megaApi, iAbilityContextWithInvokeView, map, new AbilityCallback(iOnCallbackListener))) == null) {
                errorResult = new ErrorResult("400", "NoMegability", (Map) null, 4, (DefaultConstructorMarker) null);
            }
        }
        Mapper mapper2 = this.mapper;
        if (mapper2 == null || (executeResultConvertResultWithSyncCall = mapper2.convertResultWithSyncCall(errorResult)) == null) {
            executeResultConvertResultWithSyncCall = errorResult;
        }
        Map<String, Object> data = executeResultConvertResultWithSyncCall.getData();
        JSONObject jSONObject = data != null ? new JSONObject(data) : null;
        if (errorResult instanceof FinishResult) {
            return new AKAbilityFinishedResult(jSONObject);
        }
        if (errorResult instanceof ErrorResult) {
            ErrorResult errorResult2 = (ErrorResult) errorResult;
            String code = errorResult2.getCode();
            String msg = errorResult2.getMsg();
            JSONObject jSONObject2 = new JSONObject(2);
            jSONObject2.put("code", (Object) code);
            jSONObject2.put("msg", (Object) msg);
            return new AKAbilityErrorResult(new AKAbilityError(10000, jSONObject2.toJSONString()));
        }
        return new AKAbilityExecutingResult(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject toErrData(String str, String str2) {
        JSONObject jSONObject = new JSONObject(2);
        jSONObject.put("code", (Object) str);
        jSONObject.put("msg", (Object) str2);
        return jSONObject;
    }
}
