package com.tmall.campus.community.community.adapter;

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
import com.luck.picture.lib.C15747R;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowFansAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/FollowFansAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/FollowedUser;", "Lcom/tmall/campus/community/community/adapter/FollowFansAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFollowFansAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FollowFansAdapter.kt\ncom/tmall/campus/community/community/adapter/FollowFansAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class FollowFansAdapter extends BaseQuickAdapter<FollowedUser, ViewHolder> {
    public FollowFansAdapter() {
        super(null, 1, null);
    }

    /* JADX INFO: compiled from: FollowFansAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/FollowFansAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/community/community/adapter/FollowFansAdapter;Landroid/view/View;)V", "iv", "Landroid/widget/ImageView;", "getIv", "()Landroid/widget/ImageView;", "iv$delegate", "Lkotlin/Lazy;", "tvCampus", "Landroid/widget/TextView;", "getTvCampus", "()Landroid/widget/TextView;", "tvCampus$delegate", "tvFollow", "getTvFollow", "tvFollow$delegate", "tvName", "getTvName", "tvName$delegate", "bind", "", "followedUser", "Lcom/tmall/campus/ui/bean/FollowedUser;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: iv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy iv;
        public final /* synthetic */ FollowFansAdapter this$0;

        /* JADX INFO: renamed from: tvCampus$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCampus;

        /* JADX INFO: renamed from: tvFollow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvFollow;

        /* JADX INFO: renamed from: tvName$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull FollowFansAdapter followFansAdapter, final View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = followFansAdapter;
            this.iv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.community.adapter.FollowFansAdapter$ViewHolder$iv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.iv_avatar);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.community.adapter.FollowFansAdapter$ViewHolder$tvName$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.tv_name);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.community.adapter.FollowFansAdapter$ViewHolder$tvCampus$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.tv_campus);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvFollow = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.community.adapter.FollowFansAdapter$ViewHolder$tvFollow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.tv_follow);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        private final ImageView getIv() {
            return (ImageView) this.iv.getValue();
        }

        private final TextView getTvName() {
            return (TextView) this.tvName.getValue();
        }

        private final TextView getTvCampus() {
            return (TextView) this.tvCampus.getValue();
        }

        private final TextView getTvFollow() {
            return (TextView) this.tvFollow.getValue();
        }

        public final void bind(@NotNull FollowedUser followedUser) {
            Intrinsics.checkNotNullParameter(followedUser, "followedUser");
            ImageView iv = getIv();
            String avatarUrl = followedUser.getAvatarUrl();
            if (avatarUrl == null) {
                avatarUrl = UserCenter.INSTANCE.getDefaultAvatar();
            }
            ImageViewExtensionsKt.load(iv, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            getTvName().setText(followedUser.getCampusNickName());
            String campusName = followedUser.getCampusName();
            if (campusName == null || StringsKt__StringsJVMKt.isBlank(campusName) || !Intrinsics.areEqual(followedUser.getAuthStatus(), AuthStatus.AUTHENTICATED.getValue())) {
                ViewExtensionsKt.gone(getTvCampus());
            } else {
                ViewExtensionsKt.visible(getTvCampus());
                getTvCampus().setText(followedUser.getCampusName());
            }
            String followedStatus = followedUser.getFollowedStatus();
            if (Intrinsics.areEqual(followedStatus, FollowStatus.FOLLOWED.getStatus())) {
                getTvFollow().setText(Resource.getString(R$string.followed));
                getTvFollow().setBackgroundResource(R$drawable.bg_message_action_btn);
                getTvFollow().setTextColor(Resource.INSTANCE.getColor(C15747R.color.ps_color_66));
                return;
            }
            if (Intrinsics.areEqual(followedStatus, FollowStatus.FANS_FOLLOWED.getStatus())) {
                getTvFollow().setText(Resource.getString(R$string.follow_back));
                getTvFollow().setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_btn_post_selected);
                getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
            } else if (Intrinsics.areEqual(followedStatus, FollowStatus.ALL_FOLLOWED.getStatus())) {
                getTvFollow().setText(Resource.getString(R$string.follow_together));
                getTvFollow().setBackgroundResource(R$drawable.bg_message_action_btn);
                getTvFollow().setTextColor(Resource.INSTANCE.getColor(C15747R.color.ps_color_66));
            } else if (Intrinsics.areEqual(followedStatus, FollowStatus.UNFOLLOW.getStatus())) {
                getTvFollow().setText(Resource.getString(R$string.follow));
                getTvFollow().setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_btn_post_selected);
                getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
            } else {
                getTvFollow().setText(Resource.getString(R$string.follow));
                getTvFollow().setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_btn_post_selected);
                getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_follow_fans, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable FollowedUser item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item);
        }
    }
}
