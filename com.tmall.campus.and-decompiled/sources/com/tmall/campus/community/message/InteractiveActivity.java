package com.tmall.campus.community.message;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.message.CommunityMessageAdapter;
import com.tmall.campus.community.message.bean.CommentWrapperInfo;
import com.tmall.campus.community.message.bean.InteractiveListInfo;
import com.tmall.campus.community.message.bean.ReceiveCommentInfo;
import com.tmall.campus.community.post.p1489ui.CommentHelper;
import com.tmall.campus.community.post.p1489ui.CommentPraiseEvent;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InteractiveActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {ChatDetailsInterceptor.class}, path = "/community/message")
@Metadata(m86442d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001PB\u0005¢\u0006\u0002\u0010\u0006J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u001dH\u0002J\b\u0010:\u001a\u00020\u000eH\u0016J\b\u0010;\u001a\u00020\u0017H\u0014J\b\u0010<\u001a\u00020\u001dH\u0016J\b\u0010=\u001a\u000208H\u0002J\b\u0010>\u001a\u000208H\u0002J\b\u0010?\u001a\u000208H\u0002J\b\u0010@\u001a\u000208H\u0002J\b\u0010A\u001a\u000208H\u0016J\u0018\u0010B\u001a\u0002082\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u000eH\u0016J*\u0010E\u001a\u0002082\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030F2\u0006\u0010G\u001a\u00020H2\u0006\u0010D\u001a\u00020\u000eH\u0016J\u0012\u0010I\u001a\u0002082\b\u0010J\u001a\u0004\u0018\u00010KH\u0014J\b\u0010L\u001a\u000208H\u0016J\b\u0010M\u001a\u000208H\u0016J\b\u0010N\u001a\u000208H\u0002J\b\u0010O\u001a\u000208H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b%\u0010&R\u001d\u0010(\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001b\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001b\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001b\u001a\u0004\b4\u00105¨\u0006Q"}, m86443d2 = {"Lcom/tmall/campus/community/message/InteractiveActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "Lcom/tmall/campus/community/message/CommunityMessageAdapter$OnUserAvatarClickListener;", "()V", "adapter", "Lcom/tmall/campus/community/message/CommunityMessageAdapter;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "conversation", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "<set-?>", "", "emptyLayoutId", "getEmptyLayoutId", "()I", "setEmptyLayoutId", "(I)V", "emptyLayoutId$delegate", "Lkotlin/properties/ReadWriteProperty;", "loadingContainer", "Landroid/view/ViewGroup;", "getLoadingContainer", "()Landroid/view/ViewGroup;", "loadingContainer$delegate", "Lkotlin/Lazy;", "pageTitle", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "service", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "getService", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "service$delegate", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "viewModel", "Lcom/tmall/campus/community/message/InteractiveViewModel;", "getViewModel", "()Lcom/tmall/campus/community/message/InteractiveViewModel;", "viewModel$delegate", "doChat", "", "userId", "getLayoutId", "getStateViewContainer", "getTrackPageName", "initIntent", "initRecyclerView", "initRefreshLayout", "initTitleBar", "initView", "onAvatarClick", "item", "position", AtomString.ATOM_EXT_onClick, "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onFailRetry", "onLoad", "registerEvents", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveActivity.kt\ncom/tmall/campus/community/message/InteractiveActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,249:1\n1864#2,3:250\n*S KotlinDebug\n*F\n+ 1 InteractiveActivity.kt\ncom/tmall/campus/community/message/InteractiveActivity\n*L\n117#1:250,3\n*E\n"})
public final class InteractiveActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemClickListener<InteractiveListInfo>, CommunityMessageAdapter.OnUserAvatarClickListener {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(InteractiveActivity.class, "emptyLayoutId", "getEmptyLayoutId()I", 0))};
    public CommunityMessageAdapter adapter;
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public AIMConversation conversation;
    public String pageTitle;

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.community.message.InteractiveActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.community.message.InteractiveActivity$recyclerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: loadingContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingContainer = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.community.message.InteractiveActivity$loadingContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ViewGroup invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.loading_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ViewGroup) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: refreshLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshLayout = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.community.message.InteractiveActivity$refreshLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SmartRefreshLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.refresh_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SmartRefreshLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<InteractiveViewModel>() { // from class: com.tmall.campus.community.message.InteractiveActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InteractiveViewModel invoke() {
            return (InteractiveViewModel) new ViewModelProvider(this.this$0).get(InteractiveViewModel.class);
        }
    });

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy service = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.community.message.InteractiveActivity$service$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: emptyLayoutId$delegate, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty emptyLayoutId = Delegates.INSTANCE.notNull();

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    public final ViewGroup getLoadingContainer() {
        return (ViewGroup) this.loadingContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout.getValue();
    }

    public final InteractiveViewModel getViewModel() {
        return (InteractiveViewModel) this.viewModel.getValue();
    }

    public final ICommunityProvider getService() {
        return (ICommunityProvider) this.service.getValue();
    }

    public final int getEmptyLayoutId() {
        return ((Number) this.emptyLayoutId.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final void setEmptyLayoutId(int i) {
        this.emptyLayoutId.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        initIntent();
        super.onCreate(savedInstanceState);
    }

    public final void initIntent() {
        super.initData();
        this.conversation = (AIMConversation) getIntent().getSerializableExtra("session");
        InteractiveViewModel viewModel = getViewModel();
        String stringExtra = getIntent().getStringExtra("bizType");
        if (stringExtra == null) {
            AIMConversation aIMConversation = this.conversation;
            stringExtra = aIMConversation != null ? aIMConversation.getBizType() : null;
            if (stringExtra == null) {
                stringExtra = "xypraise";
            }
        }
        viewModel.setType(stringExtra);
        String type = getViewModel().getType();
        if (Intrinsics.areEqual(type, "xypraise")) {
            this.pageTitle = Resource.getString(R$string.praise_page_title);
            setEmptyLayoutId(R$layout.view_praise_empty);
        } else if (Intrinsics.areEqual(type, "xycomment")) {
            this.pageTitle = Resource.getString(R$string.comment_page_title);
            setEmptyLayoutId(R$layout.view_comment_empty);
        } else {
            this.pageTitle = Resource.getString(com.tmall.campus.messager.R$string.new_follow);
            setEmptyLayoutId(R$layout.view_follow_empty);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        initRecyclerView();
        initRefreshLayout();
        registerEvents();
    }

    private final void initRefreshLayout() {
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(this));
        getRefreshLayout().setEnableLoadMore(false);
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.message.InteractiveActivity$$ExternalSyntheticLambda0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                InteractiveActivity.initRefreshLayout$lambda$0(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$0(InteractiveActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.getViewModel().refresh();
    }

    public final void registerEvents() {
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPraiseEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.message.InteractiveActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InteractiveActivity.registerEvents$lambda$1(this.f$0, (CommentPraiseEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.message.InteractiveActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InteractiveActivity.registerEvents$lambda$3(this.f$0, (AttentionEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerEvents$lambda$1(InteractiveActivity this$0, CommentPraiseEvent commentPraiseEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommunityMessageAdapter communityMessageAdapter = this$0.adapter;
        if (communityMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter = null;
        }
        communityMessageAdapter.updateCommentPraiseStatus(commentPraiseEvent.getCommentId(), commentPraiseEvent.getIsPraise());
    }

    public static final void registerEvents$lambda$3(InteractiveActivity this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommunityMessageAdapter communityMessageAdapter = this$0.adapter;
        CommunityMessageAdapter communityMessageAdapter2 = null;
        if (communityMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter = null;
        }
        int i = 0;
        for (Object obj : communityMessageAdapter.getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InteractiveListInfo interactiveListInfo = (InteractiveListInfo) obj;
            if (Intrinsics.areEqual(interactiveListInfo.getUserId(), attentionEvent.getHavanaId())) {
                interactiveListInfo.setFollowedStatus(attentionEvent.getFollowStatus());
                CommunityMessageAdapter communityMessageAdapter3 = this$0.adapter;
                if (communityMessageAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    communityMessageAdapter2 = communityMessageAdapter3;
                }
                communityMessageAdapter2.notifyItemChanged(i);
                return;
            }
            i = i2;
        }
    }

    public final void initTitleBar() {
        CampusTitleBar titleBar = getTitleBar();
        String str = this.pageTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
            str = null;
        }
        titleBar.setTitle(str);
    }

    private final void initRecyclerView() {
        getRecyclerView().setLayoutManager(new LinearLayoutManager(this));
        CommunityMessageAdapter communityMessageAdapter = new CommunityMessageAdapter(getViewModel().getType());
        this.adapter = communityMessageAdapter;
        communityMessageAdapter.setOnItemClickListener(this);
        CommunityMessageAdapter communityMessageAdapter2 = this.adapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (communityMessageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter2 = null;
        }
        communityMessageAdapter2.setUserAvatarClickListener(this);
        CommunityMessageAdapter communityMessageAdapter3 = this.adapter;
        if (communityMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter3 = null;
        }
        communityMessageAdapter3.setOnPraiseClickListener(new Function3<TextView, Integer, InteractiveListInfo, Unit>() { // from class: com.tmall.campus.community.message.InteractiveActivity.initRecyclerView.1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(TextView textView, Integer num, InteractiveListInfo interactiveListInfo) {
                invoke(textView, num.intValue(), interactiveListInfo);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull TextView view, int i, @NotNull InteractiveListInfo item) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.getOriginComment() != null) {
                    InteractiveActivity interactiveActivity = InteractiveActivity.this;
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) interactiveActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new InteractiveActivity$initRecyclerView$1$1$1(item, interactiveActivity, view, null), 2, (Object) null);
                }
            }
        });
        CommunityMessageAdapter communityMessageAdapter4 = this.adapter;
        if (communityMessageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter4 = null;
        }
        communityMessageAdapter4.setOnReplyClickListener(new Function2<Integer, InteractiveListInfo, Unit>() { // from class: com.tmall.campus.community.message.InteractiveActivity.initRecyclerView.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, InteractiveListInfo interactiveListInfo) {
                invoke(num.intValue(), interactiveListInfo);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(int i, @NotNull InteractiveListInfo item) {
                Intrinsics.checkNotNullParameter(item, "item");
                CommentHelper commentHelper = new CommentHelper(InteractiveActivity.this, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
                CommentWrapperInfo originComment = item.getOriginComment();
                if (originComment != null) {
                    PostInfo post = originComment.getPost();
                    String id = post != null ? post.getId() : null;
                    ReceiveCommentInfo receiveComment = originComment.getReceiveComment();
                    String parentId = receiveComment != null ? receiveComment.getParentId() : null;
                    ReceiveCommentInfo receiveComment2 = originComment.getReceiveComment();
                    String id2 = receiveComment2 != null ? receiveComment2.getId() : null;
                    PostUserInfo user = originComment.getUser();
                    commentHelper.commentReply(new CommentHelper.CommentReplyInfo(id, id2, parentId, user != null ? user.getCampusNickName() : null));
                }
            }
        });
        CommunityMessageAdapter communityMessageAdapter5 = this.adapter;
        if (communityMessageAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter5 = null;
        }
        communityMessageAdapter5.setOnFollowClickListener(new Function2<Integer, InteractiveListInfo, Unit>() { // from class: com.tmall.campus.community.message.InteractiveActivity.initRecyclerView.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, InteractiveListInfo interactiveListInfo) {
                invoke(num.intValue(), interactiveListInfo);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @NotNull InteractiveListInfo item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (Intrinsics.areEqual(item.getFollowedStatus(), FollowStatus.ALL_FOLLOWED.getStatus())) {
                    String userId = item.getUserId();
                    if (userId != null) {
                        InteractiveActivity.this.doChat(userId);
                        return;
                    }
                    return;
                }
                String userId2 = item.getUserId();
                if (userId2 != null) {
                    InteractiveActivity interactiveActivity = InteractiveActivity.this;
                    ICommunityProvider service = interactiveActivity.getService();
                    if (service != null) {
                        service.postAttentionManager(interactiveActivity, new AttentionCallback() { // from class: com.tmall.campus.community.message.InteractiveActivity$initRecyclerView$3$2$1
                            @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
                            public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
                                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                            }
                        }, userId2, item.getFollowedStatus(), FollowChannal.POST_NEW_FOLLOW);
                    }
                }
            }
        });
        CommunityMessageAdapter communityMessageAdapter6 = this.adapter;
        if (communityMessageAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter6 = null;
        }
        communityMessageAdapter6.setStateViewLayout(this, getEmptyLayoutId());
        CommunityMessageAdapter communityMessageAdapter7 = this.adapter;
        if (communityMessageAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter7 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(communityMessageAdapter7).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView = getRecyclerView();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        showLoading();
        getViewModel().bindSession(this.conversation);
        InteractiveViewModel viewModel = getViewModel();
        CommunityMessageAdapter communityMessageAdapter = this.adapter;
        if (communityMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            communityMessageAdapter = null;
        }
        viewModel.bindAdapter(communityMessageAdapter);
        MutableLiveData<Boolean> hasMoreLiveData = getViewModel().getHasMoreLiveData();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.message.InteractiveActivity.startWork.1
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
                if (InteractiveActivity.this.getRefreshLayout().isRefreshing()) {
                    InteractiveActivity.this.getRefreshLayout().finishRefresh();
                }
                QuickAdapterHelper quickAdapterHelper = InteractiveActivity.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                quickAdapterHelper.setTrailingLoadState(!bool.booleanValue() ? LoadState.None.INSTANCE : new LoadState.NotLoading(!bool.booleanValue()));
                InteractiveActivity.this.hideLoading();
            }
        };
        hasMoreLiveData.observe(this, new Observer() { // from class: com.tmall.campus.community.message.InteractiveActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InteractiveActivity.startWork$lambda$4(function1, obj);
            }
        });
        getViewModel().startLoad();
    }

    public static final void startWork$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_community_interactive;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        if (Intrinsics.areEqual(getViewModel().getType(), "xypraise")) {
            return "page_zdz_thumbsup";
        }
        if (Intrinsics.areEqual(getViewModel().getType(), "xycomment")) {
            return "page_zdz_comment";
        }
        return "page_new_follow";
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        getViewModel().loadMore();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        getViewModel().loadMore();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveActivity$doChat$1 */
    /* JADX INFO: compiled from: InteractiveActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveActivity$doChat$1", m86453f = "InteractiveActivity.kt", m86454i = {}, m86455l = {226}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216691(String str, Continuation<? super C216691> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveActivity.this.new C216691(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                InteractiveActivity interactiveActivity = InteractiveActivity.this;
                String str = this.$userId;
                this.label = 1;
                if (PostDetailUtils.doChat$default(postDetailUtils, interactiveActivity, str, null, this, 4, null) == coroutine_suspended) {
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

    public final void doChat(String userId) {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C216691(userId, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<InteractiveListInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Logger logger = Logger.INSTANCE;
        Logger.d$default(logger, "InteractiveActivity", "onClick: " + position, null, 4, null);
        InteractiveListInfo item = adapter.getItem(position);
        if (item == null) {
            return;
        }
        if (Intrinsics.areEqual(getViewModel().getType(), "xyfollow")) {
            ((Request) DRouter.build("/user/profile").putExtra("uid", item.getUserId())).start(this);
            return;
        }
        String postId = item.getPostId();
        if (postId == null) {
            return;
        }
        Logger.d$default(logger, "InteractiveActivity", "postId: " + postId, null, 4, null);
        ((Request) DRouter.build("/post/detail").putExtra("postId", postId)).start(this);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    @NotNull
    public ViewGroup getStateViewContainer() {
        return getLoadingContainer();
    }

    @Override // com.tmall.campus.community.message.CommunityMessageAdapter.OnUserAvatarClickListener
    public void onAvatarClick(@NotNull InteractiveListInfo item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((Request) DRouter.build("/user/profile").putExtra("uid", item.getUserId())).start(this);
    }
}
