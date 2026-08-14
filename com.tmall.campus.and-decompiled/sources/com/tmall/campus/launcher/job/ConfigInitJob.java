package com.tmall.campus.launcher.job;

import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.launcher.api.InitJobRepository;
import com.tmall.campus.launcher.provider.GrandPromotionConfigProvider;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.bean.ConfigInfo;
import com.tmall.campus.utils.p1502kv.ConfigKVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = WeexContainerFragment.KEY_CONFIG, priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/ConfigInitJob;", "Ljava/lang/Runnable;", "()V", "lastRequestTime", "", "getConfig", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ConfigInitJob implements Runnable {
    public long lastRequestTime;

    /* JADX INFO: renamed from: com.tmall.campus.launcher.job.ConfigInitJob$getConfig$1 */
    /* JADX INFO: compiled from: ConfigInitJob.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.job.ConfigInitJob", m86453f = "ConfigInitJob.kt", m86454i = {}, m86455l = {45}, m86456m = "getConfig", m86457n = {}, m86458s = {})
    public static final class C223481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223481(Continuation<? super C223481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigInitJob.this.getConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.launcher.job.ConfigInitJob$run$1 */
    /* JADX INFO: compiled from: ConfigInitJob.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.job.ConfigInitJob$run$1", m86453f = "ConfigInitJob.kt", m86454i = {}, m86455l = {25}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223491(Continuation<? super C223491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ConfigInitJob.this.new C223491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConfigInitJob configInitJob = ConfigInitJob.this;
                this.label = 1;
                if (configInitJob.getConfig(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GrandPromotionConfigProvider.INSTANCE.getGrandPromotionConfig();
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C223491(null), 3, null);
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(new AppLifecycle.LifecycleCallback() { // from class: com.tmall.campus.launcher.job.ConfigInitJob.run.2
            @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
            public void onBackground() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ConfigInitJob$run$2$onBackground$1(ConfigInitJob.this, null), 3, null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getConfig(@NotNull Continuation<? super Unit> continuation) {
        C223481 c223481;
        Boolean enableGrayMode;
        Boolean enablePhotoSolving;
        if (continuation instanceof C223481) {
            c223481 = (C223481) continuation;
            int i = c223481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223481.label = i - Integer.MIN_VALUE;
            } else {
                c223481 = new C223481(continuation);
            }
        }
        Object config = c223481.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223481.label;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(config);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastRequestTime < 10000) {
                return Unit.INSTANCE;
            }
            this.lastRequestTime = jCurrentTimeMillis;
            InitJobRepository initJobRepository = InitJobRepository.INSTANCE;
            c223481.label = 1;
            config = initJobRepository.getConfig(c223481);
            if (config == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(config);
        }
        BaseResponse baseResponse = (BaseResponse) config;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            ConfigInfo configInfo = (ConfigInfo) baseResponse.getData();
            ConfigKVPreferences configKVPreferences = ConfigKVPreferences.INSTANCE;
            if (configInfo != null && (enablePhotoSolving = configInfo.getEnablePhotoSolving()) != null) {
                zBooleanValue = enablePhotoSolving.booleanValue();
            }
            configKVPreferences.putBoolean("enablePhotoSolving", zBooleanValue);
            configKVPreferences.putBoolean("enableGrayMode", (configInfo == null || (enableGrayMode = configInfo.getEnableGrayMode()) == null) ? false : enableGrayMode.booleanValue());
        }
        return Unit.INSTANCE;
    }
}
