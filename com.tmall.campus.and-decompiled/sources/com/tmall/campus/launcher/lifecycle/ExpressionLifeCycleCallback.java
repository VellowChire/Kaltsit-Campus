package com.tmall.campus.launcher.lifecycle;

import com.anythink.core.common.p120g.C4598c;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.launcher.job.ExpressionInitJob;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionLifeCycleCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/launcher/lifecycle/ExpressionLifeCycleCallback;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "()V", "onForeground", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExpressionLifeCycleCallback extends AppLifecycle.LifecycleCallback {

    @NotNull
    public static final ExpressionLifeCycleCallback INSTANCE = new ExpressionLifeCycleCallback();

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        if (AppLifecycle.INSTANCE.backgroundInterval() > ConfigUtils.readLongConfig("expression_check_interval", C4598c.f12292a)) {
            CoroutineExtensionsKt.appLaunch$default(null, null, new C223521(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.launcher.lifecycle.ExpressionLifeCycleCallback$onForeground$1 */
    /* JADX INFO: compiled from: ExpressionLifeCycleCallback.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.lifecycle.ExpressionLifeCycleCallback$onForeground$1", m86453f = "ExpressionLifeCycleCallback.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223521(Continuation<? super C223521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223521(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new ExpressionInitJob().run();
            return Unit.INSTANCE;
        }
    }
}
