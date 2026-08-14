package com.mxchip.sdk.mesh.mesh;

import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshConnectionManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.mxchip.sdk.mesh.mesh.MeshConnectionManager$2$1$3", m86453f = "MeshConnectionManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class MeshConnectionManager$2$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<MeshState, Map<String, ? extends Object>, Unit> $callback;
    final /* synthetic */ String $confirmationKey;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeshConnectionManager$2$1$3(String str, Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> function2, String str2, Continuation<? super MeshConnectionManager$2$1$3> continuation) {
        super(2, continuation);
        this.$confirmationKey = str;
        this.$callback = function2;
        this.$uuid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MeshConnectionManager$2$1$3(this.$confirmationKey, this.$callback, this.$uuid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MeshConnectionManager$2$1$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$confirmationKey.length() == 0) {
            this.$callback.mo86887invoke(MeshState.FAIL, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(AlipayConstant.SSO_ALIPAY_UUID_KEY, this.$uuid)));
        } else {
            MeshLogger.info("MeshConnectionManager", "waiting for user authentication input...");
            this.$callback.mo86887invoke(MeshState.PROVISIONING_AUTHENTICATION_INPUT_WAITING, MapsKt__MapsKt.mapOf(TuplesKt.m86450to(AlipayConstant.SSO_ALIPAY_UUID_KEY, this.$uuid), TuplesKt.m86450to("data", this.$confirmationKey)));
        }
        return Unit.INSTANCE;
    }
}
