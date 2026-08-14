package com.tmall.campus.community.post.p1489ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.adapter.CommentAdapter;
import com.tmall.campus.community.post.adapter.PostModuleAdapter;
import com.tmall.campus.community.post.bean.PostUserInfoMapper;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.manager.VoteManager;
import com.tmall.campus.community.post.p1489ui.PostDetailBottomFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.event.DownloadEvent;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.CommentKVPreferences;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PostDetailBottomFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 u2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001uB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010:\u001a\u00020;H\u0016J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020?H\u0002J\b\u0010A\u001a\u00020?H\u0016J\u0010\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0016JT\u0010E\u001a\u00020?2\b\u0010F\u001a\u0004\u0018\u00010\u00162\b\u0010G\u001a\u0004\u0018\u00010\u00162\b\u0010H\u001a\u0004\u0018\u00010I2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00162\n\b\u0002\u0010L\u001a\u0004\u0018\u00010M2\u0010\b\u0002\u0010N\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010OH\u0002J\u0012\u0010Q\u001a\u00020?2\b\b\u0002\u0010R\u001a\u00020SH\u0002J\u0018\u0010T\u001a\u00020?2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010U\u001a\u00020\u0016H\u0002J'\u0010V\u001a\u00020?2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010W\u001a\u00020\u00162\b\u0010X\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0002\u0010YJ\u001c\u0010Z\u001a\u00020?2\b\u0010$\u001a\u0004\u0018\u00010\u00162\b\u0010[\u001a\u0004\u0018\u00010\\H\u0002J \u0010]\u001a\u00020?2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010^\u001a\u00020\u00162\u0006\u0010_\u001a\u00020\u0016H\u0002J\b\u0010`\u001a\u00020?H\u0016J\b\u0010a\u001a\u00020?H\u0016J\b\u0010b\u001a\u00020?H\u0016J\b\u0010c\u001a\u00020?H\u0002J\b\u0010d\u001a\u00020?H\u0002J\u0018\u0010e\u001a\u00020?2\u0006\u0010f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010g\u001a\u00020?2\u0006\u0010f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010h\u001a\u00020?H\u0002J\b\u0010i\u001a\u00020?H\u0016J\b\u0010j\u001a\u00020?H\u0002J\b\u0010k\u001a\u00020?H\u0002J\u0018\u0010l\u001a\u00020?2\u0006\u0010m\u001a\u00020S2\u0006\u0010n\u001a\u00020;H\u0002J\u0012\u0010o\u001a\u00020?2\b\u0010p\u001a\u0004\u0018\u00010!H\u0002J\u0018\u0010q\u001a\u00020?2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010U\u001a\u00020\u0016H\u0016J\u0010\u0010r\u001a\u00020?2\u0006\u0010s\u001a\u00020SH\u0002J\b\u0010t\u001a\u00020?H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010+\u001a\n ,*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b2\u00103R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b7\u00108¨\u0006v"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostDetailBottomFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "Lkotlin/Lazy;", "clChat", "Landroidx/constraintlayout/widget/ConstraintLayout;", "commentAdapter", "Lcom/tmall/campus/community/post/adapter/CommentAdapter;", "etComment", "Landroid/widget/EditText;", "handler", "Landroid/os/Handler;", "havanaId", "", "ivLike", "Landroid/widget/ImageView;", "lastFollowStatus", "loginUserId", "mapper", "Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "getMapper", "()Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "mapper$delegate", "outerPostInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "pagLike", "Lorg/libpag/PAGView;", "postId", "postInfo", "postModuleAdapter", "Lcom/tmall/campus/community/post/adapter/PostModuleAdapter;", AppManifest.OfflineResource.PRELOAD_STRATEGY, "rvPostDetail", "Landroidx/recyclerview/widget/RecyclerView;", "source", "kotlin.jvm.PlatformType", "tvCommentCount", "Landroid/widget/TextView;", "tvLikeNum", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "voteManager", "Lcom/tmall/campus/community/post/manager/VoteManager;", "getVoteManager", "()Lcom/tmall/campus/community/post/manager/VoteManager;", "voteManager$delegate", "getFragmentLayoutId", "", "getPageName", "", "initAdapter", "", "initComments", WeexContainerFragment.KEY_INIT_DATA, "initView", "contentView", "Landroid/view/View;", "insertNewComment", "parentId", "refId", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "commentId", "content", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "mentionList", "", "Lcom/tmall/campus/ui/bean/MentionUser;", "likePost", "isDoubleClick", "", "makeAttention", "followStatus", "makeDownLoadView", "status", "progress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "makeFlowerRankInfo", "flowerRankInfo", "Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "makeVote", "voteId", "voteOptionId", MessageID.onDestroy, "onFailRetry", "onLoad", "registerDataChange", "registerListeners", "sendFlower", "id", "showFlowerBoard", "showPostNotFound", "startWork", "updateChatEntrance", "updateCommentCountView", "updateCommentNum", "plus", "childCount", "updateData", "data", "updateFollowView", "updateLikeNum", "like", "updateLikeStatus", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,574:1\n1#2:575\n1855#3,2:576\n*S KotlinDebug\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment\n*L\n510#1:576,2\n*E\n"})
public final class PostDetailBottomFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public ConstraintLayout clChat;
    public CommentAdapter commentAdapter;
    public EditText etComment;

    @Nullable
    public Handler handler;

    @Nullable
    public String havanaId;
    public ImageView ivLike;

    @Nullable
    public String lastFollowStatus;

    @Nullable
    public String loginUserId;

    @Nullable
    public PostInfo outerPostInfo;
    public PAGView pagLike;

    @Nullable
    public String postId;

    @Nullable
    public PostInfo postInfo;
    public PostModuleAdapter postModuleAdapter;

    @Nullable
    public String preload;
    public RecyclerView rvPostDetail;
    public TextView tvCommentCount;
    public TextView tvLikeNum;
    public final String source = PostDetailBottomFragment.class.getSimpleName();

    /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapper = LazyKt__LazyJVMKt.lazy(new Function0<PostUserInfoMapper>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$mapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostUserInfoMapper invoke() {
            return new PostUserInfoMapper();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$viewModel$2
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
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$attentionManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AttentionManager invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return new AttentionManager(fragmentActivityRequireActivity, this.this$0);
        }
    });

    /* JADX INFO: renamed from: voteManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy voteManager = LazyKt__LazyJVMKt.lazy(new Function0<VoteManager>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$voteManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VoteManager invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return new VoteManager(fragmentActivityRequireActivity);
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getPageName, reason: collision with other method in class */
    public Void m87296getPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    /* JADX INFO: renamed from: getPageName */
    public /* bridge */ /* synthetic */ String getWebTitle() {
        return (String) m87296getPageName();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    private final PostUserInfoMapper getMapper() {
        return (PostUserInfoMapper) this.mapper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AttentionManager getAttentionManager() {
        return (AttentionManager) this.attentionManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoteManager getVoteManager() {
        return (VoteManager) this.voteManager.getValue();
    }

    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PostDetailBottomFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/post/ui/PostDetailBottomFragment;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PostDetailBottomFragment newInstance(@Nullable PostInfo postInfo) {
            PostDetailBottomFragment postDetailBottomFragment = new PostDetailBottomFragment();
            Bundle bundle = new Bundle();
            bundle.putString("postId", postInfo != null ? postInfo.getId() : null);
            bundle.putString(AppManifest.OfflineResource.PRELOAD_STRATEGY, postInfo != null ? postInfo.getPreload() : null);
            bundle.putSerializable("postInfo", postInfo);
            postDetailBottomFragment.setArguments(bundle);
            return postDetailBottomFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_post_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.postId = arguments.getString("postId");
            this.preload = arguments.getString(AppManifest.OfflineResource.PRELOAD_STRATEGY);
            Serializable serializable = arguments.getSerializable("postInfo");
            this.outerPostInfo = serializable instanceof PostInfo ? (PostInfo) serializable : null;
        }
        this.loginUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        EditText editText;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_post_detail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvPostDetail = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.et_comment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.etComment = (EditText) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.iv_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivLike = (ImageView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.cl_input_chat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clChat = (ConstraintLayout) viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.pag_like);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.pagLike = (PAGView) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.tv_like_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvLikeNum = (TextView) viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.tv_comment_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvCommentCount = (TextView) viewFindViewById7;
        PAGView pAGView = this.pagLike;
        Function1 function1 = null;
        Object[] objArr = 0;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView = null;
        }
        pAGView.setPath("assets://pag/big_post_like.pag");
        PAGView pAGView2 = this.pagLike;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView2 = null;
        }
        pAGView2.setRepeatCount(1);
        initComments();
        registerDataChange();
        String str = this.postId;
        if (str != null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Intrinsics.checkNotNull(activity);
            CommentHelper commentHelper = new CommentHelper(activity, function1, 2, objArr == true ? 1 : 0);
            EditText editText2 = this.etComment;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etComment");
                editText = null;
            } else {
                editText = editText2;
            }
            CommentHelper.handleInputClick$default(commentHelper, editText, str, null, 4, null);
        }
        registerListeners();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$startWork$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$startWork$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {0}, m86455l = {153, 154}, m86456m = "invokeSuspend", m86457n = {AdvanceSetting.NETWORK_TYPE}, m86458s = {"J$0"})
    public static final class C218541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        Object L$0;
        int label;

        public C218541(Continuation<? super C218541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailBottomFragment.this.new C218541(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            PostDetailBottomFragment postDetailBottomFragment;
            long j;
            PostViewModel viewModel;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailBottomFragment.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    postDetailBottomFragment = PostDetailBottomFragment.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel2 = postDetailBottomFragment.getViewModel();
                    String str2 = postDetailBottomFragment.preload;
                    PostInfo postInfo = postDetailBottomFragment.outerPostInfo;
                    this.L$0 = postDetailBottomFragment;
                    this.J$0 = jLongValue;
                    this.label = 1;
                    if (viewModel2.loadFirstPageCache(jLongValue, str2, postInfo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jLongValue;
                    viewModel = postDetailBottomFragment.getViewModel();
                    if (postDetailBottomFragment.outerPostInfo == null) {
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (viewModel.loadFirstPageComment(j, z, this) == coroutine_suspended) {
                    }
                }
            } else if (i == 1) {
                j = this.J$0;
                postDetailBottomFragment = (PostDetailBottomFragment) this.L$0;
                ResultKt.throwOnFailure(obj);
                viewModel = postDetailBottomFragment.getViewModel();
                z = postDetailBottomFragment.outerPostInfo == null;
                this.L$0 = null;
                this.label = 2;
                if (viewModel.loadFirstPageComment(j, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C218541(null), 2, (Object) null);
    }

    private final void initComments() {
        initAdapter();
        PostViewModel viewModel = getViewModel();
        CommentAdapter commentAdapter = this.commentAdapter;
        RecyclerView recyclerView = null;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        viewModel.setCommentAdapter(commentAdapter);
        MutableLiveData<LoadState> loadState = viewModel.getLoadState();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<LoadState, Unit> function1 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initComments$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState2) {
                invoke2(loadState2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoadState loadState2) {
                this.this$0.hideLoading();
                QuickAdapterHelper quickAdapterHelper = this.this$0.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                Intrinsics.checkNotNull(loadState2);
                quickAdapterHelper.setTrailingLoadState(loadState2);
            }
        };
        loadState.observe(viewLifecycleOwner, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.initComments$lambda$3$lambda$2(function1, obj);
            }
        });
        viewModel.setOnLoadingAnimStart(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initComments$1$2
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
                LoadingExtensionsKt.showCommunityLoading(this.this$0);
            }
        });
        RecyclerView recyclerView2 = this.rvPostDetail;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPostDetail");
        } else {
            recyclerView = recyclerView2;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
    }

    public static final void initComments$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initAdapter() {
        CommentAdapter commentAdapter = new CommentAdapter();
        this.commentAdapter = commentAdapter;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        commentAdapter.setStateViewLayout(activity, R$layout.layout_empty_comment);
        PostModuleAdapter postModuleAdapter = new PostModuleAdapter();
        postModuleAdapter.setSource(FindPartnerSource.MEDIA_PREVIEW_DETAIL);
        postModuleAdapter.setOnAvatarClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                invoke(bool.booleanValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull String userId) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, this.this$0.getActivity(), z, userId, null, 8, null);
            }
        });
        postModuleAdapter.setOnDoubleClick(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$2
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
                this.this$0.likePost(true);
            }
        });
        postModuleAdapter.setOnFollowListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String str, @NotNull String followStatus) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                String str2 = this.this$0.havanaId;
                if (str2 != null) {
                    this.this$0.getAttentionManager().postAttention(str2, followStatus, FollowChannal.POST_DETAIL);
                }
            }
        });
        postModuleAdapter.setOnGuideUpgradeListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$4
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
                PostDetailUtils.INSTANCE.showUpgrade(this.this$0.getActivity());
            }
        });
        postModuleAdapter.setOnVoteOptionClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$5
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                invoke2(str, str2, str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                if (str == null || StringsKt__StringsJVMKt.isBlank(str) || str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || str3 == null || StringsKt__StringsJVMKt.isBlank(str3)) {
                    return;
                }
                this.this$0.getVoteManager().postVote(str, str2, str3);
            }
        });
        postModuleAdapter.setOnJumpToProfileListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ((Request) DRouter.build("/user/profile").putExtra("uid", id)).start(this.this$0.requireContext());
            }
        });
        postModuleAdapter.setOnSendFlowerListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$7
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String id, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.sendFlower(id, havanaId);
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.PAGEDETAIL_RESEND_FLOWER.getBlock(), null, 4, null);
            }
        });
        postModuleAdapter.setOnShowFlowerBoardListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$8
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String id, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.showFlowerBoard(id, havanaId);
            }
        });
        postModuleAdapter.setOnLinkTagClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                CommunityUtils.INSTANCE.navigate(this.this$0.getActivity(), url);
            }
        });
        postModuleAdapter.setOnSpecialLinkClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$initAdapter$1$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                CommunityUtils.INSTANCE.navigate(this.this$0.getActivity(), url);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        postModuleAdapter.setFragmentManager(childFragmentManager);
        this.postModuleAdapter = postModuleAdapter;
        CommentAdapter commentAdapter2 = this.commentAdapter;
        CommentAdapter commentAdapter3 = null;
        if (commentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter2 = null;
        }
        QuickAdapterHelper quickAdapterHelperBuild = new QuickAdapterHelper.Builder(commentAdapter2).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        this.adapterHelper = quickAdapterHelperBuild;
        if (quickAdapterHelperBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelperBuild = null;
        }
        PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
        if (postModuleAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            postModuleAdapter2 = null;
        }
        quickAdapterHelperBuild.addBeforeAdapter(0, postModuleAdapter2);
        RecyclerView recyclerView = this.rvPostDetail;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPostDetail");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        CommentAdapter commentAdapter4 = this.commentAdapter;
        if (commentAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter4 = null;
        }
        commentAdapter4.setOnReplyShowClickListener(new Function1<PostInfo.Comment, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment.initAdapter.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo.Comment comment) {
                invoke2(comment);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo.Comment it) {
                PostUserInfo user;
                Intrinsics.checkNotNullParameter(it, "it");
                CommentDetailsDialog commentDetailsDialog = new CommentDetailsDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("mainComment", it);
                bundle.putSerializable("postId", PostDetailBottomFragment.this.postId);
                bundle.putSerializable("postInfo", PostDetailBottomFragment.this.postInfo);
                PostInfo postInfo = PostDetailBottomFragment.this.postInfo;
                bundle.putSerializable("postUserId", (postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId());
                commentDetailsDialog.setArguments(bundle);
                FragmentManager childFragmentManager2 = PostDetailBottomFragment.this.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
                commentDetailsDialog.show(childFragmentManager2, "ShowReplyDetails");
            }
        });
        CommentAdapter commentAdapter5 = this.commentAdapter;
        if (commentAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
        } else {
            commentAdapter3 = commentAdapter5;
        }
        commentAdapter3.updatePostId(this.postId);
    }

    private final void registerListeners() {
        ConstraintLayout constraintLayout = this.clChat;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clChat");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment.registerListeners.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$registerListeners$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$registerListeners$1$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {235}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment$registerListeners$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n1#2:575\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PostDetailBottomFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostDetailBottomFragment postDetailBottomFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postDetailBottomFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    PostUserInfo user;
                    String id;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PostInfo postInfo = this.this$0.postInfo;
                        if (postInfo != null && (user = postInfo.getUser()) != null && (id = user.getId()) != null) {
                            PostDetailBottomFragment postDetailBottomFragment = this.this$0;
                            PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                            FragmentActivity activity = postDetailBottomFragment.getActivity();
                            this.label = 1;
                            if (PostDetailUtils.doChat$default(postDetailUtils, activity, id, null, this, 4, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.COMMUNITY_ITEM_CHAT.getBlock(), null, 4, null);
                CoroutineExtensionsKt.launch$default(PostDetailBottomFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(PostDetailBottomFragment.this, null), 2, (Object) null);
            }
        });
        ImageView imageView2 = this.ivLike;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment.registerListeners.2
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
                Logger.viewClick$default(Logger.INSTANCE, "page_zdz_pagedetail", BlockEnum.COMMUNITY_ITEM_PRAISE.getBlock(), null, 4, null);
                PostDetailBottomFragment.likePost$default(PostDetailBottomFragment.this, false, 1, null);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus busM78653on = liveEventBus.m78653on(CommentDeleteEvent.class);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on, viewLifecycleOwner, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$5(this.f$0, (CommentDeleteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on2 = liveEventBus.m78653on(CommentAddEvent.class);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on2, viewLifecycleOwner2, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$6(this.f$0, (CommentAddEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on3 = liveEventBus.m78653on(CommentPraiseEvent.class);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on3, viewLifecycleOwner3, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$7(this.f$0, (CommentPraiseEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on4 = liveEventBus.m78653on(AttentionEvent.class);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on4, viewLifecycleOwner4, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$8(this.f$0, (AttentionEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on5 = liveEventBus.m78653on(VoteEvent.class);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on5, viewLifecycleOwner5, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$9(this.f$0, (VoteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on6 = liveEventBus.m78653on(LikePostEvent.class);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on6, viewLifecycleOwner6, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$11(this.f$0, (LikePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on7 = liveEventBus.m78653on(DownloadEvent.class);
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on7, viewLifecycleOwner7, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$12(this.f$0, (DownloadEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus busM78653on8 = liveEventBus.m78653on(FlowerRankInfoEvent.class);
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        LiveEventBus.Bus.observe$default(busM78653on8, viewLifecycleOwner8, this.source, false, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerListeners$lambda$13(this.f$0, (FlowerRankInfoEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerListeners$lambda$5(PostDetailBottomFragment this$0, CommentDeleteEvent commentDeleteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Integer childCount = commentDeleteEvent.getChildCount();
        this$0.updateCommentNum(false, childCount != null ? childCount.intValue() : 0);
        CommentAdapter commentAdapter = this$0.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.deleteCommentById(String.valueOf(commentDeleteEvent.getCommentId()));
    }

    public static final void registerListeners$lambda$6(PostDetailBottomFragment this$0, CommentAddEvent commentAddEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.insertNewComment(commentAddEvent.getParentCommentId(), commentAddEvent.getRefCommentId(), commentAddEvent.getRefUser(), commentAddEvent.getCommentId(), commentAddEvent.getContent(), commentAddEvent.getAudioMediaInfo(), commentAddEvent.getMentionList());
    }

    public static final void registerListeners$lambda$7(PostDetailBottomFragment this$0, CommentPraiseEvent commentPraiseEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommentAdapter commentAdapter = this$0.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.updateCommentPraiseStatus(commentPraiseEvent.getCommentId(), commentPraiseEvent.getIsPraise());
    }

    public static final void registerListeners$lambda$8(PostDetailBottomFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeAttention(attentionEvent.getHavanaId(), attentionEvent.getFollowStatus());
    }

    public static final void registerListeners$lambda$9(PostDetailBottomFragment this$0, VoteEvent voteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeVote(voteEvent.getPostId(), voteEvent.getVoteId(), voteEvent.getVoteOptionId());
    }

    public static final void registerListeners$lambda$11(PostDetailBottomFragment this$0, LikePostEvent likePostEvent) {
        PostInfo postInfo;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.source, likePostEvent.getSource()) || (postInfo = this$0.postInfo) == null || !Intrinsics.areEqual(postInfo.getId(), likePostEvent.getId())) {
            return;
        }
        postInfo.setPraise(String.valueOf(likePostEvent.isPraise()));
        postInfo.setPraiseCount(likePostEvent.getPraiseCount());
        this$0.updateLikeStatus();
    }

    public static final void registerListeners$lambda$12(PostDetailBottomFragment this$0, DownloadEvent downloadEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeDownLoadView(downloadEvent.getFileId(), downloadEvent.getStatus(), downloadEvent.getProgress());
    }

    public static final void registerListeners$lambda$13(PostDetailBottomFragment this$0, FlowerRankInfoEvent flowerRankInfoEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeFlowerRankInfo(flowerRankInfoEvent.getPostId(), flowerRankInfoEvent.getFlowerRankInfo());
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<PostInfo>> postDetailInfo = getViewModel().getPostDetailInfo();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<BaseResponse<PostInfo>, Unit> function1 = new Function1<BaseResponse<PostInfo>, Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$registerDataChange$1$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n1#2:575\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<PostInfo> $response;
                int label;
                final /* synthetic */ PostDetailBottomFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PostDetailBottomFragment postDetailBottomFragment, BaseResponse<PostInfo> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = postDetailBottomFragment;
                    this.$response = baseResponse;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$response, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.hideLoading();
                    BaseResponse<PostInfo> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful()) {
                        this.this$0.updateData(this.$response.getData());
                        return Unit.INSTANCE;
                    }
                    ErrorCode code = this.$response.getCode();
                    String value = code != null ? code.getValue() : null;
                    if (!Intrinsics.areEqual(value, Resource.getString(R$string.error_code_post_not_found)) && (this.this$0.getViewModel().hasCache(this.this$0.postId) || this.this$0.outerPostInfo != null)) {
                        return Unit.INSTANCE;
                    }
                    if (Intrinsics.areEqual(value, Resource.getString(R$string.error_code_post_not_found))) {
                        this.this$0.showPostNotFound();
                    } else {
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<PostInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<PostInfo> baseResponse) {
                CoroutineExtensionsKt.launch$default(PostDetailBottomFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(PostDetailBottomFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        postDetailInfo.observe(viewLifecycleOwner, new Observer() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PostDetailBottomFragment.registerDataChange$lambda$14(function1, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData(PostInfo data) {
        if (data == null) {
            return;
        }
        this.postInfo = data;
        PostUserInfo user = data.getUser();
        PostModuleAdapter postModuleAdapter = null;
        this.havanaId = user != null ? user.getId() : null;
        PostUserInfo user2 = data.getUser();
        this.lastFollowStatus = user2 != null ? user2.getFollowedStatus() : null;
        CommentAdapter commentAdapter = this.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        PostUserInfo user3 = data.getUser();
        commentAdapter.updatePostUserId(user3 != null ? user3.getId() : null);
        PAGView pAGView = this.pagLike;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
            pAGView = null;
        }
        ViewExtensionsKt.gone(pAGView);
        updateLikeStatus();
        updateChatEntrance();
        updateCommentCountView();
        PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
        if (postModuleAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        } else {
            postModuleAdapter = postModuleAdapter2;
        }
        postModuleAdapter.setItem(data);
    }

    public final void updateCommentCountView() {
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String commentCount = postInfo.getCommentCount();
            TextView textView = null;
            if (commentCount == null || StringsKt__StringsJVMKt.isBlank(commentCount) || Intrinsics.areEqual(postInfo.getCommentCount(), "0")) {
                TextView textView2 = this.tvCommentCount;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCommentCount");
                } else {
                    textView = textView2;
                }
                ViewExtensionsKt.gone(textView);
                return;
            }
            TextView textView3 = this.tvCommentCount;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCommentCount");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            TextView textView4 = this.tvCommentCount;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCommentCount");
            } else {
                textView = textView4;
            }
            textView.setText(postInfo.getCommentCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPostNotFound() {
        String str = this.postId;
        if (str != null) {
            PostDetailCacheHelper.INSTANCE.remove(str);
        }
        ToastUtils.showToast$default(Resource.getString(R$string.post_not_found), 0, 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$likePost$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$likePost$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF, 350, 360, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment$likePost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n1#2:575\n*E\n"})
    public static final class C218451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDoubleClick;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218451(boolean z, Continuation<? super C218451> continuation) {
            super(2, continuation);
            this.$isDoubleClick = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailBottomFragment.this.new C218451(this.$isDoubleClick, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                PAGView pAGView = PostDetailBottomFragment.this.pagLike;
                PAGView pAGView2 = null;
                if (pAGView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    pAGView = null;
                }
                if (pAGView.isPlaying()) {
                    return Unit.INSTANCE;
                }
                PostInfo postInfo = PostDetailBottomFragment.this.postInfo;
                if (postInfo != null) {
                    boolean z = this.$isDoubleClick;
                    final PostDetailBottomFragment postDetailBottomFragment = PostDetailBottomFragment.this;
                    if (z && (strIsPraise = postInfo.isPraise()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boxing.boxBoolean(true))) {
                        return Unit.INSTANCE;
                    }
                    String strIsPraise2 = postInfo.isPraise();
                    if (strIsPraise2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise2), Boxing.boxBoolean(true))) {
                        PAGView pAGView3 = postDetailBottomFragment.pagLike;
                        if (pAGView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                        } else {
                            pAGView2 = pAGView3;
                        }
                        ViewExtensionsKt.gone(pAGView2);
                        postDetailBottomFragment.updateLikeNum(false);
                        postDetailBottomFragment.updateLikeStatus();
                        String str = postDetailBottomFragment.postId;
                        if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                            long jLongValue = longOrNull2.longValue();
                            PostViewModel viewModel = postDetailBottomFragment.getViewModel();
                            this.label = 3;
                            obj = viewModel.praisePost(jLongValue, false, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    VibratorUtil.INSTANCE.thumbUpVibration();
                    PAGView pAGView4 = postDetailBottomFragment.pagLike;
                    if (pAGView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                        pAGView4 = null;
                    }
                    ViewExtensionsKt.visible(pAGView4);
                    PAGView pAGView5 = postDetailBottomFragment.pagLike;
                    if (pAGView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                        pAGView5 = null;
                    }
                    PAGViewExtensionsKt.safePlay(pAGView5);
                    PAGView pAGView6 = postDetailBottomFragment.pagLike;
                    if (pAGView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                    } else {
                        pAGView2 = pAGView6;
                    }
                    pAGView2.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$likePost$1$1$2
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
                            PAGView pAGView7 = postDetailBottomFragment.pagLike;
                            if (pAGView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pagLike");
                                pAGView7 = null;
                            }
                            ViewExtensionsKt.gone(pAGView7);
                        }
                    });
                    postDetailBottomFragment.updateLikeNum(true);
                    postDetailBottomFragment.updateLikeStatus();
                    String str2 = postDetailBottomFragment.postId;
                    if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                        long jLongValue2 = longOrNull.longValue();
                        PostViewModel viewModel2 = postDetailBottomFragment.getViewModel();
                        this.label = 4;
                        if (viewModel2.praisePost(jLongValue2, true, this) == coroutine_suspended) {
                            return coroutine_suspended;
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

    public static /* synthetic */ void likePost$default(PostDetailBottomFragment postDetailBottomFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        postDetailBottomFragment.likePost(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void likePost(boolean isDoubleClick) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C218451(isDoubleClick, null), 2, (Object) null);
    }

    public final void updateLikeStatus() {
        Integer intOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            ImageView imageView = this.ivLike;
            TextView textView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLike");
                imageView = null;
            }
            String strIsPraise = postInfo.isPraise();
            imageView.setImageResource((strIsPraise == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise), Boolean.TRUE)) ? R$drawable.ic_input_like : R$drawable.ic_input_liked);
            TextView textView2 = this.tvLikeNum;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                textView2 = null;
            }
            Resource resource = Resource.INSTANCE;
            String strIsPraise2 = postInfo.isPraise();
            textView2.setTextColor(resource.getColor((strIsPraise2 == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise2), Boolean.TRUE)) ? R$color.color_999999 : R$color.color_FF485E));
            String praiseCount = postInfo.getPraiseCount();
            if (Math.max((praiseCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) == null) ? 0 : intOrNull.intValue(), 0) == 0) {
                TextView textView3 = this.tvLikeNum;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                } else {
                    textView = textView3;
                }
                ViewExtensionsKt.gone(textView);
                return;
            }
            TextView textView4 = this.tvLikeNum;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                textView4 = null;
            }
            ViewExtensionsKt.visible(textView4);
            TextView textView5 = this.tvLikeNum;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            } else {
                textView = textView5;
            }
            textView.setText(postInfo.getPraiseCount());
        }
    }

    private final void updateChatEntrance() {
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String str = this.loginUserId;
            PostUserInfo user = postInfo.getUser();
            ConstraintLayout constraintLayout = null;
            if (Intrinsics.areEqual(str, user != null ? user.getId() : null)) {
                ConstraintLayout constraintLayout2 = this.clChat;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clChat");
                } else {
                    constraintLayout = constraintLayout2;
                }
                ViewExtensionsKt.gone(constraintLayout);
                return;
            }
            ConstraintLayout constraintLayout3 = this.clChat;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clChat");
            } else {
                constraintLayout = constraintLayout3;
            }
            ViewExtensionsKt.visible(constraintLayout);
        }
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

    private final void updateCommentNum(boolean plus, int childCount) {
        Integer intOrNull;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null) {
            String commentCount = postInfo.getCommentCount();
            int iMax = Math.max(0, (commentCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(commentCount)) == null) ? 0 : intOrNull.intValue());
            if (plus) {
                int i = iMax + 1;
                String strValueOf = String.valueOf(i);
                String id = postInfo.getId();
                if (id != null) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPostEvent(id, String.valueOf(i)), false, false, 4, null);
                }
                postInfo.setCommentCount(strValueOf);
            } else {
                if (iMax <= 0) {
                    return;
                }
                int i2 = (iMax - 1) - childCount;
                String id2 = postInfo.getId();
                if (id2 != null) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPostEvent(id2, String.valueOf(i2)), false, false, 4, null);
                }
                PostInfo postInfo2 = this.postInfo;
                if (postInfo2 != null) {
                    postInfo2.setCommentCount(String.valueOf(i2));
                }
            }
            updateCommentCountView();
        }
    }

    private final void insertNewComment(String parentId, String refId, PostUserInfo refUser, String commentId, String content, PostInfo.AudioMediaInfo audioMediaInfo, List<MentionUser> mentionList) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        PostInfo.Comment comment = new PostInfo.Comment(commentId, content, strValueOf, "true", value != null ? getMapper().transform(value, -1) : null, null, "false", "0", parentId, refId, refUser, 0, null, null, audioMediaInfo != null ? CommunitySourceType.AUD.getType() : null, null, audioMediaInfo, null, 131072, null);
        comment.setMentionList(mentionList);
        CommentAdapter commentAdapter = this.commentAdapter;
        if (commentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentAdapter");
            commentAdapter = null;
        }
        commentAdapter.insertComment(comment);
        updateCommentNum(true, 0);
    }

    private final void makeAttention(String havanaId, String followStatus) {
        PostUserInfo user;
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        PostModuleAdapter postModuleAdapter = null;
        if (Intrinsics.areEqual((postInfo == null || (user = postInfo.getUser()) == null) ? null : user.getId(), havanaId)) {
            PostInfo postInfo2 = this.postInfo;
            PostUserInfo user2 = postInfo2 != null ? postInfo2.getUser() : null;
            if (user2 != null) {
                user2.setFollowedStatus(followStatus);
            }
            PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
            if (postModuleAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            } else {
                postModuleAdapter = postModuleAdapter2;
            }
            postModuleAdapter.setItem(this.postInfo);
        }
    }

    private final void makeFlowerRankInfo(String postId, FlowerRankInfo flowerRankInfo) {
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        PostModuleAdapter postModuleAdapter = null;
        if (!Intrinsics.areEqual(postInfo != null ? postInfo.getId() : null, postId) || flowerRankInfo == null) {
            return;
        }
        PostInfo postInfo2 = this.postInfo;
        if (postInfo2 != null) {
            postInfo2.setPointLeaderboard(flowerRankInfo);
        }
        PostModuleAdapter postModuleAdapter2 = this.postModuleAdapter;
        if (postModuleAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        } else {
            postModuleAdapter = postModuleAdapter2;
        }
        postModuleAdapter.setItem(this.postInfo);
    }

    private final void makeDownLoadView(String postId, String status, Integer progress) {
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo = this.postInfo;
        RecyclerView.Adapter adapter = null;
        if (Intrinsics.areEqual(postInfo != null ? postInfo.getId() : null, postId)) {
            PostModuleAdapter postModuleAdapter = this.postModuleAdapter;
            if (postModuleAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
            } else {
                adapter = postModuleAdapter;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_download_file", new DownloadInfo(postId, status, progress));
            Unit unit = Unit.INSTANCE;
            adapter.notifyItemChanged(0, bundle);
        }
    }

    private final void makeVote(String postId, String voteId, String voteOptionId) {
        PostInfo postInfo;
        PostInfo.Vote vote;
        List<PostInfo.VoteOptions> voteOptions;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        if (this.postModuleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
        }
        PostInfo postInfo2 = this.postInfo;
        if (!Intrinsics.areEqual(postInfo2 != null ? postInfo2.getId() : null, postId) || (postInfo = this.postInfo) == null || (vote = postInfo.getVote()) == null) {
            return;
        }
        List<PostInfo.VoteOptions> voteOptions2 = vote.getVoteOptions();
        if ((voteOptions2 == null || getVoteManager().isAllowVote(voteOptions2)) && (voteOptions = vote.getVoteOptions()) != null) {
            for (PostInfo.VoteOptions voteOptions3 : voteOptions) {
                if (Intrinsics.areEqual(vote.getVoteId(), voteId)) {
                    if (Intrinsics.areEqual(voteOptions3 != null ? voteOptions3.getVoteOptionId() : null, voteOptionId)) {
                        voteOptions3.setUserVoted("true");
                        String votedCount = voteOptions3.getVotedCount();
                        voteOptions3.setVotedCount(String.valueOf(((votedCount == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount)) == null) ? 0 : intOrNull3.intValue()) + 1));
                        String votedUserCount = vote.getVotedUserCount();
                        vote.setVotedUserCount(String.valueOf(((votedUserCount == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(votedUserCount)) == null) ? 0 : intOrNull2.intValue()) + 1));
                        String votedCount2 = vote.getVotedCount();
                        vote.setVotedCount(String.valueOf(((votedCount2 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount2)) == null) ? 0 : intOrNull.intValue()) + 1));
                        vote.setDisplayResult("true");
                        PostModuleAdapter postModuleAdapter = this.postModuleAdapter;
                        if (postModuleAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("postModuleAdapter");
                            postModuleAdapter = null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("key_vote", voteOptionId);
                        Unit unit = Unit.INSTANCE;
                        postModuleAdapter.notifyItemChanged(0, bundle);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$showFlowerBoard$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C218521 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218521(String str, String str2) {
            super(0);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PostDetailBottomFragment postDetailBottomFragment = PostDetailBottomFragment.this;
            Handler handler = new Handler(Looper.getMainLooper());
            final PostDetailBottomFragment postDetailBottomFragment2 = PostDetailBottomFragment.this;
            final String str = this.$id;
            final String str2 = this.$havanaId;
            handler.postDelayed(new Runnable() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment$showFlowerBoard$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PostDetailBottomFragment.C218521.invoke$lambda$1$lambda$0(postDetailBottomFragment2, str, str2);
                }
            }, 100L);
            postDetailBottomFragment.handler = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(PostDetailBottomFragment this$0, String id, String havanaId) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(id, "$id");
            Intrinsics.checkNotNullParameter(havanaId, "$havanaId");
            this$0.sendFlower(id, havanaId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFlowerBoard(String id, String havanaId) {
        FlowerRankDialog flowerRankDialogNewInstance = FlowerRankDialog.INSTANCE.newInstance(FlowerBizType.DZ_POST.getType(), id, new C218521(id, havanaId));
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        flowerRankDialogNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFlower(String id, String havanaId) {
        String strIsOneself;
        PostInfo postInfo = this.postInfo;
        if (postInfo != null && (strIsOneself = postInfo.isOneself()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsOneself), Boolean.TRUE)) {
            ToastUtils.showToast$default(Resource.getString(R$string.not_send_flower_to_oneself), 0, 2, null);
        } else {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C218511(id, havanaId, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$sendFlower$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$sendFlower$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218511(String str, String str2, Continuation<? super C218511> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailBottomFragment.this.new C218511(this.$id, this.$havanaId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                FragmentActivity activity = PostDetailBottomFragment.this.getActivity();
                if (activity == null) {
                    return Unit.INSTANCE;
                }
                final String str = this.$id;
                final String str2 = this.$havanaId;
                final PostDetailBottomFragment postDetailBottomFragment = PostDetailBottomFragment.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PostDetailBottomFragment.sendFlower.1.1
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
                        SendFlowerDialog sendFlowerDialogNewInstance$default = SendFlowerDialog.Companion.newInstance$default(SendFlowerDialog.INSTANCE, FlowerBizType.DZ_POST.getType(), str, str2, null, 8, null);
                        FragmentManager childFragmentManager = postDetailBottomFragment.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                        sendFlowerDialogNewInstance$default.show(childFragmentManager, (String) null);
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

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$onLoad$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$onLoad$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment$onLoad$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n1#2:575\n*E\n"})
    public static final class C218471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218471(Continuation<? super C218471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailBottomFragment.this.new C218471(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailBottomFragment.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    PostDetailBottomFragment postDetailBottomFragment = PostDetailBottomFragment.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel = postDetailBottomFragment.getViewModel();
                    this.label = 1;
                    if (viewModel.loadMoreComment(jLongValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C218471(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.PostDetailBottomFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: PostDetailBottomFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.PostDetailBottomFragment$onFailRetry$1", m86453f = "PostDetailBottomFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailBottomFragment.kt\ncom/tmall/campus/community/post/ui/PostDetailBottomFragment$onFailRetry$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n1#2:575\n*E\n"})
    public static final class C218461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218461(Continuation<? super C218461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostDetailBottomFragment.this.new C218461(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = PostDetailBottomFragment.this.postId;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    PostDetailBottomFragment postDetailBottomFragment = PostDetailBottomFragment.this;
                    long jLongValue = longOrNull.longValue();
                    PostViewModel viewModel = postDetailBottomFragment.getViewModel();
                    this.label = 1;
                    if (viewModel.loadMoreComment(jLongValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C218461(null), 3, (Object) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String postIDKey = CommunityUIUtils.INSTANCE.getPostIDKey(this.postId);
        if (postIDKey != null) {
            CommentKVPreferences commentKVPreferences = CommentKVPreferences.INSTANCE;
            if (commentKVPreferences.containsKey(postIDKey)) {
                commentKVPreferences.remove(postIDKey);
            }
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        makeAttention(havanaId, followStatus);
    }
}
