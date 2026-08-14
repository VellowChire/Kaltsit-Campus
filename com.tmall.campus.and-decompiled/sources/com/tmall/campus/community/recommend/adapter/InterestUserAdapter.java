package com.tmall.campus.community.recommend.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InterestUserAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/recommend/adapter/InterestUserAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "Lcom/tmall/campus/community/recommend/adapter/InterestUserAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInterestUserAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestUserAdapter.kt\ncom/tmall/campus/community/recommend/adapter/InterestUserAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
public final class InterestUserAdapter extends BaseQuickAdapter<PostUserInfo, ViewHolder> {
    public InterestUserAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_interest_user, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable PostUserInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item);
        }
    }

    /* JADX INFO: compiled from: InterestUserAdapter.kt */
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0017R\u001b\u0010!\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0017R\u001b\u0010$\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000fR\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0006¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/community/recommend/adapter/InterestUserAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "postUserInfo", "", "bind", "(Lcom/tmall/campus/ui/bean/PostUserInfo;)V", "", "followStatus", "updateFollowStatus", "(Ljava/lang/String;)V", "Landroid/widget/ImageView;", "ivAvatar$delegate", "Lkotlin/Lazy;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivAvatar", "ivGender$delegate", "getIvGender", "ivGender", "Landroid/widget/TextView;", "tvUserTag$delegate", "getTvUserTag", "()Landroid/widget/TextView;", "tvUserTag", "tvName$delegate", "getTvName", "tvName", "tvCampus$delegate", "getTvCampus", "tvCampus", "tvFollow$delegate", "getTvFollow", "tvFollow", "ivFollow$delegate", "getIvFollow", "ivFollow", "Landroid/widget/LinearLayout;", "llFollow$delegate", "getLlFollow", "()Landroid/widget/LinearLayout;", "llFollow", "data", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "getData", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "setData", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nInterestUserAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestUserAdapter.kt\ncom/tmall/campus/community/recommend/adapter/InterestUserAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        @Nullable
        public PostUserInfo data;

        /* JADX INFO: renamed from: ivAvatar$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivAvatar;

        /* JADX INFO: renamed from: ivFollow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivFollow;

        /* JADX INFO: renamed from: ivGender$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivGender;

        /* JADX INFO: renamed from: llFollow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy llFollow;

        /* JADX INFO: renamed from: tvCampus$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCampus;

        /* JADX INFO: renamed from: tvFollow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvFollow;

        /* JADX INFO: renamed from: tvName$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvName;

        /* JADX INFO: renamed from: tvUserTag$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvUserTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull final View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$ivAvatar$2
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
            this.ivGender = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$ivGender$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.iv_gender);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvUserTag = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$tvUserTag$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.tv_user_tag);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$tvName$2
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
            this.tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$tvCampus$2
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
            this.tvFollow = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$tvFollow$2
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
            this.ivFollow = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$ivFollow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.iv_follow);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.llFollow = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$llFollow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final LinearLayout invoke() {
                    View viewFindViewById = view.findViewById(R$id.ll_follow);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (LinearLayout) viewFindViewById;
                }
            });
        }

        private final ImageView getIvAvatar() {
            return (ImageView) this.ivAvatar.getValue();
        }

        private final ImageView getIvGender() {
            return (ImageView) this.ivGender.getValue();
        }

        public final TextView getTvUserTag() {
            return (TextView) this.tvUserTag.getValue();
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

        public final ImageView getIvFollow() {
            return (ImageView) this.ivFollow.getValue();
        }

        public final LinearLayout getLlFollow() {
            return (LinearLayout) this.llFollow.getValue();
        }

        public final void bind(@NotNull PostUserInfo postUserInfo) {
            String tag;
            String socialAuthType;
            Intrinsics.checkNotNullParameter(postUserInfo, "postUserInfo");
            this.data = postUserInfo;
            ImageView ivAvatar = getIvAvatar();
            String avatarUrl = postUserInfo.getAvatarUrl();
            if (avatarUrl == null) {
                avatarUrl = UserCenter.INSTANCE.getDefaultAvatar();
            }
            ImageViewExtensionsKt.load(ivAvatar, avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            if (Intrinsics.areEqual(postUserInfo.getSocialAuthStatus(), AuthStatus.AUTHENTICATED.getValue()) && (socialAuthType = postUserInfo.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ViewExtensionsKt.visible(getIvGender());
                SocialAuthMarkUtil.setImageConfig$default(SocialAuthMarkUtil.INSTANCE, getIvGender(), postUserInfo.getSocialAuthType(), false, 4, null);
            } else if (!Intrinsics.areEqual(postUserInfo.getSex(), "1")) {
                if (!Intrinsics.areEqual(postUserInfo.getSex(), "0")) {
                    ViewExtensionsKt.gone(getIvGender());
                } else {
                    ImageViewExtensionsKt.load(getIvGender(), R$drawable.ic_female, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    ViewExtensionsKt.visible(getIvGender());
                }
            } else {
                ImageViewExtensionsKt.load(getIvGender(), R$drawable.ic_male, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                ViewExtensionsKt.visible(getIvGender());
            }
            try {
                TextView tvUserTag = getTvUserTag();
                PostUserInfo.RecommendTag recommendTag = postUserInfo.getRecommendTag();
                if (recommendTag == null || (tag = recommendTag.getTag()) == null) {
                    tag = "";
                }
                tvUserTag.setText(tag);
                TextView tvUserTag2 = getTvUserTag();
                PostUserInfo.RecommendTag recommendTag2 = postUserInfo.getRecommendTag();
                tvUserTag2.setTextColor(Color.parseColor(recommendTag2 != null ? recommendTag2.getColor() : null));
                RequestBuilder<Drawable> requestBuilderAsDrawable = Glide.with(getTvUserTag().getContext()).asDrawable();
                PostUserInfo.RecommendTag recommendTag3 = postUserInfo.getRecommendTag();
                requestBuilderAsDrawable.load(recommendTag3 != null ? recommendTag3.getIcon() : null).into(new CustomTarget<Drawable>() { // from class: com.tmall.campus.community.recommend.adapter.InterestUserAdapter$ViewHolder$bind$1$1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                    }

                    public void onResourceReady(@NotNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
                        resource.setBounds(0, 0, resourceUtils.dp2px(12), resourceUtils.dp2px(12));
                        this.this$0.getTvUserTag().setCompoundDrawables(resource, null, null, null);
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        this.this$0.getTvUserTag().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    }
                });
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "InterestUserAdapter", "userTag error: " + e.getMessage(), null, 4, null);
            }
            getTvName().setText(postUserInfo.getCampusNickName());
            TextViewExtensionsKt.applyVipNicknameStyle(getTvName(), postUserInfo.getVipType());
            getTvCampus().setText(postUserInfo.getCampusName());
            String followedStatus = postUserInfo.getFollowedStatus();
            if (followedStatus != null) {
                updateFollowStatus(followedStatus);
            }
        }

        public final void updateFollowStatus(String followStatus) {
            PostUserInfo postUserInfo = this.data;
            if (postUserInfo != null) {
                postUserInfo.setFollowedStatus(followStatus);
            }
            FollowStatus followStatus2 = FollowStatus.FOLLOWED;
            if (Intrinsics.areEqual(followStatus, followStatus2.getStatus())) {
                PostUserInfo postUserInfo2 = this.data;
                if (postUserInfo2 != null) {
                    postUserInfo2.setFollowedStatus(followStatus2.getStatus());
                }
                getTvFollow().setText(Resource.getString(R$string.post_attentioned));
                ViewExtensionsKt.gone(getIvFollow());
                getLlFollow().setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.community.R$drawable.bg_btn_post_unselected));
                return;
            }
            FollowStatus followStatus3 = FollowStatus.ALL_FOLLOWED;
            if (Intrinsics.areEqual(followStatus, followStatus3.getStatus())) {
                PostUserInfo postUserInfo3 = this.data;
                if (postUserInfo3 != null) {
                    postUserInfo3.setFollowedStatus(followStatus3.getStatus());
                }
                getTvFollow().setText(Resource.getString(R$string.post_attention_each_other));
                ViewExtensionsKt.gone(getIvFollow());
                getLlFollow().setBackground(Resource.INSTANCE.getDrawable(com.tmall.campus.community.R$drawable.bg_btn_post_unselected));
                return;
            }
            FollowStatus followStatus4 = FollowStatus.FANS_FOLLOWED;
            if (Intrinsics.areEqual(followStatus, followStatus4.getStatus())) {
                PostUserInfo postUserInfo4 = this.data;
                if (postUserInfo4 != null) {
                    postUserInfo4.setFollowedStatus(followStatus4.getStatus());
                }
                getTvFollow().setText(Resource.getString(R$string.post_attention_back));
                ViewExtensionsKt.gone(getIvFollow());
                getLlFollow().setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_btn_post_selected));
                return;
            }
            PostUserInfo postUserInfo5 = this.data;
            if (postUserInfo5 != null) {
                postUserInfo5.setFollowedStatus(FollowStatus.UNFOLLOW.getStatus());
            }
            getTvFollow().setText(Resource.getString(R$string.post_attention));
            getIvFollow().setImageResource(com.tmall.campus.community.R$drawable.ic_white_add);
            ViewExtensionsKt.visible(getIvFollow());
            getLlFollow().setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_btn_post_selected));
        }
    }
}
