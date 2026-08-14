package com.tmall.campus.home.popup;

import android.app.Dialog;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.anythink.interstitial.api.ATInterstitial;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.baseapi.chain.InitTask;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.imageloader.ImageLoader;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt;
import com.tmall.campus.p1481ad.takuad.insertad.TakuInsertAdManager;
import com.tmall.campus.p1481ad.ubixad.insertad.InsertAdHandler;
import com.tmall.campus.p1499ui.enums.TabSorted;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomePopupManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b3\u0010\u0011J\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0011J!\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\"\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010'R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100¨\u00064"}, m86443d2 = {"Lcom/tmall/campus/home/popup/HomePopupManager;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "Lcom/tmall/campus/baseapi/chain/InitTask;", "Lcom/tmall/campus/configcenter/IConfigListener;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "bind", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/fragment/app/FragmentManager;)Lcom/tmall/campus/home/popup/HomePopupManager;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "process", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onForeground", "()V", "tryPopupNow", "()Z", DXBindingXConstant.RESET, "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "showInsertAdCache", "loadServicePopupInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFirstProcessed", "Lcom/tmall/campus/home/popup/PopupInfo;", "popupInfo", "showPopupDialog", "(Lcom/tmall/campus/home/popup/PopupInfo;)Z", "showProgramInsertAd", "pendingPopupInfo", "Lcom/tmall/campus/home/popup/PopupInfo;", "Ljava/lang/ref/WeakReference;", "hostActivity", "Ljava/lang/ref/WeakReference;", "Lcom/tmall/campus/home/popup/PopupDialog;", "popupDialog", "manager", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isProcessed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoadService", "homePopupEnable", "Z", "isFirstProcessed", "showAdSuccess", "<init>", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHomePopupManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomePopupManager.kt\ncom/tmall/campus/home/popup/HomePopupManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
public final class HomePopupManager extends AppLifecycle.LifecycleCallback implements InitTask, IConfigListener {

    @NotNull
    public static final HomePopupManager INSTANCE;
    public static volatile boolean homePopupEnable;

    @Nullable
    public static WeakReference<AppCompatActivity> hostActivity;
    public static volatile boolean isFirstProcessed;

    @NotNull
    public static AtomicBoolean isLoadService;

    @NotNull
    public static AtomicBoolean isProcessed;

    @Nullable
    public static WeakReference<FragmentManager> manager;

    @Nullable
    public static volatile PopupInfo pendingPopupInfo;

