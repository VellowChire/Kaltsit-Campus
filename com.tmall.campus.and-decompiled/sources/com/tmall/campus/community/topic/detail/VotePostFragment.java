package com.tmall.campus.community.topic.detail;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.adapter.VotePostAdapter;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostType;
import com.tmall.campus.community.topic.bean.VoteResultEvent;
import com.tmall.campus.community.topic.detail.ExchangeVoteDialog;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.community.PostShareHelper;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001VB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0014J\u0010\u00104\u001a\u0002012\u0006\u00105\u001a\u000206H\u0014J\b\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020:H\u0004J\n\u0010;\u001a\u0004\u0018\u00010:H\u0016J\b\u0010<\u001a\u00020=H\u0014J\u0012\u0010>\u001a\u0002012\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\b\u0010A\u001a\u000201H\u0016J\b\u0010B\u001a\u000201H\u0002J\b\u0010C\u001a\u000201H\u0002J\b\u0010D\u001a\u000201H\u0002J\u0010\u0010E\u001a\u0002012\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u000201H\u0016J\b\u0010I\u001a\u000201H\u0016J\b\u0010J\u001a\u000201H\u0002J\b\u0010K\u001a\u000201H\u0002J\b\u0010L\u001a\u000201H\u0004J\u0010\u0010M\u001a\u0002012\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010P\u001a\u000201H\u0016J\b\u0010Q\u001a\u000201H\u0002J\u001a\u0010R\u001a\u0002012\b\u0010S\u001a\u0004\u0018\u00010:2\b\u0010T\u001a\u0004\u0018\u00010UR\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0019X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b%\u0010&R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006W"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "getAdapterHelper", "()Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "setAdapterHelper", "(Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;)V", "hasRefreshed", "", "postAdapter", "Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;", "getPostAdapter", "()Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;", "setPostAdapter", "(Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;)V", "provider", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "getProvider", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "provider$delegate", "Lkotlin/Lazy;", "rvVotePost", "Landroidx/recyclerview/widget/RecyclerView;", "getRvVotePost", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvVotePost", "(Landroidx/recyclerview/widget/RecyclerView;)V", "topicDetailViewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "getTopicDetailViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "topicDetailViewModel$delegate", "viewModel", "Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "viewModel$delegate", "voteClickJob", "Lkotlinx/coroutines/Job;", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "getVotePostArgument", "()Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "setVotePostArgument", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;)V", "afterExchange", "", "purchaseResult", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "afterVote", "voteResultEvent", "Lcom/tmall/campus/community/topic/bean/VoteResultEvent;", "getFragmentLayoutId", "", "getOwnerKey", "", "getPageName", "getPostType", "Lcom/tmall/campus/community/topic/bean/VotePostType;", "initAdapter", AtomString.ATOM_EXT_context, "Landroid/content/Context;", WeexContainerFragment.KEY_INIT_DATA, "initItemOffset", "initLayoutManager", "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "onFailRetry", "onLoad", "refresh", "registerDataChange", "showExchangeDialog", "showVoteSuccessDialog", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "startWork", "stopRefresh", "updateTicketStatusAfterVote", "postId", "voteResult", "Lcom/tmall/campus/community/community/bean/VoteResult;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class VotePostFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public boolean hasRefreshed;
    public VotePostAdapter postAdapter;
    public RecyclerView rvVotePost;

    @Nullable
    public Job voteClickJob;

    @Nullable
    public VotePostArgument votePostArgument;

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy provider = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$provider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<VotePostViewModel>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VotePostViewModel invoke() {
            return (VotePostViewModel) new ViewModelProvider(this.this$0).get(VotePostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: topicDetailViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy topicDetailViewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$topicDetailViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TopicDetailViewModel invoke() {
            return (TopicDetailViewModel) new ViewModelProvider(this.this$0).get(TopicDetailViewModel.class);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    @NotNull
    public final VotePostAdapter getPostAdapter() {
        VotePostAdapter votePostAdapter = this.postAdapter;
        if (votePostAdapter != null) {
            return votePostAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
        return null;
    }

    public final void setPostAdapter(@NotNull VotePostAdapter votePostAdapter) {
        Intrinsics.checkNotNullParameter(votePostAdapter, "<set-?>");
        this.postAdapter = votePostAdapter;
    }

    @NotNull
    public final RecyclerView getRvVotePost() {
        RecyclerView recyclerView = this.rvVotePost;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvVotePost");
        return null;
    }

    public final void setRvVotePost(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvVotePost = recyclerView;
    }

    @NotNull
    public final QuickAdapterHelper getAdapterHelper() {
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper != null) {
            return quickAdapterHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        return null;
    }

    public final void setAdapterHelper(@NotNull QuickAdapterHelper quickAdapterHelper) {
        Intrinsics.checkNotNullParameter(quickAdapterHelper, "<set-?>");
        this.adapterHelper = quickAdapterHelper;
    }

    @Nullable
    public final VotePostArgument getVotePostArgument() {
        return this.votePostArgument;
    }

    public final void setVotePostArgument(@Nullable VotePostArgument votePostArgument) {
        this.votePostArgument = votePostArgument;
    }

    public final ICommunityProvider getProvider() {
        return (ICommunityProvider) this.provider.getValue();
    }

    @NotNull
    public final VotePostViewModel getViewModel() {
        return (VotePostViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final TopicDetailViewModel getTopicDetailViewModel() {
        return (TopicDetailViewModel) this.topicDetailViewModel.getValue();
    }

    /* JADX INFO: compiled from: VotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostFragment$Companion;", "", "()V", "ARG_PARAMS", "", "SPAN", "", "newInstance", "Lcom/tmall/campus/community/topic/detail/VotePostFragment;", "args", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VotePostFragment newInstance(@NotNull VotePostArgument args) {
            Intrinsics.checkNotNullParameter(args, "args");
            VotePostFragment votePostFragment = new VotePostFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_post_params", args);
            votePostFragment.setArguments(bundle);
            return votePostFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_vote_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.votePostArgument = arguments != null ? (VotePostArgument) arguments.getParcelable("arg_post_params") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRvVotePost((RecyclerView) viewFindViewById);
        initRecyclerView();
    }

    private final void initRecyclerView() {
        initAdapter(getActivity());
        initItemOffset();
        initLayoutManager();
        registerDataChange();
        try {
            final Method declaredMethod = StaggeredGridLayoutManager.class.getDeclaredMethod("checkForGaps", new Class[0]);
            declaredMethod.setAccessible(true);
            final Method declaredMethod2 = RecyclerView.class.getDeclaredMethod("markItemDecorInsetsDirty", new Class[0]);
            declaredMethod2.setAccessible(true);
            getRvVotePost().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.initRecyclerView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) throws IllegalAccessException, InvocationTargetException {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    Object objInvoke = declaredMethod.invoke(this.getRvVotePost().getLayoutManager(), new Object[0]);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) objInvoke).booleanValue()) {
                        declaredMethod2.invoke(recyclerView, new Object[0]);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        getRvVotePost().setAdapter(getAdapterHelper().getMAdapter());
        getViewModel().setAdapter(getPostAdapter());
    }

    private final void initAdapter(Context context) {
        if (context == null) {
            return;
        }
        VotePostAdapter votePostAdapter = new VotePostAdapter();
        votePostAdapter.setVotePostArgs(this.votePostArgument);
        votePostAdapter.setOnVoteClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$initAdapter$1$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                invoke2(str, str2, str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$initAdapter$1$1$1 */
            /* JADX INFO: compiled from: VotePostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$initAdapter$1$1$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 120}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C219381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $postId;
                final /* synthetic */ String $voteId;
                final /* synthetic */ String $voteOptionId;
                int label;
                final /* synthetic */ VotePostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C219381(VotePostFragment votePostFragment, String str, String str2, String str3, Continuation<? super C219381> continuation) {
                    super(2, continuation);
                    this.this$0 = votePostFragment;
                    this.$postId = str;
                    this.$voteId = str2;
                    this.$voteOptionId = str3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C219381(this.this$0, this.$postId, this.$voteId, this.$voteOptionId, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C219381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        VotePostViewModel viewModel = this.this$0.getViewModel();
                        String str = this.$postId;
                        String str2 = this.$voteId;
                        String str3 = this.$voteOptionId;
                        this.label = 1;
                        if (viewModel.voteForPost(str, str2, str3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.label = 2;
                    if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String postId, @Nullable String str, @Nullable String str2) {
                Job job;
                Job job2;
                Intrinsics.checkNotNullParameter(postId, "postId");
                if (this.this$0.voteClickJob == null || (((job = this.this$0.voteClickJob) != null && job.isCompleted()) || ((job2 = this.this$0.voteClickJob) != null && job2.isCancelled()))) {
                    VotePostFragment votePostFragment = this.this$0;
                    votePostFragment.voteClickJob = CoroutineExtensionsKt.launch$default(votePostFragment, Dispatchers.getMain(), (CoroutineStart) null, new C219381(this.this$0, postId, str, str2, null), 2, (Object) null);
                }
            }
        });
        votePostAdapter.setOnExchangeClickListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$initAdapter$1$2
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
                this.this$0.showExchangeDialog();
            }
        });
        votePostAdapter.setOnLikePostListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$initAdapter$1$3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String postId, boolean z) {
                Intrinsics.checkNotNullParameter(postId, "postId");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(postId);
                if (longOrNull != null) {
                    VotePostFragment votePostFragment = this.this$0;
                    CoroutineExtensionsKt.launch$default(votePostFragment, (CoroutineContext) null, (CoroutineStart) null, new VotePostFragment$initAdapter$1$3$1$1(votePostFragment, longOrNull, z, null), 3, (Object) null);
                }
            }
        });
        setPostAdapter(votePostAdapter);
        EmptyVotePostView emptyVotePostView = new EmptyVotePostView(context, null, 0, getPostType(), 6, null);
        setAdapterHelper(new QuickAdapterHelper.Builder(getPostAdapter()).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build());
        getPostAdapter().setStateViewLayout(emptyVotePostView);
    }

    private final void initItemOffset() {
        getRvVotePost().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.initItemOffset.1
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
                    outRect.bottom = DimensionExtensionsKt.getMargin8();
                    if (layoutParams2.getSpanIndex() % 2 == 0) {
                        outRect.left = DimensionExtensionsKt.getMargin12();
                        outRect.right = DimensionExtensionsKt.getMargin8() / 2;
                    } else {
                        outRect.left = DimensionExtensionsKt.getMargin8() / 2;
                        outRect.right = DimensionExtensionsKt.getMargin12();
                    }
                }
            }
        });
        getRvVotePost().addItemDecoration(new FullSpanMarginDecoration());
    }

    public final void initLayoutManager() {
        getRvVotePost().setLayoutManager(new StaggeredGridLayoutManager() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.initLayoutManager.1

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

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        FragmentActivity activity = getActivity();
        VoteTopicDetailActivity voteTopicDetailActivity = activity instanceof VoteTopicDetailActivity ? (VoteTopicDetailActivity) activity : null;
        if (voteTopicDetailActivity != null) {
            voteTopicDetailActivity.finishRefresh();
        }
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<TopicResourceCode>> postInfo = getViewModel().getPostInfo();
        final Function1<BaseResponse<TopicResourceCode>, Unit> function1 = new Function1<BaseResponse<TopicResourceCode>, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: VotePostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$registerDataChange$1$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nVotePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostFragment.kt\ncom/tmall/campus/community/topic/detail/VotePostFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,360:1\n1#2:361\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<TopicResourceCode> $response;
                int label;
                final /* synthetic */ VotePostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VotePostFragment votePostFragment, BaseResponse<TopicResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = votePostFragment;
                    this.$response = baseResponse;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$response, continuation);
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
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopRefresh();
                        this.this$0.hideLoading();
                        BaseResponse<TopicResourceCode> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (!baseResponse.getIsSuccessful()) {
                            if (this.this$0.getViewModel().hasCache(this.this$0.getVotePostArgument())) {
                                return Unit.INSTANCE;
                            }
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            ErrorCode code = this.$response.getCode();
                            if (code != null) {
                                this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<TopicResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<TopicResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default(VotePostFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(VotePostFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        postInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$2(function1, obj);
            }
        });
        MutableLiveData<LoadState> loadState = getViewModel().getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.registerDataChange.2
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
                QuickAdapterHelper adapterHelper = VotePostFragment.this.getAdapterHelper();
                Intrinsics.checkNotNull(loadState2);
                adapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$3(function12, obj);
            }
        });
        MutableLiveData<Pair<String, VoteResult>> voteResult = getViewModel().getVoteResult();
        final Function1<Pair<? extends String, ? extends VoteResult>, Unit> function13 = new Function1<Pair<? extends String, ? extends VoteResult>, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.registerDataChange.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends VoteResult> pair) {
                invoke2((Pair<String, VoteResult>) pair);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<String, VoteResult> pair) {
                VotePostFragment.this.updateTicketStatusAfterVote(pair.getFirst(), pair.getSecond());
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new VoteResultEvent(pair.getFirst(), pair.getSecond()), false, false, 4, null);
            }
        };
        voteResult.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$4(function13, obj);
            }
        });
        MutableLiveData<PurchaseTicketResult> exchangeResult = getViewModel().getExchangeResult();
        final Function1<PurchaseTicketResult, Unit> function14 = new Function1<PurchaseTicketResult, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.registerDataChange.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PurchaseTicketResult purchaseTicketResult) {
                invoke2(purchaseTicketResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PurchaseTicketResult purchaseTicketResult) {
                VotePostAdapter postAdapter = VotePostFragment.this.getPostAdapter();
                Intrinsics.checkNotNull(purchaseTicketResult);
                postAdapter.updatePostStatusAfterPurchase(purchaseTicketResult);
                LiveEventBus.send$default(LiveEventBus.INSTANCE, purchaseTicketResult, false, false, 4, null);
            }
        };
        exchangeResult.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$5(function14, obj);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        liveEventBus.m78653on(VoteResultEvent.class).observe(this, getOwnerKey(), true, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$6(this.f$0, (VoteResultEvent) obj);
            }
        });
        liveEventBus.m78653on(PurchaseTicketResult.class).observe(this, getOwnerKey(), true, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$7(this.f$0, (PurchaseTicketResult) obj);
            }
        });
        MutableLiveData<PostInfo> postInfo2 = getTopicDetailViewModel().getPostInfo();
        final Function1<PostInfo, Unit> function15 = new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.registerDataChange.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo3) {
                invoke2(postInfo3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PostInfo postInfo3) {
                if (postInfo3 == null) {
                    return;
                }
                VotePostFragment.this.showVoteSuccessDialog(postInfo3);
            }
        };
        postInfo2.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VotePostFragment.registerDataChange$lambda$8(function15, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$6(VotePostFragment this$0, VoteResultEvent voteResultEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(voteResultEvent);
        this$0.afterVote(voteResultEvent);
    }

    public static final void registerDataChange$lambda$7(VotePostFragment this$0, PurchaseTicketResult purchaseTicketResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(purchaseTicketResult);
        this$0.afterExchange(purchaseTicketResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void afterVote(@NotNull VoteResultEvent voteResultEvent) {
        Intrinsics.checkNotNullParameter(voteResultEvent, "voteResultEvent");
        updateTicketStatusAfterVote(voteResultEvent.getPostId(), voteResultEvent.getVoteResult());
    }

    public void afterExchange(@NotNull PurchaseTicketResult purchaseResult) {
        Intrinsics.checkNotNullParameter(purchaseResult, "purchaseResult");
        getPostAdapter().updatePostStatusAfterPurchase(purchaseResult);
    }

    public final void updateTicketStatusAfterVote(@Nullable String postId, @Nullable VoteResult voteResult) {
        int iItemIndexOfFirst;
        PostInfo.PostVote postVote;
        VotePostAdapter postAdapter = getPostAdapter();
        if (voteResult == null || postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return;
        }
        PostInfo postInfoById = postAdapter.getPostInfoById(postId);
        if (postInfoById != null) {
            iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById);
            if (iItemIndexOfFirst != -1 && (postVote = postInfoById.getPostVote()) != null) {
                postVote.setTotalVotedTimes(voteResult.getTotalVotedTimes());
            }
        } else {
            iItemIndexOfFirst = -1;
        }
        if (!VotePostUtils.INSTANCE.isFirstVoteToday()) {
            ToastUtils.showToast$default(Resource.getString(R$string.vote_success), 0, 2, null);
        } else if (postInfoById != null) {
            showVoteSuccessDialog(postInfoById);
        } else {
            CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new VotePostFragment$updateTicketStatusAfterVote$1$2(this, postId, null), 3, (Object) null);
        }
        if (iItemIndexOfFirst != -1) {
            postAdapter.updatePostStatusAfterVote(voteResult, iItemIndexOfFirst);
        } else {
            postAdapter.updatePostStatusAfterVote(voteResult);
        }
    }

    public final void showVoteSuccessDialog(final PostInfo postInfo) {
        final VoteSuccessDialog voteSuccessDialogNewInstance = VoteSuccessDialog.INSTANCE.newInstance();
        voteSuccessDialogNewInstance.setOnInviteUserClick(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$showVoteSuccessDialog$1$1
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
                FragmentActivity activity = voteSuccessDialogNewInstance.getActivity();
                if (activity != null) {
                    new PostShareHelper(activity, postInfo).onSharePost();
                }
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        voteSuccessDialogNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        VotePostArgument.ActParam actParas;
        if (this.hasRefreshed) {
            VotePostArgument votePostArgument = this.votePostArgument;
            String firstPostId = (votePostArgument == null || (actParas = votePostArgument.getActParas()) == null) ? null : actParas.getFirstPostId();
            if (firstPostId != null && !StringsKt__StringsJVMKt.isBlank(firstPostId)) {
                VotePostArgument votePostArgument2 = this.votePostArgument;
                VotePostArgument.ActParam actParas2 = votePostArgument2 != null ? votePostArgument2.getActParas() : null;
                if (actParas2 != null) {
                    actParas2.setFirstPostId(null);
                }
            }
        }
        refresh();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1 */
    /* JADX INFO: compiled from: VotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219501(Continuation<? super C219501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostFragment.this.new C219501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                UserCenter userCenter2 = UserCenter.INSTANCE;
                this.label = 2;
                if (userCenter2.startLogin(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (!VotePostUtils.INSTANCE.isVoteStart(VotePostFragment.this.getVotePostArgument())) {
                ToastUtils.showToast$default(Resource.getString(R$string.activity_not_start), 0, 2, null);
                return Unit.INSTANCE;
            }
            final FragmentActivity activity = VotePostFragment.this.getActivity();
            if (activity == null) {
                return Unit.INSTANCE;
            }
            ICommunityProvider provider = VotePostFragment.this.getProvider();
            if (provider != null) {
                String type = FlowerBizType.DZ_POST.getType();
                final VotePostFragment votePostFragment = VotePostFragment.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment.showExchangeDialog.1.1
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
                        Integer pointTicketBoughtNum;
                        Integer pointPurchaseLimit;
                        Integer pointPurchaseLimit2;
                        VotePostArgument votePostArgument = votePostFragment.getVotePostArgument();
                        if ((votePostArgument != null ? votePostArgument.getPointPurchaseLimit() : null) == null) {
                            return;
                        }
                        VotePostArgument votePostArgument2 = votePostFragment.getVotePostArgument();
                        if (votePostArgument2 == null || (pointPurchaseLimit2 = votePostArgument2.getPointPurchaseLimit()) == null || pointPurchaseLimit2.intValue() != 0) {
                            VotePostArgument votePostArgument3 = votePostFragment.getVotePostArgument();
                            int iIntValue = (votePostArgument3 == null || (pointPurchaseLimit = votePostArgument3.getPointPurchaseLimit()) == null) ? 0 : pointPurchaseLimit.intValue();
                            VotePostArgument votePostArgument4 = votePostFragment.getVotePostArgument();
                            if (iIntValue - ((votePostArgument4 == null || (pointTicketBoughtNum = votePostArgument4.getPointTicketBoughtNum()) == null) ? 0 : pointTicketBoughtNum.intValue()) <= 0) {
                                ToastUtils.showToast$default(Resource.getString(R$string.exchange_times_limit), 0, 2, null);
                                return;
                            }
                            ExchangeVoteDialog.Companion companion = ExchangeVoteDialog.INSTANCE;
                            VotePostArgument votePostArgument5 = votePostFragment.getVotePostArgument();
                            Integer pointPurchaseLimit3 = votePostArgument5 != null ? votePostArgument5.getPointPurchaseLimit() : null;
                            VotePostArgument votePostArgument6 = votePostFragment.getVotePostArgument();
                            ExchangeVoteDialog exchangeVoteDialogNewInstance = companion.newInstance(pointPurchaseLimit3, votePostArgument6 != null ? votePostArgument6.getPointTicketBoughtNum() : null);
                            if (exchangeVoteDialogNewInstance != null) {
                                final VotePostFragment votePostFragment2 = votePostFragment;
                                exchangeVoteDialogNewInstance.setOnExchangeClick(new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$1$1$1 */
                                    /* JADX INFO: compiled from: VotePostFragment.kt */
                                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                                    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$1$1$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {309}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                                    @SourceDebugExtension({"SMAP\nVotePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostFragment.kt\ncom/tmall/campus/community/topic/detail/VotePostFragment$showExchangeDialog$1$1$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,360:1\n1#2:361\n*E\n"})
                                    public static final class C219511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ int $num;
                                        int label;
                                        final /* synthetic */ VotePostFragment this$0;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C219511(VotePostFragment votePostFragment, int i, Continuation<? super C219511> continuation) {
                                            super(2, continuation);
                                            this.this$0 = votePostFragment;
                                            this.$num = i;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @NotNull
                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                            return new C219511(this.this$0, this.$num, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        @Nullable
                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                            return ((C219511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object obj) {
                                            Long voteId;
                                            Integer pointTicketBoughtNum;
                                            Integer pointPurchaseLimit;
                                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                VotePostArgument votePostArgument = this.this$0.getVotePostArgument();
                                                int iIntValue = (votePostArgument == null || (pointPurchaseLimit = votePostArgument.getPointPurchaseLimit()) == null) ? 0 : pointPurchaseLimit.intValue();
                                                VotePostArgument votePostArgument2 = this.this$0.getVotePostArgument();
                                                if (iIntValue - ((votePostArgument2 == null || (pointTicketBoughtNum = votePostArgument2.getPointTicketBoughtNum()) == null) ? 0 : pointTicketBoughtNum.intValue()) > 0) {
                                                    VotePostArgument votePostArgument3 = this.this$0.getVotePostArgument();
                                                    if (votePostArgument3 != null && (voteId = votePostArgument3.getVoteId()) != null) {
                                                        VotePostFragment votePostFragment = this.this$0;
                                                        int i2 = this.$num;
                                                        long jLongValue = voteId.longValue();
                                                        VotePostViewModel viewModel = votePostFragment.getViewModel();
                                                        this.label = 1;
                                                        if (viewModel.purchaseTicket(i2, jLongValue, this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    }
                                                } else {
                                                    ToastUtils.showToast$default(Resource.getString(R$string.exchange_times_limit), 0, 2, null);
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

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                        invoke(num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int i2) {
                                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C219511(votePostFragment2, i2, null), 3, null);
                                    }
                                });
                                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                exchangeVoteDialogNewInstance.show(supportFragmentManager, (String) null);
                                return;
                            }
                            return;
                        }
                        ExchangeVoteDialog.Companion companion2 = ExchangeVoteDialog.INSTANCE;
                        VotePostArgument votePostArgument7 = votePostFragment.getVotePostArgument();
                        Integer pointPurchaseLimit4 = votePostArgument7 != null ? votePostArgument7.getPointPurchaseLimit() : null;
                        VotePostArgument votePostArgument8 = votePostFragment.getVotePostArgument();
                        ExchangeVoteDialog exchangeVoteDialogNewInstance2 = companion2.newInstance(pointPurchaseLimit4, votePostArgument8 != null ? votePostArgument8.getPointTicketBoughtNum() : null);
                        if (exchangeVoteDialogNewInstance2 != null) {
                            final VotePostFragment votePostFragment3 = votePostFragment;
                            exchangeVoteDialogNewInstance2.setOnExchangeClick(new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$2$1$1 */
                                /* JADX INFO: compiled from: VotePostFragment.kt */
                                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                                @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$showExchangeDialog$1$1$2$1$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {320}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                                @SourceDebugExtension({"SMAP\nVotePostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostFragment.kt\ncom/tmall/campus/community/topic/detail/VotePostFragment$showExchangeDialog$1$1$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,360:1\n1#2:361\n*E\n"})
                                public static final class C219521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ int $num;
                                    int label;
                                    final /* synthetic */ VotePostFragment this$0;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C219521(VotePostFragment votePostFragment, int i, Continuation<? super C219521> continuation) {
                                        super(2, continuation);
                                        this.this$0 = votePostFragment;
                                        this.$num = i;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                        return new C219521(this.this$0, this.$num, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    @Nullable
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                        return ((C219521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        Long voteId;
                                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            VotePostArgument votePostArgument = this.this$0.getVotePostArgument();
                                            if (votePostArgument != null && (voteId = votePostArgument.getVoteId()) != null) {
                                                VotePostFragment votePostFragment = this.this$0;
                                                int i2 = this.$num;
                                                long jLongValue = voteId.longValue();
                                                VotePostViewModel viewModel = votePostFragment.getViewModel();
                                                this.label = 1;
                                                if (viewModel.purchaseTicket(i2, jLongValue, this) == coroutine_suspended) {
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

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                    invoke(num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int i2) {
                                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C219521(votePostFragment3, i2, null), 3, null);
                                }
                            });
                            FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                            exchangeVoteDialogNewInstance2.show(supportFragmentManager2, (String) null);
                        }
                    }
                };
                this.label = 3;
                if (provider.checkSendFlower(activity, type, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void showExchangeDialog() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219501(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$refresh$1 */
    /* JADX INFO: compiled from: VotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$refresh$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219441(Continuation<? super C219441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostFragment.this.new C219441(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostViewModel viewModel = VotePostFragment.this.getViewModel();
                Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
                VotePostArgument votePostArgument = VotePostFragment.this.getVotePostArgument();
                VotePostType postType = VotePostFragment.this.getPostType();
                this.label = 1;
                if (VotePostViewModel.loadFirstPage$default(viewModel, votePostArgument, postType, null, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VotePostFragment.this.hasRefreshed = true;
            return Unit.INSTANCE;
        }
    }

    private final void refresh() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219441(null), 2, (Object) null);
    }

    @NotNull
    public final String getOwnerKey() {
        return getClass().getName() + getPostType().name();
    }

    @NotNull
    public VotePostType getPostType() {
        return VotePostType.DISCUSS;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$onLoad$1 */
    /* JADX INFO: compiled from: VotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$onLoad$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {350}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219431(Continuation<? super C219431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostFragment.this.new C219431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostViewModel viewModel = VotePostFragment.this.getViewModel();
                Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
                VotePostArgument votePostArgument = VotePostFragment.this.getVotePostArgument();
                VotePostType postType = VotePostFragment.this.getPostType();
                this.label = 1;
                if (VotePostViewModel.loadMorePost$default(viewModel, votePostArgument, postType, null, this, 4, null) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219431(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: VotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostFragment$onFailRetry$1", m86453f = "VotePostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219421(Continuation<? super C219421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostFragment.this.new C219421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostViewModel viewModel = VotePostFragment.this.getViewModel();
                Intrinsics.checkNotNullExpressionValue(viewModel, "<get-viewModel>(...)");
                VotePostArgument votePostArgument = VotePostFragment.this.getVotePostArgument();
                VotePostType postType = VotePostFragment.this.getPostType();
                this.label = 1;
                if (VotePostViewModel.loadMorePost$default(viewModel, votePostArgument, postType, null, this, 4, null) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219421(null), 2, (Object) null);
    }
}
