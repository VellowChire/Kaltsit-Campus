package com.tmall.campus.community.topic.detail;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.CommunityExtensionsKt;
import com.tmall.campus.community.community.adapter.CommunityTaskHelper;
import com.tmall.campus.community.community.widget.CommunityTabLayout;
import com.tmall.campus.community.community.widget.ImproveInfoBottomDialog;
import com.tmall.campus.community.community.widget.PublishProgressBar;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.community.topic.adapter.TopicDetailFragmentAdapter;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicDetailTabFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 H2\u00020\u0001:\u0001HB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u000200H\u0002J\b\u00102\u001a\u00020\u0006H\u0016J\b\u00103\u001a\u00020\u0004H\u0002J\b\u00104\u001a\u00020\u0004H\u0016J\b\u00105\u001a\u00020\u0000H\u0016J\b\u00106\u001a\u000200H\u0016J\b\u00107\u001a\u000200H\u0002J\u0010\u00108\u001a\u0002002\u0006\u00109\u001a\u00020\u0015H\u0016J\b\u0010:\u001a\u000200H\u0002J\u0006\u0010;\u001a\u000200J\b\u0010<\u001a\u000200H\u0016J\u0016\u0010=\u001a\u0002002\u0006\u0010>\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010?J\b\u0010@\u001a\u000200H\u0002J\b\u0010A\u001a\u000200H\u0002J\b\u0010B\u001a\u000200H\u0002J\b\u0010C\u001a\u000200H\u0002J\b\u0010D\u001a\u000200H\u0016J\u0010\u0010E\u001a\u0002002\u0006\u0010F\u001a\u00020GH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u000f\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000¨\u0006I"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailTabFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "browseTaskId", "", "browseTime", "", "Ljava/lang/Integer;", "fragmentAdapter", "Lcom/tmall/campus/community/topic/adapter/TopicDetailFragmentAdapter;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "hotTopic", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "isTaskStarted", "", "llTopic", "Landroid/view/View;", "llTopicGather", "llTopicTitle", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "publishProgressBar", "Lcom/tmall/campus/community/community/widget/PublishProgressBar;", "tabKey", "tabLocation", "Lcom/tmall/campus/community/community/widget/CommunityTabLayout;", "tabName", "topicId", "tvTopicContent", "Landroid/widget/TextView;", "tvTopicGather", "tvTopicTitle", "viewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel$delegate", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "afterPublishSuccess", "", "cancelPublish", "getFragmentLayoutId", "getOwnerKey", "getPageName", "getPageObject", WeexContainerFragment.KEY_INIT_DATA, "initPublishProgressBar", "initView", "contentView", "initViewPager", "onPublishClick", "onResume", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerPageDataChange", "registerPublishResultListener", "retryPublish", "showImproveInfoDialog", "startWork", "updateUI", "data", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTopicDetailTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailTabFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,312:1\n1#2:313\n1549#3:314\n1620#3,3:315\n*S KotlinDebug\n*F\n+ 1 TopicDetailTabFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailTabFragment\n*L\n253#1:314\n253#1:315,3\n*E\n"})
public final class TopicDetailTabFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;
    public TopicDetailFragmentAdapter fragmentAdapter;

    @Nullable
    public HotTopic hotTopic;
    public boolean isTaskStarted;
    public View llTopic;
    public View llTopicGather;
    public View llTopicTitle;
    public PublishProgressBar publishProgressBar;

    @Nullable
    public String tabKey;
    public CommunityTabLayout tabLocation;

    @Nullable
    public String tabName;

    @Nullable
    public String topicId;
    public TextView tvTopicContent;
    public TextView tvTopicGather;
    public TextView tvTopicTitle;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy handler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$viewModel$2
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

    /* JADX INFO: compiled from: TopicDetailTabFragment.kt */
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    public TopicDetailTabFragment getPageObject() {
        return this;
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    private final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TopicDetailViewModel getViewModel() {
        return (TopicDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: TopicDetailTabFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JA\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailTabFragment$Companion;", "", "()V", "KEY_TAB_KEY", "", "KEY_TAB_NAME", "KEY_TOPIC_ID", "newInstance", "Lcom/tmall/campus/community/topic/detail/TopicDetailTabFragment;", "topicId", "tabName", "tabKey", "browseTaskId", "browseTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/community/topic/detail/TopicDetailTabFragment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nTopicDetailTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailTabFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailTabFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final TopicDetailTabFragment newInstance(@Nullable String topicId, @Nullable String tabName, @Nullable String tabKey, @Nullable String browseTaskId, @Nullable Integer browseTime) {
            TopicDetailTabFragment topicDetailTabFragment = new TopicDetailTabFragment();
            Bundle bundle = new Bundle();
            if (topicId != null) {
                bundle.putString("topicId", topicId);
            }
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
            topicDetailTabFragment.setArguments(bundle);
            return topicDetailTabFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_topic_detail_tab;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.topicId = arguments.getString("topicId");
            this.tabName = arguments.getString("tabName");
            this.tabKey = arguments.getString("tabKey");
            this.browseTaskId = arguments.getString("browseTaskId");
            this.browseTime = Integer.valueOf(arguments.getInt("browseTime"));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.ll_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llTopic = viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.tv_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvTopicTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.tab_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tabLocation = (CommunityTabLayout) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.publish_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.publishProgressBar = (PublishProgressBar) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.ll_topic_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.llTopicTitle = viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.ll_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.llTopicGather = viewFindViewById7;
        View viewFindViewById8 = contentView.findViewById(R$id.tv_topic_gather);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvTopicGather = (TextView) viewFindViewById8;
        View viewFindViewById9 = contentView.findViewById(R$id.tv_topic_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvTopicContent = (TextView) viewFindViewById9;
        initViewPager();
        initPublishProgressBar();
        registerPublishResultListener();
        registerPageDataChange();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$startWork$1 */
    /* JADX INFO: compiled from: TopicDetailTabFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailTabFragment$startWork$1", m86453f = "TopicDetailTabFragment.kt", m86454i = {}, m86455l = {129}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nTopicDetailTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailTabFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailTabFragment$startWork$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
    public static final class C219331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219331(Continuation<? super C219331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailTabFragment.this.new C219331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingExtensionsKt.showCommunityLoading(TopicDetailTabFragment.this);
                String str = TopicDetailTabFragment.this.topicId;
                if (str != null) {
                    TopicDetailTabFragment.this.getViewModel().loadFirstTopicDetailCache(str);
                }
                TopicDetailTabFragment topicDetailTabFragment = TopicDetailTabFragment.this;
                this.label = 1;
                if (topicDetailTabFragment.refresh(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219331(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        Integer num;
        super.onResume();
        String str = this.browseTaskId;
        if (str == null || (num = this.browseTime) == null || this.isTaskStarted) {
            return;
        }
        onBrowseTaskStart(str, num);
        this.isTaskStarted = true;
        CommunityTaskHelper.INSTANCE.clearTask();
    }

    public final void onPublishClick() {
        Logger.viewClick$default(Logger.INSTANCE, "page_topic_detail", BlockEnum.COMMUNITY_PUBLISH_BUTTON.getBlock(), null, 4, null);
        HotTopic hotTopic = this.hotTopic;
        List<ConfigInfo.TopicInfo> listListOf = hotTopic != null ? CollectionsKt__CollectionsJVMKt.listOf(new ConfigInfo.TopicInfo(hotTopic.getTopicId(), hotTopic.getTopicName(), Boolean.TRUE)) : null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Request requestBuild = DRouter.build("/publish/post");
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            PublishConfig publishConfigBuild = new PublishConfig.Builder().setTopicList(listListOf).build();
            if (CommunityUtils.INSTANCE.getInspirationUpdate()) {
                requestBuild.putExtra("publishTabIndex", "1");
            }
            requestBuild.putExtra("publish_config", publishConfigBuild);
            requestBuild.start(activity);
        }
    }

    private final void initViewPager() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new TopicDetailFragmentAdapter(childFragmentManager, lifecycle, this.topicId);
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
        viewPager23.setUserInputEnabled(false);
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.setCurrentItem(0, false);
    }

    private final void registerPageDataChange() {
        MutableLiveData<BaseResponse<TopicResourceCode>> topicDetailInfo = getViewModel().getTopicDetailInfo();
        final Function1<BaseResponse<TopicResourceCode>, Unit> function1 = new Function1<BaseResponse<TopicResourceCode>, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment.registerPageDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$registerPageDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: TopicDetailTabFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailTabFragment$registerPageDataChange$1$1", m86453f = "TopicDetailTabFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nTopicDetailTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailTabFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailTabFragment$registerPageDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<TopicResourceCode> $response;
                int label;
                final /* synthetic */ TopicDetailTabFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TopicDetailTabFragment topicDetailTabFragment, BaseResponse<TopicResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = topicDetailTabFragment;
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
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        if (!this.this$0.getViewModel().isFirstPage() || this.this$0.getViewModel().getIsRefreshing() || this.this$0.getViewModel().hasCache(this.this$0.topicId)) {
                            return Unit.INSTANCE;
                        }
                        ErrorCode code = this.$response.getCode();
                        if (code != null) {
                            this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), true);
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
                CoroutineExtensionsKt.launch$default(TopicDetailTabFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(TopicDetailTabFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        topicDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailTabFragment.registerPageDataChange$lambda$4(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPageDataChange$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUI(TopicResourceCode data) {
        this.hotTopic = data.getTopic();
        FindPartnerResourceCode postTabVO = data.getPostTabVO();
        View view = null;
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
            CommunityTabLayout communityTabLayout4 = this.tabLocation;
            if (communityTabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLocation");
                communityTabLayout4 = null;
            }
            communityTabLayout4.setOnTabReselected(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$updateUI$1$1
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
                    ViewPager2 viewPager22 = this.this$0.viewPager;
                    if (viewPager22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager22 = null;
                    }
                    FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager22, childFragmentManager);
                    TopicDetailPostFragment topicDetailPostFragment = currentFragment instanceof TopicDetailPostFragment ? (TopicDetailPostFragment) currentFragment : null;
                    if (topicDetailPostFragment != null) {
                        topicDetailPostFragment.onTabReselected();
                    }
                }
            });
        }
        final HotTopic topic = data.getTopic();
        if (topic != null) {
            String topicName = topic.getTopicName();
            if (topicName != null && !StringsKt__StringsJVMKt.isBlank(topicName)) {
                View view2 = this.llTopicTitle;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopicTitle");
                    view2 = null;
                }
                ViewExtensionsKt.visible(view2);
                TextView textView = this.tvTopicTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
                    textView = null;
                }
                textView.setText(topic.getTopicName());
            } else {
                View view3 = this.llTopicTitle;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopicTitle");
                    view3 = null;
                }
                ViewExtensionsKt.gone(view3);
            }
            String description = topic.getDescription();
            if (description != null && !StringsKt__StringsJVMKt.isBlank(description)) {
                TextView textView2 = this.tvTopicContent;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView2 = null;
                }
                ViewExtensionsKt.visible(textView2);
                TextView textView3 = this.tvTopicContent;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView3 = null;
                }
                textView3.setText(topic.getDescription());
            } else {
                TextView textView4 = this.tvTopicContent;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicContent");
                    textView4 = null;
                }
                ViewExtensionsKt.gone(textView4);
            }
            String pv = topic.getPv();
            Integer intOrNull = pv != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(pv) : null;
            String pv2 = topic.getPv();
            if (pv2 != null && !StringsKt__StringsJVMKt.isBlank(pv2) && intOrNull != null) {
                View view4 = this.llTopicGather;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopicGather");
                    view4 = null;
                }
                ViewExtensionsKt.visible(view4);
                String viewCount = PostUtils.INSTANCE.formatViewCount(intOrNull.intValue());
                TextView textView5 = this.tvTopicGather;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicGather");
                    textView5 = null;
                }
                textView5.setText(viewCount);
            } else {
                View view5 = this.llTopicGather;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llTopicGather");
                    view5 = null;
                }
                ViewExtensionsKt.gone(view5);
            }
            String backgroundPicJumpUrl = topic.getBackgroundPicJumpUrl();
            if (backgroundPicJumpUrl == null || StringsKt__StringsJVMKt.isBlank(backgroundPicJumpUrl)) {
                TextView textView6 = this.tvTopicTitle;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
                    textView6 = null;
                }
                textView6.setCompoundDrawables(null, null, null, null);
                return;
            }
            TextView textView7 = this.tvTopicTitle;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTopicTitle");
                textView7 = null;
            }
            textView7.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_right_arrow_black), (Drawable) null);
            View view6 = this.llTopic;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llTopic");
            } else {
                view = view6;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    TopicDetailTabFragment.updateUI$lambda$7$lambda$6(this.f$0, topic, view7);
                }
            });
        }
    }

    public static final void updateUI$lambda$7$lambda$6(TopicDetailTabFragment this$0, HotTopic topicInfo, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(topicInfo, "$topicInfo");
        try {
            INavigator navigator = this$0.getNavigator();
            if (navigator != null) {
                FragmentActivity activity = this$0.getActivity();
                Uri uri = Uri.parse(topicInfo.getBackgroundPicJumpUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                navigator.openPage(activity, uri);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        String str = this.topicId;
        if (str != null) {
            TopicDetailViewModel viewModel = getViewModel();
            Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
            String uIDSync = UserCenter.INSTANCE.getUIDSync();
            String campusId = SchoolUtils.INSTANCE.getCampusId();
            Integer numBoxInt = Boxing.boxInt(1);
            Integer numBoxInt2 = Boxing.boxInt(10);
            String string = toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Object topicDetailData = viewModel.getTopicDetailData(uIDSync, str, campusId, null, numBoxInt, numBoxInt2, string, (256 & 128) != 0 ? false : true, (256 & 256) != 0 ? null : null, continuation);
            if (topicDetailData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return topicDetailData;
            }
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

    private final void registerPublishResultListener() {
        LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class).observe(this, getOwnerKey(), true, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailTabFragment.registerPublishResultListener$lambda$10(this.f$0, (PublishResultEvent) obj);
            }
        });
    }

    public static final void registerPublishResultListener$lambda$10(TopicDetailTabFragment this$0, PublishResultEvent publishResultEvent) {
        PostInfo postInfo;
        List<PostInfo.TopicTag> topicTags;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PostInfo postInfo2 = publishResultEvent.getPostInfo();
        PublishProgressBar publishProgressBar = null;
        List<PostInfo.TopicTag> topicTags2 = postInfo2 != null ? postInfo2.getTopicTags() : null;
        if (topicTags2 == null || topicTags2.isEmpty() || (postInfo = publishResultEvent.getPostInfo()) == null || (topicTags = postInfo.getTopicTags()) == null) {
            return;
        }
        List<PostInfo.TopicTag> list = topicTags;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (PostInfo.TopicTag topicTag : list) {
            arrayList.add(topicTag != null ? topicTag.getTopicId() : null);
        }
        if (arrayList.contains(this$0.topicId)) {
            PublishProgressBar publishProgressBar2 = this$0.publishProgressBar;
            if (publishProgressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                publishProgressBar2 = null;
            }
            ViewExtensionsKt.visible(publishProgressBar2);
            int i = WhenMappings.$EnumSwitchMapping$0[publishResultEvent.getPublishProcess().ordinal()];
            if (i == 1) {
                PublishProgressBar publishProgressBar3 = this$0.publishProgressBar;
                if (publishProgressBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                } else {
                    publishProgressBar = publishProgressBar3;
                }
                publishProgressBar.showPublishStartUI();
                return;
            }
            if (i == 2) {
                PublishProgressBar publishProgressBar4 = this$0.publishProgressBar;
                if (publishProgressBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
                } else {
                    publishProgressBar = publishProgressBar4;
                }
                Handler handler = this$0.getHandler();
                Intrinsics.checkNotNull(publishResultEvent);
                publishProgressBar.setPublishResult(handler, publishResultEvent);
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
                publishProgressBar = publishProgressBar5;
            }
            Handler handler2 = this$0.getHandler();
            Intrinsics.checkNotNull(publishResultEvent);
            publishProgressBar.setPublishResult(handler2, publishResultEvent);
        }
    }

    private final String getOwnerKey() {
        return TopicDetailTabFragment.class.getName() + this.topicId;
    }

    private final void initPublishProgressBar() {
        PublishProgressBar publishProgressBar = this.publishProgressBar;
        if (publishProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishProgressBar");
            publishProgressBar = null;
        }
        publishProgressBar.setOnCancelClick(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$initPublishProgressBar$1$1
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
        publishProgressBar.setOnRetryClick(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$initPublishProgressBar$1$2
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
        publishProgressBar.setAfterSuccessListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$initPublishProgressBar$1$3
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
        normalConfirmDialogNewInstance$default.setContentColor(R$color.color_191919);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailTabFragment$cancelPublish$1$1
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
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            improveInfoBottomDialogNewInstance.show(childFragmentManager, (String) null);
            KVPreferences.INSTANCE.put("already_show_info_dialog", Boolean.TRUE);
        }
    }
}
