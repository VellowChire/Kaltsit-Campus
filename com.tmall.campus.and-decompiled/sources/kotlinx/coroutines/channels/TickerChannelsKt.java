package kotlinx.coroutines.channels;

import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.EventLoop_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TickerChannels.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a1\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, m86443d2 = {"", DXAnimationSpecFactory.DELAY_MILLIS, "initialDelayMillis", "Lkotlinx/coroutines/channels/SendChannel;", "", "channel", "fixedPeriodTicker", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedDelayTicker", "kotlinx-coroutines-core"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class TickerChannelsKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1 */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.TickerChannelsKt", m86453f = "TickerChannels.kt", m86454i = {0, 0, 1, 1, 2, 2}, m86455l = {106, 108, 109}, m86456m = "fixedDelayTicker", m86457n = {"channel", DXAnimationSpecFactory.DELAY_MILLIS, "channel", DXAnimationSpecFactory.DELAY_MILLIS, "channel", DXAnimationSpecFactory.DELAY_MILLIS}, m86458s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    public static final class C252591 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C252591(Continuation<? super C252591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedDelayTicker(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1 */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.TickerChannelsKt", m86453f = "TickerChannels.kt", m86454i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, m86455l = {84, 88, 94, 96}, m86456m = "fixedPeriodTicker", m86457n = {"channel", DXAnimationSpecFactory.DELAY_MILLIS, "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, m86458s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    public static final class C252601 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C252601(Continuation<? super C252601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedPeriodTicker(0L, 0L, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ec -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0102 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedPeriodTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C252601 c252601;
        SendChannel sendChannel2;
        long j3;
        long j4;
        long jDelayToNanos;
        long j5;
        long j6;
        SendChannel sendChannel3;
        char c;
        long j7;
        long jCoerceAtLeast;
        char c2;
        long jDelayNanosToMillis;
        char c3;
        Unit unit;
        if (continuation instanceof C252601) {
            c252601 = (C252601) continuation;
            int i = c252601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252601.label = i - Integer.MIN_VALUE;
            } else {
                c252601 = new C252601(continuation);
            }
        }
        Object obj = c252601.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractTimeSourceKt.getTimeSource();
            long jNanoTime = System.nanoTime() + EventLoop_commonKt.delayToNanos(j2);
            sendChannel2 = sendChannel;
            c252601.L$0 = sendChannel2;
            j3 = j;
            c252601.J$0 = j3;
            c252601.J$1 = jNanoTime;
            c252601.label = 1;
            if (DelayKt.delay(j2, c252601) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j4 = jNanoTime;
        } else if (i2 == 1) {
            j4 = c252601.J$1;
            long j8 = c252601.J$0;
            SendChannel sendChannel4 = (SendChannel) c252601.L$0;
            ResultKt.throwOnFailure(obj);
            sendChannel2 = sendChannel4;
            j3 = j8;
        } else if (i2 == 2) {
            j6 = c252601.J$1;
            j7 = c252601.J$0;
            sendChannel3 = (SendChannel) c252601.L$0;
            ResultKt.throwOnFailure(obj);
            AbstractTimeSourceKt.getTimeSource();
            long jNanoTime2 = System.nanoTime();
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j7 - jNanoTime2, 0L);
            if (jCoerceAtLeast != 0) {
            }
            c2 = 3;
            jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
            c252601.L$0 = sendChannel3;
            c252601.J$0 = j7;
            c252601.J$1 = j6;
            c3 = 4;
            c252601.label = 4;
            if (DelayKt.delay(jDelayNanosToMillis, c252601) == coroutine_suspended) {
            }
            long j9 = j6;
            j4 = j7;
            jDelayToNanos = j9;
            sendChannel2 = sendChannel3;
            long j10 = j4 + jDelayToNanos;
            unit = Unit.INSTANCE;
            c252601.L$0 = sendChannel2;
            c252601.J$0 = j10;
            c252601.J$1 = jDelayToNanos;
            c252601.label = 2;
            if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
            }
        } else if (i2 == 3) {
            j6 = c252601.J$1;
            j5 = c252601.J$0;
            sendChannel3 = (SendChannel) c252601.L$0;
            ResultKt.throwOnFailure(obj);
            c = 3;
            long j11 = j6;
            j4 = j5;
            jDelayToNanos = j11;
            sendChannel2 = sendChannel3;
            long j102 = j4 + jDelayToNanos;
            unit = Unit.INSTANCE;
            c252601.L$0 = sendChannel2;
            c252601.J$0 = j102;
            c252601.J$1 = jDelayToNanos;
            c252601.label = 2;
            if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
            }
        } else if (i2 == 4) {
            j6 = c252601.J$1;
            j7 = c252601.J$0;
            sendChannel3 = (SendChannel) c252601.L$0;
            ResultKt.throwOnFailure(obj);
            c3 = 4;
            c2 = 3;
            long j92 = j6;
            j4 = j7;
            jDelayToNanos = j92;
            sendChannel2 = sendChannel3;
            long j1022 = j4 + jDelayToNanos;
            unit = Unit.INSTANCE;
            c252601.L$0 = sendChannel2;
            c252601.J$0 = j1022;
            c252601.J$1 = jDelayToNanos;
            c252601.label = 2;
            if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
                return coroutine_suspended;
            }
            sendChannel3 = sendChannel2;
            j6 = jDelayToNanos;
            j7 = j1022;
            AbstractTimeSourceKt.getTimeSource();
            long jNanoTime22 = System.nanoTime();
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j7 - jNanoTime22, 0L);
            if (jCoerceAtLeast != 0 && j6 != 0) {
                long j12 = j6 - ((jNanoTime22 - j7) % j6);
                j5 = jNanoTime22 + j12;
                long jDelayNanosToMillis2 = EventLoop_commonKt.delayNanosToMillis(j12);
                c252601.L$0 = sendChannel3;
                c252601.J$0 = j5;
                c252601.J$1 = j6;
                c = 3;
                c252601.label = 3;
                if (DelayKt.delay(jDelayNanosToMillis2, c252601) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long j112 = j6;
                j4 = j5;
                jDelayToNanos = j112;
                sendChannel2 = sendChannel3;
                long j10222 = j4 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c252601.L$0 = sendChannel2;
                c252601.J$0 = j10222;
                c252601.J$1 = jDelayToNanos;
                c252601.label = 2;
                if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
                }
            } else {
                c2 = 3;
                jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c252601.L$0 = sendChannel3;
                c252601.J$0 = j7;
                c252601.J$1 = j6;
                c3 = 4;
                c252601.label = 4;
                if (DelayKt.delay(jDelayNanosToMillis, c252601) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long j922 = j6;
                j4 = j7;
                jDelayToNanos = j922;
                sendChannel2 = sendChannel3;
                long j102222 = j4 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c252601.L$0 = sendChannel2;
                c252601.J$0 = j102222;
                c252601.J$1 = jDelayToNanos;
                c252601.label = 2;
                if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jDelayToNanos = EventLoop_commonKt.delayToNanos(j3);
        long j1022222 = j4 + jDelayToNanos;
        unit = Unit.INSTANCE;
        c252601.L$0 = sendChannel2;
        c252601.J$0 = j1022222;
        c252601.J$1 = jDelayToNanos;
        c252601.label = 2;
        if (sendChannel2.send(unit, c252601) != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedDelayTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C252591 c252591;
        SendChannel<? super Unit> sendChannel2;
        if (continuation instanceof C252591) {
            c252591 = (C252591) continuation;
            int i = c252591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252591.label = i - Integer.MIN_VALUE;
            } else {
                c252591 = new C252591(continuation);
            }
        }
        Object obj = c252591.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c252591.L$0 = sendChannel;
            c252591.J$0 = j;
            c252591.label = 1;
            if (DelayKt.delay(j2, c252591) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            j = c252591.J$0;
            sendChannel = (SendChannel) c252591.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i2 == 2) {
            j = c252591.J$0;
            sendChannel2 = (SendChannel) c252591.L$0;
            ResultKt.throwOnFailure(obj);
            c252591.L$0 = sendChannel2;
            c252591.J$0 = j;
            c252591.label = 3;
            if (DelayKt.delay(j, c252591) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sendChannel = sendChannel2;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c252591.J$0;
            sendChannel2 = (SendChannel) c252591.L$0;
            ResultKt.throwOnFailure(obj);
            sendChannel = sendChannel2;
        }
        Unit unit = Unit.INSTANCE;
        c252591.L$0 = sendChannel;
        c252591.J$0 = j;
        c252591.label = 2;
        if (sendChannel.send(unit, c252591) != coroutine_suspended) {
            return coroutine_suspended;
        }
        sendChannel2 = sendChannel;
        c252591.L$0 = sendChannel2;
        c252591.J$0 = j;
        c252591.label = 3;
        if (DelayKt.delay(j, c252591) == coroutine_suspended) {
        }
        sendChannel = sendChannel2;
        Unit unit2 = Unit.INSTANCE;
        c252591.L$0 = sendChannel;
        c252591.J$0 = j;
        c252591.label = 2;
        if (sendChannel.send(unit2, c252591) != coroutine_suspended) {
        }
    }
}
