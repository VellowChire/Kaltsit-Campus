package androidx.paging;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m86443d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1<T> implements FlowCollector<T> {
    final /* synthetic */ FlowCollector $$this$flow$inlined;
    final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
    final /* synthetic */ Function3 $operation$inlined;

    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1$1 */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1", m86453f = "FlowExt.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m86456m = "emit", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C07621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C07621(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1(Ref.ObjectRef objectRef, Function3 function3, FlowCollector flowCollector) {
        this.$accumulator$inlined = objectRef;
        this.$operation$inlined = function3;
        this.$$this$flow$inlined = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(T t, @NotNull Continuation<? super Unit> continuation) {
        C07621 c07621;
        FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1<T> flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C07621) {
            c07621 = (C07621) continuation;
            int i = c07621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07621.label = i - Integer.MIN_VALUE;
            } else {
                c07621 = new C07621(continuation);
            }
        }
        T t2 = (T) c07621.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07621.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(t2);
            Ref.ObjectRef objectRef2 = this.$accumulator$inlined;
            Function3 function3 = this.$operation$inlined;
            T t3 = objectRef2.element;
            c07621.L$0 = this;
            c07621.L$1 = objectRef2;
            c07621.label = 1;
            InlineMarker.mark(6);
            Object objInvoke = function3.invoke(t3, t, c07621);
            InlineMarker.mark(7);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 = this;
            t2 = (T) objInvoke;
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(t2);
                return Unit.INSTANCE;
            }
            objectRef = (Ref.ObjectRef) c07621.L$1;
            flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 = (FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1) c07621.L$0;
            ResultKt.throwOnFailure(t2);
        }
        objectRef.element = t2;
        FlowCollector flowCollector = flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1.$$this$flow$inlined;
        T t4 = flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1.$accumulator$inlined.element;
        c07621.L$0 = null;
        c07621.L$1 = null;
        c07621.label = 2;
        if (flowCollector.emit(t4, c07621) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
