package com.tmall.campus.community.post.p1489ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.p1499ui.widget.community.MentionRenderHelper;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.campus.utils.textview.LinkTouchMovementMethod;
import com.tmall.campus.utils.textview.SpannableTextView;
import com.tmall.common.community.CommentAudioView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010T\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\"\u0010V\u001a\u00020U2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010W\u001a\u00020\u0018J\u0012\u0010X\u001a\u00020U2\b\u0010Y\u001a\u0004\u0018\u000101H\u0002J\u0010\u0010Z\u001a\u00020U2\u0006\u0010[\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020U2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010^\u001a\u00020UH\u0002J\u0010\u0010_\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001c\u0010`\u001a\u00020U2\b\u0010a\u001a\u0004\u0018\u0001012\b\u0010Y\u001a\u0004\u0018\u000101H\u0002J \u0010b\u001a\u00020U2\u0006\u0010a\u001a\u0002012\u0006\u0010Y\u001a\u0002012\u0006\u0010W\u001a\u00020\u0018H\u0002J\u0010\u0010c\u001a\u00020U2\u0006\u0010d\u001a\u00020eH\u0002J\b\u0010f\u001a\u00020UH\u0002R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\n \u0013*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR#\u0010\u001e\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b\u001f\u0010\u0015R\u000e\u0010!\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R#\u0010\"\u001a\n \u0013*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0010\u001a\u0004\b$\u0010%R#\u0010'\u001a\n \u0013*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0010\u001a\u0004\b(\u0010%R#\u0010*\u001a\n \u0013*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b+\u0010%R#\u0010-\u001a\n \u0013*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b.\u0010%R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R#\u00103\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0010\u001a\u0004\b5\u00106R#\u00108\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0010\u001a\u0004\b9\u00106R#\u0010;\u001a\n \u0013*\u0004\u0018\u00010<0<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u0010\u001a\u0004\b=\u0010>R#\u0010@\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u0010\u001a\u0004\bA\u00106R#\u0010C\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u0010\u001a\u0004\bD\u00106R#\u0010F\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u0010\u001a\u0004\bG\u00106R#\u0010I\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u0010\u001a\u0004\bJ\u00106R#\u0010L\u001a\n \u0013*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\u0010\u001a\u0004\bM\u00106R\u001b\u0010O\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\u0010\u001a\u0004\bQ\u0010R¨\u0006g"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentItemView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activity", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "activity$delegate", "Lkotlin/Lazy;", "clFlower", "Landroid/view/View;", "kotlin.jvm.PlatformType", "getClFlower", "()Landroid/view/View;", "clFlower$delegate", "comment", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "commentAudioView", "Lcom/tmall/common/community/CommentAudioView;", "getCommentAudioView", "()Lcom/tmall/common/community/CommentAudioView;", "commentAudioView$delegate", "commentLikeView", "getCommentLikeView", "commentLikeView$delegate", "itemView", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivAvatar$delegate", "ivLike", "getIvLike", "ivLike$delegate", "ivOfficialAuth", "getIvOfficialAuth", "ivOfficialAuth$delegate", "ivSex", "getIvSex", "ivSex$delegate", "postId", "", "postUserId", "tvAiTag", "Landroid/widget/TextView;", "getTvAiTag", "()Landroid/widget/TextView;", "tvAiTag$delegate", "tvCampus", "getTvCampus", "tvCampus$delegate", "tvComment", "Lcom/tmall/campus/utils/textview/SpannableTextView;", "getTvComment", "()Lcom/tmall/campus/utils/textview/SpannableTextView;", "tvComment$delegate", "tvFlower", "getTvFlower", "tvFlower$delegate", "tvIdentity", "getTvIdentity", "tvIdentity$delegate", "tvLikeNum", "getTvLikeNum", "tvLikeNum$delegate", "tvNickName", "getTvNickName", "tvNickName$delegate", "tvTime", "getTvTime", "tvTime$delegate", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "bindAudioData", "", "bindData", "item", "deleteComment", "commentId", "doDelete", "id", "", "initView", "onPraise", "onReply", "reportComment", "userId", "sendFlower", "updateLikeNum", "like", "", "updateLikeStatus", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentItemView.kt\ncom/tmall/campus/community/post/ui/CommentItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,390:1\n1#2:391\n1549#3:392\n1620#3,3:393\n*S KotlinDebug\n*F\n+ 1 CommentItemView.kt\ncom/tmall/campus/community/post/ui/CommentItemView\n*L\n152#1:392\n152#1:393,3\n*E\n"})
public final class CommentItemView extends FrameLayout {

