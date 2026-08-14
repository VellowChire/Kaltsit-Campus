package com.tmall.campus.home.main.p1492ui;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.home.MainViewModel;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.main.adapter.QuickLinkAdapter;
import com.tmall.campus.home.main.bean.QuickLinkDetail;
import com.tmall.campus.home.main.mapper.QuickLinkDetailMapper;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AllQuickLinkActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/main/allQuickLink")
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u001bH\u0016J\u0016\u0010!\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/AllQuickLinkActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "adapter", "Lcom/tmall/campus/home/main/adapter/QuickLinkAdapter;", "mainViewModel", "Lcom/tmall/campus/home/MainViewModel;", "getMainViewModel", "()Lcom/tmall/campus/home/MainViewModel;", "mainViewModel$delegate", "Lkotlin/Lazy;", "margin12", "", "quickLinkDetailMapper", "Lcom/tmall/campus/home/main/mapper/QuickLinkDetailMapper;", "getQuickLinkDetailMapper", "()Lcom/tmall/campus/home/main/mapper/QuickLinkDetailMapper;", "quickLinkDetailMapper$delegate", "rvQuickLink", "Landroidx/recyclerview/widget/RecyclerView;", "getRvQuickLink", "()Landroidx/recyclerview/widget/RecyclerView;", "rvQuickLink$delegate", "getLayoutId", "getTrackPageName", "", "initView", "", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "updateRecyclerView", "quickLinkList", "", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkDetailInfo;", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AllQuickLinkActivity extends BaseScreenshotActivity {
    public QuickLinkAdapter adapter;
    public final int margin12 = (int) Resource.getDimens(R$dimen.dp_12);

    /* JADX INFO: renamed from: rvQuickLink$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvQuickLink = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity$rvQuickLink$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.rv_quick_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mainViewModel = LazyKt__LazyJVMKt.lazy(new Function0<MainViewModel>() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity$mainViewModel$2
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

    /* JADX INFO: renamed from: quickLinkDetailMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy quickLinkDetailMapper = LazyKt__LazyJVMKt.lazy(new Function0<QuickLinkDetailMapper>() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity$quickLinkDetailMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QuickLinkDetailMapper invoke() {
            return new QuickLinkDetailMapper();
        }
    });

    public final RecyclerView getRvQuickLink() {
        return (RecyclerView) this.rvQuickLink.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MainViewModel getMainViewModel() {
        return (MainViewModel) this.mainViewModel.getValue();
    }

    public final QuickLinkDetailMapper getQuickLinkDetailMapper() {
        return (QuickLinkDetailMapper) this.quickLinkDetailMapper.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_all_quicklink;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        QuickLinkAdapter quickLinkAdapter = new QuickLinkAdapter();
        quickLinkAdapter.setOnItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity$initView$1$1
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
        this.adapter = quickLinkAdapter;
        getRvQuickLink().setLayoutManager(new GridLayoutManager(this, 5));
        RecyclerView rvQuickLink = getRvQuickLink();
        QuickLinkAdapter quickLinkAdapter2 = this.adapter;
        if (quickLinkAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickLinkAdapter2 = null;
        }
        rvQuickLink.setAdapter(quickLinkAdapter2);
        MutableLiveData<BaseResponse<QuickLinkDetail>> quickLinkDetail = getMainViewModel().getQuickLinkDetail();
        final Function1<BaseResponse<QuickLinkDetail>, Unit> function1 = new Function1<BaseResponse<QuickLinkDetail>, Unit>() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity.initView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<QuickLinkDetail> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<QuickLinkDetail> baseResponse) {
                AllQuickLinkActivity.this.hideLoading();
                if (baseResponse == null) {
                    return;
                }
                if (baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
                    QuickLinkDetail data = baseResponse.getData();
                    if (data != null) {
                        AllQuickLinkActivity allQuickLinkActivity = AllQuickLinkActivity.this;
                        allQuickLinkActivity.updateRecyclerView((List) BaseMapper.transform$default(allQuickLinkActivity.getQuickLinkDetailMapper(), data, 0, 2, null));
                        return;
                    }
                    return;
                }
                ErrorCode code = baseResponse.getCode();
                if (code != null) {
                    AllQuickLinkActivity.this.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                }
            }
        };
        quickLinkDetail.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AllQuickLinkActivity.initView$lambda$1(function1, obj);
            }
        });
    }

    public static final void initView$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateRecyclerView(List<QuickLinkDetail.QuickLinkDetailInfo> quickLinkList) {
        getRvQuickLink().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.main.ui.AllQuickLinkActivity.updateRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (itemCount >= 1 && childAdapterPosition == itemCount - 1) {
                    outRect.bottom = AllQuickLinkActivity.this.margin12;
                }
            }
        });
        QuickLinkAdapter quickLinkAdapter = this.adapter;
        if (quickLinkAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickLinkAdapter = null;
        }
        quickLinkAdapter.setData(quickLinkList);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.AllQuickLinkActivity$startWork$1 */
    /* JADX INFO: compiled from: AllQuickLinkActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.AllQuickLinkActivity$startWork$1", m86453f = "AllQuickLinkActivity.kt", m86454i = {}, m86455l = {93}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222801(Continuation<? super C222801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AllQuickLinkActivity.this.new C222801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AllQuickLinkActivity.this.showLoading();
                MainViewModel mainViewModel = AllQuickLinkActivity.this.getMainViewModel();
                this.label = 1;
                if (mainViewModel.loadQuickLinkDetail(this) == coroutine_suspended) {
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
        super.startWork();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C222801(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        hideErrorView();
        showLoading();
        Object objLoadQuickLinkDetail = getMainViewModel().loadQuickLinkDetail(continuation);
        return objLoadQuickLinkDetail == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadQuickLinkDetail : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_AllQuickLink";
    }
}
