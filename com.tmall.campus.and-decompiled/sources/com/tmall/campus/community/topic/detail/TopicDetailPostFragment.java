package com.tmall.campus.community.topic.detail;

import android.R;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.p1574uc.webview.export.media.MessageID;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.LBSPostAdapter;
import com.tmall.campus.community.community.bean.ScrollStateEvent;
import com.tmall.campus.community.community.bean.TopPostRetractEvent;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.post.manager.VoteManager;
import com.tmall.campus.community.post.p1489ui.CommentHelper;
import com.tmall.campus.community.post.widget.EmptyTopicPostView;
import com.tmall.campus.community.publish.AsyncPublishHelper;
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
import com.tmall.campus.p1499ui.enums.CenterLineType;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.enums.PostOperate;
import com.tmall.campus.p1499ui.event.DownloadEvent;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.AttentionEvent;
import com.tmall.campus.p1499ui.widget.community.CommentPostEvent;
import com.tmall.campus.p1499ui.widget.community.DeletePostEvent;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.LikePostEvent;
import com.tmall.campus.p1499ui.widget.community.TopExposureManager;
import com.tmall.campus.p1499ui.widget.community.TopPostRetractManager;
import com.tmall.campus.p1499ui.widget.community.VoteEvent;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.common.community.VideoAutoPlayManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicDetailPostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001yB\u0005¢\u0006\u0002\u0010\u0004J\b\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u000208H\u0002J\u0012\u0010:\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010=\u001a\u0002082\u0006\u0010>\u001a\u00020\u000eH\u0002J\u0010\u0010?\u001a\u0002082\u0006\u0010@\u001a\u00020<H\u0002J\b\u0010A\u001a\u00020BH\u0016J\b\u0010C\u001a\u00020'H\u0002J\n\u0010D\u001a\u0004\u0018\u00010'H\u0016J\b\u0010E\u001a\u00020.H\u0002J\u0010\u0010F\u001a\u0002082\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u000208H\u0016J\u0010\u0010J\u001a\u0002082\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010K\u001a\u0002082\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010N\u001a\u000208H\u0002J\u0018\u0010O\u001a\u0002082\u0006\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020'H\u0002J'\u0010R\u001a\u0002082\u0006\u0010>\u001a\u00020'2\u0006\u0010S\u001a\u00020'2\b\u0010T\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u0002082\u0006\u0010>\u001a\u00020\u000eH\u0002J \u0010W\u001a\u0002082\u0006\u0010>\u001a\u00020'2\u0006\u0010X\u001a\u00020'2\u0006\u0010Y\u001a\u00020'H\u0002J\b\u0010Z\u001a\u000208H\u0016J\b\u0010[\u001a\u000208H\u0016J\b\u0010\\\u001a\u000208H\u0016J\b\u0010]\u001a\u000208H\u0016J\b\u0010^\u001a\u000208H\u0016J\u0006\u0010_\u001a\u000208J\u001f\u0010`\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u000e2\u0006\u0010a\u001a\u00020bH\u0002¢\u0006\u0002\u0010cJ\u0016\u0010d\u001a\u0002082\u0006\u0010e\u001a\u00020bH\u0096@¢\u0006\u0002\u0010fJ\b\u0010g\u001a\u000208H\u0002J\u001c\u0010h\u001a\u0002082\b\u0010i\u001a\u0004\u0018\u00010'2\b\u0010>\u001a\u0004\u0018\u00010'H\u0002J\u0017\u0010j\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010kJ\u0018\u0010l\u001a\u0002082\u0006\u0010m\u001a\u00020'2\u0006\u0010P\u001a\u00020'H\u0002J\b\u0010n\u001a\u000208H\u0016J\b\u0010o\u001a\u000208H\u0002J \u0010p\u001a\u0002082\u0006\u0010;\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010'H\u0082@¢\u0006\u0002\u0010sJ\b\u0010t\u001a\u000208H\u0002J\u0018\u0010u\u001a\u0002082\u0006\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020'H\u0016J\u0018\u0010v\u001a\u0002082\u0006\u0010w\u001a\u00020x2\u0006\u0010>\u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u001fX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b/\u00100R\u001d\u00102\u001a\u0004\u0018\u0001038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b4\u00105¨\u0006z"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailPostFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", "()V", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "attentionManager", "Lcom/tmall/campus/community/post/manager/AttentionManager;", "getAttentionManager", "()Lcom/tmall/campus/community/post/manager/AttentionManager;", "attentionManager$delegate", "Lkotlin/Lazy;", "cityCode", "", "Ljava/lang/Long;", "commentHelper", "Lcom/tmall/campus/community/post/ui/CommentHelper;", "getCommentHelper", "()Lcom/tmall/campus/community/post/ui/CommentHelper;", "commentHelper$delegate", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "postAdapter", "Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "postViewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getPostViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "postViewModel$delegate", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "setRefreshLayout", "(Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;)V", "rvCommunity", "Landroidx/recyclerview/widget/RecyclerView;", "topicId", "", "videoAutoPlayManager", "Lcom/tmall/common/community/VideoAutoPlayManager;", "getVideoAutoPlayManager", "()Lcom/tmall/common/community/VideoAutoPlayManager;", "videoAutoPlayManager$delegate", "viewModel", "Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "getViewModel", "()Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "viewModel$delegate", "voteManager", "Lcom/tmall/campus/community/post/manager/VoteManager;", "getVoteManager", "()Lcom/tmall/campus/community/post/manager/VoteManager;", "voteManager$delegate", "autoRefresh", "", "checkAndPlayVisibleVideo", "commentPost", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "deletePost", "postId", "doChat", "postInfo", "getFragmentLayoutId", "", "getOwnerKey", "getPageName", "getTopicDetailViewModel", "initAdapter", AtomString.ATOM_EXT_context, "Landroid/content/Context;", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "contentView", "Landroid/view/View;", "insertReviewPost", "makeAttention", "havanaId", "followStatus", "makeDownLoadView", "status", "progress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "makePostPublic", "makeVote", "voteId", "voteOptionId", MessageID.onDestroy, "onFailRetry", "onLoad", MessageID.onPause, "onResume", "onTabReselected", "praisePost", "isPraise", "", "(Ljava/lang/Long;Z)V", "refresh", "force", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDataChange", "reportUserPost", "userId", "retractToppingPost", "(Ljava/lang/Long;)V", "sendFlower", "id", "startWork", "stopRefresh", "updateAdapterData", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "message", "(Lcom/tmall/campus/community/post/bean/TopicResourceCode;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCurLocation", "updateFollowView", "updatePostStatus", "operate", "Lcom/tmall/campus/ui/enums/PostOperate;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTopicDetailPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailPostFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailPostFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,621:1\n1559#2:622\n1590#2,3:623\n1593#2:627\n1559#2:628\n1590#2,3:629\n1855#2,2:632\n1593#2:634\n1855#2,2:636\n1855#2,2:638\n1549#2:640\n1620#2,3:641\n1#3:626\n29#4:635\n*S KotlinDebug\n*F\n+ 1 TopicDetailPostFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailPostFragment\n*L\n300#1:622\n300#1:623,3\n300#1:627\n311#1:628\n311#1:629,3\n315#1:632,2\n311#1:634\n487#1:636,2\n504#1:638,2\n569#1:640\n569#1:641,3\n347#1:635\n*E\n"})
public class TopicDetailPostFragment extends BaseFragment implements TrailingLoadStateAdapter.OnTrailingListener, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public Long cityCode;

    @Nullable
    public FindPartnerResourceCode.LocationInfo locationInfo;
    public LBSPostAdapter postAdapter;
    public SmartRefreshLayout refreshLayout;
    public RecyclerView rvCommunity;

    @Nullable
    public String topicId;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<TopicDetailViewModel>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TopicDetailViewModel invoke() {
            return this.this$0.getTopicDetailViewModel();
        }
    });

    /* JADX INFO: renamed from: postViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postViewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$postViewModel$2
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
    public final Lazy attentionManager = LazyKt__LazyJVMKt.lazy(new Function0<AttentionManager>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$attentionManager$2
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
    public final Lazy voteManager = LazyKt__LazyJVMKt.lazy(new Function0<VoteManager>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$voteManager$2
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
    public final Lazy videoAutoPlayManager = LazyKt__LazyJVMKt.lazy(new Function0<VideoAutoPlayManager>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$videoAutoPlayManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoAutoPlayManager invoke() {
            return new VideoAutoPlayManager();
        }
    });

    /* JADX INFO: renamed from: commentHelper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commentHelper = LazyKt__LazyJVMKt.lazy(new Function0<CommentHelper>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$commentHelper$2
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
            final TopicDetailPostFragment topicDetailPostFragment = this.this$0;
            return new CommentHelper(activity, new Function1<String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$commentHelper$2$1$1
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
                    LBSPostAdapter lBSPostAdapter = topicDetailPostFragment.postAdapter;
                    if (lBSPostAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                        lBSPostAdapter = null;
                    }
                    PostInfo postInfoById = lBSPostAdapter.getPostInfoById(postId);
                    if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
                        return;
                    }
                    PostInfo postInfo = (PostInfo) lBSPostAdapter.getItems().get(iItemIndexOfFirst);
                    String commentCount = postInfoById.getCommentCount();
                    postInfo.setCommentCount(String.valueOf(((commentCount == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(commentCount)) == null) ? 0L : longOrNull.longValue()) + 1));
                    Bundle bundle = new Bundle();
                    bundle.putString("key_comment", ((PostInfo) lBSPostAdapter.getItems().get(iItemIndexOfFirst)).getCommentCount());
                    Unit unit = Unit.INSTANCE;
                    lBSPostAdapter.notifyItemChanged(iItemIndexOfFirst, bundle);
                }
            });
        }
    });

    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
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

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$updateAdapterData$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment", m86453f = "TopicDetailPostFragment.kt", m86454i = {0, 0, 0, 0, 1, 1, 1}, m86455l = {491, 496}, m86456m = "updateAdapterData", m86457n = {"this", "message", "postList", AdvanceSetting.NETWORK_TYPE, "this", "message", "postList"}, m86458s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2"})
    public static final class C219311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C219311(Continuation<? super C219311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopicDetailPostFragment.this.updateAdapterData(null, null, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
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
    public final TopicDetailViewModel getViewModel() {
        return (TopicDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    private final VideoAutoPlayManager getVideoAutoPlayManager() {
        return (VideoAutoPlayManager) this.videoAutoPlayManager.getValue();
    }

    private final CommentHelper getCommentHelper() {
        return (CommentHelper) this.commentHelper.getValue();
    }

    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailPostFragment$Companion;", "", "()V", "KEY_LOCATION", "", "KEY_TOPIC_ID", "VALUE_TRUE", "newInstance", "Lcom/tmall/campus/community/topic/detail/TopicDetailPostFragment;", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "topicId", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final TopicDetailPostFragment newInstance(@NotNull FindPartnerResourceCode.LocationInfo locationInfo, @Nullable String topicId) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            TopicDetailPostFragment topicDetailPostFragment = new TopicDetailPostFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            bundle.putString("topicId", topicId);
            topicDetailPostFragment.setArguments(bundle);
            return topicDetailPostFragment;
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
        FindPartnerResourceCode.LocationInfo locationInfo = serializable instanceof FindPartnerResourceCode.LocationInfo ? (FindPartnerResourceCode.LocationInfo) serializable : null;
        this.locationInfo = locationInfo;
        this.cityCode = locationInfo != null ? locationInfo.getCityCode() : null;
        Bundle arguments2 = getArguments();
        this.topicId = arguments2 != null ? arguments2.getString("topicId") : null;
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
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                TopicDetailPostFragment.initView$lambda$2$lambda$0(this.f$0, refreshLayout);
            }
        });
        Context context2 = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        initRecyclerView(context2);
        registerDataChange();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                TopicDetailPostFragment.initView$lambda$2$lambda$1(this.f$0);
            }
        });
    }

    public static final void initView$lambda$2$lambda$0(TopicDetailPostFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineExtensionsKt.launch$default(this$0, Dispatchers.getMain(), (CoroutineStart) null, new TopicDetailPostFragment$initView$1$1$1(this$0, null), 2, (Object) null);
    }

    public static final void initView$lambda$2$lambda$1(TopicDetailPostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
        RecyclerView recyclerView = this$0.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
        this$0.checkAndPlayVisibleVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TopicDetailViewModel getTopicDetailViewModel() {
        ViewModel viewModel = new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "get(...)");
        return (TopicDetailViewModel) viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void autoRefresh() {
        getViewModel().reset();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        getRefreshLayout().autoRefresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        getRefreshLayout().finishRefresh();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TopicDetailPostFragment.stopRefresh$lambda$3(this.f$0);
            }
        });
    }

    public static final void stopRefresh$lambda$3(TopicDetailPostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
        RecyclerView recyclerView = this$0.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
        this$0.checkAndPlayVisibleVideo();
    }

    private final void initRecyclerView(Context context) {
        initAdapter(context);
        RecyclerView recyclerView = this.rvCommunity;
        QuickAdapterHelper quickAdapterHelper = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new ScrollStateEvent(newState), false, false, 4, null);
                if (newState == 0) {
                    this.this$0.checkAndPlayVisibleVideo();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndPlayVisibleVideo() {
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.manageAllVideoPlayback(recyclerView, CenterLineType.SCREEN);
    }

    private final void initAdapter(Context context) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        LBSPostAdapter lBSPostAdapter = new LBSPostAdapter(childFragmentManager, FindPartnerSource.TOPIC_DETAIL);
        lBSPostAdapter.setOnStartChatListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$1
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
        lBSPostAdapter.setOnPublicPostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$2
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
                    final TopicDetailPostFragment topicDetailPostFragment = this.this$0;
                    PostDetailUtils.INSTANCE.showPublicOrDeleteDialog(activity, PostOperate.MAKE_PUBLIC, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$2$1$1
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
                            topicDetailPostFragment.updatePostStatus(PostOperate.MAKE_PUBLIC, longOrNull.longValue());
                        }
                    });
                }
            }
        });
        lBSPostAdapter.setOnDeletePostListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$3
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
                    final TopicDetailPostFragment topicDetailPostFragment = this.this$0;
                    PostDetailUtils.INSTANCE.showPublicOrDeleteDialog(activity, PostOperate.DELETE, str != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(str) : null, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$3$1$1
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
                            topicDetailPostFragment.updatePostStatus(PostOperate.DELETE, longOrNull.longValue());
                        }
                    });
                }
            }
        });
        lBSPostAdapter.setOnReportListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$4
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
        lBSPostAdapter.setOnHeaderClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$5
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
        lBSPostAdapter.setOnSendFlowerListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$6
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
        lBSPostAdapter.setOnLoginVerifyRefreshListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$7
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
                    KVPreferences.INSTANCE.put(activity + "validPv", Boolean.TRUE);
                }
                this.this$0.autoRefresh();
            }
        });
        lBSPostAdapter.setOnLikePostListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$8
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
        lBSPostAdapter.setOnCommentOnListener(new Function1<PostInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$9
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
        lBSPostAdapter.setOnAttentionListener(new Function2<String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$10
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
                AttentionManager attentionManager = this.this$0.getAttentionManager();
                if (attentionManager != null) {
                    attentionManager.postAttention(havanaId, followStatus, FollowChannal.POST_TOPIC_DETAIL);
                }
            }
        });
        lBSPostAdapter.setOnGuideUpgradeListener(new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$11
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
        lBSPostAdapter.setOnVoteOptionClickListener(new Function3<String, String, String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$12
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
        lBSPostAdapter.setOnLinkTagClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$13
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
        lBSPostAdapter.setOnTopRetractListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$initAdapter$1$14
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
        this.postAdapter = lBSPostAdapter;
        LBSPostAdapter lBSPostAdapter2 = null;
        this.adapterHelper = new QuickAdapterHelper.Builder(lBSPostAdapter).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        LBSPostAdapter lBSPostAdapter3 = this.postAdapter;
        if (lBSPostAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
        } else {
            lBSPostAdapter2 = lBSPostAdapter3;
        }
        lBSPostAdapter2.setStateViewLayout(new EmptyTopicPostView(context));
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$sendFlower$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$sendFlower$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219291(String str, String str2, Continuation<? super C219291> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$havanaId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219291(this.$id, this.$havanaId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FragmentActivity activity = TopicDetailPostFragment.this.getActivity();
                if (activity != null) {
                    final String str = this.$id;
                    final String str2 = this.$havanaId;
                    final TopicDetailPostFragment topicDetailPostFragment = TopicDetailPostFragment.this;
                    PostUtils postUtils = PostUtils.INSTANCE;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$sendFlower$1$1$1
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
                            FragmentManager childFragmentManager = topicDetailPostFragment.getChildFragmentManager();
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
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219291(id, havanaId, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    private final void deletePost(long postId) {
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(String.valueOf(postId));
        if (postInfoById != null) {
            lBSPostAdapter.remove(postInfoById);
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new DeletePostEvent(String.valueOf(postId)), false, false, 6, null);
        }
        ToastUtils.showToast$default(Resource.getString(R$string.delete_success), 0, 2, null);
    }

    private final void makePostPublic(long postId) {
        int iItemIndexOfFirst;
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(String.valueOf(postId));
        if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setTeamStatus("1");
        lBSPostAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    private final void makeAttention(String havanaId, String followStatus) {
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        List<PostInfo> items = lBSPostAdapter.getItems();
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
                LBSPostAdapter lBSPostAdapter2 = this.postAdapter;
                if (lBSPostAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                    lBSPostAdapter2 = null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("key_attention", followStatus);
                Unit unit = Unit.INSTANCE;
                lBSPostAdapter2.notifyItemChanged(i, bundle);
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
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        List<PostInfo> items = lBSPostAdapter.getItems();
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
                                LBSPostAdapter lBSPostAdapter2 = this.postAdapter;
                                if (lBSPostAdapter2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                                    lBSPostAdapter2 = null;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("key_vote", voteOptionId);
                                Unit unit = Unit.INSTANCE;
                                lBSPostAdapter2.notifyItemChanged(i, bundle);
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
        LBSPostAdapter lBSPostAdapter = this.postAdapter;
        RecyclerView.Adapter adapter = null;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(postId);
        if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        LBSPostAdapter lBSPostAdapter2 = this.postAdapter;
        if (lBSPostAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
        } else {
            adapter = lBSPostAdapter2;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_download_file", new DownloadInfo(postId, status, progress));
        Unit unit = Unit.INSTANCE;
        adapter.notifyItemChanged(iItemIndexOfFirst, bundle);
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

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$praisePost$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$praisePost$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {375}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPraise;
        final /* synthetic */ Long $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219271(Long l, boolean z, Continuation<? super C219271> continuation) {
            super(2, continuation);
            this.$postId = l;
            this.$isPraise = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219271(this.$postId, this.$isPraise, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    LBSPostAdapter lBSPostAdapter = TopicDetailPostFragment.this.postAdapter;
                    String strValueOf = null;
                    if (lBSPostAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                        lBSPostAdapter = null;
                    }
                    Long l = this.$postId;
                    boolean z = this.$isPraise;
                    PostInfo postInfoById = lBSPostAdapter.getPostInfoById(l.toString());
                    if (postInfoById != null) {
                        int iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById);
                        if (iItemIndexOfFirst == -1) {
                            return Unit.INSTANCE;
                        }
                        lBSPostAdapter.getItems().get(iItemIndexOfFirst).setPraise(String.valueOf(z));
                        PostInfo postInfo = lBSPostAdapter.getItems().get(iItemIndexOfFirst);
                        String praiseCount = postInfoById.getPraiseCount();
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
                    PostViewModel postViewModel = TopicDetailPostFragment.this.getPostViewModel();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void praisePost(Long postId, boolean isPraise) {
        if (postId == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219271(postId, isPraise, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void retractToppingPost(Long postId) {
        if (postId == null) {
            return;
        }
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new TopPostRetractEvent(postId.toString()), false, false, 4, null);
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<TopicResourceCode>> topicDetailInfo = getViewModel().getTopicDetailInfo();
        final Function1<BaseResponse<TopicResourceCode>, Unit> function1 = new Function1<BaseResponse<TopicResourceCode>, Unit>() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$registerDataChange$1$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {TTAdConstant.IMAGE_LIST_SIZE_CODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nTopicDetailPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailPostFragment.kt\ncom/tmall/campus/community/topic/detail/TopicDetailPostFragment$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<TopicResourceCode> $response;
                int label;
                final /* synthetic */ TopicDetailPostFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TopicDetailPostFragment topicDetailPostFragment, BaseResponse<TopicResourceCode> baseResponse, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = topicDetailPostFragment;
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.hideLoading();
                        this.this$0.stopRefresh();
                        BaseResponse<TopicResourceCode> baseResponse = this.$response;
                        QuickAdapterHelper quickAdapterHelper = null;
                        LBSPostAdapter lBSPostAdapter = null;
                        if (baseResponse == null) {
                            LBSPostAdapter lBSPostAdapter2 = this.this$0.postAdapter;
                            if (lBSPostAdapter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                            } else {
                                lBSPostAdapter = lBSPostAdapter2;
                            }
                            lBSPostAdapter.setStateViewEnable(true);
                            return Unit.INSTANCE;
                        }
                        if (!baseResponse.getIsSuccessful()) {
                            LBSPostAdapter lBSPostAdapter3 = this.this$0.postAdapter;
                            if (lBSPostAdapter3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                                lBSPostAdapter3 = null;
                            }
                            lBSPostAdapter3.setStateViewEnable(true);
                            String message = this.$response.getMessage();
                            if (message != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            QuickAdapterHelper quickAdapterHelper2 = this.this$0.adapterHelper;
                            if (quickAdapterHelper2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                            } else {
                                quickAdapterHelper = quickAdapterHelper2;
                            }
                            quickAdapterHelper.setTrailingLoadState(new LoadState.Error(new RuntimeException()));
                        } else {
                            TopicResourceCode data = this.$response.getData();
                            if (data != null) {
                                TopicDetailPostFragment topicDetailPostFragment = this.this$0;
                                String message2 = this.$response.getMessage();
                                this.label = 1;
                                if (topicDetailPostFragment.updateAdapterData(data, message2, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<TopicResourceCode> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<TopicResourceCode> baseResponse) {
                CoroutineExtensionsKt.launch$default(TopicDetailPostFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(TopicDetailPostFragment.this, baseResponse, null), 2, (Object) null);
            }
        };
        topicDetailInfo.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$24(function1, obj);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(LikePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$27(this.f$0, (LikePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(CommentPostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$30(this.f$0, (CommentPostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DeletePostEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$32(this.f$0, (DeletePostEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(AttentionEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$33(this.f$0, (AttentionEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VoteEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$34(this.f$0, (VoteEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(DownloadEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$35(this.f$0, (DownloadEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(TopPostRetractEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$38(this.f$0, (TopPostRetractEvent) obj);
            }
        }, 4, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(VideoReleaseEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.registerDataChange$lambda$39(this.f$0, (VideoReleaseEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerDataChange$lambda$24(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerDataChange$lambda$27(TopicDetailPostFragment this$0, LikePostEvent likePostEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter lBSPostAdapter = this$0.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(likePostEvent.getId());
        if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setPraise(String.valueOf(likePostEvent.isPraise()));
        postInfoById.setPraiseCount(likePostEvent.getPraiseCount());
        lBSPostAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$30(TopicDetailPostFragment this$0, CommentPostEvent commentPostEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter lBSPostAdapter = this$0.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(commentPostEvent.getId());
        if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setCommentCount(commentPostEvent.getCommentCount());
        lBSPostAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$32(TopicDetailPostFragment this$0, DeletePostEvent deletePostEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter lBSPostAdapter = this$0.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(deletePostEvent.getId());
        if (postInfoById == null) {
            return;
        }
        lBSPostAdapter.remove(postInfoById);
    }

    public static final void registerDataChange$lambda$33(TopicDetailPostFragment this$0, AttentionEvent attentionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeAttention(attentionEvent.getHavanaId(), attentionEvent.getFollowStatus());
    }

    public static final void registerDataChange$lambda$34(TopicDetailPostFragment this$0, VoteEvent voteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeVote(voteEvent.getPostId(), voteEvent.getVoteId(), voteEvent.getVoteOptionId());
    }

    public static final void registerDataChange$lambda$35(TopicDetailPostFragment this$0, DownloadEvent downloadEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.makeDownLoadView(downloadEvent.getFileId(), downloadEvent.getStatus(), downloadEvent.getProgress());
    }

    public static final void registerDataChange$lambda$38(TopicDetailPostFragment this$0, TopPostRetractEvent topPostRetractEvent) {
        int iItemIndexOfFirst;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LBSPostAdapter lBSPostAdapter = this$0.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter = null;
        }
        PostInfo postInfoById = lBSPostAdapter.getPostInfoById(topPostRetractEvent.getPostId());
        if (postInfoById == null || (iItemIndexOfFirst = lBSPostAdapter.itemIndexOfFirst(postInfoById)) == -1) {
            return;
        }
        postInfoById.setRetract(true);
        lBSPostAdapter.set(iItemIndexOfFirst, postInfoById);
    }

    public static final void registerDataChange$lambda$39(TopicDetailPostFragment this$0, VideoReleaseEvent videoReleaseEvent) {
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

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6 A[PHI: r4 r11 r12 r13 r14
  0x00f6: PHI (r4v7 com.tmall.campus.ui.bean.PostInfo) = (r4v11 com.tmall.campus.ui.bean.PostInfo), (r4v14 com.tmall.campus.ui.bean.PostInfo) binds: [B:46:0x00f2, B:49:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r11v5 java.util.Iterator) = (r11v8 java.util.Iterator), (r11v9 java.util.Iterator) binds: [B:46:0x00f2, B:49:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r12v3 java.util.List<com.tmall.campus.ui.bean.PostInfo>) = (r12v6 java.util.List<com.tmall.campus.ui.bean.PostInfo>), (r12v7 java.util.List<com.tmall.campus.ui.bean.PostInfo>) binds: [B:46:0x00f2, B:49:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r13v0 java.lang.String) = (r13v3 java.lang.String), (r13v9 java.lang.String) binds: [B:46:0x00f2, B:49:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r14v5 com.tmall.campus.community.topic.detail.TopicDetailPostFragment) = 
  (r14v7 com.tmall.campus.community.topic.detail.TopicDetailPostFragment)
  (r14v8 com.tmall.campus.community.topic.detail.TopicDetailPostFragment)
 binds: [B:46:0x00f2, B:49:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0143 -> B:69:0x0147). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x014d -> B:26:0x0098). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateAdapterData(TopicResourceCode topicResourceCode, String str, Continuation<? super Unit> continuation) {
        C219311 c219311;
        TopicDetailPostFragment topicDetailPostFragment;
        List<PostInfo> list;
        String str2;
        String strIsRealTop;
        String id;
        Iterator it;
        LBSPostAdapter lBSPostAdapter;
        int size;
        String str3;
        PostInfo postInfo;
        boolean z;
        String id2;
        LBSPostAdapter lBSPostAdapter2;
        String strIsRealTop2;
        if (continuation instanceof C219311) {
            c219311 = (C219311) continuation;
            int i = c219311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219311.label = i - Integer.MIN_VALUE;
            } else {
                c219311 = new C219311(continuation);
            }
        }
        Object obj = c219311.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219311.label;
        LBSPostAdapter lBSPostAdapter3 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            FindPartnerResourceCode postTabVO = topicResourceCode.getPostTabVO();
            List<PostInfo> posts = postTabVO != null ? postTabVO.getPosts() : null;
            if (posts != null) {
                List<PostInfo> list2 = posts;
                if (!list2.isEmpty()) {
                    if (getViewModel().isFirstPage()) {
                        topicDetailPostFragment = this;
                        list = posts;
                        it = posts.iterator();
                        str2 = str;
                        while (it.hasNext()) {
                        }
                        lBSPostAdapter2 = topicDetailPostFragment.postAdapter;
                        if (lBSPostAdapter2 == null) {
                        }
                        lBSPostAdapter2.submitList(list == null ? null : list);
                        size = list.size();
                        if (topicDetailPostFragment.getViewModel().getPage() != 1) {
                        }
                        if (size >= 10) {
                        }
                        if (!Intrinsics.areEqual(str2, AdvertCacheDBModel.COLUMN_CACHE_DATA)) {
                        }
                        lBSPostAdapter = topicDetailPostFragment.postAdapter;
                        if (lBSPostAdapter == null) {
                        }
                        lBSPostAdapter3.setStateViewEnable(true);
                        return Unit.INSTANCE;
                    }
                    for (PostInfo postInfo2 : posts) {
                        if (postInfo2 != null && (strIsRealTop = postInfo2.isRealTop()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boxing.boxBoolean(true)) && (id = postInfo2.getId()) != null && TopPostRetractManager.INSTANCE.isRetracted(id)) {
                            postInfo2.setRetract(true);
                        }
                    }
                    LBSPostAdapter lBSPostAdapter4 = this.postAdapter;
                    if (lBSPostAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                        lBSPostAdapter4 = null;
                    }
                    lBSPostAdapter4.addAll(list2);
                }
                topicDetailPostFragment = this;
                list = posts;
                str2 = str;
                size = list.size();
                if (topicDetailPostFragment.getViewModel().getPage() != 1) {
                }
                if (size >= 10) {
                }
                if (!Intrinsics.areEqual(str2, AdvertCacheDBModel.COLUMN_CACHE_DATA)) {
                }
                lBSPostAdapter = topicDetailPostFragment.postAdapter;
                if (lBSPostAdapter == null) {
                }
                lBSPostAdapter3.setStateViewEnable(true);
                return Unit.INSTANCE;
            }
            if (getViewModel().isFirstPage()) {
                LBSPostAdapter lBSPostAdapter5 = this.postAdapter;
                if (lBSPostAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                    lBSPostAdapter5 = null;
                }
                lBSPostAdapter5.submitList(CollectionsKt__CollectionsKt.emptyList());
                QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
                if (quickAdapterHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    quickAdapterHelper = null;
                }
                quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
            }
            topicDetailPostFragment = this;
            lBSPostAdapter = topicDetailPostFragment.postAdapter;
            if (lBSPostAdapter == null) {
            }
            lBSPostAdapter3.setStateViewEnable(true);
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            postInfo = (PostInfo) c219311.L$4;
            it = (Iterator) c219311.L$3;
            list = (List) c219311.L$2;
            str3 = (String) c219311.L$1;
            topicDetailPostFragment = (TopicDetailPostFragment) c219311.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
            }
            if (z) {
            }
            str2 = str3;
            while (it.hasNext()) {
            }
            lBSPostAdapter2 = topicDetailPostFragment.postAdapter;
            if (lBSPostAdapter2 == null) {
            }
            lBSPostAdapter2.submitList(list == null ? null : list);
            size = list.size();
            if (topicDetailPostFragment.getViewModel().getPage() != 1) {
            }
            if (size >= 10) {
            }
            if (!Intrinsics.areEqual(str2, AdvertCacheDBModel.COLUMN_CACHE_DATA)) {
            }
            lBSPostAdapter = topicDetailPostFragment.postAdapter;
            if (lBSPostAdapter == null) {
            }
            lBSPostAdapter3.setStateViewEnable(true);
            return Unit.INSTANCE;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterator it2 = (Iterator) c219311.L$3;
        List<PostInfo> list3 = (List) c219311.L$2;
        String str4 = (String) c219311.L$1;
        TopicDetailPostFragment topicDetailPostFragment2 = (TopicDetailPostFragment) c219311.L$0;
        ResultKt.throwOnFailure(obj);
        str2 = str4;
        topicDetailPostFragment = topicDetailPostFragment2;
        list = list3;
        it = it2;
        while (it.hasNext()) {
            postInfo = (PostInfo) it.next();
            if (postInfo != null && (strIsRealTop2 = postInfo.isRealTop()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop2), Boxing.boxBoolean(true))) {
                String id3 = postInfo.getId();
                if (id3 != null && TopPostRetractManager.INSTANCE.isRetracted(id3)) {
                    postInfo.setRetract(true);
                } else {
                    String id4 = postInfo.getId();
                    if (id4 != null) {
                        TopExposureManager topExposureManager = TopExposureManager.INSTANCE;
                        c219311.L$0 = topicDetailPostFragment;
                        c219311.L$1 = str2;
                        c219311.L$2 = list;
                        c219311.L$3 = it;
                        c219311.L$4 = postInfo;
                        c219311.label = 1;
                        Object objNeedExposureFold = topExposureManager.needExposureFold(id4, c219311);
                        if (objNeedExposureFold == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        obj = objNeedExposureFold;
                        z = !((Boolean) obj).booleanValue();
                        if (z) {
                            String id5 = postInfo.getId();
                            if (id5 != null && TopExposureManager.INSTANCE.getExposureCount(id5) >= 3) {
                                String id6 = postInfo.getId();
                                if (id6 != null) {
                                    TopPostRetractManager.INSTANCE.addRetractPost(id6);
                                }
                                postInfo.setRetract(true);
                            } else {
                                String id7 = postInfo.getId();
                                if ((id7 == null || TopExposureManager.INSTANCE.getExposureCount(id7) < 3) && (id2 = postInfo.getId()) != null) {
                                    TopExposureManager topExposureManager2 = TopExposureManager.INSTANCE;
                                    c219311.L$0 = topicDetailPostFragment;
                                    c219311.L$1 = str3;
                                    c219311.L$2 = list;
                                    c219311.L$3 = it;
                                    c219311.L$4 = null;
                                    c219311.label = 2;
                                    if (topExposureManager2.addExposurePost(id2, c219311) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    it2 = it;
                                    list3 = list;
                                    str4 = str3;
                                    topicDetailPostFragment2 = topicDetailPostFragment;
                                    str2 = str4;
                                    topicDetailPostFragment = topicDetailPostFragment2;
                                    list = list3;
                                    it = it2;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                        }
                        str2 = str3;
                        while (it.hasNext()) {
                        }
                    } else {
                        str3 = str2;
                        if (z) {
                        }
                        str2 = str3;
                        while (it.hasNext()) {
                        }
                    }
                }
            }
        }
        lBSPostAdapter2 = topicDetailPostFragment.postAdapter;
        if (lBSPostAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
            lBSPostAdapter2 = null;
        }
        lBSPostAdapter2.submitList(list == null ? null : list);
        size = list.size();
        if (topicDetailPostFragment.getViewModel().getPage() != 1 && size == 0) {
            return Unit.INSTANCE;
        }
        if (size >= 10) {
            QuickAdapterHelper quickAdapterHelper2 = topicDetailPostFragment.adapterHelper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                quickAdapterHelper2 = null;
            }
            quickAdapterHelper2.setTrailingLoadState(new LoadState.NotLoading(true));
        } else {
            QuickAdapterHelper quickAdapterHelper3 = topicDetailPostFragment.adapterHelper;
            if (quickAdapterHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                quickAdapterHelper3 = null;
            }
            quickAdapterHelper3.setTrailingLoadState(new LoadState.NotLoading(false));
        }
        if (!Intrinsics.areEqual(str2, AdvertCacheDBModel.COLUMN_CACHE_DATA)) {
            topicDetailPostFragment.getViewModel().nextPage();
        }
        lBSPostAdapter = topicDetailPostFragment.postAdapter;
        if (lBSPostAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
        } else {
            lBSPostAdapter3 = lBSPostAdapter;
        }
        lBSPostAdapter3.setStateViewEnable(true);
        return Unit.INSTANCE;
    }

    private final String getOwnerKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append(this);
        FindPartnerResourceCode.LocationInfo locationInfo = this.locationInfo;
        sb.append(locationInfo != null ? locationInfo.getCityCode() : null);
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$doChat$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$doChat$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.f51878xb03d8a96}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostInfo $postInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219241(PostInfo postInfo, Continuation<? super C219241> continuation) {
            super(2, continuation);
            this.$postInfo = postInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219241(this.$postInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                Context context = TopicDetailPostFragment.this.getContext();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void doChat(PostInfo postInfo) {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219241(postInfo, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        Log.d("Community", "onResume: TopicDetailPostFragment");
        super.onResume();
        insertReviewPost();
        updateCurLocation();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$startWork$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$startWork$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219301(Continuation<? super C219301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219301(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopicDetailPostFragment topicDetailPostFragment = TopicDetailPostFragment.this;
                this.label = 1;
                if (topicDetailPostFragment.refresh(true, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219301(null), 2, (Object) null);
    }

    private final void updateCurLocation() {
        CommunityUtils communityUtils = CommunityUtils.INSTANCE;
        FindPartnerResourceCode.LocationInfo locationInfo = this.locationInfo;
        communityUtils.setCurTabType(locationInfo != null ? locationInfo.getTabType() : null);
    }

    private final void insertReviewPost() {
        LiveEventBus.INSTANCE.m78653on(PublishResultEvent.class).observe(this, getOwnerKey(), true, new Observer() { // from class: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicDetailPostFragment.insertReviewPost$lambda$51(this.f$0, (PublishResultEvent) obj);
            }
        });
    }

    public static final void insertReviewPost$lambda$51(TopicDetailPostFragment this$0, PublishResultEvent publishResultEvent) {
        PostInfo postInfo;
        List<PostInfo.TopicTag> topicTags;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (publishResultEvent.getPublishProcess() == PublishProcess.PUBLISH_SUCCESS) {
            PostInfo postInfo2 = publishResultEvent.getPostInfo();
            RecyclerView recyclerView = null;
            List<PostInfo.TopicTag> topicTags2 = postInfo2 != null ? postInfo2.getTopicTags() : null;
            if (topicTags2 == null || topicTags2.isEmpty() || (postInfo = publishResultEvent.getPostInfo()) == null || (topicTags = postInfo.getTopicTags()) == null) {
                return;
            }
            List<PostInfo.TopicTag> list = topicTags;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PostInfo.TopicTag topicTag : list) {
                arrayList.add(topicTag != null ? topicTag.getTopicId() : null);
            }
            if (!arrayList.contains(this$0.topicId) || AsyncPublishHelper.INSTANCE.getRecentReviewRequest() == null) {
                return;
            }
            PostInfo.Vote vote = publishResultEvent.getPostInfo().getVote();
            if (vote != null) {
                vote.prepareVoteOptions();
            }
            LBSPostAdapter lBSPostAdapter = this$0.postAdapter;
            if (lBSPostAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postAdapter");
                lBSPostAdapter = null;
            }
            lBSPostAdapter.add(this$0.getViewModel().getTopCount(), publishResultEvent.getPostInfo());
            RecyclerView recyclerView2 = this$0.rvCommunity;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.scrollToPosition(0);
        }
    }

    public static /* synthetic */ Object refresh$suspendImpl(TopicDetailPostFragment topicDetailPostFragment, boolean z, Continuation<? super Unit> continuation) {
        Object topicDetailData;
        AsyncPublishHelper.INSTANCE.clearReviewPost();
        String str = topicDetailPostFragment.topicId;
        return (str == null || (topicDetailData = topicDetailPostFragment.getViewModel().getTopicDetailData(UserCenter.INSTANCE.getUIDSync(), str, SchoolUtils.INSTANCE.getCampusId(), topicDetailPostFragment.cityCode, Boxing.boxInt(topicDetailPostFragment.getViewModel().getPage()), Boxing.boxInt(10), String.valueOf(topicDetailPostFragment.getActivity()), (256 & 128) != 0 ? false : false, (256 & 256) != 0 ? null : null, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : topicDetailData;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$onLoad$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$onLoad$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {585}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219261(Continuation<? super C219261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219261(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopicDetailPostFragment topicDetailPostFragment = TopicDetailPostFragment.this;
                this.label = 1;
                if (topicDetailPostFragment.refresh(false, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219261(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailPostFragment$onFailRetry$1 */
    /* JADX INFO: compiled from: TopicDetailPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailPostFragment$onFailRetry$1", m86453f = "TopicDetailPostFragment.kt", m86454i = {}, m86455l = {591}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C219251(Continuation<? super C219251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailPostFragment.this.new C219251(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopicDetailPostFragment topicDetailPostFragment = TopicDetailPostFragment.this;
                this.label = 1;
                if (topicDetailPostFragment.refresh(false, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C219251(null), 2, (Object) null);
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        VideoAutoPlayManager videoAutoPlayManager = getVideoAutoPlayManager();
        RecyclerView recyclerView = this.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.releaseAllVideos(recyclerView);
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new VideoReleaseEvent(), false, false, 4, null);
    }
}
