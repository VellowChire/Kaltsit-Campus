package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.anythink.core.common.p115b.C4541e;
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
@Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ProducerScope;"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", m86453f = "Deprecated.kt", m86454i = {0, 1, 1, 2, 3, 4}, m86455l = {181, 182, 183, 187, 188}, m86456m = "invokeSuspend", m86457n = {"$this$produce", "$this$produce", C4541e.f11120a, "$this$produce", "$this$produce", "$this$produce"}, m86458s = {"L$0", "L$0", "L$2", "L$0", "L$0", "L$0"})
final class ChannelsKt__DeprecatedKt$dropWhile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ ReceiveChannel $this_dropWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$dropWhile$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_dropWhile = receiveChannel;
        this.$predicate = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$1 = new ChannelsKt__DeprecatedKt$dropWhile$1(this.$this_dropWhile, this.$predicate, continuation);
        channelsKt__DeprecatedKt$dropWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$dropWhile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull ProducerScope producerScope, @Nullable Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$dropWhile$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009f -> B:16:0x0054). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ec -> B:10:0x0023). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelIterator it;
        ProducerScope producerScope;
        ProducerScope producerScope2;
        ChannelIterator it2;
        ProducerScope producerScope3;
        ChannelIterator channelIterator;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope4 = (ProducerScope) this.L$0;
            it = this.$this_dropWhile.iterator();
            producerScope = producerScope4;
            this.L$0 = producerScope;
            this.L$1 = it;
            this.L$2 = null;
            this.label = 1;
            obj = it.hasNext(this);
            if (obj == coroutine_suspended) {
            }
            ProducerScope producerScope5 = producerScope;
            ChannelIterator channelIterator2 = it;
            producerScope2 = producerScope5;
            if (((Boolean) obj).booleanValue()) {
            }
            it2 = this.$this_dropWhile.iterator();
            this.L$0 = producerScope2;
            this.L$1 = it2;
            this.label = 4;
            objHasNext = it2.hasNext(this);
            if (objHasNext == coroutine_suspended) {
            }
        } else if (i == 1) {
            it = (ChannelIterator) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope52 = producerScope;
            ChannelIterator channelIterator22 = it;
            producerScope2 = producerScope52;
            if (((Boolean) obj).booleanValue()) {
            }
            it2 = this.$this_dropWhile.iterator();
            this.L$0 = producerScope2;
            this.L$1 = it2;
            this.label = 4;
            objHasNext = it2.hasNext(this);
            if (objHasNext == coroutine_suspended) {
            }
        } else if (i == 2) {
            Object obj2 = this.L$2;
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            ProducerScope producerScope6 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            ChannelIterator channelIterator4 = channelIterator3;
            Object obj3 = obj2;
            it = channelIterator4;
            if (((Boolean) obj).booleanValue()) {
                this.L$0 = producerScope6;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                if (producerScope6.send(obj3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope2 = producerScope6;
                it2 = this.$this_dropWhile.iterator();
                this.L$0 = producerScope2;
                this.L$1 = it2;
                this.label = 4;
                objHasNext = it2.hasNext(this);
                if (objHasNext == coroutine_suspended) {
                }
            } else {
                producerScope = producerScope6;
                this.L$0 = producerScope;
                this.L$1 = it;
                this.L$2 = null;
                this.label = 1;
                obj = it.hasNext(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ProducerScope producerScope522 = producerScope;
                ChannelIterator channelIterator222 = it;
                producerScope2 = producerScope522;
                if (((Boolean) obj).booleanValue()) {
                    Object next = channelIterator222.next();
                    Function2 function2 = this.$predicate;
                    this.L$0 = producerScope2;
                    this.L$1 = channelIterator222;
                    this.L$2 = next;
                    this.label = 2;
                    Object objMo86887invoke = function2.mo86887invoke(next, this);
                    if (objMo86887invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    channelIterator4 = channelIterator222;
                    obj3 = next;
                    obj = objMo86887invoke;
                    producerScope6 = producerScope2;
                    it = channelIterator4;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                it2 = this.$this_dropWhile.iterator();
                this.L$0 = producerScope2;
                this.L$1 = it2;
                this.label = 4;
                objHasNext = it2.hasNext(this);
                if (objHasNext == coroutine_suspended) {
                }
            }
        } else if (i == 3) {
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            it2 = this.$this_dropWhile.iterator();
            this.L$0 = producerScope2;
            this.L$1 = it2;
            this.label = 4;
            objHasNext = it2.hasNext(this);
            if (objHasNext == coroutine_suspended) {
            }
        } else if (i == 4) {
            channelIterator = (ChannelIterator) this.L$1;
            producerScope3 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) this.L$1;
            producerScope3 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            it2 = channelIterator;
            producerScope2 = producerScope3;
            this.L$0 = producerScope2;
            this.L$1 = it2;
            this.label = 4;
            objHasNext = it2.hasNext(this);
            if (objHasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            ProducerScope producerScope7 = producerScope2;
            channelIterator = it2;
            obj = objHasNext;
            producerScope3 = producerScope7;
            if (!((Boolean) obj).booleanValue()) {
                Object next2 = channelIterator.next();
                this.L$0 = producerScope3;
                this.L$1 = channelIterator;
                this.label = 5;
                if (producerScope3.send(next2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it2 = channelIterator;
                producerScope2 = producerScope3;
                this.L$0 = producerScope2;
                this.L$1 = it2;
                this.label = 4;
                objHasNext = it2.hasNext(this);
                if (objHasNext == coroutine_suspended) {
                }
            } else {
                return Unit.INSTANCE;
            }
        }
    }
}
