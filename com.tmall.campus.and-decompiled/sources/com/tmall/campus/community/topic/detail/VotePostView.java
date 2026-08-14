package com.tmall.campus.community.topic.detail;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.ColorUtils;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.entity.LocalMedia;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.p1487ui.PostMediaDetailFragment;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostViewSource;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.community.CommunityResManager;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.TextUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.PostAudioView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: VotePostView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \\2\u00020\u0001:\u0001\\B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010G\u001a\u00020\u00172\b\u0010H\u001a\u0004\u0018\u00010IH\u0002J\u001a\u0010J\u001a\u00020\u001e2\b\u0010K\u001a\u0004\u0018\u00010\u001e2\u0006\u0010L\u001a\u00020\u001fH\u0002J\u0012\u0010M\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u000104H\u0002J\b\u0010O\u001a\u00020\u0017H\u0002J\"\u0010P\u001a\u00020\u00172\u0006\u00103\u001a\u0002042\b\u0010D\u001a\u0004\u0018\u00010E2\b\b\u0002\u0010Q\u001a\u000209J\b\u0010R\u001a\u00020\u0017H\u0002J\u0010\u0010S\u001a\u00020\u00172\u0006\u0010N\u001a\u000204H\u0002J\b\u0010T\u001a\u00020\u0017H\u0002J\u000e\u0010U\u001a\u00020\u00172\u0006\u0010V\u001a\u00020\u001eJ\u000e\u0010W\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u001eJ\b\u0010Y\u001a\u00020\u0017H\u0002J\b\u0010Z\u001a\u00020\u0017H\u0002J\b\u0010[\u001a\u00020\u0017H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u001bR8\u0010'\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u0017\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostView;", "Landroidx/cardview/widget/CardView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ivCover", "Landroidx/appcompat/widget/AppCompatImageView;", "ivLike", "Landroid/widget/ImageView;", "ivPlaceHolder", "ivPlayIcon", "ivPostAvatar", "ivVoteAvatar", "llLike", "Landroid/widget/LinearLayout;", "llPostUser", "llVoteUser", "onExchangeClick", "Lkotlin/Function0;", "", "getOnExchangeClick", "()Lkotlin/jvm/functions/Function0;", "setOnExchangeClick", "(Lkotlin/jvm/functions/Function0;)V", "onLikePostListener", "Lkotlin/Function2;", "", "", "getOnLikePostListener", "()Lkotlin/jvm/functions/Function2;", "setOnLikePostListener", "(Lkotlin/jvm/functions/Function2;)V", "onNoTicketsLeft", "getOnNoTicketsLeft", "setOnNoTicketsLeft", "onVoteClickListener", "Lkotlin/Function3;", "getOnVoteClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteClickListener", "(Lkotlin/jvm/functions/Function3;)V", "pagLike", "Lorg/libpag/PAGView;", "postAudioView", "Lcom/tmall/common/community/PostAudioView;", "postContainer", "Landroid/view/View;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "postViewStub", "Landroid/view/ViewStub;", "rootView", "sourceType", "Lcom/tmall/campus/community/topic/bean/VotePostViewSource;", "tvButton", "Landroid/widget/TextView;", "tvLikeNum", "tvPostUserName", "tvSingleLingTitle", "tvToppingLabel", "tvTwoLineTitle", "tvVoteUserName", "tvVotedNum", "voteContainer", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "voteViewStub", "bindAudioView", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "handlePraiseCount", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "plus", "likePost", "data", "navigateToPostDetail", "setData", "source", "showCover", "updateLikeStatus", "updatePostContainer", "updateTotalTicketsLeft", "totalTicketsLeft", "updateTotalVotedTimes", "totalVotedTimes", "updateView", "updateVoteButton", "updateVoteContainer", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVotePostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostView.kt\ncom/tmall/campus/community/topic/detail/VotePostView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,539:1\n1#2:540\n*E\n"})
public final class VotePostView extends CardView {

    @NotNull
    public AppCompatImageView ivCover;

    @Nullable
    public ImageView ivLike;

    @NotNull
    public AppCompatImageView ivPlaceHolder;

    @NotNull
    public AppCompatImageView ivPlayIcon;

    @Nullable
    public AppCompatImageView ivPostAvatar;

    @Nullable
    public AppCompatImageView ivVoteAvatar;

    @Nullable
    public LinearLayout llLike;

    @Nullable
    public LinearLayout llPostUser;

    @Nullable
    public LinearLayout llVoteUser;

    @Nullable
    public Function0<Unit> onExchangeClick;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onLikePostListener;

    @Nullable
    public Function0<Unit> onNoTicketsLeft;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteClickListener;

    @Nullable
    public PAGView pagLike;

    @Nullable
    public PostAudioView postAudioView;

    @Nullable
    public View postContainer;

    @Nullable
    public PostInfo postInfo;

    @NotNull
    public ViewStub postViewStub;

    @NotNull
    public View rootView;

    @NotNull
    public VotePostViewSource sourceType;

    @Nullable
    public TextView tvButton;

