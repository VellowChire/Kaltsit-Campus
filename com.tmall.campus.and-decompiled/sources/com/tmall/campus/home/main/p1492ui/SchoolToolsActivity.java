package com.tmall.campus.home.main.p1492ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.didi.drouter.annotation.Router;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.main.mapper.SchoolToolsMapper;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.bean.SchoolToolsResourceCode;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.SchoolToolsView;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.ToastUtils;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/school/tools")
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/SchoolToolsActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "schoolTool", "Lcom/tmall/campus/ui/widget/SchoolToolsView;", "schoolToolsViewModel", "Lcom/tmall/campus/home/main/ui/SchoolToolsViewModel;", "getSchoolToolsViewModel", "()Lcom/tmall/campus/home/main/ui/SchoolToolsViewModel;", "schoolToolsViewModel$delegate", "Lkotlin/Lazy;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getLayoutId", "", "getStateViewContainer", "Landroid/view/ViewGroup;", "getTrackPageName", "", "initView", "", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDataChangeEvent", "startWork", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SchoolToolsActivity extends BaseScreenshotActivity {
    public SchoolToolsView schoolTool;

    /* JADX INFO: renamed from: schoolToolsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy schoolToolsViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SchoolToolsViewModel>() { // from class: com.tmall.campus.home.main.ui.SchoolToolsActivity$schoolToolsViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SchoolToolsViewModel invoke() {
            return (SchoolToolsViewModel) new ViewModelProvider(this.this$0).get(SchoolToolsViewModel.class);
        }
    });
    public CampusTitleBar titleBar;

    public final SchoolToolsViewModel getSchoolToolsViewModel() {
        return (SchoolToolsViewModel) this.schoolToolsViewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_school_tools;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setErrorBackground(R$color.color_F8F8F8);
        View viewFindViewById = findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleBar = (CampusTitleBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.school_tool);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.schoolTool = (SchoolToolsView) viewFindViewById2;
        CampusTitleBar campusTitleBar = this.titleBar;
        SchoolToolsView schoolToolsView = null;
        if (campusTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            campusTitleBar = null;
        }
        campusTitleBar.setOnLeftClickListener(new View.OnClickListener() { // from class: com.tmall.campus.home.main.ui.SchoolToolsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SchoolToolsActivity.initView$lambda$0(this.f$0, view);
            }
        });
        SchoolToolsView schoolToolsView2 = this.schoolTool;
        if (schoolToolsView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schoolTool");
        } else {
            schoolToolsView = schoolToolsView2;
        }
        schoolToolsView.setOnSchoolToolsItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.home.main.ui.SchoolToolsActivity.initView.2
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
                RouterExtensionsKt.openWebViewUrl((Activity) SchoolToolsActivity.this, it);
            }
        });
        registerDataChangeEvent();
    }

    public static final void initView$lambda$0(SchoolToolsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.SchoolToolsActivity$startWork$1 */
    /* JADX INFO: compiled from: SchoolToolsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.SchoolToolsActivity$startWork$1", m86453f = "SchoolToolsActivity.kt", m86454i = {}, m86455l = {46}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223071(Continuation<? super C223071> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SchoolToolsActivity.this.new C223071(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SchoolToolsActivity.this.showLoading();
                SchoolToolsViewModel schoolToolsViewModel = SchoolToolsActivity.this.getSchoolToolsViewModel();
                this.label = 1;
                if (SchoolToolsViewModel.loadSchoolToolsPageInfo$default(schoolToolsViewModel, null, this, 1, null) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C223071(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        hideErrorView();
        showLoading();
        Object objLoadSchoolToolsPageInfo$default = SchoolToolsViewModel.loadSchoolToolsPageInfo$default(getSchoolToolsViewModel(), null, continuation, 1, null);
        return objLoadSchoolToolsPageInfo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadSchoolToolsPageInfo$default : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_Tools";
    }

    public static final void registerDataChangeEvent$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerDataChangeEvent() {
        MutableLiveData<BaseResponse<SchoolToolsResourceCode>> schoolToolsInfo = getSchoolToolsViewModel().getSchoolToolsInfo();
        final Function1<BaseResponse<SchoolToolsResourceCode>, Unit> function1 = new Function1<BaseResponse<SchoolToolsResourceCode>, Unit>() { // from class: com.tmall.campus.home.main.ui.SchoolToolsActivity.registerDataChangeEvent.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.SchoolToolsActivity$registerDataChangeEvent$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: SchoolToolsActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.SchoolToolsActivity$registerDataChangeEvent$1$1", m86453f = "SchoolToolsActivity.kt", m86454i = {}, m86455l = {69}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nSchoolToolsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchoolToolsActivity.kt\ncom/tmall/campus/home/main/ui/SchoolToolsActivity$registerDataChangeEvent$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<SchoolToolsResourceCode> $response;
                int label;
                final /* synthetic */ SchoolToolsActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<SchoolToolsResourceCode> baseResponse, SchoolToolsActivity schoolToolsActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = schoolToolsActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$response == null) {
                            return Unit.INSTANCE;
                        }
                        this.this$0.hideLoading();
                        if (!this.$response.getIsSuccessful()) {
                            SchoolToolsViewModel schoolToolsViewModel = this.this$0.getSchoolToolsViewModel();
                            this.label = 1;
                            obj = schoolToolsViewModel.hasCache(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (this.$response.getData() == null) {
                                return Unit.INSTANCE;
                            }
                            SchoolToolsResourceCode data = this.$response.getData();
                            List<SchoolToolsResourceCode.SchoolToolsInfo> listDataFilter = data != null ? SchoolToolsMapper.INSTANCE.dataFilter(data) : null;
                            SchoolToolsView schoolToolsView = this.this$0.schoolTool;
                            if (schoolToolsView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("schoolTool");
                                schoolToolsView = null;
                            }
                            schoolToolsView.setLeftData(listDataFilter != null ? SchoolToolsMapper.INSTANCE.transformLeftData(listDataFilter) : null);
                            SchoolToolsView schoolToolsView2 = this.this$0.schoolTool;
                            if (schoolToolsView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("schoolTool");
                                schoolToolsView2 = null;
                            }
                            schoolToolsView2.setRightData(listDataFilter != null ? SchoolToolsMapper.INSTANCE.transformRightData(listDataFilter) : null);
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    ErrorCode code = this.$response.getCode();
                    if (code != null) {
                        BaseResponse<SchoolToolsResourceCode> baseResponse = this.$response;
                        SchoolToolsActivity schoolToolsActivity = this.this$0;
                        String message = baseResponse.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                            schoolToolsActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<SchoolToolsResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<SchoolToolsResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) SchoolToolsActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(baseResponse, SchoolToolsActivity.this, null), 2, (Object) null);
            }
        };
        schoolToolsInfo.observe(this, new Observer() { // from class: com.tmall.campus.home.main.ui.SchoolToolsActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SchoolToolsActivity.registerDataChangeEvent$lambda$1(function1, obj);
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    @Nullable
    public ViewGroup getStateViewContainer() {
        return (ViewGroup) findViewById(R$id.fl_loading);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }
}
