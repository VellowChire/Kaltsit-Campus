package com.tmall.campus.home.main.p1492ui;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.mxchip.nordicscanner.ScanResult;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.chain.InitFlow;
import com.tmall.campus.baseapi.chain.InitTask;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.CampusChangeEvent;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.home.MainViewModel;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.main.HomeModuleEvent;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.home.main.adapter.HomeItemListAdapter;
import com.tmall.campus.home.main.bean.HomeListItem;
import com.tmall.campus.home.main.bean.HomeTabClickEvent;
import com.tmall.campus.home.main.bean.MainTabEvent;
import com.tmall.campus.home.main.bean.ScrollEvent;
import com.tmall.campus.home.main.mapper.HomeListItemMapper;
import com.tmall.campus.home.main.p1492ui.CampusGuideDialogFragment;
import com.tmall.campus.home.main.p1492ui.FlowerGuideDialogFragment;
import com.tmall.campus.home.main.p1492ui.MemberGuideDialogFragment;
import com.tmall.campus.home.popup.HomePopupManager;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.manager.AdManager;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.BottomOperatingView;
import com.tmall.campus.p1499ui.widget.MainRefreshHeader;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.DialogChain;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.MainTabConfigUtils;
import com.tmall.campus.route.Router;
import com.tmall.campus.school.p1498ui.ChooseCampusActivity;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserPreferenceInfo;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.BrightnessUtils;

