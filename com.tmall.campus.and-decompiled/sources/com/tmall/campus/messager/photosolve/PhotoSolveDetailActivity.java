package com.tmall.campus.messager.photosolve;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveDetailResponse;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveMessage;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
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
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/photoSolve/detail")
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "", "initObserver", "()V", "", "getLayoutId", "()I", "", "getTrackPageName", "()Ljava/lang/String;", "initView", WeexContainerFragment.KEY_INIT_DATA, "startWork", "", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/recyclerview/widget/RecyclerView;", "rv$delegate", "Lkotlin/Lazy;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "rv", "Lcom/tmall/campus/messager/photosolve/PhotoSolveDetailViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/tmall/campus/messager/photosolve/PhotoSolveDetailViewModel;", "viewModel", "Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter;", "adapter", "Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter;", "<init>", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PhotoSolveDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: rv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$rv$2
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

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PhotoSolveDetailViewModel>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PhotoSolveDetailViewModel invoke() {
            return (PhotoSolveDetailViewModel) new ViewModelProvider(this.this$0).get(PhotoSolveDetailViewModel.class);
        }
    });

    @NotNull
    public final PhotoSolveMessageAdapter adapter = new PhotoSolveMessageAdapter();

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$refresh$1 */
    /* JADX INFO: compiled from: PhotoSolveDetailActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity", m86453f = "PhotoSolveDetailActivity.kt", m86454i = {0}, m86455l = {73}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C225541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C225541(Continuation<? super C225541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoSolveDetailActivity.this.refresh(false, this);
        }
    }

    private final RecyclerView getRv() {
        return (RecyclerView) this.rv.getValue();
    }

    public final PhotoSolveDetailViewModel getViewModel() {
        return (PhotoSolveDetailViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_photo_solve_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_photosolve_detail";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        getRv().setLayoutManager(new LinearLayoutManager(this));
        getRv().setAdapter(new QuickAdapterHelper.Builder(this.adapter).build().getMAdapter());
        this.adapter.addOnItemChildClickListener(R$id.f71501iv, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$$ExternalSyntheticLambda0
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PhotoSolveDetailActivity.initView$lambda$0(this.f$0, baseQuickAdapter, view, i);
            }
        });
        initObserver();
    }

    public static final void initView$lambda$0(PhotoSolveDetailActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        PhotoSolveMessage item = this$0.adapter.getItem(i);
        if (item == null) {
            return;
        }
        String localImagePath = item.getLocalImagePath();
        if (localImagePath == null && (localImagePath = item.getImage()) == null) {
            return;
        }
        PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this$0, 0, CollectionsKt__CollectionsJVMKt.listOf(localImagePath), false, null, 16, null);
    }

    private final void initObserver() {
        MutableLiveData<BaseResponse<PhotoSolveDetailResponse>> result = getViewModel().getResult();
        final Function1<BaseResponse<PhotoSolveDetailResponse>, Unit> function1 = new Function1<BaseResponse<PhotoSolveDetailResponse>, Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity.initObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<PhotoSolveDetailResponse> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<PhotoSolveDetailResponse> baseResponse) {
                ErrorCode code;
                List<PhotoSolveMessage> result2;
                List listFilterNotNull = null;
                if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                    if (baseResponse == null || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    PhotoSolveDetailActivity photoSolveDetailActivity = PhotoSolveDetailActivity.this;
                    photoSolveDetailActivity.adapter.submitList(null);
                    photoSolveDetailActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                PhotoSolveDetailActivity.this.hideLoading();
                PhotoSolveMessageAdapter photoSolveMessageAdapter = PhotoSolveDetailActivity.this.adapter;
                PhotoSolveDetailResponse data = baseResponse.getData();
                if (data != null && (result2 = data.getResult()) != null) {
                    listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(result2);
                }
                photoSolveMessageAdapter.submitList(listFilterNotNull);
            }
        };
        result.observe(this, new Observer() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhotoSolveDetailActivity.initObserver$lambda$1(function1, obj);
            }
        });
    }

    public static final void initObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        Integer intOrNull;
        PhotoSolveDetailViewModel viewModel = getViewModel();
        String stringExtra = getIntent().getStringExtra("id");
        viewModel.setId((stringExtra == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra)) == null) ? 0 : intOrNull.intValue());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        showLoading();
        getViewModel().getDetail();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C225541 c225541;
        PhotoSolveDetailActivity photoSolveDetailActivity;
        if (continuation instanceof C225541) {
            c225541 = (C225541) continuation;
            int i = c225541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225541.label = i - Integer.MIN_VALUE;
            } else {
                c225541 = new C225541(continuation);
            }
        }
        Object obj = c225541.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c225541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c225541.L$0 = this;
            c225541.label = 1;
            if (super.refresh(z, c225541) == coroutine_suspended) {
                return coroutine_suspended;
            }
            photoSolveDetailActivity = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PhotoSolveDetailActivity photoSolveDetailActivity2 = (PhotoSolveDetailActivity) c225541.L$0;
            ResultKt.throwOnFailure(obj);
            photoSolveDetailActivity = photoSolveDetailActivity2;
        }
        CoroutineExtensionsKt.launch$default((AppCompatActivity) photoSolveDetailActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) photoSolveDetailActivity.new C225552(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$refresh$2 */
    /* JADX INFO: compiled from: PhotoSolveDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity$refresh$2", m86453f = "PhotoSolveDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225552(Continuation<? super C225552> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PhotoSolveDetailActivity.this.new C225552(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhotoSolveDetailActivity.this.showLoading();
            PhotoSolveDetailActivity.this.getViewModel().getDetail();
            return Unit.INSTANCE;
        }
    }
}
