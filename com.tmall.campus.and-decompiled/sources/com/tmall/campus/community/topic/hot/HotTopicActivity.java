package com.tmall.campus.community.topic.hot;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.MainRefreshHeader;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotTopicActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/community/hotTopic")
@Metadata(m86442d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 @2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001@B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020,H\u0002J\b\u00102\u001a\u00020,H\u0002J\b\u00103\u001a\u00020,H\u0016J*\u00104\u001a\u00020,2\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.H\u0016J\b\u00109\u001a\u00020,H\u0016J\b\u0010:\u001a\u00020,H\u0016J\u0016\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020=H\u0096@¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020,H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b#\u0010$R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b(\u0010)¨\u0006A"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "()V", "adapter", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "getAdapter", "()Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "fixedDis", "", "ivBack", "Landroid/widget/ImageView;", "getIvBack", "()Landroid/widget/ImageView;", "ivBack$delegate", "refreshHeader", "Lcom/tmall/campus/ui/widget/MainRefreshHeader;", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "rv$delegate", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle$delegate", "viewModel", "Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "viewModel$delegate", "addObserver", "", "getLayoutId", "", "getTrackPageName", "", "initHeader", "initRv", "initView", AtomString.ATOM_EXT_onClick, "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "onFailRetry", "onLoad", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HotTopicActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemClickListener<PostHotTopic.LocalHotTopic> {
    public QuickAdapterHelper adapterHelper;
    public MainRefreshHeader refreshHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicViewModel>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HotTopicViewModel invoke() {
            return (HotTopicViewModel) new ViewModelProvider(this.this$0).get(HotTopicViewModel.class);
        }
    });

    /* JADX INFO: renamed from: rv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$rv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.f71460rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: refreshLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshLayout = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$refreshLayout$2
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

    /* JADX INFO: renamed from: tvTitle$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$tvTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_back);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicAdapter>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HotTopicAdapter invoke() {
            return new HotTopicAdapter(false, 1, null);
        }
    });
    public final float fixedDis = Resource.getDimens(R$dimen.dp_100);

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicActivity$refresh$1 */
    /* JADX INFO: compiled from: HotTopicActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicActivity", m86453f = "HotTopicActivity.kt", m86454i = {0}, m86455l = {148}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220011(Continuation<? super C220011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotTopicActivity.this.refresh(false, this);
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    public final HotTopicViewModel getViewModel() {
        return (HotTopicViewModel) this.viewModel.getValue();
    }

    private final RecyclerView getRv() {
        return (RecyclerView) this.rv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTvTitle() {
        return (TextView) this.tvTitle.getValue();
    }

    private final ImageView getIvBack() {
        return (ImageView) this.ivBack.getValue();
    }

    public final HotTopicAdapter getAdapter() {
        return (HotTopicAdapter) this.adapter.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_hot_discussion;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        initRv();
        initHeader();
        ViewExtensionsKt.setOnThrottleClickListener(getIvBack(), new Function0<Unit>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity.initView.1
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
                HotTopicActivity.this.onBackPressed();
            }
        });
    }

    public final void initHeader() {
        this.refreshHeader = new MainRefreshHeader(this);
        getRefreshLayout().setBackgroundColor(Color.parseColor("#FFECE5"));
        MainRefreshHeader mainRefreshHeader = this.refreshHeader;
        MainRefreshHeader mainRefreshHeader2 = null;
        if (mainRefreshHeader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshHeader");
            mainRefreshHeader = null;
        }
        mainRefreshHeader.setRefreshPagPath("assets://pag/main_refresh.pag");
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        MainRefreshHeader mainRefreshHeader3 = this.refreshHeader;
        if (mainRefreshHeader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshHeader");
        } else {
            mainRefreshHeader2 = mainRefreshHeader3;
        }
        refreshLayout.setRefreshHeader(mainRefreshHeader2);
        getRefreshLayout().setEnableLoadMore(false);
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout2) {
                HotTopicActivity.initHeader$lambda$0(this.f$0, refreshLayout2);
            }
        });
    }

    public static final void initHeader$lambda$0(HotTopicActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new HotTopicActivity$initHeader$1$1(this$0, null), 3, (Object) null);
    }

    private final void initRv() {
        getRv().setAdapter(getAdapter());
        getRv().setLayoutManager(new LinearLayoutManager(this));
        getAdapter().setOnItemClickListener(this);
        this.adapterHelper = new QuickAdapterHelper.Builder(getAdapter()).setTrailingLoadStateAdapter(this).build();
        RecyclerView rv = getRv();
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        rv.setAdapter(quickAdapterHelper.getMAdapter());
        getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity.initRv.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 1) {
                    outRect.top = -((int) Resource.getDimens(R$dimen.dp_8));
                }
            }
        });
        getRv().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity.initRv.2
            public int total;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                int i = this.total + dy;
                this.total = i;
                float f = i / HotTopicActivity.this.fixedDis;
                if (f > 1.0f) {
                    HotTopicActivity.this.getTvTitle().setAlpha(1.0f);
                } else {
                    HotTopicActivity.this.getTvTitle().setAlpha(f);
                }
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        addObserver();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C220031(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicActivity$startWork$1 */
    /* JADX INFO: compiled from: HotTopicActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicActivity$startWork$1", m86453f = "HotTopicActivity.kt", m86454i = {}, m86455l = {114}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220031(Continuation<? super C220031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicActivity.this.new C220031(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicActivity.this.showLoading();
                HotTopicViewModel viewModel = HotTopicActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadFirstHotTopicPage(this) == coroutine_suspended) {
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

    private final void addObserver() {
        MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> hotTopicList = getViewModel().getHotTopicList();
        final Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit> function1 = new Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity.addObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<List<? extends PostHotTopic.LocalHotTopic>> baseResponse) {
                invoke2((BaseResponse<List<PostHotTopic.LocalHotTopic>>) baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<List<PostHotTopic.LocalHotTopic>> baseResponse) {
                ErrorCode code;
                if (HotTopicActivity.this.getRefreshLayout().isRefreshing()) {
                    HotTopicActivity.this.getRefreshLayout().finishRefresh();
                }
                if (!baseResponse.getIsSuccessful()) {
                    if (HotTopicActivity.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    HotTopicActivity hotTopicActivity = HotTopicActivity.this;
                    hotTopicActivity.getAdapter().submitList(null);
                    hotTopicActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                HotTopicActivity.this.hideLoading();
                if (HotTopicActivity.this.getViewModel().getCurPage() <= 1) {
                    List<PostHotTopic.LocalHotTopic> data = baseResponse.getData();
                    if (data == null) {
                        return;
                    }
                    HotTopicActivity.this.getAdapter().submitList(new ArrayList(data));
                    return;
                }
                HotTopicAdapter adapter = HotTopicActivity.this.getAdapter();
                List<PostHotTopic.LocalHotTopic> data2 = baseResponse.getData();
                if (data2 == null) {
                    return;
                }
                adapter.addAll(data2);
            }
        };
        hotTopicList.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HotTopicActivity.addObserver$lambda$1(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity.addObserver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState2) {
                invoke2(loadState2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoadState loadState2) {
                QuickAdapterHelper quickAdapterHelper = HotTopicActivity.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.hot.HotTopicActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HotTopicActivity.addObserver$lambda$2(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C220011 c220011;
        HotTopicActivity hotTopicActivity;
        if (continuation instanceof C220011) {
            c220011 = (C220011) continuation;
            int i = c220011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220011.label = i - Integer.MIN_VALUE;
            } else {
                c220011 = new C220011(continuation);
            }
        }
        Object obj = c220011.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220011.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c220011.L$0 = this;
            c220011.label = 1;
            if (super.refresh(z, c220011) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hotTopicActivity = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HotTopicActivity hotTopicActivity2 = (HotTopicActivity) c220011.L$0;
            ResultKt.throwOnFailure(obj);
            hotTopicActivity = hotTopicActivity2;
        }
        CoroutineExtensionsKt.launch$default((AppCompatActivity) hotTopicActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) hotTopicActivity.new C220022(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicActivity$refresh$2 */
    /* JADX INFO: compiled from: HotTopicActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicActivity$refresh$2", m86453f = "HotTopicActivity.kt", m86454i = {}, m86455l = {151}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220022(Continuation<? super C220022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicActivity.this.new C220022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicActivity.this.showLoading();
                HotTopicViewModel viewModel = HotTopicActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadFirstHotTopicPage(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "partner_hotdiscussion";
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicActivity$onLoad$1 */
    /* JADX INFO: compiled from: HotTopicActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicActivity$onLoad$1", m86453f = "HotTopicActivity.kt", m86454i = {}, m86455l = {159}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220001(Continuation<? super C220001> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicActivity.this.new C220001(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicViewModel viewModel = HotTopicActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextHotTopicPage(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C220001(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicActivity$onFailRetry$1 */
    /* JADX INFO: compiled from: HotTopicActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicActivity$onFailRetry$1", m86453f = "HotTopicActivity.kt", m86454i = {}, m86455l = {165}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219991(Continuation<? super C219991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicActivity.this.new C219991(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicViewModel viewModel = HotTopicActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextHotTopicPage(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C219991(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<PostHotTopic.LocalHotTopic, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostHotTopic.LocalHotTopic localHotTopic = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(adapter.getItems(), position);
        if (localHotTopic == null || Intrinsics.areEqual(localHotTopic.getTopicId(), "创建话题") || Intrinsics.areEqual(localHotTopic.getTopicId(), "话题封面")) {
            return;
        }
        PostUtils.INSTANCE.openTopicDetailPage(localHotTopic.getTopicId(), localHotTopic.getActType(), this);
        Logger.viewClick$default(Logger.INSTANCE, "partner_hotdiscussion", BlockEnum.PARTNER_ITEM_HOTDISCUSSION.getBlock(), null, 4, null);
    }
}
