package com.tmall.campus.community.topic.hot;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mxchip.nordicscanner.ScanResult;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.CommunityTaskHelper;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotTopicFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 72\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u00017B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\u0000H\u0016J\b\u0010%\u001a\u00020!H\u0016J\b\u0010&\u001a\u00020!H\u0002J\b\u0010'\u001a\u00020!H\u0002J\u0010\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020*H\u0016J*\u0010+\u001a\u00020!2\u0010\u0010,\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030-2\u0006\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u00020!H\u0016J\b\u00101\u001a\u00020!H\u0016J\b\u00102\u001a\u00020!H\u0016J\u0016\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u00105J\b\u00106\u001a\u00020!H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001d\u0010\u001e¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "browseTaskId", "", "browseTime", "", "Ljava/lang/Integer;", "hotTopicAdapter", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "getHotTopicAdapter", "()Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "hotTopicAdapter$delegate", "Lkotlin/Lazy;", "isTaskStarted", "", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "tabKey", "tabName", "viewModel", "Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "viewModel$delegate", "addObserver", "", "getFragmentLayoutId", "getPageName", "getPageObject", WeexContainerFragment.KEY_INIT_DATA, "initHeader", "initRv", "initView", "contentView", "Landroid/view/View;", AtomString.ATOM_EXT_onClick, "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "position", "onFailRetry", "onLoad", "onResume", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HotTopicFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemClickListener<PostHotTopic.LocalHotTopic> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;
    public boolean isTaskStarted;
    public SmartRefreshLayout refreshLayout;
    public RecyclerView rv;

    @Nullable
    public String tabKey;

    @Nullable
    public String tabName;

    /* JADX INFO: renamed from: hotTopicAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy hotTopicAdapter = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicAdapter>() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment$hotTopicAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HotTopicAdapter invoke() {
            return new HotTopicAdapter(false, 1, null);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<HotTopicViewModel>() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment$viewModel$2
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

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicFragment$refresh$1 */
    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicFragment", m86453f = "HotTopicFragment.kt", m86454i = {0}, m86455l = {147}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220081 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220081(Continuation<? super C220081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotTopicFragment.this.refresh(false, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    public HotTopicFragment getPageObject() {
        return this;
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    public final HotTopicAdapter getHotTopicAdapter() {
        return (HotTopicAdapter) this.hotTopicAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotTopicViewModel getViewModel() {
        return (HotTopicViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_hot_discussion;
    }

    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicFragment$Companion;", "", "()V", "KEY_TAB_KEY", "", "KEY_TAB_NAME", "newInstance", "Lcom/tmall/campus/community/topic/hot/HotTopicFragment;", "tabName", "tabKey", "browseTaskId", "browseTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/community/topic/hot/HotTopicFragment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHotTopicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotTopicFragment.kt\ncom/tmall/campus/community/topic/hot/HotTopicFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ HotTopicFragment newInstance$default(Companion companion, String str, String str2, String str3, Integer num, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                num = null;
            }
            return companion.newInstance(str, str2, str3, num);
        }

        @NotNull
        public final HotTopicFragment newInstance(@Nullable String tabName, @Nullable String tabKey, @Nullable String browseTaskId, @Nullable Integer browseTime) {
            HotTopicFragment hotTopicFragment = new HotTopicFragment();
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
            hotTopicFragment.setArguments(bundle);
            return hotTopicFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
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
        View viewFindViewById = contentView.findViewById(R$id.f71460rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rv = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.refreshLayout = (SmartRefreshLayout) viewFindViewById2;
        initRv();
        initHeader();
    }

    private final void initHeader() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            smartRefreshLayout = null;
        }
        Context context = smartRefreshLayout.getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNull(context);
        smartRefreshLayout.setRefreshHeader(new PostRefreshHeader(context));
        smartRefreshLayout.setEnableLoadMore(false);
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                HotTopicFragment.initHeader$lambda$1$lambda$0(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initHeader$lambda$1$lambda$0(HotTopicFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new HotTopicFragment$initHeader$1$1$1(this$0, null), 3, (Object) null);
    }

    private final void initRv() {
        RecyclerView recyclerView = this.rv;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv");
            recyclerView = null;
        }
        getHotTopicAdapter().setOnItemClickListener(this);
        QuickAdapterHelper quickAdapterHelperBuild = new QuickAdapterHelper.Builder(getHotTopicAdapter()).setTrailingLoadStateAdapter(this).build();
        this.adapterHelper = quickAdapterHelperBuild;
        if (quickAdapterHelperBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelperBuild;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        addObserver();
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C220101(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicFragment$startWork$1 */
    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicFragment$startWork$1", m86453f = "HotTopicFragment.kt", m86454i = {}, m86455l = {104}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220101(Continuation<? super C220101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicFragment.this.new C220101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(HotTopicFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                HotTopicViewModel viewModel = HotTopicFragment.this.getViewModel();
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

    private final void addObserver() {
        MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> hotTopicList = getViewModel().getHotTopicList();
        final Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit> function1 = new Function1<BaseResponse<List<? extends PostHotTopic.LocalHotTopic>>, Unit>() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment.addObserver.1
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
                SmartRefreshLayout smartRefreshLayout = HotTopicFragment.this.refreshLayout;
                if (smartRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                    smartRefreshLayout = null;
                }
                if (smartRefreshLayout.isRefreshing()) {
                    SmartRefreshLayout smartRefreshLayout2 = HotTopicFragment.this.refreshLayout;
                    if (smartRefreshLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                        smartRefreshLayout2 = null;
                    }
                    smartRefreshLayout2.finishRefresh();
                }
                if (!baseResponse.getIsSuccessful()) {
                    if (HotTopicFragment.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    HotTopicFragment hotTopicFragment = HotTopicFragment.this;
                    hotTopicFragment.getHotTopicAdapter().submitList(null);
                    hotTopicFragment.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                HotTopicFragment.this.hideLoading();
                if (HotTopicFragment.this.getViewModel().getCurPage() <= 1) {
                    List<PostHotTopic.LocalHotTopic> data = baseResponse.getData();
                    if (data == null) {
                        return;
                    }
                    HotTopicFragment.this.getHotTopicAdapter().submitList(new ArrayList(data));
                    return;
                }
                HotTopicAdapter hotTopicAdapter = HotTopicFragment.this.getHotTopicAdapter();
                List<PostHotTopic.LocalHotTopic> data2 = baseResponse.getData();
                if (data2 == null) {
                    return;
                }
                hotTopicAdapter.addAll(data2);
            }
        };
        hotTopicList.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HotTopicFragment.addObserver$lambda$3(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment.addObserver.2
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
                QuickAdapterHelper quickAdapterHelper = HotTopicFragment.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.hot.HotTopicFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HotTopicFragment.addObserver$lambda$4(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void addObserver$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C220081 c220081;
        HotTopicFragment hotTopicFragment;
        if (continuation instanceof C220081) {
            c220081 = (C220081) continuation;
            int i = c220081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220081.label = i - Integer.MIN_VALUE;
            } else {
                c220081 = new C220081(continuation);
            }
        }
        Object obj = c220081.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220081.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c220081.L$0 = this;
            c220081.label = 1;
            if (super.refresh(z, c220081) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hotTopicFragment = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HotTopicFragment hotTopicFragment2 = (HotTopicFragment) c220081.L$0;
            ResultKt.throwOnFailure(obj);
            hotTopicFragment = hotTopicFragment2;
        }
        CoroutineExtensionsKt.launch$default(hotTopicFragment, Dispatchers.getMain(), (CoroutineStart) null, hotTopicFragment.new C220092(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicFragment$refresh$2 */
    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicFragment$refresh$2", m86453f = "HotTopicFragment.kt", m86454i = {}, m86455l = {150}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220092(Continuation<? super C220092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicFragment.this.new C220092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(HotTopicFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                HotTopicViewModel viewModel = HotTopicFragment.this.getViewModel();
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

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicFragment$onLoad$1 */
    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicFragment$onLoad$1", m86453f = "HotTopicFragment.kt", m86454i = {}, m86455l = {160}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220071(Continuation<? super C220071> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicFragment.this.new C220071(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicViewModel viewModel = HotTopicFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C220071(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: HotTopicFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicFragment$onFailRetry$1", m86453f = "HotTopicFragment.kt", m86454i = {}, m86455l = {166}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220061(Continuation<? super C220061> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HotTopicFragment.this.new C220061(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HotTopicViewModel viewModel = HotTopicFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C220061(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<PostHotTopic.LocalHotTopic, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostHotTopic.LocalHotTopic localHotTopic = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(adapter.getItems(), position);
        if (localHotTopic == null || Intrinsics.areEqual(localHotTopic.getTopicId(), "创建话题") || Intrinsics.areEqual(localHotTopic.getTopicId(), "话题封面")) {
            return;
        }
        PostUtils postUtils = PostUtils.INSTANCE;
        String topicId = localHotTopic.getTopicId();
        String actType = localHotTopic.getActType();
        Context context = getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNull(context);
        postUtils.openTopicDetailPage(topicId, actType, context);
        Logger.viewClick$default(Logger.INSTANCE, "partner_hotdiscussion", BlockEnum.PARTNER_ITEM_HOTDISCUSSION.getBlock(), null, 4, null);
    }
}