    @Nullable
    public static WeakReference<PopupDialog> popupDialog;
    public static volatile boolean showAdSuccess;

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$handleFirstProcessed$1 */
    /* JADX INFO: compiled from: HomePopupManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager", m86453f = "HomePopupManager.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID}, m86456m = "handleFirstProcessed", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C223161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223161(Continuation<? super C223161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomePopupManager.this.handleFirstProcessed(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$process$1 */
    /* JADX INFO: compiled from: HomePopupManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager", m86453f = "HomePopupManager.kt", m86454i = {2}, m86455l = {69, 73, 77}, m86456m = "process", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C223191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223191(Continuation<? super C223191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomePopupManager.this.process(null, this);
        }
    }

    static {
        HomePopupManager homePopupManager = new HomePopupManager();
        INSTANCE = homePopupManager;
        isProcessed = new AtomicBoolean(false);
        isLoadService = new AtomicBoolean(false);
        homePopupEnable = ConfigUtils.readBoolConfig("enable_home_popup", false);
        Configuration.INSTANCE.observe("enable_home_popup", homePopupManager);
    }

    @NotNull
    public final HomePopupManager bind(@NotNull AppCompatActivity activity, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        hostActivity = new WeakReference<>(activity);
        manager = new WeakReference<>(fragmentManager);
        Logger.d$default(Logger.INSTANCE, "HomePopupManager", "bind activity", null, 4, null);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.baseapi.chain.InitTask
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object process(@NotNull Context context, @NotNull Continuation<? super Boolean> continuation) {
        C223191 c223191;
        HomePopupManager homePopupManager;
        if (continuation instanceof C223191) {
            c223191 = (C223191) continuation;
            int i = c223191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223191.label = i - Integer.MIN_VALUE;
            } else {
                c223191 = new C223191(continuation);
            }
        }
        Object obj = c223191.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223191.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(false);
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(false);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            homePopupManager = (HomePopupManager) c223191.L$0;
            ResultKt.throwOnFailure(obj);
            AppLifecycle.INSTANCE.registerAppLifecycleCallback(homePopupManager);
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(obj);
        if (!homePopupEnable) {
            Logger.d$default(Logger.INSTANCE, "HomePopupManager", "home popup disable!", null, 4, null);
            c223191.label = 1;
            if (handleFirstProcessed(c223191) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(false);
        }
        if (!isProcessed.compareAndSet(false, true)) {
            c223191.label = 2;
            if (handleFirstProcessed(c223191) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(false);
        }
        Logger.d$default(Logger.INSTANCE, "HomePopupManager", "start process", null, 4, null);
        c223191.L$0 = this;
        c223191.label = 3;
        if (loadServicePopupInfo(c223191) == coroutine_suspended) {
            return coroutine_suspended;
        }
        homePopupManager = this;
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(homePopupManager);
        return Boxing.boxBoolean(false);
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        WeakReference<AppCompatActivity> weakReference;
        AppCompatActivity appCompatActivity;
        super.onForeground();
        if (!homePopupEnable || (weakReference = hostActivity) == null || (appCompatActivity = weakReference.get()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getIO(), (CoroutineStart) null, (Function2) new C223181(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$onForeground$1 */
    /* JADX INFO: compiled from: HomePopupManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager$onForeground$1", m86453f = "HomePopupManager.kt", m86454i = {}, m86455l = {87}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223181(Continuation<? super C223181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HomePopupManager homePopupManager = HomePopupManager.INSTANCE;
                this.label = 1;
                if (homePopupManager.loadServicePopupInfo(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object loadServicePopupInfo(Continuation<? super Unit> continuation) {
        if (!isLoadService.compareAndSet(false, true)) {
            Logger.d$default(Logger.INSTANCE, "HomePopupManager", "service popup info is loading, skip", null, 4, null);
            Object objHandleFirstProcessed = handleFirstProcessed(continuation);
            return objHandleFirstProcessed == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFirstProcessed : Unit.INSTANCE;
        }
        Logger.d$default(Logger.INSTANCE, "HomePopupManager", "start load service popup info", null, 4, null);
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C223172(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$loadServicePopupInfo$2 */
    /* JADX INFO: compiled from: HomePopupManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager$loadServicePopupInfo$2", m86453f = "HomePopupManager.kt", m86454i = {0, 2}, m86455l = {109, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, 114, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA}, m86456m = "invokeSuspend", m86457n = {"isShowInsertAd", "isShowInsertAd"}, m86458s = {"L$0", "L$0"})
    public static final class C223172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C223172(Continuation<? super C223172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00c1 A[Catch: all -> 0x002d, Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:9:0x0028, B:17:0x0040, B:35:0x00b9, B:37:0x00c1, B:46:0x0106, B:20:0x004d, B:22:0x006d, B:24:0x0073, B:26:0x007b, B:28:0x0099, B:30:0x009f, B:32:0x00a5, B:49:0x011b), top: B:71:0x000b, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0106 A[Catch: all -> 0x002d, Exception -> 0x0030, TRY_ENTER, TryCatch #0 {Exception -> 0x0030, blocks: (B:9:0x0028, B:17:0x0040, B:35:0x00b9, B:37:0x00c1, B:46:0x0106, B:20:0x004d, B:22:0x006d, B:24:0x0073, B:26:0x007b, B:28:0x0099, B:30:0x009f, B:32:0x00a5, B:49:0x011b), top: B:71:0x000b, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlin.jvm.internal.Ref$BooleanRef] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Throwable th;
            Ref.BooleanRef booleanRef;
            String img;
            APIResponse<PopupInfo> aPIResponseExecute;
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                    HomePopupManager.isLoadService.compareAndSet(true, false);
                    Logger.e$default(Logger.INSTANCE, "HomePopupManager", "finally:" + r1.element, null, 4, null);
                    if (r1.element) {
                        HomePopupManager homePopupManager = HomePopupManager.INSTANCE;
                        this.L$0 = null;
                        this.label = 5;
                        if (homePopupManager.showProgramInsertAd(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } catch (Throwable th2) {
                HomePopupManager.isLoadService.compareAndSet(true, false);
                Logger.e$default(Logger.INSTANCE, "HomePopupManager", "finally:" + r1.element, null, 4, null);
                if (!r1.element) {
                    throw th2;
                }
                HomePopupManager homePopupManager2 = HomePopupManager.INSTANCE;
                this.L$0 = th2;
                this.label = 6;
                if (homePopupManager2.showProgramInsertAd(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th2;
            }
            switch (r1) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    booleanRef = new Ref.BooleanRef();
                    APICall<PopupInfo> mainPopupInfo = ((MainPagePopupService) APICenter.get().create(MainPagePopupService.class)).getMainPopupInfo(Boxing.boxBoolean(false), Boxing.boxBoolean(AppInfo.INSTANCE.isMainPopupIgnoreRead()));
                    PopupInfo popupInfoBody = (mainPopupInfo == null || (aPIResponseExecute = mainPopupInfo.execute()) == null) ? null : aPIResponseExecute.body();
                    Logger logger = Logger.INSTANCE;
                    Logger.d$default(logger, "HomePopupManager", "load service popup info: " + popupInfoBody, null, 4, null);
                    if (popupInfoBody == null || (img = popupInfoBody.getImg()) == null || img.length() <= 0) {
                        Logger.e$default(logger, "HomePopupManager", "pendingPopupInfo null", null, 4, null);
                        booleanRef.element = true;
                        HomePopupManager.isLoadService.compareAndSet(true, false);
                        Logger.e$default(Logger.INSTANCE, "HomePopupManager", "finally:" + booleanRef.element, null, 4, null);
                        if (booleanRef.element) {
                            HomePopupManager homePopupManager3 = HomePopupManager.INSTANCE;
                            this.L$0 = null;
                            this.label = 4;
                            if (homePopupManager3.showProgramInsertAd(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    HomePopupManager.pendingPopupInfo = popupInfoBody;
                    String img2 = popupInfoBody.getImg();
                    ImageLoader imageLoader = ImageLoader.INSTANCE;
                    this.L$0 = booleanRef;
                    this.label = 1;
                    obj = imageLoader.preload(img2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(booleanRef, null);
                        this.L$0 = booleanRef;
                        this.label = 3;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        HomePopupManager.isLoadService.compareAndSet(true, false);
                        Logger.e$default(Logger.INSTANCE, "HomePopupManager", "finally:" + booleanRef.element, null, 4, null);
                        if (booleanRef.element) {
                        }
                        return Unit.INSTANCE;
                    }
                    Logger logger2 = Logger.INSTANCE;
                    Logger.d$default(logger2, "HomePopupManager", "preload img failed", null, 4, null);
                    Unit unit2 = Unit.INSTANCE;
                    HomePopupManager.isLoadService.compareAndSet(true, false);
                    Logger.e$default(logger2, "HomePopupManager", "finally:" + booleanRef.element, null, 4, null);
                    if (!booleanRef.element) {
                        return unit2;
                    }
                    HomePopupManager homePopupManager4 = HomePopupManager.INSTANCE;
                    this.L$0 = unit2;
                    this.label = 2;
                    if (homePopupManager4.showProgramInsertAd(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unit = unit2;
                    return unit;
                case 1:
                    booleanRef = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    break;
                case 2:
                    unit = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit;
                case 3:
                    booleanRef = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    HomePopupManager.isLoadService.compareAndSet(true, false);
                    Logger.e$default(Logger.INSTANCE, "HomePopupManager", "finally:" + booleanRef.element, null, 4, null);
                    if (booleanRef.element) {
                    }
                    return Unit.INSTANCE;
                case 4:
                case 5:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 6:
                    th = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$loadServicePopupInfo$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HomePopupManager.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager$loadServicePopupInfo$2$1", m86453f = "HomePopupManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.BooleanRef $isShowInsertAd;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$isShowInsertAd = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$isShowInsertAd, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!HomePopupManager.INSTANCE.tryPopupNow()) {
                    Logger.e$default(Logger.INSTANCE, "HomePopupManager", "tryPopupNow:false", null, 4, null);
                    this.$isShowInsertAd.element = true;
                } else {
                    Logger.e$default(Logger.INSTANCE, "HomePopupManager", "tryPopupNow:true", null, 4, null);
                    HomePopupManager.isFirstProcessed = true;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleFirstProcessed(Continuation<? super Unit> continuation) {
        C223161 c223161;
        if (continuation instanceof C223161) {
            c223161 = (C223161) continuation;
            int i = c223161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223161.label = i - Integer.MIN_VALUE;
            } else {
                c223161 = new C223161(continuation);
            }
        }
        Object obj = c223161.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223161.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Logger.e$default(Logger.INSTANCE, "HomePopupManager", "handleFirstProcessed:" + isFirstProcessed, null, 4, null);
            if (!isFirstProcessed) {
                c223161.L$0 = this;
                c223161.label = 1;
                if (showProgramInsertAd(c223161) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        isFirstProcessed = true;
        return Unit.INSTANCE;
    }

    public final boolean showPopupDialog(PopupInfo popupInfo) {
        AppCompatActivity appCompatActivity;
        PopupDialog popupDialog2;
        PopupDialog popupDialog3;
        Dialog dialog;
        String img = popupInfo.getImg();
        if (img != null && img.length() != 0) {
            WeakReference<PopupDialog> weakReference = popupDialog;
            if (weakReference != null && (popupDialog3 = weakReference.get()) != null && (dialog = popupDialog3.getDialog()) != null && dialog.isShowing()) {
                Logger.d$default(Logger.INSTANCE, "HomePopupManager", "popup dialog is showing, skip", null, 4, null);
                return false;
            }
            Logger.d$default(Logger.INSTANCE, "HomePopupManager", "show popup dialog", null, 4, null);
            WeakReference<PopupDialog> weakReference2 = popupDialog;
            if (weakReference2 != null && (popupDialog2 = weakReference2.get()) != null) {
                popupDialog2.dismiss();
            }
            PopupDialog popupDialogCreate = PopupDialog.INSTANCE.create(popupInfo);
            popupDialog = new WeakReference<>(popupDialogCreate);
            WeakReference<AppCompatActivity> weakReference3 = hostActivity;
            FragmentManager supportFragmentManager = (weakReference3 == null || (appCompatActivity = weakReference3.get()) == null) ? null : appCompatActivity.getSupportFragmentManager();
            if (supportFragmentManager != null) {
                String jSONString = JSON.toJSONString(popupInfo);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                ViewExtensionsKt.reportMiaoZhenExposure(3306, jSONString, popupInfo.getMiaozhenActivityId(), popupInfo.getMiaozhenSpid(), popupInfo.getMiaozhenStatistics());
                popupDialogCreate.show(supportFragmentManager, "HomePopupManager");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean tryPopupNow() {
        AppCompatActivity appCompatActivity;
        WeakReference<AppCompatActivity> weakReference = hostActivity;
        if (weakReference != null && (appCompatActivity = weakReference.get()) != 0) {
            if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
                Logger.d$default(Logger.INSTANCE, "HomePopupManager", "host activity is finished", null, 4, null);
            } else {
                IPopupSwitcher iPopupSwitcher = appCompatActivity instanceof IPopupSwitcher ? (IPopupSwitcher) appCompatActivity : null;
                if (iPopupSwitcher == null || !iPopupSwitcher.isPopupEnable()) {
                    Logger.d$default(Logger.INSTANCE, "HomePopupManager", "can not popup", null, 4, null);
                    return false;
                }
                PopupInfo popupInfo = pendingPopupInfo;
                if (popupInfo == null) {
                    return false;
                }
                boolean zShowPopupDialog = INSTANCE.showPopupDialog(popupInfo);
                pendingPopupInfo = null;
                return zShowPopupDialog;
            }
        }
        return false;
    }

    public final void reset() {
        isProcessed.compareAndSet(true, false);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "enable_home_popup")) {
            homePopupEnable = (value == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(value)) == null) ? false : booleanStrictOrNull.booleanValue();
            KVPreferences.INSTANCE.put("enable_home_popup", Boolean.valueOf(homePopupEnable));
            Logger.d$default(Logger.INSTANCE, "HomePopupManager", "onConfigChanged: " + value, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.HomePopupManager$showProgramInsertAd$2 */
    /* JADX INFO: compiled from: HomePopupManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.popup.HomePopupManager$showProgramInsertAd$2", m86453f = "HomePopupManager.kt", m86454i = {0}, m86455l = {204, 208}, m86456m = "invokeSuspend", m86457n = {AtomString.ATOM_EXT_context}, m86458s = {"L$0"})
    public static final class C223202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C223202(Continuation<? super C223202> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223202(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            WeakReference weakReference;
            AppCompatActivity appCompatActivity;
            MainCoroutineDispatcher main;
            HomePopupManager$showProgramInsertAd$2$1$2 homePopupManager$showProgramInsertAd$2$1$2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!AppInfo.INSTANCE.isFirstLaunch() && !InsertAdHandler.INSTANCE.getHomeShowState()) {
                    String adid$default = CampusAd.getAdid$default(null, AdConfigNode.HOMEINSERT.getProgramNode(), null, null, 13, null);
                    if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default) && (weakReference = HomePopupManager.hostActivity) != null && (appCompatActivity = (AppCompatActivity) weakReference.get()) != null) {
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        HomePopupManager$showProgramInsertAd$2$1$1 homePopupManager$showProgramInsertAd$2$1$1 = new HomePopupManager$showProgramInsertAd$2$1$1(appCompatActivity, null);
                        this.L$0 = appCompatActivity;
                        this.label = 1;
                        if (BuildersKt.withContext(io2, homePopupManager$showProgramInsertAd$2$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        main = Dispatchers.getMain();
                        homePopupManager$showProgramInsertAd$2$1$2 = new HomePopupManager$showProgramInsertAd$2$1$2(appCompatActivity, null);
                        this.L$0 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(main, homePopupManager$showProgramInsertAd$2$1$2, this) == coroutine_suspended) {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                appCompatActivity = (AppCompatActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                main = Dispatchers.getMain();
                homePopupManager$showProgramInsertAd$2$1$2 = new HomePopupManager$showProgramInsertAd$2$1$2(appCompatActivity, null);
                this.L$0 = null;
                this.label = 2;
                if (BuildersKt.withContext(main, homePopupManager$showProgramInsertAd$2$1$2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object showProgramInsertAd(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C223202(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void showInsertAdCache() {
        AppCompatActivity appCompatActivity;
        if (showAdSuccess || InsertAdHandler.INSTANCE.getCurrentItem() != TabSorted.HOME.getSorted()) {
            return;
        }
        TakuInsertAdManager takuInsertAdManager = TakuInsertAdManager.INSTANCE;
        ConcurrentHashMap<String, ATInterstitial> insertAdCache = takuInsertAdManager.getInsertAdCache();
        AdConfigNode adConfigNode = AdConfigNode.HOMEINSERT;
        if (insertAdCache.containsKey(adConfigNode.getProgramNode())) {
            WeakReference<AppCompatActivity> weakReference = hostActivity;
            if (weakReference != null && (appCompatActivity = weakReference.get()) != null) {
                takuInsertAdManager.showInsertAdCache(adConfigNode.getProgramNode(), appCompatActivity);
            }
            showAdSuccess = true;
        }
    }
}
