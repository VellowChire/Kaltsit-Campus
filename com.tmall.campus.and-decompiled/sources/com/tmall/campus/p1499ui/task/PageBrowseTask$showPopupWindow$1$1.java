package com.tmall.campus.p1499ui.task;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageBrowseTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ui.task.PageBrowseTask$showPopupWindow$1$1", m86453f = "PageBrowseTask.kt", m86454i = {0}, m86455l = {61, 69}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
public final class PageBrowseTask$showPopupWindow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PageBrowseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBrowseTask$showPopupWindow$1$1(PageBrowseTask pageBrowseTask, Continuation<? super PageBrowseTask$showPopupWindow$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pageBrowseTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PageBrowseTask$showPopupWindow$1$1 pageBrowseTask$showPopupWindow$1$1 = new PageBrowseTask$showPopupWindow$1$1(this.this$0, continuation);
        pageBrowseTask$showPopupWindow$1$1.L$0 = obj;
        return pageBrowseTask$showPopupWindow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PageBrowseTask$showPopupWindow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0043 -> B:18:0x0046). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (this.this$0.remainingTime > 0) {
            }
            this.this$0.onTaskComplete();
            this.L$0 = null;
            this.label = 2;
            if (DelayKt.delay(4000L, this) == coroutine_suspended) {
            }
            this.this$0.stopTask();
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.stopTask();
            return Unit.INSTANCE;
        }
        coroutineScope = (CoroutineScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (this.this$0.isResumed) {
            this.this$0.remainingTime--;
            float f = this.this$0.remainingTime / this.this$0.durationMillis;
            PageBrowsePopWindow pageBrowsePopWindow = this.this$0.popupWindow;
            if (pageBrowsePopWindow != null) {
                pageBrowsePopWindow.updateProgress(this.this$0.remainingTime, f);
            }
        }
        if (this.this$0.remainingTime > 0 || !CoroutineScopeKt.isActive(coroutineScope)) {
            this.this$0.onTaskComplete();
            this.L$0 = null;
            this.label = 2;
            if (DelayKt.delay(4000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.stopTask();
            return Unit.INSTANCE;
        }
        this.L$0 = coroutineScope;
        this.label = 1;
        if (DelayKt.delay(1000L, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (this.this$0.isResumed) {
        }
        if (this.this$0.remainingTime > 0) {
        }
        this.this$0.onTaskComplete();
        this.L$0 = null;
        this.label = 2;
        if (DelayKt.delay(4000L, this) == coroutine_suspended) {
        }
        this.this$0.stopTask();
        return Unit.INSTANCE;
    }
}
