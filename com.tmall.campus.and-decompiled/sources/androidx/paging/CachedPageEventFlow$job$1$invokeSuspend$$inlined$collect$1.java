package androidx.paging;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m86443d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1<T> implements FlowCollector<IndexedValue<? extends PageEvent<T>>> {
    final /* synthetic */ CachedPageEventFlow this$0;

    /* JADX INFO: renamed from: androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1$1 */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1", m86453f = "CachedPageEventFlow.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m86456m = "emit", m86457n = {"this", AdvanceSetting.NETWORK_TYPE}, m86458s = {"L$0", "L$1"})
    public static final class C07421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C07421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1(CachedPageEventFlow cachedPageEventFlow) {
        this.this$0 = cachedPageEventFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(IndexedValue<? extends PageEvent<T>> indexedValue, @NotNull Continuation<? super Unit> continuation) {
        C07421 c07421;
        IndexedValue<? extends PageEvent<T>> indexedValue2;
        CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1<T> cachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1;
        if (continuation instanceof C07421) {
            c07421 = (C07421) continuation;
            int i = c07421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07421.label = i - Integer.MIN_VALUE;
            } else {
                c07421 = new C07421(continuation);
            }
        }
        Object obj = c07421.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07421.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            indexedValue2 = indexedValue;
            MutableSharedFlow mutableSharedFlow = this.this$0.mutableSharedSrc;
            c07421.L$0 = this;
            c07421.L$1 = indexedValue2;
            c07421.label = 1;
            if (mutableSharedFlow.emit(indexedValue2, c07421) == coroutine_suspended) {
                return coroutine_suspended;
            }
            cachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            indexedValue2 = (IndexedValue) c07421.L$1;
            cachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1 = (CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1) c07421.L$0;
            ResultKt.throwOnFailure(obj);
        }
        FlattenedPageController flattenedPageController = cachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.this$0.pageController;
        c07421.L$0 = null;
        c07421.L$1 = null;
        c07421.label = 2;
        if (flattenedPageController.record(indexedValue2, c07421) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
