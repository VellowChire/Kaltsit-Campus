package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Channels.common.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a7\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0087Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000b\u001a!\u0010\u000e\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00012\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m86443d2 = {ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/Function1;", "", "action", "consumeEach", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toList", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "cancelConsumed", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V", "", "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m86444k = 5, m86445mv = {1, 6, 0}, m86448xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class ChannelsKt__Channels_commonKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1 */
    /* JADX INFO: compiled from: Channels.common.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 176)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m86453f = "Channels.common.kt", m86454i = {0, 0}, m86455l = {104}, m86456m = "consumeEach", m86457n = {"action", "$this$consume$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252341<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252341(Continuation<? super C252341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__Channels_commonKt.consumeEach((ReceiveChannel) null, (Function1) null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3 */
    /* JADX INFO: compiled from: Channels.common.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 176)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m86453f = "Channels.common.kt", m86454i = {0, 0}, m86455l = {129}, m86456m = "consumeEach", m86457n = {"action", "channel$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252353<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252353(Continuation<? super C252353> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__Channels_commonKt.consumeEach((BroadcastChannel) null, (Function1) null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1 */
    /* JADX INFO: compiled from: Channels.common.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m86453f = "Channels.common.kt", m86454i = {0, 0}, m86455l = {148}, m86456m = "toList", m86457n = {"$this$toList_u24lambda_u2d3", "$this$consume$iv$iv"}, m86458s = {"L$1", "L$2"})
    public static final class C252361<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C252361(Continuation<? super C252361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toList(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object consumeEach(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        C252341 c252341;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Function1<? super E, Unit> function12;
        Object objHasNext;
        if (continuation instanceof C252341) {
            c252341 = (C252341) continuation;
            int i = c252341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252341.label = i - Integer.MIN_VALUE;
            } else {
                c252341 = new C252341(continuation);
            }
        }
        Object obj = c252341.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                function12 = function1;
                c252341.L$0 = function12;
                c252341.L$1 = receiveChannel2;
                c252341.L$2 = it;
                c252341.label = 1;
                objHasNext = it.hasNext(c252341);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252341.L$2;
            receiveChannel2 = (ReceiveChannel) c252341.L$1;
            Function1<? super E, Unit> function13 = (Function1) c252341.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    function13.invoke((Object) it.next());
                    function12 = function13;
                    c252341.L$0 = function12;
                    c252341.L$1 = receiveChannel2;
                    c252341.L$2 = it;
                    c252341.label = 1;
                    objHasNext = it.hasNext(c252341);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function13 = function12;
                    obj = objHasNext;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.INSTANCE;
                        InlineMarker.finallyStart(1);
                        ChannelsKt.cancelConsumed(receiveChannel2, null);
                        InlineMarker.finallyEnd(1);
                        return Unit.INSTANCE;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    InlineMarker.finallyEnd(1);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0067, B:27:0x006f, B:28:0x0078), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0067, B:27:0x006f, B:28:0x0078), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object toList(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super List<? extends E>> continuation) {
        C252361 c252361;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        List list;
        ChannelIterator it;
        ?? r4;
        Object objHasNext;
        if (continuation instanceof C252361) {
            c252361 = (C252361) continuation;
            int i = c252361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252361.label = i - Integer.MIN_VALUE;
            } else {
                c252361 = new C252361(continuation);
            }
        }
        Object obj = c252361.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252361.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                list = listCreateListBuilder;
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r4 = listCreateListBuilder;
                c252361.L$0 = list;
                c252361.L$1 = r4;
                c252361.L$2 = receiveChannel2;
                c252361.L$3 = it;
                c252361.label = 1;
                objHasNext = it.hasNext(c252361);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252361.L$3;
            ReceiveChannel<? extends E> receiveChannel3 = (ReceiveChannel) c252361.L$2;
            List list2 = (List) c252361.L$1;
            List list3 = (List) c252361.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ?? r42 = list2;
                List list4 = list3;
                if (!((Boolean) obj).booleanValue()) {
                    r42.add(it.next());
                    receiveChannel2 = receiveChannel3;
                    r4 = r42;
                    list = list4;
                    try {
                        c252361.L$0 = list;
                        c252361.L$1 = r4;
                        c252361.L$2 = receiveChannel2;
                        c252361.L$3 = it;
                        c252361.label = 1;
                        objHasNext = it.hasNext(c252361);
                        if (objHasNext != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel3 = receiveChannel2;
                        obj = objHasNext;
                        r42 = r4;
                        list4 = list;
                        if (!((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            ChannelsKt.cancelConsumed(receiveChannel3, null);
                            return CollectionsKt__CollectionsJVMKt.build(list4);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                receiveChannel2 = receiveChannel3;
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:40:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:40:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0038). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object consumeEach(@NotNull BroadcastChannel<E> broadcastChannel, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C252353 c252353;
        ReceiveChannel<E> receiveChannel;
        Throwable th;
        ReceiveChannel<E> receiveChannel2;
        ChannelIterator it;
        Object objHasNext;
        if (continuation instanceof C252353) {
            c252353 = (C252353) continuation;
            int i = c252353.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252353.label = i - Integer.MIN_VALUE;
            } else {
                c252353 = new C252353(continuation);
            }
        }
        Object obj = c252353.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252353.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ReceiveChannel<E> receiveChannelOpenSubscription = broadcastChannel.openSubscription();
            try {
                receiveChannel2 = receiveChannelOpenSubscription;
                it = receiveChannelOpenSubscription.iterator();
                c252353.L$0 = function1;
                c252353.L$1 = receiveChannel2;
                c252353.L$2 = it;
                c252353.label = 1;
                objHasNext = it.hasNext(c252353);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel = receiveChannelOpenSubscription;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) c252353.L$2;
            receiveChannel = (ReceiveChannel) c252353.L$1;
            Function1<? super E, Unit> function12 = (Function1) c252353.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                C252353 c2523532 = c252353;
                ReceiveChannel<E> receiveChannel3 = receiveChannel;
                function1 = function12;
                C252353 c2523533 = c2523532;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        function1.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        c252353 = c2523533;
                        try {
                            c252353.L$0 = function1;
                            c252353.L$1 = receiveChannel2;
                            c252353.L$2 = it;
                            c252353.label = 1;
                            objHasNext = it.hasNext(c252353);
                            if (objHasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c2523532 = c252353;
                            receiveChannel3 = receiveChannel2;
                            obj = objHasNext;
                            C252353 c25235332 = c2523532;
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ReceiveChannel.DefaultImpls.cancel$default(receiveChannel3, null, 1, null);
                                InlineMarker.finallyEnd(1);
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        InlineMarker.finallyStart(1);
        ReceiveChannel.DefaultImpls.cancel$default(receiveChannel, null, 1, null);
        InlineMarker.finallyEnd(1);
        throw th;
    }

    @PublishedApi
    public static final void cancelConsumed(@NotNull ReceiveChannel<?> receiveChannel, @Nullable Throwable th) {
        if (th != null) {
            CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (CancellationException == null) {
                CancellationException = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", th);
            }
        }
        receiveChannel.cancel(CancellationException);
    }
}
