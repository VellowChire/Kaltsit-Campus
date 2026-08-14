package com.tmall.campus.community.topic.detail;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostType;
import com.tmall.campus.community.topic.bean.VoteResultEvent;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContestantPostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0002J!\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010!R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/ContestantPostFragment;", "Lcom/tmall/campus/community/topic/detail/VotePostFragment;", "()V", "sharedViewModel", "Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "getSharedViewModel", "()Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "sharedViewModel$delegate", "Lkotlin/Lazy;", "tvExchangeNow", "Landroid/widget/TextView;", "tvRemainVotes", "tvVoteTip", "afterExchange", "", "purchaseResult", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "afterVote", "voteResultEvent", "Lcom/tmall/campus/community/topic/bean/VoteResultEvent;", "getFragmentLayoutId", "", "getPageName", "", "getPostType", "Lcom/tmall/campus/community/topic/bean/VotePostType;", "initView", "contentView", "Landroid/view/View;", "registerDataChange", "updateTopTicketTip", "totalTicketsLeft", "cycleTicketsLeft", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ContestantPostFragment extends VotePostFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy sharedViewModel = LazyKt__LazyJVMKt.lazy(new Function0<VotePostViewModel>() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment$sharedViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final VotePostViewModel invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (VotePostViewModel) new ViewModelProvider(activity).get(VotePostViewModel.class);
            }
            return null;
        }
    });
    public TextView tvExchangeNow;
    public TextView tvRemainVotes;
    public TextView tvVoteTip;

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    public final VotePostViewModel getSharedViewModel() {
        return (VotePostViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: compiled from: ContestantPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/ContestantPostFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/topic/detail/ContestantPostFragment;", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ContestantPostFragment newInstance(@NotNull VotePostArgument votePostArgument) {
            Intrinsics.checkNotNullParameter(votePostArgument, "votePostArgument");
            ContestantPostFragment contestantPostFragment = new ContestantPostFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_post_params", votePostArgument);
            contestantPostFragment.setArguments(bundle);
            return contestantPostFragment;
        }
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_contestant;
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        View viewFindViewById = contentView.findViewById(R$id.tv_remain_votes);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvRemainVotes = (TextView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.tv_exchange_now);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvExchangeNow = (TextView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.tv_vote_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvVoteTip = (TextView) viewFindViewById3;
        VotePostArgument votePostArgument = getVotePostArgument();
        TextView textView = null;
        if (votePostArgument == null || !Intrinsics.areEqual(votePostArgument.getInVote(), Boolean.TRUE)) {
            TextView textView2 = this.tvExchangeNow;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExchangeNow");
                textView2 = null;
            }
            ViewExtensionsKt.invisible(textView2);
        } else {
            TextView textView3 = this.tvExchangeNow;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvExchangeNow");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
        }
        VotePostArgument votePostArgument2 = getVotePostArgument();
        Integer totalTicketLeft = votePostArgument2 != null ? votePostArgument2.getTotalTicketLeft() : null;
        VotePostArgument votePostArgument3 = getVotePostArgument();
        updateTopTicketTip(totalTicketLeft, votePostArgument3 != null ? votePostArgument3.getCycleTicketLeft() : null);
        TextView textView4 = this.tvExchangeNow;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExchangeNow");
        } else {
            textView = textView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment$initView$1$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.ContestantPostFragment$initView$1$1$1 */
            /* JADX INFO: compiled from: ContestantPostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.ContestantPostFragment$initView$1$1$1", m86453f = "ContestantPostFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C219071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ContestantPostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C219071(ContestantPostFragment contestantPostFragment, Continuation<? super C219071> continuation) {
                    super(2, continuation);
                    this.this$0 = contestantPostFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C219071(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C219071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.showExchangeDialog();
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default(this.this$0, Dispatchers.getMain(), (CoroutineStart) null, new C219071(this.this$0, null), 2, (Object) null);
            }
        });
        registerDataChange();
    }

    private final void registerDataChange() {
        MutableLiveData<Pair<String, VoteResult>> voteResult;
        MutableLiveData<Pair<String, VoteResult>> voteResult2 = getViewModel().getVoteResult();
        final Function1<Pair<? extends String, ? extends VoteResult>, Unit> function1 = new Function1<Pair<? extends String, ? extends VoteResult>, Unit>() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment.registerDataChange.1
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
                ContestantPostFragment contestantPostFragment = ContestantPostFragment.this;
                String totalTicketLeft = pair.getSecond().getTotalTicketLeft();
                Integer intOrNull = totalTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft) : null;
                String cycleTicketLeft = pair.getSecond().getCycleTicketLeft();
                contestantPostFragment.updateTopTicketTip(intOrNull, cycleTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft) : null);
            }
        };
        voteResult2.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContestantPostFragment.registerDataChange$lambda$1(function1, obj);
            }
        });
        MutableLiveData<PurchaseTicketResult> exchangeResult = getViewModel().getExchangeResult();
        final Function1<PurchaseTicketResult, Unit> function12 = new Function1<PurchaseTicketResult, Unit>() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment.registerDataChange.2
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
                ContestantPostFragment contestantPostFragment = ContestantPostFragment.this;
                String totalTicketLeft = purchaseTicketResult.getTotalTicketLeft();
                Integer intOrNull = totalTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft) : null;
                String cycleTicketLeft = purchaseTicketResult.getCycleTicketLeft();
                contestantPostFragment.updateTopTicketTip(intOrNull, cycleTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft) : null);
            }
        };
        exchangeResult.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContestantPostFragment.registerDataChange$lambda$2(function12, obj);
            }
        });
        VotePostViewModel sharedViewModel = getSharedViewModel();
        if (sharedViewModel == null || (voteResult = sharedViewModel.getVoteResult()) == null) {
            return;
        }
        final Function1<Pair<? extends String, ? extends VoteResult>, Unit> function13 = new Function1<Pair<? extends String, ? extends VoteResult>, Unit>() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment.registerDataChange.3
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
                ContestantPostFragment.this.updateTicketStatusAfterVote(pair.getFirst(), pair.getSecond());
                ContestantPostFragment contestantPostFragment = ContestantPostFragment.this;
                String totalTicketLeft = pair.getSecond().getTotalTicketLeft();
                Integer intOrNull = totalTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft) : null;
                String cycleTicketLeft = pair.getSecond().getCycleTicketLeft();
                contestantPostFragment.updateTopTicketTip(intOrNull, cycleTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft) : null);
            }
        };
        voteResult.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.ContestantPostFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContestantPostFragment.registerDataChange$lambda$3(function13, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDataChange$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment
    public void afterVote(@NotNull VoteResultEvent voteResultEvent) {
        String cycleTicketLeft;
        String totalTicketLeft;
        Intrinsics.checkNotNullParameter(voteResultEvent, "voteResultEvent");
        super.afterVote(voteResultEvent);
        VoteResult voteResult = voteResultEvent.getVoteResult();
        Integer intOrNull = null;
        Integer intOrNull2 = (voteResult == null || (totalTicketLeft = voteResult.getTotalTicketLeft()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft);
        VoteResult voteResult2 = voteResultEvent.getVoteResult();
        if (voteResult2 != null && (cycleTicketLeft = voteResult2.getCycleTicketLeft()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft);
        }
        updateTopTicketTip(intOrNull2, intOrNull);
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment
    public void afterExchange(@NotNull PurchaseTicketResult purchaseResult) {
        Intrinsics.checkNotNullParameter(purchaseResult, "purchaseResult");
        super.afterExchange(purchaseResult);
        String totalTicketLeft = purchaseResult.getTotalTicketLeft();
        Integer intOrNull = totalTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft) : null;
        String cycleTicketLeft = purchaseResult.getCycleTicketLeft();
        updateTopTicketTip(intOrNull, cycleTicketLeft != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cycleTicketLeft) : null);
    }

    public final void updateTopTicketTip(Integer totalTicketsLeft, Integer cycleTicketsLeft) {
        VotePostArgument votePostArgument = getVotePostArgument();
        TextView textView = null;
        if (Intrinsics.areEqual(votePostArgument != null ? votePostArgument.getCycleType() : null, "DAY")) {
            TextView textView2 = this.tvRemainVotes;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRemainVotes");
                textView2 = null;
            }
            textView2.setText(Resource.getString(R$string.today_remain_vote, String.valueOf(totalTicketsLeft != null ? totalTicketsLeft.intValue() : 0)));
            if (cycleTicketsLeft != null && cycleTicketsLeft.intValue() > 0) {
                TextView textView3 = this.tvVoteTip;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvVoteTip");
                    textView3 = null;
                }
                ViewExtensionsKt.visible(textView3);
                TextView textView4 = this.tvVoteTip;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvVoteTip");
                } else {
                    textView = textView4;
                }
                textView.setText(Resource.getString(R$string.expire_vote_tip, String.valueOf(cycleTicketsLeft != null ? cycleTicketsLeft.intValue() : 0)));
                return;
            }
            TextView textView5 = this.tvVoteTip;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoteTip");
            } else {
                textView = textView5;
            }
            ViewExtensionsKt.gone(textView);
            return;
        }
        TextView textView6 = this.tvVoteTip;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoteTip");
            textView6 = null;
        }
        ViewExtensionsKt.gone(textView6);
        TextView textView7 = this.tvRemainVotes;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemainVotes");
        } else {
            textView = textView7;
        }
        textView.setText(Resource.getString(R$string.vote_remain_count, String.valueOf(totalTicketsLeft != null ? totalTicketsLeft.intValue() : 0)));
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment
    @NotNull
    public VotePostType getPostType() {
        return VotePostType.VOTE;
    }
}
