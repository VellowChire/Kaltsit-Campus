package com.tmall.campus.home.commodity.p1491ui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.CombinedLoadStates;
import androidx.paging.PagingData;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.commodity.CommodityViewModel;
import com.tmall.campus.home.commodity.adapter.CommodityAdapter;
import com.tmall.campus.home.commodity.adapter.LoadMoreAdapter;
import com.tmall.campus.home.commodity.adapter.RefreshStateAdapter;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.commodity.manager.PagingManager;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014J\b\u0010\u001c\u001a\u00020\bH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0016J\u0006\u0010&\u001a\u00020\u001fJ\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010(\u001a\u00020\u001fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/CommodityFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "channelType", "", "commodityAdapter", "Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;", "commodityGap", "", "concatAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "loadMoreAdapter", "Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter;", "refreshHeader", "Lcom/tmall/campus/home/commodity/adapter/RefreshStateAdapter;", "getRefreshHeader", "()Lcom/tmall/campus/home/commodity/adapter/RefreshStateAdapter;", "refreshHeader$delegate", "Lkotlin/Lazy;", "rvCommodity", "Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "totalItems", "viewModel", "Lcom/tmall/campus/home/commodity/CommodityViewModel;", "getViewModel", "()Lcom/tmall/campus/home/commodity/CommodityViewModel;", "viewModel$delegate", "getChildRecyclerView", "getFragmentLayoutId", "getPageName", "initAdapter", "", "initItemOffsets", "initLayoutManager", "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "refreshCommodityFlow", "requestCommodityInfo", "startWork", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommodityFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityFragment.kt\ncom/tmall/campus/home/commodity/ui/CommodityFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
public final class CommodityFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String channelType;

    @Nullable
    public CommodityAdapter commodityAdapter;
    public ConcatAdapter concatAdapter;
    public LoadMoreAdapter loadMoreAdapter;

    @Nullable
    public CommodityRecyclerView rvCommodity;
    public int totalItems;
    public final int commodityGap = (int) Resource.getDimens(R$dimen.dp_12);

    /* JADX INFO: renamed from: refreshHeader$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshHeader = LazyKt__LazyJVMKt.lazy(new Function0<RefreshStateAdapter>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment$refreshHeader$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RefreshStateAdapter invoke() {
            return new RefreshStateAdapter();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommodityViewModel>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommodityViewModel invoke() {
            return (CommodityViewModel) new ViewModelProvider(this.this$0).get(CommodityViewModel.class);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RefreshStateAdapter getRefreshHeader() {
        return (RefreshStateAdapter) this.refreshHeader.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommodityViewModel getViewModel() {
        return (CommodityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: CommodityFragment.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/CommodityFragment$Companion;", "", "()V", "KEY_CHANNEL_TYPE", "", "SPAN_COUNT", "", "newInstance", "Lcom/tmall/campus/home/commodity/ui/CommodityFragment;", "channelType", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CommodityFragment newInstance(@Nullable String channelType) {
            CommodityFragment commodityFragment = new CommodityFragment();
            Bundle bundle = new Bundle();
            bundle.putString("commodity_channel", channelType);
            commodityFragment.setArguments(bundle);
            return commodityFragment;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getChildRecyclerView, reason: from getter */
    public final CommodityRecyclerView getRvCommodity() {
        return this.rvCommodity;
    }

    public final void refreshCommodityFlow() {
        CommodityRecyclerView commodityRecyclerView = this.rvCommodity;
        if (commodityRecyclerView != null) {
            commodityRecyclerView.scrollToPosition(0);
        }
        CommodityAdapter commodityAdapter = this.commodityAdapter;
        if (commodityAdapter != null) {
            commodityAdapter.refresh();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_commodity;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.commodityAdapter = new CommodityAdapter(context);
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new CommodityFragment$initView$1$1(this, null), 2, (Object) null);
        this.rvCommodity = (CommodityRecyclerView) contentView.findViewById(R$id.rv_commodity);
        initRecyclerView();
    }

    private final void initRecyclerView() {
        initAdapter();
        initLayoutManager();
        initItemOffsets();
        try {
            final Method declaredMethod = StaggeredGridLayoutManager.class.getDeclaredMethod("checkForGaps", new Class[0]);
            declaredMethod.setAccessible(true);
            final Method declaredMethod2 = RecyclerView.class.getDeclaredMethod("markItemDecorInsetsDirty", new Class[0]);
            declaredMethod2.setAccessible(true);
            CommodityRecyclerView commodityRecyclerView = this.rvCommodity;
            if (commodityRecyclerView != null) {
                commodityRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment.initRecyclerView.1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) throws IllegalAccessException, InvocationTargetException {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        super.onScrolled(recyclerView, dx, dy);
                        Method method = declaredMethod;
                        CommodityRecyclerView commodityRecyclerView2 = this.rvCommodity;
                        Object objInvoke = method.invoke(commodityRecyclerView2 != null ? commodityRecyclerView2.getLayoutManager() : null, new Object[0]);
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objInvoke).booleanValue()) {
                            declaredMethod2.invoke(recyclerView, new Object[0]);
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void initAdapter() {
        this.loadMoreAdapter = new LoadMoreAdapter(new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment.initAdapter.1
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
                CommodityAdapter commodityAdapter = CommodityFragment.this.commodityAdapter;
                if (commodityAdapter != null) {
                    commodityAdapter.retry();
                }
            }
        });
        CommodityAdapter commodityAdapter = this.commodityAdapter;
        if (commodityAdapter != null) {
            commodityAdapter.setOnItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment$initAdapter$2$1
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
                    RouterExtensionsKt.openWebViewUrl(this.this$0, it);
                }
            });
            commodityAdapter.setOnOperationCommodityClick(new Function1<String, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment$initAdapter$2$2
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
                    RouterExtensionsKt.openWebViewUrl(this.this$0, it);
                }
            });
            commodityAdapter.addLoadStateListener(new Function1<CombinedLoadStates, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment$initAdapter$2$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CombinedLoadStates combinedLoadStates) {
                    invoke2(combinedLoadStates);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull CombinedLoadStates it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    LoadMoreAdapter loadMoreAdapter = this.this$0.loadMoreAdapter;
                    if (loadMoreAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadMoreAdapter");
                        loadMoreAdapter = null;
                    }
                    loadMoreAdapter.updateLoadState(it);
                    this.this$0.getRefreshHeader().updateLoadState(it.getRefresh());
                }
            });
        }
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[3];
        adapterArr[0] = getRefreshHeader();
        adapterArr[1] = this.commodityAdapter;
        LoadMoreAdapter loadMoreAdapter = this.loadMoreAdapter;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreAdapter");
            loadMoreAdapter = null;
        }
        adapterArr[2] = loadMoreAdapter;
        ConcatAdapter concatAdapter = new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr);
        this.concatAdapter = concatAdapter;
        CommodityRecyclerView commodityRecyclerView = this.rvCommodity;
        if (commodityRecyclerView == null) {
            return;
        }
        commodityRecyclerView.setAdapter(concatAdapter);
    }

    private final void initLayoutManager() {
        CommodityRecyclerView commodityRecyclerView = this.rvCommodity;
        if (commodityRecyclerView == null) {
            return;
        }
        commodityRecyclerView.setLayoutManager(new StaggeredGridLayoutManager() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment.initLayoutManager.1

            @Nullable
            public Parcelable state;

            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onAttachedToWindow(@Nullable RecyclerView view) {
                onRestoreInstanceState(this.state);
                super.onAttachedToWindow(view);
            }

            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onDetachedFromWindow(@Nullable RecyclerView view, @Nullable RecyclerView.Recycler recycler) {
                this.state = onSaveInstanceState();
                super.onDetachedFromWindow(view, recycler);
            }
        });
    }

    private final void initItemOffsets() {
        CommodityRecyclerView commodityRecyclerView = this.rvCommodity;
        if (commodityRecyclerView != null) {
            commodityRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.commodity.ui.CommodityFragment.initItemOffsets.1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        CommodityFragment commodityFragment = CommodityFragment.this;
                        if (layoutParams2.getSpanIndex() % 2 == 0) {
                            outRect.left = commodityFragment.commodityGap;
                            outRect.right = commodityFragment.commodityGap / 2;
                        } else {
                            outRect.left = commodityFragment.commodityGap / 2;
                            outRect.right = commodityFragment.commodityGap;
                        }
                    }
                }
            });
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("commodity_channel")) == null) {
            return;
        }
        this.channelType = string;
        requestCommodityInfo(string);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommodityFragment$requestCommodityInfo$1 */
    /* JADX INFO: compiled from: CommodityFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommodityFragment$requestCommodityInfo$1", m86453f = "CommodityFragment.kt", m86454i = {}, m86455l = {166}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCommodityFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityFragment.kt\ncom/tmall/campus/home/commodity/ui/CommodityFragment$requestCommodityInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    public static final class C222551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channelType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222551(String str, Continuation<? super C222551> continuation) {
            super(2, continuation);
            this.$channelType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommodityFragment.this.new C222551(this.$channelType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PagingData<CommodityInfo>> flowLoadCommodityFlow$default = CommodityViewModel.loadCommodityFlow$default(CommodityFragment.this.getViewModel(), this.$channelType, null, 2, null);
                CommodityAdapter commodityAdapter = CommodityFragment.this.commodityAdapter;
                if (commodityAdapter != null) {
                    PagingManager pagingManager = PagingManager.INSTANCE;
                    this.label = 1;
                    if (pagingManager.bindPaging(commodityAdapter, flowLoadCommodityFlow$default, this) == coroutine_suspended) {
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

    public final void requestCommodityInfo(String channelType) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C222551(channelType, null), 2, (Object) null);
    }
}