    @Nullable
    public TextView tvLikeNum;

    @Nullable
    public TextView tvPostUserName;

    @Nullable
    public TextView tvSingleLingTitle;

    @NotNull
    public TextView tvToppingLabel;

    @Nullable
    public TextView tvTwoLineTitle;

    @Nullable
    public TextView tvVoteUserName;

    @Nullable
    public TextView tvVotedNum;

    @Nullable
    public View voteContainer;

    @Nullable
    public VotePostArgument votePostArgument;

    @NotNull
    public ViewStub voteViewStub;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VotePostView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VotePostView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VotePostView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VotePostView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sourceType = VotePostViewSource.FEEDS;
        setCardElevation(Resource.getDimens(R$dimen.dp_0));
        setRadius(Resource.getDimens(R$dimen.dp_8));
        setCardBackgroundColor(Resource.INSTANCE.getColor(R$color.white));
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_vote_post, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R$id.viewstub_vote_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.voteViewStub = (ViewStub) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.viewstub_post_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.postViewStub = (ViewStub) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_topping);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvToppingLabel = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_cover);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivCover = (AppCompatImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iv_play_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivPlayIcon = (AppCompatImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_post_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivPlaceHolder = (AppCompatImageView) viewFindViewById6;
        ViewExtensionsKt.setOnThrottleClickListener(this.ivCover, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$1$1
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
                List<PostInfo.MediaInfo> mediaList;
                ArrayList<LocalMedia> arrayList = new ArrayList<>();
                PostInfo postInfo = this.this$0.postInfo;
                if (postInfo != null && (mediaList = postInfo.getMediaList()) != null) {
                    for (PostInfo.MediaInfo mediaInfo : mediaList) {
                        LocalMedia localMedia = new LocalMedia();
                        String type = mediaInfo != null ? mediaInfo.getType() : null;
                        if (Intrinsics.areEqual(type, CommunitySourceType.VID.getType())) {
                            localMedia.setPath(mediaInfo.getVidUrl());
                            localMedia.setMimeType("video/mp4");
                        } else if (Intrinsics.areEqual(type, CommunitySourceType.IMG.getType())) {
                            localMedia.setPath(mediaInfo.getImgUrl());
                            localMedia.setMimeType("image/jpeg");
                        }
                        arrayList.add(localMedia);
                    }
                }
                if (!arrayList.isEmpty()) {
                    PostMediaDetailFragment.INSTANCE.newInstance(context, 0, arrayList, this.this$0.postInfo);
                }
            }
        });
        View rootView = viewInflate.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$1$2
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
                this.this$0.navigateToPostDetail();
            }
        });
    }

    @Nullable
    public final Function3<String, String, String, Unit> getOnVoteClickListener() {
        return this.onVoteClickListener;
    }

    public final void setOnVoteClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onVoteClickListener = function3;
    }

    @Nullable
    public final Function0<Unit> getOnExchangeClick() {
        return this.onExchangeClick;
    }

    public final void setOnExchangeClick(@Nullable Function0<Unit> function0) {
        this.onExchangeClick = function0;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnLikePostListener() {
        return this.onLikePostListener;
    }

    public final void setOnLikePostListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onLikePostListener = function2;
    }

    @Nullable
    public final Function0<Unit> getOnNoTicketsLeft() {
        return this.onNoTicketsLeft;
    }

    public final void setOnNoTicketsLeft(@Nullable Function0<Unit> function0) {
        this.onNoTicketsLeft = function0;
    }

    public static /* synthetic */ void setData$default(VotePostView votePostView, PostInfo postInfo, VotePostArgument votePostArgument, VotePostViewSource votePostViewSource, int i, Object obj) {
        if ((i & 4) != 0) {
            votePostViewSource = VotePostViewSource.FEEDS;
        }
        votePostView.setData(postInfo, votePostArgument, votePostViewSource);
    }

    public final void setData(@NotNull PostInfo postInfo, @Nullable VotePostArgument votePostArgument, @NotNull VotePostViewSource source) {
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        this.sourceType = source;
        this.postInfo = postInfo;
        this.votePostArgument = votePostArgument;
        updateView();
    }

    public final void updateTotalTicketsLeft(@NotNull String totalTicketsLeft) {
        Intrinsics.checkNotNullParameter(totalTicketsLeft, "totalTicketsLeft");
        VotePostArgument votePostArgument = this.votePostArgument;
        if (votePostArgument != null) {
            int intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalTicketsLeft);
            if (intOrNull == null) {
                intOrNull = 0;
            }
            votePostArgument.setTotalTicketLeft(intOrNull);
        }
        updateVoteButton();
    }

    public final void updateTotalVotedTimes(@NotNull String totalVotedTimes) {
        Intrinsics.checkNotNullParameter(totalVotedTimes, "totalVotedTimes");
        TextView textView = this.tvVotedNum;
        if (textView == null) {
            return;
        }
        textView.setText(totalVotedTimes);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r3.sourceType != com.tmall.campus.community.topic.bean.VotePostViewSource.POPUP) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void updateView() {
        showCover();
        PostInfo postInfo = this.postInfo;
        if ((postInfo != null ? postInfo.getPostVote() : null) != null) {
            PostInfo postInfo2 = this.postInfo;
            if (!Intrinsics.areEqual(postInfo2 != null ? postInfo2.getVotePostType() : null, "VOTE")) {
                PostInfo postInfo3 = this.postInfo;
                if (!Intrinsics.areEqual(postInfo3 != null ? postInfo3.getVotePostType() : null, "SEARCH")) {
                }
            }
            updateVoteContainer();
            return;
        }
        updatePostContainer();
    }

    public final void updateVoteContainer() {
        String defaultAvatar;
        TextView textView;
        String totalVotedTimes;
        Integer intOrNull;
        String campusNickName;
        TextView textView2;
        TextView textView3;
        if (this.voteContainer == null) {
            this.voteContainer = this.voteViewStub.inflate();
        }
        View view = this.postContainer;
        if (view != null) {
            ViewExtensionsKt.gone(view);
        }
        View view2 = this.voteContainer;
        if (view2 != null) {
            ViewExtensionsKt.visible(view2);
        }
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            this.tvSingleLingTitle = (TextView) findViewById(R$id.tv_singleline_title);
            this.ivVoteAvatar = (AppCompatImageView) findViewById(R$id.iv_avatar);
            this.tvVoteUserName = (TextView) findViewById(R$id.tv_user_name);
            this.tvVotedNum = (TextView) findViewById(R$id.tv_vote_number);
            this.tvButton = (TextView) findViewById(R$id.tv_button);
            this.llVoteUser = (LinearLayout) findViewById(R$id.ll_user);
            ViewExtensionsKt.gone(this.tvToppingLabel);
            String content = postInfo.getContent();
            if (content != null && (textView3 = this.tvSingleLingTitle) != null) {
                ExpressionManagerKt.setExpressionText(textView3, content);
            }
            this.postAudioView = (PostAudioView) findViewById(R$id.post_audio_view);
            bindAudioView(postInfo.getAudioMediaInfo());
            PostUserInfo user = postInfo.getUser();
            String avatarUrl = user != null ? user.getAvatarUrl() : null;
            if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
                defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
            } else {
                PostUserInfo user2 = postInfo.getUser();
                defaultAvatar = user2 != null ? user2.getAvatarUrl() : null;
            }
            AppCompatImageView appCompatImageView = this.ivVoteAvatar;
            if (appCompatImageView != null) {
                ImageViewExtensionsKt.load(appCompatImageView, String.valueOf(defaultAvatar), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            PostUserInfo user3 = postInfo.getUser();
            if (user3 != null && (campusNickName = user3.getCampusNickName()) != null && (textView2 = this.tvVoteUserName) != null) {
                textView2.setText(campusNickName);
            }
            TextView textView4 = this.tvVotedNum;
            if (textView4 != null) {
                Resource resource = Resource.INSTANCE;
                VotePostArgument votePostArgument = this.votePostArgument;
                textView4.setTextColor(resource.safeParseColor(votePostArgument != null ? votePostArgument.getPageBgColor() : null, VotePostUtils.INSTANCE.getDefaultColor()));
            }
            PostInfo.PostVote postVote = postInfo.getPostVote();
            int iIntValue = (postVote == null || (totalVotedTimes = postVote.getTotalVotedTimes()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalVotedTimes)) == null) ? 0 : intOrNull.intValue();
            TextView textView5 = this.tvVotedNum;
            if (textView5 != null) {
                textView5.setText(TextUtil.INSTANCE.formatVoteCount(iIntValue));
            }
            updateVoteButton();
            if (this.sourceType == VotePostViewSource.POPUP && (textView = this.tvSingleLingTitle) != null) {
                ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$updateVoteContainer$1$1$4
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
                        this.this$0.navigateToPostDetail();
                    }
                });
            }
            TextView textView6 = this.tvButton;
            if (textView6 != null) {
                ViewExtensionsKt.setOnThrottleClickListener(textView6, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$updateVoteContainer$1$1$5
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostView$updateVoteContainer$1$1$5$1 */
                    /* JADX INFO: compiled from: VotePostView.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostView$updateVoteContainer$1$1$5$1", m86453f = "VotePostView.kt", m86454i = {}, m86455l = {227, 238, 240}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    @SourceDebugExtension({"SMAP\nVotePostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostView.kt\ncom/tmall/campus/community/topic/detail/VotePostView$updateVoteContainer$1$1$5$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,539:1\n1#2:540\n*E\n"})
                    public static final class C219551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        Object L$0;
                        int label;
                        final /* synthetic */ VotePostView this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C219551(VotePostView votePostView, Continuation<? super C219551> continuation) {
                            super(2, continuation);
                            this.this$0 = votePostView;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C219551(this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C219551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
                        /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x00d3 A[RETURN] */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invokeSuspend(@NotNull Object obj) {
                            VotePostView votePostView;
                            String id;
                            Function3<String, String, String, Unit> onVoteClickListener;
                            PostInfo.PostVote postVote;
                            PostInfo.PostVote postVote2;
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                if (this.this$0.postInfo != null) {
                                    votePostView = this.this$0;
                                    UserCenter userCenter = UserCenter.INSTANCE;
                                    this.L$0 = votePostView;
                                    this.label = 1;
                                    obj = userCenter.isLogin(this);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    if (!((Boolean) obj).booleanValue()) {
                                    }
                                }
                                this.L$0 = null;
                                this.label = 3;
                                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                                }
                            } else if (i == 1) {
                                votePostView = (VotePostView) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (!((Boolean) obj).booleanValue()) {
                                    if (VotePostUtils.INSTANCE.isTicketsLeft(votePostView.votePostArgument)) {
                                        PostInfo postInfo = votePostView.postInfo;
                                        if (postInfo != null && (id = postInfo.getId()) != null && (onVoteClickListener = votePostView.getOnVoteClickListener()) != null) {
                                            PostInfo postInfo2 = votePostView.postInfo;
                                            String voteId = (postInfo2 == null || (postVote2 = postInfo2.getPostVote()) == null) ? null : postVote2.getVoteId();
                                            PostInfo postInfo3 = votePostView.postInfo;
                                            onVoteClickListener.invoke(id, voteId, (postInfo3 == null || (postVote = postInfo3.getPostVote()) == null) ? null : postVote.getVoteOptionId());
                                        }
                                    } else if (votePostView.sourceType == VotePostViewSource.FEEDS) {
                                        Function0<Unit> onExchangeClick = votePostView.getOnExchangeClick();
                                        if (onExchangeClick != null) {
                                            onExchangeClick.invoke();
                                        }
                                    } else {
                                        ToastUtils.showToast$default(Resource.getString(R$string.no_ticket_left), 0, 2, null);
                                        Function0<Unit> onNoTicketsLeft = votePostView.getOnNoTicketsLeft();
                                        if (onNoTicketsLeft != null) {
                                            onNoTicketsLeft.invoke();
                                        }
                                    }
                                } else {
                                    UserCenter userCenter2 = UserCenter.INSTANCE;
                                    this.L$0 = null;
                                    this.label = 2;
                                    if (userCenter2.startLogin(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                this.L$0 = null;
                                this.label = 3;
                                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                                }
                            } else if (i == 2) {
                                ResultKt.throwOnFailure(obj);
                                this.L$0 = null;
                                this.label = 3;
                                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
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
                        Context context = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C219551(this.this$0, null), 2, (Object) null);
                    }
                });
            }
            LinearLayout linearLayout = this.llVoteUser;
            if (linearLayout != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$updateVoteContainer$1$1$6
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
                        PostUserInfo user4;
                        String strIsOneself;
                        Boolean booleanStrictOrNull;
                        PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                        Context context = this.this$0.getContext();
                        PostInfo postInfo2 = this.this$0.postInfo;
                        boolean zBooleanValue = (postInfo2 == null || (strIsOneself = postInfo2.isOneself()) == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself)) == null) ? true : booleanStrictOrNull.booleanValue();
                        PostInfo postInfo3 = this.this$0.postInfo;
                        PostDetailUtils.goProfilePostPage$default(postDetailUtils, context, zBooleanValue, (postInfo3 == null || (user4 = postInfo3.getUser()) == null) ? null : user4.getId(), null, 8, null);
                    }
                });
            }
        }
    }

    public final void updatePostContainer() {
        String campusNickName;
        TextView textView;
        TextView textView2;
        if (this.postContainer == null) {
            this.postContainer = this.postViewStub.inflate();
        }
        View view = this.postContainer;
        if (view != null) {
            ViewExtensionsKt.visible(view);
        }
        View view2 = this.voteContainer;
        if (view2 != null) {
            ViewExtensionsKt.gone(view2);
        }
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            this.tvTwoLineTitle = (TextView) findViewById(R$id.tv_title);
            this.ivPostAvatar = (AppCompatImageView) findViewById(R$id.iv_post_avatar);
            this.tvPostUserName = (TextView) findViewById(R$id.tv_post_user_name);
            this.tvLikeNum = (TextView) findViewById(R$id.tv_like_num);
            this.llLike = (LinearLayout) findViewById(R$id.ll_like);
            this.ivLike = (ImageView) findViewById(R$id.iv_like);
            this.pagLike = (PAGView) findViewById(R$id.pag_like);
            this.llPostUser = (LinearLayout) findViewById(R$id.ll_user);
            String content = postInfo.getContent();
            if (content != null && (textView2 = this.tvTwoLineTitle) != null) {
                ExpressionManagerKt.setExpressionText(textView2, content);
            }
            this.postAudioView = (PostAudioView) findViewById(R$id.post_audio_view);
            bindAudioView(postInfo.getAudioMediaInfo());
            PostUserInfo user = postInfo.getUser();
            String defaultAvatar = null;
            String avatarUrl = user != null ? user.getAvatarUrl() : null;
            if (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
                defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
            } else {
                PostUserInfo user2 = postInfo.getUser();
                if (user2 != null) {
                    defaultAvatar = user2.getAvatarUrl();
                }
            }
            AppCompatImageView appCompatImageView = this.ivPostAvatar;
            if (appCompatImageView != null) {
                ImageViewExtensionsKt.load(appCompatImageView, String.valueOf(defaultAvatar), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            PostUserInfo user3 = postInfo.getUser();
            if (user3 != null && (campusNickName = user3.getCampusNickName()) != null && (textView = this.tvPostUserName) != null) {
                textView.setText(campusNickName);
            }
            PostInfo postInfo2 = this.postInfo;
            if (postInfo2 != null) {
                updateLikeStatus(postInfo2);
            }
            String strIsRealTop = postInfo.isRealTop();
            if (strIsRealTop == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boolean.TRUE)) {
                ViewExtensionsKt.gone(this.tvToppingLabel);
            } else {
                ViewExtensionsKt.visible(this.tvToppingLabel);
            }
            LinearLayout linearLayout = this.llLike;
            if (linearLayout != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$updatePostContainer$1$1$4
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostView$updatePostContainer$1$1$4$1 */
                    /* JADX INFO: compiled from: VotePostView.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostView$updatePostContainer$1$1$4$1", m86453f = "VotePostView.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP}, m86456m = "invokeSuspend", m86457n = {AdvanceSetting.NETWORK_TYPE}, m86458s = {"L$1"})
                    public static final class C219541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        Object L$0;
                        Object L$1;
                        int label;
                        final /* synthetic */ VotePostView this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C219541(VotePostView votePostView, Continuation<? super C219541> continuation) {
                            super(2, continuation);
                            this.this$0 = votePostView;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C219541(this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C219541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
                        /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invokeSuspend(@NotNull Object obj) {
                            PostInfo postInfo;
                            VotePostView votePostView;
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                postInfo = this.this$0.postInfo;
                                if (postInfo != null) {
                                    VotePostView votePostView2 = this.this$0;
                                    UserCenter userCenter = UserCenter.INSTANCE;
                                    this.L$0 = votePostView2;
                                    this.L$1 = postInfo;
                                    this.label = 1;
                                    Object objIsLogin = userCenter.isLogin(this);
                                    if (objIsLogin == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    votePostView = votePostView2;
                                    obj = objIsLogin;
                                    if (!((Boolean) obj).booleanValue()) {
                                    }
                                }
                            } else if (i == 1) {
                                postInfo = (PostInfo) this.L$1;
                                votePostView = (VotePostView) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (!((Boolean) obj).booleanValue()) {
                                    votePostView.likePost(postInfo);
                                } else {
                                    UserCenter userCenter2 = UserCenter.INSTANCE;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (userCenter2.startLogin(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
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
                        Context context = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C219541(this.this$0, null), 2, (Object) null);
                    }
                });
            }
            LinearLayout linearLayout2 = this.llPostUser;
            if (linearLayout2 != null) {
                ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView$updatePostContainer$1$1$5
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
                        PostUserInfo user4;
                        String strIsOneself;
                        PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                        Context context = this.this$0.getContext();
                        PostInfo postInfo3 = this.this$0.postInfo;
                        boolean z = !((postInfo3 == null || (strIsOneself = postInfo3.isOneself()) == null) ? false : Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE));
                        PostInfo postInfo4 = this.this$0.postInfo;
                        PostDetailUtils.goProfilePostPage$default(postDetailUtils, context, z, (postInfo4 == null || (user4 = postInfo4.getUser()) == null) ? null : user4.getId(), null, 8, null);
                    }
                });
            }
        }
    }

    public final void likePost(final PostInfo data) {
        Function2<? super String, ? super Boolean, Unit> function2;
        if (data != null) {
            PAGView pAGView = this.pagLike;
            if (pAGView == null || !pAGView.isPlaying()) {
                String strIsPraise = data.isPraise();
                if (strIsPraise != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) {
                    PAGView pAGView2 = this.pagLike;
                    if (pAGView2 != null) {
                        ViewExtensionsKt.gone(pAGView2);
                    }
                    ImageView imageView = this.ivLike;
                    if (imageView != null) {
                        ViewExtensionsKt.visible(imageView);
                    }
                    String strHandlePraiseCount = handlePraiseCount(data.getPraiseCount(), false);
                    if (Intrinsics.areEqual(strHandlePraiseCount, "0")) {
                        TextView textView = this.tvLikeNum;
                        if (textView != null) {
                            ViewExtensionsKt.gone(textView);
                        }
                    } else {
                        TextView textView2 = this.tvLikeNum;
                        if (textView2 != null) {
                            ViewExtensionsKt.visible(textView2);
                        }
                        TextView textView3 = this.tvLikeNum;
                        if (textView3 != null) {
                            textView3.setText(strHandlePraiseCount);
                        }
                    }
                    ImageView imageView2 = this.ivLike;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R$drawable.ic_like);
                    }
                    TextView textView4 = this.tvLikeNum;
                    if (textView4 != null) {
                        textView4.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_666666));
                    }
                    String id = data.getId();
                    if (id == null || (function2 = this.onLikePostListener) == null) {
                        return;
                    }
                    function2.mo86887invoke(id, Boolean.FALSE);
                    return;
                }
                VibratorUtil.INSTANCE.thumbUpVibration();
                PAGView pAGView3 = this.pagLike;
                if (pAGView3 != null) {
                    ViewExtensionsKt.visible(pAGView3);
                }
                ImageView imageView3 = this.ivLike;
                if (imageView3 != null) {
                    ViewExtensionsKt.invisible(imageView3);
                }
                ImageView imageView4 = this.ivLike;
                if (imageView4 != null) {
                    imageView4.setImageResource(R$drawable.ic_liked);
                }
                TextView textView5 = this.tvLikeNum;
                if (textView5 != null) {
                    textView5.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_FF485E));
                }
                String strHandlePraiseCount2 = handlePraiseCount(data.getPraiseCount(), true);
                if (Intrinsics.areEqual(strHandlePraiseCount2, "0")) {
                    TextView textView6 = this.tvLikeNum;
                    if (textView6 != null) {
                        ViewExtensionsKt.gone(textView6);
                    }
                } else {
                    TextView textView7 = this.tvLikeNum;
                    if (textView7 != null) {
                        ViewExtensionsKt.visible(textView7);
                    }
                    TextView textView8 = this.tvLikeNum;
                    if (textView8 != null) {
                        textView8.setText(strHandlePraiseCount2);
                    }
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                PAGView pAGView4 = this.pagLike;
                if (pAGView4 != null) {
                    pAGView4.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.community.topic.detail.VotePostView$likePost$1$2
                        @Override // org.libpag.PAGView.PAGViewListener
                        public void onAnimationCancel(@Nullable PAGView pagView) {
                        }

                        @Override // org.libpag.PAGView.PAGViewListener
                        public void onAnimationRepeat(@Nullable PAGView pagView) {
                        }

                        @Override // org.libpag.PAGView.PAGViewListener
                        public void onAnimationStart(@Nullable PAGView pagView) {
                        }

                        @Override // org.libpag.PAGView.PAGViewListener
                        public void onAnimationUpdate(@Nullable PAGView pagView) {
                        }

                        @Override // org.libpag.PAGView.PAGViewListener
                        public void onAnimationEnd(@Nullable PAGView pagView) {
                            Function2<String, Boolean, Unit> onLikePostListener;
                            if (booleanRef.element) {
                                return;
                            }
                            String id2 = data.getId();
                            if (id2 != null && (onLikePostListener = this.getOnLikePostListener()) != null) {
                                onLikePostListener.mo86887invoke(id2, Boolean.TRUE);
                            }
                            PAGView pAGView5 = this.pagLike;
                            if (pAGView5 != null) {
                                pAGView5.removeListener(this);
                            }
                            booleanRef.element = true;
                        }
                    });
                }
                PAGView pAGView5 = this.pagLike;
                if (pAGView5 != null) {
                    pAGView5.setPath("assets://pag/small_post_like.pag");
                }
                PAGView pAGView6 = this.pagLike;
                if (pAGView6 != null) {
                    pAGView6.setRepeatCount(1);
                }
                PAGView pAGView7 = this.pagLike;
                if (pAGView7 != null) {
                    PAGViewExtensionsKt.safePlay(pAGView7);
                }
            }
        }
    }

    public final String handlePraiseCount(String count, boolean plus) {
        Long longOrNull;
        long jLongValue = 0;
        if (count != null && !StringsKt__StringsJVMKt.isBlank(count) && !Intrinsics.areEqual(count, "0") && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(count)) != null) {
            jLongValue = longOrNull.longValue();
        }
        if (plus) {
            return String.valueOf(jLongValue + 1);
        }
        if (jLongValue <= 1) {
            return "0";
        }
        return String.valueOf(jLongValue - 1);
    }

    public final void updateLikeStatus(PostInfo data) {
        Integer intOrNull;
        PostInfo.ResourceInfo likeTxtColor;
        PostInfo.ResourceInfo spLikeImg;
        PAGView pAGView = this.pagLike;
        if (pAGView != null) {
            PAGViewExtensionsKt.stopAndReset(pAGView);
        }
        PAGView pAGView2 = this.pagLike;
        if (pAGView2 != null) {
            ViewExtensionsKt.gone(pAGView2);
        }
        ImageView imageView = this.ivLike;
        if (imageView != null) {
            ViewExtensionsKt.visible(imageView);
        }
        String strIsPraise = data.isPraise();
        if (strIsPraise != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) {
            PostInfo.ThemeInfo themeInfo = data.getThemeInfo();
            String url = (themeInfo == null || (spLikeImg = themeInfo.getSpLikeImg()) == null) ? null : spLikeImg.getUrl();
            PostInfo.ThemeInfo themeInfo2 = data.getThemeInfo();
            String hex = (themeInfo2 == null || (likeTxtColor = themeInfo2.getLikeTxtColor()) == null) ? null : likeTxtColor.getHex();
            if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                FileUtils fileUtils = FileUtils.INSTANCE;
                String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                String strMd5 = MD5Util.md5(url);
                Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                if (fileFindFile != null) {
                    PAGView pAGView3 = this.pagLike;
                    if (pAGView3 != null) {
                        ViewExtensionsKt.gone(pAGView3);
                    }
                    ImageView imageView2 = this.ivLike;
                    if (imageView2 != null) {
                        ViewExtensionsKt.visible(imageView2);
                    }
                    ImageView imageView3 = this.ivLike;
                    if (imageView3 != null) {
                        ImageViewExtensionsKt.load(imageView3, fileFindFile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                } else {
                    ImageView imageView4 = this.ivLike;
                    if (imageView4 != null) {
                        imageView4.setImageResource(com.tmall.campus.community.R$drawable.ic_input_liked);
                    }
                }
            } else {
                ImageView imageView5 = this.ivLike;
                if (imageView5 != null) {
                    imageView5.setImageResource(com.tmall.campus.community.R$drawable.ic_input_liked);
                }
            }
            if (hex != null && !StringsKt__StringsJVMKt.isBlank(hex)) {
                TextView textView = this.tvLikeNum;
                if (textView != null) {
                    textView.setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, hex, 0, 2, null));
                }
            } else {
                TextView textView2 = this.tvLikeNum;
                if (textView2 != null) {
                    textView2.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_FF485E));
                }
            }
        } else {
            ImageView imageView6 = this.ivLike;
            if (imageView6 != null) {
                imageView6.setImageResource(R$drawable.ic_like);
            }
            TextView textView3 = this.tvLikeNum;
            if (textView3 != null) {
                textView3.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_666666));
            }
        }
        String praiseCount = data.getPraiseCount();
        if (Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0) == 0) {
            TextView textView4 = this.tvLikeNum;
            if (textView4 != null) {
                ViewExtensionsKt.gone(textView4);
                return;
            }
            return;
        }
        TextView textView5 = this.tvLikeNum;
        if (textView5 != null) {
            ViewExtensionsKt.visible(textView5);
        }
        TextView textView6 = this.tvLikeNum;
        if (textView6 == null) {
            return;
        }
        textView6.setText(data.getPraiseCount());
    }

    public final void bindAudioView(PostInfo.AudioMediaInfo audioMediaInfo) {
        String audioUrl;
        String duration;
        Double doubleOrNull;
        if (audioMediaInfo != null && (audioUrl = audioMediaInfo.getAudioUrl()) != null && !StringsKt__StringsJVMKt.isBlank(audioUrl)) {
            PostAudioView postAudioView = this.postAudioView;
            if (postAudioView != null) {
                ViewExtensionsKt.visible(postAudioView);
            }
            PostAudioView postAudioView2 = this.postAudioView;
            if (postAudioView2 != null) {
                postAudioView2.setAudioMediaInfo(audioMediaInfo);
            }
            PostInfo.AudioInfo audioInfo = audioMediaInfo.getAudioInfo();
            int iRoundToInt = (audioInfo == null || (duration = audioInfo.getDuration()) == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(duration)) == null) ? 0 : MathKt__MathJVMKt.roundToInt(doubleOrNull.doubleValue());
            PostAudioView postAudioView3 = this.postAudioView;
            if (postAudioView3 != null) {
                postAudioView3.setTimeOnly(iRoundToInt);
            }
            PostAudioView postAudioView4 = this.postAudioView;
            if (postAudioView4 != null) {
                postAudioView4.setOnPlayClickListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.VotePostView.bindAudioView.1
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
                        Logger.INSTANCE.viewClick("page_topic_detail", BlockEnum.POST_VOICE_PLAY.getBlock(), new Pair("postModel", JSON.toJSONString(VotePostView.this.postInfo)));
                    }
                });
                return;
            }
            return;
        }
        PostAudioView postAudioView5 = this.postAudioView;
        if (postAudioView5 != null) {
            ViewExtensionsKt.gone(postAudioView5);
        }
    }

    public final void navigateToPostDetail() {
        Request requestBuild = DRouter.build("/post/detail");
        PostInfo postInfo = this.postInfo;
        Request request = (Request) requestBuild.putExtra("postId", postInfo != null ? postInfo.getId() : null);
        PostInfo postInfo2 = this.postInfo;
        ((Request) ((Request) request.putExtra(AppManifest.OfflineResource.PRELOAD_STRATEGY, postInfo2 != null ? postInfo2.getPreload() : null)).putExtra("postInfo", this.postInfo)).start(getContext());
    }

    public final void showCover() {
        PostInfo postInfo = this.postInfo;
        List<PostInfo.MediaInfo> mediaList = postInfo != null ? postInfo.getMediaList() : null;
        List<PostInfo.MediaInfo> list = mediaList;
        if (list == null || list.isEmpty()) {
            ViewExtensionsKt.visible(this.ivPlaceHolder);
            ViewExtensionsKt.gone(this.ivCover);
            ViewExtensionsKt.gone(this.ivPlayIcon);
            return;
        }
        ViewExtensionsKt.gone(this.ivPlaceHolder);
        ViewExtensionsKt.visible(this.ivCover);
        PostInfo.MediaInfo mediaInfo = mediaList.get(0);
        String type = mediaInfo != null ? mediaInfo.getType() : null;
        PostInfo.MediaInfo mediaInfo2 = mediaList.get(0);
        String imgUrl = mediaInfo2 != null ? mediaInfo2.getImgUrl() : null;
        if (Intrinsics.areEqual(type, CommunitySourceType.VID.getType())) {
            ViewExtensionsKt.visible(this.ivPlayIcon);
        } else {
            ViewExtensionsKt.gone(this.ivPlayIcon);
        }
        if (imgUrl != null) {
            ImageViewExtensionsKt.load(this.ivCover, imgUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final void updateVoteButton() {
        Resource resource = Resource.INSTANCE;
        VotePostArgument votePostArgument = this.votePostArgument;
        String pageBgColor = votePostArgument != null ? votePostArgument.getPageBgColor() : null;
        VotePostUtils votePostUtils = VotePostUtils.INSTANCE;
        int iSafeParseColor = resource.safeParseColor(pageBgColor, votePostUtils.getDefaultColor());
        float margin50 = DimensionExtensionsKt.getMargin50();
        if (this.sourceType == VotePostViewSource.FEEDS) {
            if (votePostUtils.isVoteEnd(this.votePostArgument)) {
                TextView textView = this.tvButton;
                if (textView != null) {
                    textView.setPadding(DimensionExtensionsKt.getMargin21(), textView.getPaddingTop(), DimensionExtensionsKt.getMargin21(), textView.getPaddingBottom());
                    int alphaComponent = ColorUtils.setAlphaComponent(iSafeParseColor, ScanResult.TX_POWER_NOT_PRESENT);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(alphaComponent);
                    gradientDrawable.setCornerRadius(margin50);
                    textView.setBackground(gradientDrawable);
                    textView.setTextColor(resource.getColor(R$color.white));
                    textView.setText(Resource.getString(R$string.activity_end));
                    textView.setEnabled(false);
                    return;
                }
                return;
            }
            if (!votePostUtils.isVoteStart(this.votePostArgument)) {
                TextView textView2 = this.tvButton;
                if (textView2 != null) {
                    textView2.setPadding(DimensionExtensionsKt.getMargin21(), textView2.getPaddingTop(), DimensionExtensionsKt.getMargin21(), textView2.getPaddingBottom());
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(ColorUtils.setAlphaComponent(iSafeParseColor, ScanResult.TX_POWER_NOT_PRESENT));
                    gradientDrawable2.setCornerRadius(margin50);
                    textView2.setBackground(gradientDrawable2);
                    textView2.setTextColor(resource.getColor(R$color.white));
                    textView2.setText(Resource.getString(R$string.vote_not_start));
                    textView2.setEnabled(false);
                    return;
                }
                return;
            }
            if (!votePostUtils.isTicketsLeft(this.votePostArgument)) {
                TextView textView3 = this.tvButton;
                if (textView3 != null) {
                    textView3.setPadding(DimensionExtensionsKt.getMargin6(), textView3.getPaddingTop(), DimensionExtensionsKt.getMargin6(), textView3.getPaddingBottom());
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(-1);
                    gradientDrawable3.setStroke(MathKt__MathJVMKt.roundToInt(Resource.getDimens(R$dimen.dp_0_5)), iSafeParseColor);
                    gradientDrawable3.setCornerRadius(margin50);
                    textView3.setBackground(gradientDrawable3);
                    textView3.setTextColor(iSafeParseColor);
                    textView3.setText(Resource.getString(R$string.flower_exchange_vote));
                    textView3.setEnabled(true);
                    return;
                }
                return;
            }
            TextView textView4 = this.tvButton;
            if (textView4 != null) {
                textView4.setPadding(DimensionExtensionsKt.getMargin21(), textView4.getPaddingTop(), DimensionExtensionsKt.getMargin21(), textView4.getPaddingBottom());
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setColor(iSafeParseColor);
                gradientDrawable4.setCornerRadius(margin50);
                textView4.setBackground(gradientDrawable4);
                textView4.setTextColor(resource.getColor(R$color.white));
                textView4.setText(Resource.getString(R$string.vote));
                textView4.setEnabled(true);
                return;
            }
            return;
        }
        TextView textView5 = this.tvButton;
        if (textView5 != null) {
            textView5.setPadding(DimensionExtensionsKt.getMargin21(), textView5.getPaddingTop(), DimensionExtensionsKt.getMargin21(), textView5.getPaddingBottom());
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            gradientDrawable5.setColor(iSafeParseColor);
            gradientDrawable5.setCornerRadius(margin50);
            textView5.setBackground(gradientDrawable5);
            textView5.setTextColor(resource.getColor(R$color.white));
            textView5.setText(Resource.getString(R$string.vote));
            textView5.setEnabled(true);
        }
    }
}
