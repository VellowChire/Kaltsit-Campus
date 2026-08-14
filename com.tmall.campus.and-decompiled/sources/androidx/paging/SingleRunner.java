package androidx.paging;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SingleRunner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J9\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m86443d2 = {"Landroidx/paging/SingleRunner;", "", "cancelPreviousInEqualPriority", "", "(Z)V", "holder", "Landroidx/paging/SingleRunner$Holder;", "runInIsolation", "", RemoteMessageConst.Notification.PRIORITY, "", AtomString.ATOM_EXT_block, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CancelIsolatedRunnerException", "Companion", "Holder", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class SingleRunner {
    public static final int DEFAULT_PRIORITY = 0;

    @NotNull
    private final Holder holder;

    /* JADX INFO: renamed from: androidx.paging.SingleRunner$runInIsolation$1 */
    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.SingleRunner", m86453f = "SingleRunner.kt", m86454i = {0}, m86455l = {49}, m86456m = "runInIsolation", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C08531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C08531(Continuation<? super C08531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SingleRunner.this.runInIsolation(0, null, this);
        }
    }

    public SingleRunner() {
        this(false, 1, null);
    }

    public SingleRunner(boolean z) {
        this.holder = new Holder(this, z);
    }

    public /* synthetic */ SingleRunner(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public static /* synthetic */ Object runInIsolation$default(SingleRunner singleRunner, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return singleRunner.runInIsolation(i, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runInIsolation(int i, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Unit> continuation) {
        C08531 c08531;
        SingleRunner singleRunner;
        if (continuation instanceof C08531) {
            c08531 = (C08531) continuation;
            int i2 = c08531.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c08531.label = i2 - Integer.MIN_VALUE;
            } else {
                c08531 = new C08531(continuation);
            }
        }
        Object obj = c08531.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c08531.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                C08542 c08542 = new C08542(i, function1, null);
                c08531.L$0 = this;
                c08531.label = 1;
                if (CoroutineScopeKt.coroutineScope(c08542, c08531) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancelIsolatedRunnerException e) {
                e = e;
                singleRunner = this;
                if (e.getRunner() != singleRunner) {
                    throw e;
                }
            }
        } else if (i3 == 1) {
            singleRunner = (SingleRunner) c08531.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancelIsolatedRunnerException e2) {
                e = e2;
                if (e.getRunner() != singleRunner) {
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.paging.SingleRunner$runInIsolation$2 */
    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.SingleRunner$runInIsolation$2", m86453f = "SingleRunner.kt", m86454i = {0, 1}, m86455l = {53, 59, 61, 61}, m86456m = "invokeSuspend", m86457n = {"myJob", "myJob"}, m86458s = {"L$0", "L$0"})
    public static final class C08542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ int $priority;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C08542(int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C08542> continuation) {
            super(2, continuation);
            this.$priority = i;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08542 c08542 = SingleRunner.this.new C08542(this.$priority, this.$block, continuation);
            c08542.L$0 = obj;
            return c08542;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r3v2, types: [androidx.paging.SingleRunner$Holder] */
        /* JADX WARN: Type inference failed for: r9v15, types: [androidx.paging.SingleRunner$Holder] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Job job;
            ?? r9;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            int i = 4;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext.Element element = ((CoroutineScope) this.L$0).getCoroutineContext().get(Job.INSTANCE);
                    if (element != null) {
                        Job job2 = (Job) element;
                        Holder holder = SingleRunner.this.holder;
                        int i2 = this.$priority;
                        this.L$0 = job2;
                        this.label = 1;
                        Object objTryEnqueue = holder.tryEnqueue(i2, job2, this);
                        if (objTryEnqueue == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        job = job2;
                        obj = objTryEnqueue;
                    } else {
                        throw new IllegalStateException("Internal error. coroutineScope should've created a job.".toString());
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            if (r1 == 3) {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            if (r1 == 4) {
                                Throwable th = (Throwable) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                throw th;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Job job3 = (Job) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = job3;
                        r9 = SingleRunner.this.holder;
                        i = 0;
                        this.L$0 = null;
                        this.label = 3;
                        if (r9.onFinish(r1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    Job job4 = (Job) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    job = job4;
                }
                if (((Boolean) obj).booleanValue()) {
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.L$0 = job;
                    this.label = 2;
                    r1 = job;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r9 = SingleRunner.this.holder;
                    i = 0;
                    this.L$0 = null;
                    this.label = 3;
                    if (r9.onFinish(r1, this) == coroutine_suspended) {
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                ?? r3 = SingleRunner.this.holder;
                this.L$0 = th2;
                this.label = i;
                if (r3.onFinish(r1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m86443d2 = {"Landroidx/paging/SingleRunner$CancelIsolatedRunnerException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "runner", "Landroidx/paging/SingleRunner;", "(Landroidx/paging/SingleRunner;)V", "getRunner", "()Landroidx/paging/SingleRunner;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
    public static final class CancelIsolatedRunnerException extends CancellationException {

        @NotNull
        private final SingleRunner runner;

        public CancelIsolatedRunnerException(@NotNull SingleRunner runner) {
            Intrinsics.checkNotNullParameter(runner, "runner");
            this.runner = runner;
        }

        @NotNull
        public final SingleRunner getRunner() {
            return this.runner;
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m86443d2 = {"Landroidx/paging/SingleRunner$Holder;", "", "singleRunner", "Landroidx/paging/SingleRunner;", "cancelPreviousInEqualPriority", "", "(Landroidx/paging/SingleRunner;Z)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "previous", "Lkotlinx/coroutines/Job;", "previousPriority", "", DAttrConstant.VIEW_EVENT_FINISH, "", "job", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryEnqueue", RemoteMessageConst.Notification.PRIORITY, "(ILkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
    public static final class Holder {
        private final boolean cancelPreviousInEqualPriority;

        @NotNull
        private final Mutex mutex;

        @Nullable
        private Job previous;
        private int previousPriority;

        @NotNull
        private final SingleRunner singleRunner;

        public Holder(@NotNull SingleRunner singleRunner, boolean z) {
            Intrinsics.checkNotNullParameter(singleRunner, "singleRunner");
            this.singleRunner = singleRunner;
            this.cancelPreviousInEqualPriority = z;
            this.mutex = MutexKt.Mutex$default(false, 1, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v4, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r2v9 */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object tryEnqueue(int i, @NotNull Job job, @NotNull Continuation<? super Boolean> continuation) {
            SingleRunner$Holder$tryEnqueue$1 singleRunner$Holder$tryEnqueue$1;
            Holder holder;
            ?? r2;
            Mutex mutex;
            ?? r1;
            Holder holder2;
            int i2;
            Mutex mutex2;
            ?? r22;
            Mutex mutex3;
            if (continuation instanceof SingleRunner$Holder$tryEnqueue$1) {
                singleRunner$Holder$tryEnqueue$1 = (SingleRunner$Holder$tryEnqueue$1) continuation;
                int i3 = singleRunner$Holder$tryEnqueue$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    singleRunner$Holder$tryEnqueue$1.label = i3 - Integer.MIN_VALUE;
                } else {
                    singleRunner$Holder$tryEnqueue$1 = new SingleRunner$Holder$tryEnqueue$1(this, continuation);
                }
            }
            Object obj = singleRunner$Holder$tryEnqueue$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = singleRunner$Holder$tryEnqueue$1.label;
            boolean z = true;
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex4 = this.mutex;
                    singleRunner$Holder$tryEnqueue$1.L$0 = this;
                    singleRunner$Holder$tryEnqueue$1.L$1 = job;
                    singleRunner$Holder$tryEnqueue$1.L$2 = mutex4;
                    singleRunner$Holder$tryEnqueue$1.I$0 = i;
                    singleRunner$Holder$tryEnqueue$1.label = 1;
                    if (mutex4.lock(null, singleRunner$Holder$tryEnqueue$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    holder = this;
                    r2 = job;
                    mutex = mutex4;
                } else {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            i = singleRunner$Holder$tryEnqueue$1.I$0;
                            Mutex mutex5 = (Mutex) singleRunner$Holder$tryEnqueue$1.L$2;
                            Job job2 = (Job) singleRunner$Holder$tryEnqueue$1.L$1;
                            holder2 = (Holder) singleRunner$Holder$tryEnqueue$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            r1 = job2;
                            mutex3 = mutex5;
                            holder = holder2;
                            r22 = r1;
                            mutex2 = mutex3;
                            holder.previous = r22;
                            holder.previousPriority = i;
                            job = mutex2;
                            return Boxing.boxBoolean(z);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = singleRunner$Holder$tryEnqueue$1.I$0;
                    Mutex mutex6 = (Mutex) singleRunner$Holder$tryEnqueue$1.L$2;
                    Job job3 = (Job) singleRunner$Holder$tryEnqueue$1.L$1;
                    holder = (Holder) singleRunner$Holder$tryEnqueue$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    r2 = job3;
                    mutex = mutex6;
                }
                Job job4 = holder.previous;
                if (job4 != null && job4.isActive() && (i2 = holder.previousPriority) >= i && (i2 != i || !holder.cancelPreviousInEqualPriority)) {
                    z = false;
                    job = mutex;
                    return Boxing.boxBoolean(z);
                }
                if (job4 != null) {
                    job4.cancel(new CancelIsolatedRunnerException(holder.singleRunner));
                }
                if (job4 != null) {
                    singleRunner$Holder$tryEnqueue$1.L$0 = holder;
                    singleRunner$Holder$tryEnqueue$1.L$1 = r2;
                    singleRunner$Holder$tryEnqueue$1.L$2 = mutex;
                    singleRunner$Holder$tryEnqueue$1.I$0 = i;
                    singleRunner$Holder$tryEnqueue$1.label = 2;
                    if (job4.join(singleRunner$Holder$tryEnqueue$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r1 = r2;
                    holder2 = holder;
                    mutex3 = mutex;
                    holder = holder2;
                    r22 = r1;
                    mutex2 = mutex3;
                    holder.previous = r22;
                    holder.previousPriority = i;
                    job = mutex2;
                    return Boxing.boxBoolean(z);
                }
                r22 = r2;
                mutex2 = mutex;
                holder.previous = r22;
                holder.previousPriority = i;
                job = mutex2;
                return Boxing.boxBoolean(z);
            } finally {
                job.unlock(null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object onFinish(@NotNull Job job, @NotNull Continuation<? super Unit> continuation) {
            SingleRunner$Holder$onFinish$1 singleRunner$Holder$onFinish$1;
            Mutex mutex;
            Holder holder;
            if (continuation instanceof SingleRunner$Holder$onFinish$1) {
                singleRunner$Holder$onFinish$1 = (SingleRunner$Holder$onFinish$1) continuation;
                int i = singleRunner$Holder$onFinish$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    singleRunner$Holder$onFinish$1.label = i - Integer.MIN_VALUE;
                } else {
                    singleRunner$Holder$onFinish$1 = new SingleRunner$Holder$onFinish$1(this, continuation);
                }
            }
            Object obj = singleRunner$Holder$onFinish$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = singleRunner$Holder$onFinish$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mutex;
                singleRunner$Holder$onFinish$1.L$0 = this;
                singleRunner$Holder$onFinish$1.L$1 = job;
                singleRunner$Holder$onFinish$1.L$2 = mutex;
                singleRunner$Holder$onFinish$1.label = 1;
                if (mutex.lock(null, singleRunner$Holder$onFinish$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                holder = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Mutex mutex2 = (Mutex) singleRunner$Holder$onFinish$1.L$2;
                Job job2 = (Job) singleRunner$Holder$onFinish$1.L$1;
                holder = (Holder) singleRunner$Holder$onFinish$1.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex2;
                job = job2;
            }
            try {
                if (job == holder.previous) {
                    holder.previous = null;
                }
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }
}
