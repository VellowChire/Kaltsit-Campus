package com.tmall.campus.community.portrait.p1488ui;

import android.net.Uri;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.portrait.AIPhotoManager;
import com.tmall.campus.community.portrait.adapter.AIPhotoListAdapter;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.AIPhotoTasks;
import com.tmall.campus.community.portrait.bean.Advertising;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.notification.NotificationUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/aiPortrait/list")
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 72\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00030\u0005:\u00017B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020$H\u0002J\b\u0010+\u001a\u00020$H\u0002J\b\u0010,\u001a\u00020$H\u0016J*\u0010-\u001a\u00020$2\u0010\u0010.\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'H\u0016J\b\u00103\u001a\u00020$H\u0016J*\u00104\u001a\u00020$2\u0010\u0010.\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'H\u0016J\b\u00105\u001a\u00020$H\u0016J\b\u00106\u001a\u00020$H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b \u0010!¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIPhotoListActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "aiPhotoListAdapter", "Lcom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter;", "getAiPhotoListAdapter", "()Lcom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter;", "aiPhotoListAdapter$delegate", "Lkotlin/Lazy;", AtomString.ATOM_EXT_button, "Landroid/widget/Button;", "getButton", "()Landroid/widget/Button;", "button$delegate", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "rv$delegate", "viewModel", "Lcom/tmall/campus/community/portrait/ui/AIPhotoListViewModel;", "getViewModel", "()Lcom/tmall/campus/community/portrait/ui/AIPhotoListViewModel;", "viewModel$delegate", "addObserver", "", "checkPushPermission", "getLayoutId", "", "getTrackPageName", "", "initRefreshLayout", "initRv", "initView", AtomString.ATOM_EXT_onClick, "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "onFailRetry", "onItemClick", "onLoad", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIPhotoListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoListActivity.kt\ncom/tmall/campus/community/portrait/ui/AIPhotoListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n350#2,7:220\n*S KotlinDebug\n*F\n+ 1 AIPhotoListActivity.kt\ncom/tmall/campus/community/portrait/ui/AIPhotoListActivity\n*L\n168#1:220,7\n*E\n"})
public final class AIPhotoListActivity extends BaseActivity implements BaseQuickAdapter.OnItemClickListener<AIPhotoDetailResource.AIPhotoDetailInfo>, TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemChildClickListener<AIPhotoDetailResource.AIPhotoDetailInfo> {
    public QuickAdapterHelper adapterHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AIPhotoListViewModel>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AIPhotoListViewModel invoke() {
            return (AIPhotoListViewModel) new ViewModelProvider(this.this$0).get(AIPhotoListViewModel.class);
        }
    });

    /* JADX INFO: renamed from: rv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$rv$2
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
    public final Lazy refreshLayout = LazyKt__LazyJVMKt.lazy(new Function0<SmartRefreshLayout>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$refreshLayout$2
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

    /* JADX INFO: renamed from: button$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy button = LazyKt__LazyJVMKt.lazy(new Function0<Button>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$button$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Button invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Button) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: aiPhotoListAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy aiPhotoListAdapter = LazyKt__LazyJVMKt.lazy(new Function0<AIPhotoListAdapter>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$aiPhotoListAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AIPhotoListAdapter invoke() {
            return new AIPhotoListAdapter();
        }
    });

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    public final AIPhotoListViewModel getViewModel() {
        return (AIPhotoListViewModel) this.viewModel.getValue();
    }

    private final RecyclerView getRv() {
        return (RecyclerView) this.rv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout.getValue();
    }

    public final Button getButton() {
        return (Button) this.button.getValue();
    }

    public final AIPhotoListAdapter getAiPhotoListAdapter() {
        return (AIPhotoListAdapter) this.aiPhotoListAdapter.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_ai_photo_list;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        initRefreshLayout();
        initRv();
    }

    public final void initRv() {
        getAiPhotoListAdapter().setOnItemClickListener(this);
        getAiPhotoListAdapter().addOnItemChildClickListener(R$id.tv_retry, this);
        getAiPhotoListAdapter().setStateViewLayout(this, R$layout.view_tasks_empty);
        this.adapterHelper = new QuickAdapterHelper.Builder(getAiPhotoListAdapter()).setTrailingLoadStateAdapter(new AIListTrailingLoadStateAdapter()).setTrailingLoadStateAdapter(this).build();
        RecyclerView rv = getRv();
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        rv.setAdapter(quickAdapterHelper.getMAdapter());
        getRv().setLayoutManager(new LinearLayoutManager(this));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        checkPushPermission();
        addObserver();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C216941(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$startWork$1 */
    /* JADX INFO: compiled from: AIPhotoListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListActivity$startWork$1", m86453f = "AIPhotoListActivity.kt", m86454i = {}, m86455l = {89}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216941(Continuation<? super C216941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIPhotoListActivity.this.new C216941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIPhotoListActivity.this.showLoading();
                AIPhotoListViewModel viewModel = AIPhotoListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadFirstTasksPage(this) == coroutine_suspended) {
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

    public final void checkPushPermission() {
        long longConfig = ConfigUtils.readLongConfig("ai_task_push_tip_interval", 0L);
        if (NotificationUtils.INSTANCE.isNotificationEnable() || !TimeUtils.INSTANCE.isThanInterval(System.currentTimeMillis(), ((Number) KVPreferences.INSTANCE.get("close_ai_task_open_notice_time", 0L)).longValue(), longConfig)) {
            return;
        }
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.want_to_send_notice), Resource.getString(R$string.notice_you_at_first_time), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setContentGravity(17);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$checkPushPermission$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                try {
                    JumpPathUtils.INSTANCE.openNotifySettings(this.this$0);
                } catch (Exception unused) {
                    JumpPathUtils.openSettings(this.this$0);
                }
                KVPreferences.INSTANCE.put("close_ai_task_open_notice_time", Long.valueOf(System.currentTimeMillis()));
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    public static final void addObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void addObserver() {
        MutableLiveData<BaseResponse<AIPhotoTasks>> aiPhotoTasks = getViewModel().getAiPhotoTasks();
        final Function1<BaseResponse<AIPhotoTasks>, Unit> function1 = new Function1<BaseResponse<AIPhotoTasks>, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity.addObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<AIPhotoTasks> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final BaseResponse<AIPhotoTasks> baseResponse) {
                ErrorCode code;
                Collection arrayList;
                Advertising advertising;
                List<AIPhotoDetailResource.AIPhotoDetailInfo> myTasks;
                if (AIPhotoListActivity.this.getRefreshLayout().isRefreshing()) {
                    AIPhotoListActivity.this.getRefreshLayout().finishRefresh();
                }
                String title = null;
                if (!baseResponse.getIsSuccessful()) {
                    if (AIPhotoListActivity.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    AIPhotoListActivity aIPhotoListActivity = AIPhotoListActivity.this;
                    aIPhotoListActivity.getAiPhotoListAdapter().submitList(null);
                    aIPhotoListActivity.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                AIPhotoListActivity.this.hideLoading();
                AIPhotoTasks data = baseResponse.getData();
                if (data == null || (myTasks = data.getMyTasks()) == null || (arrayList = CollectionsKt___CollectionsKt.filterNotNull(myTasks)) == null) {
                    arrayList = new ArrayList();
                }
                AIPhotoListActivity.this.getAiPhotoListAdapter().setStateViewEnable(true);
                if (AIPhotoListActivity.this.getViewModel().getCurPage() <= 1) {
                    AIPhotoListActivity.this.getAiPhotoListAdapter().submitList(arrayList);
                } else {
                    AIPhotoListActivity.this.getAiPhotoListAdapter().addAll(arrayList);
                }
                AIPhotoTasks data2 = baseResponse.getData();
                if (data2 != null && (advertising = data2.getAdvertising()) != null) {
                    title = advertising.getTitle();
                }
                if (title == null || StringsKt__StringsJVMKt.isBlank(title) || AIPhotoListActivity.this.getAiPhotoListAdapter().getItems().isEmpty()) {
                    AIPhotoListActivity.this.getButton().setVisibility(8);
                    return;
                }
                AIPhotoListActivity.this.getButton().setVisibility(0);
                AIPhotoListActivity.this.getButton().setText(title);
                Button button = AIPhotoListActivity.this.getButton();
                final AIPhotoListActivity aIPhotoListActivity2 = AIPhotoListActivity.this;
                ViewExtensionsKt.setOnThrottleClickListener(button, new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity.addObserver.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        Advertising advertising2;
                        String url;
                        Logger logger = Logger.INSTANCE;
                        Logger.viewClick$default(logger, "page_AI_photo_records", BlockEnum.MARKETING_BUTTON.getBlock(), null, 4, null);
                        try {
                            AIPhotoTasks data3 = baseResponse.getData();
                            if (data3 != null && (advertising2 = data3.getAdvertising()) != null && (url = advertising2.getUrl()) != null) {
                                Logger.i$default(logger, "AIPhotoList", "advertisingUrl: " + url, null, 4, null);
                                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                if (iNavigator != null) {
                                    AIPhotoListActivity aIPhotoListActivity3 = aIPhotoListActivity2;
                                    Uri uri = Uri.parse(url);
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                    iNavigator.openPage(aIPhotoListActivity3, uri);
                                }
                            }
                        } catch (Exception e) {
                            Logger.e$default(Logger.INSTANCE, "AIPhotoList", String.valueOf(e.getMessage()), null, 4, null);
                        }
                    }
                });
            }
        };
        aiPhotoTasks.observe(this, new Observer() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIPhotoListActivity.addObserver$lambda$1(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity.addObserver.2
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
                QuickAdapterHelper quickAdapterHelper = AIPhotoListActivity.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIPhotoListActivity.addObserver$lambda$2(function12, obj);
            }
        });
        MutableLiveData<BaseResponse<AIPhotoDetailResource>> regenerateAIPhotoTask = getViewModel().getRegenerateAIPhotoTask();
        final Function1<BaseResponse<AIPhotoDetailResource>, Unit> function13 = new Function1<BaseResponse<AIPhotoDetailResource>, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity.addObserver.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<AIPhotoDetailResource> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<AIPhotoDetailResource> baseResponse) {
                AIPhotoDetailResource.AIPhotoDetailInfo myTask;
                AIPhotoDetailResource data = baseResponse.getData();
                if (data == null || (myTask = data.getMyTask()) == null) {
                    return;
                }
                AIPhotoListActivity aIPhotoListActivity = AIPhotoListActivity.this;
                Iterator<AIPhotoDetailResource.AIPhotoDetailInfo> it = aIPhotoListActivity.getAiPhotoListAdapter().getItems().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(it.next().getId(), myTask.getId())) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i <= -1 || i >= aIPhotoListActivity.getAiPhotoListAdapter().getItems().size()) {
                    return;
                }
                aIPhotoListActivity.getAiPhotoListAdapter().set(i, myTask);
            }
        };
        regenerateAIPhotoTask.observe(this, new Observer() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIPhotoListActivity.addObserver$lambda$3(function13, obj);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(AIPhotoDetailResource.AIPhotoDetailInfo.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIPhotoListActivity.addObserver$lambda$6(this.f$0, (AIPhotoDetailResource.AIPhotoDetailInfo) obj);
            }
        }, 6, null);
    }

    public static final void addObserver$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void addObserver$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void addObserver$lambda$6(AIPhotoListActivity this$0, AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator<AIPhotoDetailResource.AIPhotoDetailInfo> it = this$0.getAiPhotoListAdapter().getItems().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), aIPhotoDetailInfo.getId())) {
                break;
            } else {
                i++;
            }
        }
        if (i <= -1 || i >= this$0.getAiPhotoListAdapter().getItems().size()) {
            return;
        }
        AIPhotoListAdapter aiPhotoListAdapter = this$0.getAiPhotoListAdapter();
        Intrinsics.checkNotNull(aIPhotoDetailInfo);
        aiPhotoListAdapter.set(i, aIPhotoDetailInfo);
    }

    private final void initRefreshLayout() {
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(this));
        getRefreshLayout().setEnableLoadMore(false);
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$$ExternalSyntheticLambda4
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                AIPhotoListActivity.initRefreshLayout$lambda$7(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$7(AIPhotoListActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new AIPhotoListActivity$initRefreshLayout$1$1(this$0, null), 3, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_AI_photo_records";
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<AIPhotoDetailResource.AIPhotoDetailInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = (AIPhotoDetailResource.AIPhotoDetailInfo) CollectionsKt___CollectionsKt.getOrNull(adapter.getItems(), position);
        if (aIPhotoDetailInfo == null) {
            return;
        }
        if (Intrinsics.areEqual(aIPhotoDetailInfo.getStatus(), "EXECUTING") || Intrinsics.areEqual(aIPhotoDetailInfo.getStatus(), "WAITING_EXECUTE")) {
            String string = getString(R$string.wait_for_ai_generation);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
        } else if (Intrinsics.areEqual(aIPhotoDetailInfo.getStatus(), "SUCCESS")) {
            AIRealDetailActivity.INSTANCE.start(this, String.valueOf(aIPhotoDetailInfo.getId()), JSON.toJSONString(aIPhotoDetailInfo));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onLoad$1 */
    /* JADX INFO: compiled from: AIPhotoListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onLoad$1", m86453f = "AIPhotoListActivity.kt", m86454i = {}, m86455l = {200}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216931(Continuation<? super C216931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIPhotoListActivity.this.new C216931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIPhotoListViewModel viewModel = AIPhotoListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextTasksPage(this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C216931(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onFailRetry$1 */
    /* JADX INFO: compiled from: AIPhotoListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onFailRetry$1", m86453f = "AIPhotoListActivity.kt", m86454i = {}, m86455l = {206}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216911(Continuation<? super C216911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIPhotoListActivity.this.new C216911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIPhotoListViewModel viewModel = AIPhotoListActivity.this.getViewModel();
                this.label = 1;
                if (viewModel.loadNextTasksPage(this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C216911(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onItemClick$1 */
    /* JADX INFO: compiled from: AIPhotoListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListActivity$onItemClick$1", m86453f = "AIPhotoListActivity.kt", m86454i = {0}, m86455l = {214}, m86456m = "invokeSuspend", m86457n = {"item"}, m86458s = {"L$0"})
    public static final class C216921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseQuickAdapter<AIPhotoDetailResource.AIPhotoDetailInfo, ?> $adapter;
        final /* synthetic */ int $position;
        Object L$0;
        int label;
        final /* synthetic */ AIPhotoListActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216921(BaseQuickAdapter<AIPhotoDetailResource.AIPhotoDetailInfo, ?> baseQuickAdapter, int i, AIPhotoListActivity aIPhotoListActivity, Continuation<? super C216921> continuation) {
            super(2, continuation);
            this.$adapter = baseQuickAdapter;
            this.$position = i;
            this.this$0 = aIPhotoListActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216921(this.$adapter, this.$position, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String id;
            Integer intOrNull;
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo2 = (AIPhotoDetailResource.AIPhotoDetailInfo) CollectionsKt___CollectionsKt.getOrNull(this.$adapter.getItems(), this.$position);
                AIPhotoListViewModel viewModel = this.this$0.getViewModel();
                if (aIPhotoDetailInfo2 == null || (id = aIPhotoDetailInfo2.getId()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(id)) == null) {
                    return Unit.INSTANCE;
                }
                int iIntValue = intOrNull.intValue();
                this.L$0 = aIPhotoDetailInfo2;
                this.label = 1;
                if (viewModel.regenerateAiPhoto(iIntValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aIPhotoDetailInfo = aIPhotoDetailInfo2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aIPhotoDetailInfo = (AIPhotoDetailResource.AIPhotoDetailInfo) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            AIPhotoManager.INSTANCE.setCurrentAITaskId(aIPhotoDetailInfo.getId());
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<AIPhotoDetailResource.AIPhotoDetailInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.tv_retry) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C216921(adapter, position, this, null), 3, (Object) null);
        }
    }
}
