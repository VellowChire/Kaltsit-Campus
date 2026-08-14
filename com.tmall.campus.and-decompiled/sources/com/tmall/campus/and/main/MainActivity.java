package com.tmall.campus.and.main;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.and.R;
import com.tmall.campus.and.init.ClipBoardTask;
import com.tmall.campus.and.init.MainPageInitTask;
import com.tmall.campus.and.main.bean.MainTabUpdateEvent;
import com.tmall.campus.and.main.lifecycle.MainTabLifecycleCallback;
import com.tmall.campus.and.main.manager.MainTabManager;
import com.tmall.campus.and.main.manager.ShortcutManagerHelper;
import com.tmall.campus.and.main.manager.TabBadgeManager;
import com.tmall.campus.and.main.mapper.MainTabMapper;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.settings.AITopicsProvider;
import com.tmall.campus.baseapi.chain.InitFlow;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusUpdateType;
import com.tmall.campus.community.PostDetailHandler;
import com.tmall.campus.community.community.bean.CommunityTabSelectEvent;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.flower.FlowerViewModel;
import com.tmall.campus.home.bean.MainTabInfo;
import com.tmall.campus.home.bean.MainTabResource;
import com.tmall.campus.home.main.HomeModuleEvent;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.home.main.bean.ScrollEvent;
import com.tmall.campus.home.popup.HomePopupManager;
import com.tmall.campus.home.popup.IPopupSwitcher;
import com.tmall.campus.launcher.track.LaunchTracker;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.util.ColorFilterUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.DoubleClickExitUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import com.tmall.campus.utils.p1502kv.ConfigKVPreferences;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.unionpay.tsmservice.mini.data.Constant;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/main/page")
@Metadata(m86442d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u0001_B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u0018\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u0010\u0010+\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0014H\u0002J\b\u0010,\u001a\u00020\u0014H\u0016J\n\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020&H\u0002J\b\u00100\u001a\u00020&H\u0002J\b\u00101\u001a\u00020&H\u0016J\b\u00102\u001a\u00020\rH\u0014J\b\u00103\u001a\u00020\rH\u0016J\b\u00104\u001a\u00020\rH\u0014J\b\u00105\u001a\u00020\rH\u0016J\u0016\u00106\u001a\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020&09H\u0002J\"\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010*H\u0014J\b\u0010>\u001a\u00020&H\u0016J\u0010\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020AH\u0016J\u0012\u0010B\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\b\u0010E\u001a\u00020&H\u0014J\u0012\u0010F\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010G\u001a\u00020&H\u0014J\u0010\u0010H\u001a\u00020&2\u0006\u0010C\u001a\u00020DH\u0014J\b\u0010I\u001a\u00020&H\u0014J\u0010\u0010J\u001a\u00020&2\u0006\u0010K\u001a\u00020DH\u0014J\u0010\u0010L\u001a\u00020&2\u0006\u0010M\u001a\u00020\rH\u0016J\b\u0010N\u001a\u00020&H\u0002J\b\u0010O\u001a\u00020&H\u0002J\b\u0010P\u001a\u00020&H\u0002J\b\u0010Q\u001a\u00020&H\u0002J\b\u0010R\u001a\u00020&H\u0002J\b\u0010S\u001a\u00020&H\u0002J\b\u0010T\u001a\u00020&H\u0002J\u0012\u0010U\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u0010V\u001a\u00020\rH\u0016J\b\u0010W\u001a\u00020&H\u0002J\b\u0010X\u001a\u000207H\u0002J\b\u0010Y\u001a\u00020&H\u0016J\u0018\u0010Z\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u00010[H\u0082@¢\u0006\u0002\u0010\\J\u0012\u0010]\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u00010^H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b\"\u0010#¨\u0006`"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "Lcom/tmall/campus/home/popup/IPopupSwitcher;", "()V", "flowerViewModel", "Lcom/tmall/campus/flower/FlowerViewModel;", "getFlowerViewModel", "()Lcom/tmall/campus/flower/FlowerViewModel;", "flowerViewModel$delegate", "Lkotlin/Lazy;", "fragmentAdapter", "Lcom/tmall/campus/and/main/FragmentAdapter;", "initFlowProcessed", "", "mainViewModel", "Lcom/tmall/campus/and/main/MainActivityViewModel;", "getMainViewModel", "()Lcom/tmall/campus/and/main/MainActivityViewModel;", "mainViewModel$delegate", "savedIndex", "", "tabList", "", "Lcom/tmall/campus/and/main/MainTab;", "getTabList", "()[Lcom/tmall/campus/and/main/MainTab;", "tabList$delegate", "tlMain", "Lcom/tmall/campus/and/main/MainTabLayout;", "getTlMain", "()Lcom/tmall/campus/and/main/MainTabLayout;", "tlMain$delegate", "vpMain", "Landroidx/viewpager2/widget/ViewPager2;", "getVpMain", "()Landroidx/viewpager2/widget/ViewPager2;", "vpMain$delegate", "changeStatusBarColor", "", "index", "dispatchBrowseTask", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "dispatchTargetModule", "getLayoutId", "getTrackPageName", "", "grayOutPage", "initMaintab", "initView", "isDispatchWindowFocusChangeEvent", "isPopupEnable", "isStartExpoTrack", "isUTPageTrackEnabled", "login", "Lkotlinx/coroutines/Job;", "continuation", "Lkotlin/Function0;", "onActivityResult", "requestCode", Constant.KEY_RESULT_CODE, "data", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "onNewIntent", MessageID.onPause, "onRestoreInstanceState", "onResume", "onSaveInstanceState", "outState", "onWindowFocusChanged", "hasFocus", "registerMainTabConfigure", "registerMainTabLifecycleCallback", "registerMainTabUpdateEvent", "registerTabBadgeChange", "registerTabRouter", "registerUserEvent", "restoreLocalMainTab", "selectTargetTab", "shouldSkipTaskRegistration", "showLocalTab", "startInitFlow", "startWork", "updateMainTabCache", "Lcom/tmall/campus/home/bean/MainTabResource;", "(Lcom/tmall/campus/home/bean/MainTabResource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMainTabView", "Lcom/tmall/campus/home/bean/MainTabInfo;", "Companion", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/tmall/campus/and/main/MainActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,471:1\n1#2:472\n1855#3,2:473\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/tmall/campus/and/main/MainActivity\n*L\n455#1:473,2\n*E\n"})
public final class MainActivity extends BaseScreenshotActivity implements IPopupSwitcher {
    public FragmentAdapter fragmentAdapter;
    public boolean initFlowProcessed;
    public int savedIndex;

    /* JADX INFO: renamed from: tlMain$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tlMain = LazyKt__LazyJVMKt.lazy(new Function0<MainTabLayout>() { // from class: com.tmall.campus.and.main.MainActivity$tlMain$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MainTabLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R.id.tl_main);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (MainTabLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: vpMain$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy vpMain = LazyKt__LazyJVMKt.lazy(new Function0<ViewPager2>() { // from class: com.tmall.campus.and.main.MainActivity$vpMain$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ViewPager2 invoke() {
            View viewFindViewById = this.this$0.findViewById(R.id.vp_main);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ViewPager2) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tabList$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tabList = LazyKt__LazyJVMKt.lazy(new Function0<MainTab[]>() { // from class: com.tmall.campus.and.main.MainActivity$tabList$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MainTab[] invoke() {
            return MainTabLayout.INSTANCE.rearrangeTabList(MainTab.values());
        }
    });

    /* JADX INFO: renamed from: flowerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flowerViewModel = LazyKt__LazyJVMKt.lazy(new Function0<FlowerViewModel>() { // from class: com.tmall.campus.and.main.MainActivity$flowerViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FlowerViewModel invoke() {
            return FlowerViewModel.INSTANCE.get(this.this$0);
        }
    });

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mainViewModel = LazyKt__LazyJVMKt.lazy(new Function0<MainActivityViewModel>() { // from class: com.tmall.campus.and.main.MainActivity$mainViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MainActivityViewModel invoke() {
            return (MainActivityViewModel) new ViewModelProvider(this.this$0).get(MainActivityViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$updateMainTabCache$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity", m86453f = "MainActivity.kt", m86454i = {0, 0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY}, m86456m = "updateMainTabCache", m86457n = {"this", "data", AdvanceSetting.NETWORK_TYPE, "urlList"}, m86458s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C212701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C212701(Continuation<? super C212701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainActivity.this.updateMainTabCache(null, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isDispatchWindowFocusChangeEvent() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isStartExpoTrack() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isUTPageTrackEnabled() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean shouldSkipTaskRegistration() {
        return true;
    }

    public final MainTabLayout getTlMain() {
        return (MainTabLayout) this.tlMain.getValue();
    }

    public final ViewPager2 getVpMain() {
        return (ViewPager2) this.vpMain.getValue();
    }

    public final MainTab[] getTabList() {
        return (MainTab[]) this.tabList.getValue();
    }

    public final FlowerViewModel getFlowerViewModel() {
        return (FlowerViewModel) this.flowerViewModel.getValue();
    }

    public final MainActivityViewModel getMainViewModel() {
        return (MainActivityViewModel) this.mainViewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R.layout.activity_main;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        grayOutPage();
        InitFlow initFlow = InitFlow.INSTANCE;
        initFlow.addTask(0, MainPageInitTask.INSTANCE);
        HomePopupManager homePopupManager = HomePopupManager.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        initFlow.addTask(homePopupManager.bind(this, supportFragmentManager));
        ShortcutManagerHelper.INSTANCE.createDynamicShortcuts(this);
    }

    public final void grayOutPage() {
        if (ConfigKVPreferences.INSTANCE.getBoolean("enableGrayMode", false)) {
            ViewGroup rootView = getRootView();
            if (rootView != null) {
                ColorFilterUtils.INSTANCE.colorFilterView(rootView, 0.0f);
                return;
            }
            return;
        }
        ViewGroup rootView2 = getRootView();
        if (rootView2 != null) {
            ColorFilterUtils.INSTANCE.colorFilterView(rootView2, 1.0f);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        int intConfig;
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, false);
        boolean boolConfig = ConfigUtils.readBoolConfig("enable_main_page_lazy", true);
        if (boolConfig) {
            intConfig = ConfigUtils.readIntConfig("offscreen_page_limit_lazy", 2);
        } else {
            intConfig = ConfigUtils.readIntConfig("offscreen_page_limit", 2);
        }
        try {
            ViewPager2 vpMain = getVpMain();
            if (intConfig == -1) {
                intConfig = -1;
            }
            vpMain.setOffscreenPageLimit(intConfig);
        } catch (Exception unused) {
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new FragmentAdapter(supportFragmentManager, lifecycle, getTabList(), boolConfig);
        ViewPager2 vpMain2 = getVpMain();
        FragmentAdapter fragmentAdapter = this.fragmentAdapter;
        if (fragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            fragmentAdapter = null;
        }
        vpMain2.setAdapter(fragmentAdapter);
        getVpMain().setUserInputEnabled(false);
        initMaintab();
        registerUserEvent();
        registerTabRouter();
        registerMainTabUpdateEvent();
        selectTargetTab(getIntent());
        AITopicsProvider.INSTANCE.registerCampusChange(this);
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(ScrollEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Exception {
                MainActivity.initView$lambda$2(this.f$0, (ScrollEvent) obj);
            }
        }, 6, null);
        registerMainTabConfigure();
    }

    public static final void initView$lambda$2(MainActivity this$0, ScrollEvent scrollEvent) throws Exception {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (scrollEvent.getDownward()) {
            this$0.getTlMain().updateTabBySlide(true);
        } else {
            this$0.getTlMain().updateTabBySlide(false);
        }
    }

    public final void registerMainTabUpdateEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(MainTabUpdateEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.registerMainTabUpdateEvent$lambda$3(this.f$0, (MainTabUpdateEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerMainTabUpdateEvent$lambda$3(MainActivity this$0, MainTabUpdateEvent mainTabUpdateEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new MainActivity$registerMainTabUpdateEvent$1$1(this$0, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$initMaintab$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$initMaintab$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {156}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212611(Continuation<? super C212611> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainActivity.this.new C212611(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            List<MainTabResource.MainTabData> resourceFrameList;
            MainTabResource.MainTabData mainTabData;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivityViewModel mainViewModel = MainActivity.this.getMainViewModel();
                this.label = 1;
                obj = mainViewModel.getMainTabCache(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MainTabResource mainTabResource = (MainTabResource) obj;
            MainTabInfo planData = (mainTabResource == null || (resourceFrameList = mainTabResource.getResourceFrameList()) == null || (mainTabData = (MainTabResource.MainTabData) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) == null) ? null : mainTabData.getPlanData();
            if (planData == null) {
                MainActivity.this.showLocalTab();
            } else {
                MainTabManager mainTabManager = MainTabManager.INSTANCE;
                if (!mainTabManager.tabBarSwitch() || !mainTabManager.isValidTime(planData) || !mainTabManager.checkCompleteResource(MainTabMapper.INSTANCE.getTabResourceUrl(planData))) {
                    MainActivity.this.showLocalTab();
                } else {
                    MainActivity.this.getTlMain().setTabConfig(planData);
                    MainActivity.this.getTlMain().setUpWithViewPager2(MainActivity.this.getVpMain());
                    MainActivity.this.updateMainTabView(planData);
                }
            }
            MainActivity.this.registerTabBadgeChange();
            MainActivity.this.registerMainTabLifecycleCallback();
            return Unit.INSTANCE;
        }
    }

    public final void initMaintab() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C212611(null), 2, (Object) null);
    }

    public final void showLocalTab() {
        getTlMain().setTabConfig(null);
        getTlMain().setUpWithViewPager2(getVpMain());
        updateMainTabView(null);
    }

    public final void restoreLocalMainTab() {
        getTlMain().setTabConfig(null);
        getTlMain().setUpWithViewPager2(getVpMain());
        TabBadgeManager tabBadgeManager = TabBadgeManager.INSTANCE;
        Integer flowerBadge = tabBadgeManager.getFlowerBadge();
        if (flowerBadge != null) {
            getTlMain().setTabBadgeCount(MainTab.FLOWER.getSortedIndex(), flowerBadge.intValue());
        }
        Integer communityBadge = tabBadgeManager.getCommunityBadge();
        if (communityBadge != null) {
            getTlMain().setTabBadgeCount(MainTab.COMMUNITY.getSortedIndex(), communityBadge.intValue());
        }
        updateMainTabView(null);
    }

    public final void registerMainTabLifecycleCallback() {
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(new MainTabLifecycleCallback());
    }

    public static final void registerMainTabConfigure$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerMainTabConfigure() {
        MutableLiveData<BaseResponse<MainTabResource>> mainTabResource = getMainViewModel().getMainTabResource();
        final Function1<BaseResponse<MainTabResource>, Unit> function1 = new Function1<BaseResponse<MainTabResource>, Unit>() { // from class: com.tmall.campus.and.main.MainActivity.registerMainTabConfigure.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$registerMainTabConfigure$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: MainActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$registerMainTabConfigure$1$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {204}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<MainTabResource> $response;
                int label;
                final /* synthetic */ MainActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<MainTabResource> baseResponse, MainActivity mainActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = mainActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        BaseResponse<MainTabResource> baseResponse = this.$response;
                        if (baseResponse == null) {
                            this.this$0.showLocalTab();
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            if (this.$response.getData() == null) {
                                return Unit.INSTANCE;
                            }
                            MainActivity mainActivity = this.this$0;
                            MainTabResource data = this.$response.getData();
                            this.label = 1;
                            if (mainActivity.updateMainTabCache(data, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<MainTabResource> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<MainTabResource> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) MainActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(baseResponse, MainActivity.this, null), 2, (Object) null);
            }
        };
        mainTabResource.observe(this, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.registerMainTabConfigure$lambda$6(function1, obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateMainTabCache(MainTabResource mainTabResource, Continuation<? super Unit> continuation) {
        C212701 c212701;
        List<MainTabResource.MainTabData> resourceFrameList;
        MainTabResource.MainTabData mainTabData;
        MainTabInfo planData;
        MainActivity mainActivity;
        MainTabResource mainTabResource2;
        MainTabInfo mainTabInfo;
        List<String> list;
        if (continuation instanceof C212701) {
            c212701 = (C212701) continuation;
            int i = c212701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212701.label = i - Integer.MIN_VALUE;
            } else {
                c212701 = new C212701(continuation);
            }
        }
        Object obj = c212701.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212701.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (mainTabResource != null && (resourceFrameList = mainTabResource.getResourceFrameList()) != null && (mainTabData = (MainTabResource.MainTabData) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) != null && (planData = mainTabData.getPlanData()) != null) {
                MainTabManager mainTabManager = MainTabManager.INSTANCE;
                if (mainTabManager.isValidTime(planData)) {
                    List<String> tabResourceUrl = MainTabMapper.INSTANCE.getTabResourceUrl(planData);
                    c212701.L$0 = this;
                    c212701.L$1 = mainTabResource;
                    c212701.L$2 = planData;
                    c212701.L$3 = tabResourceUrl;
                    c212701.label = 1;
                    if (mainTabManager.downloadImage(tabResourceUrl, c212701) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mainActivity = this;
                    mainTabResource2 = mainTabResource;
                    mainTabInfo = planData;
                    list = tabResourceUrl;
                } else {
                    showLocalTab();
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = (List) c212701.L$3;
        mainTabInfo = (MainTabInfo) c212701.L$2;
        mainTabResource2 = (MainTabResource) c212701.L$1;
        mainActivity = (MainActivity) c212701.L$0;
        ResultKt.throwOnFailure(obj);
        MainTabManager mainTabManager2 = MainTabManager.INSTANCE;
        mainTabManager2.resourcePrepare(list, mainTabResource2);
        if (mainTabManager2.checkCompleteResource(list)) {
            mainActivity.getTlMain().setTabConfig(mainTabInfo);
            mainActivity.getTlMain().setUpWithViewPager2(mainActivity.getVpMain());
            mainActivity.updateMainTabView(mainTabInfo);
        } else {
            mainActivity.showLocalTab();
        }
        return Unit.INSTANCE;
    }

    public final void updateMainTabView(MainTabInfo data) {
        MainTabInfo.NavigationBarInfo background;
        MainTabInfo.NavigationBarInfo background2;
        String url = null;
        String url2 = (data == null || (background2 = data.getBackground()) == null) ? null : background2.getUrl();
        if (url2 != null && !StringsKt__StringsJVMKt.isBlank(url2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(MainTabManager.INSTANCE.getTAB_BASE_PATH());
            sb.append(DXTemplateNamePathUtil.DIR);
            if (data != null && (background = data.getBackground()) != null) {
                url = background.getUrl();
            }
            sb.append(MD5Util.md5(url));
            getTlMain().setBackground(Drawable.createFromPath(sb.toString()));
            return;
        }
        getTlMain().setBackground(new ColorDrawable(Resource.INSTANCE.getColor(R.color.white)));
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$startWork$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$startWork$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212691(Continuation<? super C212691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainActivity.this.new C212691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivityViewModel mainViewModel = MainActivity.this.getMainViewModel();
                this.label = 1;
                if (mainViewModel.loadMainTabConfig(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C212691(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, android.app.Activity, android.view.Window.Callback, android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus && !this.initFlowProcessed) {
            this.initFlowProcessed = true;
            startInitFlow();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.initFlowProcessed = false;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$startInitFlow$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$startInitFlow$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212681(Continuation<? super C212681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainActivity.this.new C212681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InitFlow initFlow = InitFlow.INSTANCE;
                MainActivity mainActivity = MainActivity.this;
                this.label = 1;
                if (initFlow.start(mainActivity, this) == coroutine_suspended) {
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

    public final Job startInitFlow() {
        return CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C212681(null), 2, (Object) null);
    }

    public final void registerTabRouter() {
        getTlMain().setTabRouter(new Function2<Integer, Function0<? extends Unit>, Unit>() { // from class: com.tmall.campus.and.main.MainActivity.registerTabRouter.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, Function0<? extends Unit> function0) {
                invoke2(num, (Function0<Unit>) function0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Integer num, @NotNull Function0<Unit> continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                if (num != null) {
                    MainActivity.this.changeStatusBarColor(num.intValue());
                }
                int sortedIndex = MainTab.HOME.getSortedIndex();
                if (num != null && num.intValue() == sortedIndex) {
                    continuation.invoke();
                    HomePopupManager.INSTANCE.tryPopupNow();
                    return;
                }
                int sortedIndex2 = MainTab.FLOWER.getSortedIndex();
                if (num == null || num.intValue() != sortedIndex2) {
                    int sortedIndex3 = MainTab.COMMUNITY.getSortedIndex();
                    if (num == null || num.intValue() != sortedIndex3) {
                        MainActivity.this.login(continuation);
                        return;
                    }
                }
                continuation.invoke();
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$login$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$login$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 299}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $continuation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212621(Function0<Unit> function0, Continuation<? super C212621> continuation) {
            super(2, continuation);
            this.$continuation = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212621(this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.$continuation.invoke();
                return Unit.INSTANCE;
            }
            UserCenter userCenter2 = UserCenter.INSTANCE;
            LoginAction loginAction = LoginAction.NOTIFY_LOGIN_SUCCESS;
            final Function0<Unit> function0 = this.$continuation;
            userCenter2.registerActionHandler(loginAction, new Function0<Unit>() { // from class: com.tmall.campus.and.main.MainActivity.login.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function0.invoke();
                }
            });
            this.label = 2;
            if (userCenter2.startLogin(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final Job login(Function0<Unit> continuation) {
        return CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C212621(continuation, null), 2, (Object) null);
    }

    public final void registerUserEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(LoginAction.class), this, null, true, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.registerUserEvent$lambda$8(this.f$0, (LoginAction) obj);
            }
        }, 2, null);
    }

    public static final void registerUserEvent$lambda$8(MainActivity this$0, LoginAction loginAction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (loginAction == LoginAction.NOTIFY_LOGOUT) {
            this$0.getVpMain().setCurrentItem(0, false);
        } else if (loginAction == LoginAction.NOTIFY_LOGIN_SUCCESS) {
            SchoolUtils.INSTANCE.updateCampusChangeType(this$0, CampusUpdateType.LOGIN);
        }
    }

    public static final void registerTabBadgeChange$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerTabBadgeChange() {
        MutableLiveData<Integer> unClaimFlowers = getFlowerViewModel().getUnClaimFlowers();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.and.main.MainActivity.registerTabBadgeChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                int lastSelectedIndex = MainActivity.this.getTlMain().getLastSelectedIndex();
                MainTab mainTab = MainTab.FLOWER;
                if (lastSelectedIndex == mainTab.getSortedIndex()) {
                    MainActivity.this.getFlowerViewModel().setFlowersRead();
                    TabBadgeManager.INSTANCE.setFlowerBadge(0);
                    MainActivity.this.getTlMain().setTabBadgeCount(mainTab.getSortedIndex(), 0);
                } else {
                    TabBadgeManager tabBadgeManager = TabBadgeManager.INSTANCE;
                    Intrinsics.checkNotNull(num);
                    tabBadgeManager.setFlowerBadge(num.intValue());
                    MainActivity.this.getTlMain().setTabBadgeCount(mainTab.getSortedIndex(), num.intValue());
                }
            }
        };
        unClaimFlowers.observe(this, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.registerTabBadgeChange$lambda$9(function1, obj);
            }
        });
        MutableLiveData<Integer> unReadMessageCount = Messager.INSTANCE.getUnReadMessageCount();
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.and.main.MainActivity.registerTabBadgeChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                MainTabLayout tlMain = MainActivity.this.getTlMain();
                int sortedIndex = MainTab.PROFILE.getSortedIndex();
                Intrinsics.checkNotNull(num);
                tlMain.setTabBadgeCount(sortedIndex, num.intValue());
            }
        };
        unReadMessageCount.observe(this, new Observer() { // from class: com.tmall.campus.and.main.MainActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.registerTabBadgeChange$lambda$10(function12, obj);
            }
        });
    }

    public static final void registerTabBadgeChange$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        selectTargetTab(intent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void selectTargetTab(Intent intent) {
        int sortedIndex;
        String stringExtra = intent != null ? intent.getStringExtra("tab") : null;
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1480249367:
                    if (!stringExtra.equals("community")) {
                        return;
                    } else {
                        sortedIndex = MainTab.COMMUNITY.getSortedIndex();
                    }
                    break;
                case -1340712057:
                    if (!stringExtra.equals("membercode")) {
                        return;
                    } else {
                        sortedIndex = MainTab.MEMBER.getSortedIndex();
                    }
                    break;
                case -1271629221:
                    if (!stringExtra.equals("flower")) {
                        return;
                    } else {
                        sortedIndex = MainTab.FLOWER.getSortedIndex();
                    }
                    break;
                case -309425751:
                    if (!stringExtra.equals("profile")) {
                        return;
                    } else {
                        sortedIndex = MainTab.PROFILE.getSortedIndex();
                    }
                    break;
                case 3208415:
                    if (!stringExtra.equals("home")) {
                        return;
                    } else {
                        sortedIndex = MainTab.HOME.getSortedIndex();
                    }
                    break;
                case 3343892:
                    if (!stringExtra.equals("mall")) {
                        return;
                    } else {
                        sortedIndex = MainTab.MALL.getSortedIndex();
                    }
                    break;
                default:
                    return;
            }
            changeStatusBarColor(sortedIndex);
            getVpMain().setCurrentItem(sortedIndex, false);
            dispatchTargetModule(sortedIndex);
            dispatchBrowseTask(intent, sortedIndex);
        }
    }

    public final void dispatchBrowseTask(Intent intent, int index) {
        if (index == MainTab.COMMUNITY.getSortedIndex() && (intent.hasExtra("communityTabName") || intent.hasExtra("communityTab"))) {
            return;
        }
        String stringExtra = intent.getStringExtra("browseTaskId");
        String stringExtra2 = intent.getStringExtra("browseTime");
        Integer intOrNull = stringExtra2 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra2) : null;
        if (stringExtra == null || StringsKt__StringsJVMKt.isBlank(stringExtra)) {
            return;
        }
        if (intOrNull != null && intOrNull.intValue() == 0) {
            return;
        }
        ViewPager2 vpMain = getVpMain();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(vpMain, supportFragmentManager);
        if (currentFragment instanceof LazyFragment) {
            LazyFragment lazyFragment = (LazyFragment) currentFragment;
            Fragment realFragment = lazyFragment.getRealFragment();
            if (realFragment != null) {
                BaseFragment baseFragment = realFragment instanceof BaseFragment ? (BaseFragment) realFragment : null;
                if (baseFragment != null) {
                    baseFragment.onBrowseTaskStart(stringExtra, intOrNull);
                    return;
                }
                return;
            }
            lazyFragment.onLazyBrowseTaskStart(stringExtra, intOrNull);
            return;
        }
        if (currentFragment instanceof BaseFragment) {
            ((BaseFragment) currentFragment).onBrowseTaskStart(stringExtra, intOrNull);
        }
    }

    public final void dispatchTargetModule(int index) {
        Integer intOrNull;
        if (index == MainTab.HOME.getIndex()) {
            String stringExtra = getIntent().getStringExtra("target");
            HomeModuleType homeModuleType = HomeModuleType.TYPE_COMMODITY_MODULE;
            if (Intrinsics.areEqual(stringExtra, homeModuleType.getModuleName())) {
                String moduleName = homeModuleType.getModuleName();
                if (moduleName != null) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new HomeModuleEvent(moduleName), false, false, 6, null);
                    return;
                }
                return;
            }
        }
        String stringExtra2 = getIntent().getStringExtra("communityTab");
        int iIntValue = (stringExtra2 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra2)) == null) ? 0 : intOrNull.intValue();
        String stringExtra3 = getIntent().getStringExtra("communityTabName");
        String stringExtra4 = getIntent().getStringExtra("browseTaskId");
        String stringExtra5 = getIntent().getStringExtra("browseTime");
        Integer intOrNull2 = stringExtra5 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra5) : null;
        if (index == MainTab.COMMUNITY.getSortedIndex()) {
            if (stringExtra3 != null && !StringsKt__StringsJVMKt.isBlank(stringExtra3)) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommunityTabSelectEvent(null, URLDecoder.decode(stringExtra3, "UTF-8"), stringExtra4, intOrNull2), false, false, 6, null);
            } else if (iIntValue > 0) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommunityTabSelectEvent(Integer.valueOf(iIntValue - 1), null, stringExtra4, intOrNull2), false, false, 6, null);
            }
        }
    }

    public final void changeStatusBarColor(int index) {
        if (index == MainTab.HOME.getIndex()) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, false);
            return;
        }
        if (index != MainTab.PROFILE.getIndex()) {
            if (index == MainTab.MEMBER.getIndex() || index == MainTab.MALL.getIndex() || index == MainTab.FLOWER.getIndex() || index == MainTab.COMMUNITY.getIndex()) {
                StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        LaunchTracker.INSTANCE.reachHome();
        getTlMain().updateCommunityTab();
        ClipBoardTask.INSTANCE.init();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("key_tab_index", getVpMain().getCurrentItem());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        this.savedIndex = savedInstanceState.getInt("key_tab_index");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C212631(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivity$onRestoreInstanceState$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$onRestoreInstanceState$1", m86453f = "MainActivity.kt", m86454i = {}, m86455l = {TypedValues.CycleType.TYPE_WAVE_PHASE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212631(Continuation<? super C212631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainActivity.this.new C212631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MainActivity.this.getVpMain().setCurrentItem(MainActivity.this.savedIndex, false);
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getFlowerViewModel().clearTask();
        InitFlow.INSTANCE.destroy();
        HomePopupManager.INSTANCE.reset();
        PostDetailHandler.INSTANCE.quitSafely();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        DoubleClickExitUtils doubleClickExitUtils = DoubleClickExitUtils.INSTANCE;
        String string = getString(R.string.main_back_tooltip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (doubleClickExitUtils.isBackPressTwice(string)) {
            super.onBackPressed();
        }
    }

    @Override // com.tmall.campus.home.popup.IPopupSwitcher
    public boolean isPopupEnable() {
        return getVpMain().getCurrentItem() == MainTab.HOME.getIndex();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        KVPreferences.INSTANCE.put("system_ui_mode", Integer.valueOf(newConfig.uiMode & 48));
        Intent intent = new Intent("com.tmall.campus.community.widget.ACTION_UI_MODE_CHANGE");
        intent.setPackage(AppInfo.getAppContext().getPackageName());
        sendBroadcast(intent);
    }
}
