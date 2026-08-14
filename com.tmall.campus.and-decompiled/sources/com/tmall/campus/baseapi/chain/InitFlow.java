package com.tmall.campus.baseapi.chain;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/baseapi/chain/InitFlow;", "", "()V", "flowList", "Ljava/util/Vector;", "Lcom/tmall/campus/baseapi/chain/InitTask;", "isDestroy", "", "addTask", "", "task", "index", "", "destroy", "start", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class InitFlow {

    @NotNull
    public static final InitFlow INSTANCE = new InitFlow();

    @NotNull
    public static final Vector<InitTask> flowList = new Vector<>();
    public static volatile boolean isDestroy;

    /* JADX INFO: renamed from: com.tmall.campus.baseapi.chain.InitFlow$start$2 */
    /* JADX INFO: compiled from: InitFlow.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseapi.chain.InitFlow$start$2", m86453f = "InitFlow.kt", m86454i = {0}, m86455l = {28}, m86456m = "invokeSuspend", m86457n = {AtomString.ATOM_EXT_iterator}, m86458s = {"L$0"})
    public static final class C214272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214272(Context context, Continuation<? super C214272> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InitFlow.this.new C214272(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0056 -> B:22:0x0059). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InitFlow.isDestroy = false;
                ArrayList arrayList = new ArrayList();
                synchronized (InitFlow.this) {
                    arrayList.addAll(InitFlow.flowList);
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (it.hasNext()) {
                    if (InitFlow.isDestroy) {
                        return Unit.INSTANCE;
                    }
                    InitTask initTask = (InitTask) it.next();
                    Context context = this.$context;
                    this.L$0 = it;
                    this.label = 1;
                    obj = initTask.process(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                    if (it.hasNext()) {
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Nullable
    public final Object start(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C214272(context, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final synchronized void addTask(int index, @NotNull InitTask task) {
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Vector<InitTask> vector = flowList;
            if (vector.size() >= index) {
                vector.add(index, task);
            } else {
                vector.add(task);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void addTask(@NotNull InitTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flowList.add(task);
    }

    public final synchronized void destroy() {
        isDestroy = true;
        flowList.clear();
    }
}
