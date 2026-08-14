package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$bindTaobao$1$userCallback$1$callback$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {320}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class Navigator$bindTaobao$1$userCallback$1$callback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WVCallBackContext $callback;
    final /* synthetic */ JSONObject $resultObject;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Navigator$bindTaobao$1$userCallback$1$callback$1(WVCallBackContext wVCallBackContext, JSONObject jSONObject, Continuation<? super Navigator$bindTaobao$1$userCallback$1$callback$1> continuation) {
        super(2, continuation);
        this.$callback = wVCallBackContext;
        this.$resultObject = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new Navigator$bindTaobao$1$userCallback$1$callback$1(this.$callback, this.$resultObject, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((Navigator$bindTaobao$1$userCallback$1$callback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Navigator navigator = Navigator.INSTANCE;
            WVCallBackContext wVCallBackContext = this.$callback;
            this.label = 1;
            obj = navigator.showBindTaobaoConfirmDialog(wVCallBackContext, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            Navigator.INSTANCE.doBind(this.$callback, this.$resultObject);
        } else {
            this.$resultObject.put("boundTaobao", false);
            this.$resultObject.put("cancelled", true);
            WindVaneExtensionsKt.safeSuccess(this.$callback, this.$resultObject);
        }
        return Unit.INSTANCE;
    }
}
