package com.tmall.campus.home.commodity.p1491ui;

import android.app.Activity;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.CombinedLoadStates;
import androidx.paging.PagingData;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.didi.drouter.annotation.Router;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.commodity.CommodityViewModel;
import com.tmall.campus.home.commodity.adapter.CommodityAdapter;
import com.tmall.campus.home.commodity.adapter.LoadMoreAdapter;
import com.tmall.campus.home.commodity.adapter.RefreshStateAdapter;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CleanableEditText;
import com.tmall.campus.p1499ui.widget.CleanableSearchEditText;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommoditySearchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/search/commodity")
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\u000fH\u0016J\b\u0010.\u001a\u00020\u0017H\u0016J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\b\u00101\u001a\u00020(H\u0002J\b\u00102\u001a\u00020(H\u0016J\u001c\u00103\u001a\u00020*2\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u00010,H\u0002J\u0010\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\u000fH\u0016J\u0010\u00109\u001a\u00020(2\u0006\u00108\u001a\u00020\u000fH\u0016J\b\u0010:\u001a\u00020(H\u0002J\b\u0010;\u001a\u00020(H\u0002J\b\u0010<\u001a\u00020(H\u0002J\u0012\u0010=\u001a\u00020(2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010>\u001a\u00020(H\u0002J\b\u0010?\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%¨\u0006A"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/CommoditySearchActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "cetInput", "Lcom/tmall/campus/ui/widget/CleanableEditText;", "cetSearch", "Lcom/tmall/campus/ui/widget/CleanableSearchEditText;", "commodityAdapter", "Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;", "getCommodityAdapter", "()Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;", "commodityAdapter$delegate", "Lkotlin/Lazy;", "commodityGap", "", "concatAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "ivBack", "Landroid/widget/ImageView;", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "keyword", "", "loadMoreAdapter", "Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter;", "maxInputLength", "refreshHeader", "Lcom/tmall/campus/home/commodity/adapter/RefreshStateAdapter;", "getRefreshHeader", "()Lcom/tmall/campus/home/commodity/adapter/RefreshStateAdapter;", "refreshHeader$delegate", "rvCommodity", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/tmall/campus/home/commodity/CommodityViewModel;", "getViewModel", "()Lcom/tmall/campus/home/commodity/CommodityViewModel;", "viewModel$delegate", "checkGap", "", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "getLayoutId", "getTrackPageName", "initItemOffsets", "initRecyclerView", "initSearchBox", "initView", "isShouldHideKeyboard", "view", "Landroid/view/View;", "event", "keyBoardHide", "height", "keyBoardShow", "registerEditTextChangeListener", "registerKeyboardListener", "requestCommodityByKeyword", "requestCommodityList", "showEmptyUI", "showNoSearchResults", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommoditySearchActivity extends BaseActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public CleanableEditText cetInput;
    public CleanableSearchEditText cetSearch;

    @Nullable
    public ConcatAdapter concatAdapter;
    public ImageView ivBack;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;

    @Nullable
    public String keyword;

    @Nullable
    public LoadMoreAdapter loadMoreAdapter;
    public RecyclerView rvCommodity;
    public final int maxInputLength = 50;
    public final int commodityGap = (int) Resource.getDimens(R$dimen.dp_12);

    /* JADX INFO: renamed from: commodityAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commodityAdapter = LazyKt__LazyJVMKt.lazy(new Function0<CommodityAdapter>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$commodityAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommodityAdapter invoke() {
            return new CommodityAdapter(this.this$0);
        }
    });

    /* JADX INFO: renamed from: refreshHeader$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshHeader = LazyKt__LazyJVMKt.lazy(new Function0<RefreshStateAdapter>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$refreshHeader$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RefreshStateAdapter invoke() {
            return new RefreshStateAdapter();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommodityViewModel>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$viewModel$2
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

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
    }

    public final CommodityAdapter getCommodityAdapter() {
        return (CommodityAdapter) this.commodityAdapter.getValue();
    }

    public final RefreshStateAdapter getRefreshHeader() {
        return (RefreshStateAdapter) this.refreshHeader.getValue();
    }

    public final CommodityViewModel getViewModel() {
        return (CommodityViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_commodity_search;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.cet_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        CleanableSearchEditText cleanableSearchEditText = (CleanableSearchEditText) viewFindViewById;
        this.cetSearch = cleanableSearchEditText;
        ImageView imageView = null;
        if (cleanableSearchEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText = null;
        }
        View viewFindViewById2 = cleanableSearchEditText.findViewById(com.tmall.campus.p1499ui.R$id.cet_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cetInput = (CleanableEditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.rv_commodity);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.rvCommodity = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById4;
        initRecyclerView();
        initSearchBox();
        registerEditTextChangeListener();
        registerKeyboardListener();
        ImageView imageView2 = this.ivBack;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initView.1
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
                CommoditySearchActivity.this.onBackPressed();
            }
        });
        MutableLiveData<Boolean> mutableLiveDataIsFirstPageEmpty = getViewModel().isFirstPageEmpty();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initView.2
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
                RecyclerView recyclerView = null;
                if (bool.booleanValue()) {
                    RecyclerView recyclerView2 = CommoditySearchActivity.this.rvCommodity;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                    } else {
                        recyclerView = recyclerView2;
                    }
                    ViewExtensionsKt.gone(recyclerView);
                    CommoditySearchActivity.this.showNoSearchResults();
                    return;
                }
                RecyclerView recyclerView3 = CommoditySearchActivity.this.rvCommodity;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                } else {
                    recyclerView = recyclerView3;
                }
                ViewExtensionsKt.visible(recyclerView);
                CommoditySearchActivity.this.hideErrorView();
            }
        };
        mutableLiveDataIsFirstPageEmpty.observe(this, new Observer() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommoditySearchActivity.initView$lambda$0(function1, obj);
            }
        });
    }

    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initRecyclerView() {
        this.loadMoreAdapter = new LoadMoreAdapter(new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initRecyclerView.1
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
                CommoditySearchActivity.this.getCommodityAdapter().retry();
            }
        });
        CommodityAdapter commodityAdapter = getCommodityAdapter();
        commodityAdapter.addLoadStateListener(new Function1<CombinedLoadStates, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$initRecyclerView$2$1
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
                if (loadMoreAdapter != null) {
                    loadMoreAdapter.updateLoadState(it);
                }
                this.this$0.getRefreshHeader().updateLoadState(it.getRefresh());
            }
        });
        commodityAdapter.setOnItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$initRecyclerView$2$2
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
                RouterExtensionsKt.openWebViewUrl((Activity) this.this$0, it);
            }
        });
        this.concatAdapter = new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{getRefreshHeader(), getCommodityAdapter(), this.loadMoreAdapter});
        RecyclerView recyclerView = this.rvCommodity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.concatAdapter);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        checkGap();
        initItemOffsets();
    }

    public final void checkGap() {
        try {
            final Method declaredMethod = StaggeredGridLayoutManager.class.getDeclaredMethod("checkForGaps", new Class[0]);
            declaredMethod.setAccessible(true);
            final Method declaredMethod2 = RecyclerView.class.getDeclaredMethod("markItemDecorInsetsDirty", new Class[0]);
            declaredMethod2.setAccessible(true);
            RecyclerView recyclerView = this.rvCommodity;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                recyclerView = null;
            }
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.checkGap.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(@NotNull RecyclerView recyclerView2, int dx, int dy) throws IllegalAccessException, InvocationTargetException {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, dx, dy);
                    Method method = declaredMethod;
                    RecyclerView recyclerView3 = this.rvCommodity;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                        recyclerView3 = null;
                    }
                    Object objInvoke = method.invoke(recyclerView3.getLayoutManager(), new Object[0]);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) objInvoke).booleanValue()) {
                        declaredMethod2.invoke(recyclerView2, new Object[0]);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void initItemOffsets() {
        RecyclerView recyclerView = this.rvCommodity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
            recyclerView = null;
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initItemOffsets.1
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
                    CommoditySearchActivity commoditySearchActivity = CommoditySearchActivity.this;
                    int absoluteAdapterPosition = layoutParams2.getAbsoluteAdapterPosition();
                    if (absoluteAdapterPosition == 0 || absoluteAdapterPosition == 1) {
                        outRect.top = commoditySearchActivity.commodityGap;
                    }
                    if (layoutParams2.getSpanIndex() % 2 == 0) {
                        outRect.left = commoditySearchActivity.commodityGap;
                        outRect.right = commoditySearchActivity.commodityGap / 2;
                    } else {
                        outRect.left = commoditySearchActivity.commodityGap / 2;
                        outRect.right = commoditySearchActivity.commodityGap;
                    }
                }
            }
        });
    }

    public final void initSearchBox() {
        CleanableSearchEditText cleanableSearchEditText = this.cetSearch;
        CleanableSearchEditText cleanableSearchEditText2 = null;
        if (cleanableSearchEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText = null;
        }
        cleanableSearchEditText.setMaxLen(this.maxInputLength);
        CleanableSearchEditText cleanableSearchEditText3 = this.cetSearch;
        if (cleanableSearchEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText3 = null;
        }
        cleanableSearchEditText3.setOnKeyboardSearchListener(new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initSearchBox.1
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
                CommoditySearchActivity.this.requestCommodityByKeyword();
                SoftKeyBoardHelper softKeyBoardHelper = CommoditySearchActivity.this.keyboardHelper;
                if (softKeyBoardHelper != null) {
                    CleanableSearchEditText cleanableSearchEditText4 = CommoditySearchActivity.this.cetSearch;
                    if (cleanableSearchEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
                        cleanableSearchEditText4 = null;
                    }
                    softKeyBoardHelper.hideKeyboard(cleanableSearchEditText4.getWindowToken());
                }
            }
        });
        CleanableSearchEditText cleanableSearchEditText4 = this.cetSearch;
        if (cleanableSearchEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText4 = null;
        }
        cleanableSearchEditText4.setHint(Resource.getString(R$string.please_input_commodity), Integer.valueOf(R$color.color_BFBFBF));
        CleanableSearchEditText cleanableSearchEditText5 = this.cetSearch;
        if (cleanableSearchEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText5 = null;
        }
        cleanableSearchEditText5.setSearchButtonOnClick(new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.initSearchBox.2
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
                CommoditySearchActivity.this.requestCommodityByKeyword();
            }
        });
        CleanableSearchEditText cleanableSearchEditText6 = this.cetSearch;
        if (cleanableSearchEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
        } else {
            cleanableSearchEditText2 = cleanableSearchEditText6;
        }
        cleanableSearchEditText2.requestFocus();
    }

    public final void registerEditTextChangeListener() {
        CleanableSearchEditText cleanableSearchEditText = this.cetSearch;
        if (cleanableSearchEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText = null;
        }
        cleanableSearchEditText.setTextChangeListener(new CleanableEditText.EditTextChangeListener() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.registerEditTextChangeListener.1
            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void beforeTextChanged(@Nullable String s) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void onTextChanged(@Nullable String s, int count) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void afterTextChanged(@Nullable String s) {
                CommoditySearchActivity.this.keyword = s;
                CommoditySearchActivity.this.hideErrorView();
                String str = CommoditySearchActivity.this.keyword;
                if (str == null || str.length() != 0) {
                    return;
                }
                CommoditySearchActivity.this.showEmptyUI();
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$showEmptyUI$1 */
    /* JADX INFO: compiled from: CommoditySearchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommoditySearchActivity$showEmptyUI$1", m86453f = "CommoditySearchActivity.kt", m86454i = {}, m86455l = {189}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222691(Continuation<? super C222691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommoditySearchActivity.this.new C222691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommodityAdapter commodityAdapter = CommoditySearchActivity.this.getCommodityAdapter();
                PagingData pagingDataEmpty = PagingData.INSTANCE.empty();
                this.label = 1;
                if (commodityAdapter.submitData(pagingDataEmpty, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RecyclerView recyclerView = CommoditySearchActivity.this.rvCommodity;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                recyclerView = null;
            }
            ViewExtensionsKt.gone(recyclerView);
            return Unit.INSTANCE;
        }
    }

    public final void showEmptyUI() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C222691(null), 2, (Object) null);
    }

    public final void registerKeyboardListener() {
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        this.keyboardHelper = softKeyBoardHelper;
        softKeyBoardHelper.setListener(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$requestCommodityByKeyword$1 */
    /* JADX INFO: compiled from: CommoditySearchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommoditySearchActivity$requestCommodityByKeyword$1", m86453f = "CommoditySearchActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222671(Continuation<? super C222671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommoditySearchActivity.this.new C222671(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CommoditySearchActivity.this.hideErrorView();
                String str = CommoditySearchActivity.this.keyword;
                if (str == null || str.length() <= 0) {
                    RecyclerView recyclerView = CommoditySearchActivity.this.rvCommodity;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                        recyclerView = null;
                    }
                    ViewExtensionsKt.gone(recyclerView);
                } else {
                    CommoditySearchActivity commoditySearchActivity = CommoditySearchActivity.this;
                    commoditySearchActivity.requestCommodityList(commoditySearchActivity.keyword);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void requestCommodityByKeyword() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C222671(null), 2, (Object) null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (isShouldHideKeyboard(currentFocus, ev)) {
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
                SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
                if (softKeyBoardHelper != null) {
                    softKeyBoardHelper.hideKeyboard(currentFocus != null ? currentFocus.getWindowToken() : null);
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private final boolean isShouldHideKeyboard(View view, MotionEvent event) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        CleanableEditText cleanableEditText = this.cetInput;
        CleanableEditText cleanableEditText2 = null;
        if (cleanableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText = null;
        }
        cleanableEditText.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        CleanableEditText cleanableEditText3 = this.cetInput;
        if (cleanableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
            cleanableEditText3 = null;
        }
        int height = cleanableEditText3.getHeight() + i2;
        CleanableEditText cleanableEditText4 = this.cetInput;
        if (cleanableEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetInput");
        } else {
            cleanableEditText2 = cleanableEditText4;
        }
        int width = cleanableEditText2.getWidth() + i;
        if (event != null) {
            return event.getRawX() <= ((float) i) || event.getRawX() >= ((float) width) || event.getRawY() <= ((float) i2) || event.getRawY() >= ((float) height);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommoditySearchActivity$requestCommodityList$1 */
    /* JADX INFO: compiled from: CommoditySearchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommoditySearchActivity$requestCommodityList$1", m86453f = "CommoditySearchActivity.kt", m86454i = {}, m86455l = {240}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222681(String str, Continuation<? super C222681> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommoditySearchActivity.this.new C222681(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecyclerView recyclerView = CommoditySearchActivity.this.rvCommodity;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                    recyclerView = null;
                }
                recyclerView.scrollToPosition(0);
                Flow flowLoadCommodityFlow$default = CommodityViewModel.loadCommodityFlow$default(CommoditySearchActivity.this.getViewModel(), null, this.$keyword, 1, null);
                final CommoditySearchActivity commoditySearchActivity = CommoditySearchActivity.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.tmall.campus.home.commodity.ui.CommoditySearchActivity.requestCommodityList.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PagingData<CommodityInfo>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull PagingData<CommodityInfo> pagingData, @NotNull Continuation<? super Unit> continuation) {
                        RecyclerView recyclerView2 = commoditySearchActivity.rvCommodity;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rvCommodity");
                            recyclerView2 = null;
                        }
                        ViewExtensionsKt.visible(recyclerView2);
                        Object objSubmitData = commoditySearchActivity.getCommodityAdapter().submitData(pagingData, continuation);
                        return objSubmitData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSubmitData : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowLoadCommodityFlow$default.collect(flowCollector, this) == coroutine_suspended) {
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

    public final void requestCommodityList(String keyword) {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C222681(keyword, null), 2, (Object) null);
    }

    public final void showNoSearchResults() {
        showErrorView(R$drawable.ic_no_result, null, Resource.getString(R$string.search_no_results), false);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_CommoditySearch";
    }
}
