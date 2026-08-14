package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.widget.MainRefreshHeader;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.PageInfo;
import com.tmall.campus.user.biz.BlackUserResourceData;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BlackUserSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0016J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0016J\b\u0010(\u001a\u00020\u001fH\u0002J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/BlackUserSettingActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "blackUserAdapter", "Lcom/tmall/campus/profile/ui/BlackUserAdapter;", "blackUserViewModel", "Lcom/tmall/campus/profile/ui/BlackUserViewModel;", "getBlackUserViewModel", "()Lcom/tmall/campus/profile/ui/BlackUserViewModel;", "blackUserViewModel$delegate", "Lkotlin/Lazy;", "helper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "pageInfo", "Lcom/tmall/campus/profile/bean/PageInfo;", "removeIndex", "", "rvBlackUser", "Landroidx/recyclerview/widget/RecyclerView;", "getRvBlackUser", "()Landroidx/recyclerview/widget/RecyclerView;", "rvBlackUser$delegate", "smartRefresh", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getSmartRefresh", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "smartRefresh$delegate", "getLayoutId", "getTrackPageName", "", "initRecyclerView", "", "initRefreshLayout", "initView", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDataListener", "startWork", "stopRefresh", "updateView", "data", "Lcom/tmall/campus/user/biz/BlackUserResourceData;", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBlackUserSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackUserSettingActivity.kt\ncom/tmall/campus/profile/ui/BlackUserSettingActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
public final class BlackUserSettingActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public BlackUserAdapter blackUserAdapter;
    public QuickAdapterHelper helper;

    /* JADX INFO: renamed from: rvBlackUser$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvBlackUser = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$rvBlackUser$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.rv_black_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: smartRefresh$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy smartRefresh = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$smartRefresh$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SmartRefreshLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.refresh);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SmartRefreshLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: blackUserViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy blackUserViewModel = LazyKt__LazyJVMKt.lazy(new Function0<BlackUserViewModel>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$blackUserViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BlackUserViewModel invoke() {
            return (BlackUserViewModel) new ViewModelProvider(this.this$0).get(BlackUserViewModel.class);
        }
    });

    @NotNull
    public final PageInfo pageInfo = new PageInfo();
    public int removeIndex = -1;

    public final RecyclerView getRvBlackUser() {
        return (RecyclerView) this.rvBlackUser.getValue();
    }

    public final SmartRefreshLayout getSmartRefresh() {
        return (SmartRefreshLayout) this.smartRefresh.getValue();
    }

    public final BlackUserViewModel getBlackUserViewModel() {
        return (BlackUserViewModel) this.blackUserViewModel.getValue();
    }

    /* JADX INFO: compiled from: BlackUserSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/BlackUserSettingActivity$Companion;", "", "()V", "PAGE_SIZE", "", "TAG", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) BlackUserSettingActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_black_user_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initRefreshLayout();
        initRecyclerView();
        registerDataListener();
    }

    public static final void registerDataListener$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerDataListener() {
        MutableLiveData<BaseResponse<BlackUserResourceData>> blackUserInfo = getBlackUserViewModel().getBlackUserInfo();
        final Function1<BaseResponse<BlackUserResourceData>, Unit> function1 = new Function1<BaseResponse<BlackUserResourceData>, Unit>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity.registerDataListener.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserSettingActivity$registerDataListener$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: BlackUserSettingActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserSettingActivity$registerDataListener$1$1", m86453f = "BlackUserSettingActivity.kt", m86454i = {}, m86455l = {72}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nBlackUserSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackUserSettingActivity.kt\ncom/tmall/campus/profile/ui/BlackUserSettingActivity$registerDataListener$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<BlackUserResourceData> $response;
                int label;
                final /* synthetic */ BlackUserSettingActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<BlackUserResourceData> baseResponse, BlackUserSettingActivity blackUserSettingActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = blackUserSettingActivity;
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
                    String strName;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    QuickAdapterHelper quickAdapterHelper = null;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Log.d("BlackUserSettingActivity", "registerDataListener: response: " + this.$response);
                        this.this$0.stopRefresh();
                        BaseResponse<BlackUserResourceData> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (baseResponse.getIsSuccessful()) {
                            BlackUserResourceData data = this.$response.getData();
                            if (data != null) {
                                this.this$0.updateView(data);
                            }
                            return Unit.INSTANCE;
                        }
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                        BlackUserViewModel blackUserViewModel = this.this$0.getBlackUserViewModel();
                        this.label = 1;
                        obj = blackUserViewModel.hasCache(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        Logger logger = Logger.INSTANCE;
                        String trackPageName = this.this$0.getTrackPageName();
                        StringBuilder sb = new StringBuilder();
                        ErrorCode code = this.$response.getCode();
                        if (code == null || (strName = code.name()) == null) {
                            strName = "";
                        }
                        sb.append(strName);
                        sb.append(this.$response.getMessage());
                        logger.hitCache(trackPageName, "mtop.tmall.campus.member.user.relation.blacklist.get", sb.toString());
                        return Unit.INSTANCE;
                    }
                    ErrorCode code2 = this.$response.getCode();
                    if (code2 != null) {
                        this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code2), ErrorCodeExtensionsKt.getErrorMsg(code2), ErrorCodeExtensionsKt.getErrorTip(code2), ErrorCodeExtensionsKt.enableRetry(code2));
                    }
                    QuickAdapterHelper quickAdapterHelper2 = this.this$0.helper;
                    if (quickAdapterHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("helper");
                    } else {
                        quickAdapterHelper = quickAdapterHelper2;
                    }
                    quickAdapterHelper.setTrailingLoadState(new LoadState.Error(new RuntimeException()));
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<BlackUserResourceData> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<BlackUserResourceData> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) BlackUserSettingActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(baseResponse, BlackUserSettingActivity.this, null), 2, (Object) null);
            }
        };
        blackUserInfo.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BlackUserSettingActivity.registerDataListener$lambda$0(function1, obj);
            }
        });
        MutableLiveData<String> blackUserStatus = getBlackUserViewModel().getBlackUserStatus();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity.registerDataListener.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (BlackUserSettingActivity.this.removeIndex != -1) {
                    BlackUserAdapter blackUserAdapter = BlackUserSettingActivity.this.blackUserAdapter;
                    if (blackUserAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("blackUserAdapter");
                        blackUserAdapter = null;
                    }
                    blackUserAdapter.removeAt(BlackUserSettingActivity.this.removeIndex);
                    BlackUserSettingActivity.this.removeIndex = -1;
                }
            }
        };
        blackUserStatus.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BlackUserSettingActivity.registerDataListener$lambda$1(function12, obj);
            }
        });
    }

    public static final void registerDataListener$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateView(BlackUserResourceData data) {
        try {
            if (data.getUsers() != null) {
                Intrinsics.checkNotNull(data.getUsers(), "null cannot be cast to non-null type kotlin.collections.List<com.tmall.campus.user.biz.BlackUserResourceData.BlackUserInfo?>");
                QuickAdapterHelper quickAdapterHelper = null;
                if (!r1.isEmpty()) {
                    if (this.pageInfo.isFirstPage()) {
                        BlackUserAdapter blackUserAdapter = this.blackUserAdapter;
                        if (blackUserAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("blackUserAdapter");
                            blackUserAdapter = null;
                        }
                        List<BlackUserResourceData.BlackUserInfo> users = data.getUsers();
                        if (!(users instanceof List)) {
                            users = null;
                        }
                        blackUserAdapter.submitList(users);
                    } else {
                        List<BlackUserResourceData.BlackUserInfo> users2 = data.getUsers();
                        if (!(users2 instanceof List)) {
                            users2 = null;
                        }
                        if (users2 != null) {
                            BlackUserAdapter blackUserAdapter2 = this.blackUserAdapter;
                            if (blackUserAdapter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("blackUserAdapter");
                                blackUserAdapter2 = null;
                            }
                            blackUserAdapter2.addAll(users2);
                        }
                    }
                }
                List<BlackUserResourceData.BlackUserInfo> users3 = data.getUsers();
                Intrinsics.checkNotNull(users3, "null cannot be cast to non-null type kotlin.collections.List<com.tmall.campus.user.biz.BlackUserResourceData.BlackUserInfo?>");
                if (users3.size() < 10) {
                    QuickAdapterHelper quickAdapterHelper2 = this.helper;
                    if (quickAdapterHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("helper");
                    } else {
                        quickAdapterHelper = quickAdapterHelper2;
                    }
                    quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(true));
                } else {
                    QuickAdapterHelper quickAdapterHelper3 = this.helper;
                    if (quickAdapterHelper3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("helper");
                    } else {
                        quickAdapterHelper = quickAdapterHelper3;
                    }
                    quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(false));
                }
                this.pageInfo.nextPage();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void initRecyclerView() {
        BlackUserAdapter blackUserAdapter = new BlackUserAdapter();
        blackUserAdapter.setStateViewEnable(true);
        blackUserAdapter.setStateViewLayout(this, R$layout.view_data_empty);
        blackUserAdapter.setRemoveListener(new Function2<String, Integer, Unit>() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$initRecyclerView$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserSettingActivity$initRecyclerView$1$1$1 */
            /* JADX INFO: compiled from: BlackUserSettingActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserSettingActivity$initRecyclerView$1$1$1", m86453f = "BlackUserSettingActivity.kt", m86454i = {}, m86455l = {130}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C226351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $blockHavanaId;
                int label;
                final /* synthetic */ BlackUserSettingActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C226351(BlackUserSettingActivity blackUserSettingActivity, String str, Continuation<? super C226351> continuation) {
                    super(2, continuation);
                    this.this$0 = blackUserSettingActivity;
                    this.$blockHavanaId = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C226351(this.this$0, this.$blockHavanaId, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C226351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        BlackUserViewModel blackUserViewModel = this.this$0.getBlackUserViewModel();
                        String str = this.$blockHavanaId;
                        this.label = 1;
                        if (blackUserViewModel.removeBlackUser(str, "UNBLOCK", this) == coroutine_suspended) {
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

            public final void invoke(@NotNull String blockHavanaId, int i) {
                Intrinsics.checkNotNullParameter(blockHavanaId, "blockHavanaId");
                this.this$0.removeIndex = i;
                CoroutineExtensionsKt.launch$default((AppCompatActivity) this.this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C226351(this.this$0, blockHavanaId, null), 2, (Object) null);
            }
        });
        this.blackUserAdapter = blackUserAdapter;
        try {
            RecyclerView rvBlackUser = getRvBlackUser();
            rvBlackUser.setLayoutManager(new LinearLayoutManager(rvBlackUser.getContext()));
            BlackUserAdapter blackUserAdapter2 = this.blackUserAdapter;
            QuickAdapterHelper quickAdapterHelper = null;
            if (blackUserAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blackUserAdapter");
                blackUserAdapter2 = null;
            }
            rvBlackUser.setAdapter(blackUserAdapter2);
            BlackUserAdapter blackUserAdapter3 = this.blackUserAdapter;
            if (blackUserAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blackUserAdapter");
                blackUserAdapter3 = null;
            }
            this.helper = new QuickAdapterHelper.Builder(blackUserAdapter3).setTrailingLoadStateAdapter(new TrailingLoadStateAdapter.OnTrailingListener() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity.initRecyclerView.3
                @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
                public boolean isAllowLoading() {
                    return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
                }

                @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
                public void onLoad() {
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) BlackUserSettingActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new BlackUserSettingActivity$initRecyclerView$3$onLoad$1(BlackUserSettingActivity.this, null), 2, (Object) null);
                }

                @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
                public void onFailRetry() {
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) BlackUserSettingActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new BlackUserSettingActivity$initRecyclerView$3$onFailRetry$1(BlackUserSettingActivity.this, null), 2, (Object) null);
                }
            }, false).build();
            RecyclerView rvBlackUser2 = getRvBlackUser();
            QuickAdapterHelper quickAdapterHelper2 = this.helper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helper");
            } else {
                quickAdapterHelper = quickAdapterHelper2;
            }
            rvBlackUser2.setAdapter(quickAdapterHelper.getMAdapter());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void initRefreshLayout() {
        MainRefreshHeader mainRefreshHeader = new MainRefreshHeader(this);
        mainRefreshHeader.setRefreshPagPath("assets://pag/profile_refresh.pag");
        getSmartRefresh().setRefreshHeader(mainRefreshHeader);
        getSmartRefresh().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.profile.ui.BlackUserSettingActivity$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                BlackUserSettingActivity.initRefreshLayout$lambda$5(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$5(BlackUserSettingActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new BlackUserSettingActivity$initRefreshLayout$1$1(this$0, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        hideLoading();
        if (getSmartRefresh().isRefreshing()) {
            getSmartRefresh().finishRefresh();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_unblock";
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserSettingActivity$startWork$1 */
    /* JADX INFO: compiled from: BlackUserSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserSettingActivity$startWork$1", m86453f = "BlackUserSettingActivity.kt", m86454i = {}, m86455l = {185}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C226391(Continuation<? super C226391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BlackUserSettingActivity.this.new C226391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BlackUserSettingActivity.this.showLoading();
                BlackUserSettingActivity blackUserSettingActivity = BlackUserSettingActivity.this;
                this.label = 1;
                if (blackUserSettingActivity.refresh(true, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C226391(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object blackUserInfo = getBlackUserViewModel().getBlackUserInfo(this.pageInfo.getPage(), 10, continuation);
        return blackUserInfo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? blackUserInfo : Unit.INSTANCE;
    }
}