    /* JADX INFO: renamed from: activity$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy activity;

    /* JADX INFO: renamed from: clFlower$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clFlower;

    @Nullable
    public PostInfo.Comment comment;

    /* JADX INFO: renamed from: commentAudioView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commentAudioView;

    /* JADX INFO: renamed from: commentLikeView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commentLikeView;
    public View itemView;

    /* JADX INFO: renamed from: ivAvatar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivAvatar;

    /* JADX INFO: renamed from: ivLike$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivLike;

    /* JADX INFO: renamed from: ivOfficialAuth$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivOfficialAuth;

    /* JADX INFO: renamed from: ivSex$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivSex;

    @Nullable
    public String postId;

    @Nullable
    public String postUserId;

    /* JADX INFO: renamed from: tvAiTag$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvAiTag;

    /* JADX INFO: renamed from: tvCampus$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvCampus;

    /* JADX INFO: renamed from: tvComment$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvComment;

    /* JADX INFO: renamed from: tvFlower$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvFlower;

    /* JADX INFO: renamed from: tvIdentity$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvIdentity;

    /* JADX INFO: renamed from: tvLikeNum$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvLikeNum;

    /* JADX INFO: renamed from: tvNickName$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvNickName;

    /* JADX INFO: renamed from: tvTime$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTime;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    private final ImageView getIvAvatar() {
        return (ImageView) this.ivAvatar.getValue();
    }

    private final TextView getTvNickName() {
        return (TextView) this.tvNickName.getValue();
    }

    private final ImageView getIvSex() {
        return (ImageView) this.ivSex.getValue();
    }

    private final TextView getTvCampus() {
        return (TextView) this.tvCampus.getValue();
    }

    private final TextView getTvIdentity() {
        return (TextView) this.tvIdentity.getValue();
    }

    private final SpannableTextView getTvComment() {
        return (SpannableTextView) this.tvComment.getValue();
    }

    private final TextView getTvTime() {
        return (TextView) this.tvTime.getValue();
    }

    private final ImageView getIvOfficialAuth() {
        return (ImageView) this.ivOfficialAuth.getValue();
    }

    private final TextView getTvAiTag() {
        return (TextView) this.tvAiTag.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getClFlower() {
        return (View) this.clFlower.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTvFlower() {
        return (TextView) this.tvFlower.getValue();
    }

    private final CommentAudioView getCommentAudioView() {
        return (CommentAudioView) this.commentAudioView.getValue();
    }

    private final TextView getTvLikeNum() {
        return (TextView) this.tvLikeNum.getValue();
    }

    private final ImageView getIvLike() {
        return (ImageView) this.ivLike.getValue();
    }

    private final View getCommentLikeView() {
        return (View) this.commentLikeView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.activity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivAvatar$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_avatar);
            }
        });
        this.tvNickName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvNickName$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_nick_name);
            }
        });
        this.ivSex = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivSex$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_sex);
            }
        });
        this.tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvCampus$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_campus);
            }
        });
        this.tvIdentity = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvIdentity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_identity);
            }
        });
        this.tvComment = LazyKt__LazyJVMKt.lazy(new Function0<SpannableTextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvComment$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SpannableTextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (SpannableTextView) view.findViewById(R$id.tv_comment);
            }
        });
        this.tvTime = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvTime$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_time);
            }
        });
        this.ivOfficialAuth = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivOfficialAuth$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_official_auth);
            }
        });
        this.tvAiTag = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvAiTag$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_ai_tag);
            }
        });
        this.clFlower = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$clFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.cl_flower);
            }
        });
        this.tvFlower = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_flower);
            }
        });
        this.commentAudioView = LazyKt__LazyJVMKt.lazy(new Function0<CommentAudioView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentAudioView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CommentAudioView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (CommentAudioView) view.findViewById(R$id.comment_audio_view);
            }
        });
        this.tvLikeNum = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvLikeNum$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_like_num);
            }
        });
        this.ivLike = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivLike$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_comment_like);
            }
        });
        this.commentLikeView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentLikeView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.comment_like_ll);
            }
        });
        this.activity = LazyKt__LazyJVMKt.lazy(new Function0<FragmentActivity>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$activity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FragmentActivity invoke() {
                Activity hostActivity = ViewExtensionsKt.getHostActivity(this.this$0);
                Intrinsics.checkNotNull(hostActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return (FragmentActivity) hostActivity;
            }
        });
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PostViewModel invoke() {
                return (PostViewModel) new ViewModelProvider(this.this$0.getActivity()).get(PostViewModel.class);
            }
        });
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivAvatar$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_avatar);
            }
        });
        this.tvNickName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvNickName$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_nick_name);
            }
        });
        this.ivSex = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivSex$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_sex);
            }
        });
        this.tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvCampus$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_campus);
            }
        });
        this.tvIdentity = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvIdentity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_identity);
            }
        });
        this.tvComment = LazyKt__LazyJVMKt.lazy(new Function0<SpannableTextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvComment$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SpannableTextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (SpannableTextView) view.findViewById(R$id.tv_comment);
            }
        });
        this.tvTime = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvTime$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_time);
            }
        });
        this.ivOfficialAuth = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivOfficialAuth$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_official_auth);
            }
        });
        this.tvAiTag = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvAiTag$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_ai_tag);
            }
        });
        this.clFlower = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$clFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.cl_flower);
            }
        });
        this.tvFlower = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_flower);
            }
        });
        this.commentAudioView = LazyKt__LazyJVMKt.lazy(new Function0<CommentAudioView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentAudioView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CommentAudioView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (CommentAudioView) view.findViewById(R$id.comment_audio_view);
            }
        });
        this.tvLikeNum = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvLikeNum$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_like_num);
            }
        });
        this.ivLike = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivLike$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_comment_like);
            }
        });
        this.commentLikeView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentLikeView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.comment_like_ll);
            }
        });
        this.activity = LazyKt__LazyJVMKt.lazy(new Function0<FragmentActivity>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$activity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FragmentActivity invoke() {
                Activity hostActivity = ViewExtensionsKt.getHostActivity(this.this$0);
                Intrinsics.checkNotNull(hostActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return (FragmentActivity) hostActivity;
            }
        });
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PostViewModel invoke() {
                return (PostViewModel) new ViewModelProvider(this.this$0.getActivity()).get(PostViewModel.class);
            }
        });
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivAvatar$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_avatar);
            }
        });
        this.tvNickName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvNickName$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_nick_name);
            }
        });
        this.ivSex = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivSex$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_sex);
            }
        });
        this.tvCampus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvCampus$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_campus);
            }
        });
        this.tvIdentity = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvIdentity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_identity);
            }
        });
        this.tvComment = LazyKt__LazyJVMKt.lazy(new Function0<SpannableTextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvComment$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SpannableTextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (SpannableTextView) view.findViewById(R$id.tv_comment);
            }
        });
        this.tvTime = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvTime$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_time);
            }
        });
        this.ivOfficialAuth = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivOfficialAuth$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_official_auth);
            }
        });
        this.tvAiTag = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvAiTag$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_ai_tag);
            }
        });
        this.clFlower = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$clFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.cl_flower);
            }
        });
        this.tvFlower = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvFlower$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_flower);
            }
        });
        this.commentAudioView = LazyKt__LazyJVMKt.lazy(new Function0<CommentAudioView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentAudioView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CommentAudioView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (CommentAudioView) view.findViewById(R$id.comment_audio_view);
            }
        });
        this.tvLikeNum = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$tvLikeNum$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (TextView) view.findViewById(R$id.tv_like_num);
            }
        });
        this.ivLike = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$ivLike$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return (ImageView) view.findViewById(R$id.iv_comment_like);
            }
        });
        this.commentLikeView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$commentLikeView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.itemView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                return view.findViewById(R$id.comment_like_ll);
            }
        });
        this.activity = LazyKt__LazyJVMKt.lazy(new Function0<FragmentActivity>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$activity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FragmentActivity invoke() {
                Activity hostActivity = ViewExtensionsKt.getHostActivity(this.this$0);
                Intrinsics.checkNotNull(hostActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return (FragmentActivity) hostActivity;
            }
        });
        this.viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PostViewModel invoke() {
                return (PostViewModel) new ViewModelProvider(this.this$0.getActivity()).get(PostViewModel.class);
            }
        });
        initView(context);
    }

    public final void initView(Context context) {
        View viewInflate = View.inflate(context, R$layout.item_comment, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.itemView = viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bindData(@Nullable final String postId, @Nullable final String postUserId, @NotNull final PostInfo.Comment item) {
        View view;
        String totalGivePoint;
        String totalGivePoint2;
        ArrayList arrayList;
        Long longOrNull;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.postId = postId;
        this.postUserId = postUserId;
        this.comment = item;
        final PostUserInfo user = item.getUser();
        if (user != null) {
            String avatarUrl = user.getAvatarUrl();
            String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? UserCenter.INSTANCE.getDefaultAvatar() : user.getAvatarUrl();
            ImageView ivAvatar = getIvAvatar();
            String strValueOf = String.valueOf(defaultAvatar);
            CenterCrop centerCrop = new CenterCrop();
            int i = R$drawable.avatar_placeholder;
            Intrinsics.checkNotNull(ivAvatar);
            ImageViewExtensionsKt.load(ivAvatar, strValueOf, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : i, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : centerCrop, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String campusNickName = user.getCampusNickName();
            if (campusNickName != null) {
                getTvNickName().setText(campusNickName);
            }
            TextView tvNickName = getTvNickName();
            Intrinsics.checkNotNullExpressionValue(tvNickName, "<get-tvNickName>(...)");
            PostUserInfo user2 = item.getUser();
            TextViewExtensionsKt.applyVipNicknameStyle(tvNickName, user2 != null ? user2.getVipType() : null);
            String sex = user.getSex();
            if (sex == null || StringsKt__StringsJVMKt.isBlank(sex)) {
                ImageView ivSex = getIvSex();
                Intrinsics.checkNotNullExpressionValue(ivSex, "<get-ivSex>(...)");
                ViewExtensionsKt.gone(ivSex);
            } else {
                String sex2 = user.getSex();
                if (sex2 != null) {
                    if (Intrinsics.areEqual(sex2, "0")) {
                        ImageView ivSex2 = getIvSex();
                        Intrinsics.checkNotNullExpressionValue(ivSex2, "<get-ivSex>(...)");
                        ViewExtensionsKt.visible(ivSex2);
                        getIvSex().setImageResource(R$drawable.ic_gender_woman);
                    } else if (Intrinsics.areEqual(sex2, "1")) {
                        ImageView ivSex3 = getIvSex();
                        Intrinsics.checkNotNullExpressionValue(ivSex3, "<get-ivSex>(...)");
                        ViewExtensionsKt.visible(ivSex3);
                        getIvSex().setImageResource(R$drawable.ic_gender_man);
                    } else {
                        ImageView ivSex4 = getIvSex();
                        Intrinsics.checkNotNullExpressionValue(ivSex4, "<get-ivSex>(...)");
                        ViewExtensionsKt.gone(ivSex4);
                    }
                }
            }
            if (Intrinsics.areEqual(user.getId(), postUserId)) {
                TextView tvIdentity = getTvIdentity();
                Intrinsics.checkNotNullExpressionValue(tvIdentity, "<get-tvIdentity>(...)");
                ViewExtensionsKt.visible(tvIdentity);
            } else {
                TextView tvIdentity2 = getTvIdentity();
                Intrinsics.checkNotNullExpressionValue(tvIdentity2, "<get-tvIdentity>(...)");
                ViewExtensionsKt.gone(tvIdentity2);
            }
            String content = item.getContent();
            if (content != null) {
                PostUserInfo refUser = item.getRefUser();
                String campusNickName2 = refUser != null ? refUser.getCampusNickName() : null;
                if (campusNickName2 == null || campusNickName2.length() == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
                    MentionRenderHelper mentionRenderHelper = MentionRenderHelper.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    MentionRenderHelper.applyMentionSpans$default(mentionRenderHelper, context, spannableStringBuilder, item.getMentionList(), 0, 8, null);
                    SpannableTextView tvComment = getTvComment();
                    Intrinsics.checkNotNullExpressionValue(tvComment, "<get-tvComment>(...)");
                    ExpressionManagerKt.setExpressionText(tvComment, spannableStringBuilder);
                    getTvComment().setMovementMethod(new LinkTouchMovementMethod());
                } else {
                    String refId = item.getRefId();
                    if (((refId == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(refId)) == null) ? 0L : longOrNull2.longValue()) != 0) {
                        String parentId = item.getParentId();
                        if (((parentId == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(parentId)) == null) ? 0L : longOrNull.longValue()) != 0 && !Intrinsics.areEqual(item.getParentId(), item.getRefId())) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str = String.format(Resource.getString(R$string.comment_reply_tips), Arrays.copyOf(new Object[]{campusNickName2, content}, 2));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            SpannableTextView tvComment2 = getTvComment();
                            Intrinsics.checkNotNullExpressionValue(tvComment2, "<get-tvComment>(...)");
                            SpannableStringBuilder highlightClick = TextViewExtensionsKt.setHighlightClick(tvComment2, (CharSequence) str, campusNickName2, "#4E67A4", false, (Function1<? super View, Unit>) new Function1<View, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$3$builder$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                                    invoke2(view2);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull View it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Request requestBuild = DRouter.build("/user/profile");
                                    PostUserInfo refUser2 = item.getRefUser();
                                    ((Request) requestBuild.putExtra("uid", refUser2 != null ? refUser2.getId() : null)).start(this.getContext());
                                }
                            });
                            String str2 = String.format(Resource.getString(R$string.comment_reply_tips), Arrays.copyOf(new Object[]{campusNickName2, ""}, 2));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            List<MentionUser> mentionList = item.getMentionList();
                            if (mentionList != null) {
                                List<MentionUser> list = mentionList;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                for (MentionUser mentionUser : list) {
                                    arrayList2.add(new MentionUser(mentionUser.getHavanaId(), mentionUser.getStartIndex() + str2.length(), mentionUser.getLength()));
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                            MentionRenderHelper mentionRenderHelper2 = MentionRenderHelper.INSTANCE;
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            MentionRenderHelper.applyMentionSpans$default(mentionRenderHelper2, context2, highlightClick, arrayList, 0, 8, null);
                            SpannableTextView tvComment3 = getTvComment();
                            Intrinsics.checkNotNullExpressionValue(tvComment3, "<get-tvComment>(...)");
                            ExpressionManagerKt.setExpressionText(tvComment3, highlightClick);
                            getTvComment().setMovementMethod(new LinkTouchMovementMethod());
                        }
                    }
                }
            }
            String commentTime = item.getCommentTime();
            if (commentTime != null) {
                getTvTime().setText(CommunityUIUtils.INSTANCE.resolveTime(StringsKt__StringNumberConversionsKt.toLongOrNull(commentTime)));
            }
            ImageView ivAvatar2 = getIvAvatar();
            Intrinsics.checkNotNullExpressionValue(ivAvatar2, "<get-ivAvatar>(...)");
            ViewExtensionsKt.setOnThrottleClickListener(ivAvatar2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$5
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
                    String strIsOneself = user.isOneself();
                    if (strIsOneself == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
                        ((Request) DRouter.build("/user/profile").putExtra("uid", user.getId())).start(this.getContext());
                    } else {
                        DRouter.build("/user/profile").start(this.getContext());
                    }
                }
            });
            String campusName = user.getCampusName();
            if (campusName == null || StringsKt__StringsJVMKt.isBlank(campusName)) {
                TextView tvCampus = getTvCampus();
                Intrinsics.checkNotNullExpressionValue(tvCampus, "<get-tvCampus>(...)");
                ViewExtensionsKt.gone(tvCampus);
            } else {
                TextView tvCampus2 = getTvCampus();
                Intrinsics.checkNotNullExpressionValue(tvCampus2, "<get-tvCampus>(...)");
                ViewExtensionsKt.visible(tvCampus2);
                getTvCampus().setText(user.getCampusName());
            }
            if (Intrinsics.areEqual(item.getByAI(), "true")) {
                TextView tvAiTag = getTvAiTag();
                Intrinsics.checkNotNullExpressionValue(tvAiTag, "<get-tvAiTag>(...)");
                ViewExtensionsKt.visible(tvAiTag);
            } else {
                TextView tvAiTag2 = getTvAiTag();
                Intrinsics.checkNotNullExpressionValue(tvAiTag2, "<get-tvAiTag>(...)");
                ViewExtensionsKt.gone(tvAiTag2);
            }
            updateLikeStatus();
            View commentLikeView = getCommentLikeView();
            Intrinsics.checkNotNullExpressionValue(commentLikeView, "<get-commentLikeView>(...)");
            ViewExtensionsKt.setOnThrottleClickListener(commentLikeView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$6
                {
                    super(0);
                }

                /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$6$1 */
                /* JADX INFO: compiled from: CommentItemView.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$6$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {181, 182}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class C217851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ CommentItemView this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C217851(CommentItemView commentItemView, Continuation<? super C217851> continuation) {
                        super(2, continuation);
                        this.this$0 = commentItemView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C217851(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C217851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UserCenter userCenter = UserCenter.INSTANCE;
                            this.label = 1;
                            obj = userCenter.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        if (((Boolean) obj).booleanValue()) {
                            this.this$0.onPraise();
                            return Unit.INSTANCE;
                        }
                        UserCenter userCenter2 = UserCenter.INSTANCE;
                        this.label = 2;
                        if (userCenter2.startLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Context context3 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    CoroutineExtensionsKt.launch$default(context3, (CoroutineContext) null, (CoroutineStart) null, new C217851(this.this$0, null), 3, (Object) null);
                }
            });
            View view2 = this.itemView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view2 = null;
            }
            ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$bindData$1$1$7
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
                    if (postId != null) {
                        this.onReply(item);
                    }
                }
            });
            View view3 = this.itemView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view = null;
            } else {
                view = view3;
            }
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tmall.campus.community.post.ui.CommentItemView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view4) {
                    return CommentItemView.bindData$lambda$8$lambda$7$lambda$5(this.f$0, item, postId, item, postUserId, view4);
                }
            });
            PostUserInfo user3 = item.getUser();
            if (Intrinsics.areEqual(user3 != null ? user3.getSocialAuthStatus() : null, AuthStatus.AUTHENTICATED.getValue())) {
                PostUserInfo user4 = item.getUser();
                String socialAuthType = user4 != null ? user4.getSocialAuthType() : null;
                if (socialAuthType != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                    ImageView ivOfficialAuth = getIvOfficialAuth();
                    Intrinsics.checkNotNullExpressionValue(ivOfficialAuth, "<get-ivOfficialAuth>(...)");
                    ViewExtensionsKt.visible(ivOfficialAuth);
                    SocialAuthMarkUtil socialAuthMarkUtil = SocialAuthMarkUtil.INSTANCE;
                    ImageView ivOfficialAuth2 = getIvOfficialAuth();
                    Intrinsics.checkNotNullExpressionValue(ivOfficialAuth2, "<get-ivOfficialAuth>(...)");
                    PostUserInfo user5 = item.getUser();
                    SocialAuthMarkUtil.setImageConfig$default(socialAuthMarkUtil, ivOfficialAuth2, user5 != null ? user5.getSocialAuthType() : null, false, 4, null);
                }
            } else {
                ImageView ivOfficialAuth3 = getIvOfficialAuth();
                Intrinsics.checkNotNullExpressionValue(ivOfficialAuth3, "<get-ivOfficialAuth>(...)");
                ViewExtensionsKt.gone(ivOfficialAuth3);
            }
            PostInfo.FlowerInfo pointTransferRecord = item.getPointTransferRecord();
            if (((pointTransferRecord == null || (totalGivePoint2 = pointTransferRecord.getTotalGivePoint()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(totalGivePoint2)) == null) {
                View clFlower = getClFlower();
                Intrinsics.checkNotNullExpressionValue(clFlower, "<get-clFlower>(...)");
                ViewExtensionsKt.gone(clFlower);
            } else {
                View clFlower2 = getClFlower();
                Intrinsics.checkNotNullExpressionValue(clFlower2, "<get-clFlower>(...)");
                ViewExtensionsKt.visible(clFlower2);
            }
            PostInfo.FlowerInfo pointTransferRecord2 = item.getPointTransferRecord();
            if (pointTransferRecord2 != null && (totalGivePoint = pointTransferRecord2.getTotalGivePoint()) != null) {
                TextView tvFlower = getTvFlower();
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format(Resource.getString(R$string.received_flower), Arrays.copyOf(new Object[]{totalGivePoint}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                tvFlower.setText(str3);
            }
            bindAudioData(item);
        }
    }

    public static final boolean bindData$lambda$8$lambda$7$lambda$5(CommentItemView this$0, PostInfo.Comment this_run, String str, PostInfo.Comment item, String str2, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(item, "$item");
        Context context = this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new CommentItemView$bindData$1$1$8$1(this$0, this_run, str, item, str2, null), 2, (Object) null);
        return true;
    }

    public final void bindAudioData(PostInfo.Comment comment) {
        String duration;
        Double doubleOrNull;
        PostInfo.AudioMediaInfo audioMediaInfo = comment.getAudioMediaInfo();
        if (Intrinsics.areEqual(comment.getMediaType(), CommunitySourceType.AUD.getType()) && audioMediaInfo != null) {
            CommentAudioView commentAudioView = getCommentAudioView();
            Intrinsics.checkNotNullExpressionValue(commentAudioView, "<get-commentAudioView>(...)");
            ViewExtensionsKt.visible(commentAudioView);
            getCommentAudioView().setAudioMediaInfo(audioMediaInfo);
            PostInfo.AudioInfo audioInfo = audioMediaInfo.getAudioInfo();
            getCommentAudioView().setDuration((audioInfo == null || (duration = audioInfo.getDuration()) == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(duration)) == null) ? 0 : (int) doubleOrNull.doubleValue());
            String content = comment.getContent();
            if (content == null || StringsKt__StringsJVMKt.isBlank(content)) {
                SpannableTextView tvComment = getTvComment();
                Intrinsics.checkNotNullExpressionValue(tvComment, "<get-tvComment>(...)");
                ViewExtensionsKt.gone(tvComment);
                return;
            } else {
                SpannableTextView tvComment2 = getTvComment();
                Intrinsics.checkNotNullExpressionValue(tvComment2, "<get-tvComment>(...)");
                ViewExtensionsKt.visible(tvComment2);
                return;
            }
        }
        SpannableTextView tvComment3 = getTvComment();
        Intrinsics.checkNotNullExpressionValue(tvComment3, "<get-tvComment>(...)");
        ViewExtensionsKt.visible(tvComment3);
        CommentAudioView commentAudioView2 = getCommentAudioView();
        Intrinsics.checkNotNullExpressionValue(commentAudioView2, "<get-commentAudioView>(...)");
        ViewExtensionsKt.gone(commentAudioView2);
    }

    public final void onPraise() {
        String id;
        Long longOrNull;
        PostInfo.Comment comment = this.comment;
        if (comment == null || (id = comment.getId()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(id)) == null) {
            return;
        }
        long jLongValue = longOrNull.longValue();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new CommentItemView$onPraise$1$1(comment, this, jLongValue, null), 2, (Object) null);
    }

    public final void updateLikeStatus() {
        Integer intOrNull;
        PostInfo.Comment comment = this.comment;
        if (comment != null) {
            ImageView ivLike = getIvLike();
            String strIsPraise = comment.isPraise();
            ivLike.setImageResource((strIsPraise == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) ? com.tmall.campus.community.R$drawable.ic_input_like : com.tmall.campus.community.R$drawable.ic_input_liked);
            TextView tvLikeNum = getTvLikeNum();
            Resource resource = Resource.INSTANCE;
            String strIsPraise2 = comment.isPraise();
            tvLikeNum.setTextColor(resource.getColor((strIsPraise2 == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise2), Boolean.TRUE)) ? R$color.color_999999 : R$color.color_FF485E));
            String praiseCount = comment.getPraiseCount();
            int iMax = Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0);
            if (iMax == 0) {
                TextView tvLikeNum2 = getTvLikeNum();
                Intrinsics.checkNotNullExpressionValue(tvLikeNum2, "<get-tvLikeNum>(...)");
                ViewExtensionsKt.gone(tvLikeNum2);
            } else {
                TextView tvLikeNum3 = getTvLikeNum();
                Intrinsics.checkNotNullExpressionValue(tvLikeNum3, "<get-tvLikeNum>(...)");
                ViewExtensionsKt.visible(tvLikeNum3);
                getTvLikeNum().setText(String.valueOf(iMax));
            }
        }
    }

    public final void updateLikeNum(boolean like) {
        String strValueOf;
        Long longOrNull;
        PostInfo.Comment comment = this.comment;
        if (comment != null) {
            String praiseCount = comment.getPraiseCount();
            long jMax = Math.max(0L, (praiseCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount)) == null) ? 0L : longOrNull.longValue());
            comment.setPraise(String.valueOf(like));
            if (like) {
                strValueOf = String.valueOf(jMax + 1);
            } else if (jMax <= 0) {
                return;
            } else {
                strValueOf = String.valueOf(jMax - 1);
            }
            comment.setPraiseCount(strValueOf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onReply(PostInfo.Comment comment) {
        new CommentHelper(getActivity(), null, 2, 0 == true ? 1 : 0).commentReply(this.postId, comment);
    }

    public final void reportComment(String userId, String commentId) {
        String str;
        String report_user_url;
        if (userId == null || StringsKt__StringsJVMKt.isBlank(userId) || (str = this.postId) == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            report_user_url = Uri.parse(LocalUrlConfig.INSTANCE.getREPORT_USER_URL()).buildUpon().appendQueryParameter("reportUserId", userId).appendQueryParameter("commentId", commentId).build().toString();
        } catch (Exception unused) {
            report_user_url = LocalUrlConfig.INSTANCE.getREPORT_USER_URL();
        }
        Intrinsics.checkNotNull(report_user_url);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RouterExtensionsKt.openWebViewUrl(context, report_user_url);
    }

    public final void sendFlower(String userId, String commentId, PostInfo.Comment item) {
        if (Intrinsics.areEqual(DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync()), userId)) {
            ToastUtils.showToast$default(Resource.getString(R$string.not_send_flower_to_oneself), 0, 2, null);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C217891(commentId, userId, item, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentItemView$sendFlower$1 */
    /* JADX INFO: compiled from: CommentItemView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$sendFlower$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_MAXDURATION}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $commentId;
        final /* synthetic */ PostInfo.Comment $item;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217891(String str, String str2, PostInfo.Comment comment, Continuation<? super C217891> continuation) {
            super(2, continuation);
            this.$commentId = str;
            this.$userId = str2;
            this.$item = comment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommentItemView.this.new C217891(this.$commentId, this.$userId, this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                FragmentActivity activity = CommentItemView.this.getActivity();
                final String str = this.$commentId;
                final String str2 = this.$userId;
                final CommentItemView commentItemView = CommentItemView.this;
                final PostInfo.Comment comment = this.$item;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView.sendFlower.1.1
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
                        SendFlowerDialog.Companion companion = SendFlowerDialog.INSTANCE;
                        String type = FlowerBizType.DZ_COMMENT.getType();
                        String str3 = str;
                        String str4 = str2;
                        final CommentItemView commentItemView2 = commentItemView;
                        final PostInfo.Comment comment2 = comment;
                        SendFlowerDialog sendFlowerDialogNewInstance = companion.newInstance(type, str3, str4, new Function2<Boolean, Integer, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView.sendFlower.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: invoke */
                            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, Integer num) {
                                invoke(bool.booleanValue(), num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z, int i2) {
                                String totalGivePoint;
                                Integer intOrNull;
                                if (z) {
                                    View clFlower = commentItemView2.getClFlower();
                                    Intrinsics.checkNotNullExpressionValue(clFlower, "access$getClFlower(...)");
                                    ViewExtensionsKt.visible(clFlower);
                                    PostInfo.FlowerInfo pointTransferRecord = comment2.getPointTransferRecord();
                                    String strValueOf = String.valueOf(((pointTransferRecord == null || (totalGivePoint = pointTransferRecord.getTotalGivePoint()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGivePoint)) == null) ? 0 : intOrNull.intValue()) + i2);
                                    if (comment2.getPointTransferRecord() == null) {
                                        comment2.setPointTransferRecord(new PostInfo.FlowerInfo(strValueOf, null));
                                    } else {
                                        PostInfo.FlowerInfo pointTransferRecord2 = comment2.getPointTransferRecord();
                                        if (pointTransferRecord2 != null) {
                                            pointTransferRecord2.setTotalGivePoint(strValueOf);
                                        }
                                    }
                                    TextView tvFlower = commentItemView2.getTvFlower();
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                    String str5 = String.format(Resource.getString(R$string.received_flower), Arrays.copyOf(new Object[]{strValueOf}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                                    tvFlower.setText(str5);
                                }
                            }
                        });
                        FragmentManager supportFragmentManager = commentItemView.getActivity().getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        sendFlowerDialogNewInstance.show(supportFragmentManager, (String) null);
                    }
                };
                this.label = 1;
                if (PostUtils.checkSendFlower$default(postUtils, activity, null, function0, this, 2, null) == coroutine_suspended) {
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

    public final void deleteComment(final String commentId) {
        if (commentId == null || StringsKt__StringNumberConversionsKt.toLongOrNull(commentId) == null) {
            return;
        }
        final NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.comment_delete_title), Resource.getString(R$string.comment_delete_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.CommentItemView$deleteComment$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentItemView$deleteComment$1$1$1 */
            /* JADX INFO: compiled from: CommentItemView.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$deleteComment$1$1$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C217871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $commentId;
                int label;
                final /* synthetic */ CommentItemView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C217871(String str, CommentItemView commentItemView, Continuation<? super C217871> continuation) {
                    super(2, continuation);
                    this.$commentId = str;
                    this.this$0 = commentItemView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C217871(this.$commentId, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C217871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.$commentId);
                    if (longOrNull != null) {
                        this.this$0.doDelete(longOrNull.longValue());
                    }
                    return Unit.INSTANCE;
                }
            }

            public final void invoke(boolean z) {
                if (z) {
                    CoroutineExtensionsKt.launch$default(normalConfirmDialogNewInstance, Dispatchers.getMain(), (CoroutineStart) null, new C217871(commentId, this, null), 2, (Object) null);
                }
            }
        });
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.CommentItemView$doDelete$1 */
    /* JADX INFO: compiled from: CommentItemView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$doDelete$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217881(long j, Continuation<? super C217881> continuation) {
            super(2, continuation);
            this.$id = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommentItemView.this.new C217881(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CommentItemView$doDelete$1$deleteResult$1 commentItemView$doDelete$1$deleteResult$1 = new CommentItemView$doDelete$1$deleteResult$1(this.$id, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, commentItemView$doDelete$1$deleteResult$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PublicOrDeleteResult publicOrDeleteResult = (PublicOrDeleteResult) obj;
                if (publicOrDeleteResult != null && (result = publicOrDeleteResult.getResult()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.delete_success), 0, 2, null);
                    LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
                    String str = CommentItemView.this.postId;
                    long j = this.$id;
                    PostInfo.Comment comment = CommentItemView.this.comment;
                    LiveEventBus.send$default(liveEventBus, new CommentDeleteEvent(str, j, comment != null ? comment.getChildCommentCount() : null), false, false, 4, null);
                } else {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                }
            } catch (ResponseException e) {
                MtopResponseExtensionsKt.handleResponseException$default(e, null, 1, null);
            } catch (Exception unused) {
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void doDelete(long id) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C217881(id, null), 2, (Object) null);
    }
}
