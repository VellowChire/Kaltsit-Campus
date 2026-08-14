package com.tmall.campus.p1499ui.base;

import android.os.SystemClock;
import android.view.View;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ThrottleClickListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u0014J\u001c\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\r\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\u00020\u000b*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/ui/base/ThrottleClickListener;", "Landroid/view/View$OnClickListener;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "interval", "", "doubleClickInterval", "(Lkotlinx/coroutines/CoroutineScope;JJ)V", "doubleClickDelayJob", "Lkotlinx/coroutines/Job;", "lastClickId", "", "lastClickTime", "viewClickMap", "Ljava/util/HashMap;", "Lkotlin/Function0;", "", "Lkotlin/collections/HashMap;", "viewDoubleClickMap", "identity", "Landroid/view/View;", "getIdentity", "(Landroid/view/View;)I", AtomString.ATOM_EXT_onClick, "view", "removeOnClickListener", "setOnClickListener", "listener", "setOnDoubleClickListener", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ThrottleClickListener implements View.OnClickListener {

    @NotNull
    public final CoroutineScope coroutineScope;

    @Nullable
    public Job doubleClickDelayJob;
    public final long doubleClickInterval;
    public final long interval;
    public int lastClickId;
    public long lastClickTime;

    @NotNull
    public final HashMap<Integer, Function0<Unit>> viewClickMap;

    @NotNull
    public final HashMap<Integer, Function0<Unit>> viewDoubleClickMap;

    public ThrottleClickListener(@NotNull CoroutineScope coroutineScope, long j, long j2) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.interval = j;
        this.doubleClickInterval = j2;
        this.viewClickMap = new HashMap<>();
        this.viewDoubleClickMap = new HashMap<>();
    }

    public /* synthetic */ ThrottleClickListener(CoroutineScope coroutineScope, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? 500L : j, (i & 4) != 0 ? 250L : j2);
    }

    public final int getIdentity(View view) {
        return System.identityHashCode(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int identity = getIdentity(view);
        Job job = this.doubleClickDelayJob;
        if (job != null) {
            Intrinsics.checkNotNull(job);
            if (job.isActive()) {
                Job job2 = this.doubleClickDelayJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, null, 1, null);
                }
                int i = this.lastClickId;
                if (identity != i) {
                    Function0<Unit> function0 = this.viewClickMap.get(Integer.valueOf(i));
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                Function0<Unit> function02 = this.viewDoubleClickMap.get(Integer.valueOf(i));
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.lastClickTime;
        if (jElapsedRealtime - j > this.interval || jElapsedRealtime - j < 0) {
            this.lastClickTime = jElapsedRealtime;
            this.lastClickId = identity;
            if (this.viewDoubleClickMap.containsKey(Integer.valueOf(identity))) {
                this.doubleClickDelayJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, Dispatchers.getMain(), null, new C228571(identity, null), 2, null);
                return;
            }
            Function0<Unit> function03 = this.viewClickMap.get(Integer.valueOf(identity));
            if (function03 != null) {
                function03.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.base.ThrottleClickListener$onClick$1 */
    /* JADX INFO: compiled from: ThrottleClickListener.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.base.ThrottleClickListener$onClick$1", m86453f = "ThrottleClickListener.kt", m86454i = {}, m86455l = {38}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228571(int i, Continuation<? super C228571> continuation) {
            super(2, continuation);
            this.$id = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ThrottleClickListener.this.new C228571(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = ThrottleClickListener.this.doubleClickInterval;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function0 function0 = (Function0) ThrottleClickListener.this.viewClickMap.get(Boxing.boxInt(this.$id));
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final ThrottleClickListener setOnClickListener(@NotNull View view, @NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.viewClickMap.put(Integer.valueOf(getIdentity(view)), listener);
        return this;
    }

    @Nullable
    public final Function0<Unit> removeOnClickListener(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.viewClickMap.remove(Integer.valueOf(getIdentity(view)));
    }

    @NotNull
    public final ThrottleClickListener setOnDoubleClickListener(@NotNull View view, @NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.viewDoubleClickMap.put(Integer.valueOf(getIdentity(view)), listener);
        return this;
    }
}
