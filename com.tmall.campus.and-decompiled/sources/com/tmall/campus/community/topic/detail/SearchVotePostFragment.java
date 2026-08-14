package com.tmall.campus.community.topic.detail;

import android.os.Bundle;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostType;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SearchVotePostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/SearchVotePostFragment;", "Lcom/tmall/campus/community/topic/detail/VotePostFragment;", "()V", "getPostType", "Lcom/tmall/campus/community/topic/bean/VotePostType;", WeexContainerFragment.KEY_INIT_DATA, "", "refresh", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SearchVotePostFragment extends VotePostFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SearchVotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/SearchVotePostFragment$Companion;", "", "()V", "ARG_PARAMS", "", "newInstance", "Lcom/tmall/campus/community/topic/detail/SearchVotePostFragment;", "args", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final SearchVotePostFragment newInstance(@NotNull VotePostArgument args) {
            Intrinsics.checkNotNullParameter(args, "args");
            SearchVotePostFragment searchVotePostFragment = new SearchVotePostFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_post_params", args);
            searchVotePostFragment.setArguments(bundle);
            return searchVotePostFragment;
        }
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        setVotePostArgument(arguments != null ? (VotePostArgument) arguments.getParcelable("arg_post_params") : null);
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment
    @NotNull
    public VotePostType getPostType() {
        return VotePostType.SEARCH;
    }

    @Override // com.tmall.campus.community.topic.detail.VotePostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        refresh();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.SearchVotePostFragment$refresh$1 */
    /* JADX INFO: compiled from: SearchVotePostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.SearchVotePostFragment$refresh$1", m86453f = "SearchVotePostFragment.kt", m86454i = {}, m86455l = {35}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219151(Continuation<? super C219151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchVotePostFragment.this.new C219151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            VotePostArgument.ActParam actParas;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostViewModel viewModel = SearchVotePostFragment.this.getViewModel();
                VotePostArgument votePostArgument = SearchVotePostFragment.this.getVotePostArgument();
                VotePostType postType = SearchVotePostFragment.this.getPostType();
                VotePostArgument votePostArgument2 = SearchVotePostFragment.this.getVotePostArgument();
                String keyword = (votePostArgument2 == null || (actParas = votePostArgument2.getActParas()) == null) ? null : actParas.getKeyword();
                this.label = 1;
                if (viewModel.loadFirstPage(votePostArgument, postType, keyword, this) == coroutine_suspended) {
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

    private final void refresh() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219151(null), 2, (Object) null);
    }
}
