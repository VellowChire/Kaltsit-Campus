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
public final class FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1<T> implements FlowCollector<T> {
    final /* synthetic */ FlowCollector $$this$flow$inlined;
    final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
    final /* synthetic */ Function3 $operation$inlined;

    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1$1 */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1", m86453f = "FlowExt.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO}, m86456m = "emit", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C07601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C07601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1(Ref.ObjectRef objectRef, Function3 function3, FlowCollector flowCollector) {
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
        C07601 c07601;
        Ref.ObjectRef objectRef;
        FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1<T> flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1;
        if (continuation instanceof C07601) {
            c07601 = (C07601) continuation;
            int i = c07601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07601.label = i - Integer.MIN_VALUE;
            } else {
                c07601 = new C07601(continuation);
            }
        }
        Object obj = c07601.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$accumulator$inlined;
            if (objectRef.element != FlowExtKt.NULL) {
                Function3 function3 = this.$operation$inlined;
                T t2 = this.$accumulator$inlined.element;
                c07601.L$0 = this;
                c07601.L$1 = objectRef;
                c07601.label = 1;
                InlineMarker.mark(6);
                t = (T) function3.invoke(t2, t, c07601);
                InlineMarker.mark(7);
                if (t == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) c07601.L$1;
            flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1 = (FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1) c07601.L$0;
            ResultKt.throwOnFailure(obj);
            objectRef = objectRef2;
            t = (T) obj;
        }
        objectRef.element = t;
        FlowCollector flowCollector = flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.$$this$flow$inlined;
        T t3 = flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.$accumulator$inlined.element;
        c07601.L$0 = null;
        c07601.L$1 = null;
        c07601.label = 2;
        if (flowCollector.emit(t3, c07601) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
