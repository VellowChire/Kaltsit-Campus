package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.user.biz.BlackUserResourceData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BlackUserAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0015\u001a\u00020\u000f2\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0016¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/BlackUserAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/user/biz/BlackUserResourceData$BlackUserInfo;", "Lcom/tmall/campus/profile/ui/BlackUserAdapter$VH;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/profile/ui/BlackUserAdapter$VH;", "holder", "position", "item", "", "onBindViewHolder", "(Lcom/tmall/campus/profile/ui/BlackUserAdapter$VH;ILcom/tmall/campus/user/biz/BlackUserResourceData$BlackUserInfo;)V", "Lkotlin/Function2;", "", "listener", "setRemoveListener", "(Lkotlin/jvm/functions/Function2;)V", "onRemoveBlackUserListener", "Lkotlin/jvm/functions/Function2;", "getOnRemoveBlackUserListener", "()Lkotlin/jvm/functions/Function2;", "setOnRemoveBlackUserListener", "<init>", "()V", "VH", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBlackUserAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackUserAdapter.kt\ncom/tmall/campus/profile/ui/BlackUserAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class BlackUserAdapter extends BaseQuickAdapter<BlackUserResourceData.BlackUserInfo, C22633VH> {

    @Nullable
    public Function2<? super String, ? super Integer, Unit> onRemoveBlackUserListener;

    public BlackUserAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final Function2<String, Integer, Unit> getOnRemoveBlackUserListener() {
        return this.onRemoveBlackUserListener;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserAdapter$VH */
    /* JADX INFO: compiled from: BlackUserAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/BlackUserAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "clRemove", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClRemove", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "dividerLine", "getDividerLine", "()Landroid/view/View;", "ivBalckUser", "Landroid/widget/ImageView;", "getIvBalckUser", "()Landroid/widget/ImageView;", "tvNickName", "Landroid/widget/TextView;", "getTvNickName", "()Landroid/widget/TextView;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C22633VH extends RecyclerView.ViewHolder {

        @NotNull
        public final ConstraintLayout clRemove;

        @NotNull
        public final View dividerLine;

        @NotNull
        public final ImageView ivBalckUser;

        @NotNull
        public final TextView tvNickName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22633VH(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.iv_black_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivBalckUser = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_nikename);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvNickName = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.cl_remove);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.clRemove = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.divider_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.dividerLine = viewFindViewById4;
        }

        @NotNull
        public final ImageView getIvBalckUser() {
            return this.ivBalckUser;
        }

        @NotNull
        public final TextView getTvNickName() {
            return this.tvNickName;
        }

        @NotNull
        public final ConstraintLayout getClRemove() {
            return this.clRemove;
        }

        @NotNull
        public final View getDividerLine() {
            return this.dividerLine;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C22633VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_black_user, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C22633VH(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull C22633VH holder, final int position, @Nullable final BlackUserResourceData.BlackUserInfo item) {
        String campusNickName;
        String avatarUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null && (avatarUrl = item.getAvatarUrl()) != null) {
            ImageViewExtensionsKt.load(holder.getIvBalckUser(), avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        if (item != null && (campusNickName = item.getCampusNickName()) != null) {
            holder.getTvNickName().setText(campusNickName);
        }
        ViewExtensionsKt.setOnThrottleClickListener(holder.getClRemove(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.BlackUserAdapter.onBindViewHolder.3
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
                String blockHavanaId;
                Logger.INSTANCE.viewClick("Page_unblock", BlockEnum.SETTING_UNBLOCK.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), this));
                BlackUserResourceData.BlackUserInfo blackUserInfo = item;
                if (blackUserInfo == null || (blockHavanaId = blackUserInfo.getBlockHavanaId()) == null) {
                    return;
                }
                BlackUserAdapter blackUserAdapter = this;
                int i = position;
                Function2<String, Integer, Unit> onRemoveBlackUserListener = blackUserAdapter.getOnRemoveBlackUserListener();
                if (onRemoveBlackUserListener != null) {
                    onRemoveBlackUserListener.mo86887invoke(blockHavanaId, Integer.valueOf(i));
                }
            }
        });
        Logger logger = Logger.INSTANCE;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        logger.bindExposureTag(itemView, BlockEnum.SETTING_UNBLOCK.getBlock(), "tmindex" + position, BeanUtils.INSTANCE.beanToMap(this));
        if (position == getItemCount() - 1) {
            ViewExtensionsKt.gone(holder.getDividerLine());
        } else {
            ViewExtensionsKt.visible(holder.getDividerLine());
        }
    }

    public final void setRemoveListener(@Nullable Function2<? super String, ? super Integer, Unit> listener) {
        this.onRemoveBlackUserListener = listener;
    }
}
