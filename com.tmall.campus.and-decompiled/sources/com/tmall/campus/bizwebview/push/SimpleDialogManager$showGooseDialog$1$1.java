package com.tmall.campus.bizwebview.push;

import android.app.Activity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.GooseInfo;
import com.tmall.campus.p1499ui.widget.dialog.GooseDialog;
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

/* JADX INFO: compiled from: SimpleDialogManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.push.SimpleDialogManager$showGooseDialog$1$1", m86453f = "SimpleDialogManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class SimpleDialogManager$showGooseDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ GooseInfo $gooseInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleDialogManager$showGooseDialog$1$1(Activity activity, GooseInfo gooseInfo, Continuation<? super SimpleDialogManager$showGooseDialog$1$1> continuation) {
        super(2, continuation);
        this.$context = activity;
        this.$gooseInfo = gooseInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SimpleDialogManager$showGooseDialog$1$1(this.$context, this.$gooseInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SimpleDialogManager$showGooseDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Show loop dialog，current foreground context：" + this.$context.getClass().getSimpleName(), null, 4, null);
        try {
            GooseDialog.INSTANCE.newInstance(this.$context, this.$gooseInfo).show();
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Show loop dialog failed: " + e.getMessage(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
