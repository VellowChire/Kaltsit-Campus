package com.tmall.campus.community.message;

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
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.message.CommunityMessageAdapter;
import com.tmall.campus.community.message.bean.CommentWrapperInfo;
import com.tmall.campus.community.message.bean.InteractiveListInfo;
import com.tmall.campus.community.message.bean.ReceiveCommentInfo;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityMessageAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002-.B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J&\u0010\u001f\u001a\u00020\n2\n\u0010 \u001a\u00060\u0003R\u00020\u00002\u0006\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010#\u001a\u00060\u0003R\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tH\u0014J\u0016\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR4\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/community/message/CommunityMessageAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "Lcom/tmall/campus/community/message/CommunityMessageAdapter$InteractiveViewHolder;", "type", "", "(Ljava/lang/String;)V", "onFollowClickListener", "Lkotlin/Function2;", "", "", "getOnFollowClickListener", "()Lkotlin/jvm/functions/Function2;", "setOnFollowClickListener", "(Lkotlin/jvm/functions/Function2;)V", "onPraiseClickListener", "Lkotlin/Function3;", "Landroid/widget/TextView;", "getOnPraiseClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnPraiseClickListener", "(Lkotlin/jvm/functions/Function3;)V", "onReplyClickListener", "getOnReplyClickListener", "setOnReplyClickListener", "userAvatarClickListener", "Lcom/tmall/campus/community/message/CommunityMessageAdapter$OnUserAvatarClickListener;", "getUserAvatarClickListener", "()Lcom/tmall/campus/community/message/CommunityMessageAdapter$OnUserAvatarClickListener;", "setUserAvatarClickListener", "(Lcom/tmall/campus/community/message/CommunityMessageAdapter$OnUserAvatarClickListener;)V", "onBindViewHolder", "holder", "position", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "updateCommentPraiseStatus", "commentId", "isPraise", "", "InteractiveViewHolder", "OnUserAvatarClickListener", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityMessageAdapter extends BaseQuickAdapter<InteractiveListInfo, InteractiveViewHolder> {

    @Nullable
    public Function2<? super Integer, ? super InteractiveListInfo, Unit> onFollowClickListener;

    @Nullable
    public Function3<? super TextView, ? super Integer, ? super InteractiveListInfo, Unit> onPraiseClickListener;

    @Nullable
    public Function2<? super Integer, ? super InteractiveListInfo, Unit> onReplyClickListener;

    @NotNull
    public final String type;

    @Nullable
    public OnUserAvatarClickListener userAvatarClickListener;

    /* JADX INFO: compiled from: CommunityMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/community/message/CommunityMessageAdapter$OnUserAvatarClickListener;", "", "onAvatarClick", "", "item", "Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnUserAvatarClickListener {
        void onAvatarClick(@NotNull InteractiveListInfo item, int position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommunityMessageAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityMessageAdapter(@NotNull String type) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public /* synthetic */ CommunityMessageAdapter(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "xypraise" : str);
    }

    @Nullable
    public final OnUserAvatarClickListener getUserAvatarClickListener() {
        return this.userAvatarClickListener;
    }

    public final void setUserAvatarClickListener(@Nullable OnUserAvatarClickListener onUserAvatarClickListener) {
        this.userAvatarClickListener = onUserAvatarClickListener;
    }

    @Nullable
    public final Function2<Integer, InteractiveListInfo, Unit> getOnReplyClickListener() {
        return this.onReplyClickListener;
    }

    public final void setOnReplyClickListener(@Nullable Function2<? super Integer, ? super InteractiveListInfo, Unit> function2) {
        this.onReplyClickListener = function2;
    }

    @Nullable
    public final Function3<TextView, Integer, InteractiveListInfo, Unit> getOnPraiseClickListener() {
        return this.onPraiseClickListener;
    }

    public final void setOnPraiseClickListener(@Nullable Function3<? super TextView, ? super Integer, ? super InteractiveListInfo, Unit> function3) {
        this.onPraiseClickListener = function3;
    }

    @Nullable
    public final Function2<Integer, InteractiveListInfo, Unit> getOnFollowClickListener() {
        return this.onFollowClickListener;
    }

    public final void setOnFollowClickListener(@Nullable Function2<? super Integer, ? super InteractiveListInfo, Unit> function2) {
        this.onFollowClickListener = function2;
    }

    /* JADX INFO: compiled from: CommunityMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0013\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0018\u0010\bR\u001b\u0010\u001a\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001b\u0010\bR\u001b\u0010\u001d\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001e\u0010\u000eR\u001b\u0010 \u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b!\u0010\bR\u001b\u0010#\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b$\u0010\u0015R\u001b\u0010&\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b'\u0010\bR\u001b\u0010)\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b*\u0010\bR\u001b\u0010,\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b-\u0010\u000eR\u001b\u0010/\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b0\u0010\bR\u001b\u00102\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\n\u001a\u0004\b3\u0010\bR\u001b\u00105\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\n\u001a\u0004\b6\u0010\b¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/community/message/CommunityMessageAdapter$InteractiveViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/message/CommunityMessageAdapter;Landroid/view/View;)V", "actionTextTv", "Landroid/widget/TextView;", "getActionTextTv", "()Landroid/widget/TextView;", "actionTextTv$delegate", "Lkotlin/Lazy;", "avatarIv", "Landroid/widget/ImageView;", "getAvatarIv", "()Landroid/widget/ImageView;", "avatarIv$delegate", "campusTv", "getCampusTv", "campusTv$delegate", "llContainer", "getLlContainer", "()Landroid/view/View;", "llContainer$delegate", "nicknameTv", "getNicknameTv", "nicknameTv$delegate", "postContentTv", "getPostContentTv", "postContentTv$delegate", "postImageIv", "getPostImageIv", "postImageIv$delegate", "praiseTv", "getPraiseTv", "praiseTv$delegate", "refContainer", "getRefContainer", "refContainer$delegate", "refTextTv", "getRefTextTv", "refTextTv$delegate", "replyTv", "getReplyTv", "replyTv$delegate", "sexIv", "getSexIv", "sexIv$delegate", "timeTv", "getTimeTv", "timeTv$delegate", "tvAiTag", "getTvAiTag", "tvAiTag$delegate", "tvFollow", "getTvFollow", "tvFollow$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCommunityMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityMessageAdapter.kt\ncom/tmall/campus/community/message/CommunityMessageAdapter$InteractiveViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
    public class InteractiveViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: actionTextTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy actionTextTv;

        /* JADX INFO: renamed from: avatarIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy avatarIv;

        /* JADX INFO: renamed from: campusTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy campusTv;

        /* JADX INFO: renamed from: llContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy llContainer;

        /* JADX INFO: renamed from: nicknameTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy nicknameTv;

        /* JADX INFO: renamed from: postContentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy postContentTv;

        /* JADX INFO: renamed from: postImageIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy postImageIv;

        /* JADX INFO: renamed from: praiseTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy praiseTv;

        /* JADX INFO: renamed from: refContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy refContainer;

        /* JADX INFO: renamed from: refTextTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy refTextTv;

        /* JADX INFO: renamed from: replyTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy replyTv;

        /* JADX INFO: renamed from: sexIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sexIv;
        public final /* synthetic */ CommunityMessageAdapter this$0;

        /* JADX INFO: renamed from: timeTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy timeTv;

        /* JADX INFO: renamed from: tvAiTag$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvAiTag;

        /* JADX INFO: renamed from: tvFollow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvFollow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractiveViewHolder(@NotNull CommunityMessageAdapter communityMessageAdapter, final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = communityMessageAdapter;
            this.timeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$timeTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.time_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.avatarIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$avatarIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.avatar_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.nicknameTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$nicknameTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.nick_name_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.sexIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$sexIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.sex_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.campusTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$campusTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.campus_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.postImageIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$postImageIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.origin_post_image);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.postContentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$postContentTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.origin_post_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.refTextTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$refTextTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.reference_text_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.refContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$refContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.reference_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.actionTextTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$actionTextTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.action_text_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.replyTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$replyTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.reply_btn);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.praiseTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$praiseTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.praise_btn);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvFollow = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$tvFollow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_follow);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvAiTag = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$tvAiTag$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_ai_tag);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.llContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$llContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.origin_post_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
        }

        private final TextView getTimeTv() {
            return (TextView) this.timeTv.getValue();
        }

        private final ImageView getAvatarIv() {
            return (ImageView) this.avatarIv.getValue();
        }

        public final TextView getNicknameTv() {
            return (TextView) this.nicknameTv.getValue();
        }

        public final ImageView getSexIv() {
            return (ImageView) this.sexIv.getValue();
        }

        private final TextView getCampusTv() {
            return (TextView) this.campusTv.getValue();
        }

        public final ImageView getPostImageIv() {
            return (ImageView) this.postImageIv.getValue();
        }

        public final TextView getPostContentTv() {
            return (TextView) this.postContentTv.getValue();
        }

        public final TextView getRefTextTv() {
            return (TextView) this.refTextTv.getValue();
        }

        public final View getRefContainer() {
            return (View) this.refContainer.getValue();
        }

        public final TextView getActionTextTv() {
            return (TextView) this.actionTextTv.getValue();
        }

        public final TextView getReplyTv() {
            return (TextView) this.replyTv.getValue();
        }

        public final TextView getPraiseTv() {
            return (TextView) this.praiseTv.getValue();
        }

        private final TextView getTvFollow() {
            return (TextView) this.tvFollow.getValue();
        }

        public final TextView getTvAiTag() {
            return (TextView) this.tvAiTag.getValue();
        }

        public final View getLlContainer() {
            return (View) this.llContainer.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void refresh(@NotNull final InteractiveListInfo itemInfo, final int position) {
            PostInfo post;
            String highLightText;
            ReceiveCommentInfo receiveComment;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            String avatar = itemInfo.getAvatar();
            if (avatar == null) {
                avatar = UserCenter.INSTANCE.getDefaultAvatar();
            } else {
                if (avatar.length() <= 0) {
                    avatar = null;
                }
                if (avatar == null) {
                }
            }
            ImageViewExtensionsKt.load(getAvatarIv(), avatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            ImageView avatarIv = getAvatarIv();
            final CommunityMessageAdapter communityMessageAdapter = this.this$0;
            avatarIv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommunityMessageAdapter.InteractiveViewHolder.refresh$lambda$1(communityMessageAdapter, itemInfo, position, view);
                }
            });
            String timeStr = itemInfo.getTimeStr();
            if (timeStr != null && timeStr.length() != 0) {
                ViewExtensionsKt.visible(getTimeTv());
                getTimeTv().setText(itemInfo.getTimeStr());
            } else {
                ViewExtensionsKt.gone(getTimeTv());
            }
            Integer sex = itemInfo.getSex();
            if (sex != null && sex.intValue() == 0) {
                ViewExtensionsKt.visible(getSexIv());
                ImageViewExtensionsKt.load(getSexIv(), R$drawable.ic_female, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else if (sex != null && sex.intValue() == 1) {
                ViewExtensionsKt.visible(getSexIv());
                ImageViewExtensionsKt.load(getSexIv(), R$drawable.ic_male, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                ViewExtensionsKt.gone(getSexIv());
            }
            getNicknameTv().setText(itemInfo.getNickname());
            if (itemInfo.getByAI()) {
                ViewExtensionsKt.visible(getTvAiTag());
            } else {
                ViewExtensionsKt.gone(getTvAiTag());
            }
            if (Intrinsics.areEqual(itemInfo.getAuthStatus(), AuthStatus.AUTHENTICATED.getValue())) {
                ViewExtensionsKt.visible(getCampusTv());
            } else {
                ViewExtensionsKt.gone(getCampusTv());
            }
            getCampusTv().setText(itemInfo.getCampus());
            if (itemInfo.isDelete()) {
                ViewExtensionsKt.visible(getPostImageIv());
                getPostImageIv().setImageResource(com.tmall.campus.community.R$drawable.ic_post_delete);
                ViewExtensionsKt.gone(getPostContentTv());
            } else {
                String postImage = itemInfo.getPostImage();
                if (postImage == null || postImage.length() == 0) {
                    ViewExtensionsKt.gone(getPostImageIv());
                    ViewExtensionsKt.visible(getPostContentTv());
                    String postContent = itemInfo.getPostContent();
                    if (postContent == null || postContent.length() == 0) {
                        CommentWrapperInfo originComment = itemInfo.getOriginComment();
                        if (originComment != null && (post = originComment.getPost()) != null && Intrinsics.areEqual(post.isVoicePost(), Boolean.TRUE)) {
                            getPostContentTv().setText(R$string.voice_post);
                        } else {
                            getPostContentTv().setText("");
                        }
                    } else {
                        ExpressionManagerKt.setExpressionText(getPostContentTv(), itemInfo.getPostContent());
                    }
                } else {
                    ViewExtensionsKt.visible(getPostImageIv());
                    ImageViewExtensionsKt.load(getPostImageIv(), itemInfo.getPostImage(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    ViewExtensionsKt.gone(getPostContentTv());
                }
            }
            String referencePostContent = itemInfo.getReferencePostContent();
            if (referencePostContent == null || referencePostContent.length() == 0) {
                ViewExtensionsKt.gone(getRefContainer());
            } else {
                ViewExtensionsKt.visible(getRefContainer());
                ExpressionManagerKt.setExpressionText(getRefTextTv(), itemInfo.getReferencePostContent());
            }
            String actionText = itemInfo.getActionText();
            if (actionText == null || (highLightText = itemInfo.getHighLightText()) == null) {
                return;
            }
            if (Intrinsics.areEqual(itemInfo.getActionText(), itemInfo.getHighLightText())) {
                CommentWrapperInfo originComment2 = itemInfo.getOriginComment();
                actionText = actionText + (Intrinsics.areEqual((originComment2 == null || (receiveComment = originComment2.getReceiveComment()) == null) ? null : receiveComment.getMediaType(), CommunitySourceType.AUD.getType()) ? Resource.getString(R$string.voice_comment) : "");
            }
            String string = Resource.getString(R$string.post_comment_highlight_color);
            ExpressionManagerKt.setExpressionText(getActionTextTv(), actionText);
            TextView actionTextTv = getActionTextTv();
            CharSequence text = getActionTextTv().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            TextViewExtensionsKt.setHighlight(actionTextTv, text, highLightText, string);
            CommentWrapperInfo originComment3 = itemInfo.getOriginComment();
            boolean zAreEqual = Intrinsics.areEqual(originComment3 != null ? originComment3.getItemType() : null, "AT_POST");
            if (!itemInfo.isDelete() && !itemInfo.isCommentDelete() && itemInfo.getOriginComment() != null && !zAreEqual) {
                TextView replyTv = getReplyTv();
                final CommunityMessageAdapter communityMessageAdapter2 = this.this$0;
                replyTv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CommunityMessageAdapter.InteractiveViewHolder.refresh$lambda$2(communityMessageAdapter2, position, itemInfo, view);
                    }
                });
                TextView praiseTv = getPraiseTv();
                final CommunityMessageAdapter communityMessageAdapter3 = this.this$0;
                praiseTv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CommunityMessageAdapter.InteractiveViewHolder.refresh$lambda$3(communityMessageAdapter3, this, position, itemInfo, view);
                    }
                });
                ViewExtensionsKt.visible(getReplyTv());
                ViewExtensionsKt.visible(getPraiseTv());
            } else {
                ViewExtensionsKt.gone(getReplyTv());
                ViewExtensionsKt.gone(getPraiseTv());
            }
            if (Intrinsics.areEqual(itemInfo.isPraise(), Boolean.TRUE)) {
                TextView praiseTv2 = getPraiseTv();
                Resource resource = Resource.INSTANCE;
                praiseTv2.setTextColor(resource.getColor(R$color.comment_praised));
                getPraiseTv().setCompoundDrawablesWithIntrinsicBounds(resource.getDrawable(R$drawable.ic_liked), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                TextView praiseTv3 = getPraiseTv();
                Resource resource2 = Resource.INSTANCE;
                praiseTv3.setTextColor(resource2.getColor(R$color.comment_no_praise));
                getPraiseTv().setCompoundDrawablesWithIntrinsicBounds(resource2.getDrawable(com.tmall.campus.community.R$drawable.ic_comment_like), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (Intrinsics.areEqual(this.this$0.type, "xyfollow")) {
                ViewExtensionsKt.gone(getLlContainer());
                String followedStatus = itemInfo.getFollowedStatus();
                if (Intrinsics.areEqual(followedStatus, FollowStatus.FOLLOWED.getStatus())) {
                    getTvFollow().setText(Resource.getString(R$string.followed));
                    getTvFollow().setBackgroundResource(com.tmall.campus.community.R$drawable.bg_message_action_btn);
                    getTvFollow().setTextColor(Resource.INSTANCE.getColor(C15747R.color.ps_color_66));
                } else if (Intrinsics.areEqual(followedStatus, FollowStatus.FANS_FOLLOWED.getStatus())) {
                    getTvFollow().setText(Resource.getString(R$string.follow_back));
                    getTvFollow().setBackgroundResource(R$drawable.bg_btn_post_selected);
                    getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
                } else if (Intrinsics.areEqual(followedStatus, FollowStatus.ALL_FOLLOWED.getStatus())) {
                    getTvFollow().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.post_chat));
                    getTvFollow().setBackgroundResource(com.tmall.campus.community.R$drawable.bg_guide_btn);
                    getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.ct_official_tag));
                } else if (Intrinsics.areEqual(followedStatus, FollowStatus.UNFOLLOW.getStatus())) {
                    getTvFollow().setText(Resource.getString(R$string.follow));
                    getTvFollow().setBackgroundResource(R$drawable.bg_btn_post_selected);
                    getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
                } else {
                    getTvFollow().setText(Resource.getString(R$string.follow));
                    getTvFollow().setBackgroundResource(R$drawable.bg_btn_post_selected);
                    getTvFollow().setTextColor(Resource.INSTANCE.getColor(R$color.white));
                }
                ViewExtensionsKt.visible(getTvFollow());
                TextView tvFollow = getTvFollow();
                final CommunityMessageAdapter communityMessageAdapter4 = this.this$0;
                tvFollow.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.message.CommunityMessageAdapter$InteractiveViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CommunityMessageAdapter.InteractiveViewHolder.refresh$lambda$4(communityMessageAdapter4, position, itemInfo, view);
                    }
                });
                return;
            }
            ViewExtensionsKt.visible(getLlContainer());
            ViewExtensionsKt.gone(getTvFollow());
        }

        public static final void refresh$lambda$1(CommunityMessageAdapter this$0, InteractiveListInfo itemInfo, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            OnUserAvatarClickListener userAvatarClickListener = this$0.getUserAvatarClickListener();
            if (userAvatarClickListener != null) {
                userAvatarClickListener.onAvatarClick(itemInfo, i);
            }
        }

        public static final void refresh$lambda$2(CommunityMessageAdapter this$0, int i, InteractiveListInfo itemInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            Function2<Integer, InteractiveListInfo, Unit> onReplyClickListener = this$0.getOnReplyClickListener();
            if (onReplyClickListener != null) {
                onReplyClickListener.mo86887invoke(Integer.valueOf(i), itemInfo);
            }
        }

        public static final void refresh$lambda$3(CommunityMessageAdapter this$0, InteractiveViewHolder this$1, int i, InteractiveListInfo itemInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            Function3<TextView, Integer, InteractiveListInfo, Unit> onPraiseClickListener = this$0.getOnPraiseClickListener();
            if (onPraiseClickListener != null) {
                onPraiseClickListener.invoke(this$1.getPraiseTv(), Integer.valueOf(i), itemInfo);
            }
        }

        public static final void refresh$lambda$4(CommunityMessageAdapter this$0, int i, InteractiveListInfo itemInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            Function2<Integer, InteractiveListInfo, Unit> onFollowClickListener = this$0.getOnFollowClickListener();
            if (onFollowClickListener != null) {
                onFollowClickListener.mo86887invoke(Integer.valueOf(i), itemInfo);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public InteractiveViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_community_interactive, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new InteractiveViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull InteractiveViewHolder holder, int position, @Nullable InteractiveListInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InteractiveListInfo item2 = getItem(position);
        if (item2 == null) {
            return;
        }
        holder.refresh(item2, position);
    }

    public final void updateCommentPraiseStatus(@NotNull String commentId, boolean isPraise) {
        ReceiveCommentInfo receiveComment;
        ReceiveCommentInfo receiveComment2;
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        int size = getItems().size();
        int i = 0;
        while (true) {
            receiveComment = null;
            id = null;
            String id = null;
            if (i >= size) {
                i = -1;
                break;
            }
            InteractiveListInfo item = getItem(i);
            if (item != null) {
                CommentWrapperInfo originComment = item.getOriginComment();
                if (originComment != null && (receiveComment2 = originComment.getReceiveComment()) != null) {
                    id = receiveComment2.getId();
                }
                if (Intrinsics.areEqual(id, commentId)) {
                    receiveComment = item.getOriginComment().getReceiveComment();
                    break;
                }
            }
            i++;
        }
        if (i < 0 || receiveComment == null || Intrinsics.areEqual(receiveComment.isPraise(), Boolean.valueOf(isPraise))) {
            return;
        }
        receiveComment.setPraise(Boolean.valueOf(isPraise));
        InteractiveListInfo item2 = getItem(i);
        if (item2 != null) {
            item2.setPraise(Boolean.valueOf(isPraise));
        }
        notifyItemChanged(i);
    }
}
