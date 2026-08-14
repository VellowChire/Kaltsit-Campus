package com.tmall.campus.community.community.p1487ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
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
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.adapter.FollowFansAdapter;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowFansFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 E2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00030\u00052\u00020\u0006:\u0001EB\u0005¢\u0006\u0002\u0010\u0007J\b\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020\u0016H\u0016J\b\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u000200H\u0016J\u0010\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020+H\u0002J\u0010\u00104\u001a\u00020)2\u0006\u00103\u001a\u00020+H\u0002J\u0010\u00105\u001a\u00020)2\u0006\u00103\u001a\u00020+H\u0016J*\u00106\u001a\u00020)2\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003072\u0006\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020\u0016H\u0016J\b\u0010:\u001a\u00020)H\u0016J*\u0010;\u001a\u00020)2\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003072\u0006\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020\u0016H\u0016J\b\u0010<\u001a\u00020)H\u0016J\u0016\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020?H\u0096@¢\u0006\u0002\u0010@J\b\u0010A\u001a\u00020)H\u0016J\u0018\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u0002002\u0006\u0010D\u001a\u000200H\u0016R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b%\u0010&¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowFansFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/ui/bean/FollowedUser;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "adapter", "Lcom/tmall/campus/community/community/adapter/FollowFansAdapter;", "getAdapter", "()Lcom/tmall/campus/community/community/adapter/FollowFansAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "followPos", "", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "setRefreshLayout", "(Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;)V", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "viewModel", "Lcom/tmall/campus/community/community/ui/FollowFansViewModel;", "getViewModel", "()Lcom/tmall/campus/community/community/ui/FollowFansViewModel;", "viewModel$delegate", "addObserver", "", "getEmptyView", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getFragmentLayoutId", "getOwnerKey", "", "getPageName", "initRefreshLayout", "contentView", "initRv", "initView", AtomString.ATOM_EXT_onClick, "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "position", "onFailRetry", "onItemClick", "onLoad", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "updateFollowView", "havanaId", "followStatus", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFollowFansFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FollowFansFragment.kt\ncom/tmall/campus/community/community/ui/FollowFansFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n1864#2,3:228\n*S KotlinDebug\n*F\n+ 1 FollowFansFragment.kt\ncom/tmall/campus/community/community/ui/FollowFansFragment\n*L\n112#1:228,3\n*E\n"})
public final class FollowFansFragment extends BaseFragment implements BaseQuickAdapter.OnItemClickListener<FollowedUser>, TrailingLoadStateAdapter.OnTrailingListener, BaseQuickAdapter.OnItemChildClickListener<FollowedUser>, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public int followPos;
    public SmartRefreshLayout refreshLayout;
    public RecyclerView rv;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<FollowFansViewModel>() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FollowFansViewModel invoke() {
            return (FollowFansViewModel) new ViewModelProvider(this.this$0).get(FollowFansViewModel.class);
        }
    });

    /* JADX INFO: renamed from: attentionManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$attentionManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final AttentionManager invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return new AttentionManager(activity, this.this$0);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt__LazyJVMKt.lazy(new Function0<FollowFansAdapter>() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FollowFansAdapter invoke() {
            return new FollowFansAdapter();
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansFragment$refresh$1 */
    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansFragment", m86453f = "FollowFansFragment.kt", m86454i = {0}, m86455l = {189}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216241 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216241(Continuation<? super C216241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FollowFansFragment.this.refresh(false, this);
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowFansFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/community/ui/FollowFansFragment;", "type", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FollowFansFragment newInstance(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            FollowFansFragment followFansFragment = new FollowFansFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("type", type);
            followFansFragment.setArguments(bundle);
            return followFansFragment;
        }
    }

    public final FollowFansViewModel getViewModel() {
        return (FollowFansViewModel) this.viewModel.getValue();
    }

    private final AttentionManager getAttentionManager() {
        return (AttentionManager) this.attentionManager.getValue();
    }

    @NotNull
    public final SmartRefreshLayout getRefreshLayout() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            return smartRefreshLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    public final void setRefreshLayout(@NotNull SmartRefreshLayout smartRefreshLayout) {
        Intrinsics.checkNotNullParameter(smartRefreshLayout, "<set-?>");
        this.refreshLayout = smartRefreshLayout;
    }

    @NotNull
    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.rv;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final void setRv(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rv = recyclerView;
    }

    public final FollowFansAdapter getAdapter() {
        return (FollowFansAdapter) this.adapter.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_follower_fans;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        initRefreshLayout(contentView);
        initRv(contentView);
        setErrorBackground(R$color.color_F4F4F4);
        setLoadingBgColor(R$color.color_F4F4F4);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        addObserver();
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216261(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansFragment$startWork$1 */
    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansFragment$startWork$1", m86453f = "FollowFansFragment.kt", m86454i = {}, m86455l = {76}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216261(Continuation<? super C216261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FollowFansFragment.this.new C216261(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(FollowFansFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                FollowFansViewModel viewModel = FollowFansFragment.this.getViewModel();
                Bundle arguments = FollowFansFragment.this.getArguments();
                String string = arguments != null ? arguments.getString("type") : null;
                if (string == null) {
                    string = "FOLLOW";
                }
                viewModel.setType(string);
                FollowFansViewModel viewModel2 = FollowFansFragment.this.getViewModel();
                this.label = 1;
                if (viewModel2.loadFirstPage(this) == coroutine_suspended) {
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
        MutableLiveData<BaseResponse<FollowedUserResponse>> followedUserResponse = getViewModel().getFollowedUserResponse();
        final Function1<BaseResponse<FollowedUserResponse>, Unit> function1 = new Function1<BaseResponse<FollowedUserResponse>, Unit>() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment.addObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<FollowedUserResponse> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<FollowedUserResponse> baseResponse) {
                ErrorCode code;
                List<FollowedUser> list;
                List listFilterNotNull;
                if (FollowFansFragment.this.getRefreshLayout().isRefreshing()) {
                    FollowFansFragment.this.getRefreshLayout().finishRefresh();
                }
                if (!baseResponse.getIsSuccessful()) {
                    if (FollowFansFragment.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    FollowFansFragment followFansFragment = FollowFansFragment.this;
                    followFansFragment.getAdapter().submitList(null);
                    followFansFragment.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                FollowFansFragment.this.hideLoading();
                FollowedUserResponse data = baseResponse.getData();
                if (data == null || (list = data.getList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                    return;
                }
                FollowFansFragment.this.getAdapter().setStateViewEnable(true);
                if (FollowFansFragment.this.getViewModel().getCurPage() == 1) {
                    FollowFansFragment.this.getAdapter().submitList(listFilterNotNull);
                } else if (FollowFansFragment.this.getViewModel().getCurPage() > 1) {
                    FollowFansFragment.this.getAdapter().addAll(listFilterNotNull);
                }
                if (FollowFansFragment.this.getActivity() instanceof FollowFansActivity) {
                    FragmentActivity activity = FollowFansFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.tmall.campus.community.community.ui.FollowFansActivity");
                    FollowFansActivity followFansActivity = (FollowFansActivity) activity;
                    String type = FollowFansFragment.this.getViewModel().getType();
                    FollowedUserResponse data2 = baseResponse.getData();
                    followFansActivity.updateCount(type, data2 != null ? data2.getCount() : null);
                }
            }
        };
        followedUserResponse.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowFansFragment.addObserver$lambda$0(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment.addObserver.2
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
                QuickAdapterHelper quickAdapterHelper = FollowFansFragment.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowFansFragment.addObserver$lambda$1(function12, obj);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(AttentionEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowFansFragment.addObserver$lambda$4(this.f$0, (AttentionEvent) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void addObserver$lambda$4(FollowFansFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = 0;
        for (Object obj : this$0.getAdapter().getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FollowedUser followedUser = (FollowedUser) obj;
            if (Intrinsics.areEqual(followedUser.getId(), attentionEvent.getHavanaId())) {
                followedUser.setFollowedStatus(attentionEvent.getFollowStatus());
                this$0.getAdapter().notifyItemChanged(i);
                FragmentActivity activity = this$0.getActivity();
                if (activity == null || !(activity instanceof FollowFansActivity)) {
                    return;
                }
                if (Intrinsics.areEqual(followedUser.getFollowedStatus(), FollowStatus.UNFOLLOW.getStatus()) && Intrinsics.areEqual(this$0.getViewModel().getType(), "FOLLOW")) {
                    ((FollowFansActivity) activity).updateCount("FOLLOW", Integer.valueOf(r7.getFollowerCount() - 1));
                    return;
                }
                if (Intrinsics.areEqual(followedUser.getFollowedStatus(), FollowStatus.FANS_FOLLOWED.getStatus()) && Intrinsics.areEqual(this$0.getViewModel().getType(), "FANS")) {
                    ((FollowFansActivity) activity).updateCount("FOLLOW", Integer.valueOf(r7.getFollowerCount() - 1));
                    return;
                }
                if (Intrinsics.areEqual(followedUser.getFollowedStatus(), FollowStatus.FOLLOWED.getStatus()) && Intrinsics.areEqual(this$0.getViewModel().getType(), "FOLLOW")) {
                    FollowFansActivity followFansActivity = (FollowFansActivity) activity;
                    followFansActivity.updateCount("FOLLOW", Integer.valueOf(followFansActivity.getFollowerCount() + 1));
                    return;
                } else {
                    if (Intrinsics.areEqual(followedUser.getFollowedStatus(), FollowStatus.ALL_FOLLOWED.getStatus()) && Intrinsics.areEqual(this$0.getViewModel().getType(), "FANS")) {
                        FollowFansActivity followFansActivity2 = (FollowFansActivity) activity;
                        followFansActivity2.updateCount("FOLLOW", Integer.valueOf(followFansActivity2.getFollowerCount() + 1));
                        return;
                    }
                    return;
                }
            }
            i = i2;
        }
    }

    private final String getOwnerKey() {
        return FollowFansFragment.class.getName() + getViewModel().getType();
    }

    private final void initRv(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.f71460rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRv((RecyclerView) viewFindViewById);
        getRv().setLayoutManager(new LinearLayoutManager(contentView.getContext()));
        getAdapter().setOnItemClickListener(this);
        getAdapter().addOnItemChildClickListener(R$id.tv_follow, this);
        FollowFansAdapter adapter = getAdapter();
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        adapter.setStateViewLayout(getEmptyView(context));
        QuickAdapterHelper.Builder builder = new QuickAdapterHelper.Builder(getAdapter());
        QuickAdapterHelper quickAdapterHelper = null;
        CustomTrailingLoadStateAdapter customTrailingLoadStateAdapter = new CustomTrailingLoadStateAdapter(false, 1, null);
        String string = getString(R$string.no_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        customTrailingLoadStateAdapter.setNoMoreDataText(string);
        Unit unit = Unit.INSTANCE;
        this.adapterHelper = builder.setTrailingLoadStateAdapter(customTrailingLoadStateAdapter).setTrailingLoadStateAdapter(this).build();
        RecyclerView rv = getRv();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        rv.setAdapter(quickAdapterHelper.getMAdapter());
    }

    private final View getEmptyView(Context context) {
        View viewInflate = getLayoutInflater().inflate(com.tmall.campus.messager.R$layout.view_session_empty, (ViewGroup) new FrameLayout(context), false);
        TextView textView = (TextView) viewInflate.findViewById(com.tmall.campus.messager.R$id.tv_empty);
        if (Intrinsics.areEqual(getViewModel().getType(), "FOLLOW")) {
            textView.setText(getString(com.tmall.campus.p1499ui.R$string.has_no_follow));
        } else {
            textView.setText(getString(com.tmall.campus.p1499ui.R$string.has_no_fans));
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final void initRefreshLayout(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRefreshLayout((SmartRefreshLayout) viewFindViewById);
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(context));
        getRefreshLayout().setEnableLoadMore(false);
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.community.ui.FollowFansFragment$$ExternalSyntheticLambda3
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                FollowFansFragment.initRefreshLayout$lambda$8$lambda$7(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$8$lambda$7(FollowFansFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new FollowFansFragment$initRefreshLayout$1$1$1(this$0, null), 3, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        if (Intrinsics.areEqual(getViewModel().getType(), "FOLLOW")) {
            return "page_zdz_follow";
        }
        return "page_zdz_myfans";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C216241 c216241;
        FollowFansFragment followFansFragment;
        if (continuation instanceof C216241) {
            c216241 = (C216241) continuation;
            int i = c216241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216241.label = i - Integer.MIN_VALUE;
            } else {
                c216241 = new C216241(continuation);
            }
        }
        Object obj = c216241.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c216241.L$0 = this;
            c216241.label = 1;
            if (super.refresh(z, c216241) == coroutine_suspended) {
                return coroutine_suspended;
            }
            followFansFragment = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FollowFansFragment followFansFragment2 = (FollowFansFragment) c216241.L$0;
            ResultKt.throwOnFailure(obj);
            followFansFragment = followFansFragment2;
        }
        CoroutineExtensionsKt.launch$default(followFansFragment, Dispatchers.getMain(), (CoroutineStart) null, followFansFragment.new C216252(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansFragment$refresh$2 */
    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansFragment$refresh$2", m86453f = "FollowFansFragment.kt", m86454i = {}, m86455l = {192}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216252 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216252(Continuation<? super C216252> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FollowFansFragment.this.new C216252(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(FollowFansFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                FollowFansViewModel viewModel = FollowFansFragment.this.getViewModel();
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

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansFragment$onLoad$1 */
    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansFragment$onLoad$1", m86453f = "FollowFansFragment.kt", m86454i = {}, m86455l = {198}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216231(Continuation<? super C216231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FollowFansFragment.this.new C216231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FollowFansViewModel viewModel = FollowFansFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216231(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: FollowFansFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansFragment$onFailRetry$1", m86453f = "FollowFansFragment.kt", m86454i = {}, m86455l = {204}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216221(Continuation<? super C216221> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FollowFansFragment.this.new C216221(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FollowFansViewModel viewModel = FollowFansFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216221(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<FollowedUser, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
        Context context = view.getContext();
        FollowedUser item = adapter.getItem(position);
        PostDetailUtils.goProfilePostPage$default(postDetailUtils, context, false, item != null ? item.getId() : null, null, 8, null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<FollowedUser, ?> adapter, @NotNull View view, int position) {
        String id;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.tv_follow) {
            AttentionManager attentionManager = getAttentionManager();
            if (attentionManager != null) {
                FollowedUser item = adapter.getItem(position);
                if (item == null || (id = item.getId()) == null) {
                    return;
                }
                FollowedUser item2 = adapter.getItem(position);
                attentionManager.postAttention(id, item2 != null ? item2.getFollowedStatus() : null, FollowChannal.POST_FOLLOW_AND_FANS);
            }
            this.followPos = position;
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        FollowedUser item = getAdapter().getItem(this.followPos);
        if (!Intrinsics.areEqual(item != null ? item.getId() : null, havanaId) || Intrinsics.areEqual(item.getFollowedStatus(), followStatus)) {
            return;
        }
        item.setFollowedStatus(followStatus);
        getAdapter().notifyItemChanged(this.followPos);
    }
}
