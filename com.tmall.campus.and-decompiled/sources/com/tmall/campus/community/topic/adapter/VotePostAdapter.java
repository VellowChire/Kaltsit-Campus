package com.tmall.campus.community.topic.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.detail.VotePostView;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000389:B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\u001e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0014J\u0010\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u000eJ\"\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u0014J0\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\"H\u0014J \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001dH\u0014J\u0010\u0010/\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0003H\u0016J\u0010\u00100\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u000e\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u000206J\u0016\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001dR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR.\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R8\u0010\u0014\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "onExchangeClickListener", "Lkotlin/Function0;", "", "getOnExchangeClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnExchangeClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onLikePostListener", "Lkotlin/Function2;", "", "", "getOnLikePostListener", "()Lkotlin/jvm/functions/Function2;", "setOnLikePostListener", "(Lkotlin/jvm/functions/Function2;)V", "onVoteClickListener", "Lkotlin/Function3;", "getOnVoteClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteClickListener", "(Lkotlin/jvm/functions/Function3;)V", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "getIndexById", "", "id", "getItemViewType", "position", "list", "", "getPostInfoById", "onBindViewHolder", "holder", "item", "payloads", "", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewAttachedToWindow", "setVotePostArgs", "updatePostStatusAfterPurchase", "purchaseResult", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "updatePostStatusAfterVote", "postVoteResult", "Lcom/tmall/campus/community/community/bean/VoteResult;", "voteIndex", "Companion", "LabelViewHolder", "PostViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVotePostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostAdapter.kt\ncom/tmall/campus/community/topic/adapter/VotePostAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1#2:179\n350#3,7:180\n*S KotlinDebug\n*F\n+ 1 VotePostAdapter.kt\ncom/tmall/campus/community/topic/adapter/VotePostAdapter\n*L\n82#1:180,7\n*E\n"})
public final class VotePostAdapter extends BaseQuickAdapter<PostInfo, RecyclerView.ViewHolder> {

    @Nullable
    public Function0<Unit> onExchangeClickListener;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onLikePostListener;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteClickListener;

    @Nullable
    public VotePostArgument votePostArgument;

