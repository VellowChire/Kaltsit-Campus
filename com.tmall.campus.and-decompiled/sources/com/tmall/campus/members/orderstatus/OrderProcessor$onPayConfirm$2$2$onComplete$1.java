package com.tmall.campus.members.orderstatus;

import android.app.Dialog;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$onPayConfirm$2$2$onComplete$1", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {226, MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class OrderProcessor$onPayConfirm$2$2$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<Boolean> $continuation;
    final /* synthetic */ PasswordDialog $dialog;
    final /* synthetic */ String $memberCode;
    final /* synthetic */ String $orderId;
    final /* synthetic */ String $pwd;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderProcessor$onPayConfirm$2$2$onComplete$1(String str, String str2, PasswordDialog passwordDialog, String str3, CancellableContinuation<? super Boolean> cancellableContinuation, Continuation<? super OrderProcessor$onPayConfirm$2$2$onComplete$1> continuation) {
        super(2, continuation);
        this.$pwd = str;
        this.$orderId = str2;
        this.$dialog = passwordDialog;
        this.$memberCode = str3;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OrderProcessor$onPayConfirm$2$2$onComplete$1(this.$pwd, this.$orderId, this.$dialog, this.$memberCode, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((OrderProcessor$onPayConfirm$2$2$onComplete$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
            String str = this.$pwd;
            String str2 = this.$orderId;
            this.label = 1;
            obj = orderProcessor.continuePay(str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(true), null, 2, null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        RecheckStateInfo recheckStateInfo = (RecheckStateInfo) obj;
        String state = recheckStateInfo != null ? recheckStateInfo.getState() : null;
        if (state != null) {
            switch (state.hashCode()) {
                case -1617199657:
                    if (!state.equals("INVALID")) {
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = new StringBuilder();
                        sb.append("unknown status: ");
                        sb.append(recheckStateInfo == null ? recheckStateInfo.getState() : null);
                        Logger.w$default(logger, "OrderProcessor", sb.toString(), null, 4, null);
                        ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(false), null, 2, null);
                    } else {
                        this.$dialog.dismiss();
                        OrderProcessor.INSTANCE.showOrderInvalidDialog(this.$memberCode);
                        ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(false), null, 2, null);
                    }
                    break;
                case -1149187101:
                    if (state.equals("SUCCESS")) {
                        this.$dialog.dismiss();
                        OrderProcessor orderProcessor2 = OrderProcessor.INSTANCE;
                        orderProcessor2.markOrderProcessingDone(this.$orderId);
                        String str3 = this.$memberCode;
                        this.label = 2;
                        if (orderProcessor2.continuePoll(str3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(true), null, 2, null);
                    }
                    Logger logger2 = Logger.INSTANCE;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("unknown status: ");
                    sb2.append(recheckStateInfo == null ? recheckStateInfo.getState() : null);
                    Logger.w$default(logger2, "OrderProcessor", sb2.toString(), null, 4, null);
                    ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(false), null, 2, null);
                    break;
                case -739756977:
                    if (state.equals("PASSWORD_LOCK")) {
                        this.$dialog.dismiss();
                        OrderProcessor.INSTANCE.showPwdLockDialog(this.$memberCode);
                        ContinuationExtensionsKt.safeResume$default(this.$continuation, Boxing.boxBoolean(false), null, 2, null);
                        break;
                    }
                    break;
                case 772542339:
                    if (state.equals("WRONG_PASS")) {
                        this.$dialog.clearPwd();
                        String string = Resource.getString(R$string.password_error_tooltip, String.valueOf(recheckStateInfo.getRetry()));
                        Dialog dialog = this.$dialog.getDialog();
                        if (dialog != null && dialog.isShowing()) {
                            this.$dialog.updateSubtitle(string, "#FF2842");
                        }
                        break;
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
    }
}
