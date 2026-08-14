package com.tmall.campus.community.topic.detail;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.google.android.material.appbar.AppBarLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.CommunityExtensionsKt;
import com.tmall.campus.community.community.widget.CommunityTabLayout;
import com.tmall.campus.community.community.widget.ImproveInfoBottomDialog;
import com.tmall.campus.community.community.widget.PublishProgressBar;
import com.tmall.campus.community.post.ShadowExtensionsKt;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.p1489ui.PublishChoiceDialog;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.community.topic.adapter.TopicDetailFragmentAdapter;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/topic/detail")
@Metadata(m86442d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 r2\u00020\u0001:\u0001rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010F\u001a\u00020GH\u0002J\b\u0010H\u001a\u00020GH\u0002J\b\u0010I\u001a\u00020\u0006H\u0016J\b\u0010J\u001a\u00020'H\u0016J\u0010\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020GH\u0016J\b\u0010O\u001a\u00020GH\u0002J\b\u0010P\u001a\u00020GH\u0002J\b\u0010Q\u001a\u00020GH\u0016J\b\u0010R\u001a\u00020GH\u0002J\u0018\u0010S\u001a\u00020G2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020'H\u0002J\u0016\u0010W\u001a\u00020G2\u0006\u0010X\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010YJ\b\u0010Z\u001a\u00020GH\u0002J\b\u0010[\u001a\u00020GH\u0002J\b\u0010\\\u001a\u00020GH\u0002J$\u0010]\u001a\u00020G2\u0006\u0010^\u001a\u00020_2\b\u0010`\u001a\u0004\u0018\u00010'2\b\u0010a\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010b\u001a\u00020G2\u0006\u0010c\u001a\u00020\u001aH\u0002J\u0010\u0010d\u001a\u00020G2\u0006\u0010e\u001a\u00020\u001cH\u0002J\u0010\u0010f\u001a\u00020G2\u0006\u0010c\u001a\u00020\u001aH\u0002J\u0010\u0010g\u001a\u00020G2\u0006\u0010c\u001a\u00020\u001aH\u0002J\u0010\u0010h\u001a\u00020G2\u0006\u0010c\u001a\u00020\u001aH\u0002J\b\u0010i\u001a\u00020GH\u0002J\u0010\u0010j\u001a\u00020G2\u0006\u0010k\u001a\u00020lH\u0002J\b\u0010m\u001a\u00020GH\u0016J\u0010\u0010n\u001a\u00020G2\u0006\u0010o\u001a\u00020\u0006H\u0002J\u0010\u0010p\u001a\u00020G2\u0006\u0010o\u001a\u00020\u0006H\u0002J\u0010\u0010q\u001a\u00020G2\u0006\u0010^\u001a\u00020_H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010(\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010?\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0018\u001a\u0004\bA\u0010BR\u000e\u0010D\u001a\u00020EX\u0082.¢\u0006\u0002\n\u0000¨\u0006s"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "bgDefaultHeight", "", "bgNormalHeight", "clDefTopic", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clDefTopicGather", "clDefTopicTitle", "clDefTopicTopMargin", "clMask", "clTopic", "clTopicGather", "clTopicTitle", "fragmentAdapter", "Lcom/tmall/campus/community/topic/adapter/TopicDetailFragmentAdapter;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "hotTopic", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "isOfficial", "", "ivBack", "Landroid/widget/ImageView;", "ivBg", "ivDefEye", "ivDefWellLabel", "ivEye", "ivPublish", "ivTopicBack", "ivWellLabel", "lastBgUrl", "", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "publishProgressBar", "Lcom/tmall/campus/community/community/widget/PublishProgressBar;", "tabLocation", "Lcom/tmall/campus/community/community/widget/CommunityTabLayout;", "toolBarDefaultHeight", "toolBarNormalHeight", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "topicId", "tvDefTitle", "Landroid/widget/TextView;", "tvDefTopicContent", "tvDefTopicGather", "tvTitle", "tvTopicContent", "tvTopicGather", "tvTopicTitle", "upOffset", "viewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel$delegate", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "afterPublishSuccess", "", "cancelPublish", "getLayoutId", "getTrackPageName", "handleTopicTitleBar", "alphaValue", "", WeexContainerFragment.KEY_INIT_DATA, "initListener", "initPublishProgressBar", "initView", "initViewPager", "navigate", AtomString.ATOM_EXT_context, "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerPageDataChange", "registerPublishResultListener", "retryPublish", "setBackground", "data", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "backgroundPic", "backgroundPicJumpUrl", "setImageResource", "topicInfo", "setStatusBar", "isDark", "setTopicDesColor", "setTopicGatherColor", "setTopicTitleColor", "showImproveInfoDialog", "showPublishChoice", "activity", "Landroidx/fragment/app/FragmentActivity;", "startWork", "updateTitleBarAlpha", TypedValues.CycleType.S_WAVE_OFFSET, "updateTopicDetailBg", "updateUI", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/TopicDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
public final class TopicDetailActivity extends BaseActivity {
    public AppBarLayout appBarLayout;
    public ConstraintLayout clDefTopic;
    public ConstraintLayout clDefTopicGather;
    public ConstraintLayout clDefTopicTitle;
    public ConstraintLayout clMask;
    public ConstraintLayout clTopic;
    public ConstraintLayout clTopicGather;
    public ConstraintLayout clTopicTitle;
    public TopicDetailFragmentAdapter fragmentAdapter;

    @Nullable
    public HotTopic hotTopic;
    public boolean isOfficial;
    public ImageView ivBack;
    public ImageView ivBg;
    public ImageView ivDefEye;
    public ImageView ivDefWellLabel;
    public ImageView ivEye;
    public ImageView ivPublish;
    public ImageView ivTopicBack;
    public ImageView ivWellLabel;

    @Nullable
    public String lastBgUrl;
    public PublishProgressBar publishProgressBar;
    public CommunityTabLayout tabLocation;
    public Toolbar toolbar;

    @Nullable
    public String topicId;
    public TextView tvDefTitle;
    public TextView tvDefTopicContent;
    public TextView tvDefTopicGather;
    public TextView tvTitle;
    public TextView tvTopicContent;
    public TextView tvTopicGather;
    public TextView tvTopicTitle;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TopicDetailViewModel invoke() {
            return (TopicDetailViewModel) new ViewModelProvider(this.this$0).get(TopicDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy handler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });
    public int upOffset = (int) Resource.getDimens(R$dimen.dp_91);
    public final int toolBarNormalHeight = (int) Resource.getDimens(R$dimen.dp_182);
    public int toolBarDefaultHeight = (int) Resource.getDimens(R$dimen.dp_119);
    public final int bgNormalHeight = (int) Resource.getDimens(R$dimen.dp_290);
    public final int bgDefaultHeight = (int) Resource.getDimens(R$dimen.dp_240);
    public int clDefTopicTopMargin = (int) Resource.getDimens(R$dimen.dp_105);

    /* JADX INFO: compiled from: TopicDetailActivity.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public final TopicDetailViewModel getViewModel() {
        return (TopicDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_topic_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        if (getIntent().hasExtra("topicId")) {
            this.topicId = getIntent().getStringExtra("topicId");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        ActionBar supportActionBar;
        View viewFindViewById = findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.appbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.appBarLayout = (AppBarLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.toolbar = (Toolbar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.cl_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clTopic = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.cl_def_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.clDefTopic = (ConstraintLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_topic_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivTopicBack = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.cl_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.clMask = (ConstraintLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.iv_publish);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivPublish = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.tv_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvTopicTitle = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.tab_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tabLocation = (CommunityTabLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.publish_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.publishProgressBar = (PublishProgressBar) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.cl_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.clTopicTitle = (ConstraintLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.cl_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.clTopicGather = (ConstraintLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.tv_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvTopicGather = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.tv_topic_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.tvTopicContent = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.iv_well_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivWellLabel = (ImageView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.iv_eye);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.ivEye = (ImageView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.cl_def_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.clDefTopicTitle = (ConstraintLayout) viewFindViewById21;
        View viewFindViewById22 = findViewById(R$id.cl_def_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.clDefTopicGather = (ConstraintLayout) viewFindViewById22;
        View viewFindViewById23 = findViewById(R$id.tv_def_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.tvDefTitle = (TextView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R$id.tv_def_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.tvDefTopicGather = (TextView) viewFindViewById24;
        View viewFindViewById25 = findViewById(R$id.tv_def_topic_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.tvDefTopicContent = (TextView) viewFindViewById25;
        View viewFindViewById26 = findViewById(R$id.iv_def_well_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.ivDefWellLabel = (ImageView) viewFindViewById26;
        View viewFindViewById27 = findViewById(R$id.iv_def_eye);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.ivDefEye = (ImageView) viewFindViewById27;
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.setTitle("");
        }
        setStatusBar(true);
        initViewPager();
        initListener();
        initPublishProgressBar();
        registerPublishResultListener();
        registerPageDataChange();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailActivity$startWork$1 */
    /* JADX INFO: compiled from: TopicDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailActivity$startWork$1", m86453f = "TopicDetailActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/TopicDetailActivity$startWork$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
    public static final class C219231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219231(Continuation<? super C219231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailActivity.this.new C219231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingExtensionsKt.showCommunityLoading$default(TopicDetailActivity.this, null, 1, null);
                String str = TopicDetailActivity.this.topicId;
                if (str != null) {
                    TopicDetailActivity.this.getViewModel().loadFirstTopicDetailCache(str);
                }
                TopicDetailActivity topicDetailActivity = TopicDetailActivity.this;
                this.label = 1;
                if (topicDetailActivity.refresh(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C219231(null), 2, (Object) null);
    }

    public final void setStatusBar(boolean isDark) {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, isDark);
    }

    private final void initViewPager() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new TopicDetailFragmentAdapter(supportFragmentManager, lifecycle, this.topicId);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        TopicDetailFragmentAdapter topicDetailFragmentAdapter = this.fragmentAdapter;
        if (topicDetailFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            topicDetailFragmentAdapter = null;
        }
        viewPager2.setAdapter(topicDetailFragmentAdapter);
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        viewPager23.setUserInputEnabled(true);
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.setCurrentItem(0, false);
    }

    private final void initListener() {
        AppBarLayout appBarLayout = this.appBarLayout;
        ConstraintLayout constraintLayout = null;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$$ExternalSyntheticLambda2
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                TopicDetailActivity.initListener$lambda$0(this.f$0, appBarLayout2, i);
            }
        });
        ImageView imageView = this.ivTopicBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopicBack");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.initListener.2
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
                TopicDetailActivity.this.finish();
            }
        });
        ImageView imageView2 = this.ivBack;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.initListener.3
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
                TopicDetailActivity.this.finish();
            }
        });
        ImageView imageView3 = this.ivPublish;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.initListener.4
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailActivity$initListener$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: TopicDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailActivity$initListener$4$1", m86453f = "TopicDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/TopicDetailActivity$initListener$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,559:1\n1#2:560\n29#3:561\n*S KotlinDebug\n*F\n+ 1 TopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/TopicDetailActivity$initListener$4$1\n*L\n224#1:561\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ TopicDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TopicDetailActivity topicDetailActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = topicDetailActivity;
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

                /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Logger logger = Logger.INSTANCE;
                    String block = BlockEnum.COMMUNITY_PUBLISH_BUTTON.getBlock();
                    HotTopic hotTopic = this.this$0.hotTopic;
                    logger.viewClick("page_topic_detail", block, hotTopic != null ? UTDataUtil.INSTANCE.getArgsData(null, hotTopic) : null);
                    HotTopic hotTopic2 = this.this$0.hotTopic;
                    String buttonIcon = hotTopic2 != null ? hotTopic2.getButtonIcon() : null;
                    if (buttonIcon != null && !StringsKt__StringsJVMKt.isBlank(buttonIcon)) {
                        HotTopic hotTopic3 = this.this$0.hotTopic;
                        String buttonJumpUrl = hotTopic3 != null ? hotTopic3.getButtonJumpUrl() : null;
                        if (buttonJumpUrl != null && !StringsKt__StringsJVMKt.isBlank(buttonJumpUrl)) {
                            INavigator navigator = this.this$0.getNavigator();
                            if (navigator != null) {
                                TopicDetailActivity topicDetailActivity = this.this$0;
                                HotTopic hotTopic4 = topicDetailActivity.hotTopic;
                                String buttonJumpUrl2 = hotTopic4 != null ? hotTopic4.getButtonJumpUrl() : null;
                                Intrinsics.checkNotNull(buttonJumpUrl2);
                                Uri uri = Uri.parse(buttonJumpUrl2);
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                navigator.openPage(topicDetailActivity, uri);
                            }
                        }
                    } else {
                        TopicDetailActivity topicDetailActivity2 = this.this$0;
                        topicDetailActivity2.showPublishChoice(topicDetailActivity2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) TopicDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(TopicDetailActivity.this, null), 2, (Object) null);
            }
        });
        ConstraintLayout constraintLayout2 = this.clMask;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMask");
        } else {
            constraintLayout = constraintLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.initListener.5
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
    }

    public static final void initListener$lambda$0(TopicDetailActivity this$0, AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateTopicDetailBg(i);
        this$0.updateTitleBarAlpha(i);
    }

    public final void showPublishChoice(final FragmentActivity activity) {
        PublishChoiceDialog publishChoiceDialogNewInstance = PublishChoiceDialog.INSTANCE.newInstance();
        publishChoiceDialogNewInstance.setOnDialogDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$showPublishChoice$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                if (bool != null) {
                    TopicDetailActivity topicDetailActivity = this.this$0;
                    FragmentActivity fragmentActivity = activity;
                    if (bool.booleanValue()) {
                        HotTopic hotTopic = topicDetailActivity.hotTopic;
                        PostUtils.INSTANCE.openPostPage(topicDetailActivity, new PublishConfig.Builder().setTopicList(hotTopic != null ? CollectionsKt__CollectionsJVMKt.listOf(new ConfigInfo.TopicInfo(hotTopic.getTopicId(), hotTopic.getTopicName(), Boolean.TRUE)) : null).setBackToMainPage(true).build());
                    } else {
                        PostUtils.INSTANCE.openTradePostPage(fragmentActivity);
                    }
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        publishChoiceDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void updateTopicDetailBg(int offset) {
        ImageView imageView = this.ivBg;
        ConstraintLayout constraintLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = offset;
        ImageView imageView2 = this.ivBg;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView2 = null;
        }
        imageView2.setLayoutParams(layoutParams2);
        if (this.isOfficial) {
            return;
        }
        ConstraintLayout constraintLayout2 = this.clDefTopic;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = this.clDefTopicTopMargin + offset;
        ConstraintLayout constraintLayout3 = this.clDefTopic;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
        } else {
            constraintLayout = constraintLayout3;
        }
        constraintLayout.setLayoutParams(layoutParams4);
    }

    public final void updateTitleBarAlpha(int offset) {
        try {
            ConstraintLayout constraintLayout = null;
            if (!this.isOfficial) {
                if (Math.abs(offset) != 0) {
                    ConstraintLayout constraintLayout2 = this.clMask;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clMask");
                        constraintLayout2 = null;
                    }
                    ViewExtensionsKt.visible(constraintLayout2);
                    ImageView imageView = this.ivBack;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                        imageView = null;
                    }
                    ViewExtensionsKt.invisible(imageView);
                    float fAbs = Math.abs(offset) / this.upOffset;
                    ConstraintLayout constraintLayout3 = this.clMask;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clMask");
                    } else {
                        constraintLayout = constraintLayout3;
                    }
                    constraintLayout.setAlpha(fAbs);
                    handleTopicTitleBar(fAbs);
                    return;
                }
                ConstraintLayout constraintLayout4 = this.clMask;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                } else {
                    constraintLayout = constraintLayout4;
                }
                ViewExtensionsKt.gone(constraintLayout);
                return;
            }
            if (Math.abs(offset) >= this.upOffset) {
                ConstraintLayout constraintLayout5 = this.clMask;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                    constraintLayout5 = null;
                }
                ViewExtensionsKt.visible(constraintLayout5);
                ImageView imageView2 = this.ivBack;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                    imageView2 = null;
                }
                ViewExtensionsKt.invisible(imageView2);
                int iAbs = Math.abs(offset);
                float f = (iAbs - r0) / this.upOffset;
                ConstraintLayout constraintLayout6 = this.clMask;
                if (constraintLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMask");
                } else {
                    constraintLayout = constraintLayout6;
                }
                constraintLayout.setAlpha(f);
                handleTopicTitleBar(f);
                return;
            }
            ConstraintLayout constraintLayout7 = this.clMask;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clMask");
            } else {
                constraintLayout = constraintLayout7;
            }
            ViewExtensionsKt.gone(constraintLayout);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void handleTopicTitleBar(float alphaValue) {
        CommunityTabLayout communityTabLayout = null;
        if (alphaValue >= 1.0f) {
            ImageView imageView = this.ivTopicBack;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTopicBack");
                imageView = null;
            }
            ViewExtensionsKt.gone(imageView);
            ImageView imageView2 = this.ivBack;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            CommunityTabLayout communityTabLayout2 = this.tabLocation;
            if (communityTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
            } else {
                communityTabLayout = communityTabLayout2;
            }
            communityTabLayout.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(R$color.white)));
            return;
        }
        ImageView imageView3 = this.ivTopicBack;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopicBack");
            imageView3 = null;
        }
        ViewExtensionsKt.visible(imageView3);
        ImageView imageView4 = this.ivBack;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView4 = null;
        }
        ViewExtensionsKt.invisible(imageView4);
        CommunityTabLayout communityTabLayout3 = this.tabLocation;
        if (communityTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
        } else {
            communityTabLayout = communityTabLayout3;
        }
        communityTabLayout.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_tab_community));
    }

    public static final void registerPageDataChange$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerPageDataChange() {
        MutableLiveData<BaseResponse<TopicResourceCode>> topicDetailInfo = getViewModel().getTopicDetailInfo();
        final Function1<BaseResponse<TopicResourceCode>, Unit> function1 = new Function1<BaseResponse<TopicResourceCode>, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.registerPageDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailActivity$registerPageDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: TopicDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailActivity$registerPageDataChange$1$1", m86453f = "TopicDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nTopicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailActivity.kt\ncom/tmall/campus/community/topic/detail/TopicDetailActivity$registerPageDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<TopicResourceCode> $response;
                int label;
                final /* synthetic */ TopicDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TopicDetailActivity topicDetailActivity, BaseResponse<TopicResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = topicDetailActivity;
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
                    BaseResponse<TopicResourceCode> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful()) {
                        if (this.$response.getData() == null) {
                            return Unit.INSTANCE;
                        }
                        TopicResourceCode data = this.$response.getData();
                        if (data != null) {
                            this.this$0.updateUI(data);
                        }
                    } else {
                        String message = this.$response.getMessage();
                        ImageView imageView = null;
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        if (!this.this$0.getViewModel().isFirstPage() || this.this$0.getViewModel().getIsRefreshing() || this.this$0.getViewModel().hasCache(this.this$0.topicId)) {
                            return Unit.INSTANCE;
                        }
                        ErrorCode code = this.$response.getCode();
                        if (code != null) {
                            TopicDetailActivity topicDetailActivity = this.this$0;
                            ImageView imageView2 = topicDetailActivity.ivPublish;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
                            } else {
                                imageView = imageView2;
                            }
                            ViewExtensionsKt.gone(imageView);
                            topicDetailActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), true);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<TopicResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<TopicResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) TopicDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(TopicDetailActivity.this, baseResponse, null), 2, (Object) null);
            }
        };
        topicDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailActivity.registerPageDataChange$lambda$2(function1, obj);
            }
        });
    }

    public final void updateUI(TopicResourceCode data) {
        ImageView imageView;
        this.hotTopic = data.getTopic();
        ImageView imageView2 = this.ivPublish;
        ImageView imageView3 = null;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        FindPartnerResourceCode postTabVO = data.getPostTabVO();
        if (postTabVO != null) {
            CommunityTabLayout communityTabLayout = this.tabLocation;
            if (communityTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
                communityTabLayout = null;
            }
            communityTabLayout.setTabContentList(CommunityExtensionsKt.getLocationList(postTabVO));
            TopicDetailFragmentAdapter topicDetailFragmentAdapter = this.fragmentAdapter;
            if (topicDetailFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                topicDetailFragmentAdapter = null;
            }
            topicDetailFragmentAdapter.setData(CommunityExtensionsKt.getLocationList(postTabVO));
            CommunityTabLayout communityTabLayout2 = this.tabLocation;
            if (communityTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
                communityTabLayout2 = null;
            }
            communityTabLayout2.setAppPage("page_topic_detail");
            CommunityTabLayout communityTabLayout3 = this.tabLocation;
            if (communityTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
                communityTabLayout3 = null;
            }
            ViewPager2 viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            communityTabLayout3.setUpWithViewPager2(viewPager2);
        }
        HotTopic topic = data.getTopic();
        if (topic != null) {
            setImageResource(topic);
            String topicName = topic.getTopicName();
            if (topicName != null && !StringsKt__StringsJVMKt.isBlank(topicName)) {
                ConstraintLayout constraintLayout = this.clTopicTitle;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicTitle");
                    constraintLayout = null;
                }
                ViewExtensionsKt.visible(constraintLayout);
                ConstraintLayout constraintLayout2 = this.clDefTopicTitle;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopicTitle");
                    constraintLayout2 = null;
                }
                ViewExtensionsKt.visible(constraintLayout2);
                TextView textView = this.tvTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView = null;
                }
                textView.setText(topic.getTopicName());
                TextView textView2 = this.tvDefTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDefTitle");
                    textView2 = null;
                }
                textView2.setText(topic.getTopicName());
                TextView textView3 = this.tvTopicTitle;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
                    textView3 = null;
                }
                textView3.setText(topic.getTopicName());
                setTopicTitleColor(topic);
                TextView textView4 = this.tvTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView4 = null;
                }
                ShadowExtensionsKt.setShadow(textView4);
            } else {
                ConstraintLayout constraintLayout3 = this.clTopicTitle;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicTitle");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.gone(constraintLayout3);
                ConstraintLayout constraintLayout4 = this.clDefTopicTitle;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopicTitle");
                    constraintLayout4 = null;
                }
                ViewExtensionsKt.gone(constraintLayout4);
            }
            String description = topic.getDescription();
            if (description != null && !StringsKt__StringsJVMKt.isBlank(description)) {
                TextView textView5 = this.tvTopicContent;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView5 = null;
                }
                ViewExtensionsKt.visible(textView5);
                TextView textView6 = this.tvDefTopicContent;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicContent");
                    textView6 = null;
                }
                ViewExtensionsKt.visible(textView6);
                TextView textView7 = this.tvTopicContent;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView7 = null;
                }
                textView7.setText(topic.getDescription());
                TextView textView8 = this.tvDefTopicContent;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicContent");
                    textView8 = null;
                }
                textView8.setText(topic.getDescription());
                setTopicDesColor(topic);
                TextView textView9 = this.tvTopicContent;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView9 = null;
                }
                ShadowExtensionsKt.setShadow(textView9);
            } else {
                TextView textView10 = this.tvTopicContent;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView10 = null;
                }
                ViewExtensionsKt.gone(textView10);
                TextView textView11 = this.tvDefTopicContent;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicContent");
                    textView11 = null;
                }
                ViewExtensionsKt.gone(textView11);
            }
            String pv = topic.getPv();
            Integer intOrNull = pv != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(pv) : null;
            String pv2 = topic.getPv();
            if (pv2 != null && !StringsKt__StringsJVMKt.isBlank(pv2) && intOrNull != null) {
                ConstraintLayout constraintLayout5 = this.clTopicGather;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicGather");
                    constraintLayout5 = null;
                }
                ViewExtensionsKt.visible(constraintLayout5);
                ConstraintLayout constraintLayout6 = this.clDefTopicGather;
                if (constraintLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopicGather");
                    constraintLayout6 = null;
                }
                ViewExtensionsKt.visible(constraintLayout6);
                String viewCount = PostUtils.INSTANCE.formatViewCount(intOrNull.intValue());
                TextView textView12 = this.tvTopicGather;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
                    textView12 = null;
                }
                textView12.setText(viewCount);
                TextView textView13 = this.tvDefTopicGather;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicGather");
                    textView13 = null;
                }
                textView13.setText(viewCount);
                setTopicGatherColor(topic);
                TextView textView14 = this.tvTopicGather;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
                    textView14 = null;
                }
                ShadowExtensionsKt.setShadow(textView14);
            } else {
                ConstraintLayout constraintLayout7 = this.clTopicGather;
                if (constraintLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopicGather");
                    constraintLayout7 = null;
                }
                ViewExtensionsKt.gone(constraintLayout7);
                ConstraintLayout constraintLayout8 = this.clDefTopicGather;
                if (constraintLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopicGather");
                    constraintLayout8 = null;
                }
                ViewExtensionsKt.gone(constraintLayout8);
            }
            String official = topic.getOfficial();
            boolean zAreEqual = official != null ? Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(official), Boolean.TRUE) : false;
            this.isOfficial = zAreEqual;
            if (zAreEqual) {
                ConstraintLayout constraintLayout9 = this.clTopic;
                if (constraintLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopic");
                    constraintLayout9 = null;
                }
                ViewExtensionsKt.visible(constraintLayout9);
                ConstraintLayout constraintLayout10 = this.clDefTopic;
                if (constraintLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
                    constraintLayout10 = null;
                }
                ViewExtensionsKt.gone(constraintLayout10);
                ImageView imageView4 = this.ivBg;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView4 = null;
                }
                ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.bgNormalHeight;
                ImageView imageView5 = this.ivBg;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView5 = null;
                }
                imageView5.setLayoutParams(layoutParams2);
                Toolbar toolbar = this.toolbar;
                if (toolbar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                    toolbar = null;
                }
                ViewGroup.LayoutParams layoutParams3 = toolbar.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.height = this.toolBarNormalHeight;
                Toolbar toolbar2 = this.toolbar;
                if (toolbar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                    toolbar2 = null;
                }
                toolbar2.setLayoutParams(layoutParams4);
            } else {
                ConstraintLayout constraintLayout11 = this.clTopic;
                if (constraintLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clTopic");
                    constraintLayout11 = null;
                }
                ViewExtensionsKt.gone(constraintLayout11);
                ConstraintLayout constraintLayout12 = this.clDefTopic;
                if (constraintLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
                    constraintLayout12 = null;
                }
                ViewExtensionsKt.visible(constraintLayout12);
                ImageView imageView6 = this.ivBg;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView6 = null;
                }
                ViewGroup.LayoutParams layoutParams5 = imageView6.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                ((ViewGroup.MarginLayoutParams) layoutParams6).height = this.bgDefaultHeight;
                ImageView imageView7 = this.ivBg;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView7 = null;
                }
                imageView7.setLayoutParams(layoutParams6);
                ConstraintLayout constraintLayout13 = this.clDefTopic;
                if (constraintLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
                    constraintLayout13 = null;
                }
                constraintLayout13.post(new Runnable() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TopicDetailActivity.updateUI$lambda$6$lambda$4(this.f$0);
                    }
                });
            }
            setBackground(data, topic.getBackgroundPic(), topic.getBackgroundPicJumpUrl());
            String buttonIcon = topic.getButtonIcon();
            if (buttonIcon != null) {
                ImageView imageView8 = this.ivPublish;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
                    imageView = null;
                } else {
                    imageView = imageView8;
                }
                ImageViewExtensionsKt.load(imageView, buttonIcon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.ic_post, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
        HotTopic hotTopic = this.hotTopic;
        if (!Intrinsics.areEqual(hotTopic != null ? hotTopic.getStatus() : null, "OFFLINE")) {
            ImageView imageView9 = this.ivPublish;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
            } else {
                imageView3 = imageView9;
            }
            ViewExtensionsKt.visible(imageView3);
            return;
        }
        ImageView imageView10 = this.ivPublish;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPublish");
        } else {
            imageView3 = imageView10;
        }
        ViewExtensionsKt.gone(imageView3);
    }

    public static final void updateUI$lambda$6$lambda$4(TopicDetailActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ConstraintLayout constraintLayout = this$0.clDefTopic;
        Toolbar toolbar = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
            constraintLayout = null;
        }
        if (constraintLayout.getVisibility() == 0) {
            ConstraintLayout constraintLayout2 = this$0.clDefTopic;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clDefTopic");
                constraintLayout2 = null;
            }
            int height = constraintLayout2.getHeight() + ((int) Resource.getDimens(R$dimen.dp_24));
            this$0.toolBarDefaultHeight = height;
            this$0.upOffset = height;
            Toolbar toolbar2 = this$0.toolbar;
            if (toolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar2 = null;
            }
            ViewGroup.LayoutParams layoutParams = toolbar2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.height = this$0.toolBarDefaultHeight;
            Toolbar toolbar3 = this$0.toolbar;
            if (toolbar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            } else {
                toolbar = toolbar3;
            }
            toolbar.setLayoutParams(layoutParams2);
        }
    }

    public final void setImageResource(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        ImageView imageView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        if (iSafeParseColor$default != 0) {
            ImageView imageView2 = this.ivWellLabel;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivWellLabel");
                imageView2 = null;
            }
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            ImageView imageView3 = this.ivDefWellLabel;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDefWellLabel");
                imageView3 = null;
            }
            imageView3.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            ImageView imageView4 = this.ivEye;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEye");
                imageView4 = null;
            }
            imageView4.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            ImageView imageView5 = this.ivDefEye;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDefEye");
            } else {
                imageView = imageView5;
            }
            imageView.setColorFilter(new PorterDuffColorFilter(iSafeParseColor$default, mode));
            return;
        }
        ImageView imageView6 = this.ivWellLabel;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivWellLabel");
            imageView6 = null;
        }
        imageView6.setColorFilter((ColorFilter) null);
        ImageView imageView7 = this.ivDefWellLabel;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDefWellLabel");
            imageView7 = null;
        }
        imageView7.setColorFilter((ColorFilter) null);
        ImageView imageView8 = this.ivEye;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEye");
            imageView8 = null;
        }
        imageView8.setColorFilter((ColorFilter) null);
        ImageView imageView9 = this.ivDefEye;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDefEye");
            imageView9 = null;
        }
        imageView9.setColorFilter((ColorFilter) null);
    }

    public final void setTopicTitleColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        Resource resource = Resource.INSTANCE;
        int color = resource.getColor(R$color.white);
        int color2 = resource.getColor(R$color.ct_topic_title);
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        if (iSafeParseColor$default != 0) {
            color = iSafeParseColor$default;
        }
        textView2.setTextColor(color);
        TextView textView3 = this.tvDefTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDefTitle");
        } else {
            textView = textView3;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color2;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    public final void setTopicDesColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        Resource resource = Resource.INSTANCE;
        int color = resource.getColor(R$color.white_80);
        int color2 = resource.getColor(R$color.ct_topic_content);
        TextView textView2 = this.tvTopicContent;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
            textView2 = null;
        }
        if (iSafeParseColor$default != 0) {
            color = iSafeParseColor$default;
        }
        textView2.setTextColor(color);
        TextView textView3 = this.tvDefTopicContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicContent");
        } else {
            textView = textView3;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color2;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    public final void setTopicGatherColor(HotTopic topicInfo) {
        String descriptionColorHex = topicInfo.getDescriptionColorHex();
        TextView textView = null;
        int iSafeParseColor$default = descriptionColorHex != null ? Resource.safeParseColor$default(Resource.INSTANCE, descriptionColorHex, 0, 2, null) : 0;
        Resource resource = Resource.INSTANCE;
        int color = resource.getColor(R$color.white);
        int color2 = resource.getColor(R$color.comment_no_praise);
        TextView textView2 = this.tvTopicGather;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
            textView2 = null;
        }
        if (iSafeParseColor$default != 0) {
            color = iSafeParseColor$default;
        }
        textView2.setTextColor(color);
        TextView textView3 = this.tvDefTopicGather;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDefTopicGather");
        } else {
            textView = textView3;
        }
        if (iSafeParseColor$default == 0) {
            iSafeParseColor$default = color2;
        }
        textView.setTextColor(iSafeParseColor$default);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_topic_detail";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        String str = this.topicId;
        if (str != null) {
            TopicDetailViewModel viewModel = getViewModel();
            Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
            Object topicDetailData = viewModel.getTopicDetailData(UserCenter.INSTANCE.getUIDSync(), str, SchoolUtils.INSTANCE.getCampusId(), null, Boxing.boxInt(1), Boxing.boxInt(10), toString(), (256 & 128) != 0 ? false : true, (256 & 256) != 0 ? null : null, continuation);
            if (topicDetailData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return topicDetailData;
            }
        }
        return Unit.INSTANCE;
    }

    public final void setBackground(final TopicResourceCode data, String backgroundPic, final String backgroundPicJumpUrl) {
        if (backgroundPic != null && !StringsKt__StringsJVMKt.isBlank(backgroundPic)) {
            if (!Intrinsics.areEqual(this.lastBgUrl, backgroundPic)) {
                ImageView imageView = this.ivBg;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                    imageView = null;
                }
                ImageViewExtensionsKt.load(imageView, backgroundPic, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                this.lastBgUrl = backgroundPic;
            }
        } else {
            ImageView imageView2 = this.ivBg;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBg");
                imageView2 = null;
            }
            imageView2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.ic_bg_default_topic_detail));
        }
        ImageView imageView3 = this.ivBg;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.setBackground.1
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
                String block = BlockEnum.PAGE_WELFARECLUB_BANNER.getBlock();
                HotTopic topic = data.getTopic();
                logger.viewClick("page_topic_detail", block, topic != null ? UTDataUtil.INSTANCE.getArgsData(null, topic) : null);
                String str = backgroundPicJumpUrl;
                if (str != null) {
                    TopicDetailActivity topicDetailActivity = this;
                    topicDetailActivity.navigate(topicDetailActivity, str);
                }
            }
        });
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(toolbar, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity.setBackground.2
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
                String block = BlockEnum.PAGE_WELFARECLUB_BANNER.getBlock();
                HotTopic topic = data.getTopic();
                logger.viewClick("page_topic_detail", block, topic != null ? UTDataUtil.INSTANCE.getArgsData(null, topic) : null);
                String str = backgroundPicJumpUrl;
                if (str != null) {
                    TopicDetailActivity topicDetailActivity = this;
                    topicDetailActivity.navigate(topicDetailActivity, str);
                }
            }
        });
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

    private final void registerPublishResultListener() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailActivity.registerPublishResultListener$lambda$12(this.f$0, (PublishResultEvent) obj);
            }
        }, 2, null);
    }

    public static final void registerPublishResultListener$lambda$12(TopicDetailActivity this$0, PublishResultEvent publishResultEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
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

    private final void initPublishProgressBar() {
        PublishProgressBar publishProgressBar = this.publishProgressBar;
        if (publishProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            publishProgressBar = null;
        }
        publishProgressBar.setOnCancelClick(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$initPublishProgressBar$1$1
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
        publishProgressBar.setOnRetryClick(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$initPublishProgressBar$1$2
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
        publishProgressBar.setAfterSuccessListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$initPublishProgressBar$1$3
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelPublish() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, null, Resource.getString(R$string.cancel_publish_post), null, null, 13, null);
        normalConfirmDialogNewInstance$default.setContentGravity(17);
        normalConfirmDialogNewInstance$default.setContentColor(com.tmall.campus.p1499ui.R$color.color_191919);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailActivity$cancelPublish$1$1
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
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPublish() {
        AsyncPublishHelper.INSTANCE.retryPublish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterPublishSuccess() {
        PublishProgressBar publishProgressBar = this.publishProgressBar;
        if (publishProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            publishProgressBar = null;
        }
        ViewExtensionsKt.gone(publishProgressBar);
    }

    private final void showImproveInfoDialog() {
        if (UserCenter.INSTANCE.isInfoCompleted()) {
            return;
        }
        PostUtils postUtils = PostUtils.INSTANCE;
        if (!postUtils.hasAlreadyShowInfoDialog() && postUtils.getPublishedPostCount() == 1) {
            ImproveInfoBottomDialog improveInfoBottomDialogNewInstance = ImproveInfoBottomDialog.INSTANCE.newInstance();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            improveInfoBottomDialogNewInstance.show(supportFragmentManager, (String) null);
            KVPreferences.INSTANCE.put("already_show_info_dialog", Boolean.TRUE);
        }
    }
}
