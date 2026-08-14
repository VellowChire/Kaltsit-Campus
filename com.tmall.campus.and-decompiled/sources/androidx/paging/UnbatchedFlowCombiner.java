package androidx.paging;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003Be\u0012[\u0010\u0004\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ#\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001dR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000Rh\u0010\u0004\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0013R\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m86443d2 = {"Landroidx/paging/UnbatchedFlowCombiner;", "T1", "T2", "", "send", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "t1", "t2", "Landroidx/paging/CombineSource;", "updateFrom", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function4;)V", "initialDispatched", "Lkotlinx/coroutines/CompletableDeferred;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlin/jvm/functions/Function4;", "valueReceived", "", "[Lkotlinx/coroutines/CompletableDeferred;", AtomString.ATOM_values, "[Ljava/lang/Object;", "onNext", "index", "", "value", "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class UnbatchedFlowCombiner<T1, T2> {

    @NotNull
    private final CompletableDeferred<Unit> initialDispatched;

    @NotNull
    private final Mutex lock;

    @NotNull
    private final Function4<T1, T2, CombineSource, Continuation<? super Unit>, Object> send;

    @NotNull
    private final CompletableDeferred<Unit>[] valueReceived;

    @NotNull
    private final Object[] values;

    /* JADX INFO: renamed from: androidx.paging.UnbatchedFlowCombiner$onNext$1 */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.UnbatchedFlowCombiner", m86453f = "FlowExt.kt", m86454i = {0, 0, 0, 1, 1, 1, 1, 2, 2}, m86455l = {188, 227, 205}, m86456m = "onNext", m86457n = {"this", "value", "index", "this", "value", "$this$withLock_u24default$iv", "index", "this", "$this$withLock_u24default$iv"}, m86458s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1"})
    public static final class C08561 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ UnbatchedFlowCombiner<T1, T2> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08561(UnbatchedFlowCombiner<T1, T2> unbatchedFlowCombiner, Continuation<? super C08561> continuation) {
            super(continuation);
            this.this$0 = unbatchedFlowCombiner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.onNext(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnbatchedFlowCombiner(@NotNull Function4<? super T1, ? super T2, ? super CombineSource, ? super Continuation<? super Unit>, ? extends Object> send) {
        Intrinsics.checkNotNullParameter(send, "send");
        this.send = send;
        this.initialDispatched = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.lock = MutexKt.Mutex$default(false, 1, null);
        CompletableDeferred<Unit>[] completableDeferredArr = new CompletableDeferred[2];
        for (int i = 0; i < 2; i++) {
            completableDeferredArr[i] = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }
        this.valueReceived = completableDeferredArr;
        Object[] objArr = new Object[2];
        for (int i2 = 0; i2 < 2; i2++) {
            objArr[i2] = FlowExtKt.NULL;
        }
        this.values = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ab, B:36:0x00b2, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00da, B:54:0x00e4, B:52:0x00df, B:53:0x00e2, B:39:0x00bc), top: B:66:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ab, B:36:0x00b2, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00da, B:54:0x00e4, B:52:0x00df, B:53:0x00e2, B:39:0x00bc), top: B:66:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:34:0x00ab, B:36:0x00b2, B:43:0x00c3, B:45:0x00cb, B:48:0x00d5, B:50:0x00da, B:54:0x00e4, B:52:0x00df, B:53:0x00e2, B:39:0x00bc), top: B:66:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onNext(int i, @Nullable Object obj, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C08561 c08561;
        Object obj2;
        UnbatchedFlowCombiner<T1, T2> unbatchedFlowCombiner;
        Object obj3;
        Mutex mutex;
        int i2;
        UnbatchedFlowCombiner<T1, T2> unbatchedFlowCombiner2;
        Mutex mutex2;
        int length;
        int i3;
        boolean z;
        CombineSource combineSource;
        Function4<T1, T2, CombineSource, Continuation<? super Unit>, Object> function4;
        Object obj4;
        Object obj5;
        int i4 = i;
        if (continuation instanceof C08561) {
            c08561 = (C08561) continuation;
            int i5 = c08561.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c08561.label = i5 - Integer.MIN_VALUE;
            } else {
                c08561 = new C08561(this, continuation);
            }
        }
        Object obj6 = c08561.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c08561.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj6);
            if (this.valueReceived[i4].isCompleted()) {
                CompletableDeferred<Unit> completableDeferred = this.initialDispatched;
                c08561.L$0 = this;
                obj2 = obj;
                c08561.L$1 = obj2;
                c08561.I$0 = i4;
                c08561.label = 1;
                if (completableDeferred.await(c08561) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                obj2 = obj;
                this.valueReceived[i4].complete(Unit.INSTANCE);
            }
            unbatchedFlowCombiner = this;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        mutex2 = (Mutex) c08561.L$1;
                        unbatchedFlowCombiner2 = (UnbatchedFlowCombiner) c08561.L$0;
                        try {
                            ResultKt.throwOnFailure(obj6);
                            unbatchedFlowCombiner2.initialDispatched.complete(Unit.INSTANCE);
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c08561.I$0;
                mutex = (Mutex) c08561.L$2;
                obj3 = c08561.L$1;
                unbatchedFlowCombiner = (UnbatchedFlowCombiner) c08561.L$0;
                ResultKt.throwOnFailure(obj6);
                i2 = i4;
                unbatchedFlowCombiner2 = unbatchedFlowCombiner;
                try {
                    Object[] objArr = unbatchedFlowCombiner2.values;
                    length = objArr.length;
                    i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            z = false;
                            break;
                        }
                        if (objArr[i3] == FlowExtKt.NULL) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    Object[] objArr2 = unbatchedFlowCombiner2.values;
                    objArr2[i2] = obj3;
                    for (Object obj7 : objArr2) {
                        if (obj7 == FlowExtKt.NULL) {
                            mutex2 = mutex;
                            break;
                        }
                    }
                    if (!z) {
                        combineSource = CombineSource.INITIAL;
                    } else if (i2 == 0) {
                        combineSource = CombineSource.RECEIVER;
                    } else {
                        combineSource = CombineSource.OTHER;
                    }
                    function4 = unbatchedFlowCombiner2.send;
                    Object[] objArr3 = unbatchedFlowCombiner2.values;
                    obj4 = objArr3[0];
                    obj5 = objArr3[1];
                    c08561.L$0 = unbatchedFlowCombiner2;
                    c08561.L$1 = mutex;
                    c08561.L$2 = null;
                    c08561.label = 3;
                    if (function4.invoke((T1) obj4, (T2) obj5, combineSource, c08561) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex2 = mutex;
                    unbatchedFlowCombiner2.initialDispatched.complete(Unit.INSTANCE);
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i4 = c08561.I$0;
            obj2 = c08561.L$1;
            unbatchedFlowCombiner = (UnbatchedFlowCombiner) c08561.L$0;
            ResultKt.throwOnFailure(obj6);
        }
        Mutex mutex3 = unbatchedFlowCombiner.lock;
        c08561.L$0 = unbatchedFlowCombiner;
        c08561.L$1 = obj2;
        c08561.L$2 = mutex3;
        c08561.I$0 = i4;
        c08561.label = 2;
        if (mutex3.lock(null, c08561) == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj3 = obj2;
        mutex = mutex3;
        i2 = i4;
        unbatchedFlowCombiner2 = unbatchedFlowCombiner;
        Object[] objArr4 = unbatchedFlowCombiner2.values;
        length = objArr4.length;
        i3 = 0;
        while (true) {
            if (i3 < length) {
            }
            i3++;
        }
        Object[] objArr22 = unbatchedFlowCombiner2.values;
        objArr22[i2] = obj3;
        while (i < r7) {
        }
        if (!z) {
        }
        function4 = unbatchedFlowCombiner2.send;
        Object[] objArr32 = unbatchedFlowCombiner2.values;
        obj4 = objArr32[0];
        obj5 = objArr32[1];
        c08561.L$0 = unbatchedFlowCombiner2;
        c08561.L$1 = mutex;
        c08561.L$2 = null;
        c08561.label = 3;
        if (function4.invoke((T1) obj4, (T2) obj5, combineSource, c08561) != coroutine_suspended) {
        }
    }
}
