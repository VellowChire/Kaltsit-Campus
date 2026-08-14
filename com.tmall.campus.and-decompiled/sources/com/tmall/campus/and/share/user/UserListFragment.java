package com.tmall.campus.and.share.user;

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
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.share.R$id;
import com.tmall.campus.and.share.R$layout;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.widget.FixedSmartRefreshLayout;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserListFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020 J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0019H\u0016J\b\u0010)\u001a\u00020 H\u0016J\u0010\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020#H\u0002J\u0010\u0010,\u001a\u00020 2\u0006\u0010+\u001a\u00020#H\u0002J\u0010\u0010-\u001a\u00020 2\u0006\u0010+\u001a\u00020#H\u0016J\b\u0010.\u001a\u00020 H\u0016J\b\u0010/\u001a\u00020 H\u0016J\u0016\u00100\u001a\u00020 2\u0006\u00101\u001a\u000202H\u0096@¢\u0006\u0002\u00103J\b\u00104\u001a\u00020 H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001c\u0010\u001d¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/UserListFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapter", "Lcom/tmall/campus/and/share/user/ShareUserListAdapter;", "getAdapter", "()Lcom/tmall/campus/and/share/user/ShareUserListAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "refreshLayout", "Lcom/tmall/campus/ui/widget/FixedSmartRefreshLayout;", "getRefreshLayout", "()Lcom/tmall/campus/ui/widget/FixedSmartRefreshLayout;", "setRefreshLayout", "(Lcom/tmall/campus/ui/widget/FixedSmartRefreshLayout;)V", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "type", "", "viewModel", "Lcom/tmall/campus/and/share/user/UserListViewModel;", "getViewModel", "()Lcom/tmall/campus/and/share/user/UserListViewModel;", "viewModel$delegate", "addObserver", "", "clearSelection", "getEmptyView", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getFragmentLayoutId", "", "getPageName", WeexContainerFragment.KEY_INIT_DATA, "initRefreshLayout", "contentView", "initRv", "initView", "onFailRetry", "onLoad", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserListFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public FixedSmartRefreshLayout refreshLayout;
    public RecyclerView rv;

    @Nullable
    public String type;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<UserListViewModel>() { // from class: com.tmall.campus.and.share.user.UserListFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final UserListViewModel invoke() {
            return (UserListViewModel) new ViewModelProvider(this.this$0).get(UserListViewModel.class);
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt__LazyJVMKt.lazy(new Function0<ShareUserListAdapter>() { // from class: com.tmall.campus.and.share.user.UserListFragment$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ShareUserListAdapter invoke() {
            return new ShareUserListAdapter();
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListFragment$refresh$1 */
    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListFragment", m86453f = "UserListFragment.kt", m86454i = {0}, m86455l = {178}, m86456m = "refresh", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C213221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213221(Continuation<? super C213221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserListFragment.this.refresh(false, this);
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    public final UserListViewModel getViewModel() {
        return (UserListViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final FixedSmartRefreshLayout getRefreshLayout() {
        FixedSmartRefreshLayout fixedSmartRefreshLayout = this.refreshLayout;
        if (fixedSmartRefreshLayout != null) {
            return fixedSmartRefreshLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    public final void setRefreshLayout(@NotNull FixedSmartRefreshLayout fixedSmartRefreshLayout) {
        Intrinsics.checkNotNullParameter(fixedSmartRefreshLayout, "<set-?>");
        this.refreshLayout = fixedSmartRefreshLayout;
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

    public final ShareUserListAdapter getAdapter() {
        return (ShareUserListAdapter) this.adapter.getValue();
    }

    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/UserListFragment$Companion;", "", "()V", "KEY_TYPE", "", "newInstance", "Lcom/tmall/campus/and/share/user/UserListFragment;", "type", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final UserListFragment newInstance(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            UserListFragment userListFragment = new UserListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("type", type);
            userListFragment.setArguments(bundle);
            return userListFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_user_list;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        this.type = arguments != null ? arguments.getString("type") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        initRefreshLayout(contentView);
        initRv(contentView);
        setErrorBackground(R$color.color_F4F4F4);
        setLoadingBgColor(R$color.color_F4F4F4);
        FragmentActivity activity = getActivity();
        ShareUserListActivity shareUserListActivity = activity instanceof ShareUserListActivity ? (ShareUserListActivity) activity : null;
        if (shareUserListActivity != null) {
            String str = this.type;
            if (str == null) {
                str = "";
            }
            shareUserListActivity.registerFragment(this, str);
        }
        getAdapter().setOnUserSelectedListener(new Function2<ShareUser, Integer, Unit>() { // from class: com.tmall.campus.and.share.user.UserListFragment.initView.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(ShareUser shareUser, Integer num) {
                invoke(shareUser, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull ShareUser user, int i) {
                Intrinsics.checkNotNullParameter(user, "user");
                FragmentActivity activity2 = UserListFragment.this.getActivity();
                ShareUserListActivity shareUserListActivity2 = activity2 instanceof ShareUserListActivity ? (ShareUserListActivity) activity2 : null;
                if (shareUserListActivity2 != null) {
                    String str2 = UserListFragment.this.type;
                    if (str2 == null) {
                        str2 = "";
                    }
                    shareUserListActivity2.onGlobalUserSelected(user, str2, i);
                }
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        addObserver();
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C213241(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListFragment$startWork$1 */
    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListFragment$startWork$1", m86453f = "UserListFragment.kt", m86454i = {}, m86455l = {78}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213241(Continuation<? super C213241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserListFragment.this.new C213241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(UserListFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                UserListViewModel viewModel = UserListFragment.this.getViewModel();
                String str = UserListFragment.this.type;
                if (str == null) {
                    str = "FOLLOW";
                }
                viewModel.setType(str);
                UserListViewModel viewModel2 = UserListFragment.this.getViewModel();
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

    public final void clearSelection() {
        getAdapter().clearSelection();
    }

    private final void addObserver() {
        MutableLiveData<BaseResponse<FollowedUserResponse>> followedUserResponse = getViewModel().getFollowedUserResponse();
        final Function1<BaseResponse<FollowedUserResponse>, Unit> function1 = new Function1<BaseResponse<FollowedUserResponse>, Unit>() { // from class: com.tmall.campus.and.share.user.UserListFragment.addObserver.1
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
                List<FollowedUser> listFilterNotNull;
                if (UserListFragment.this.getRefreshLayout().isRefreshing()) {
                    UserListFragment.this.getRefreshLayout().finishRefresh();
                }
                if (!baseResponse.getIsSuccessful()) {
                    if (UserListFragment.this.getViewModel().getCurPage() != 0 || (code = baseResponse.getCode()) == null) {
                        return;
                    }
                    UserListFragment userListFragment = UserListFragment.this;
                    userListFragment.getAdapter().submitList(null);
                    userListFragment.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                    return;
                }
                UserListFragment.this.hideLoading();
                FollowedUserResponse data = baseResponse.getData();
                if (data == null || (list = data.getList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                    return;
                }
                UserListFragment.this.getAdapter().setStateViewEnable(true);
                if (UserListFragment.this.getViewModel().getCurPage() == 1) {
                    UserListFragment.this.getAdapter().submitList(UserListFragment.this.getViewModel().mapFollowedUsersToShareUsers(listFilterNotNull));
                } else if (UserListFragment.this.getViewModel().getCurPage() > 1) {
                    UserListFragment.this.getAdapter().addAll(UserListFragment.this.getViewModel().mapFollowedUsersToShareUsers(listFilterNotNull));
                }
            }
        };
        followedUserResponse.observe(this, new Observer() { // from class: com.tmall.campus.and.share.user.UserListFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserListFragment.addObserver$lambda$0(function1, obj);
            }
        });
        MutableLiveData<List<ShareUser>> recentUserResponse = getViewModel().getRecentUserResponse();
        final Function1<List<? extends ShareUser>, Unit> function12 = new Function1<List<? extends ShareUser>, Unit>() { // from class: com.tmall.campus.and.share.user.UserListFragment.addObserver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ShareUser> list) {
                invoke2((List<ShareUser>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ShareUser> list) {
                if (UserListFragment.this.getRefreshLayout().isRefreshing()) {
                    UserListFragment.this.getRefreshLayout().finishRefresh();
                }
                UserListFragment.this.hideLoading();
                UserListFragment.this.getAdapter().setStateViewEnable(true);
                UserListFragment.this.getAdapter().submitList(list);
            }
        };
        recentUserResponse.observe(this, new Observer() { // from class: com.tmall.campus.and.share.user.UserListFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserListFragment.addObserver$lambda$1(function12, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function13 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.and.share.user.UserListFragment.addObserver.3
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
                QuickAdapterHelper quickAdapterHelper = UserListFragment.this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.and.share.user.UserListFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserListFragment.addObserver$lambda$2(function13, obj);
            }
        });
    }

    public static final void addObserver$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void initRv(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.f71442rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRv((RecyclerView) viewFindViewById);
        getRv().setLayoutManager(new LinearLayoutManager(contentView.getContext()));
        ShareUserListAdapter adapter = getAdapter();
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        adapter.setStateViewLayout(getEmptyView(context));
        QuickAdapterHelper quickAdapterHelper = null;
        this.adapterHelper = new QuickAdapterHelper.Builder(getAdapter()).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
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
        View viewInflate = getLayoutInflater().inflate(com.tmall.campus.p1499ui.R$layout.view_empty, (ViewGroup) new FrameLayout(context), false);
        TextView textView = (TextView) viewInflate.findViewById(com.tmall.campus.p1499ui.R$id.tv_empty);
        if (Intrinsics.areEqual(this.type, "FOLLOW")) {
            textView.setText(getString(R$string.has_no_follow));
        } else {
            textView.setText(getString(R$string.has_no_fans));
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void initRefreshLayout(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRefreshLayout((FixedSmartRefreshLayout) viewFindViewById);
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(context));
        getRefreshLayout().setEnableLoadMore(false);
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.and.share.user.UserListFragment$$ExternalSyntheticLambda0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                UserListFragment.initRefreshLayout$lambda$5$lambda$4(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$5$lambda$4(UserListFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new UserListFragment$initRefreshLayout$1$1$1(this$0, null), 3, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        String str = this.type;
        if (Intrinsics.areEqual(str, "RECENT")) {
            return "page_share_contact";
        }
        if (Intrinsics.areEqual(str, "FOLLOW")) {
            return "page_share_friend";
        }
        return "page_share_fans";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C213221 c213221;
        UserListFragment userListFragment;
        if (continuation instanceof C213221) {
            c213221 = (C213221) continuation;
            int i = c213221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213221.label = i - Integer.MIN_VALUE;
            } else {
                c213221 = new C213221(continuation);
            }
        }
        Object obj = c213221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c213221.L$0 = this;
            c213221.label = 1;
            if (super.refresh(z, c213221) == coroutine_suspended) {
                return coroutine_suspended;
            }
            userListFragment = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UserListFragment userListFragment2 = (UserListFragment) c213221.L$0;
            ResultKt.throwOnFailure(obj);
            userListFragment = userListFragment2;
        }
        CoroutineExtensionsKt.launch$default(userListFragment, Dispatchers.getMain(), (CoroutineStart) null, userListFragment.new C213232(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListFragment$refresh$2 */
    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListFragment$refresh$2", m86453f = "UserListFragment.kt", m86454i = {}, m86455l = {181}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213232(Continuation<? super C213232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserListFragment.this.new C213232(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment.showLoading$default(UserListFragment.this, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
                UserListViewModel viewModel = UserListFragment.this.getViewModel();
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

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListFragment$onLoad$1 */
    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListFragment$onLoad$1", m86453f = "UserListFragment.kt", m86454i = {}, m86455l = {187}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213211(Continuation<? super C213211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserListFragment.this.new C213211(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserListViewModel viewModel = UserListFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C213211(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: UserListFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListFragment$onFailRetry$1", m86453f = "UserListFragment.kt", m86454i = {}, m86455l = {193}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213201(Continuation<? super C213201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserListFragment.this.new C213201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserListViewModel viewModel = UserListFragment.this.getViewModel();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C213201(null), 2, (Object) null);
    }
}
