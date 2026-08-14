package com.tmall.campus.and.share.user;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.IUserCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareUserAvatarAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0014\u0010\u001c\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u0014\u0010\u001f\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u001c\u0010!\u001a\u00020\t2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t0\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "data", "", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "onMoreClickListener", "Lkotlin/Function0;", "", "onSelectionChangedListener", "Lkotlin/Function1;", "selectedUser", "userCenterService", "Lcom/tmall/campus/route/IUserCenter;", "getItemCount", "", "getItemViewType", "position", "getSelectedUser", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "selectUser", "user", "setData", "users", "", "setOnMoreClickListener", "listener", "setOnSelectionChangedListener", "ArrowViewHolder", "Companion", "UserViewHolder", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareUserAvatarAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @Nullable
    public Function0<Unit> onMoreClickListener;

    @Nullable
    public Function1<? super ShareUser, Unit> onSelectionChangedListener;

    @Nullable
    public ShareUser selectedUser;

    @Nullable
    public final IUserCenter userCenterService = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);

    @NotNull
    public final List<ShareUser> data = new ArrayList();

    /* JADX INFO: compiled from: ShareUserAvatarAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter$UserViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter;Landroid/view/View;)V", "flAvatarContainer", "Landroid/widget/FrameLayout;", "ivUser", "Landroid/widget/ImageView;", "llUser", "Landroid/widget/LinearLayout;", "tvUser", "Landroid/widget/TextView;", "bind", "", "user", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "updateSelectionState", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nShareUserAvatarAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUserAvatarAdapter.kt\ncom/tmall/campus/and/share/user/ShareUserAvatarAdapter$UserViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
    public final class UserViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final FrameLayout flAvatarContainer;

        @NotNull
        public final ImageView ivUser;

        @NotNull
        public final LinearLayout llUser;
        public final /* synthetic */ ShareUserAvatarAdapter this$0;

        @NotNull
        public final TextView tvUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserViewHolder(@NotNull ShareUserAvatarAdapter shareUserAvatarAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = shareUserAvatarAdapter;
            View viewFindViewById = itemView.findViewById(R$id.ll_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.llUser = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.fl_avatar_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.flAvatarContainer = (FrameLayout) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivUser = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvUser = (TextView) viewFindViewById4;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bind(@NotNull final ShareUser user) {
            String str;
            Intrinsics.checkNotNullParameter(user, "user");
            String avatar = user.getAvatar();
            String str2 = "";
            if (avatar == null) {
                IUserCenter iUserCenter = this.this$0.userCenterService;
                if (iUserCenter != null) {
                    avatar = iUserCenter.getDefaultAvatar();
                    str = avatar;
                } else {
                    str = "";
                }
            } else {
                if (avatar.length() <= 0) {
                    avatar = null;
                }
                if (avatar != null) {
                    str = avatar;
                }
            }
            ImageViewExtensionsKt.load(this.ivUser, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            TextView textView = this.tvUser;
            String nickname = user.getNickname();
            if (nickname != null) {
                str2 = nickname;
            } else {
                IUserCenter iUserCenter2 = this.this$0.userCenterService;
                String defaultNickName = iUserCenter2 != null ? iUserCenter2.getDefaultNickName() : null;
                if (defaultNickName != null) {
                    str2 = defaultNickName;
                }
            }
            textView.setText(str2);
            updateSelectionState(user);
            LinearLayout linearLayout = this.llUser;
            final ShareUserAvatarAdapter shareUserAvatarAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.and.share.user.ShareUserAvatarAdapter$UserViewHolder$bind$1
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
                    shareUserAvatarAdapter.selectUser(user);
                }
            });
        }

        public final void updateSelectionState(ShareUser user) {
            if (Intrinsics.areEqual(this.this$0.selectedUser, user)) {
                this.flAvatarContainer.setBackgroundResource(R$drawable.bg_user_selected);
            } else {
                this.flAvatarContainer.setBackground(null);
            }
        }
    }

    /* JADX INFO: compiled from: ShareUserAvatarAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter$ArrowViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/and/share/user/ShareUserAvatarAdapter;Landroid/view/View;)V", "ivUser", "Landroid/widget/ImageView;", "llUser", "Landroid/widget/LinearLayout;", "tvUser", "Landroid/widget/TextView;", "bind", "", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ArrowViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivUser;

        @NotNull
        public final LinearLayout llUser;
        public final /* synthetic */ ShareUserAvatarAdapter this$0;

        @NotNull
        public final TextView tvUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArrowViewHolder(@NotNull ShareUserAvatarAdapter shareUserAvatarAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = shareUserAvatarAdapter;
            View viewFindViewById = itemView.findViewById(R$id.ll_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.llUser = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivUser = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvUser = (TextView) viewFindViewById3;
        }

        public final void bind() {
            this.ivUser.setImageResource(R$drawable.ic_round_right_arrow);
            this.tvUser.setText(Resource.getString(R$string.community_more));
            LinearLayout linearLayout = this.llUser;
            final ShareUserAvatarAdapter shareUserAvatarAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.and.share.user.ShareUserAvatarAdapter$ArrowViewHolder$bind$1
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
                    Function0 function0 = shareUserAvatarAdapter.onMoreClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position < this.data.size() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_users, parent, false);
        if (viewType == 0) {
            Intrinsics.checkNotNull(viewInflate);
            return new UserViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            Intrinsics.checkNotNull(viewInflate);
            return new ArrowViewHolder(this, viewInflate);
        }
        Intrinsics.checkNotNull(viewInflate);
        return new UserViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof UserViewHolder) {
            ((UserViewHolder) holder).bind(this.data.get(position));
        } else if (holder instanceof ArrowViewHolder) {
            ((ArrowViewHolder) holder).bind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.data.isEmpty()) {
            return this.data.size() + 1;
        }
        return 0;
    }

    public final void selectUser(ShareUser user) {
        int iIndexOf;
        if (Intrinsics.areEqual(this.selectedUser, user)) {
            return;
        }
        ShareUser shareUser = this.selectedUser;
        this.selectedUser = user;
        if (shareUser != null && (iIndexOf = this.data.indexOf(shareUser)) >= 0) {
            notifyItemChanged(iIndexOf);
        }
        int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends ShareUser>) ((List<? extends Object>) this.data), this.selectedUser);
        if (iIndexOf2 >= 0) {
            notifyItemChanged(iIndexOf2);
        }
        Function1<? super ShareUser, Unit> function1 = this.onSelectionChangedListener;
        if (function1 != null) {
            function1.invoke(this.selectedUser);
        }
    }

    @Nullable
    public final ShareUser getSelectedUser() {
        return this.selectedUser;
    }

    public final void setData(@NotNull List<ShareUser> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        this.data.clear();
        this.data.addAll(users);
        this.selectedUser = null;
        notifyDataSetChanged();
    }

    public final void setOnMoreClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMoreClickListener = listener;
    }

    public final void setOnSelectionChangedListener(@NotNull Function1<? super ShareUser, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSelectionChangedListener = listener;
    }
}
