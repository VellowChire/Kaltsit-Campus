package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.doorlock.ActivateCallback;
import com.tmall.campus.doorlock.ActivateResult;
import com.tmall.campus.doorlock.JSBParams;
import com.tmall.campus.doorlock.VocLockHelperV2;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: VocLockBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.VocLockBridge$activate$1$1", m86453f = "VocLockBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class VocLockBridge$activate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WVCallBackContext $callback;
    final /* synthetic */ Context $it;
    final /* synthetic */ String $param;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocLockBridge$activate$1$1(String str, WVCallBackContext wVCallBackContext, Context context, Continuation<? super VocLockBridge$activate$1$1> continuation) {
        super(2, continuation);
        this.$param = str;
        this.$callback = wVCallBackContext;
        this.$it = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VocLockBridge$activate$1$1(this.$param, this.$callback, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VocLockBridge$activate$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$param;
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            return Unit.INSTANCE;
        }
        try {
            JSBParams jSBParams = (JSBParams) JSON.parseObject(this.$param, JSBParams.class);
            VocLockHelperV2 vocLockHelperV2 = new VocLockHelperV2();
            Context context = this.$it;
            Intrinsics.checkNotNull(jSBParams);
            final WVCallBackContext wVCallBackContext = this.$callback;
            vocLockHelperV2.activate(context, jSBParams, new ActivateCallback() { // from class: com.tmall.campus.bizwebview.plugin.VocLockBridge$activate$1$1.1
                @Override // com.tmall.campus.doorlock.ActivateCallback
                public void onActivateFailed(@Nullable String code, @Nullable String message) {
                    if (message != null) {
                        WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", message, code);
                    }
                }

                @Override // com.tmall.campus.doorlock.ActivateCallback
                public void onActivateSuccess(@Nullable ActivateResult result) {
                    String activationKey;
                    JSONObject jSONObject = new JSONObject();
                    if (result != null && (activationKey = result.getActivationKey()) != null) {
                        jSONObject.put("activationKey", activationKey);
                    }
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                }
            });
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
        }
        return Unit.INSTANCE;
    }
}
