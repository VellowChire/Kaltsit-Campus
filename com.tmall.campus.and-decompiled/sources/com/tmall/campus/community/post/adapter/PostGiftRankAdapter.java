package com.tmall.campus.community.post.adapter;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostGiftRankAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u001e\u0010\u0017\u001a\u00020\n2\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0016H\u0016J\u001c\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0016H\u0016J\u0016\u0010\u001e\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001fJ\"\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u0016H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter$ViewHolder;", "()V", "data", "", "Lcom/tmall/campus/ui/bean/RankInfo;", "onJumpToProfilePageListener", "Lkotlin/Function1;", "", "", "getOnJumpToProfilePageListener", "()Lkotlin/jvm/functions/Function1;", "setOnJumpToProfilePageListener", "(Lkotlin/jvm/functions/Function1;)V", "onWakeSendFlowerDialogListener", "Lkotlin/Function0;", "getOnWakeSendFlowerDialogListener", "()Lkotlin/jvm/functions/Function0;", "setOnWakeSendFlowerDialogListener", "(Lkotlin/jvm/functions/Function0;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "updateAvatar", "view", "Landroid/widget/ImageView;", "rankInfo", "bordarColor", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostGiftRankAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostGiftRankAdapter.kt\ncom/tmall/campus/community/post/adapter/PostGiftRankAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class PostGiftRankAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final List<RankInfo> data = new ArrayList();

    @Nullable
    public Function1<? super String, Unit> onJumpToProfilePageListener;

    @Nullable
    public Function0<Unit> onWakeSendFlowerDialogListener;

    @Nullable
    public final Function1<String, Unit> getOnJumpToProfilePageListener() {
        return this.onJumpToProfilePageListener;
    }

    public final void setOnJumpToProfilePageListener(@Nullable Function1<? super String, Unit> function1) {
        this.onJumpToProfilePageListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnWakeSendFlowerDialogListener() {
        return this.onWakeSendFlowerDialogListener;
    }

    public final void setOnWakeSendFlowerDialogListener(@Nullable Function0<Unit> function0) {
        this.onWakeSendFlowerDialogListener = function0;
    }

    /* JADX INFO: compiled from: PostGiftRankAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter;Landroid/view/View;)V", "ivAbsent", "Landroid/widget/ImageView;", "getIvAbsent", "()Landroid/widget/ImageView;", "ivCrown", "getIvCrown", "tvNickname", "Landroid/widget/TextView;", "getTvNickname", "()Landroid/widget/TextView;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivAbsent;

        @NotNull
        public final ImageView ivCrown;
        public final /* synthetic */ PostGiftRankAdapter this$0;

        @NotNull
        public final TextView tvNickname;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PostGiftRankAdapter postGiftRankAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postGiftRankAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_absent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivAbsent = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_crown);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivCrown = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_nikename);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvNickname = (TextView) viewFindViewById3;
        }

        @NotNull
        public final ImageView getIvAbsent() {
            return this.ivAbsent;
        }

        @NotNull
        public final ImageView getIvCrown() {
            return this.ivCrown;
        }

        @NotNull
        public final TextView getTvNickname() {
            return this.tvNickname;
        }
    }

    public final void setData(@NotNull List<RankInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_post_gift_rank, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        Unit unit;
        String avatarUrl;
        String campusNickName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final RankInfo rankInfo = this.data.get(position);
        if (rankInfo == null || (campusNickName = rankInfo.getCampusNickName()) == null) {
            unit = null;
        } else {
            holder.getTvNickname().setText(campusNickName);
            holder.getTvNickname().setTextColor(Resource.INSTANCE.getColor(R$color.ct_topic_content));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            holder.getTvNickname().setText(Resource.getString(R$string.temporarily_absent));
            holder.getTvNickname().setTextColor(Resource.INSTANCE.getColor(R$color.post_detail_campus));
        }
        if (position == 0) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_gold);
            updateAvatar(holder.getIvAbsent(), rankInfo, Resource.INSTANCE.getColor(R$color.gift_rank_gold));
        } else if (position == 1) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_silver);
            updateAvatar(holder.getIvAbsent(), rankInfo, Resource.INSTANCE.getColor(R$color.gift_rank_silver));
        } else if (position == 2) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_copper);
            updateAvatar(holder.getIvAbsent(), rankInfo, Resource.INSTANCE.getColor(R$color.gift_rank_copper));
        } else {
            ViewExtensionsKt.gone(holder.getIvCrown());
            String avatarUrl2 = rankInfo != null ? rankInfo.getAvatarUrl() : null;
            if (avatarUrl2 == null || StringsKt__StringsJVMKt.isBlank(avatarUrl2)) {
                holder.getIvAbsent().setImageResource(R$drawable.ic_temporarily_absent);
            } else if (rankInfo != null && (avatarUrl = rankInfo.getAvatarUrl()) != null) {
                ImageViewExtensionsKt.load(holder.getIvAbsent(), avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostGiftRankAdapter.onBindViewHolder.4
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
                Function1<String, Unit> onJumpToProfilePageListener;
                RankInfo rankInfo2 = rankInfo;
                if (rankInfo2 != null && rankInfo2.getAvatarUrl() != null) {
                    RankInfo rankInfo3 = rankInfo;
                    PostGiftRankAdapter postGiftRankAdapter = this;
                    String userId = rankInfo3.getUserId();
                    Unit unit2 = null;
                    if (userId != null && (onJumpToProfilePageListener = postGiftRankAdapter.getOnJumpToProfilePageListener()) != null) {
                        onJumpToProfilePageListener.invoke(userId);
                        unit2 = Unit.INSTANCE;
                    }
                    if (unit2 != null) {
                        return;
                    }
                }
                Function0<Unit> onWakeSendFlowerDialogListener = this.getOnWakeSendFlowerDialogListener();
                if (onWakeSendFlowerDialogListener != null) {
                    onWakeSendFlowerDialogListener.invoke();
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        });
    }

    public final void updateAvatar(ImageView view, RankInfo rankInfo, int bordarColor) {
        Unit unit;
        if (rankInfo == null) {
            view.setImageResource(R$drawable.ic_temporarily_absent);
            return;
        }
        String avatarUrl = rankInfo.getAvatarUrl();
        String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : rankInfo.getAvatarUrl();
        if (defaultAvatar != null) {
            ImageViewExtensionsKt.load(view, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_0_5), bordarColor, Resource.getDimens(R$dimen.dp_0_5)), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            view.setImageResource(R$drawable.ic_temporarily_absent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