    public VotePostAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, PostInfo postInfo, List list) {
        onBindViewHolder2(viewHolder, i, postInfo, (List<? extends Object>) list);
    }

    @Nullable
    public final Function0<Unit> getOnExchangeClickListener() {
        return this.onExchangeClickListener;
    }

    public final void setOnExchangeClickListener(@Nullable Function0<Unit> function0) {
        this.onExchangeClickListener = function0;
    }

    @Nullable
    public final Function3<String, String, String, Unit> getOnVoteClickListener() {
        return this.onVoteClickListener;
    }

    public final void setOnVoteClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onVoteClickListener = function3;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnLikePostListener() {
        return this.onLikePostListener;
    }

    public final void setOnLikePostListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onLikePostListener = function2;
    }

    public final void setVotePostArgs(@Nullable VotePostArgument votePostArgument) {
        this.votePostArgument = votePostArgument;
    }

    public final void updatePostStatusAfterVote(@NotNull VoteResult postVoteResult, int voteIndex) {
        int intOrNull;
        Intrinsics.checkNotNullParameter(postVoteResult, "postVoteResult");
        VotePostArgument votePostArgument = this.votePostArgument;
        if (votePostArgument != null) {
            String totalTicketLeft = postVoteResult.getTotalTicketLeft();
            if (totalTicketLeft == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft)) == null) {
                intOrNull = 0;
            }
            votePostArgument.setTotalTicketLeft(intOrNull);
        }
        Bundle bundle = new Bundle();
        bundle.putString("total_voted_times", postVoteResult.getTotalVotedTimes());
        bundle.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
        Unit unit = Unit.INSTANCE;
        notifyItemChanged(voteIndex, bundle);
        if (voteIndex == 0) {
            int itemCount = getItemCount() - 1;
            Bundle bundle2 = new Bundle();
            bundle2.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
            notifyItemRangeChanged(1, itemCount, bundle2);
            return;
        }
        if (voteIndex == getItemCount() - 1) {
            int itemCount2 = getItemCount() - 1;
            Bundle bundle3 = new Bundle();
            bundle3.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
            notifyItemRangeChanged(0, itemCount2, bundle3);
            return;
        }
        if (1 > voteIndex || voteIndex >= getItemCount() - 1) {
            return;
        }
        Bundle bundle4 = new Bundle();
        bundle4.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
        notifyItemRangeChanged(0, voteIndex, bundle4);
        int i = voteIndex + 1;
        int itemCount3 = (getItemCount() - 1) - voteIndex;
        Bundle bundle5 = new Bundle();
        bundle5.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
        notifyItemRangeChanged(i, itemCount3, bundle5);
    }

    public final void updatePostStatusAfterVote(@NotNull VoteResult postVoteResult) {
        int intOrNull;
        Intrinsics.checkNotNullParameter(postVoteResult, "postVoteResult");
        VotePostArgument votePostArgument = this.votePostArgument;
        if (votePostArgument != null) {
            String totalTicketLeft = postVoteResult.getTotalTicketLeft();
            if (totalTicketLeft == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketLeft)) == null) {
                intOrNull = 0;
            }
            votePostArgument.setTotalTicketLeft(intOrNull);
        }
        int itemCount = getItemCount();
        Bundle bundle = new Bundle();
        bundle.putString("total_tickets_left", postVoteResult.getTotalTicketLeft());
        Unit unit = Unit.INSTANCE;
        notifyItemRangeChanged(0, itemCount, bundle);
    }

    public final void updatePostStatusAfterPurchase(@NotNull PurchaseTicketResult purchaseResult) {
        Intrinsics.checkNotNullParameter(purchaseResult, "purchaseResult");
        if (purchaseResult.getTotalTicketLeft() == null) {
            return;
        }
        VotePostArgument votePostArgument = this.votePostArgument;
        if (votePostArgument != null) {
            votePostArgument.setTotalTicketLeft(StringsKt__StringNumberConversionsKt.toIntOrNull(purchaseResult.getTotalTicketLeft()));
        }
        int itemCount = getItemCount();
        Bundle bundle = new Bundle();
        bundle.putString("total_tickets_left", purchaseResult.getTotalTicketLeft());
        Unit unit = Unit.INSTANCE;
        notifyItemRangeChanged(0, itemCount, bundle);
    }

    @Nullable
    public final PostInfo getPostInfoById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int indexById = getIndexById(id);
        if (indexById == -1) {
            return null;
        }
        return getItems().get(indexById);
    }

    private final int getIndexById(String id) {
        Iterator<PostInfo> it = getItems().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.view_vote_post, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new PostViewHolder(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R$layout.item_discuss_label, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new LabelViewHolder(this, viewInflate2);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable PostInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof PostViewHolder) || item == null) {
            return;
        }
        ((PostViewHolder) holder).bindData(item);
    }

    /* JADX INFO: renamed from: onBindViewHolder, reason: avoid collision after fix types in other method */
    public void onBindViewHolder2(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable PostInfo item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (holder instanceof PostViewHolder) {
            if (!payloads.isEmpty()) {
                Object obj = payloads.get(payloads.size() - 1);
                Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
                if (bundle == null) {
                    return;
                }
                for (String str : bundle.keySet()) {
                    if (Intrinsics.areEqual(str, "total_tickets_left")) {
                        String string = bundle.getString("total_tickets_left", "");
                        if (item != null) {
                            ((PostViewHolder) holder).updateTotalTicketsPartially(string);
                        }
                    } else if (Intrinsics.areEqual(str, "total_voted_times")) {
                        String string2 = bundle.getString("total_voted_times", "");
                        if (item != null) {
                            ((PostViewHolder) holder).updateTotalVotedTimesPartially(string2);
                        }
                    }
                }
                return;
            }
            super.onBindViewHolder(holder, position, item, payloads);
        }
    }

    /* JADX INFO: compiled from: VotePostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VotePostAdapter$PostViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;Landroid/view/View;)V", "votePostView", "Lcom/tmall/campus/community/topic/detail/VotePostView;", "bindData", "", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "updateTotalTicketsPartially", "totalTicketsLeft", "", "updateTotalVotedTimesPartially", "totalVotedTimes", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class PostViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ VotePostAdapter this$0;

        @NotNull
        public final VotePostView votePostView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostViewHolder(@NotNull final VotePostAdapter votePostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = votePostAdapter;
            VotePostView votePostView = (VotePostView) itemView;
            this.votePostView = votePostView;
            votePostView.setOnVoteClickListener(votePostAdapter.getOnVoteClickListener());
            votePostView.setOnExchangeClick(votePostAdapter.getOnExchangeClickListener());
            votePostView.setOnLikePostListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.community.topic.adapter.VotePostAdapter$PostViewHolder$1$1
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
                    long j;
                    Long longOrNull;
                    Long longOrNull2;
                    Intrinsics.checkNotNullParameter(postId, "postId");
                    PostInfo postInfoById = votePostAdapter.getPostInfoById(postId);
                    if (postInfoById != null) {
                        VotePostAdapter votePostAdapter2 = votePostAdapter;
                        int iItemIndexOfFirst = votePostAdapter2.itemIndexOfFirst(postInfoById);
                        if (iItemIndexOfFirst != -1) {
                            votePostAdapter2.getItems().get(iItemIndexOfFirst).setPraise(String.valueOf(z));
                            PostInfo postInfo = votePostAdapter2.getItems().get(iItemIndexOfFirst);
                            String praiseCount = postInfoById.getPraiseCount();
                            String strValueOf = null;
                            if ((praiseCount != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount) : null) != null) {
                                long jLongValue = 0;
                                String praiseCount2 = postInfoById.getPraiseCount();
                                if (z) {
                                    if (praiseCount2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount2)) != null) {
                                        jLongValue = longOrNull2.longValue();
                                    }
                                    j = jLongValue + 1;
                                } else {
                                    if (praiseCount2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount2)) != null) {
                                        jLongValue = longOrNull.longValue();
                                    }
                                    j = jLongValue - 1;
                                }
                                strValueOf = String.valueOf(j);
                            } else if (z) {
                                strValueOf = "1";
                            }
                            postInfo.setPraiseCount(strValueOf);
                        }
                        Function2<String, Boolean, Unit> onLikePostListener = votePostAdapter2.getOnLikePostListener();
                        if (onLikePostListener != null) {
                            onLikePostListener.mo86887invoke(postId, Boolean.valueOf(z));
                        }
                    }
                }
            });
        }

        public final void bindData(@NotNull PostInfo postInfo) {
            Intrinsics.checkNotNullParameter(postInfo, "postInfo");
            VotePostView.setData$default(this.votePostView, postInfo, this.this$0.votePostArgument, null, 4, null);
        }

        public final void updateTotalTicketsPartially(@Nullable String totalTicketsLeft) {
            if (totalTicketsLeft == null) {
                return;
            }
            this.votePostView.updateTotalTicketsLeft(totalTicketsLeft);
        }

        public final void updateTotalVotedTimesPartially(@Nullable String totalVotedTimes) {
            if (totalVotedTimes == null) {
                return;
            }
            this.votePostView.updateTotalVotedTimes(totalVotedTimes);
        }
    }

    /* JADX INFO: compiled from: VotePostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VotePostAdapter$LabelViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class LabelViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ VotePostAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LabelViewHolder(@NotNull VotePostAdapter votePostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = votePostAdapter;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends PostInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return list.get(position).getDiscussLabel() ? 1 : 0;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof LabelViewHolder) && (holder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }
}
