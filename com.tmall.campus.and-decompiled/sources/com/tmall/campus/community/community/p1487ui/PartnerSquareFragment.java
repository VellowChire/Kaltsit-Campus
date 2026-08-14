package com.tmall.campus.community.community.p1487ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.CampusChangeEvent;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostTabType;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.CommunityExtensionsKt;
import com.tmall.campus.community.community.adapter.CommunityTaskHelper;
import com.tmall.campus.community.community.adapter.LBSPostFragmentAdapter;
import com.tmall.campus.community.community.widget.CommunityTabLayout;
import com.tmall.campus.community.community.widget.ImproveInfoBottomDialog;
import com.tmall.campus.community.community.widget.PublishProgressBar;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.StateView;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PartnerSquareFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001NB\u0005¢\u0006\u0002\u0010\u0003J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000201H\u0002J\b\u00103\u001a\u00020\u0007H\u0016J\b\u00104\u001a\u00020\u0005H\u0016J\b\u00105\u001a\u00020\u0000H\u0016J\b\u00106\u001a\u000201H\u0016J\b\u00107\u001a\u000201H\u0002J\u0010\u00108\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u001dH\u0016J\b\u0010<\u001a\u000201H\u0016J\b\u0010=\u001a\u000201H\u0016J\u0016\u0010>\u001a\u0002012\u0006\u0010?\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010@J\b\u0010A\u001a\u000201H\u0002J\b\u0010B\u001a\u000201H\u0002J\b\u0010C\u001a\u000201H\u0002J\b\u0010D\u001a\u000201H\u0002J\b\u0010E\u001a\u000201H\u0002J\u0010\u0010F\u001a\u0002012\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u000201H\u0002J\b\u0010J\u001a\u000201H\u0016J\u0010\u0010K\u001a\u0002012\u0006\u0010L\u001a\u00020MH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b,\u0010\u000eR\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/PartnerSquareFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/widget/StateView$Refresher;", "()V", "browseTaskId", "", "browseTime", "", "Ljava/lang/Integer;", "campusGuideShowJob", "Lkotlinx/coroutines/Job;", "childViewModel", "Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "getChildViewModel", "()Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "childViewModel$delegate", "Lkotlin/Lazy;", "fragmentAdapter", "Lcom/tmall/campus/community/community/adapter/LBSPostFragmentAdapter;", "guideCampusPopupWindow", "Landroid/widget/PopupWindow;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "inflater", "Landroid/view/LayoutInflater;", "isTaskStarted", "", "ivBg", "Landroid/widget/ImageView;", "locationList", "", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "mRootView", "Landroid/view/ViewGroup;", "publishProgressBar", "Lcom/tmall/campus/community/community/widget/PublishProgressBar;", "tabKey", "tabLocation", "Lcom/tmall/campus/community/community/widget/CommunityTabLayout;", "tabName", "viewModel", "getViewModel", "viewModel$delegate", "vpLbsPost", "Landroidx/viewpager2/widget/ViewPager2;", "afterPublishSuccess", "", "cancelPublish", "getFragmentLayoutId", "getPageName", "getPageObject", WeexContainerFragment.KEY_INIT_DATA, "initPublishProgressBar", "initView", "contentView", "Landroid/view/View;", "isSupportMultiPageEvent", MessageID.onPause, "onResume", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerCampusChange", "registerDataChange", "registerPublishResultListener", "retryPublish", "setUpTabLayout", "showGuideCampusPopup", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "showImproveInfoDialog", "startWork", "updateUI", "childCommunityPageInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPartnerSquareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerSquareFragment.kt\ncom/tmall/campus/community/community/ui/PartnerSquareFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,336:1\n1549#2:337\n1620#2,3:338\n350#2,7:341\n*S KotlinDebug\n*F\n+ 1 PartnerSquareFragment.kt\ncom/tmall/campus/community/community/ui/PartnerSquareFragment\n*L\n141#1:337\n141#1:338,3\n142#1:341,7\n*E\n"})
public final class PartnerSquareFragment extends BaseFragment implements StateView.Refresher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;

    @Nullable
    public Job campusGuideShowJob;

    @Nullable
    public LBSPostFragmentAdapter fragmentAdapter;

    @Nullable
    public PopupWindow guideCampusPopupWindow;
    public LayoutInflater inflater;
    public boolean isTaskStarted;
    public ImageView ivBg;

    @Nullable
    public ViewGroup mRootView;
    public PublishProgressBar publishProgressBar;

    @Nullable
    public String tabKey;
    public CommunityTabLayout tabLocation;

    @Nullable
    public String tabName;
    public ViewPager2 vpLbsPost;

    @NotNull
    public final List<FindPartnerResourceCode.LocationInfo> locationList = new ArrayList();

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy handler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommunityViewModel>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommunityViewModel invoke() {
            return (CommunityViewModel) new ViewModelProvider(this.this$0.requireParentFragment()).get(CommunityViewModel.class);
        }
    });

    /* JADX INFO: renamed from: childViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy childViewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommunityViewModel>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$childViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommunityViewModel invoke() {
            return (CommunityViewModel) new ViewModelProvider(this.this$0).get(CommunityViewModel.class);
        }
    });

    /* JADX INFO: compiled from: PartnerSquareFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PublishProcess.values().length];
            try {
                iArr[PublishProcess.PUBLISH_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PublishProcess.PUBLISH_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PublishProcess.PUBLISH_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PartnerSquareFragment$refresh$1 */
    /* JADX INFO: compiled from: PartnerSquareFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PartnerSquareFragment", m86453f = "PartnerSquareFragment.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_MAXDURATION, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216441(Continuation<? super C216441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartnerSquareFragment.this.refresh(false, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    public PartnerSquareFragment getPageObject() {
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public boolean isSupportMultiPageEvent() {
        return true;
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunityViewModel getViewModel() {
        return (CommunityViewModel) this.viewModel.getValue();
    }

    public final CommunityViewModel getChildViewModel() {
        return (CommunityViewModel) this.childViewModel.getValue();
    }

    /* JADX INFO: compiled from: PartnerSquareFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/PartnerSquareFragment$Companion;", "", "()V", "KEY_TAB_KEY", "", "KEY_TAB_NAME", "newInstance", "Lcom/tmall/campus/community/community/ui/PartnerSquareFragment;", "tabName", "tabKey", "browseTaskId", "browseTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/community/community/ui/PartnerSquareFragment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPartnerSquareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerSquareFragment.kt\ncom/tmall/campus/community/community/ui/PartnerSquareFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ PartnerSquareFragment newInstance$default(Companion companion, String str, String str2, String str3, Integer num, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                num = null;
            }
            return companion.newInstance(str, str2, str3, num);
        }

        @NotNull
        public final PartnerSquareFragment newInstance(@Nullable String tabName, @Nullable String tabKey, @Nullable String browseTaskId, @Nullable Integer browseTime) {
            PartnerSquareFragment partnerSquareFragment = new PartnerSquareFragment();
            Bundle bundle = new Bundle();
            if (tabName != null) {
                bundle.putString("tabName", tabName);
            }
            if (tabKey != null) {
                bundle.putString("tabKey", tabKey);
            }
            if (browseTaskId != null) {
                bundle.putString("browseTaskId", browseTaskId);
            }
            if (browseTime != null) {
                bundle.putInt("browseTime", browseTime.intValue());
            }
            partnerSquareFragment.setArguments(bundle);
            return partnerSquareFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_partner_square;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.tabName = arguments != null ? arguments.getString("tabName") : null;
        Bundle arguments2 = getArguments();
        this.tabKey = arguments2 != null ? arguments2.getString("tabKey") : null;
        Bundle arguments3 = getArguments();
        this.browseTaskId = arguments3 != null ? arguments3.getString("browseTaskId") : null;
        Bundle arguments4 = getArguments();
        this.browseTime = arguments4 != null ? Integer.valueOf(arguments4.getInt("browseTime")) : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contentView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.mRootView = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        View viewFindViewById = contentView.findViewById(R$id.tab_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tabLocation = (CommunityTabLayout) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.vp_lbs_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vpLbsPost = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.publish_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.publishProgressBar = (PublishProgressBar) viewFindViewById4;
        initPublishProgressBar();
        setUpTabLayout();
        registerPublishResultListener();
        registerDataChange();
        registerCampusChange();
    }

    public final void setUpTabLayout() {
        if (this.locationList.isEmpty()) {
            return;
        }
        CommunityTabLayout communityTabLayout = this.tabLocation;
        ViewPager2 viewPager2 = null;
        if (communityTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            communityTabLayout = null;
        }
        communityTabLayout.setTabContentList(this.locationList);
        communityTabLayout.setAppPage("Page_zdz_homepage");
        communityTabLayout.setOnTabReselected(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$setUpTabLayout$1$1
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
                ViewPager2 viewPager22 = this.this$0.vpLbsPost;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vpLbsPost");
                    viewPager22 = null;
                }
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager22, childFragmentManager);
                LBSPostFragment lBSPostFragment = currentFragment instanceof LBSPostFragment ? (LBSPostFragment) currentFragment : null;
                if (lBSPostFragment != null) {
                    lBSPostFragment.onTabReselected();
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        LBSPostFragmentAdapter lBSPostFragmentAdapter = new LBSPostFragmentAdapter(childFragmentManager, lifecycle);
        this.fragmentAdapter = lBSPostFragmentAdapter;
        lBSPostFragmentAdapter.setTabList(this.locationList);
        ViewPager2 viewPager22 = this.vpLbsPost;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpLbsPost");
            viewPager22 = null;
        }
        viewPager22.setAdapter(this.fragmentAdapter);
        ViewPager2 viewPager23 = this.vpLbsPost;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpLbsPost");
            viewPager23 = null;
        }
        viewPager23.setUserInputEnabled(false);
        CommunityTabLayout communityTabLayout2 = this.tabLocation;
        if (communityTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            communityTabLayout2 = null;
        }
        ViewPager2 viewPager24 = this.vpLbsPost;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpLbsPost");
            viewPager24 = null;
        }
        communityTabLayout2.setUpWithViewPager2(viewPager24);
        List<FindPartnerResourceCode.LocationInfo> list = this.locationList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FindPartnerResourceCode.LocationInfo) it.next()).getTabType());
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            Integer num = (Integer) it2.next();
            int type = PostTabType.FIND_TAB.getType();
            if (num != null && num.intValue() == type) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ViewPager2 viewPager25 = this.vpLbsPost;
            if (viewPager25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpLbsPost");
            } else {
                viewPager2 = viewPager25;
            }
            viewPager2.setCurrentItem(i, false);
        }
    }

    public final void initPublishProgressBar() {
        PublishProgressBar publishProgressBar = this.publishProgressBar;
        if (publishProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            publishProgressBar = null;
        }
        publishProgressBar.setOnCancelClick(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$initPublishProgressBar$1$1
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
                this.this$0.cancelPublish();
            }
        });
        publishProgressBar.setOnRetryClick(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$initPublishProgressBar$1$2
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
                this.this$0.retryPublish();
            }
        });
        publishProgressBar.setAfterSuccessListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$initPublishProgressBar$1$3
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
                this.this$0.afterPublishSuccess();
            }
        });
    }

    public final void cancelPublish() {
        if (FragmentExtensionsKt.isAlive(this)) {
            NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, null, Resource.getString(R$string.cancel_publish_post), null, null, 13, null);
            normalConfirmDialogNewInstance$default.setContentGravity(17);
            normalConfirmDialogNewInstance$default.setContentColor(R$color.color_191919);
            normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$cancelPublish$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        PublishProgressBar publishProgressBar = this.this$0.publishProgressBar;
                        if (publishProgressBar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                            publishProgressBar = null;
                        }
                        ViewExtensionsKt.gone(publishProgressBar);
                    }
                }
            });
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            normalConfirmDialogNewInstance$default.show(childFragmentManager, (String) null);
        }
    }

    public final void retryPublish() {
        AsyncPublishHelper.INSTANCE.retryPublish();
    }

    public final void afterPublishSuccess() {
        PublishProgressBar publishProgressBar = this.publishProgressBar;
        if (publishProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            publishProgressBar = null;
        }
        ViewExtensionsKt.gone(publishProgressBar);
    }

    public final void registerPublishResultListener() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PartnerSquareFragment.registerPublishResultListener$lambda$6(this.f$0, (PublishResultEvent) obj);
            }
        }, 2, null);
    }

    public static final void registerPublishResultListener$lambda$6(PartnerSquareFragment this$0, PublishResultEvent publishResultEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (FragmentExtensionsKt.isAlive(this$0)) {
            PublishProgressBar publishProgressBar = this$0.publishProgressBar;
            PublishProgressBar publishProgressBar2 = null;
            if (publishProgressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                publishProgressBar = null;
            }
            ViewExtensionsKt.visible(publishProgressBar);
            int i = WhenMappings.$EnumSwitchMapping$0[publishResultEvent.getPublishProcess().ordinal()];
            if (i == 1) {
                PublishProgressBar publishProgressBar3 = this$0.publishProgressBar;
                if (publishProgressBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                } else {
                    publishProgressBar2 = publishProgressBar3;
                }
                publishProgressBar2.showPublishStartUI();
                return;
            }
            if (i == 2) {
                PublishProgressBar publishProgressBar4 = this$0.publishProgressBar;
                if (publishProgressBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                } else {
                    publishProgressBar2 = publishProgressBar4;
                }
                Handler handler = this$0.getHandler();
                Intrinsics.checkNotNull(publishResultEvent);
                publishProgressBar2.setPublishResult(handler, publishResultEvent);
                this$0.showImproveInfoDialog();
                return;
            }
            if (i != 3) {
                return;
            }
            PublishProgressBar publishProgressBar5 = this$0.publishProgressBar;
            if (publishProgressBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            } else {
                publishProgressBar2 = publishProgressBar5;
            }
            Handler handler2 = this$0.getHandler();
            Intrinsics.checkNotNull(publishResultEvent);
            publishProgressBar2.setPublishResult(handler2, publishResultEvent);
        }
    }

    public final void showImproveInfoDialog() {
        if (FragmentExtensionsKt.isAlive(this) && !UserCenter.INSTANCE.isInfoCompleted()) {
            PostUtils postUtils = PostUtils.INSTANCE;
            if (!postUtils.hasAlreadyShowInfoDialog() && postUtils.getPublishedPostCount() == 1) {
                ImproveInfoBottomDialog improveInfoBottomDialogNewInstance = ImproveInfoBottomDialog.INSTANCE.newInstance();
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                improveInfoBottomDialogNewInstance.show(childFragmentManager, (String) null);
                KVPreferences.INSTANCE.put("already_show_info_dialog", Boolean.TRUE);
            }
        }
    }

    public static final void registerDataChange$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerDataChange() {
        MutableLiveData<BaseResponse<FindPartnerResourceCode>> innerPageCommunityInfo = getViewModel().getInnerPageCommunityInfo();
        final Function1<BaseResponse<FindPartnerResourceCode>, Unit> function1 = new Function1<BaseResponse<FindPartnerResourceCode>, Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PartnerSquareFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: PartnerSquareFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PartnerSquareFragment$registerDataChange$1$1", m86453f = "PartnerSquareFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<FindPartnerResourceCode> $response;
                int label;
                final /* synthetic */ PartnerSquareFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<FindPartnerResourceCode> baseResponse, PartnerSquareFragment partnerSquareFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = partnerSquareFragment;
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
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BaseResponse<FindPartnerResourceCode> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful() && this.$response.getData() != null) {
                        FindPartnerResourceCode data = this.$response.getData();
                        if (data != null) {
                            PartnerSquareFragment partnerSquareFragment = this.this$0;
                            if (partnerSquareFragment.locationList.isEmpty()) {
                                return Unit.INSTANCE;
                            }
                            partnerSquareFragment.updateUI(data);
                        }
                    } else {
                        this.this$0.hideLoading();
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<FindPartnerResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<FindPartnerResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default(PartnerSquareFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(baseResponse, PartnerSquareFragment.this, null), 2, (Object) null);
            }
        };
        innerPageCommunityInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PartnerSquareFragment.registerDataChange$lambda$7(function1, obj);
            }
        });
        MutableLiveData<String> partnerSquareBackground = getViewModel().getPartnerSquareBackground();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment.registerDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (str == null) {
                    return;
                }
                ImageView imageView = PartnerSquareFragment.this.ivBg;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView = null;
                }
                ImageViewExtensionsKt.load(imageView, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R.color.transparent, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        };
        partnerSquareBackground.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PartnerSquareFragment.registerDataChange$lambda$8(function12, obj);
            }
        });
        MutableLiveData<BaseResponse<FindPartnerResourceCode>> innerPageCommunityInfo2 = getChildViewModel().getInnerPageCommunityInfo();
        final Function1<BaseResponse<FindPartnerResourceCode>, Unit> function13 = new Function1<BaseResponse<FindPartnerResourceCode>, Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment.registerDataChange.3
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PartnerSquareFragment$registerDataChange$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: PartnerSquareFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PartnerSquareFragment$registerDataChange$3$1", m86453f = "PartnerSquareFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nPartnerSquareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerSquareFragment.kt\ncom/tmall/campus/community/community/ui/PartnerSquareFragment$registerDataChange$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<FindPartnerResourceCode> $response;
                int label;
                final /* synthetic */ PartnerSquareFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PartnerSquareFragment partnerSquareFragment, BaseResponse<FindPartnerResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = partnerSquareFragment;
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
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.hideLoading();
                    BaseResponse<FindPartnerResourceCode> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (!baseResponse.getIsSuccessful() || this.$response.getData() == null) {
                        if ((!this.this$0.locationList.isEmpty()) && this.this$0.getViewModel().hasPostCache(Boxing.boxInt(PostTabType.FIND_TAB.getType()))) {
                            return Unit.INSTANCE;
                        }
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        ErrorCode code = this.$response.getCode();
                        if (code != null) {
                            this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), true);
                        }
                    } else {
                        FindPartnerResourceCode data = this.$response.getData();
                        if (data != null) {
                            this.this$0.updateUI(data);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<FindPartnerResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<FindPartnerResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default(PartnerSquareFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(PartnerSquareFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        innerPageCommunityInfo2.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PartnerSquareFragment.registerDataChange$lambda$9(function13, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerCampusChange() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PartnerSquareFragment.registerCampusChange$lambda$10(this.f$0, (CampusChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerCampusChange$lambda$10(PartnerSquareFragment this$0, CampusChangeEvent campusChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new PartnerSquareFragment$registerCampusChange$1$1(this$0, null), 2, (Object) null);
    }

    public final void updateUI(FindPartnerResourceCode childCommunityPageInfo) {
        if (Intrinsics.areEqual(CommunityExtensionsKt.getLocationList(childCommunityPageInfo), this.locationList)) {
            return;
        }
        this.locationList.clear();
        this.locationList.addAll(CommunityExtensionsKt.getLocationList(childCommunityPageInfo));
        setUpTabLayout();
    }

    public final void showGuideCampusPopup(final Context context) {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(R$layout.popup_guide_choose_campus, this.mRootView, false);
        PopupWindow popupWindow = new PopupWindow(context);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setContentView(viewInflate);
        popupWindow.setWidth(-1);
        this.guideCampusPopupWindow = popupWindow;
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate.findViewById(R$id.cl_choose);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.fl_cancel);
        Intrinsics.checkNotNull(constraintLayout);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$showGuideCampusPopup$2$1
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
                DRouter.build("/school/choose").start(context);
                PopupWindow popupWindow2 = this.guideCampusPopupWindow;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
            }
        });
        Intrinsics.checkNotNull(frameLayout);
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PartnerSquareFragment$showGuideCampusPopup$2$2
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
                PopupWindow popupWindow2 = this.this$0.guideCampusPopupWindow;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
            }
        });
        int dimens = (int) Resource.getDimens(R$dimen.dp_60);
        PopupWindow popupWindow2 = this.guideCampusPopupWindow;
        if (popupWindow2 != null) {
            popupWindow2.showAtLocation(this.mRootView, 80, 0, dimens);
        }
        KVPreferences.INSTANCE.put("already_show_campus_guide", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PartnerSquareFragment$startWork$1 */
    /* JADX INFO: compiled from: PartnerSquareFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PartnerSquareFragment$startWork$1", m86453f = "PartnerSquareFragment.kt", m86454i = {}, m86455l = {299}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216481(Continuation<? super C216481> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerSquareFragment.this.new C216481(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PartnerSquareFragment partnerSquareFragment = PartnerSquareFragment.this;
                this.label = 1;
                if (partnerSquareFragment.refresh(true, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216481(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        Integer num;
        Job job;
        super.onResume();
        if (SchoolUtils.INSTANCE.getCampusId() == null && !CommunityUtils.INSTANCE.hasAlreadyShowCampusGuide() && ((job = this.campusGuideShowJob) == null || (job != null && job.isCancelled()))) {
            this.campusGuideShowJob = CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216431(null), 2, (Object) null);
        }
        String str = this.browseTaskId;
        if (str == null || (num = this.browseTime) == null || this.isTaskStarted) {
            return;
        }
        onBrowseTaskStart(str, num);
        this.isTaskStarted = true;
        CommunityTaskHelper.INSTANCE.clearTask();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PartnerSquareFragment$onResume$1 */
    /* JADX INFO: compiled from: PartnerSquareFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PartnerSquareFragment$onResume$1", m86453f = "PartnerSquareFragment.kt", m86454i = {}, m86455l = {307}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPartnerSquareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerSquareFragment.kt\ncom/tmall/campus/community/community/ui/PartnerSquareFragment$onResume$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
    public static final class C216431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216431(Continuation<? super C216431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerSquareFragment.this.new C216431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Context context = PartnerSquareFragment.this.getContext();
            if (context != null) {
                PartnerSquareFragment.this.showGuideCampusPopup(context);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Job job = this.campusGuideShowJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        PopupWindow popupWindow = this.guideCampusPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.guideCampusPopupWindow = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C216441 c216441;
        PartnerSquareFragment partnerSquareFragment;
        if (continuation instanceof C216441) {
            c216441 = (C216441) continuation;
            int i = c216441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216441.label = i - Integer.MIN_VALUE;
            } else {
                c216441 = new C216441(continuation);
            }
        }
        Object obj = c216441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LoadingExtensionsKt.showCommunityLoading(this);
            CommunityViewModel viewModel = getViewModel();
            c216441.L$0 = this;
            c216441.label = 1;
            if (viewModel.getPartnerSquareBackground(c216441) == coroutine_suspended) {
                return coroutine_suspended;
            }
            partnerSquareFragment = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            partnerSquareFragment = (PartnerSquareFragment) c216441.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CommunityViewModel childViewModel = partnerSquareFragment.getChildViewModel();
        PostTabType postTabType = PostTabType.FIND_TAB;
        c216441.L$0 = null;
        c216441.label = 2;
        if (childViewModel.refreshChildCommunityPage(postTabType, 1, 10, c216441) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        StringBuilder sb = new StringBuilder();
        sb.append("page_community_tab_");
        String str = this.tabKey;
        sb.append((str == null || StringsKt__StringsJVMKt.isBlank(str)) ? "" : this.tabKey);
        return sb.toString();
    }
}
