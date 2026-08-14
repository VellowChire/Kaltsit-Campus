package com.tmall.campus.p1481ad.lifecycle;

import android.os.SystemClock;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.manager.AdManager;
import com.tmall.campus.utils.AppLifecycle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusAdLifecycleCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ad/lifecycle/CampusAdLifecycleCallback;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "()V", "interval", "", "lastLoadTime", "", "onBackground", "", "onForeground", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusAdLifecycleCallback extends AppLifecycle.LifecycleCallback {
    public final int interval = ConfigUtils.readIntConfig("advertisement_load_interval", 60000);
    public long lastLoadTime;

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onBackground() {
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.lastLoadTime >= this.interval) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C210891(jUptimeMillis, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.lifecycle.CampusAdLifecycleCallback$onForeground$1 */
    /* JADX INFO: compiled from: CampusAdLifecycleCallback.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.lifecycle.CampusAdLifecycleCallback$onForeground$1", m86453f = "CampusAdLifecycleCallback.kt", m86454i = {}, m86455l = {29, 30}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $currentTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C210891(long j, Continuation<? super C210891> continuation) {
            super(2, continuation);
            this.$currentTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CampusAdLifecycleCallback.this.new C210891(this.$currentTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger.d$default(Logger.INSTANCE, "CampusAdLifecycleCallback", "onBackground", null, 4, null);
                AdManager adManager = AdManager.INSTANCE;
                this.label = 1;
                if (adManager.getAdResourceData(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CampusAdLifecycleCallback.this.lastLoadTime = this.$currentTime;
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AdConfigManager adConfigManager = AdConfigManager.INSTANCE;
            this.label = 2;
            if (adConfigManager.getAdConfigData(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            CampusAdLifecycleCallback.this.lastLoadTime = this.$currentTime;
            return Unit.INSTANCE;
        }
    }
}
