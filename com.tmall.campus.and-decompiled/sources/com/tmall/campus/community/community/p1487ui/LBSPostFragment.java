package com.tmall.campus.community.community.p1487ui;

import android.R;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.CampusChangeEvent;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostTabType;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.LBSPostAdapter;
import com.tmall.campus.community.community.bean.RefreshInnerEvent;
import com.tmall.campus.community.community.bean.TopPostRetractEvent;
import com.tmall.campus.community.community.widget.EmptyPostView;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.manager.VoteManager;
import com.tmall.campus.community.post.p1489ui.CommentHelper;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.VideoReleaseEvent;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.enums.PostOperate;
import com.tmall.campus.p1499ui.event.DownloadEvent;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.DeletePostEvent;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.VideoAutoPlayManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LBSPostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001~B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020;H\u0002J\u0012\u0010=\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0010\u0010@\u001a\u00020;2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020?H\u0002J\b\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020HH\u0002J\n\u0010I\u001a\u0004\u0018\u00010HH\u0016J\b\u0010J\u001a\u00020\u0000H\u0016J\u0010\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020;H\u0016J\u0010\u0010O\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010P\u001a\u00020;2\u0006\u0010Q\u001a\u00020RH\u0016J\b\u0010S\u001a\u00020;H\u0002J\b\u0010T\u001a\u00020\u0013H\u0016J\u0018\u0010U\u001a\u00020;2\u0006\u0010V\u001a\u00020H2\u0006\u0010W\u001a\u00020HH\u0002J'\u0010X\u001a\u00020;2\u0006\u0010A\u001a\u00020H2\u0006\u0010Y\u001a\u00020H2\b\u0010Z\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0002\u0010[J\u0010\u0010\\\u001a\u00020;2\u0006\u0010A\u001a\u00020BH\u0002J \u0010]\u001a\u00020;2\u0006\u0010A\u001a\u00020H2\u0006\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020HH\u0002J\b\u0010`\u001a\u00020\u0013H\u0016J\b\u0010a\u001a\u00020;H\u0016J\b\u0010b\u001a\u00020;H\u0016J\b\u0010c\u001a\u00020;H\u0016J\b\u0010d\u001a\u00020;H\u0016J\u0006\u0010e\u001a\u00020;J\u001f\u0010f\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010g\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010hJ\u0016\u0010i\u001a\u00020;2\u0006\u0010j\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010kJ\b\u0010l\u001a\u00020;H\u0002J\b\u0010m\u001a\u00020;H\u0002J\b\u0010n\u001a\u00020;H\u0002J\b\u0010o\u001a\u00020;H\u0002J\u001c\u0010p\u001a\u00020;2\b\u0010q\u001a\u0004\u0018\u00010H2\b\u0010A\u001a\u0004\u0018\u00010HH\u0002J\u0017\u0010r\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0002\u0010sJ\u0018\u0010t\u001a\u00020;2\u0006\u0010u\u001a\u00020H2\u0006\u0010V\u001a\u00020HH\u0002J\b\u0010v\u001a\u00020;H\u0002J\b\u0010w\u001a\u00020;H\u0002J\u0010\u0010x\u001a\u00020;2\u0006\u0010y\u001a\u00020\u0013H\u0016J\u0018\u0010z\u001a\u00020;2\u0006\u0010V\u001a\u00020H2\u0006\u0010W\u001a\u00020HH\u0016J\u0018\u0010{\u001a\u00020;2\u0006\u0010|\u001a\u00020}2\u0006\u0010A\u001a\u00020BH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\u00020$X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b-\u0010.R\u001b\u00100\u001a\u0002018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b2\u00103R\u001d\u00105\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b7\u00108¨\u0006\u007f"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/LBSPostFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "Lkotlin/Lazy;", "commentHelper", "Lcom/tmall/campus/community/post/ui/CommentHelper;", "getCommentHelper", "()Lcom/tmall/campus/community/post/ui/CommentHelper;", "commentHelper$delegate", "isFirstResumed", "", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "postAdapter", "Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "getPostAdapter", "()Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "setPostAdapter", "(Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;)V", "postViewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getPostViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "postViewModel$delegate", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "setRefreshLayout", "(Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;)V", "rvCommunity", "Landroidx/recyclerview/widget/RecyclerView;", "videoAutoPlayManager", "Lcom/tmall/common/community/VideoAutoPlayManager;", "getVideoAutoPlayManager", "()Lcom/tmall/common/community/VideoAutoPlayManager;", "videoAutoPlayManager$delegate", "viewModel", "Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "getViewModel", "()Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "viewModel$delegate", "voteManager", "Lcom/tmall/campus/community/post/manager/VoteManager;", "getVoteManager", "()Lcom/tmall/campus/community/post/manager/VoteManager;", "voteManager$delegate", "autoRefresh", "", "checkAndPlayVisibleVideo", "commentPost", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "deletePost", "postId", "", "doChat", "postInfo", "getFragmentLayoutId", "", "getOwnerKey", "", "getPageName", "getPageObject", "initAdapter", AtomString.ATOM_EXT_context, "Landroid/content/Context;", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "insertReviewPost", "isSupportMultiPageEvent", "makeAttention", "havanaId", "followStatus", "makeDownLoadView", "status", "progress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "makePostPublic", "makeVote", "voteId", "voteOptionId", "needInsertPost", "onFailRetry", "onLoad", MessageID.onPause, "onResume", "onTabReselected", "praisePost", "isPraise", "(Ljava/lang/Long;Z)V", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerCampusChangeEvent", "registerDataChange", "registerPostRetractListener", "registerUserLoginEvent", "reportUserPost", "userId", "retractToppingPost", "(Ljava/lang/Long;)V", "sendFlower", "id", "stopRefresh", "updateCurLocation", "updateFollowStatus", "hasFollow", "updateFollowView", "updatePostStatus", "operate", "Lcom/tmall/campus/ui/enums/PostOperate;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nLBSPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostFragment.kt\ncom/tmall/campus/community/community/ui/LBSPostFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,593:1\n1#2:594\n1559#3:595\n1590#3,4:596\n1559#3:600\n1590#3,3:601\n1855#3,2:604\n1593#3:606\n29#4:607\n*S KotlinDebug\n*F\n+ 1 LBSPostFragment.kt\ncom/tmall/campus/community/community/ui/LBSPostFragment\n*L\n302#1:595\n302#1:596,4\n313#1:600\n313#1:601,3\n317#1:604,2\n313#1:606\n349#1:607\n*E\n"})
public class LBSPostFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;
    public boolean isFirstResumed;

    @Nullable
    public LinearLayoutManager layoutManager;

    @Nullable
    public FindPartnerResourceCode.LocationInfo locationInfo;
    public LBSPostAdapter postAdapter;
    public SmartRefreshLayout refreshLayout;
    public RecyclerView rvCommunity;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CommunityViewModel>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CommunityViewModel invoke() {
            return (CommunityViewModel) new ViewModelProvider(this.this$0).get(CommunityViewModel.class);
        }
    });

    /* JADX INFO: renamed from: postViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postViewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$postViewModel$2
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
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$attentionManager$2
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

    /* JADX INFO: renamed from: voteManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy voteManager = LazyKt__LazyJVMKt.lazy(new Function0<VoteManager>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$voteManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final VoteManager invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return new VoteManager(activity);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: videoAutoPlayManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoAutoPlayManager = LazyKt__LazyJVMKt.lazy(new Function0<VideoAutoPlayManager>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$videoAutoPlayManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoAutoPlayManager invoke() {
            return new VideoAutoPlayManager();
        }
    });

    /* JADX INFO: renamed from: commentHelper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commentHelper = LazyKt__LazyJVMKt.lazy(new Function0<CommentHelper>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$commentHelper$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final CommentHelper invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity == null) {
                return null;
            }
            final LBSPostFragment lBSPostFragment = this.this$0;
            return new CommentHelper(activity, new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$commentHelper$2$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String postId) {
                    int iItemIndexOfFirst;
                    Long longOrNull;
                    Intrinsics.checkNotNullParameter(postId, "postId");
                    LBSPostAdapter postAdapter = lBSPostFragment.getPostAdapter();
                    PostInfo postInfoById = postAdapter.getPostInfoById(postId);
                    if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
                        return;
                    }
                    PostInfo postInfo = (PostInfo) postAdapter.getItems().get(iItemIndexOfFirst);
                    String commentCount = postInfoById.getCommentCount();
                    postInfo.setCommentCount(String.valueOf(((commentCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentCount)) == null) ? 0L : longOrNull.longValue()) + 1));
                    Bundle bundle = new Bundle();
                    bundle.putString("key_comment", ((PostInfo) postAdapter.getItems().get(iItemIndexOfFirst)).getCommentCount());
                    Unit unit = Unit.INSTANCE;
                    postAdapter.notifyItemChanged(iItemIndexOfFirst, bundle);
                }
            });
        }
    });

    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PostOperate.values().length];
            try {
                iArr[PostOperate.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostOperate.MAKE_PUBLIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$refresh$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {549}, m86456m = "refresh$suspendImpl", m86457n = {}, m86458s = {})
    public static final class C216391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C216391(Continuation<? super C216391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LBSPostFragment.refresh$suspendImpl(LBSPostFragment.this, false, (Continuation<? super Unit>) this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    public LBSPostFragment getPageObject() {
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public boolean isSupportMultiPageEvent() {
        return true;
    }

    public boolean needInsertPost() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
    }

    public void updateFollowStatus(boolean hasFollow) {
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    @NotNull
    public final LBSPostAdapter getPostAdapter() {
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        if (lBSPostAdapter != null) {
            return lBSPostAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
        return null;
    }

    public final void setPostAdapter(@NotNull LBSPostAdapter lBSPostAdapter) {
        Intrinsics.checkNotNullParameter(lBSPostAdapter, "<set-?>");
        this.postAdapter = lBSPostAdapter;
    }

    @NotNull
    public final SmartRefreshLayout getRefreshLayout() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            return smartRefreshLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    public final void setRefreshLayout(@NotNull SmartRefreshLayout smartRefreshLayout) {
        Intrinsics.checkNotNullParameter(smartRefreshLayout, "<set-?>");
        this.refreshLayout = smartRefreshLayout;
    }

    @NotNull
    public final CommunityViewModel getViewModel() {
        return (CommunityViewModel) this.viewModel.getValue();
    }

    public final PostViewModel getPostViewModel() {
        return (PostViewModel) this.postViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AttentionManager getAttentionManager() {
        return (AttentionManager) this.attentionManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoteManager getVoteManager() {
        return (VoteManager) this.voteManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoAutoPlayManager getVideoAutoPlayManager() {
        return (VideoAutoPlayManager) this.videoAutoPlayManager.getValue();
    }

    public final CommentHelper getCommentHelper() {
        return (CommentHelper) this.commentHelper.getValue();
    }

    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/LBSPostFragment$Companion;", "", "()V", "KEY_FOLLOWSTATUS", "", "KEY_HAVANAID", "KEY_LOCATION", "VALUE_TRUE", "newInstance", "Lcom/tmall/campus/community/community/ui/LBSPostFragment;", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final LBSPostFragment newInstance(@NotNull FindPartnerResourceCode.LocationInfo locationInfo) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            LBSPostFragment lBSPostFragment = new LBSPostFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            lBSPostFragment.setArguments(bundle);
            return lBSPostFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_lbs_post;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("community_location_info") : null;
        this.locationInfo = serializable instanceof FindPartnerResourceCode.LocationInfo ? (FindPartnerResourceCode.LocationInfo) serializable : null;
        updateCurLocation();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.rv_community);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvCommunity = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setRefreshLayout((SmartRefreshLayout) viewFindViewById2);
        setLoadingBgColor(R.color.transparent);
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        getRefreshLayout().setRefreshHeader(new PostRefreshHeader(context));
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda3
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                LBSPostFragment.initView$lambda$1$lambda$0(this.f$0, refreshLayout);
            }
        });
        Context context2 = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        initRecyclerView(context2);
        registerDataChange();
        registerPostRetractListener();
    }

    public static final void initView$lambda$1$lambda$0(LBSPostFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new LBSPostFragment$initView$1$1$1(this$0, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void autoRefresh() {
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        getRefreshLayout().autoRefresh();
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new RefreshInnerEvent(true), false, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new RefreshInnerEvent(false), false, false, 4, null);
        getRefreshLayout().finishRefresh();
    }

    private final void initRecyclerView(Context context) {
        initAdapter(context);
        RecyclerView recyclerView = this.rvCommunity;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        RecyclerView recyclerView3 = this.rvCommunity;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView3 = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.layoutManager = (LinearLayoutManager) layoutManager;
        RecyclerView recyclerView4 = this.rvCommunity;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment.initRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView5, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                super.onScrollStateChanged(recyclerView5, newState);
                if (newState == 0) {
                    LBSPostFragment.this.checkAndPlayVisibleVideo();
                }
            }
        });
        CommunityViewModel viewModel = getViewModel();
        viewModel.setPostAdapter(getPostAdapter());
        MutableLiveData<LoadState> loadState = viewModel.getLoadState();
        final LBSPostFragment$initRecyclerView$3$1 lBSPostFragment$initRecyclerView$3$1 = new LBSPostFragment$initRecyclerView$3$1(this);
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda14
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.initRecyclerView$lambda$4$lambda$3(lBSPostFragment$initRecyclerView$3$1, obj);
            }
        });
        viewModel.setOnLBSRefreshListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initRecyclerView$3$2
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
                FindPartnerResourceCode.LocationInfo locationInfo = this.this$0.locationInfo;
                if (locationInfo != null) {
                    Integer tabType = locationInfo.getTabType();
                    int type = PostTabType.FIND_TAB.getType();
                    if (tabType != null && tabType.intValue() == type) {
                        return;
                    }
                }
                if (this.this$0.getRefreshLayout().isRefreshing()) {
                    return;
                }
                LoadingExtensionsKt.showCommunityLoading(this.this$0);
            }
        });
    }

    public static final void initRecyclerView$lambda$4$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndPlayVisibleVideo() {
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        VideoAutoPlayManager.manageAllVideoPlayback$default(videoAutoPlayManager, recyclerView, null, 2, null);
    }

    public final void initAdapter(Context context) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        LBSPostAdapter lBSPostAdapter = new LBSPostAdapter(childFragmentManager, FindPartnerSource.HOME_PAGE_TAB);
        lBSPostAdapter.setOnStartChatListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo) {
                invoke2(postInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.doChat(it);
            }
        });
        lBSPostAdapter.setOnPublicPostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable final String str) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    final LBSPostFragment lBSPostFragment = this.this$0;
                    PostDetailUtils.INSTANCE.showPublicOrDeleteDialog(activity, PostOperate.MAKE_PUBLIC, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$2$1$1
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
                            Long longOrNull;
                            String str2 = str;
                            if (str2 == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) == null) {
                                return;
                            }
                            lBSPostFragment.updatePostStatus(PostOperate.MAKE_PUBLIC, longOrNull.longValue());
                        }
                    });
                }
            }
        });
        lBSPostAdapter.setOnDeletePostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable final String str) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    final LBSPostFragment lBSPostFragment = this.this$0;
                    PostDetailUtils.INSTANCE.showPublicOrDeleteDialog(activity, PostOperate.DELETE, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$3$1$1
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
                            Long longOrNull;
                            String str2 = str;
                            if (str2 == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) == null) {
                                return;
                            }
                            lBSPostFragment.updatePostStatus(PostOperate.DELETE, longOrNull.longValue());
                        }
                    });
                }
            }
        });
        lBSPostAdapter.setOnReportListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$4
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
            public final void invoke2(@Nullable String str, @Nullable String str2) {
                this.this$0.reportUserPost(str, str2);
            }
        });
        lBSPostAdapter.setOnHeaderClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$5
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                invoke(bool.booleanValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                Context context2 = this.this$0.getContext();
                if (context2 != null) {
                    PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, context2, z, id, null, 8, null);
                }
            }
        });
        lBSPostAdapter.setOnSendFlowerListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$6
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
            public final void invoke2(@NotNull String postId, @NotNull String havanaId) {
                Intrinsics.checkNotNullParameter(postId, "postId");
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                this.this$0.sendFlower(postId, havanaId);
            }
        });
        lBSPostAdapter.setOnLoginVerifyRefreshListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$7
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
                this.this$0.autoRefresh();
            }
        });
        lBSPostAdapter.setOnLikePostListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$8
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, boolean z) {
                this.this$0.praisePost(str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, z);
            }
        });
        lBSPostAdapter.setOnTopRetractListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.retractToppingPost(StringsKt__StringNumberConversionsKt.toLongOrNull(it));
            }
        });
        lBSPostAdapter.setOnCommentOnListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostInfo postInfo) {
                invoke2(postInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.commentPost(it);
            }
        });
        lBSPostAdapter.setOnAttentionListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$11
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
            public final void invoke2(@NotNull String havanaId, @NotNull String followStatus) {
                Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                Logger.INSTANCE.viewClick("Page_zdz_homepage", BlockEnum.POST_FOLLOW_BUTTON.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("havanaId", havanaId), TuplesKt.m86450to("followStatus", followStatus))));
                AttentionManager attentionManager = this.this$0.getAttentionManager();
                if (attentionManager != null) {
                    attentionManager.postAttention(havanaId, followStatus, FollowChannal.POST_TAB);
                }
            }
        });
        lBSPostAdapter.setOnGuideUpgradeListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$12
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    PostDetailUtils.INSTANCE.showUpgrade(activity);
                }
            }
        });
        lBSPostAdapter.setOnVoteOptionClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$13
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
                VoteManager voteManager;
                if (str == null || StringsKt__StringsJVMKt.isBlank(str) || str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || str3 == null || StringsKt__StringsJVMKt.isBlank(str3) || (voteManager = this.this$0.getVoteManager()) == null) {
                    return;
                }
                voteManager.postVote(str, str2, str3);
            }
        });
        lBSPostAdapter.setOnLinkTagClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$14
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    CommunityUtils.INSTANCE.navigate(activity, url);
                }
            }
        });
        lBSPostAdapter.setOnSpecialLinkClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$1$15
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    CommunityUtils.INSTANCE.navigate(activity, url);
                }
            }
        });
        setPostAdapter(lBSPostAdapter);
        EmptyPostView emptyPostView = new EmptyPostView(context);
        emptyPostView.setOnEmptyPostListener(new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initAdapter$emptyPostView$1$1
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    PostUtils.openPostPage$default(PostUtils.INSTANCE, activity, null, 2, null);
                }
            }
        });
        this.adapterHelper = new QuickAdapterHelper.Builder(getPostAdapter()).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        getPostAdapter().setStateViewLayout(emptyPostView);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$sendFlower$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$sendFlower$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216421(String str, String str2, Continuation<? super C216421> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216421(this.$id, this.$havanaId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FragmentActivity activity = LBSPostFragment.this.getActivity();
                if (activity != null) {
                    final String str = this.$id;
                    final String str2 = this.$havanaId;
                    final LBSPostFragment lBSPostFragment = LBSPostFragment.this;
                    PostUtils postUtils = PostUtils.INSTANCE;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$sendFlower$1$1$1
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
                            FragmentManager childFragmentManager = lBSPostFragment.getChildFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                            sendFlowerDialogNewInstance$default.show(childFragmentManager, (String) null);
                        }
                    };
                    this.label = 1;
                    if (PostUtils.checkSendFlower$default(postUtils, activity, null, function0, this, 2, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFlower(String id, String havanaId) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216421(id, havanaId, null), 2, (Object) null);
    }

    public final void updatePostStatus(PostOperate operate, long postId) {
        int i = WhenMappings.$EnumSwitchMapping$0[operate.ordinal()];
        if (i == 1) {
            deletePost(postId);
        } else {
            if (i != 2) {
                return;
            }
            makePostPublic(postId);
        }
    }

    public final void deletePost(long postId) {
        LBSPostAdapter postAdapter = getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(String.valueOf(postId));
        if (postInfoById != null) {
            postAdapter.remove(postInfoById);
        }
        ToastUtils.showToast$default(Resource.getString(R$string.delete_success), 0, 2, null);
    }

    public final void makePostPublic(long postId) {
        int iItemIndexOfFirst;
        LBSPostAdapter postAdapter = getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(String.valueOf(postId));
        if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setTeamStatus("1");
        postAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    private final void makeAttention(String havanaId, String followStatus) {
        List<PostInfo> items = getPostAdapter().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PostInfo postInfo = (PostInfo) obj;
            PostUserInfo user = postInfo.getUser();
            if (Intrinsics.areEqual(user != null ? user.getId() : null, havanaId)) {
                PostUserInfo user2 = postInfo.getUser();
                if (user2 != null) {
                    user2.setFollowedStatus(followStatus);
                }
                LBSPostAdapter postAdapter = getPostAdapter();
                Bundle bundle = new Bundle();
                bundle.putString("key_attention", followStatus);
                Unit unit = Unit.INSTANCE;
                postAdapter.notifyItemChanged(i, bundle);
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    private final void makeVote(String postId, String voteId, String voteOptionId) {
        PostInfo.Vote vote;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        VoteManager voteManager;
        List<PostInfo> items = getPostAdapter().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PostInfo postInfo = (PostInfo) obj;
            if (Intrinsics.areEqual(postInfo.getId(), postId) && (vote = postInfo.getVote()) != null) {
                List<PostInfo.VoteOptions> voteOptions = vote.getVoteOptions();
                if (voteOptions != null && (voteManager = getVoteManager()) != null && !voteManager.isAllowVote(voteOptions)) {
                    return;
                }
                List<PostInfo.VoteOptions> voteOptions2 = vote.getVoteOptions();
                if (voteOptions2 != null) {
                    for (PostInfo.VoteOptions voteOptions3 : voteOptions2) {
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
                                LBSPostAdapter postAdapter = getPostAdapter();
                                Bundle bundle = new Bundle();
                                bundle.putString("key_vote", voteOptionId);
                                Unit unit = Unit.INSTANCE;
                                postAdapter.notifyItemChanged(i, bundle);
                            }
                        }
                    }
                }
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    private final void makeDownLoadView(String postId, String status, Integer progress) {
        int iItemIndexOfFirst;
        LBSPostAdapter postAdapter = getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(postId);
        if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        LBSPostAdapter postAdapter2 = getPostAdapter();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_download_file", new DownloadInfo(postId, status, progress));
        Unit unit = Unit.INSTANCE;
        postAdapter2.notifyItemChanged(iItemIndexOfFirst, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportUserPost(String userId, String postId) {
        String report_user_url;
        if (userId == null || StringsKt__StringsJVMKt.isBlank(userId) || postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return;
        }
        try {
            Uri uri = Uri.parse(LocalUrlConfig.INSTANCE.getREPORT_USER_URL());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String string = uri.buildUpon().appendQueryParameter("postId", postId).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            report_user_url = string + Typography.amp + ("reportUserId=" + userId);
        } catch (Exception unused) {
            report_user_url = LocalUrlConfig.INSTANCE.getREPORT_USER_URL();
        }
        RouterExtensionsKt.openWebViewUrl(this, report_user_url);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$praisePost$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$praisePost$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPraise;
        final /* synthetic */ Long $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216381(Long l, boolean z, Continuation<? super C216381> continuation) {
            super(2, continuation);
            this.$postId = l;
            this.$isPraise = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216381(this.$postId, this.$isPraise, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Long longOrNull;
            Long longOrNull2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LBSPostAdapter postAdapter = LBSPostFragment.this.getPostAdapter();
                    Long l = this.$postId;
                    boolean z = this.$isPraise;
                    PostInfo postInfoById = postAdapter.getPostInfoById(l.toString());
                    if (postInfoById != null) {
                        int iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById);
                        if (iItemIndexOfFirst == -1) {
                            return Unit.INSTANCE;
                        }
                        postAdapter.getItems().get(iItemIndexOfFirst).setPraise(String.valueOf(z));
                        PostInfo postInfo = postAdapter.getItems().get(iItemIndexOfFirst);
                        String praiseCount = postInfoById.getPraiseCount();
                        String strValueOf = null;
                        if ((praiseCount != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount) : null) != null) {
                            long jLongValue = 0;
                            if (z) {
                                String praiseCount2 = postInfoById.getPraiseCount();
                                if (praiseCount2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount2)) != null) {
                                    jLongValue = longOrNull2.longValue();
                                }
                                strValueOf = String.valueOf(jLongValue + 1);
                            } else {
                                String praiseCount3 = postInfoById.getPraiseCount();
                                if (praiseCount3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(praiseCount3)) != null) {
                                    jLongValue = longOrNull.longValue();
                                }
                                strValueOf = String.valueOf(jLongValue - 1);
                            }
                        } else if (z) {
                            strValueOf = "1";
                        }
                        postInfo.setPraiseCount(strValueOf);
                    }
                    PostViewModel postViewModel = LBSPostFragment.this.getPostViewModel();
                    long jLongValue2 = this.$postId.longValue();
                    boolean z2 = this.$isPraise;
                    this.label = 1;
                    if (postViewModel.praisePost(jLongValue2, z2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void praisePost(Long postId, boolean isPraise) {
        if (postId == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216381(postId, isPraise, null), 2, (Object) null);
    }

    public final void retractToppingPost(Long postId) {
        if (postId == null) {
            return;
        }
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new TopPostRetractEvent(postId.toString()), false, false, 4, null);
    }

    public final void commentPost(PostInfo data) {
        CommentHelper commentHelper;
        if (data != null) {
            String commentCount = data.getCommentCount();
            if (commentCount == null || StringsKt__StringsJVMKt.isBlank(commentCount) || Intrinsics.areEqual(data.getCommentCount(), "0")) {
                String id = data.getId();
                if (id == null || (commentHelper = getCommentHelper()) == null) {
                    return;
                }
                commentHelper.commentPost(id);
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                Intrinsics.checkNotNull(activity);
                postDetailUtils.goPostDetail(activity, data.getId(), data.getPreload(), data);
            }
        }
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<FindPartnerResourceCode>> innerPageCommunityInfo = getViewModel().getInnerPageCommunityInfo();
        final Function1<BaseResponse<FindPartnerResourceCode>, Unit> function1 = new Function1<BaseResponse<FindPartnerResourceCode>, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: LBSPostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$registerDataChange$1$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nLBSPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostFragment.kt\ncom/tmall/campus/community/community/ui/LBSPostFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<FindPartnerResourceCode> $response;
                int label;
                final /* synthetic */ LBSPostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(LBSPostFragment lBSPostFragment, BaseResponse<FindPartnerResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = lBSPostFragment;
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
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopRefresh();
                        BaseResponse<FindPartnerResourceCode> baseResponse = this.$response;
                        if (baseResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (!baseResponse.getIsSuccessful()) {
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            CommunityViewModel viewModel = this.this$0.getViewModel();
                            FindPartnerResourceCode.LocationInfo locationInfo = this.this$0.locationInfo;
                            if (viewModel.hasPostCache(locationInfo != null ? locationInfo.getTabType() : null)) {
                                return Unit.INSTANCE;
                            }
                            ErrorCode code = this.$response.getCode();
                            if (code != null) {
                                this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(code), ErrorCodeExtensionsKt.getErrorMsg(code), ErrorCodeExtensionsKt.getErrorTip(code), ErrorCodeExtensionsKt.enableRetry(code));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<FindPartnerResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<FindPartnerResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default(LBSPostFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(LBSPostFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        innerPageCommunityInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$25(function1, obj);
            }
        });
        MutableLiveData<Boolean> hasFollow = getViewModel().getHasFollow();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment.registerDataChange.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                LBSPostFragment lBSPostFragment = LBSPostFragment.this;
                Intrinsics.checkNotNull(bool);
                lBSPostFragment.updateFollowStatus(bool.booleanValue());
            }
        };
        hasFollow.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$26(function12, obj);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LikePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$29(this.f$0, (LikePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$32(this.f$0, (CommentPostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DeletePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$34(this.f$0, (DeletePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$35(this.f$0, (AttentionEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VoteEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$36(this.f$0, (VoteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DownloadEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$37(this.f$0, (DownloadEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VideoReleaseEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda13
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerDataChange$lambda$38(this.f$0, (VideoReleaseEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerDataChange$lambda$25(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$26(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$29(LBSPostFragment this$0, LikePostEvent likePostEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter postAdapter = this$0.getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(likePostEvent.getId());
        if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setPraise(String.valueOf(likePostEvent.isPraise()));
        postInfoById.setPraiseCount(likePostEvent.getPraiseCount());
        postAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$32(LBSPostFragment this$0, CommentPostEvent commentPostEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter postAdapter = this$0.getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(commentPostEvent.getId());
        if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setCommentCount(commentPostEvent.getCommentCount());
        postAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$34(LBSPostFragment this$0, DeletePostEvent deletePostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter postAdapter = this$0.getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(deletePostEvent.getId());
        if (postInfoById == null) {
            return;
        }
        postAdapter.remove(postInfoById);
    }

    public static final void registerDataChange$lambda$35(LBSPostFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeAttention(attentionEvent.getHavanaId(), attentionEvent.getFollowStatus());
    }

    public static final void registerDataChange$lambda$36(LBSPostFragment this$0, VoteEvent voteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeVote(voteEvent.getPostId(), voteEvent.getVoteId(), voteEvent.getVoteOptionId());
    }

    public static final void registerDataChange$lambda$37(LBSPostFragment this$0, DownloadEvent downloadEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeDownLoadView(downloadEvent.getFileId(), downloadEvent.getStatus(), downloadEvent.getProgress());
    }

    public static final void registerDataChange$lambda$38(LBSPostFragment this$0, VideoReleaseEvent videoReleaseEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isResumed()) {
            VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
            RecyclerView recyclerView = this$0.rvCommunity;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
                recyclerView = null;
            }
            videoAutoPlayManager.releaseAllVideos(recyclerView);
            this$0.checkAndPlayVisibleVideo();
        }
    }

    public final void registerPostRetractListener() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(TopPostRetractEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerPostRetractListener$lambda$41(this.f$0, (TopPostRetractEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerPostRetractListener$lambda$41(LBSPostFragment this$0, TopPostRetractEvent topPostRetractEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter postAdapter = this$0.getPostAdapter();
        PostInfo postInfoById = postAdapter.getPostInfoById(topPostRetractEvent.getPostId());
        if (postInfoById == null || (iItemIndexOfFirst = postAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setRetract(true);
        postAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    private final void registerUserLoginEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(LoginAction.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerUserLoginEvent$lambda$42(this.f$0, (LoginAction) obj);
            }
        }, 4, null);
    }

    public static final void registerUserLoginEvent$lambda$42(LBSPostFragment this$0, LoginAction loginAction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new LBSPostFragment$registerUserLoginEvent$1$1(loginAction, this$0, null), 2, (Object) null);
    }

    private final void registerCampusChangeEvent() {
        LiveEventBus.INSTANCE.m78653on(CampusChangeEvent.class).observe(this, getOwnerKey(), true, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.registerCampusChangeEvent$lambda$43(this.f$0, (CampusChangeEvent) obj);
            }
        });
    }

    public static final void registerCampusChangeEvent$lambda$43(LBSPostFragment this$0, CampusChangeEvent campusChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new LBSPostFragment$registerCampusChangeEvent$1$1(this$0, null), 2, (Object) null);
    }

    private final String getOwnerKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        FindPartnerResourceCode.LocationInfo locationInfo = this.locationInfo;
        sb.append(locationInfo != null ? locationInfo.getCityCode() : null);
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$doChat$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$doChat$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {510}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostInfo $postInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216331(PostInfo postInfo, Continuation<? super C216331> continuation) {
            super(2, continuation);
            this.$postInfo = postInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216331(this.$postInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String id;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostDetailUtils postDetailUtils = PostDetailUtils.INSTANCE;
                Context context = LBSPostFragment.this.getContext();
                PostUserInfo user = this.$postInfo.getUser();
                if (user == null || (id = user.getId()) == null) {
                    return Unit.INSTANCE;
                }
                PostInfo postInfo = this.$postInfo;
                this.label = 1;
                if (postDetailUtils.doChat(context, id, postInfo, this) == coroutine_suspended) {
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

    public final void doChat(PostInfo postInfo) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216331(postInfo, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("community_location_info") : null;
        this.locationInfo = serializable instanceof FindPartnerResourceCode.LocationInfo ? (FindPartnerResourceCode.LocationInfo) serializable : null;
        super.onResume();
        if (!this.isFirstResumed) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216371(null), 2, (Object) null);
        }
        insertReviewPost();
        updateCurLocation();
        registerUserLoginEvent();
        registerCampusChangeEvent();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$onResume$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$onResume$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216371(Continuation<? super C216371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216371(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunityViewModel viewModel = LBSPostFragment.this.getViewModel();
                FindPartnerResourceCode.LocationInfo locationInfo = LBSPostFragment.this.locationInfo;
                Long cityCode = locationInfo != null ? locationInfo.getCityCode() : null;
                FindPartnerResourceCode.LocationInfo locationInfo2 = LBSPostFragment.this.locationInfo;
                Integer tabType = locationInfo2 != null ? locationInfo2.getTabType() : null;
                this.label = 1;
                if (viewModel.loadLBSPost(cityCode, tabType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LBSPostFragment.this.isFirstResumed = true;
            return Unit.INSTANCE;
        }
    }

    public final void updateCurLocation() {
        CommunityUtils communityUtils = CommunityUtils.INSTANCE;
        FindPartnerResourceCode.LocationInfo locationInfo = this.locationInfo;
        communityUtils.setCurTabType(locationInfo != null ? locationInfo.getTabType() : null);
    }

    public final void insertReviewPost() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class), this, null, true, new Observer() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LBSPostFragment.insertReviewPost$lambda$44(this.f$0, (PublishResultEvent) obj);
            }
        }, 2, null);
    }

    public static final void insertReviewPost$lambda$44(LBSPostFragment this$0, PublishResultEvent publishResultEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (publishResultEvent.getPublishProcess() != PublishProcess.PUBLISH_SUCCESS || !this$0.needInsertPost() || AsyncPublishHelper.INSTANCE.getRecentReviewRequest() == null || publishResultEvent.getPostInfo() == null) {
            return;
        }
        PostInfo.Vote vote = publishResultEvent.getPostInfo().getVote();
        if (vote != null) {
            vote.prepareVoteOptions();
        }
        this$0.getPostAdapter().add(this$0.getViewModel().getTopCount() + this$0.getViewModel().getBannerCount(), publishResultEvent.getPostInfo());
        RecyclerView recyclerView = this$0.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object refresh$suspendImpl(LBSPostFragment lBSPostFragment, boolean z, Continuation<? super Unit> continuation) {
        C216391 c216391;
        Integer tabType;
        if (continuation instanceof C216391) {
            c216391 = (C216391) continuation;
            int i = c216391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216391.label = i - Integer.MIN_VALUE;
            } else {
                c216391 = lBSPostFragment.new C216391(continuation);
            }
        }
        Object obj = c216391.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AsyncPublishHelper.INSTANCE.clearReviewPost();
            FindPartnerResourceCode.LocationInfo locationInfo = lBSPostFragment.locationInfo;
            if (locationInfo != null && (tabType = locationInfo.getTabType()) != null) {
                int iIntValue = tabType.intValue();
                CommunityViewModel viewModel = lBSPostFragment.getViewModel();
                Long cityCode = locationInfo.getCityCode();
                c216391.label = 1;
                if (viewModel.loadFirstPagePost(cityCode, iIntValue, c216391) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$onLoad$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$onLoad$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SAMPLE_RATE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nLBSPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostFragment.kt\ncom/tmall/campus/community/community/ui/LBSPostFragment$onLoad$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
    public static final class C216361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216361(Continuation<? super C216361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216361(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FindPartnerResourceCode.LocationInfo locationInfo = LBSPostFragment.this.locationInfo;
                if (locationInfo != null) {
                    LBSPostFragment lBSPostFragment = LBSPostFragment.this;
                    Integer tabType = locationInfo.getTabType();
                    if (tabType != null) {
                        int iIntValue = tabType.intValue();
                        CommunityViewModel viewModel = lBSPostFragment.getViewModel();
                        Long cityCode = locationInfo.getCityCode();
                        this.label = 1;
                        if (viewModel.loadMorePost(cityCode, iIntValue, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216361(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.LBSPostFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: LBSPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.LBSPostFragment$onFailRetry$1", m86453f = "LBSPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nLBSPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostFragment.kt\ncom/tmall/campus/community/community/ui/LBSPostFragment$onFailRetry$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
    public static final class C216351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216351(Continuation<? super C216351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LBSPostFragment.this.new C216351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FindPartnerResourceCode.LocationInfo locationInfo = LBSPostFragment.this.locationInfo;
                if (locationInfo != null) {
                    LBSPostFragment lBSPostFragment = LBSPostFragment.this;
                    Integer tabType = locationInfo.getTabType();
                    if (tabType != null) {
                        int iIntValue = tabType.intValue();
                        CommunityViewModel viewModel = lBSPostFragment.getViewModel();
                        Long cityCode = locationInfo.getCityCode();
                        this.label = 1;
                        if (viewModel.loadMorePost(cityCode, iIntValue, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C216351(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        Integer tabType;
        StringBuilder sb = new StringBuilder();
        sb.append("Page_zdz_homepage_tabType_");
        FindPartnerResourceCode.LocationInfo locationInfo = this.locationInfo;
        sb.append((locationInfo == null || (tabType = locationInfo.getTabType()) == null) ? PostTabType.FIND_TAB.getType() : tabType.intValue());
        return sb.toString();
    }

    public final void onTabReselected() {
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
    }
}
