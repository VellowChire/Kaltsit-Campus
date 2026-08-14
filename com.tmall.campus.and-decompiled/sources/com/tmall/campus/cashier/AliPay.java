package com.tmall.campus.cashier;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AliPay.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\f\u0018\u00010\nJ!\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000f\"\u00020\bH\u0002¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/cashier/AliPay;", "", "()V", "callAliPay", "Lkotlinx/coroutines/Job;", "activity", "Landroid/app/Activity;", "orderInfo", "", "callback", "Lkotlin/Function2;", "", "", "reportError", "args", "", "([Ljava/lang/String;)V", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAliPay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliPay.kt\ncom/tmall/campus/cashier/AliPay\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class AliPay {

    @NotNull
    public static final AliPay INSTANCE = new AliPay();

    /* JADX INFO: renamed from: com.tmall.campus.cashier.AliPay$callAliPay$1 */
    /* JADX INFO: compiled from: AliPay.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.cashier.AliPay$callAliPay$1", m86453f = "AliPay.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function2<Boolean, String, Unit> $callback;
        final /* synthetic */ String $orderInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C215691(Activity activity, String str, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super C215691> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$orderInfo = str;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215691(this.$activity, this.$orderInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, String> mapPayV2 = new PayTask(this.$activity).payV2(this.$orderInfo, true);
            String str = mapPayV2.get(C3784l.f5616a);
            if (Intrinsics.areEqual(str, "9000")) {
                Function2<Boolean, String, Unit> function2 = this.$callback;
                if (function2 != null) {
                    function2.mo86887invoke(Boxing.boxBoolean(true), str);
                }
                return Unit.INSTANCE;
            }
            Function2<Boolean, String, Unit> function22 = this.$callback;
            if (function22 != null) {
                function22.mo86887invoke(Boxing.boxBoolean(false), str);
            }
            AliPay aliPay = AliPay.INSTANCE;
            String str2 = this.$orderInfo;
            String jSONString = JSON.toJSONString(mapPayV2);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            aliPay.reportError(str2, jSONString);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job callAliPay(@NotNull Activity activity, @NotNull String orderInfo, @Nullable Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
        return CoroutineExtensionsKt.launch$default(activity, Dispatchers.getIO(), (CoroutineStart) null, new C215691(activity, orderInfo, callback, null), 2, (Object) null);
    }

    public final void reportError(String... args) {
        CashierTracker.INSTANCE.warn("payError", (String[]) Arrays.copyOf(args, args.length));
    }
}
