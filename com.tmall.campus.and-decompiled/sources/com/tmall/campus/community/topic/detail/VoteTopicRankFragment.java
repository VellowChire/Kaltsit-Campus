package com.tmall.campus.community.topic.detail;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.adapter.VoteTopicRankAdapter;
import com.tmall.campus.community.topic.bean.UserRankStatus;
import com.tmall.campus.community.topic.bean.VoteRankItem;
import com.tmall.campus.community.topic.bean.VoteRankResponse;
import com.tmall.campus.community.topic.bean.VoteRankUser;
import com.tmall.campus.community.topic.bean.VoteResultEvent;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteTopicRankFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\tH\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0017H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tH\u0002J\u000e\u0010)\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0017H\u0016J\b\u0010,\u001a\u00020\u0017H\u0016J\b\u0010-\u001a\u00020\u0017H\u0002J\u0012\u0010.\u001a\u00020\u00172\b\u0010/\u001a\u0004\u0018\u00010 H\u0002J\b\u00100\u001a\u00020\u0017H\u0016J\u0012\u00101\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u00102\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u00064"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VoteTopicRankFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "bottomUserRankView", "Lcom/tmall/campus/community/topic/detail/VoteTopicBottomUserRankView;", "lastClickedPosition", "", "rankAdapter", "Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter;", "rvRankList", "Landroidx/recyclerview/widget/RecyclerView;", "topicId", "", "viewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "checkBottomUserRank", "", "getFragmentLayoutId", "getPageName", "", "getUserRankStatus", "Lcom/tmall/campus/community/topic/bean/UserRankStatus;", "rankData", "Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "currentUser", "Lcom/tmall/campus/community/topic/bean/VoteRankItem;", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "isUserRankVisibleOnScreen", "", "userRank", "loadRankData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFailRetry", "onLoad", "registerDataObserver", "showVotePost", "item", "startWork", "updateBottomUserRank", "updateRankList", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VoteTopicRankFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public VoteTopicBottomUserRankView bottomUserRankView;
    public VoteTopicRankAdapter rankAdapter;
    public RecyclerView rvRankList;

    @Nullable
    public String topicId;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TopicDetailViewModel invoke() {
            ViewModelStoreOwner activity = this.this$0.getActivity();
            if (activity == null) {
                activity = this.this$0;
            }
            return (TopicDetailViewModel) new ViewModelProvider(activity).get(TopicDetailViewModel.class);
        }
    });
    public int lastClickedPosition = -1;

    @Nullable
    /* JADX INFO: renamed from: getPageName, reason: collision with other method in class */
    public Void m87320getPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    /* JADX INFO: renamed from: getPageName */
    public /* bridge */ /* synthetic */ String getWebTitle() {
        return (String) m87320getPageName();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TopicDetailViewModel getViewModel() {
        return (TopicDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VoteTopicRankFragment$Companion;", "", "()V", "KEY_TOPIC_ID", "", "newInstance", "Lcom/tmall/campus/community/topic/detail/VoteTopicRankFragment;", "topicId", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nVoteTopicRankFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteTopicRankFragment.kt\ncom/tmall/campus/community/topic/detail/VoteTopicRankFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1#2:295\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VoteTopicRankFragment newInstance(@Nullable String topicId) {
            VoteTopicRankFragment voteTopicRankFragment = new VoteTopicRankFragment();
            Bundle bundle = new Bundle();
            if (topicId != null) {
                bundle.putString("topicId", topicId);
            }
            voteTopicRankFragment.setArguments(bundle);
            return voteTopicRankFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_vote_topic_rank;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.topicId = arguments.getString("topicId");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_rank_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvRankList = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.bottom_user_rank_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bottomUserRankView = (VoteTopicBottomUserRankView) viewFindViewById2;
        initRecyclerView();
        registerDataObserver();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$startWork$1 */
    /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$startWork$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {81}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219931(Continuation<? super C219931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoteTopicRankFragment.this.new C219931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoteTopicRankFragment voteTopicRankFragment = VoteTopicRankFragment.this;
                this.label = 1;
                if (voteTopicRankFragment.loadRankData(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219931(null), 2, (Object) null);
    }

    private final void initRecyclerView() {
        VoteTopicRankAdapter voteTopicRankAdapter = new VoteTopicRankAdapter();
        this.rankAdapter = voteTopicRankAdapter;
        voteTopicRankAdapter.addOnItemChildClickListener(R$id.rank_card1, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda4
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VoteTopicRankFragment.initRecyclerView$lambda$2(this.f$0, baseQuickAdapter, view, i);
            }
        });
        VoteTopicRankAdapter voteTopicRankAdapter2 = this.rankAdapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (voteTopicRankAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter2 = null;
        }
        voteTopicRankAdapter2.addOnItemChildClickListener(R$id.rank_card2, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda5
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VoteTopicRankFragment.initRecyclerView$lambda$3(this.f$0, baseQuickAdapter, view, i);
            }
        });
        VoteTopicRankAdapter voteTopicRankAdapter3 = this.rankAdapter;
        if (voteTopicRankAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter3 = null;
        }
        voteTopicRankAdapter3.addOnItemChildClickListener(R$id.rank_card3, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda6
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VoteTopicRankFragment.initRecyclerView$lambda$4(this.f$0, baseQuickAdapter, view, i);
            }
        });
        VoteTopicRankAdapter voteTopicRankAdapter4 = this.rankAdapter;
        if (voteTopicRankAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter4 = null;
        }
        voteTopicRankAdapter4.addOnItemChildClickListener(R$id.cl_rank_item, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda7
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VoteTopicRankFragment.initRecyclerView$lambda$5(this.f$0, baseQuickAdapter, view, i);
            }
        });
        VoteTopicRankAdapter voteTopicRankAdapter5 = this.rankAdapter;
        if (voteTopicRankAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter5 = null;
        }
        QuickAdapterHelper.Builder builder = new QuickAdapterHelper.Builder(voteTopicRankAdapter5);
        CustomTrailingLoadStateAdapter customTrailingLoadStateAdapter = new CustomTrailingLoadStateAdapter(false);
        customTrailingLoadStateAdapter.setOnLoadMoreListener(this);
        Unit unit = Unit.INSTANCE;
        this.adapterHelper = builder.setTrailingLoadStateAdapter(customTrailingLoadStateAdapter).build();
        RecyclerView recyclerView = this.rvRankList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRankList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$initRecyclerView$6$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                this.this$0.checkBottomUserRank();
            }
        });
    }

    public static final void initRecyclerView$lambda$2(VoteTopicRankFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        VoteTopicRankAdapter voteTopicRankAdapter = this$0.rankAdapter;
        if (voteTopicRankAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter = null;
        }
        VoteRankItem item = voteTopicRankAdapter.getItem(i);
        this$0.lastClickedPosition = i;
        this$0.showVotePost(item);
    }

    public static final void initRecyclerView$lambda$3(VoteTopicRankFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        VoteTopicRankAdapter voteTopicRankAdapter = this$0.rankAdapter;
        if (voteTopicRankAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter = null;
        }
        int i2 = i + 1;
        VoteRankItem item = voteTopicRankAdapter.getItem(i2);
        this$0.lastClickedPosition = i2;
        this$0.showVotePost(item);
    }

    public static final void initRecyclerView$lambda$4(VoteTopicRankFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        VoteTopicRankAdapter voteTopicRankAdapter = this$0.rankAdapter;
        if (voteTopicRankAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter = null;
        }
        int i2 = i + 2;
        VoteRankItem item = voteTopicRankAdapter.getItem(i2);
        this$0.lastClickedPosition = i2;
        this$0.showVotePost(item);
    }

    public static final void initRecyclerView$lambda$5(VoteTopicRankFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        VoteTopicRankAdapter voteTopicRankAdapter = this$0.rankAdapter;
        if (voteTopicRankAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
            voteTopicRankAdapter = null;
        }
        int i2 = i + 2;
        VoteRankItem item = voteTopicRankAdapter.getItem(i2);
        this$0.lastClickedPosition = i2;
        this$0.showVotePost(item);
    }

    public final void showVotePost(VoteRankItem item) {
        VoteRankUser user;
        String id;
        TopicDetailViewModel viewModel = getViewModel();
        if (item == null || (user = item.getUser()) == null || (id = user.getId()) == null) {
            return;
        }
        viewModel.getUserVotePost(id);
        BaseFragment.showLoading$default(this, null, null, null, Integer.valueOf(R.color.transparent), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
    }

    public static final void registerDataObserver$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerDataObserver() {
        MutableLiveData<BaseResponse<VoteRankResponse>> topicRankData = getViewModel().getTopicRankData();
        final Function1<BaseResponse<VoteRankResponse>, Unit> function1 = new Function1<BaseResponse<VoteRankResponse>, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment.registerDataObserver.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$registerDataObserver$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$registerDataObserver$1$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<VoteRankResponse> $response;
                int label;
                final /* synthetic */ VoteTopicRankFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VoteTopicRankFragment voteTopicRankFragment, BaseResponse<VoteRankResponse> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = voteTopicRankFragment;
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
                    List<VoteRankItem> list;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    FragmentActivity activity = this.this$0.getActivity();
                    VoteTopicRankAdapter voteTopicRankAdapter = null;
                    VoteTopicDetailActivity voteTopicDetailActivity = activity instanceof VoteTopicDetailActivity ? (VoteTopicDetailActivity) activity : null;
                    if (voteTopicDetailActivity != null) {
                        voteTopicDetailActivity.finishRefresh();
                    }
                    BaseResponse<VoteRankResponse> baseResponse = this.$response;
                    if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                        if (this.this$0.getViewModel().getRankCurrentPage() <= 1) {
                            this.this$0.updateRankList(null);
                            this.this$0.updateBottomUserRank(null);
                        }
                    } else {
                        if (this.this$0.getViewModel().getRankCurrentPage() <= 1) {
                            this.this$0.updateRankList(this.$response.getData());
                        } else {
                            VoteRankResponse data = this.$response.getData();
                            if (data != null && (list = data.getList()) != null) {
                                VoteTopicRankAdapter voteTopicRankAdapter2 = this.this$0.rankAdapter;
                                if (voteTopicRankAdapter2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
                                } else {
                                    voteTopicRankAdapter = voteTopicRankAdapter2;
                                }
                                voteTopicRankAdapter.addAll(list);
                            }
                        }
                        this.this$0.updateBottomUserRank(this.$response.getData());
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<VoteRankResponse> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<VoteRankResponse> baseResponse) {
                CoroutineExtensionsKt.launch$default(VoteTopicRankFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(VoteTopicRankFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        topicRankData.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicRankFragment.registerDataObserver$lambda$8(function1, obj);
            }
        });
        MutableLiveData<LoadState> rankLoadState = getViewModel().getRankLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment.registerDataObserver.2
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$registerDataObserver$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$registerDataObserver$2$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ LoadState $loadState;
                int label;
                final /* synthetic */ VoteTopicRankFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VoteTopicRankFragment voteTopicRankFragment, LoadState loadState, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = voteTopicRankFragment;
                    this.$loadState = loadState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$loadState, continuation);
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
                        QuickAdapterHelper quickAdapterHelper = this.this$0.adapterHelper;
                        if (quickAdapterHelper == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                            quickAdapterHelper = null;
                        }
                        LoadState loadState = this.$loadState;
                        Intrinsics.checkNotNullExpressionValue(loadState, "$loadState");
                        quickAdapterHelper.setTrailingLoadState(loadState);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState) {
                invoke2(loadState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoadState loadState) {
                CoroutineExtensionsKt.launch$default(VoteTopicRankFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(VoteTopicRankFragment.this, loadState, null), 2, (Object) null);
            }
        };
        rankLoadState.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicRankFragment.registerDataObserver$lambda$9(function12, obj);
            }
        });
        MutableLiveData<Boolean> loadFinish = getViewModel().getLoadFinish();
        final Function1<Boolean, Unit> function13 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment.registerDataObserver.3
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
                VoteTopicRankFragment.this.hideLoading();
            }
        };
        loadFinish.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicRankFragment.registerDataObserver$lambda$10(function13, obj);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(VoteResultEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VoteTopicRankFragment.registerDataObserver$lambda$11(this.f$0, (VoteResultEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerDataObserver$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataObserver$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataObserver$lambda$11(VoteTopicRankFragment this$0, VoteResultEvent voteResultEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new VoteTopicRankFragment$registerDataObserver$4$1(this$0, null), 2, (Object) null);
    }

    public final void updateRankList(VoteRankResponse rankData) {
        List<VoteRankItem> listEmptyList;
        if (rankData == null || (listEmptyList = rankData.getList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        VoteTopicRankAdapter voteTopicRankAdapter = null;
        if (listEmptyList.size() < 3) {
            List<VoteRankItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
            int size = listEmptyList.size();
            while (size < 3) {
                size++;
                Integer numValueOf = Integer.valueOf(size);
                Context context = getContext();
                mutableList.add(new VoteRankItem(numValueOf, 0, new VoteRankUser(context != null ? context.getString(R$string.empty_rank) : null, null, null), Boolean.FALSE));
            }
            listEmptyList = mutableList;
        }
        VoteTopicRankAdapter voteTopicRankAdapter2 = this.rankAdapter;
        if (voteTopicRankAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
        } else {
            voteTopicRankAdapter = voteTopicRankAdapter2;
        }
        voteTopicRankAdapter.submitList(listEmptyList);
    }

    public final void updateBottomUserRank(VoteRankResponse rankData) {
        String strValueOf;
        VoteTopicBottomUserRankView voteTopicBottomUserRankView = null;
        VoteRankItem myRank = rankData != null ? rankData.getMyRank() : null;
        if (myRank == null) {
            VoteTopicBottomUserRankView voteTopicBottomUserRankView2 = this.bottomUserRankView;
            if (voteTopicBottomUserRankView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomUserRankView");
            } else {
                voteTopicBottomUserRankView = voteTopicBottomUserRankView2;
            }
            ViewExtensionsKt.gone(voteTopicBottomUserRankView);
            return;
        }
        UserRankStatus userRankStatus = getUserRankStatus(rankData, myRank);
        Integer rank = myRank.getRank();
        if (rank == null || rank.intValue() <= 100) {
            Integer rank2 = myRank.getRank();
            strValueOf = String.valueOf(rank2 != null ? rank2.intValue() : 0);
        } else {
            strValueOf = "99+";
        }
        VoteTopicBottomUserRankView voteTopicBottomUserRankView3 = this.bottomUserRankView;
        if (voteTopicBottomUserRankView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomUserRankView");
        } else {
            voteTopicBottomUserRankView = voteTopicBottomUserRankView3;
        }
        voteTopicBottomUserRankView.setUserRankInfo(myRank, strValueOf, userRankStatus);
    }

    public final boolean isUserRankVisibleOnScreen(int userRank) {
        RecyclerView recyclerView = this.rvRankList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRankList");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return false;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
            return false;
        }
        return (iFindFirstVisibleItemPosition == 0 ? 1 : iFindFirstVisibleItemPosition + 3) <= userRank && userRank <= iFindLastVisibleItemPosition + 3;
    }

    public final UserRankStatus getUserRankStatus(VoteRankResponse rankData, VoteRankItem currentUser) {
        TopicResourceCode.ActStage currentStage = getViewModel().getCurrentStage();
        if (currentStage == null || !Intrinsics.areEqual(currentStage.getAfterVoteEnd(), Boolean.TRUE)) {
            return UserRankStatus.VOTE_ACTIVE_PARTICIPATING;
        }
        Integer rank = currentUser.getRank();
        int iIntValue = rank != null ? rank.intValue() : 0;
        Integer selectNum = currentStage.getSelectNum();
        if (iIntValue <= (selectNum != null ? selectNum.intValue() : 0)) {
            return UserRankStatus.VOTE_ENDED_ON_LIST;
        }
        return UserRankStatus.VOTE_ENDED_NOT_ON_LIST;
    }

    public final Object loadRankData(Continuation<? super Unit> continuation) {
        Object objLoadTopicRankPage;
        return (this.topicId == null || (objLoadTopicRankPage = getViewModel().loadTopicRankPage(true, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objLoadTopicRankPage;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$onLoad$1 */
    /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$onLoad$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219891(Continuation<? super C219891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoteTopicRankFragment.this.new C219891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopicDetailViewModel viewModel = VoteTopicRankFragment.this.getViewModel();
                this.label = 1;
                if (viewModel.loadTopicRankPage(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219891(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VoteTopicRankFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: VoteTopicRankFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$onFailRetry$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219881(Continuation<? super C219881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoteTopicRankFragment.this.new C219881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopicDetailViewModel viewModel = VoteTopicRankFragment.this.getViewModel();
                this.label = 1;
                if (viewModel.loadTopicRankPage(false, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219881(null), 2, (Object) null);
    }

    public final void checkBottomUserRank() {
        VoteRankResponse data;
        VoteRankItem myRank;
        Integer rank;
        BaseResponse<VoteRankResponse> value = getViewModel().getTopicRankData().getValue();
        if (value == null || (data = value.getData()) == null || (myRank = data.getMyRank()) == null || (rank = myRank.getRank()) == null) {
            return;
        }
        VoteTopicBottomUserRankView voteTopicBottomUserRankView = null;
        if (isUserRankVisibleOnScreen(rank.intValue())) {
            VoteTopicBottomUserRankView voteTopicBottomUserRankView2 = this.bottomUserRankView;
            if (voteTopicBottomUserRankView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomUserRankView");
            } else {
                voteTopicBottomUserRankView = voteTopicBottomUserRankView2;
            }
            ViewExtensionsKt.gone(voteTopicBottomUserRankView);
            return;
        }
        VoteTopicBottomUserRankView voteTopicBottomUserRankView3 = this.bottomUserRankView;
        if (voteTopicBottomUserRankView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomUserRankView");
        } else {
            voteTopicBottomUserRankView = voteTopicBottomUserRankView3;
        }
        ViewExtensionsKt.visible(voteTopicBottomUserRankView);
    }
}
