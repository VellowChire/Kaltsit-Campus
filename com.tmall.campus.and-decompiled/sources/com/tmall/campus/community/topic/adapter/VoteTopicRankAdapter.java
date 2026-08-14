package com.tmall.campus.community.topic.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.topic.bean.VoteRankItem;
import com.tmall.campus.community.topic.bean.VoteRankUser;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteTopicRankAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0017\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0014J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "getItemCount", "", "items", "", "getItemViewType", "position", "list", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "updateVoteCount", "Companion", "RankViewHolder", "TopThreeViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VoteTopicRankAdapter extends BaseQuickAdapter<VoteRankItem, RecyclerView.ViewHolder> {
    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends VoteRankItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return position == 0 ? 0 : 1;
    }

    public VoteTopicRankAdapter() {
        super(null, 1, null);
    }

    public final void updateVoteCount(int position) {
        VoteRankItem voteRankItem;
        if (position < 0 || position >= getItems().size() || (voteRankItem = (VoteRankItem) CollectionsKt___CollectionsKt.getOrNull(getItems(), position)) == null) {
            return;
        }
        Integer voteNum = voteRankItem.getVoteNum();
        voteRankItem.setVoteNum(Integer.valueOf((voteNum != null ? voteNum.intValue() : 0) + 1));
        voteRankItem.setVoted(Boolean.TRUE);
        if (position < 3) {
            notifyItemChanged(0);
        } else {
            notifyItemChanged(position - 2);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemCount(@NotNull List<? extends VoteRankItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.size() <= 3) {
            return 1;
        }
        return items.size() - 2;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_vote_topic_rank_top_three, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new TopThreeViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.item_vote_topic_rank, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new RankViewHolder(this, viewInflate2);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable VoteRankItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof RankViewHolder) {
            int i = position + 2;
            RankViewHolder rankViewHolder = (RankViewHolder) holder;
            VoteRankItem voteRankItem = (VoteRankItem) CollectionsKt___CollectionsKt.getOrNull(getItems(), i);
            if (voteRankItem == null) {
                return;
            }
            rankViewHolder.bind(voteRankItem, i);
            return;
        }
        if (holder instanceof TopThreeViewHolder) {
            ((TopThreeViewHolder) holder).bind(CollectionsKt___CollectionsKt.take(getItems(), 3));
        }
    }

    /* JADX INFO: compiled from: VoteTopicRankAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter$RankViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter;Landroid/view/View;)V", "ivAvatar", "Landroid/widget/ImageView;", "tvNickName", "Landroid/widget/TextView;", "tvRankNumber", "tvVoteCount", "tvVoted", "bind", "", "rankItem", "Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class RankViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivAvatar;
        public final /* synthetic */ VoteTopicRankAdapter this$0;

        @NotNull
        public final TextView tvNickName;

        @NotNull
        public final TextView tvRankNumber;

        @NotNull
        public final TextView tvVoteCount;

        @NotNull
        public final TextView tvVoted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RankViewHolder(@NotNull VoteTopicRankAdapter voteTopicRankAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = voteTopicRankAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivAvatar = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_rank_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvRankNumber = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_nick_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvNickName = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_vote_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvVoteCount = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.tv_voted);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvVoted = (TextView) viewFindViewById5;
        }

        public final void bind(@NotNull VoteRankItem rankItem, int position) {
            String campusNickName;
            String avatarUrl;
            Intrinsics.checkNotNullParameter(rankItem, "rankItem");
            VoteRankUser user = rankItem.getUser();
            if (user != null && (avatarUrl = user.getAvatarUrl()) != null) {
                ImageViewExtensionsKt.load(this.ivAvatar, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            this.tvRankNumber.setText(String.valueOf(rankItem.getRank()));
            TextView textView = this.tvNickName;
            VoteRankUser user2 = rankItem.getUser();
            if (user2 == null || (campusNickName = user2.getCampusNickName()) == null) {
                campusNickName = "";
            }
            textView.setText(campusNickName);
            this.tvVoteCount.setText(String.valueOf(rankItem.getVoteNum()));
            if (Intrinsics.areEqual(rankItem.getVoted(), Boolean.TRUE)) {
                ViewExtensionsKt.visible(this.tvVoted);
            } else {
                ViewExtensionsKt.gone(this.tvVoted);
            }
        }
    }

    /* JADX INFO: compiled from: VoteTopicRankAdapter.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter$TopThreeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/topic/adapter/VoteTopicRankAdapter;Landroid/view/View;)V", "firstRankCard", "secondRankCard", "thirdRankCard", "bind", "", "topThreeList", "", "Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "bindFirstRankCard", "rankItem", "bindSecondRankCard", "bindThirdRankCard", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class TopThreeViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final View firstRankCard;

        @NotNull
        public final View secondRankCard;

        @NotNull
        public final View thirdRankCard;
        public final /* synthetic */ VoteTopicRankAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopThreeViewHolder(@NotNull VoteTopicRankAdapter voteTopicRankAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = voteTopicRankAdapter;
            View viewFindViewById = itemView.findViewById(R$id.rank_card1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.firstRankCard = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.rank_card2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.secondRankCard = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.rank_card3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.thirdRankCard = viewFindViewById3;
        }

        public final void bind(@NotNull List<VoteRankItem> topThreeList) {
            Intrinsics.checkNotNullParameter(topThreeList, "topThreeList");
            if (!topThreeList.isEmpty()) {
                bindFirstRankCard(topThreeList.get(0));
                ViewExtensionsKt.visible(this.firstRankCard);
            } else {
                ViewExtensionsKt.gone(this.firstRankCard);
            }
            if (topThreeList.size() > 1) {
                bindSecondRankCard(topThreeList.get(1));
                ViewExtensionsKt.visible(this.secondRankCard);
            } else {
                ViewExtensionsKt.gone(this.secondRankCard);
            }
            if (topThreeList.size() > 2) {
                bindThirdRankCard(topThreeList.get(2));
                ViewExtensionsKt.visible(this.thirdRankCard);
            } else {
                ViewExtensionsKt.gone(this.thirdRankCard);
            }
        }

        public final void bindFirstRankCard(VoteRankItem rankItem) {
            String campusNickName;
            String avatarUrl;
            ImageView imageView = (ImageView) this.firstRankCard.findViewById(R$id.iv_avatar1);
            TextView textView = (TextView) this.firstRankCard.findViewById(R$id.tv_nick_name1);
            TextView textView2 = (TextView) this.firstRankCard.findViewById(R$id.tv_vote_count1);
            TextView textView3 = (TextView) this.firstRankCard.findViewById(R$id.tv_voted1);
            VoteRankUser user = rankItem.getUser();
            if (user == null || (campusNickName = user.getCampusNickName()) == null) {
                campusNickName = "";
            }
            textView.setText(campusNickName);
            textView2.setText(String.valueOf(rankItem.getVoteNum()));
            if (Intrinsics.areEqual(rankItem.getVoted(), Boolean.TRUE)) {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.visible(textView3);
            } else {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.gone(textView3);
            }
            VoteRankUser user2 = rankItem.getUser();
            String avatarUrl2 = user2 != null ? user2.getAvatarUrl() : null;
            if (avatarUrl2 == null || avatarUrl2.length() == 0) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, com.tmall.campus.community.R$drawable.ic_def_rank_1, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                return;
            }
            Intrinsics.checkNotNull(imageView);
            VoteRankUser user3 = rankItem.getUser();
            if (user3 == null || (avatarUrl = user3.getAvatarUrl()) == null) {
                return;
            }
            ImageViewExtensionsKt.load(imageView, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.community.R$drawable.ic_def_rank_1, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }

        public final void bindSecondRankCard(VoteRankItem rankItem) {
            String campusNickName;
            String avatarUrl;
            ImageView imageView = (ImageView) this.secondRankCard.findViewById(R$id.iv_avatar2);
            TextView textView = (TextView) this.secondRankCard.findViewById(R$id.tv_nick_name2);
            TextView textView2 = (TextView) this.secondRankCard.findViewById(R$id.tv_vote_count2);
            TextView textView3 = (TextView) this.secondRankCard.findViewById(R$id.tv_voted2);
            VoteRankUser user = rankItem.getUser();
            if (user == null || (campusNickName = user.getCampusNickName()) == null) {
                campusNickName = "";
            }
            textView.setText(campusNickName);
            textView2.setText(String.valueOf(rankItem.getVoteNum()));
            if (Intrinsics.areEqual(rankItem.getVoted(), Boolean.TRUE)) {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.visible(textView3);
            } else {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.gone(textView3);
            }
            VoteRankUser user2 = rankItem.getUser();
            String avatarUrl2 = user2 != null ? user2.getAvatarUrl() : null;
            if (avatarUrl2 == null || avatarUrl2.length() == 0) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, com.tmall.campus.community.R$drawable.ic_def_rank_2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                return;
            }
            Intrinsics.checkNotNull(imageView);
            VoteRankUser user3 = rankItem.getUser();
            if (user3 == null || (avatarUrl = user3.getAvatarUrl()) == null) {
                return;
            }
            ImageViewExtensionsKt.load(imageView, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.community.R$drawable.ic_def_rank_2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }

        public final void bindThirdRankCard(VoteRankItem rankItem) {
            String campusNickName;
            String avatarUrl;
            ImageView imageView = (ImageView) this.thirdRankCard.findViewById(R$id.iv_avatar3);
            TextView textView = (TextView) this.thirdRankCard.findViewById(R$id.tv_nick_name3);
            TextView textView2 = (TextView) this.thirdRankCard.findViewById(R$id.tv_vote_count3);
            TextView textView3 = (TextView) this.thirdRankCard.findViewById(R$id.tv_voted3);
            VoteRankUser user = rankItem.getUser();
            if (user == null || (campusNickName = user.getCampusNickName()) == null) {
                campusNickName = "";
            }
            textView.setText(campusNickName);
            textView2.setText(String.valueOf(rankItem.getVoteNum()));
            if (Intrinsics.areEqual(rankItem.getVoted(), Boolean.TRUE)) {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.visible(textView3);
            } else {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.gone(textView3);
            }
            VoteRankUser user2 = rankItem.getUser();
            String avatarUrl2 = user2 != null ? user2.getAvatarUrl() : null;
            if (avatarUrl2 == null || avatarUrl2.length() == 0) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, com.tmall.campus.community.R$drawable.ic_def_rank_3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                return;
            }
            Intrinsics.checkNotNull(imageView);
            VoteRankUser user3 = rankItem.getUser();
            if (user3 == null || (avatarUrl = user3.getAvatarUrl()) == null) {
                return;
            }
            ImageViewExtensionsKt.load(imageView, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.community.R$drawable.ic_def_rank_3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }
}