/* JADX INFO: compiled from: MainFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0001xB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020BH\u0002J\b\u0010D\u001a\u00020\u000bH\u0016J\b\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020BH\u0002J\b\u0010H\u001a\u00020BH\u0002J\b\u0010I\u001a\u00020BH\u0002J\b\u0010J\u001a\u00020BH\u0002J\u0010\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u00020B2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010O\u001a\u00020B2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020RH\u0016J\u0018\u0010S\u001a\u00020B2\u0006\u0010L\u001a\u00020M2\u0006\u0010T\u001a\u00020FH\u0002J\b\u0010U\u001a\u00020BH\u0002J\b\u0010V\u001a\u00020BH\u0016J\u0016\u0010W\u001a\u00020\u00162\u0006\u0010L\u001a\u00020MH\u0096@¢\u0006\u0002\u0010XJ\u000e\u0010Y\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010ZJ\u0016\u0010[\u001a\u00020B2\u0006\u0010\\\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010]J\b\u0010^\u001a\u00020BH\u0002J\b\u0010_\u001a\u00020BH\u0002J\b\u0010`\u001a\u00020BH\u0002J\b\u0010a\u001a\u00020BH\u0002J\b\u0010b\u001a\u00020BH\u0002J\b\u0010c\u001a\u00020BH\u0002J\b\u0010d\u001a\u00020BH\u0002J\b\u0010e\u001a\u00020BH\u0002J\b\u0010f\u001a\u00020BH\u0002J\b\u0010g\u001a\u00020BH\u0002J\b\u0010h\u001a\u00020BH\u0002J\b\u0010i\u001a\u00020BH\u0002J\b\u0010j\u001a\u00020BH\u0002J\b\u0010k\u001a\u00020BH\u0002J\b\u0010l\u001a\u00020BH\u0016J\b\u0010m\u001a\u00020BH\u0002J\u0010\u0010n\u001a\u00020B2\u0006\u0010o\u001a\u00020\u000bH\u0002J\u0016\u0010p\u001a\u00020B2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020s0rH\u0002J\b\u0010t\u001a\u00020BH\u0002J\u0010\u0010u\u001a\u00020B2\u0006\u0010v\u001a\u00020\u0016H\u0002J\u0010\u0010w\u001a\u00020B2\u0006\u0010v\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b.\u0010/R\u001d\u00101\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b3\u00104R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010<\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010=R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000¨\u0006y"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/MainFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/baseapi/chain/InitTask;", "()V", "bottomOperatingView", "Lcom/tmall/campus/ui/widget/BottomOperatingView;", "campusChangeRefreshJob", "Lkotlinx/coroutines/Job;", "clBgProductBanner", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clTopHeight", "", "clTopView", "dialogChain", "Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "flBgProductUnder", "Landroid/widget/FrameLayout;", "flMemberCode", "flMemberView", "flPullBackground", "flScanView", "hasTabChanged", "", "Ljava/lang/Boolean;", "homeItemListAdapter", "Lcom/tmall/campus/home/main/adapter/HomeItemListAdapter;", "iconChangeDistance", "", "isDown", "isRefreshHeadDragging", "ivBgProductBanner", "Landroid/widget/ImageView;", "ivBgProductBannerNext", "ivChoose", "ivMask", "ivMaskNext", "ivTopMemberCode", "ivTopScan", "mainRecyclerMapper", "Lcom/tmall/campus/home/main/mapper/HomeListItemMapper;", "getMainRecyclerMapper", "()Lcom/tmall/campus/home/main/mapper/HomeListItemMapper;", "mainRecyclerMapper$delegate", "Lkotlin/Lazy;", "mainViewModel", "Lcom/tmall/campus/home/MainViewModel;", "getMainViewModel", "()Lcom/tmall/campus/home/MainViewModel;", "mainViewModel$delegate", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "refreshHeader", "Lcom/tmall/campus/ui/widget/MainRefreshHeader;", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "rvMain", "Lcom/tmall/campus/home/main/ui/HomeParentRecyclerView;", "scrollDy", "Ljava/lang/Integer;", "tvSchool", "Landroid/widget/TextView;", "tvTopMemberCode", "autoRefresh", "", "clickHomeTab", "getFragmentLayoutId", "getPageName", "", "initBottomOperatingView", "initCurrentSchool", "initFeatureGuideView", "initGuideTask", "initHomeAdapter", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "initListener", "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "navigate", ContentProviderManager.PROVIDER_URI, "onCampusChanged", "onResume", "process", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processGuideDialogChain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerCampusChangeEvent", "registerChooseCampusEvent", "registerHeaderDataChange", "registerHeaderPullEvent", "registerHomeModuleEvent", "registerHomeTabSelected", "registerLatestVersionChange", "registerRecommendStatusChange", "registerRefreshEvent", "registerUserLoginEvent", "routeToMemberCode", "setBottomOperatingViewObserver", "showInvalidCampusDialog", "startLogin", "startWork", "stopRefresh", "updateBgProductBanner", TypedValues.CycleType.S_WAVE_OFFSET, "updateMainRecyclerView", "data", "", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "updateMemberCode", "updateTopView", "upward", "updateTopViewBG", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainFragment.kt\ncom/tmall/campus/home/main/ui/MainFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,652:1\n1#2:653\n314#3,11:654\n*S KotlinDebug\n*F\n+ 1 MainFragment.kt\ncom/tmall/campus/home/main/ui/MainFragment\n*L\n648#1:654,11\n*E\n"})
public final class MainFragment extends BaseFragment implements InitTask {
    public BottomOperatingView bottomOperatingView;

    @Nullable
    public Job campusChangeRefreshJob;
    public ConstraintLayout clBgProductBanner;
    public int clTopHeight;
    public ConstraintLayout clTopView;

    @Nullable
    public DialogChain dialogChain;
    public FrameLayout flBgProductUnder;
    public FrameLayout flMemberCode;
    public FrameLayout flMemberView;
    public FrameLayout flPullBackground;
    public FrameLayout flScanView;

    @Nullable
    public Boolean hasTabChanged;

    @Nullable
    public HomeItemListAdapter homeItemListAdapter;

    @Nullable
    public Boolean isDown;
    public boolean isRefreshHeadDragging;
    public ImageView ivBgProductBanner;
    public ImageView ivBgProductBannerNext;
    public ImageView ivChoose;
    public ImageView ivMask;
    public ImageView ivMaskNext;
    public ImageView ivTopMemberCode;
    public ImageView ivTopScan;

    @Nullable
    public MainRefreshHeader refreshHeader;
    public SmartRefreshLayout refreshLayout;
    public HomeParentRecyclerView rvMain;

    @Nullable
    public Integer scrollDy;
    public TextView tvSchool;
    public TextView tvTopMemberCode;
    public final float iconChangeDistance = Resource.getDimens(R$dimen.dp_400);

    /* JADX INFO: renamed from: mainRecyclerMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mainRecyclerMapper = LazyKt__LazyJVMKt.lazy(new Function0<HomeListItemMapper>() { // from class: com.tmall.campus.home.main.ui.MainFragment$mainRecyclerMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HomeListItemMapper invoke() {
            return new HomeListItemMapper();
        }
    });

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mainViewModel = LazyKt__LazyJVMKt.lazy(new Function0<MainViewModel>() { // from class: com.tmall.campus.home.main.ui.MainFragment$mainViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MainViewModel invoke() {
            return (MainViewModel) new ViewModelProvider(this.this$0).get(MainViewModel.class);
        }
    });

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.home.main.ui.MainFragment$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$process$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE}, m86456m = "process", m86457n = {}, m86458s = {})
    public static final class C222941 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C222941(Continuation<? super C222941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainFragment.this.process(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$refresh$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment", m86453f = "MainFragment.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEC_CREATE_TIME}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C222951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C222951(Continuation<? super C222951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainFragment.this.refresh(false, this);
        }
    }

    public static final void initListener$lambda$2(View view) {
    }

    public static final /* synthetic */ void access$startLogin(MainFragment mainFragment) {
        mainFragment.startLogin();
    }

    public final HomeListItemMapper getMainRecyclerMapper() {
        return (HomeListItemMapper) this.mainRecyclerMapper.getValue();
    }

    public final MainViewModel getMainViewModel() {
        return (MainViewModel) this.mainViewModel.getValue();
    }

    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_main;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View view = getView();
        if (view != null) {
            View viewFindViewById = view.findViewById(R$id.tv_school);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvSchool = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.iv_choose_school);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivChoose = (ImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.iv_top_scan);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivTopScan = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.rv_main);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.rvMain = (HomeParentRecyclerView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.iv_member_code);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ivTopMemberCode = (ImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R$id.fl_member_code);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.flMemberCode = (FrameLayout) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R$id.tv_member_code);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.tvTopMemberCode = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R$id.refresh_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.refreshLayout = (SmartRefreshLayout) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R$id.fl_bg_product_under);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.flBgProductUnder = (FrameLayout) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R$id.iv_bg_product_banner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.ivBgProductBanner = (ImageView) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R$id.iv_bg_product_banner_next);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.ivBgProductBannerNext = (ImageView) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R$id.operating_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.bottomOperatingView = (BottomOperatingView) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(R$id.cl_top);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.clTopView = (ConstraintLayout) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(R$id.fl_pull_background);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.flPullBackground = (FrameLayout) viewFindViewById14;
            View viewFindViewById15 = view.findViewById(R$id.cl_bg_product_banner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.clBgProductBanner = (ConstraintLayout) viewFindViewById15;
            View viewFindViewById16 = view.findViewById(R$id.view_mask);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.ivMask = (ImageView) viewFindViewById16;
            View viewFindViewById17 = view.findViewById(R$id.view_mask_next);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.ivMaskNext = (ImageView) viewFindViewById17;
            View viewFindViewById18 = view.findViewById(R$id.membercode_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.flMemberView = (FrameLayout) viewFindViewById18;
            View viewFindViewById19 = view.findViewById(R$id.scan_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.flScanView = (FrameLayout) viewFindViewById19;
            getMainViewModel().setOnSilentRefreshStart(new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initView$1$1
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
                    BaseFragment.showLoading$default(this.this$0, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                }
            });
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            initListener(context);
            initFeatureGuideView();
            initCurrentSchool();
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            initRecyclerView(context2);
            initBottomOperatingView();
            registerChooseCampusEvent();
            registerCampusChangeEvent();
            registerUserLoginEvent();
            registerRefreshEvent();
            registerHeaderPullEvent();
            registerHeaderDataChange();
            registerRecommendStatusChange();
            registerHomeTabSelected();
            registerLatestVersionChange();
            initGuideTask();
            setBottomOperatingViewObserver();
            registerHomeModuleEvent();
        }
    }

    public final void setBottomOperatingViewObserver() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(MainTabEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.setBottomOperatingViewObserver$lambda$1(this.f$0, (MainTabEvent) obj);
            }
        }, 6, null);
    }

    public static final void setBottomOperatingViewObserver$lambda$1(MainFragment this$0, MainTabEvent mainTabEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BottomOperatingView bottomOperatingView = this$0.bottomOperatingView;
        BottomOperatingView bottomOperatingView2 = null;
        if (bottomOperatingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
            bottomOperatingView = null;
        }
        ViewGroup.LayoutParams layoutParams = bottomOperatingView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) Resource.getDimens(R$dimen.dp_24);
        BottomOperatingView bottomOperatingView3 = this$0.bottomOperatingView;
        if (bottomOperatingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
        } else {
            bottomOperatingView2 = bottomOperatingView3;
        }
        bottomOperatingView2.setLayoutParams(layoutParams2);
    }

    public final void initListener(final Context context) {
        ImageView imageView = this.ivTopScan;
        FrameLayout frameLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopScan");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.initListener.1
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
                Logger logger = Logger.INSTANCE;
                Logger.viewClick$default(logger, "Page_Home", BlockEnum.SCAN.getBlock(), null, 4, null);
                Router.INSTANCE.navigation(context, "/tools/scan", new Pair[0]);
                Logger.viewClick$default(logger, this.getWebTitle(), BlockEnum.HOME_SCAN_CODE.getBlock(), null, 4, null);
            }
        });
        ConstraintLayout constraintLayout = this.clTopView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopView");
            constraintLayout = null;
        }
        constraintLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.home.main.ui.MainFragment.initListener.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ConstraintLayout constraintLayout2 = MainFragment.this.clTopView;
                ConstraintLayout constraintLayout3 = null;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopView");
                    constraintLayout2 = null;
                }
                constraintLayout2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                MainFragment mainFragment = MainFragment.this;
                ConstraintLayout constraintLayout4 = mainFragment.clTopView;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopView");
                } else {
                    constraintLayout3 = constraintLayout4;
                }
                mainFragment.clTopHeight = constraintLayout3.getHeight();
            }
        });
        ConstraintLayout constraintLayout2 = this.clTopView;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopView");
            constraintLayout2 = null;
        }
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainFragment.initListener$lambda$2(view);
            }
        });
        ImageView imageView2 = this.ivTopMemberCode;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopMemberCode");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.initListener.4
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
                MainFragment.this.routeToMemberCode();
            }
        });
        FrameLayout frameLayout2 = this.flMemberCode;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMemberCode");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.initListener.5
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
                MainFragment.this.routeToMemberCode();
            }
        });
    }

    public final void routeToMemberCode() {
        if (MainTabConfigUtils.INSTANCE.mainTabConfig()) {
            ((Request) DRouter.build("/member/pay").putExtra("loginRequired", true)).start(getContext());
        } else {
            ((Request) ((Request) DRouter.build("/main/page").putExtra("tab", "membercode")).putExtra("loginRequired", true)).start(getContext());
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$initCurrentSchool$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$initCurrentSchool$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222861(Continuation<? super C222861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainFragment.this.new C222861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampusInfo currentCampus = SchoolUtils.INSTANCE.getCurrentCampus();
                MainFragment mainFragment = MainFragment.this;
                TextView textView = null;
                if (currentCampus == null) {
                    TextView textView2 = mainFragment.tvSchool;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    } else {
                        textView = textView2;
                    }
                    textView.setText(Resource.getString(R$string.there_ara_no_campus));
                    return Unit.INSTANCE;
                }
                TextView textView3 = mainFragment.tvSchool;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                } else {
                    textView = textView3;
                }
                textView.setText(currentCampus.getCampusName());
                MainViewModel mainViewModel = mainFragment.getMainViewModel();
                this.label = 1;
                if (mainViewModel.checkCurCampusValid(currentCampus, this) == coroutine_suspended) {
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

    public final void initCurrentSchool() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C222861(null), 2, (Object) null);
        MutableLiveData<Boolean> showInvalidCampusDialog = getMainViewModel().getShowInvalidCampusDialog();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.initCurrentSchool.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    MainFragment.this.showInvalidCampusDialog();
                }
            }
        };
        showInvalidCampusDialog.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.initCurrentSchool$lambda$3(function1, obj);
            }
        });
    }

    public static final void initCurrentSchool$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void showInvalidCampusDialog() {
        FragmentManager supportFragmentManager;
        String string = getString(R$string.user_confirm_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(com.tmall.campus.home.R$string.re_choose_campus);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(com.tmall.campus.home.R$string.to_change);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(com.tmall.campus.user.R$string.user_cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        ConfirmDialog onDismissListener = ConfirmDialog.INSTANCE.create(string, string2, string3, string4).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.showInvalidCampusDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Context context;
                if (!z || (context = MainFragment.this.getContext()) == null) {
                    return;
                }
                ChooseCampusActivity.INSTANCE.start(context);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        onDismissListener.show(supportFragmentManager, (String) null);
    }

    public final void registerChooseCampusEvent() {
        TextView textView = this.tvSchool;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerChooseCampusEvent.1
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
                FragmentActivity activity = MainFragment.this.getActivity();
                if (activity != null) {
                    ChooseCampusActivity.INSTANCE.start(activity);
                }
            }
        });
    }

    public final void autoRefresh() {
        HomeParentRecyclerView homeParentRecyclerView = this.rvMain;
        SmartRefreshLayout smartRefreshLayout = null;
        if (homeParentRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMain");
            homeParentRecyclerView = null;
        }
        homeParentRecyclerView.scrollToPosition(0);
        SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
        if (smartRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        } else {
            smartRefreshLayout = smartRefreshLayout2;
        }
        smartRefreshLayout.autoRefresh();
    }

    public final void registerCampusChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerCampusChangeEvent$lambda$4(this.f$0, (CampusChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerCampusChangeEvent$lambda$4(MainFragment this$0, CampusChangeEvent campusChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onCampusChanged();
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$onCampusChanged$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$onCampusChanged$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainFragment.kt\ncom/tmall/campus/home/main/ui/MainFragment$onCampusChanged$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,652:1\n1#2:653\n*E\n"})
    public static final class C222931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222931(Continuation<? super C222931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainFragment.this.new C222931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String campusName;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampusInfo currentCampus = SchoolUtils.INSTANCE.getCurrentCampus();
                if (currentCampus != null && (campusName = currentCampus.getCampusName()) != null) {
                    TextView textView = MainFragment.this.tvSchool;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                        textView = null;
                    }
                    textView.setText(campusName);
                }
                MainFragment.this.autoRefresh();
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
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AdConfigManager adConfigManager = AdConfigManager.INSTANCE;
            this.label = 2;
            if (adConfigManager.getAdConfigData(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void onCampusChanged() {
        Job job;
        Job job2 = this.campusChangeRefreshJob;
        if (job2 == null || ((job2 != null && job2.isCancelled()) || ((job = this.campusChangeRefreshJob) != null && job.isCompleted()))) {
            this.campusChangeRefreshJob = CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C222931(null), 2, (Object) null);
        }
    }

    public final void initFeatureGuideView() {
        DialogChain dialogChainBuild;
        try {
            DialogChain.Builder builderAttach = DialogChain.INSTANCE.create(3).attach(this);
            CampusGuideDialogFragment.Companion companion = CampusGuideDialogFragment.INSTANCE;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            final CampusGuideDialogFragment campusGuideDialogFragmentCreate = companion.create(childFragmentManager);
            campusGuideDialogFragmentCreate.setOnDialogDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initFeatureGuideView$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    Context context;
                    if (z || (context = campusGuideDialogFragmentCreate.getContext()) == null) {
                        return;
                    }
                    ChooseCampusActivity.INSTANCE.start(context);
                }
            });
            Unit unit = Unit.INSTANCE;
            DialogChain.Builder builderAddInterceptor = builderAttach.addInterceptor(campusGuideDialogFragmentCreate);
            MemberGuideDialogFragment.Companion companion2 = MemberGuideDialogFragment.INSTANCE;
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            DialogChain.Builder builderAddInterceptor2 = builderAddInterceptor.addInterceptor(companion2.create(childFragmentManager2));
            FlowerGuideDialogFragment.Companion companion3 = FlowerGuideDialogFragment.INSTANCE;
            FragmentManager childFragmentManager3 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "getChildFragmentManager(...)");
            dialogChainBuild = builderAddInterceptor2.addInterceptor(companion3.create(childFragmentManager3)).build();
        } catch (Exception e) {
            e.printStackTrace();
            Logger.error("guide", "childFragment", String.valueOf(e.getMessage()));
            dialogChainBuild = null;
        }
        this.dialogChain = dialogChainBuild;
    }

    public final void initRecyclerView(Context context) {
        MainRefreshHeader mainRefreshHeader = new MainRefreshHeader(context);
        this.refreshHeader = mainRefreshHeader;
        mainRefreshHeader.setRefreshPagPath("assets://pag/main_refresh.pag");
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        HomeParentRecyclerView homeParentRecyclerView = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        MainRefreshHeader mainRefreshHeader2 = this.refreshHeader;
        Intrinsics.checkNotNull(mainRefreshHeader2);
        smartRefreshLayout.setRefreshHeader(mainRefreshHeader2);
        SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
        if (smartRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout2 = null;
        }
        smartRefreshLayout2.setEnableLoadMore(false);
        initHomeAdapter(context);
        HomeParentRecyclerView homeParentRecyclerView2 = this.rvMain;
        if (homeParentRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMain");
            homeParentRecyclerView2 = null;
        }
        homeParentRecyclerView2.initLayoutManager(context);
        HomeParentRecyclerView homeParentRecyclerView3 = this.rvMain;
        if (homeParentRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMain");
            homeParentRecyclerView3 = null;
        }
        homeParentRecyclerView3.initItemOffset();
        HomeParentRecyclerView homeParentRecyclerView4 = this.rvMain;
        if (homeParentRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMain");
        } else {
            homeParentRecyclerView = homeParentRecyclerView4;
        }
        homeParentRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.home.main.ui.MainFragment.initRecyclerView.1
            /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                HomeParentRecyclerView homeParentRecyclerView5 = MainFragment.this.rvMain;
                if (homeParentRecyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvMain");
                    homeParentRecyclerView5 = null;
                }
                int iComputeVerticalScrollOffset = homeParentRecyclerView5.computeVerticalScrollOffset();
                MainFragment.this.scrollDy = Integer.valueOf(iComputeVerticalScrollOffset);
                float f = iComputeVerticalScrollOffset;
                if (f >= Resource.getDimens(R$dimen.dp_400)) {
                    Boolean bool = MainFragment.this.hasTabChanged;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        if (f < Resource.getDimens(R$dimen.dp_400) && Intrinsics.areEqual(MainFragment.this.hasTabChanged, Boolean.TRUE)) {
                            LiveEventBus.send$default(LiveEventBus.INSTANCE, new ScrollEvent(false), false, false, 6, null);
                            MainFragment.this.hasTabChanged = Boolean.FALSE;
                        }
                    } else {
                        LiveEventBus.send$default(LiveEventBus.INSTANCE, new ScrollEvent(true), false, false, 6, null);
                        MainFragment.this.hasTabChanged = bool2;
                    }
                }
                MainFragment.this.updateBgProductBanner(iComputeVerticalScrollOffset);
                if (f >= Resource.getDimens(R$dimen.dp_50)) {
                    Boolean bool3 = MainFragment.this.isDown;
                    Boolean bool4 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool3, bool4)) {
                        MainFragment.this.updateTopView(true);
                        MainFragment.this.isDown = bool4;
                        return;
                    }
                }
                if (f >= Resource.getDimens(R$dimen.dp_50) || !Intrinsics.areEqual(MainFragment.this.isDown, Boolean.TRUE)) {
                    return;
                }
                MainFragment.this.updateTopView(false);
                MainFragment.this.isDown = Boolean.FALSE;
            }
        });
    }

    public final Object processGuideDialogChain(Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DialogChain dialogChain = this.dialogChain;
        if (dialogChain != null) {
            dialogChain.setOnCompleteHandler(new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$processGuideDialogChain$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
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
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m87511constructorimpl(Boolean.TRUE));
                }
            });
        }
        DialogChain dialogChain2 = this.dialogChain;
        if (dialogChain2 != null) {
            dialogChain2.process();
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void initHomeAdapter(final Context context) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        HomeItemListAdapter homeItemListAdapter = new HomeItemListAdapter(context, this, childFragmentManager);
        homeItemListAdapter.setOnQuickLinkItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnSchoolToolsItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (this.this$0.getActivity() != null) {
                    Router.INSTANCE.navigation(this.this$0.getActivity(), "/school/tools", new Pair[0]);
                }
            }
        });
        homeItemListAdapter.setOnWaistBannerItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnJumpClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnProductImgClickListener(new Function3<String, String, Integer, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$5
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Integer num) {
                invoke(str, str2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String str, @Nullable String str2, int i) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                if (str2 == null || str2.length() <= 0) {
                    return;
                }
                FrameLayout frameLayout = this.this$0.flPullBackground;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
                    frameLayout = null;
                }
                Resource resource = Resource.INSTANCE;
                frameLayout.setBackgroundColor(Resource.safeParseColor$default(resource, str2, 0, 2, null));
                FrameLayout frameLayout2 = this.this$0.flBgProductUnder;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flBgProductUnder");
                    frameLayout2 = null;
                }
                frameLayout2.setBackgroundColor(Resource.safeParseColor$default(resource, str2, 0, 2, null));
            }
        });
        homeItemListAdapter.setOnResourceBannerItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnMemberBenefitsItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnMemberBenefitsRootClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnPullRefreshColorChange(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FrameLayout frameLayout = this.this$0.flPullBackground;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
                    frameLayout = null;
                }
                Resource resource = Resource.INSTANCE;
                frameLayout.setBackgroundColor(Resource.safeParseColor$default(resource, it, 0, 2, null));
                FrameLayout frameLayout2 = this.this$0.flBgProductUnder;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flBgProductUnder");
                    frameLayout2 = null;
                }
                frameLayout2.setBackgroundColor(Resource.safeParseColor$default(resource, it, 0, 2, null));
            }
        });
        homeItemListAdapter.setOnBgImgClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnRecommendCommodityClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnOperationCommodityClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnStoreOperateItemClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.navigate(context, it);
            }
        });
        homeItemListAdapter.setOnAllQuickLinkClick(new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment$initHomeAdapter$1$14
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
                if (this.this$0.getActivity() != null) {
                    Router.INSTANCE.navigation(this.this$0.getActivity(), "/main/allQuickLink", new Pair[0]);
                }
            }
        });
        this.homeItemListAdapter = homeItemListAdapter;
        HomeParentRecyclerView homeParentRecyclerView = this.rvMain;
        if (homeParentRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMain");
            homeParentRecyclerView = null;
        }
        homeParentRecyclerView.setAdapter(this.homeItemListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(Context context, String uri) {
        try {
            INavigator navigator = getNavigator();
            if (navigator != null) {
                Uri uri2 = Uri.parse(uri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                navigator.openPage(context, uri2);
            }
        } catch (Exception unused) {
        }
    }

    public final void updateBgProductBanner(int offset) {
        if (this.isRefreshHeadDragging) {
            return;
        }
        ConstraintLayout constraintLayout = this.clBgProductBanner;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -offset;
        ConstraintLayout constraintLayout3 = this.clBgProductBanner;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        constraintLayout2.setLayoutParams(layoutParams2);
    }

    public final void updateTopView(boolean upward) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, upward);
        }
        TextView textView = this.tvSchool;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
            textView = null;
        }
        textView.setTextColor(Resource.INSTANCE.getColor(upward ? R$color.color_191919 : R$color.white));
        TextView textView2 = this.tvSchool;
        if (upward) {
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                textView2 = null;
            }
            textView2.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                textView2 = null;
            }
            textView2.setShadowLayer(5.0f, 0.0f, 3.0f, Resource.INSTANCE.getColor(R$color.cb_school_shadow));
        }
        ImageView imageView2 = this.ivTopScan;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopScan");
            imageView2 = null;
        }
        imageView2.setImageResource(upward ? R$drawable.ic_top_scan_black : R$drawable.ic_top_scan);
        FrameLayout frameLayout = this.flScanView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flScanView");
            frameLayout = null;
        }
        frameLayout.setBackground(upward ? null : Resource.INSTANCE.getDrawable(R$drawable.bg_tool_icon));
        FrameLayout frameLayout2 = this.flMemberView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMemberView");
            frameLayout2 = null;
        }
        frameLayout2.setBackground(upward ? null : Resource.INSTANCE.getDrawable(R$drawable.bg_tool_icon));
        ImageView imageView3 = this.ivTopMemberCode;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopMemberCode");
            imageView3 = null;
        }
        imageView3.setImageResource(upward ? com.tmall.campus.p1499ui.R$drawable.ic_top_member_code_black : com.tmall.campus.p1499ui.R$drawable.ic_top_member_code);
        ImageView imageView4 = this.ivChoose;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChoose");
        } else {
            imageView = imageView4;
        }
        imageView.setImageResource(upward ? R$drawable.ic_choose_school_black : R$drawable.ic_choose_school);
        updateTopViewBG(upward);
    }

    public final void updateTopViewBG(boolean upward) {
        ConstraintLayout constraintLayout = null;
        if (upward) {
            ConstraintLayout constraintLayout2 = this.clTopView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clTopView");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.setBackgroundColor(-1);
            return;
        }
        ConstraintLayout constraintLayout3 = this.clTopView;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clTopView");
        } else {
            constraintLayout = constraintLayout3;
        }
        constraintLayout.setBackgroundResource(R$drawable.bg_main_top);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$initBottomOperatingView$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$initBottomOperatingView$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {438}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222851(Continuation<? super C222851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainFragment.this.new C222851(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            BottomOperatingView bottomOperatingView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BottomOperatingView bottomOperatingView2 = MainFragment.this.bottomOperatingView;
                if (bottomOperatingView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                    bottomOperatingView2 = null;
                }
                final MainFragment mainFragment = MainFragment.this;
                String string = mainFragment.getString(R$string.operating_default_content);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                bottomOperatingView2.setContent(string);
                String string2 = mainFragment.getString(R$string.login_right_now);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                bottomOperatingView2.setButtonContent(string2);
                bottomOperatingView2.setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.home.main.ui.MainFragment$initBottomOperatingView$1$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MainFragment.access$startLogin(mainFragment);
                    }
                });
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                BottomOperatingView bottomOperatingView3 = MainFragment.this.bottomOperatingView;
                if (bottomOperatingView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                } else {
                    bottomOperatingView = bottomOperatingView3;
                }
                ViewExtensionsKt.gone(bottomOperatingView);
            } else {
                BottomOperatingView bottomOperatingView4 = MainFragment.this.bottomOperatingView;
                if (bottomOperatingView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
                } else {
                    bottomOperatingView = bottomOperatingView4;
                }
                ViewExtensionsKt.visible(bottomOperatingView);
            }
            return Unit.INSTANCE;
        }
    }

    public final void initBottomOperatingView() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C222851(null), 2, (Object) null);
    }

    public final void initGuideTask() {
        InitFlow.INSTANCE.addTask(1, this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$startLogin$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$startLogin$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223031(Continuation<? super C223031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223031(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (userCenter.startLogin(this) == coroutine_suspended) {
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

    public final void startLogin() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C223031(null), 2, (Object) null);
    }

    public final void registerUserLoginEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(LoginAction.class), this, null, true, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerUserLoginEvent$lambda$8(this.f$0, (LoginAction) obj);
            }
        }, 2, null);
    }

    public static final void registerUserLoginEvent$lambda$8(MainFragment this$0, LoginAction loginAction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BottomOperatingView bottomOperatingView = null;
        if (loginAction == LoginAction.NOTIFY_LOGIN_SUCCESS) {
            this$0.autoRefresh();
            BottomOperatingView bottomOperatingView2 = this$0.bottomOperatingView;
            if (bottomOperatingView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
            } else {
                bottomOperatingView = bottomOperatingView2;
            }
            ViewExtensionsKt.gone(bottomOperatingView);
            return;
        }
        if (loginAction == LoginAction.NOTIFY_LOGOUT) {
            this$0.autoRefresh();
            BottomOperatingView bottomOperatingView3 = this$0.bottomOperatingView;
            if (bottomOperatingView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomOperatingView");
            } else {
                bottomOperatingView = bottomOperatingView3;
            }
            ViewExtensionsKt.visible(bottomOperatingView);
        }
    }

    public static final void registerRecommendStatusChange$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerRecommendStatusChange() {
        MutableLiveData<UserPreferenceInfo> userRecommendStatusLiveData = UserCenter.INSTANCE.getUserRecommendStatusLiveData();
        final Function1<UserPreferenceInfo, Unit> function1 = new Function1<UserPreferenceInfo, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerRecommendStatusChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserPreferenceInfo userPreferenceInfo) {
                invoke2(userPreferenceInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserPreferenceInfo userPreferenceInfo) {
                if (userPreferenceInfo == null) {
                    return;
                }
                MainFragment.this.autoRefresh();
            }
        };
        userRecommendStatusLiveData.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerRecommendStatusChange$lambda$9(function1, obj);
            }
        });
    }

    public final void registerRefreshEvent() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda1
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                MainFragment.registerRefreshEvent$lambda$10(this.f$0, refreshLayout);
            }
        });
    }

    public static final void registerRefreshEvent$lambda$10(MainFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new MainFragment$registerRefreshEvent$1$1(this$0, null), 2, (Object) null);
    }

    public final void registerHeaderPullEvent() {
        MainRefreshHeader mainRefreshHeader = this.refreshHeader;
        if (mainRefreshHeader != null) {
            mainRefreshHeader.setOnScrollDistanceListener(new Function2<Integer, Integer, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerHeaderPullEvent.1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, int i2) {
                    MainFragment.this.isRefreshHeadDragging = i != 0;
                    ConstraintLayout constraintLayout = MainFragment.this.clBgProductBanner;
                    FrameLayout frameLayout = null;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
                        constraintLayout = null;
                    }
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i;
                    ConstraintLayout constraintLayout2 = MainFragment.this.clBgProductBanner;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
                        constraintLayout2 = null;
                    }
                    constraintLayout2.setLayoutParams(layoutParams2);
                    float f = i2 - i;
                    float f2 = i2;
                    float f3 = f / f2;
                    ConstraintLayout constraintLayout3 = MainFragment.this.clTopView;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clTopView");
                        constraintLayout3 = null;
                    }
                    constraintLayout3.setAlpha(f3);
                    float f4 = i / f2;
                    FrameLayout frameLayout2 = MainFragment.this.flPullBackground;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    frameLayout.setAlpha(f4);
                }
            });
        }
        MainRefreshHeader mainRefreshHeader2 = this.refreshHeader;
        if (mainRefreshHeader2 == null) {
            return;
        }
        mainRefreshHeader2.setOnScrollStateChangedListener(new Function2<String, Integer, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerHeaderPullEvent.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String stateName, int i) {
                Intrinsics.checkNotNullParameter(stateName, "stateName");
                int iHashCode = stateName.hashCode();
                FrameLayout frameLayout = null;
                if (iHashCode != -1358992594) {
                    if (iHashCode == 2433880) {
                        if (stateName.equals("None")) {
                            FrameLayout frameLayout2 = MainFragment.this.flPullBackground;
                            if (frameLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
                                frameLayout2 = null;
                            }
                            ViewExtensionsKt.visible(frameLayout2);
                            FrameLayout frameLayout3 = MainFragment.this.flBgProductUnder;
                            if (frameLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flBgProductUnder");
                            } else {
                                frameLayout = frameLayout3;
                            }
                            ViewExtensionsKt.visible(frameLayout);
                            return;
                        }
                        return;
                    }
                    if (iHashCode != 1377587808 || !stateName.equals("PullDownCanceled")) {
                        return;
                    }
                } else if (!stateName.equals("RefreshFinish")) {
                    return;
                }
                if (i == 0) {
                    FrameLayout frameLayout4 = MainFragment.this.flPullBackground;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
                        frameLayout4 = null;
                    }
                    ViewExtensionsKt.gone(frameLayout4);
                    FrameLayout frameLayout5 = MainFragment.this.flBgProductUnder;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flBgProductUnder");
                    } else {
                        frameLayout = frameLayout5;
                    }
                    ViewExtensionsKt.gone(frameLayout);
                }
            }
        });
    }

    public static final void registerHeaderDataChange$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerHeaderDataChange() {
        MutableLiveData<BaseResponse<List<HomeListItem>>> mainFrameworkInfo = getMainViewModel().getMainFrameworkInfo();
        final Function1<BaseResponse<List<? extends HomeListItem>>, Unit> function1 = new Function1<BaseResponse<List<? extends HomeListItem>>, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerHeaderDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$registerHeaderDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: MainFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$registerHeaderDataChange$1$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {528}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainFragment.kt\ncom/tmall/campus/home/main/ui/MainFragment$registerHeaderDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,652:1\n1#2:653\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<List<HomeListItem>> $response;
                int label;
                final /* synthetic */ MainFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(MainFragment mainFragment, BaseResponse<List<HomeListItem>> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = mainFragment;
                    this.$response = baseResponse;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$response, continuation);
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
                    String strName;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    ConstraintLayout constraintLayout = null;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopRefresh();
                        this.this$0.hideLoading();
                        BaseResponse<List<HomeListItem>> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            if (this.$response.getData() == null) {
                                return Unit.INSTANCE;
                            }
                            List<HomeListItem> data = this.$response.getData();
                            if (data != null) {
                                this.this$0.updateMainRecyclerView(data);
                            }
                            return Unit.INSTANCE;
                        }
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        MainViewModel mainViewModel = this.this$0.getMainViewModel();
                        this.label = 1;
                        obj = mainViewModel.hasCache(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        Logger logger = Logger.INSTANCE;
                        String webTitle = this.this$0.getWebTitle();
                        StringBuilder sb = new StringBuilder();
                        ErrorCode code = this.$response.getCode();
                        if (code == null || (strName = code.name()) == null) {
                            strName = "";
                        }
                        sb.append(strName);
                        sb.append(this.$response.getMessage());
                        logger.hitCache(webTitle, "mtop.tmall.kangaroo.core.service.route.FixResPageRecommend", sb.toString());
                        return Unit.INSTANCE;
                    }
                    ErrorCode code2 = this.$response.getCode();
                    if (code2 != null) {
                        MainFragment mainFragment = this.this$0;
                        ConstraintLayout constraintLayout2 = mainFragment.clTopView;
                        if (constraintLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clTopView");
                        } else {
                            constraintLayout = constraintLayout2;
                        }
                        constraintLayout.setBackgroundColor(-1);
                        mainFragment.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code2), ErrorCodeExtensionsKt.getErrorMsg(code2), ErrorCodeExtensionsKt.getErrorTip(code2), ErrorCodeExtensionsKt.enableRetry(code2));
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<List<? extends HomeListItem>> baseResponse) {
                invoke2((BaseResponse<List<HomeListItem>>) baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<List<HomeListItem>> baseResponse) {
                CoroutineExtensionsKt.launch$default(MainFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(MainFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        mainFrameworkInfo.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerHeaderDataChange$lambda$11(function1, obj);
            }
        });
    }

    public final void registerHomeTabSelected() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(HomeTabClickEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerHomeTabSelected$lambda$12(this.f$0, (HomeTabClickEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerHomeTabSelected$lambda$12(MainFragment this$0, HomeTabClickEvent homeTabClickEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clickHomeTab();
    }

    public final void registerHomeModuleEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(HomeModuleEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerHomeModuleEvent$lambda$13(this.f$0, (HomeModuleEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerHomeModuleEvent$lambda$13(MainFragment this$0, HomeModuleEvent homeModuleEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(homeModuleEvent.getModuleName(), HomeModuleType.TYPE_COMMODITY_MODULE.getModuleName())) {
            HomeParentRecyclerView homeParentRecyclerView = this$0.rvMain;
            if (homeParentRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvMain");
                homeParentRecyclerView = null;
            }
            homeParentRecyclerView.locateToCommodity();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$startWork$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$startWork$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223041(Continuation<? super C223041> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainFragment.this.new C223041(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(MainFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                MainViewModel mainViewModel = MainFragment.this.getMainViewModel();
                this.label = 1;
                if (mainViewModel.loadMainPageCache(this) == coroutine_suspended) {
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
            MainFragment mainFragment = MainFragment.this;
            this.label = 2;
            if (mainFragment.refresh(true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C223041(null), 2, (Object) null);
    }

    public final void stopRefresh() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = null;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        if (smartRefreshLayout.isRefreshing()) {
            SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
            if (smartRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                smartRefreshLayout2 = smartRefreshLayout3;
            }
            smartRefreshLayout2.finishRefresh();
        }
    }

    public final void updateMainRecyclerView(List<HomeListItem> data) {
        updateMemberCode();
        List<HomeListItem> listRemoveNormalBannerList = getMainRecyclerMapper().removeNormalBannerList(data);
        boolean zIsProductBannerListExit = getMainRecyclerMapper().isProductBannerListExit(data);
        View view = null;
        if (getMainRecyclerMapper().isBannerListNotExit(data)) {
            ConstraintLayout constraintLayout = this.clBgProductBanner;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
                constraintLayout = null;
            }
            ViewExtensionsKt.gone(constraintLayout);
            ConstraintLayout constraintLayout2 = this.clTopView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clTopView");
                constraintLayout2 = null;
            }
            constraintLayout2.setBackgroundColor(-1);
            FrameLayout frameLayout = this.flPullBackground;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flPullBackground");
            } else {
                view = frameLayout;
            }
            view.setBackgroundColor(-1);
        } else {
            ImageView imageView = this.ivMask;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMask");
                imageView = null;
            }
            imageView.setImageResource(zIsProductBannerListExit ? com.tmall.campus.p1499ui.R$drawable.ic_bg_bottommask : R$drawable.ic_top_thin_mask);
            ImageView imageView2 = this.ivMaskNext;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMaskNext");
                imageView2 = null;
            }
            imageView2.setImageResource(zIsProductBannerListExit ? com.tmall.campus.p1499ui.R$drawable.ic_bg_bottommask : R$drawable.ic_top_thin_mask);
            ConstraintLayout constraintLayout3 = this.clBgProductBanner;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clBgProductBanner");
            } else {
                view = constraintLayout3;
            }
            ViewExtensionsKt.visible(view);
            updateTopViewBG(Intrinsics.areEqual(this.isDown, Boolean.TRUE));
        }
        HomeItemListAdapter homeItemListAdapter = this.homeItemListAdapter;
        if (homeItemListAdapter != null) {
            homeItemListAdapter.setData(listRemoveNormalBannerList);
        }
    }

    public final void updateMemberCode() {
        String str = (String) KVPreferences.INSTANCE.get("home_member_code_info", "");
        TextView textView = null;
        FrameLayout frameLayout = null;
        if (StringsKt__StringsJVMKt.isBlank(str)) {
            FrameLayout frameLayout2 = this.flMemberView;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flMemberView");
                frameLayout2 = null;
            }
            ViewExtensionsKt.visible(frameLayout2);
            FrameLayout frameLayout3 = this.flMemberCode;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flMemberCode");
            } else {
                frameLayout = frameLayout3;
            }
            ViewExtensionsKt.gone(frameLayout);
            return;
        }
        FrameLayout frameLayout4 = this.flMemberCode;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMemberCode");
            frameLayout4 = null;
        }
        ViewExtensionsKt.visible(frameLayout4);
        FrameLayout frameLayout5 = this.flMemberView;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMemberView");
            frameLayout5 = null;
        }
        ViewExtensionsKt.gone(frameLayout5);
        TextView textView2 = this.tvTopMemberCode;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopMemberCode");
        } else {
            textView = textView2;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$clickHomeTab$1 */
    /* JADX INFO: compiled from: MainFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$clickHomeTab$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222841(Continuation<? super C222841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainFragment.this.new C222841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if ((MainFragment.this.scrollDy != null ? r3.intValue() : 0) <= MainFragment.this.iconChangeDistance) {
                    MainFragment.this.autoRefresh();
                } else {
                    HomeParentRecyclerView homeParentRecyclerView = MainFragment.this.rvMain;
                    if (homeParentRecyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvMain");
                        homeParentRecyclerView = null;
                    }
                    homeParentRecyclerView.smoothScrollToPosition(0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void clickHomeTab() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C222841(null), 2, (Object) null);
    }

    public static final void registerLatestVersionChange$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerLatestVersionChange() {
        MutableLiveData<String> latestVersionInfo = VersionManager.INSTANCE.getLatestVersionInfo();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.MainFragment.registerLatestVersionChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                Logger logger = Logger.INSTANCE;
                Logger.d$default(logger, "MainFragment", "latestVersionInfo observe: " + str, null, 4, null);
                if (VersionManager.INSTANCE.isLatestVersion()) {
                    Logger.d$default(logger, "MainFragment", "start refresh cause by latest version", null, 4, null);
                    CoroutineExtensionsKt.launch$default(MainFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(MainFragment.this, null), 2, (Object) null);
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.MainFragment$registerLatestVersionChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: MainFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.MainFragment$registerLatestVersionChange$1$1", m86453f = "MainFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ MainFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(MainFragment mainFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = mainFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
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
                        MainFragment mainFragment = this.this$0;
                        this.label = 1;
                        if (mainFragment.refresh(true, this) == coroutine_suspended) {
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
        };
        latestVersionInfo.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.MainFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainFragment.registerLatestVersionChange$lambda$14(function1, obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C222951 c222951;
        MainFragment mainFragment;
        if (continuation instanceof C222951) {
            c222951 = (C222951) continuation;
            int i = c222951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222951.label = i - Integer.MIN_VALUE;
            } else {
                c222951 = new C222951(continuation);
            }
        }
        Object campusInfoCache = c222951.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222951.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(campusInfoCache);
            MainViewModel mainViewModel = getMainViewModel();
            c222951.L$0 = this;
            c222951.label = 1;
            campusInfoCache = mainViewModel.getCampusInfoCache(c222951);
            if (campusInfoCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainFragment = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(campusInfoCache);
                return Unit.INSTANCE;
            }
            mainFragment = (MainFragment) c222951.L$0;
            ResultKt.throwOnFailure(campusInfoCache);
        }
        CampusInfo campusInfo = (CampusInfo) campusInfoCache;
        String id = campusInfo != null ? campusInfo.getId() : null;
        MainViewModel mainViewModel2 = mainFragment.getMainViewModel();
        c222951.L$0 = null;
        c222951.label = 2;
        if (mainViewModel2.refreshMainPageInfo(id, c222951) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            BrightnessUtils.INSTANCE.restoreLastBrightness(activity);
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, Intrinsics.areEqual(this.isDown, Boolean.TRUE));
        }
        updateTopViewBG(Intrinsics.areEqual(this.isDown, Boolean.TRUE));
        HomePopupManager.INSTANCE.showInsertAdCache();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_Home";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.baseapi.chain.InitTask
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object process(@NotNull Context context, @NotNull Continuation<? super Boolean> continuation) {
        C222941 c222941;
        if (continuation instanceof C222941) {
            c222941 = (C222941) continuation;
            int i = c222941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222941.label = i - Integer.MIN_VALUE;
            } else {
                c222941 = new C222941(continuation);
            }
        }
        Object obj = c222941.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) KVPreferences.INSTANCE.get("guided", Boxing.boxBoolean(false))).booleanValue()) {
                c222941.label = 1;
                if (processGuideDialogChain(c222941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(false);
    }
}
