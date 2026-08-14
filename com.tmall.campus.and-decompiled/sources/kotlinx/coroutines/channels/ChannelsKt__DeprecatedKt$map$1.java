package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Deprecated.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "R", "Lkotlinx/coroutines/channels/ProducerScope;"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1, 2, 2}, m86455l = {487, 333, 333}, m86456m = "invokeSuspend", m86457n = {"$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
final class ChannelsKt__DeprecatedKt$map$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_map;
    final /* synthetic */ Function2<Object, Continuation<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$map$1(ReceiveChannel<Object> receiveChannel, Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super ChannelsKt__DeprecatedKt$map$1> continuation) {
        super(2, continuation);
        this.$this_map = receiveChannel;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$1 = new ChannelsKt__DeprecatedKt$map$1(this.$this_map, this.$transform, continuation);
        channelsKt__DeprecatedKt$map$1.L$0 = obj;
        return channelsKt__DeprecatedKt$map$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull ProducerScope<Object> producerScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ChannelsKt__DeprecatedKt$map$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0075, B:28:0x0089, B:30:0x0091, B:38:0x00c5, B:20:0x005f, B:23:0x006e), top: B:45:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5 A[Catch: all -> 0x0027, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0075, B:28:0x0089, B:30:0x0091, B:38:0x00c5, B:20:0x005f, B:23:0x006e), top: B:45:0x000a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c0 -> B:24:0x0075). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        ReceiveChannel<Object> receiveChannel;
        ProducerScope producerScope;
        Function2<Object, Continuation<Object>, Object> function2;
        ChannelIterator<Object> it;
        ReceiveChannel<Object> receiveChannel2;
        ProducerScope producerScope2;
        Function2<Object, Continuation<Object>, Object> function22;
        ChannelIterator<Object> channelIterator;
        ProducerScope producerScope3;
        ProducerScope producerScope4;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = (ProducerScope) this.L$0;
            receiveChannel = this.$this_map;
            function2 = this.$transform;
            it = receiveChannel.iterator();
        } else {
            if (i == 1) {
                it = (ChannelIterator) this.L$3;
                receiveChannel = (ReceiveChannel) this.L$2;
                function2 = (Function2) this.L$1;
                producerScope4 = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    return Unit.INSTANCE;
                }
                Object next = it.next();
                this.L$0 = producerScope4;
                this.L$1 = function2;
                this.L$2 = receiveChannel;
                this.L$3 = it;
                this.L$4 = producerScope4;
                this.label = 2;
                obj = function2.mo86887invoke(next, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope2 = producerScope4;
                function22 = function2;
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                producerScope3 = producerScope2;
                this.L$0 = producerScope2;
                this.L$1 = function22;
                this.L$2 = receiveChannel2;
                this.L$3 = channelIterator;
                this.L$4 = null;
                this.label = 3;
                if (producerScope3.send(obj, this) != coroutine_suspended) {
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    ChannelsKt.cancelConsumed(receiveChannel, th);
                    throw th2;
                }
            }
            if (i == 2) {
                producerScope3 = (ProducerScope) this.L$4;
                channelIterator = (ChannelIterator) this.L$3;
                receiveChannel2 = (ReceiveChannel) this.L$2;
                function22 = (Function2) this.L$1;
                producerScope2 = (ProducerScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = producerScope2;
                    this.L$1 = function22;
                    this.L$2 = receiveChannel2;
                    this.L$3 = channelIterator;
                    this.L$4 = null;
                    this.label = 3;
                    if (producerScope3.send(obj, this) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = channelIterator;
                    receiveChannel = receiveChannel2;
                    function2 = function22;
                    producerScope = producerScope2;
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel = receiveChannel2;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (ChannelIterator) this.L$3;
                receiveChannel = (ReceiveChannel) this.L$2;
                function2 = (Function2) this.L$1;
                ProducerScope producerScope5 = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                producerScope = producerScope5;
            }
        }
        this.L$0 = producerScope;
        this.L$1 = function2;
        this.L$2 = receiveChannel;
        this.L$3 = it;
        this.label = 1;
        Object objHasNext = it.hasNext(this);
        if (objHasNext == coroutine_suspended) {
            return coroutine_suspended;
        }
        producerScope4 = producerScope;
        obj = objHasNext;
        if (((Boolean) obj).booleanValue()) {
        }
        throw th;
    }
}
