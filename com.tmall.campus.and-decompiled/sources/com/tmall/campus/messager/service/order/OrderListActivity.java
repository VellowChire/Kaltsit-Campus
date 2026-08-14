package com.tmall.campus.messager.service.order;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.service.api.Data;
import com.tmall.campus.messager.service.api.OrderListInfo;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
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

/* JADX INFO: compiled from: OrderListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0016J*\u0010#\u001a\u00020\u001f2\u0010\u0010$\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001bH\u0016J\b\u0010)\u001a\u00020\u001fH\u0016J\u0016\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u001fH\u0002J\b\u0010/\u001a\u00020\u001fH\u0002J\b\u00100\u001a\u00020\u001fH\u0002J\b\u00101\u001a\u00020\u001fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/messager/service/order/OrderListActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "Lcom/tmall/campus/messager/service/api/OrderResponses;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "chatRv", "Landroidx/recyclerview/widget/RecyclerView;", "getChatRv", "()Landroidx/recyclerview/widget/RecyclerView;", "chatRv$delegate", "Lkotlin/Lazy;", "orderListAdapter", "Lcom/tmall/campus/messager/service/order/OrderListAdapter;", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "viewModel", "Lcom/tmall/campus/messager/service/order/OrderListViewModel;", "getViewModel", "()Lcom/tmall/campus/messager/service/order/OrderListViewModel;", "viewModel$delegate", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "loadOrderData", "onFailRetry", "onItemClick", "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "onLoad", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupObservers", "setupRecyclerView", "setupRefreshLayout", "startWork", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OrderListActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemChildClickListener<OrderResponses> {
    public QuickAdapterHelper adapterHelper;
    public OrderListAdapter orderListAdapter;

    /* JADX INFO: renamed from: chatRv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatRv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$chatRv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.f71502rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: refreshLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshLayout = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$refreshLayout$2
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
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<OrderListViewModel>() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final OrderListViewModel invoke() {
            return (OrderListViewModel) new ViewModelProvider(this.this$0).get(OrderListViewModel.class);
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87408getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87408getTrackPageName();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    private final RecyclerView getChatRv() {
        return (RecyclerView) this.chatRv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout.getValue();
    }

    public final OrderListViewModel getViewModel() {
        return (OrderListViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        getViewModel().setBizId(getIntent().getStringExtra("bizId"));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setupRecyclerView();
        setupRefreshLayout();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        setupObservers();
        loadOrderData();
    }

    private final void setupRecyclerView() {
        this.orderListAdapter = new OrderListAdapter();
        RecyclerView chatRv = getChatRv();
        chatRv.setLayoutManager(new LinearLayoutManager(this));
        OrderListAdapter orderListAdapter = this.orderListAdapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (orderListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
            orderListAdapter = null;
        }
        chatRv.setAdapter(orderListAdapter);
        OrderListAdapter orderListAdapter2 = this.orderListAdapter;
        if (orderListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
            orderListAdapter2 = null;
        }
        orderListAdapter2.addOnItemChildClickListener(R$id.btn_send, this);
        OrderListAdapter orderListAdapter3 = this.orderListAdapter;
        if (orderListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
            orderListAdapter3 = null;
        }
        orderListAdapter3.setStateViewLayout(this, R$layout.view_empty);
        OrderListAdapter orderListAdapter4 = this.orderListAdapter;
        if (orderListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
            orderListAdapter4 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(orderListAdapter4).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        RecyclerView chatRv2 = getChatRv();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        chatRv2.setAdapter(quickAdapterHelper.getMAdapter());
    }

    public final void setupRefreshLayout() {
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        Context context = refreshLayout.getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNull(context);
        refreshLayout.setRefreshHeader(new PostRefreshHeader(context));
        refreshLayout.setEnableLoadMore(false);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout2) {
                OrderListActivity.setupRefreshLayout$lambda$2$lambda$1(this.f$0, refreshLayout2);
            }
        });
    }

    public static final void setupRefreshLayout$lambda$2$lambda$1(OrderListActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new OrderListActivity$setupRefreshLayout$1$1$1(this$0, null), 3, (Object) null);
    }

    private final void setupObservers() {
        MutableLiveData<BaseResponse<OrderListInfo>> orderListResponse = getViewModel().getOrderListResponse();
        final Function1<BaseResponse<OrderListInfo>, Unit> function1 = new Function1<BaseResponse<OrderListInfo>, Unit>() { // from class: com.tmall.campus.messager.service.order.OrderListActivity.setupObservers.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<OrderListInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<OrderListInfo> baseResponse) {
                ErrorCode code;
                Data data;
                List<OrderResponses> orderListResponses;
                List listFilterNotNull;
                if (OrderListActivity.this.getRefreshLayout().isRefreshing()) {
                    OrderListActivity.this.getRefreshLayout().finishRefresh();
                }
                OrderListAdapter orderListAdapter = null;
                if (!baseResponse.getIsSuccessful()) {
                    if (OrderListActivity.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    OrderListActivity orderListActivity = OrderListActivity.this;
                    OrderListAdapter orderListAdapter2 = orderListActivity.orderListAdapter;
                    if (orderListAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
                        orderListAdapter2 = null;
                    }
                    orderListAdapter2.submitList(null);
                    orderListActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                OrderListActivity.this.hideLoading();
                OrderListInfo data2 = baseResponse.getData();
                if (data2 == null || (data = data2.getData()) == null || (orderListResponses = data.getOrderListResponses()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(orderListResponses)) == null) {
                    return;
                }
                OrderListAdapter orderListAdapter3 = OrderListActivity.this.orderListAdapter;
                if (orderListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
                    orderListAdapter3 = null;
                }
                orderListAdapter3.setStateViewEnable(true);
                if (OrderListActivity.this.getViewModel().getCurPage() == 1) {
                    OrderListAdapter orderListAdapter4 = OrderListActivity.this.orderListAdapter;
                    if (orderListAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
                    } else {
                        orderListAdapter = orderListAdapter4;
                    }
                    orderListAdapter.submitList(listFilterNotNull);
                    return;
                }
                if (OrderListActivity.this.getViewModel().getCurPage() > 1) {
                    OrderListAdapter orderListAdapter5 = OrderListActivity.this.orderListAdapter;
                    if (orderListAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
                    } else {
                        orderListAdapter = orderListAdapter5;
                    }
                    orderListAdapter.addAll(listFilterNotNull);
                }
            }
        };
        orderListResponse.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OrderListActivity.setupObservers$lambda$3(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.messager.service.order.OrderListActivity.setupObservers.2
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
                QuickAdapterHelper quickAdapterHelper = OrderListActivity.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.order.OrderListActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OrderListActivity.setupObservers$lambda$4(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupObservers$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupObservers$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.order.OrderListActivity$loadOrderData$1 */
    /* JADX INFO: compiled from: OrderListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.order.OrderListActivity$loadOrderData$1", m86453f = "OrderListActivity.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225761(Continuation<? super C225761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OrderListActivity.this.new C225761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderListActivity.this.showLoading();
                OrderListViewModel viewModel = OrderListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadFirstPage(this) == coroutine_suspended) {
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

    public final void loadOrderData() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225761(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.order.OrderListActivity$onLoad$1 */
    /* JADX INFO: compiled from: OrderListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.order.OrderListActivity$onLoad$1", m86453f = "OrderListActivity.kt", m86454i = {}, m86455l = {130}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225781(Continuation<? super C225781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OrderListActivity.this.new C225781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderListViewModel viewModel = OrderListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextPage(this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225781(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.order.OrderListActivity$onFailRetry$1 */
    /* JADX INFO: compiled from: OrderListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.order.OrderListActivity$onFailRetry$1", m86453f = "OrderListActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225771(Continuation<? super C225771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OrderListActivity.this.new C225771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderListViewModel viewModel = OrderListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextPage(this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225771(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        loadOrderData();
        return Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return com.tmall.campus.messager.R$layout.activity_order_list;
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<OrderResponses, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.btn_send) {
            OrderListAdapter orderListAdapter = this.orderListAdapter;
            if (orderListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderListAdapter");
                orderListAdapter = null;
            }
            OrderResponses item = orderListAdapter.getItem(position);
            if (item != null) {
                setResult(-1, new Intent().putExtra(DXDataParserVideoControlConfig.ORDER, item));
                finish();
            }
        }
    }
}
