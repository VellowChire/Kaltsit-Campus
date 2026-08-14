package com.tmall.campus.community.post.adapter;

import android.content.Context;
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
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFlowerRankAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J&\u0010\u000f\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0014J\"\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u0012H\u0002R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/RankInfo;", "Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter$ViewHolder;", "()V", "onJumpToProfilePageListener", "Lkotlin/Function1;", "", "", "getOnJumpToProfilePageListener", "()Lkotlin/jvm/functions/Function1;", "setOnJumpToProfilePageListener", "(Lkotlin/jvm/functions/Function1;)V", "formatTimeStamp", "timeStamp", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "updateAvatar", "view", "Landroid/widget/ImageView;", "rankInfo", "bordarColor", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostFlowerRankAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostFlowerRankAdapter.kt\ncom/tmall/campus/community/post/adapter/PostFlowerRankAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
public final class PostFlowerRankAdapter extends BaseQuickAdapter<RankInfo, ViewHolder> {

    @Nullable
    public Function1<? super String, Unit> onJumpToProfilePageListener;

    public PostFlowerRankAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final Function1<String, Unit> getOnJumpToProfilePageListener() {
        return this.onJumpToProfilePageListener;
    }

    public final void setOnJumpToProfilePageListener(@Nullable Function1<? super String, Unit> function1) {
        this.onJumpToProfilePageListener = function1;
    }

    /* JADX INFO: compiled from: PostFlowerRankAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/PostFlowerRankAdapter;Landroid/view/View;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivCrown", "getIvCrown", "tvFlowerCount", "Landroid/widget/TextView;", "getTvFlowerCount", "()Landroid/widget/TextView;", "tvNickname", "getTvNickname", "tvTime", "getTvTime", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivAvatar;

        @NotNull
        public final ImageView ivCrown;
        public final /* synthetic */ PostFlowerRankAdapter this$0;

        @NotNull
        public final TextView tvFlowerCount;

        @NotNull
        public final TextView tvNickname;

        @NotNull
        public final TextView tvTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PostFlowerRankAdapter postFlowerRankAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postFlowerRankAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivAvatar = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_crown);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivCrown = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_nikename);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvNickname = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.tv_flower_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvFlowerCount = (TextView) viewFindViewById5;
        }

        @NotNull
        public final ImageView getIvAvatar() {
            return this.ivAvatar;
        }

        @NotNull
        public final ImageView getIvCrown() {
            return this.ivCrown;
        }

        @NotNull
        public final TextView getTvNickname() {
            return this.tvNickname;
        }

        @NotNull
        public final TextView getTvTime() {
            return this.tvTime;
        }

        @NotNull
        public final TextView getTvFlowerCount() {
            return this.tvFlowerCount;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_send_flower_rank, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable final RankInfo item) {
        Unit unit;
        String point;
        String lastGiveTime;
        String campusNickName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String defaultAvatar = null;
        if (item == null || (campusNickName = item.getCampusNickName()) == null) {
            unit = null;
        } else {
            holder.getTvNickname().setText(campusNickName);
            holder.getTvNickname().setTextColor(Resource.INSTANCE.getColor(R$color.ct_topic_title));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            holder.getTvNickname().setText("");
        }
        if (position == 0) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_gold);
            updateAvatar(holder.getIvAvatar(), item, Resource.INSTANCE.getColor(R$color.gift_rank_gold));
        } else if (position == 1) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_silver);
            updateAvatar(holder.getIvAvatar(), item, Resource.INSTANCE.getColor(R$color.gift_rank_silver));
        } else if (position == 2) {
            ViewExtensionsKt.visible(holder.getIvCrown());
            holder.getIvCrown().setImageResource(R$drawable.ic_gift_rank_copper);
            updateAvatar(holder.getIvAvatar(), item, Resource.INSTANCE.getColor(R$color.gift_rank_copper));
        } else {
            ViewExtensionsKt.gone(holder.getIvCrown());
            String avatarUrl = item != null ? item.getAvatarUrl() : null;
            if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
                defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
            } else if (item != null) {
                defaultAvatar = item.getAvatarUrl();
            }
            String str = defaultAvatar;
            if (str != null) {
                ImageViewExtensionsKt.load(holder.getIvAvatar(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
        if (item != null && (lastGiveTime = item.getLastGiveTime()) != null) {
            holder.getTvTime().setText(formatTimeStamp(lastGiveTime));
        }
        if (item != null && (point = item.getPoint()) != null) {
            TextView tvFlowerCount = holder.getTvFlowerCount();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Resource.getString(R$string.send_flower_count), Arrays.copyOf(new Object[]{point}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            tvFlowerCount.setText(str2);
        }
        ViewExtensionsKt.setOnThrottleClickListener(holder.getIvAvatar(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostFlowerRankAdapter.onBindViewHolder.6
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
                String userId;
                Function1<String, Unit> onJumpToProfilePageListener;
                RankInfo rankInfo = item;
                if (rankInfo == null || (userId = rankInfo.getUserId()) == null || (onJumpToProfilePageListener = this.getOnJumpToProfilePageListener()) == null) {
                    return;
                }
                onJumpToProfilePageListener.invoke(userId);
            }
        });
    }

    private final void updateAvatar(ImageView view, RankInfo rankInfo, int bordarColor) {
        String defaultAvatar = null;
        String avatarUrl = rankInfo != null ? rankInfo.getAvatarUrl() : null;
        if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
            defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
        } else if (rankInfo != null) {
            defaultAvatar = rankInfo.getAvatarUrl();
        }
        String str = defaultAvatar;
        if (str != null) {
            ImageViewExtensionsKt.load(view, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_0_5), bordarColor, Resource.getDimens(R$dimen.dp_0_5)), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final String formatTimeStamp(String timeStamp) {
        String str;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(timeStamp);
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            str = simpleDateFormat.format(new Date(jLongValue));
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }
}
