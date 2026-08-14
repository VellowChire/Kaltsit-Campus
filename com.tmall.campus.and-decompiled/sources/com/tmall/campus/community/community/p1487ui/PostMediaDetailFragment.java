package com.tmall.campus.community.community.p1487ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.C15747R;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.adapter.PicturePreviewAdapter;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;
import com.luck.picture.lib.magical.MagicalView;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.p1574uc.crashsdk.export.LogType;
import com.p1574uc.webview.export.extension.UCExtension;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.p1487ui.PostMediaDetailFragment;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.p1489ui.CommentAddEvent;
import com.tmall.campus.community.post.p1489ui.CommentHelper;
import com.tmall.campus.community.post.p1489ui.PostDetailActivity;
import com.tmall.campus.community.post.p1489ui.PostDetailBottomFragment;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.CommunityFirstLikeUtil;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.CommunityResManager;
import com.tmall.campus.p1499ui.widget.community.CommunityUIExtensionsKt;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.PostShareHelper;
import com.tmall.campus.p1499ui.widget.dialog.PAGAnimationDialog;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.p1499ui.widget.dialog.ShareAndReportBottomDialog;
import com.tmall.campus.photoselector.GlideEngine;
import com.tmall.campus.photoselector.previewphoto.CustomMagicalView;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewFragment;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder;
import com.tmall.campus.player.VideoPlayerEngine;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PostMediaDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b \u0018\u0000 t2\u00020\u00012\u00020\u0002:\u0001tB\u0005¢\u0006\u0002\u0010\u0003J\n\u0010H\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010I\u001a\u00020JH\u0002J\b\u0010K\u001a\u00020JH\u0002J\b\u0010L\u001a\u00020JH\u0002J\b\u0010M\u001a\u00020JH\u0002J\b\u0010N\u001a\u00020JH\u0002J\u0010\u0010O\u001a\u00020J2\u0006\u0010P\u001a\u00020\rH\u0002J\u0012\u0010Q\u001a\u00020J2\b\b\u0002\u0010R\u001a\u00020\u001cH\u0002J\u0012\u0010S\u001a\u00020J2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010V\u001a\u00020JH\u0016J\b\u0010W\u001a\u00020JH\u0016J\u001a\u0010X\u001a\u00020J2\u0006\u0010P\u001a\u00020\r2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0010\u0010Y\u001a\u00020J2\u0006\u00100\u001a\u000201H\u0002J\b\u0010Z\u001a\u00020JH\u0002J\b\u0010[\u001a\u00020JH\u0002J\b\u0010\\\u001a\u00020JH\u0002J\b\u0010]\u001a\u00020JH\u0002J\b\u0010^\u001a\u00020JH\u0003J\b\u0010_\u001a\u00020JH\u0003J\b\u0010`\u001a\u00020JH\u0002J\b\u0010a\u001a\u00020JH\u0002J\u0010\u0010b\u001a\u00020J2\u0006\u0010c\u001a\u000201H\u0002J\u0010\u0010d\u001a\u00020J2\u0006\u0010e\u001a\u00020\u001aH\u0002J\b\u0010f\u001a\u00020JH\u0002J\b\u0010g\u001a\u00020JH\u0002J\u0012\u0010h\u001a\u00020J2\b\u0010c\u001a\u0004\u0018\u000101H\u0002J\u0010\u0010i\u001a\u00020J2\u0006\u0010j\u001a\u00020\u001aH\u0002J\b\u0010k\u001a\u00020JH\u0002J\u0018\u0010l\u001a\u00020J2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010m\u001a\u00020\u001aH\u0016J\u0010\u0010n\u001a\u00020J2\u0006\u0010o\u001a\u00020\u001cH\u0002J\u0010\u0010p\u001a\u00020J2\u0006\u0010q\u001a\u00020\u001cH\u0002J\u0010\u0010r\u001a\u00020J2\u0006\u0010c\u001a\u000201H\u0002J\u0010\u0010s\u001a\u00020J2\u0006\u0010c\u001a\u000201H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n 3*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010>\u001a\u0004\u0018\u00010?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u000b\u001a\u0004\b@\u0010AR\u001b\u0010C\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\u000b\u001a\u0004\bE\u0010F¨\u0006u"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/PostMediaDetailFragment;", "Lcom/tmall/campus/photoselector/previewphoto/CustomPreviewFragment;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "animDuration", "", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "Lkotlin/Lazy;", "clAttention", "Landroid/view/View;", "clBottom", "collapsedHeight", "", "currentY", "", "detailContainer", "Landroid/widget/FrameLayout;", "detailFragment", "Lcom/tmall/campus/community/post/ui/PostDetailBottomFragment;", "etComment", "Landroid/widget/EditText;", "havanaId", "", "isDetailShowing", "", "isDragging", "isSwipeGestureEnabled", "ivAvatar", "Landroid/widget/ImageView;", "ivBack", "ivGender", "ivLike", "ivMore", "ivOfficialAuth", "llComment", "Landroid/widget/LinearLayout;", "llFlower", "llLike", "magical", "Lcom/luck/picture/lib/magical/MagicalView;", "originalMagicalHeight", "pagLike", "Lorg/libpag/PAGView;", "postId", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "source", "kotlin.jvm.PlatformType", "startY", "swipeThreshold", "tvAttention", "Landroid/widget/TextView;", "tvCommentNum", "tvFlowerNum", "tvLikeNum", "tvNickName", "tvPostContent", "tvSchool", "userCenter", "Lcom/tmall/campus/route/IUserCenter;", "getUserCenter", "()Lcom/tmall/campus/route/IUserCenter;", "userCenter$delegate", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "getFragmentTag", "handleAttentionClick", "", "handleAvatarClick", "handlePostContentClick", "hideDetailFragment", "initBackPress", "initView", "view", "likePost", "isDoubleClick", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onPause, "onResume", "onViewCreated", "playLikePag", "registerDataChange", "registerListeners", "sendFlower", "setStatusBar", "setupDetailContainerTouchListener", "setupMagicalTouchListener", "showDetailFragment", "showShareAndReportDialog", "updateAttentionStatus", "data", "updateAttentionView", "status", "updateCommentNum", "updateCommentStatus", "updateData", "updateFlowerNum", "num", "updateFlowerStatus", "updateFollowView", "followStatus", "updateLikeNum", "like", "updateLikeStatus", "isClick", "updatePostContent", "updateUserInfo", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostMediaDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostMediaDetailFragment.kt\ncom/tmall/campus/community/community/ui/PostMediaDetailFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n66#2,4:1011\n38#2:1015\n54#2:1016\n73#2:1017\n1#3:1018\n*S KotlinDebug\n*F\n+ 1 PostMediaDetailFragment.kt\ncom/tmall/campus/community/community/ui/PostMediaDetailFragment\n*L\n443#1:1011,4\n443#1:1015\n443#1:1016\n443#1:1017\n*E\n"})
public final class PostMediaDetailFragment extends CustomPreviewFragment implements AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public View clAttention;
    public View clBottom;
    public float currentY;
    public FrameLayout detailContainer;

    @Nullable
    public PostDetailBottomFragment detailFragment;
    public EditText etComment;

    @Nullable
    public String havanaId;
    public boolean isDetailShowing;
    public boolean isDragging;
    public boolean isSwipeGestureEnabled;
    public ImageView ivAvatar;
    public View ivBack;
    public ImageView ivGender;
    public ImageView ivLike;
    public View ivMore;
    public ImageView ivOfficialAuth;
    public LinearLayout llComment;
    public LinearLayout llFlower;
    public LinearLayout llLike;
    public MagicalView magical;
    public int originalMagicalHeight;
    public PAGView pagLike;

    @Nullable
    public String postId;

    @Nullable
    public PostInfo postInfo;
    public float startY;
    public TextView tvAttention;
    public TextView tvCommentNum;
    public TextView tvFlowerNum;
    public TextView tvLikeNum;
    public TextView tvNickName;
    public TextView tvPostContent;
    public TextView tvSchool;
    public final String source = PostMediaDetailFragment.class.getSimpleName();

    /* JADX INFO: renamed from: userCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy userCenter = LazyKt__LazyJVMKt.lazy(new Function0<IUserCenter>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$userCenter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IUserCenter invoke() {
            return (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostViewModel invoke() {
            return (PostViewModel) new ViewModelProvider(this.this$0).get(PostViewModel.class);
        }
    });

    /* JADX INFO: renamed from: attentionManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$attentionManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final AttentionManager invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return new AttentionManager(activity, this.this$0);
            }
            return null;
        }
    });
    public final int collapsedHeight = (int) Resource.getDimens(R$dimen.dp_200);
    public final long animDuration = 200;
    public final int swipeThreshold = (int) Resource.getDimens(R$dimen.dp_150);

    /* JADX INFO: Access modifiers changed from: private */
    public final IUserCenter getUserCenter() {
        return (IUserCenter) this.userCenter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    private final AttentionManager getAttentionManager() {
        return (AttentionManager) this.attentionManager.getValue();
    }

    /* JADX INFO: compiled from: PostMediaDetailFragment.kt */
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/PostMediaDetailFragment$Companion;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "position", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "Lkotlin/collections/ArrayList;", "mediaList", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "", "newInstance", "(Landroid/content/Context;ILjava/util/ArrayList;Lcom/tmall/campus/ui/bean/PostInfo;)V", "Lcom/tmall/campus/community/community/ui/PostMediaDetailFragment;", "createFragment", "(Lcom/tmall/campus/ui/bean/PostInfo;)Lcom/tmall/campus/community/community/ui/PostMediaDetailFragment;", "", "LIKE_POST_PAG", "Ljava/lang/String;", "POST_INFO", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nPostMediaDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostMediaDetailFragment.kt\ncom/tmall/campus/community/community/ui/PostMediaDetailFragment$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1010:1\n1549#2:1011\n1620#2,3:1012\n*S KotlinDebug\n*F\n+ 1 PostMediaDetailFragment.kt\ncom/tmall/campus/community/community/ui/PostMediaDetailFragment$Companion\n*L\n160#1:1011\n160#1:1012,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void newInstance(@NotNull Context context, int position, @NotNull ArrayList<LocalMedia> mediaList, @Nullable final PostInfo postInfo) {
            Activity top2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mediaList, "mediaList");
            if (context instanceof Activity) {
                top2 = (Activity) context;
            } else {
                top2 = ActivityStack.INSTANCE.getTop();
            }
            if (top2 == null) {
                return;
            }
            PictureSelector.create(top2).openPreview().isPreviewFullScreenMode(false).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).setVideoPlayerEngine(new VideoPlayerEngine()).isAutoVideoPlay(true).isLoopAutoVideoPlay(true).isVideoPauseResumePlay(true).setInjectLayoutResourceListener(new OnInjectLayoutResourceListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$Companion$$ExternalSyntheticLambda0
                @Override // com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener
                public final int getLayoutResourceId(Context context2, int i) {
                    return PostMediaDetailFragment.Companion.newInstance$lambda$3(context2, i);
                }
            }).setInjectActivityPreviewFragment(new OnInjectActivityPreviewListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$Companion$$ExternalSyntheticLambda1
                @Override // com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener
                public final PictureSelectorPreviewFragment onInjectPreviewFragment() {
                    return PostMediaDetailFragment.Companion.newInstance$lambda$4(postInfo);
                }
            }).startActivityPreview(position, false, mediaList);
        }

        public static final int newInstance$lambda$3(Context context, int i) {
            if (i == 2) {
                return R$layout.fragment_post_pic_detail;
            }
            return 0;
        }

        public static final PictureSelectorPreviewFragment newInstance$lambda$4(PostInfo postInfo) {
            return PostMediaDetailFragment.INSTANCE.createFragment(postInfo);
        }

        public final PostMediaDetailFragment createFragment(PostInfo postInfo) {
            PostMediaDetailFragment postMediaDetailFragment = new PostMediaDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("post_info", postInfo);
            postMediaDetailFragment.setArguments(bundle);
            return postMediaDetailFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        PostInfo postInfoCopy;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("post_info");
            PostInfo postInfo = serializable instanceof PostInfo ? (PostInfo) serializable : null;
            if (postInfo != null) {
                postInfoCopy = postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : null, (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null);
            } else {
                postInfoCopy = null;
            }
            this.postInfo = postInfoCopy;
        }
        PostInfo postInfo2 = this.postInfo;
        this.postId = postInfo2 != null ? postInfo2.getId() : null;
    }

    @Override // com.luck.picture.lib.PictureSelectorPreviewFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PicturePreviewAdapter picturePreviewAdapter = this.viewPageAdapter;
        BasePreviewHolder currentHolder = picturePreviewAdapter != null ? picturePreviewAdapter.getCurrentHolder(this.viewPager.getCurrentItem()) : null;
        CustomPreviewVideoHolder customPreviewVideoHolder = currentHolder instanceof CustomPreviewVideoHolder ? (CustomPreviewVideoHolder) currentHolder : null;
        if (customPreviewVideoHolder != null) {
            customPreviewVideoHolder.onPause();
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorPreviewFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        PicturePreviewAdapter picturePreviewAdapter = this.viewPageAdapter;
        BasePreviewHolder currentHolder = picturePreviewAdapter != null ? picturePreviewAdapter.getCurrentHolder(this.viewPager.getCurrentItem()) : null;
        CustomPreviewVideoHolder customPreviewVideoHolder = currentHolder instanceof CustomPreviewVideoHolder ? (CustomPreviewVideoHolder) currentHolder : null;
        if (customPreviewVideoHolder != null) {
            customPreviewVideoHolder.startPlay();
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorPreviewFragment, com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        PAGView pAGView = this.pagLike;
        PAGView pAGView2 = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView = null;
        }
        pAGView.setPath("assets://pag/big_post_like.pag");
        PAGView pAGView3 = this.pagLike;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
        } else {
            pAGView2 = pAGView3;
        }
        pAGView2.setRepeatCount(1);
        setStatusBar();
        initBackPress();
    }

    private final void initView(View view) {
        View viewFindViewById = view.findViewById(R$id.magical);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.magical = (MagicalView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.cl_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clBottom = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.detail_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.detailContainer = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.pag_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.pagLike = (PAGView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.ll_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.llComment = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.ll_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.llFlower = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.ll_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.llLike = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_comment_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvCommentNum = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.tv_like_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvLikeNum = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R$id.tv_flower_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvFlowerNum = (TextView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R$id.et_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.etComment = (EditText) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(R$id.iv_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.ivLike = (ImageView) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(R$id.iv_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.ivMore = viewFindViewById13;
        View viewFindViewById14 = view.findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.ivBack = viewFindViewById14;
        View viewFindViewById15 = view.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById15;
        View viewFindViewById16 = view.findViewById(R$id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.ivGender = (ImageView) viewFindViewById16;
        View viewFindViewById17 = view.findViewById(R$id.tv_nick_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvNickName = (TextView) viewFindViewById17;
        View viewFindViewById18 = view.findViewById(R$id.tv_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.tvSchool = (TextView) viewFindViewById18;
        View viewFindViewById19 = view.findViewById(R$id.iv_official_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivOfficialAuth = (ImageView) viewFindViewById19;
        View viewFindViewById20 = view.findViewById(R$id.cl_attention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.clAttention = viewFindViewById20;
        View viewFindViewById21 = view.findViewById(R$id.tv_attention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.tvAttention = (TextView) viewFindViewById21;
        View viewFindViewById22 = view.findViewById(R$id.tv_post_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.tvPostContent = (TextView) viewFindViewById22;
        if (this.mData.size() > 1) {
            PreviewTitleBar titleBar = this.titleBar;
            Intrinsics.checkNotNullExpressionValue(titleBar, "titleBar");
            ViewExtensionsKt.visible(titleBar);
        } else {
            PreviewTitleBar titleBar2 = this.titleBar;
            Intrinsics.checkNotNullExpressionValue(titleBar2, "titleBar");
            ViewExtensionsKt.invisible(titleBar2);
        }
        registerDataChange();
        registerListeners();
        updateData(this.postInfo);
        setupMagicalTouchListener();
    }

    private final void registerDataChange() {
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentAddEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostMediaDetailFragment.registerDataChange$lambda$3(this.f$0, (CommentAddEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPostEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostMediaDetailFragment.registerDataChange$lambda$4(this.f$0, (CommentPostEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus busM78653on = liveEventBus.m78653on(AttentionEvent.class);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on, viewLifecycleOwner, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostMediaDetailFragment.registerDataChange$lambda$5(this.f$0, (AttentionEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus busM78653on2 = liveEventBus.m78653on(LikePostEvent.class);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on2, viewLifecycleOwner2, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostMediaDetailFragment.registerDataChange$lambda$7(this.f$0, (LikePostEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus busM78653on3 = liveEventBus.m78653on(FlowerRankInfoEvent.class);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on3, viewLifecycleOwner3, null, false, new Observer() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostMediaDetailFragment.registerDataChange$lambda$8(this.f$0, (FlowerRankInfoEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerDataChange$lambda$3(PostMediaDetailFragment this$0, CommentAddEvent commentAddEvent) {
        String commentCount;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PostDetailActivity.Companion companion = PostDetailActivity.INSTANCE;
        if (companion.isPlusCommentNum()) {
            companion.setPlusCommentNum(false);
        } else {
            this$0.updateCommentNum();
        }
        this$0.updateCommentStatus();
        PostInfo postInfo = this$0.postInfo;
        long jMax = Math.max(0L, (postInfo == null || (commentCount = postInfo.getCommentCount()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentCount)) == null) ? 0L : longOrNull.longValue());
        String str = this$0.postId;
        if (str != null) {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPostEvent(str, String.valueOf(jMax)), false, false, 4, null);
        }
    }

    public static final void registerDataChange$lambda$4(PostMediaDetailFragment this$0, CommentPostEvent commentPostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(commentPostEvent.getId(), this$0.postId)) {
            PostInfo postInfo = this$0.postInfo;
            if (postInfo != null) {
                postInfo.setCommentCount(commentPostEvent.getCommentCount());
            }
            this$0.updateCommentStatus();
        }
    }

    public static final void registerDataChange$lambda$5(PostMediaDetailFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PostInfo postInfo = this$0.postInfo;
        if (postInfo == null) {
            return;
        }
        this$0.updateAttentionStatus(postInfo);
    }

    public static final void registerDataChange$lambda$7(PostMediaDetailFragment this$0, LikePostEvent likePostEvent) {
        PostInfo postInfo;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.source, likePostEvent.getSource()) || (postInfo = this$0.postInfo) == null || !Intrinsics.areEqual(postInfo.getId(), likePostEvent.getId())) {
            return;
        }
        postInfo.setPraise(String.valueOf(likePostEvent.isPraise()));
        postInfo.setPraiseCount(likePostEvent.getPraiseCount());
        this$0.updateLikeStatus(false);
    }

    public static final void registerDataChange$lambda$8(PostMediaDetailFragment this$0, FlowerRankInfoEvent flowerRankInfoEvent) {
        FlowerRankInfo flowerRankInfo;
        String totalGivePoint;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String postId = flowerRankInfoEvent.getPostId();
        PostInfo postInfo = this$0.postInfo;
        TextView textView = null;
        if (!Intrinsics.areEqual(postId, postInfo != null ? postInfo.getId() : null) || (flowerRankInfo = flowerRankInfoEvent.getFlowerRankInfo()) == null || (totalGivePoint = flowerRankInfo.getTotalGivePoint()) == null) {
            return;
        }
        TextView textView2 = this$0.tvFlowerNum;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowerNum");
        } else {
            textView = textView2;
        }
        textView.setText(totalGivePoint);
        this$0.updateFlowerNum(totalGivePoint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void registerListeners() {
        String str;
        EditText editText;
        View view = this.ivBack;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.1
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
                FragmentActivity activity = PostMediaDetailFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        View view2 = this.ivMore;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMore");
            view2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.2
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
                PostMediaDetailFragment.this.showShareAndReportDialog();
            }
        });
        LinearLayout linearLayout = this.llLike;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llLike");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.3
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
                PostMediaDetailFragment.likePost$default(PostMediaDetailFragment.this, false, 1, null);
            }
        });
        LinearLayout linearLayout2 = this.llComment;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llComment");
            linearLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.4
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
                PostMediaDetailFragment.this.handlePostContentClick();
            }
        });
        LinearLayout linearLayout3 = this.llFlower;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFlower");
            linearLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout3, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.5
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
                PostMediaDetailFragment.this.sendFlower();
            }
        });
        View view3 = this.clAttention;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAttention");
            view3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view3, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.6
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
                PostMediaDetailFragment.this.handleAttentionClick();
            }
        });
        ImageView imageView = this.ivAvatar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.7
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
                PostMediaDetailFragment.this.handleAvatarClick();
            }
        });
        TextView textView = this.tvPostContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPostContent");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.8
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
                PostMediaDetailFragment.this.handlePostContentClick();
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null && (str = this.postId) != null) {
            CommentHelper commentHelper = new CommentHelper(activity, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            EditText editText2 = this.etComment;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etComment");
                editText = null;
            } else {
                editText = editText2;
            }
            CommentHelper.handleInputClick$default(commentHelper, editText, str, null, 4, null);
        }
        PicturePreviewAdapter picturePreviewAdapter = this.viewPageAdapter;
        CustomPreviewAdapter customPreviewAdapter = picturePreviewAdapter instanceof CustomPreviewAdapter ? (CustomPreviewAdapter) picturePreviewAdapter : null;
        if (customPreviewAdapter != null) {
            customPreviewAdapter.setOnSeekBarStateListener(new CustomPreviewVideoHolder.OnSeekBarStateListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.10
                @Override // com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.OnSeekBarStateListener
                public void onSeekStart() {
                    View view4 = PostMediaDetailFragment.this.clBottom;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clBottom");
                        view4 = null;
                    }
                    ViewExtensionsKt.gone(view4);
                }

                @Override // com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.OnSeekBarStateListener
                public void onSeekEnd() {
                    if (PostMediaDetailFragment.this.postInfo != null) {
                        View view4 = PostMediaDetailFragment.this.clBottom;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clBottom");
                            view4 = null;
                        }
                        ViewExtensionsKt.visible(view4);
                    }
                }
            });
        }
        PicturePreviewAdapter picturePreviewAdapter2 = this.viewPageAdapter;
        CustomPreviewAdapter customPreviewAdapter2 = picturePreviewAdapter2 instanceof CustomPreviewAdapter ? (CustomPreviewAdapter) picturePreviewAdapter2 : null;
        if (customPreviewAdapter2 != null) {
            customPreviewAdapter2.setOnPreviewEventListener(new BasePreviewHolder.OnPreviewEventListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.registerListeners.11
                @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.OnPreviewEventListener
                public void onPreviewVideoTitle(@Nullable String title) {
                }

                @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.OnPreviewEventListener
                public void onLongPressDownload(@Nullable LocalMedia media) {
                    PostMediaDetailFragment.this.showShareAndReportDialog();
                }

                @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.OnPreviewEventListener
                public void onBackPressed() {
                    FragmentActivity activity2 = PostMediaDetailFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareAndReportDialog() {
        if (FragmentExtensionsKt.isAlive(this)) {
            PostInfo postInfo = this.postInfo;
            boolean zIsPublic = postInfo != null ? postInfo.isPublic() : false;
            PostInfo postInfo2 = this.postInfo;
            final ShareAndReportBottomDialog shareAndReportBottomDialogNewInstance = ShareAndReportBottomDialog.INSTANCE.newInstance(zIsPublic, !((postInfo2 != null ? postInfo2.getPaidContent() : null) != null), true);
            shareAndReportBottomDialogNewInstance.setOnShareListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$showShareAndReportDialog$1$1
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
                    FragmentActivity activity;
                    PostInfo postInfo3 = this.this$0.postInfo;
                    if (postInfo3 == null || (activity = shareAndReportBottomDialogNewInstance.getActivity()) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(activity);
                    new PostShareHelper(activity, postInfo3).onSharePost();
                }
            });
            shareAndReportBottomDialogNewInstance.setOnReportListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$showShareAndReportDialog$1$2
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
                    PostUserInfo user;
                    FragmentActivity activity = shareAndReportBottomDialogNewInstance.getActivity();
                    if (activity != null) {
                        PostMediaDetailFragment postMediaDetailFragment = this;
                        PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                        PostInfo postInfo3 = postMediaDetailFragment.postInfo;
                        postDetailUtils.reportUserPost(activity, (postInfo3 == null || (user = postInfo3.getUser()) == null) ? null : user.getId(), postMediaDetailFragment.postId);
                    }
                }
            });
            shareAndReportBottomDialogNewInstance.setOnSendFlowerListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$showShareAndReportDialog$1$3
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
                    this.this$0.sendFlower();
                    Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.PAGEDETAIL_SEND_FLOWER.getBlock(), null, 4, null);
                }
            });
            shareAndReportBottomDialogNewInstance.setOnSaveListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$showShareAndReportDialog$1$4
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
                    String path;
                    ArrayList arrayList = ((PictureSelectorPreviewFragment) this.this$0).mData;
                    Intrinsics.checkNotNullExpressionValue(arrayList, "access$getMData$p$s-18604571(...)");
                    ViewPager2 viewPager2 = ((PictureSelectorPreviewFragment) this.this$0).viewPager;
                    LocalMedia localMedia = (LocalMedia) CollectionsKt___CollectionsKt.getOrNull(arrayList, viewPager2 != null ? viewPager2.getCurrentItem() : 0);
                    if (localMedia == null || (path = localMedia.getPath()) == null) {
                        return;
                    }
                    ShareAndReportBottomDialog shareAndReportBottomDialog = shareAndReportBottomDialogNewInstance;
                    new ImageDownloader(shareAndReportBottomDialog.getActivity(), shareAndReportBottomDialog.getParentFragmentManager()).downloadImage(path);
                }
            });
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            shareAndReportBottomDialogNewInstance.show(childFragmentManager, "ShareAndReportBottomDialog");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setupMagicalTouchListener() {
        MagicalView magicalView = this.magical;
        MagicalView magicalView2 = null;
        if (magicalView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
            magicalView = null;
        }
        if (!ViewCompat.isLaidOut(magicalView) || magicalView.isLayoutRequested()) {
            magicalView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$setupMagicalTouchListener$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(@NotNull View view, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    PostMediaDetailFragment postMediaDetailFragment = this.this$0;
                    MagicalView magicalView3 = postMediaDetailFragment.magical;
                    if (magicalView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("magical");
                        magicalView3 = null;
                    }
                    postMediaDetailFragment.originalMagicalHeight = magicalView3.getHeight();
                }
            });
        } else {
            MagicalView magicalView3 = this.magical;
            if (magicalView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magical");
                magicalView3 = null;
            }
            this.originalMagicalHeight = magicalView3.getHeight();
        }
        MagicalView magicalView4 = this.magical;
        if (magicalView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
        } else {
            magicalView2 = magicalView4;
        }
        magicalView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PostMediaDetailFragment.setupMagicalTouchListener$lambda$13(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean setupMagicalTouchListener$lambda$13(PostMediaDetailFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 0 || !this$0.isDetailShowing) {
            return false;
        }
        this$0.hideDetailFragment();
        return true;
    }

    @Override // com.tmall.campus.photoselector.previewphoto.CustomPreviewFragment, com.luck.picture.lib.PictureSelectorPreviewFragment, com.luck.picture.lib.basic.PictureCommonFragment
    @Nullable
    public String getFragmentTag() {
        return PostMediaDetailFragment.class.getSimpleName();
    }

    private final void setStatusBar() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil.setTranslucentStatus(activity);
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, false);
        }
    }

    private final void updateData(PostInfo data) {
        View view = null;
        if (data == null) {
            View view2 = this.clBottom;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clBottom");
                view2 = null;
            }
            ViewExtensionsKt.gone(view2);
            View view3 = this.ivMore;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMore");
            } else {
                view = view3;
            }
            ViewExtensionsKt.gone(view);
            return;
        }
        this.postInfo = data;
        PostUserInfo user = data.getUser();
        this.havanaId = user != null ? user.getId() : null;
        PAGView pAGView = this.pagLike;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
        } else {
            view = pAGView;
        }
        ViewExtensionsKt.gone(view);
        updateLikeStatus(false);
        updateCommentStatus();
        updateFlowerStatus();
        updateUserInfo(data);
        updatePostContent(data);
        updateAttentionStatus(data);
        if (this.detailFragment == null) {
            this.detailFragment = PostDetailBottomFragment.INSTANCE.newInstance(this.postInfo);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            int i = R$id.detail_container;
            PostDetailBottomFragment postDetailBottomFragment = this.detailFragment;
            if (postDetailBottomFragment == null) {
                return;
            }
            FragmentTransaction fragmentTransactionAdd = fragmentTransactionBeginTransaction.add(i, postDetailBottomFragment);
            PostDetailBottomFragment postDetailBottomFragment2 = this.detailFragment;
            if (postDetailBottomFragment2 == null) {
                return;
            }
            fragmentTransactionAdd.hide(postDetailBottomFragment2).commitAllowingStateLoss();
            setupDetailContainerTouchListener();
        }
    }

    public final void updateUserInfo(PostInfo data) {
        ImageView imageView;
        String socialAuthType;
        ImageView imageView2;
        PostUserInfo user = data.getUser();
        if (user != null) {
            String avatarUrl = user.getAvatarUrl();
            String avatarUrl2 = user.getAvatarUrl();
            ImageView imageView3 = null;
            if (!(!(avatarUrl2 == null || StringsKt__StringsJVMKt.isBlank(avatarUrl2)))) {
                avatarUrl = null;
            }
            if (avatarUrl == null) {
                IUserCenter userCenter = getUserCenter();
                avatarUrl = userCenter != null ? userCenter.getDefaultAvatar() : null;
                if (avatarUrl == null) {
                    avatarUrl = "";
                }
            }
            String str = avatarUrl;
            ImageView imageView4 = this.ivAvatar;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView = null;
            } else {
                imageView = imageView4;
            }
            ImageViewExtensionsKt.load(imageView, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_0_5), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String campusNickName = user.getCampusNickName();
            if (campusNickName != null) {
                TextView textView = this.tvNickName;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
                    textView = null;
                }
                textView.setText(campusNickName);
            }
            TextView textView2 = this.tvNickName;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
                textView2 = null;
            }
            TextViewExtensionsKt.applyVipNicknameStyle(textView2, user.getVipType());
            if (Intrinsics.areEqual(user.getSocialAuthStatus(), AuthStatus.AUTHENTICATED.getValue()) && (socialAuthType = user.getSocialAuthType()) != null && !StringsKt__StringsJVMKt.isBlank(socialAuthType)) {
                ImageView imageView5 = this.ivOfficialAuth;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView5 = null;
                }
                ViewExtensionsKt.visible(imageView5);
                SocialAuthMarkUtil socialAuthMarkUtil = SocialAuthMarkUtil.INSTANCE;
                ImageView imageView6 = this.ivOfficialAuth;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView2 = null;
                } else {
                    imageView2 = imageView6;
                }
                SocialAuthMarkUtil.setImageConfig$default(socialAuthMarkUtil, imageView2, user.getSocialAuthType(), false, 4, null);
            } else {
                ImageView imageView7 = this.ivOfficialAuth;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivOfficialAuth");
                    imageView7 = null;
                }
                ViewExtensionsKt.gone(imageView7);
            }
            String campusName = user.getCampusName();
            if (campusName == null || StringsKt__StringsJVMKt.isBlank(campusName)) {
                TextView textView3 = this.tvSchool;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView3 = null;
                }
                ViewExtensionsKt.gone(textView3);
            } else {
                TextView textView4 = this.tvSchool;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView4 = null;
                }
                ViewExtensionsKt.visible(textView4);
                TextView textView5 = this.tvSchool;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSchool");
                    textView5 = null;
                }
                textView5.setText(user.getCampusName());
            }
            String sex = user.getSex();
            if (Intrinsics.areEqual(sex, "0")) {
                ImageView imageView8 = this.ivGender;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView8 = null;
                }
                ViewExtensionsKt.visible(imageView8);
                ImageView imageView9 = this.ivGender;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                } else {
                    imageView3 = imageView9;
                }
                imageView3.setImageResource(R$drawable.ic_gender_woman);
                return;
            }
            if (Intrinsics.areEqual(sex, "1")) {
                ImageView imageView10 = this.ivGender;
                if (imageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                    imageView10 = null;
                }
                ViewExtensionsKt.visible(imageView10);
                ImageView imageView11 = this.ivGender;
                if (imageView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGender");
                } else {
                    imageView3 = imageView11;
                }
                imageView3.setImageResource(R$drawable.ic_gender_man);
                return;
            }
            ImageView imageView12 = this.ivGender;
            if (imageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivGender");
            } else {
                imageView3 = imageView12;
            }
            ViewExtensionsKt.gone(imageView3);
        }
    }

    public final void updatePostContent(PostInfo data) {
        TextView textView = this.tvPostContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPostContent");
            textView = null;
        }
        TextView textView2 = textView;
        Context context = getContext();
        if (context == null) {
            return;
        }
        CommunityUIExtensionsKt.setPostContent(textView2, context, data, FindPartnerSource.MEDIA_PREVIEW, null, R$color.white, -1);
    }

    public final void updateAttentionStatus(PostInfo data) {
        Unit unit;
        String followedStatus;
        String strIsOneself = data.isOneself();
        View view = null;
        if (strIsOneself != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.FALSE)) {
            View view2 = this.clAttention;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view2 = null;
            }
            ViewExtensionsKt.visible(view2);
            PostUserInfo user = data.getUser();
            if (user == null || (followedStatus = user.getFollowedStatus()) == null) {
                unit = null;
            } else {
                updateAttentionView(followedStatus);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                View view3 = this.clAttention;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                } else {
                    view = view3;
                }
                ViewExtensionsKt.gone(view);
                return;
            }
            return;
        }
        View view4 = this.clAttention;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAttention");
        } else {
            view = view4;
        }
        ViewExtensionsKt.gone(view);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PostMediaDetailFragment$updateAttentionView$1 */
    /* JADX INFO: compiled from: PostMediaDetailFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PostMediaDetailFragment$updateAttentionView$1", m86453f = "PostMediaDetailFragment.kt", m86454i = {}, m86455l = {573}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216641(Continuation<? super C216641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostMediaDetailFragment.this.new C216641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            View view;
            View view2;
            TextView textView;
            TextView textView2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            TextView textView3 = null;
            View view3 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IUserCenter userCenter = PostMediaDetailFragment.this.getUserCenter();
                if (userCenter != null) {
                    this.label = 1;
                    obj = userCenter.isLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                view = PostMediaDetailFragment.this.clAttention;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    view = null;
                }
                ViewExtensionsKt.visible(view);
                view2 = PostMediaDetailFragment.this.clAttention;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                    view2 = null;
                }
                Resource resource = Resource.INSTANCE;
                view2.setBackground(resource.getDrawable(R$drawable.bg_btn_post_selected));
                textView = PostMediaDetailFragment.this.tvAttention;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                    textView = null;
                }
                textView.setText(Resource.getString(R$string.post_attention));
                textView2 = PostMediaDetailFragment.this.tvAttention;
                if (textView2 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                } else {
                    textView3 = textView2;
                }
                textView3.setTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.white));
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                View view4 = PostMediaDetailFragment.this.clAttention;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                } else {
                    view3 = view4;
                }
                ViewExtensionsKt.gone(view3);
                return Unit.INSTANCE;
            }
            view = PostMediaDetailFragment.this.clAttention;
            if (view == null) {
            }
            ViewExtensionsKt.visible(view);
            view2 = PostMediaDetailFragment.this.clAttention;
            if (view2 == null) {
            }
            Resource resource2 = Resource.INSTANCE;
            view2.setBackground(resource2.getDrawable(R$drawable.bg_btn_post_selected));
            textView = PostMediaDetailFragment.this.tvAttention;
            if (textView == null) {
            }
            textView.setText(Resource.getString(R$string.post_attention));
            textView2 = PostMediaDetailFragment.this.tvAttention;
            if (textView2 != null) {
            }
            textView3.setTextColor(resource2.getColor(com.tmall.campus.p1499ui.R$color.white));
            return Unit.INSTANCE;
        }
    }

    private final void updateAttentionView(String status) {
        TextView textView = null;
        if (Intrinsics.areEqual(status, FollowStatus.UNKNOWN.getStatus())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C216641(null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FOLLOWED.getStatus())) {
            View view = this.clAttention;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view = null;
            }
            ViewExtensionsKt.visible(view);
            View view2 = this.clAttention;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view2 = null;
            }
            Resource resource = Resource.INSTANCE;
            view2.setBackground(resource.getDrawable(com.tmall.campus.community.R$drawable.bg_message_action_btn));
            TextView textView2 = this.tvAttention;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView2 = null;
            }
            textView2.setText(Resource.getString(R$string.post_attentioned));
            TextView textView3 = this.tvAttention;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView3;
            }
            textView.setTextColor(resource.getColor(C15747R.color.ps_color_66));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.UNFOLLOW.getStatus())) {
            View view3 = this.clAttention;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view3 = null;
            }
            ViewExtensionsKt.visible(view3);
            View view4 = this.clAttention;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view4 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            view4.setBackground(resource2.getDrawable(R$drawable.bg_btn_post_selected));
            TextView textView4 = this.tvAttention;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView4 = null;
            }
            textView4.setText(Resource.getString(R$string.post_attention));
            TextView textView5 = this.tvAttention;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView5;
            }
            textView.setTextColor(resource2.getColor(com.tmall.campus.p1499ui.R$color.white));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.FANS_FOLLOWED.getStatus())) {
            View view5 = this.clAttention;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view5 = null;
            }
            ViewExtensionsKt.visible(view5);
            View view6 = this.clAttention;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view6 = null;
            }
            Resource resource3 = Resource.INSTANCE;
            view6.setBackground(resource3.getDrawable(R$drawable.bg_btn_post_selected));
            TextView textView6 = this.tvAttention;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView6 = null;
            }
            textView6.setText(Resource.getString(R$string.post_attention_back));
            TextView textView7 = this.tvAttention;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView7;
            }
            textView.setTextColor(resource3.getColor(com.tmall.campus.p1499ui.R$color.white));
            return;
        }
        if (Intrinsics.areEqual(status, FollowStatus.ALL_FOLLOWED.getStatus())) {
            View view7 = this.clAttention;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view7 = null;
            }
            ViewExtensionsKt.visible(view7);
            View view8 = this.clAttention;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAttention");
                view8 = null;
            }
            Resource resource4 = Resource.INSTANCE;
            view8.setBackground(resource4.getDrawable(com.tmall.campus.community.R$drawable.bg_message_action_btn));
            TextView textView8 = this.tvAttention;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
                textView8 = null;
            }
            textView8.setText(Resource.getString(R$string.post_attention_each_other));
            TextView textView9 = this.tvAttention;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAttention");
            } else {
                textView = textView9;
            }
            textView.setTextColor(resource4.getColor(C15747R.color.ps_color_66));
        }
    }

    public final void handleAttentionClick() {
        PostUserInfo user;
        String id;
        AttentionManager attentionManager;
        PostInfo postInfo = this.postInfo;
        if (postInfo == null || (user = postInfo.getUser()) == null || (id = user.getId()) == null || (attentionManager = getAttentionManager()) == null) {
            return;
        }
        attentionManager.postAttention(id, user.getFollowedStatus(), FollowChannal.POST_DETAIL);
    }

    public final void handleAvatarClick() {
        PostUserInfo user;
        String id;
        PostInfo postInfo;
        String strIsOneself;
        Boolean booleanStrictOrNull;
        FragmentActivity activity;
        PostInfo postInfo2 = this.postInfo;
        if (postInfo2 == null || (user = postInfo2.getUser()) == null || (id = user.getId()) == null || (postInfo = this.postInfo) == null || (strIsOneself = postInfo.isOneself()) == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself)) == null || booleanStrictOrNull.booleanValue() || (activity = getActivity()) == null) {
            return;
        }
        ((Request) DRouter.build("/user/profile").putExtra("uid", id)).start(activity);
    }

    public final void handlePostContentClick() {
        if (this.isDetailShowing) {
            hideDetailFragment();
        } else {
            showDetailFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFlower() {
        String strIsOneself;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null && (strIsOneself = postInfo.isOneself()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.community.R$string.not_send_flower_to_oneself), 0, 2, null);
        } else if (FragmentExtensionsKt.isAlive(this)) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216621(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PostMediaDetailFragment$sendFlower$1 */
    /* JADX INFO: compiled from: PostMediaDetailFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PostMediaDetailFragment$sendFlower$1", m86453f = "PostMediaDetailFragment.kt", m86454i = {}, m86455l = {660}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216621(Continuation<? super C216621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostMediaDetailFragment.this.new C216621(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = PostMediaDetailFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                final PostMediaDetailFragment postMediaDetailFragment = PostMediaDetailFragment.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.sendFlower.1.1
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
                        String id;
                        PostInfo postInfo;
                        PostUserInfo user;
                        String id2;
                        SendFlowerDialog.Companion companion = SendFlowerDialog.INSTANCE;
                        String type = FlowerBizType.DZ_POST.getType();
                        PostInfo postInfo2 = postMediaDetailFragment.postInfo;
                        if (postInfo2 == null || (id = postInfo2.getId()) == null || (postInfo = postMediaDetailFragment.postInfo) == null || (user = postInfo.getUser()) == null || (id2 = user.getId()) == null) {
                            return;
                        }
                        SendFlowerDialog sendFlowerDialogNewInstance$default = SendFlowerDialog.Companion.newInstance$default(companion, type, id, id2, null, 8, null);
                        FragmentManager childFragmentManager = postMediaDetailFragment.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                        sendFlowerDialogNewInstance$default.show(childFragmentManager, (String) null);
                    }
                };
                this.label = 1;
                if (PostUtils.checkSendFlower$default(postUtils, fragmentActivityRequireActivity, null, function0, this, 2, null) == coroutine_suspended) {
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

    public final void showDetailFragment() {
        if (this.postInfo == null) {
            return;
        }
        this.isDetailShowing = true;
        MagicalView magicalView = this.magical;
        MagicalView magicalView2 = null;
        if (magicalView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
            magicalView = null;
        }
        CustomMagicalView customMagicalView = magicalView instanceof CustomMagicalView ? (CustomMagicalView) magicalView : null;
        if (customMagicalView != null) {
            customMagicalView.setDetailShowing(true);
        }
        this.isSwipeGestureEnabled = true;
        PicturePreviewAdapter picturePreviewAdapter = this.viewPageAdapter;
        CustomPreviewAdapter customPreviewAdapter = picturePreviewAdapter instanceof CustomPreviewAdapter ? (CustomPreviewAdapter) picturePreviewAdapter : null;
        if (customPreviewAdapter != null) {
            ViewPager2 viewPager2 = this.viewPager;
            customPreviewAdapter.setDetailShowing(true, viewPager2 != null ? viewPager2.getCurrentItem() : 0);
        }
        FrameLayout frameLayout = this.detailContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        View view = this.clBottom;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clBottom");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        PostDetailBottomFragment postDetailBottomFragment = this.detailFragment;
        if (postDetailBottomFragment == null) {
            return;
        }
        fragmentTransactionBeginTransaction.show(postDetailBottomFragment).commitAllowingStateLoss();
        MagicalView magicalView3 = this.magical;
        if (magicalView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
            magicalView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = magicalView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        final ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int[] iArr = new int[2];
        MagicalView magicalView4 = this.magical;
        if (magicalView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
        } else {
            magicalView2 = magicalView4;
        }
        iArr[0] = magicalView2.getHeight();
        iArr[1] = this.collapsedHeight;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(this.animDuration);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PostMediaDetailFragment.showDetailFragment$lambda$27$lambda$26(layoutParams2, this, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public static final void showDetailFragment$lambda$27$lambda$26(ConstraintLayout.LayoutParams magicalLayoutParams, PostMediaDetailFragment this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(magicalLayoutParams, "$magicalLayoutParams");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) magicalLayoutParams).height = ((Integer) animatedValue).intValue();
        MagicalView magicalView = this$0.magical;
        if (magicalView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
            magicalView = null;
        }
        magicalView.setLayoutParams(magicalLayoutParams);
    }

    public final void hideDetailFragment() {
        if (this.isDetailShowing) {
            this.isSwipeGestureEnabled = false;
            MagicalView magicalView = this.magical;
            MagicalView magicalView2 = null;
            if (magicalView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magical");
                magicalView = null;
            }
            ViewGroup.LayoutParams layoutParams = magicalView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            final ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            int[] iArr = new int[2];
            MagicalView magicalView3 = this.magical;
            if (magicalView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magical");
            } else {
                magicalView2 = magicalView3;
            }
            iArr[0] = magicalView2.getHeight();
            iArr[1] = this.originalMagicalHeight;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt.setDuration(this.animDuration);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PostMediaDetailFragment.hideDetailFragment$lambda$29$lambda$28(layoutParams2, this, valueAnimator);
                }
            });
            valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.hideDetailFragment.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (FragmentExtensionsKt.isAlive(PostMediaDetailFragment.this)) {
                        FragmentTransaction fragmentTransactionBeginTransaction = PostMediaDetailFragment.this.getChildFragmentManager().beginTransaction();
                        PostDetailBottomFragment postDetailBottomFragment = PostMediaDetailFragment.this.detailFragment;
                        if (postDetailBottomFragment == null) {
                            return;
                        }
                        fragmentTransactionBeginTransaction.hide(postDetailBottomFragment).commitAllowingStateLoss();
                        PicturePreviewAdapter picturePreviewAdapter = ((PictureSelectorPreviewFragment) PostMediaDetailFragment.this).viewPageAdapter;
                        CustomPreviewAdapter customPreviewAdapter = picturePreviewAdapter instanceof CustomPreviewAdapter ? (CustomPreviewAdapter) picturePreviewAdapter : null;
                        if (customPreviewAdapter != null) {
                            ViewPager2 viewPager2 = ((PictureSelectorPreviewFragment) PostMediaDetailFragment.this).viewPager;
                            customPreviewAdapter.setDetailShowing(false, viewPager2 != null ? viewPager2.getCurrentItem() : 0);
                        }
                        FrameLayout frameLayout = PostMediaDetailFragment.this.detailContainer;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
                            frameLayout = null;
                        }
                        ViewExtensionsKt.gone(frameLayout);
                        View view = PostMediaDetailFragment.this.clBottom;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clBottom");
                            view = null;
                        }
                        ViewExtensionsKt.visible(view);
                        PostMediaDetailFragment.this.isDetailShowing = false;
                        MagicalView magicalView4 = PostMediaDetailFragment.this.magical;
                        if (magicalView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("magical");
                            magicalView4 = null;
                        }
                        CustomMagicalView customMagicalView = magicalView4 instanceof CustomMagicalView ? (CustomMagicalView) magicalView4 : null;
                        if (customMagicalView == null) {
                            return;
                        }
                        customMagicalView.setDetailShowing(false);
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public static final void hideDetailFragment$lambda$29$lambda$28(ConstraintLayout.LayoutParams magicalLayoutParams, PostMediaDetailFragment this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(magicalLayoutParams, "$magicalLayoutParams");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        MagicalView magicalView = null;
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        ((ViewGroup.MarginLayoutParams) magicalLayoutParams).height = num != null ? num.intValue() : 0;
        MagicalView magicalView2 = this$0.magical;
        if (magicalView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magical");
        } else {
            magicalView = magicalView2;
        }
        magicalView.setLayoutParams(magicalLayoutParams);
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        PostUserInfo user;
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        PostInfo postInfo = this.postInfo;
        if (Intrinsics.areEqual((postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId(), havanaId)) {
            PostInfo postInfo2 = this.postInfo;
            PostUserInfo user2 = postInfo2 != null ? postInfo2.getUser() : null;
            if (user2 != null) {
                user2.setFollowedStatus(followStatus);
            }
            updateAttentionView(followStatus);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.PostMediaDetailFragment$likePost$1 */
    /* JADX INFO: compiled from: PostMediaDetailFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.PostMediaDetailFragment$likePost$1", m86453f = "PostMediaDetailFragment.kt", m86454i = {}, m86455l = {757, 758, LogType.UNEXP_OTHER, 773}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostMediaDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostMediaDetailFragment.kt\ncom/tmall/campus/community/community/ui/PostMediaDetailFragment$likePost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n1#2:1011\n*E\n"})
    public static final class C216501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDoubleClick;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216501(boolean z, Continuation<? super C216501> continuation) {
            super(2, continuation);
            this.$isDoubleClick = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostMediaDetailFragment.this.new C216501(this.$isDoubleClick, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Long longOrNull2;
            String strIsPraise;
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
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                PAGView pAGView = PostMediaDetailFragment.this.pagLike;
                PAGView pAGView2 = null;
                if (pAGView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    pAGView = null;
                }
                if (pAGView.isPlaying()) {
                    return Unit.INSTANCE;
                }
                PostInfo postInfo = PostMediaDetailFragment.this.postInfo;
                if (postInfo != null) {
                    boolean z = this.$isDoubleClick;
                    PostMediaDetailFragment postMediaDetailFragment = PostMediaDetailFragment.this;
                    if (z && (strIsPraise = postInfo.isPraise()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boxing.boxBoolean(true))) {
                        return Unit.INSTANCE;
                    }
                    String strIsPraise2 = postInfo.isPraise();
                    if (strIsPraise2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise2), Boxing.boxBoolean(true))) {
                        PAGView pAGView3 = postMediaDetailFragment.pagLike;
                        if (pAGView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                        } else {
                            pAGView2 = pAGView3;
                        }
                        ViewExtensionsKt.gone(pAGView2);
                        postMediaDetailFragment.updateLikeNum(false);
                        postMediaDetailFragment.updateLikeStatus(true);
                        String str = postMediaDetailFragment.postId;
                        if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                            long jLongValue = longOrNull2.longValue();
                            PostViewModel viewModel = postMediaDetailFragment.getViewModel();
                            this.label = 3;
                            obj = viewModel.praisePost(jLongValue, false, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        VibratorUtil.INSTANCE.thumbUpVibration();
                        postMediaDetailFragment.updateLikeNum(true);
                        postMediaDetailFragment.updateLikeStatus(true);
                        String str2 = postMediaDetailFragment.postId;
                        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                            long jLongValue2 = longOrNull.longValue();
                            PostViewModel viewModel2 = postMediaDetailFragment.getViewModel();
                            this.label = 4;
                            obj = viewModel2.praisePost(jLongValue2, true, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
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

    public static /* synthetic */ void likePost$default(PostMediaDetailFragment postMediaDetailFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        postMediaDetailFragment.likePost(z);
    }

    private final void likePost(boolean isDoubleClick) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216501(isDoubleClick, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLikeStatus(boolean isClick) {
        Integer intOrNull;
        ImageView imageView;
        PostInfo.ResourceInfo likeTxtColor;
        PostInfo.ResourceInfo spLikeImg;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String strIsPraise = postInfo.isPraise();
            TextView textView = null;
            if (strIsPraise != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) {
                PostInfo.ThemeInfo themeInfo = postInfo.getThemeInfo();
                String url = (themeInfo == null || (spLikeImg = themeInfo.getSpLikeImg()) == null) ? null : spLikeImg.getUrl();
                PostInfo.ThemeInfo themeInfo2 = postInfo.getThemeInfo();
                String hex = (themeInfo2 == null || (likeTxtColor = themeInfo2.getLikeTxtColor()) == null) ? null : likeTxtColor.getHex();
                if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                    String strMd5 = MD5Util.md5(url);
                    Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                    File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                    if (fileFindFile != null) {
                        PAGView pAGView = this.pagLike;
                        if (pAGView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                            pAGView = null;
                        }
                        ViewExtensionsKt.gone(pAGView);
                        ImageView imageView2 = this.ivLike;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView2 = null;
                        }
                        ViewExtensionsKt.visible(imageView2);
                        ImageView imageView3 = this.ivLike;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView = null;
                        } else {
                            imageView = imageView3;
                        }
                        ImageViewExtensionsKt.load(imageView, fileFindFile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    } else {
                        ImageView imageView4 = this.ivLike;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                            imageView4 = null;
                        }
                        imageView4.setImageResource(com.tmall.campus.community.R$drawable.ic_input_liked);
                    }
                } else {
                    ImageView imageView5 = this.ivLike;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                        imageView5 = null;
                    }
                    imageView5.setImageResource(com.tmall.campus.community.R$drawable.ic_input_liked);
                }
                if (hex != null && !StringsKt__StringsJVMKt.isBlank(hex)) {
                    TextView textView2 = this.tvLikeNum;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                        textView2 = null;
                    }
                    textView2.setTextColor(Resource.safeParseColor$default(Resource.INSTANCE, hex, 0, 2, null));
                } else {
                    TextView textView3 = this.tvLikeNum;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                        textView3 = null;
                    }
                    textView3.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_FF485E));
                }
                if (isClick) {
                    playLikePag(postInfo);
                }
            } else {
                ImageView imageView6 = this.ivLike;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                    imageView6 = null;
                }
                imageView6.setImageResource(com.tmall.campus.community.R$drawable.ic_preview_thumbup);
                TextView textView4 = this.tvLikeNum;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                    textView4 = null;
                }
                textView4.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.ct_comment_pic_detail));
            }
            String praiseCount = postInfo.getPraiseCount();
            int iMax = Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0);
            if (iMax == 0) {
                TextView textView5 = this.tvLikeNum;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                } else {
                    textView = textView5;
                }
                textView.setText(Resource.getString(R$string.post_like));
                return;
            }
            TextView textView6 = this.tvLikeNum;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                textView6 = null;
            }
            ViewExtensionsKt.visible(textView6);
            TextView textView7 = this.tvLikeNum;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            } else {
                textView = textView7;
            }
            textView.setText(iMax > 9999 ? "9999+" : postInfo.getPraiseCount());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void playLikePag(PostInfo postInfo) {
        PostInfo.ResourceInfo bigSpLikeImg;
        String url;
        PostInfo.ThemeInfo themeInfo = postInfo.getThemeInfo();
        PAGView pAGView = null;
        path = null;
        path = null;
        path = null;
        String path = null;
        String matchedTopicId = themeInfo != null ? themeInfo.getMatchedTopicId() : null;
        if (matchedTopicId != null && !StringsKt__StringsJVMKt.isBlank(matchedTopicId)) {
            CommunityFirstLikeUtil communityFirstLikeUtil = CommunityFirstLikeUtil.INSTANCE;
            if (communityFirstLikeUtil.canShowSpecialLike(matchedTopicId)) {
                PostInfo.ThemeInfo themeInfo2 = postInfo.getThemeInfo();
                if (themeInfo2 != null && (bigSpLikeImg = themeInfo2.getBigSpLikeImg()) != null && (url = bigSpLikeImg.getUrl()) != null) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    String community_resource_path = CommunityResManager.INSTANCE.getCOMMUNITY_RESOURCE_PATH();
                    String strMd5 = MD5Util.md5(url);
                    Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                    File fileFindFile = fileUtils.findFile(community_resource_path, strMd5);
                    if (fileFindFile != null) {
                        path = fileFindFile.getPath();
                    }
                }
                if (!isAdded() || isDetached()) {
                    return;
                }
                FragmentManager childFragmentManager = getChildFragmentManager();
                PAGAnimationDialog pAGAnimationDialogNewInstance = PAGAnimationDialog.INSTANCE.newInstance(path, true);
                Intrinsics.checkNotNull(childFragmentManager);
                pAGAnimationDialogNewInstance.show(childFragmentManager);
                communityFirstLikeUtil.recordLike(matchedTopicId);
                return;
            }
        }
        PAGView pAGView2 = this.pagLike;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView2 = null;
        }
        ViewExtensionsKt.visible(pAGView2);
        PAGView pAGView3 = this.pagLike;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView3 = null;
        }
        pAGView3.setPath("assets://pag/big_post_like.pag");
        PAGView pAGView4 = this.pagLike;
        if (pAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView4 = null;
        }
        pAGView4.setRepeatCount(1);
        PAGView pAGView5 = this.pagLike;
        if (pAGView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView5 = null;
        }
        PAGViewExtensionsKt.safePlay(pAGView5);
        PAGView pAGView6 = this.pagLike;
        if (pAGView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
        } else {
            pAGView = pAGView6;
        }
        pAGView.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment.playLikePag.2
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
                PAGView pAGView7 = PostMediaDetailFragment.this.pagLike;
                if (pAGView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    pAGView7 = null;
                }
                ViewExtensionsKt.gone(pAGView7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLikeNum(boolean like) {
        String strValueOf;
        Long longOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String praiseCount = postInfo.getPraiseCount();
            long jMax = Math.max(0L, (praiseCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount)) == null) ? 0L : longOrNull.longValue());
            postInfo.setPraise(String.valueOf(like));
            if (like) {
                String id = postInfo.getId();
                if (id != null) {
                    String strValueOf2 = String.valueOf(jMax + 1);
                    String source = this.source;
                    Intrinsics.checkNotNullExpressionValue(source, "source");
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new LikePostEvent(id, true, strValueOf2, source), false, false, 4, null);
                }
                strValueOf = String.valueOf(jMax + 1);
            } else {
                if (jMax <= 0) {
                    return;
                }
                String id2 = postInfo.getId();
                if (id2 != null) {
                    String strValueOf3 = String.valueOf(jMax - 1);
                    String source2 = this.source;
                    Intrinsics.checkNotNullExpressionValue(source2, "source");
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new LikePostEvent(id2, false, strValueOf3, source2), false, false, 4, null);
                }
                strValueOf = String.valueOf(jMax - 1);
            }
            postInfo.setPraiseCount(strValueOf);
        }
    }

    public final void updateCommentStatus() {
        Integer intOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String commentCount = postInfo.getCommentCount();
            int iMax = Math.max((commentCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(commentCount)) == null) ? 0 : intOrNull.intValue(), 0);
            TextView textView = null;
            if (iMax == 0) {
                TextView textView2 = this.tvCommentNum;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCommentNum");
                } else {
                    textView = textView2;
                }
                textView.setText(Resource.getString(com.tmall.campus.community.R$string.post_comment));
                return;
            }
            TextView textView3 = this.tvCommentNum;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCommentNum");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            TextView textView4 = this.tvCommentNum;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCommentNum");
            } else {
                textView = textView4;
            }
            textView.setText(iMax > 9999 ? "9999+" : postInfo.getCommentCount());
        }
    }

    public final void updateCommentNum() {
        Long longOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String commentCount = postInfo.getCommentCount();
            postInfo.setCommentCount(String.valueOf(Math.max(0L, (commentCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentCount)) == null) ? 0L : longOrNull.longValue()) + 1));
        }
    }

    public final void updateFlowerStatus() {
        String totalGivePoint;
        String totalGivePoint2;
        Integer intOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            FlowerRankInfo pointLeaderboard = postInfo.getPointLeaderboard();
            int iMax = Math.max((pointLeaderboard == null || (totalGivePoint2 = pointLeaderboard.getTotalGivePoint()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGivePoint2)) == null) ? 0 : intOrNull.intValue(), 0);
            TextView textView = null;
            if (iMax == 0) {
                TextView textView2 = this.tvFlowerNum;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvFlowerNum");
                } else {
                    textView = textView2;
                }
                textView.setText(Resource.getString(com.tmall.campus.community.R$string.send_flower));
                return;
            }
            TextView textView3 = this.tvFlowerNum;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFlowerNum");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            TextView textView4 = this.tvFlowerNum;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFlowerNum");
                textView4 = null;
            }
            if (iMax > 9999) {
                totalGivePoint = "9999+";
            } else {
                FlowerRankInfo pointLeaderboard2 = postInfo.getPointLeaderboard();
                totalGivePoint = pointLeaderboard2 != null ? pointLeaderboard2.getTotalGivePoint() : null;
            }
            textView4.setText(totalGivePoint);
        }
    }

    public final void updateFlowerNum(String num) {
        FlowerRankInfo pointLeaderboard;
        PostInfo postInfo = this.postInfo;
        if (postInfo == null || (pointLeaderboard = postInfo.getPointLeaderboard()) == null) {
            return;
        }
        pointLeaderboard.setTotalGivePoint(num);
    }

    public final void initBackPress() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$initBackPress$callback$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (this.this$0.isDetailShowing) {
                    this.this$0.hideDetailFragment();
                    return;
                }
                setEnabled(false);
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        };
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(getViewLifecycleOwner(), onBackPressedCallback);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setupDetailContainerTouchListener() {
        FrameLayout frameLayout = this.detailContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout = null;
        }
        frameLayout.post(new Runnable() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                PostMediaDetailFragment.setupDetailContainerTouchListener$lambda$42(this.f$0);
            }
        });
    }

    public static final void setupDetailContainerTouchListener$lambda$42(final PostMediaDetailFragment this$0) {
        View view;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PostDetailBottomFragment postDetailBottomFragment = this$0.detailFragment;
        RecyclerView recyclerView = (postDetailBottomFragment == null || (view = postDetailBottomFragment.getView()) == null) ? null : (RecyclerView) view.findViewById(R$id.rv_post_detail);
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.tmall.campus.community.community.ui.PostMediaDetailFragment$setupDetailContainerTouchListener$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public boolean onInterceptTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (this.this$0.isSwipeGestureEnabled && this.this$0.isDetailShowing) {
                        int action = e.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    this.this$0.currentY = e.getRawY();
                                    float f = this.this$0.currentY - this.this$0.startY;
                                    if (rv.canScrollVertically(-1) || f <= 30.0f) {
                                        return false;
                                    }
                                    if (!this.this$0.isDragging) {
                                        this.this$0.isDragging = true;
                                    }
                                    return true;
                                }
                                if (action != 3) {
                                    return false;
                                }
                            }
                            return this.this$0.isDragging;
                        }
                        this.this$0.startY = e.getRawY();
                        PostMediaDetailFragment postMediaDetailFragment = this.this$0;
                        postMediaDetailFragment.currentY = postMediaDetailFragment.startY;
                        this.this$0.isDragging = false;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent event) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.this$0.isSwipeGestureEnabled && this.this$0.isDetailShowing) {
                        int action = event.getAction();
                        if (action != 1) {
                            if (action == 2) {
                                if (this.this$0.isDragging) {
                                    this.this$0.currentY = event.getRawY();
                                    float f = this.this$0.currentY - this.this$0.startY;
                                    MagicalView magicalView = this.this$0.magical;
                                    MagicalView magicalView2 = null;
                                    if (magicalView == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("magical");
                                        magicalView = null;
                                    }
                                    ViewGroup.LayoutParams layoutParams = magicalView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = Math.max(Math.min((int) (this.this$0.collapsedHeight + f), this.this$0.originalMagicalHeight), this.this$0.collapsedHeight);
                                    MagicalView magicalView3 = this.this$0.magical;
                                    if (magicalView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("magical");
                                    } else {
                                        magicalView2 = magicalView3;
                                    }
                                    magicalView2.setLayoutParams(layoutParams2);
                                    return;
                                }
                                return;
                            }
                            if (action != 3) {
                                return;
                            }
                        }
                        if (this.this$0.isDragging) {
                            if (this.this$0.currentY - this.this$0.startY > this.this$0.swipeThreshold) {
                                this.this$0.hideDetailFragment();
                            } else {
                                this.this$0.showDetailFragment();
                            }
                            this.this$0.isDragging = false;
                        }
                    }
                }
            });
        }
    }
}
