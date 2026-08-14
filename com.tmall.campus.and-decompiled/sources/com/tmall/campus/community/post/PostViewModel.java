package com.tmall.campus.community.post;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.post.adapter.CommentAdapter;
import com.tmall.campus.community.post.bean.CommentDetailResult;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.community.post.bean.SendFlowerBoardInfo;
import com.tmall.campus.community.post.track.PostDetailTracker;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FollowType;
import com.tmall.campus.p1499ui.bean.PostAttentionResult;
import com.tmall.campus.p1499ui.bean.PostAttentionStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostVoteResult;
import com.tmall.campus.p1499ui.bean.PostVoteStatus;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 o2\u00020\u0001:\u0002poB\u0007¢\u0006\u0004\bn\u0010\u000bJ)\u0010\b\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 2\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\"\u0010\u001cJ*\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b$\u0010\u001cJ3\u0010)\u001a\u00020(2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010&¢\u0006\u0004\b)\u0010*J(\u0010/\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-H\u0086@¢\u0006\u0004\b/\u00100J(\u00103\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b3\u00104J/\u00107\u001a\u00020(2\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010&¢\u0006\u0004\b7\u0010*J\u0018\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b9\u0010:J \u0010<\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b<\u0010=R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR0\u0010E\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160 0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010L\u001a\b\u0012\u0004\u0012\u00020K0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020O0D8\u0006¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010HR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020R0D8\u0006¢\u0006\f\n\u0004\bS\u0010F\u001a\u0004\bT\u0010HR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020U0D8\u0006¢\u0006\f\n\u0004\bV\u0010F\u001a\u0004\bW\u0010HR\u001f\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0D8\u0006¢\u0006\f\n\u0004\bY\u0010F\u001a\u0004\b\n\u0010HR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0D8\u0006¢\u0006\f\n\u0004\b[\u0010F\u001a\u0004\b\\\u0010HR'\u0010^\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010]\u0018\u00010 0D8\u0006¢\u0006\f\n\u0004\b^\u0010F\u001a\u0004\b_\u0010HR'\u0010a\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010 0D8\u0006¢\u0006\f\n\u0004\ba\u0010F\u001a\u0004\bb\u0010HR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\"\u0010h\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m¨\u0006q"}, m86443d2 = {"Lcom/tmall/campus/community/post/PostViewModel;", "Landroidx/lifecycle/ViewModel;", "", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "commentList", "", DXBindingXConstant.RESET, "", "checkLoadState", "(Ljava/util/List;Z)V", "getPostTemplate", "()V", "Lcom/tmall/campus/community/post/adapter/CommentAdapter;", "commentAdapter", "setCommentAdapter", "(Lcom/tmall/campus/community/post/adapter/CommentAdapter;)V", "", "postId", "hasCache", "(Ljava/lang/String;)Z", "", AppManifest.OfflineResource.PRELOAD_STRATEGY, "Lcom/tmall/campus/ui/bean/PostInfo;", "outerPostInfo", "loadFirstPageCache", "(JLjava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isShowLoading", "loadFirstPageComment", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMoreComment", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPraise", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "praisePost", "commentId", "praiseComment", "parentCommentId", "Lkotlin/Function0;", "complete", "Lkotlinx/coroutines/Job;", "loadCommentDetails", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/Job;", "homepageHavanaId", "followType", "Lcom/tmall/campus/ui/enums/FollowChannal;", "scene", "postAttention", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/enums/FollowChannal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voteId", "voteOptionId", "postVote", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bizId", "bizType", "loadSendFlowerRank", "havanId", "getFindInspirationData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskId", "getAIRealDetail", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onLoadingAnimStart", "Lkotlin/jvm/functions/Function0;", "getOnLoadingAnimStart", "()Lkotlin/jvm/functions/Function0;", "setOnLoadingAnimStart", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/MutableLiveData;", "postDetailInfo", "Landroidx/lifecycle/MutableLiveData;", "getPostDetailInfo", "()Landroidx/lifecycle/MutableLiveData;", "setPostDetailInfo", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "Lcom/tmall/campus/community/post/PostViewModel$CommentDetailWrapper;", "commentDetailResult", "getCommentDetailResult", "Lcom/tmall/campus/ui/bean/PostAttentionResult;", "postAttentionLiveData", "getPostAttentionLiveData", "Lcom/tmall/campus/ui/bean/PostVoteResult;", "postVoteLiveData", "getPostVoteLiveData", "Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "postTemplate", "Lcom/tmall/campus/community/post/bean/SendFlowerBoardInfo;", "flowerBoardResult", "getFlowerBoardResult", "Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "inspirationLiveData", "getInspirationLiveData", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource;", "aiRealDetailLiveData", "getAiRealDetailLiveData", "Lcom/tmall/campus/community/post/adapter/CommentAdapter;", "", "curPageNum", "I", "curDetailPageNum", "totalLimit", "Z", "getTotalLimit", "()Z", "setTotalLimit", "(Z)V", "<init>", "Companion", "CommentDetailWrapper", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostViewModel.kt\ncom/tmall/campus/community/post/PostViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1#2:309\n1855#3,2:310\n1855#3,2:312\n1855#3,2:314\n*S KotlinDebug\n*F\n+ 1 PostViewModel.kt\ncom/tmall/campus/community/post/PostViewModel\n*L\n98#1:310,2\n127#1:312,2\n144#1:314,2\n*E\n"})
public final class PostViewModel extends ViewModel {

    @Nullable
    public CommentAdapter commentAdapter;

    @Nullable
    public Function0<Unit> onLoadingAnimStart;
    public boolean totalLimit;

    @NotNull
    public MutableLiveData<BaseResponse<PostInfo>> postDetailInfo = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<CommentDetailWrapper> commentDetailResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PostAttentionResult> postAttentionLiveData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PostVoteResult> postVoteLiveData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PostTemplate.CustomPublishTemplate> postTemplate = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<SendFlowerBoardInfo> flowerBoardResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<InspirationResource>> inspirationLiveData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoDetailResource>> aiRealDetailLiveData = new MutableLiveData<>();
    public int curPageNum = 1;
    public int curDetailPageNum = 1;

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$getAIRealDetail$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0}, m86455l = {299}, m86456m = "getAIRealDetail", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C217281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217281(Continuation<? super C217281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.getAIRealDetail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$getFindInspirationData$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER}, m86456m = "getFindInspirationData", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C217291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217291(Continuation<? super C217291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.getFindInspirationData(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadFirstPageCache$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0, 0}, m86455l = {101}, m86456m = "loadFirstPageCache", m86457n = {"this", "commentList"}, m86458s = {"L$0", "L$1"})
    public static final class C217311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C217311(Continuation<? super C217311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.loadFirstPageCache(0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadFirstPageComment$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0, 0, 0, 1, 1}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 130}, m86456m = "loadFirstPageComment", m86457n = {"this", "commentList", "postId", "this", "commentList"}, m86458s = {"L$0", "L$1", "J$0", "L$0", "L$1"})
    public static final class C217331 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C217331(Continuation<? super C217331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.loadFirstPageComment(0L, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadMoreComment$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0, 0, 1, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 147}, m86456m = "loadMoreComment", m86457n = {"this", "commentList", "this", "commentList"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C217351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C217351(Continuation<? super C217351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.loadMoreComment(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$postAttention$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM}, m86456m = "postAttention", m86457n = {"this", "homepageHavanaId", "followType"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C217381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C217381(Continuation<? super C217381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.postAttention(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$postVote$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel", m86453f = "PostViewModel.kt", m86454i = {0, 0, 0, 0}, m86455l = {239}, m86456m = "postVote", m86457n = {"this", "postId", "voteId", "voteOptionId"}, m86458s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C217391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C217391(Continuation<? super C217391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostViewModel.this.postVote(null, null, null, this);
        }
    }

    public final void setOnLoadingAnimStart(@Nullable Function0<Unit> function0) {
        this.onLoadingAnimStart = function0;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<PostInfo>> getPostDetailInfo() {
        return this.postDetailInfo;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    @NotNull
    public final MutableLiveData<CommentDetailWrapper> getCommentDetailResult() {
        return this.commentDetailResult;
    }

    @NotNull
    public final MutableLiveData<PostAttentionResult> getPostAttentionLiveData() {
        return this.postAttentionLiveData;
    }

    @NotNull
    public final MutableLiveData<PostVoteResult> getPostVoteLiveData() {
        return this.postVoteLiveData;
    }

    @NotNull
    public final MutableLiveData<SendFlowerBoardInfo> getFlowerBoardResult() {
        return this.flowerBoardResult;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<InspirationResource>> getInspirationLiveData() {
        return this.inspirationLiveData;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoDetailResource>> getAiRealDetailLiveData() {
        return this.aiRealDetailLiveData;
    }

    public final boolean getTotalLimit() {
        return this.totalLimit;
    }

    public final void setTotalLimit(boolean z) {
        this.totalLimit = z;
    }

    public final void getPostTemplate() {
        this.postTemplate.postValue(PostUtils.INSTANCE.getCustomTemplate());
    }

    public final void setCommentAdapter(@NotNull CommentAdapter commentAdapter) {
        Intrinsics.checkNotNullParameter(commentAdapter, "commentAdapter");
        this.commentAdapter = commentAdapter;
    }

    public final boolean hasCache(@Nullable String postId) {
        if (postId == null) {
            return false;
        }
        return PostDetailCacheHelper.INSTANCE.hasCacheForKey(postId);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstPageCache(long j, @Nullable String str, @Nullable PostInfo postInfo, @NotNull Continuation<? super Unit> continuation) {
        C217311 c217311;
        PostViewModel postViewModel;
        List list;
        Unit unit;
        if (continuation instanceof C217311) {
            c217311 = (C217311) continuation;
            int i = c217311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217311.label = i - Integer.MIN_VALUE;
            } else {
                c217311 = new C217311(continuation);
            }
        }
        Object obj = c217311.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            PostDetailCacheHelper postDetailCacheHelper = PostDetailCacheHelper.INSTANCE;
            if (!postDetailCacheHelper.isDiskCacheOpen()) {
                return Unit.INSTANCE;
            }
            this.curPageNum = 1;
            ArrayList arrayList = new ArrayList();
            PostInfo postInfo2 = (PostInfo) postDetailCacheHelper.getObject(String.valueOf(j));
            if (postInfo2 != null && postInfo2.getPreloadTag()) {
                PostDetailTracker postDetailTracker = PostDetailTracker.INSTANCE;
                String jSONString = JSON.toJSONString(postInfo2);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                postDetailTracker.reportHitCacheSuccess(jSONString);
            }
            if (postInfo2 == null) {
                if (str != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(str), Boxing.boxBoolean(true))) {
                    PostDetailTracker.INSTANCE.reportHitCacheFailed(String.valueOf(j));
                }
                if (postInfo != null) {
                    this.postDetailInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, postInfo, false, 8, null));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.postDetailInfo.postValue(null);
                }
                return Unit.INSTANCE;
            }
            this.postDetailInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, postInfo2, false, 8, null));
            List<PostInfo.Comment> comments = postInfo2.getComments();
            if (comments != null) {
                for (PostInfo.Comment comment : comments) {
                    if (comment != null) {
                        arrayList.add(comment);
                    }
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C217325 c217325 = new C217325(arrayList, null);
            c217311.L$0 = this;
            c217311.L$1 = arrayList;
            c217311.label = 1;
            if (BuildersKt.withContext(main, c217325, c217311) == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
            list = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c217311.L$1;
            postViewModel = (PostViewModel) c217311.L$0;
            ResultKt.throwOnFailure(obj);
        }
        checkLoadState$default(postViewModel, list, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadFirstPageCache$5 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadFirstPageCache$5", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217325 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo.Comment> $commentList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217325(List<PostInfo.Comment> list, Continuation<? super C217325> continuation) {
            super(2, continuation);
            this.$commentList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostViewModel.this.new C217325(this.$commentList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217325) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CommentAdapter commentAdapter = PostViewModel.this.commentAdapter;
                if (commentAdapter != null) {
                    commentAdapter.setStateViewEnable(true);
                }
                CommentAdapter commentAdapter2 = PostViewModel.this.commentAdapter;
                if (commentAdapter2 == null) {
                    return null;
                }
                commentAdapter2.submitList(this.$commentList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object loadFirstPageComment$default(PostViewModel postViewModel, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return postViewModel.loadFirstPageComment(j, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstPageComment(long j, boolean z, @NotNull Continuation<? super Unit> continuation) {
        C217331 c217331;
        PostViewModel postViewModel;
        List<PostInfo.Comment> list;
        long j2;
        Function0<Unit> function0;
        List<PostInfo.Comment> list2;
        PostViewModel postViewModel2;
        List<PostInfo.Comment> comments;
        PostInfo.Vote vote;
        if (continuation instanceof C217331) {
            c217331 = (C217331) continuation;
            int i = c217331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217331.label = i - Integer.MIN_VALUE;
            } else {
                c217331 = new C217331(continuation);
            }
        }
        Object obj = c217331.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217331.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!PostDetailCacheHelper.INSTANCE.hasCacheForKey(String.valueOf(j)) && z && (function0 = this.onLoadingAnimStart) != null) {
                function0.invoke();
            }
            ArrayList arrayList = new ArrayList();
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217331.L$0 = this;
            c217331.L$1 = arrayList;
            c217331.J$0 = j;
            c217331.label = 1;
            Object postDetail$default = CommunityRepository.getPostDetail$default(communityRepository, j, 1, 10, false, c217331, 8, null);
            if (postDetail$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
            list = arrayList;
            obj = postDetail$default;
            j2 = j;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) c217331.L$1;
                postViewModel2 = (PostViewModel) c217331.L$0;
                ResultKt.throwOnFailure(obj);
                postViewModel2.checkLoadState(list2, true);
                return Unit.INSTANCE;
            }
            j2 = c217331.J$0;
            list = (List) c217331.L$1;
            postViewModel = (PostViewModel) c217331.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            postViewModel.postDetailInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        PostInfo postInfo = (PostInfo) baseResponse.getData();
        if (postInfo != null && (vote = postInfo.getVote()) != null) {
            vote.prepareVoteOptions();
        }
        postViewModel.postDetailInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, "networkData", baseResponse.getData(), false, 8, null));
        PostDetailCacheHelper.INSTANCE.put(String.valueOf(j2), baseResponse.getData());
        PostInfo postInfo2 = (PostInfo) baseResponse.getData();
        if (postInfo2 != null && (comments = postInfo2.getComments()) != null) {
            for (PostInfo.Comment comment : comments) {
                if (comment != null) {
                    list.add(comment);
                }
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C217343 c217343 = postViewModel.new C217343(list, null);
        c217331.L$0 = postViewModel;
        c217331.L$1 = list;
        c217331.label = 2;
        if (BuildersKt.withContext(main, c217343, c217331) == coroutine_suspended) {
            return coroutine_suspended;
        }
        list2 = list;
        postViewModel2 = postViewModel;
        postViewModel2.checkLoadState(list2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadFirstPageComment$3 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadFirstPageComment$3", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217343 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo.Comment> $commentList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217343(List<PostInfo.Comment> list, Continuation<? super C217343> continuation) {
            super(2, continuation);
            this.$commentList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostViewModel.this.new C217343(this.$commentList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217343) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CommentAdapter commentAdapter = PostViewModel.this.commentAdapter;
                if (commentAdapter != null) {
                    commentAdapter.setStateViewEnable(true);
                }
                CommentAdapter commentAdapter2 = PostViewModel.this.commentAdapter;
                if (commentAdapter2 == null) {
                    return null;
                }
                commentAdapter2.submitList(this.$commentList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMoreComment(long j, @NotNull Continuation<? super Unit> continuation) {
        C217351 c217351;
        PostViewModel postViewModel;
        List list;
        PostViewModel postViewModel2;
        List<PostInfo.Comment> comments;
        if (continuation instanceof C217351) {
            c217351 = (C217351) continuation;
            int i = c217351.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217351.label = i - Integer.MIN_VALUE;
            } else {
                c217351 = new C217351(continuation);
            }
        }
        Object obj = c217351.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217351.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            int i3 = this.curPageNum;
            c217351.L$0 = this;
            c217351.L$1 = arrayList;
            c217351.label = 1;
            Object postDetail$default = CommunityRepository.getPostDetail$default(communityRepository, j, i3, 10, false, c217351, 8, null);
            if (postDetail$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
            list = arrayList;
            obj = postDetail$default;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c217351.L$1;
                postViewModel2 = (PostViewModel) c217351.L$0;
                ResultKt.throwOnFailure(obj);
                checkLoadState$default(postViewModel2, list, false, 2, null);
                return Unit.INSTANCE;
            }
            list = (List) c217351.L$1;
            postViewModel = (PostViewModel) c217351.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            postViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            return Unit.INSTANCE;
        }
        PostInfo postInfo = (PostInfo) baseResponse.getData();
        if (postInfo != null && (comments = postInfo.getComments()) != null) {
            for (PostInfo.Comment comment : comments) {
                if (comment != null) {
                    list.add(comment);
                }
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C217363 c217363 = new C217363(list, postViewModel, null);
        c217351.L$0 = postViewModel;
        c217351.L$1 = list;
        c217351.label = 2;
        if (BuildersKt.withContext(main, c217363, c217351) == coroutine_suspended) {
            return coroutine_suspended;
        }
        postViewModel2 = postViewModel;
        checkLoadState$default(postViewModel2, list, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadMoreComment$3 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadMoreComment$3", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostViewModel.kt\ncom/tmall/campus/community/post/PostViewModel$loadMoreComment$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    public static final class C217363 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo.Comment> $commentList;
        int label;
        final /* synthetic */ PostViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217363(List<PostInfo.Comment> list, PostViewModel postViewModel, Continuation<? super C217363> continuation) {
            super(2, continuation);
            this.$commentList = list;
            this.this$0 = postViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217363(this.$commentList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217363) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<PostInfo.Comment> list = this.$commentList;
            CommentAdapter commentAdapter = this.this$0.commentAdapter;
            if (commentAdapter == null) {
                return null;
            }
            commentAdapter.addAll(list);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void checkLoadState$default(PostViewModel postViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        postViewModel.checkLoadState(list, z);
    }

    private final void checkLoadState(List<PostInfo.Comment> commentList, boolean reset) {
        if (reset) {
            this.curPageNum = 1;
        }
        if (commentList != null && commentList.size() == 0 && this.curPageNum == 1) {
            this.loadState.postValue(LoadState.None.INSTANCE);
        } else if (commentList == null || commentList.size() < 10) {
            this.loadState.postValue(new LoadState.NotLoading(true));
        } else {
            this.curPageNum++;
            this.loadState.postValue(new LoadState.NotLoading(false));
        }
    }

    @Nullable
    public final Object praisePost(long j, boolean z, @NotNull Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        return CommunityRepository.INSTANCE.praise(j, 1, z ? 1 : 2, UUIDGenerator.INSTANCE.newOne(), continuation);
    }

    @Nullable
    public final Object praiseComment(long j, boolean z, @NotNull Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        if (z) {
            VibratorUtil.INSTANCE.thumbUpVibration();
        }
        return CommunityRepository.INSTANCE.praise(j, 2, z ? 1 : 2, UUIDGenerator.INSTANCE.newOne(), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadCommentDetails$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadCommentDetails$1", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {211, 211, 211, 211, 211, 211}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostViewModel.kt\ncom/tmall/campus/community/post/PostViewModel$loadCommentDetails$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    public static final class C217301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $complete;
        final /* synthetic */ String $parentCommentId;
        final /* synthetic */ String $postId;
        Object L$0;
        int label;
        final /* synthetic */ PostViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217301(String str, String str2, PostViewModel postViewModel, Function0<Unit> function0, Continuation<? super C217301> continuation) {
            super(2, continuation);
            this.$postId = str;
            this.$parentCommentId = str2;
            this.this$0 = postViewModel;
            this.$complete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217301(this.$postId, this.$parentCommentId, this.this$0, this.$complete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Long longOrNull;
            Long longOrNull2;
            List<PostInfo.Comment> childCommentList;
            APIResponse<CommentDetailResult> aPIResponseExecute;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        try {
                            String str = this.$postId;
                            if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
                                Unit unit = Unit.INSTANCE;
                                MainCoroutineDispatcher main = Dispatchers.getMain();
                                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$complete, null);
                                this.L$0 = unit;
                                this.label = 1;
                                return BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended ? coroutine_suspended : unit;
                            }
                            long jLongValue = longOrNull.longValue();
                            String str2 = this.$parentCommentId;
                            if (str2 == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) == null) {
                                Unit unit2 = Unit.INSTANCE;
                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                AnonymousClass3 anonymousClass32 = new AnonymousClass3(this.$complete, null);
                                this.L$0 = unit2;
                                this.label = 2;
                                return BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended ? coroutine_suspended : unit2;
                            }
                            APICall<CommentDetailResult> commentDetails = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).getCommentDetails(jLongValue, longOrNull2.longValue(), this.this$0.curDetailPageNum, 10);
                            CommentDetailResult commentDetailResultBody = (commentDetails == null || (aPIResponseExecute = commentDetails.execute()) == null) ? null : aPIResponseExecute.body();
                            if (commentDetailResultBody == null) {
                                this.this$0.getCommentDetailResult().postValue(null);
                                Unit unit3 = Unit.INSTANCE;
                                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                                AnonymousClass3 anonymousClass33 = new AnonymousClass3(this.$complete, null);
                                this.L$0 = unit3;
                                this.label = 3;
                                return BuildersKt.withContext(main3, anonymousClass33, this) == coroutine_suspended ? coroutine_suspended : unit3;
                            }
                            CommentDetailWrapper value = this.this$0.getCommentDetailResult().getValue();
                            CommentDetailResult result = value != null ? value.getResult() : null;
                            boolean z = false;
                            if (this.this$0.curDetailPageNum > 1) {
                                ArrayList arrayList = new ArrayList();
                                if (result != null && (childCommentList = result.getChildCommentList()) != null) {
                                    Boxing.boxBoolean(arrayList.addAll(childCommentList));
                                }
                                List<PostInfo.Comment> childCommentList2 = commentDetailResultBody.getChildCommentList();
                                if (childCommentList2 != null) {
                                    Boxing.boxBoolean(arrayList.addAll(childCommentList2));
                                }
                                CommentDetailResult commentDetailResult = new CommentDetailResult(commentDetailResultBody.getParentComment(), arrayList);
                                List<PostInfo.Comment> childCommentList3 = commentDetailResultBody.getChildCommentList();
                                if (childCommentList3 != null && childCommentList3.size() >= 10) {
                                    z = true;
                                }
                                this.this$0.getCommentDetailResult().postValue(new CommentDetailWrapper(commentDetailResult, z));
                            } else {
                                List<PostInfo.Comment> childCommentList4 = commentDetailResultBody.getChildCommentList();
                                if (childCommentList4 != null && childCommentList4.size() >= 10) {
                                    z = true;
                                }
                                this.this$0.getCommentDetailResult().postValue(new CommentDetailWrapper(commentDetailResultBody, z));
                            }
                            this.this$0.curDetailPageNum++;
                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass34 = new AnonymousClass3(this.$complete, null);
                            this.label = 4;
                            if (BuildersKt.withContext(main4, anonymousClass34, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception unused) {
                            this.this$0.getCommentDetailResult().postValue(null);
                            MainCoroutineDispatcher main5 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass35 = new AnonymousClass3(this.$complete, null);
                            this.label = 5;
                            if (BuildersKt.withContext(main5, anonymousClass35, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } catch (Throwable th) {
                        MainCoroutineDispatcher main6 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass36 = new AnonymousClass3(this.$complete, null);
                        this.L$0 = th;
                        this.label = 6;
                        if (BuildersKt.withContext(main6, anonymousClass36, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                    break;
                case 1:
                    Unit unit4 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit4;
                case 2:
                    Unit unit5 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit5;
                case 3:
                    Unit unit6 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit6;
                case 4:
                case 5:
                    ResultKt.throwOnFailure(obj);
                    break;
                case 6:
                    Throwable th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadCommentDetails$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: PostViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadCommentDetails$1$3", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $complete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$complete = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$complete, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function0<Unit> function0 = this.$complete;
                if (function0 == null) {
                    return null;
                }
                function0.invoke();
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job loadCommentDetails$default(PostViewModel postViewModel, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return postViewModel.loadCommentDetails(str, str2, function0);
    }

    @NotNull
    public final Job loadCommentDetails(@Nullable String postId, @Nullable String parentCommentId, @Nullable Function0<Unit> complete) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C217301(postId, parentCommentId, this, complete, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postAttention(@NotNull String str, @NotNull String str2, @NotNull FollowChannal followChannal, @NotNull Continuation<? super Unit> continuation) {
        C217381 c217381;
        PostViewModel postViewModel;
        String message;
        String result;
        if (continuation instanceof C217381) {
            c217381 = (C217381) continuation;
            int i = c217381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217381.label = i - Integer.MIN_VALUE;
            } else {
                c217381 = new C217381(continuation);
            }
        }
        Object objPostAttention = c217381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPostAttention);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String value = followChannal.getValue();
            c217381.L$0 = this;
            c217381.L$1 = str;
            c217381.L$2 = str2;
            c217381.label = 1;
            objPostAttention = communityRepository.postAttention(str, str2, value, c217381);
            if (objPostAttention == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c217381.L$2;
            str = (String) c217381.L$1;
            postViewModel = (PostViewModel) c217381.L$0;
            ResultKt.throwOnFailure(objPostAttention);
        }
        BaseResponse baseResponse = (BaseResponse) objPostAttention;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        PostAttentionStatus postAttentionStatus = (PostAttentionStatus) baseResponse.getData();
        String result2 = postAttentionStatus != null ? postAttentionStatus.getResult() : null;
        if (result2 == null || StringsKt__StringsJVMKt.isBlank(result2)) {
            if (Intrinsics.areEqual(str2, FollowType.FOLLOW.getType())) {
                ToastUtils.showToast$default(Resource.getString(R$string.post_attention_error), 0, 2, null);
            } else if (Intrinsics.areEqual(str2, FollowType.UNFOLLOW.getType())) {
                ToastUtils.showToast$default(Resource.getString(R$string.post_cancel_attention_error), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        PostAttentionStatus postAttentionStatus2 = (PostAttentionStatus) baseResponse.getData();
        if (postAttentionStatus2 != null && (result = postAttentionStatus2.getResult()) != null) {
            postViewModel.postAttentionLiveData.postValue(new PostAttentionResult(str2, result, str));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postVote(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Unit> continuation) {
        C217391 c217391;
        PostViewModel postViewModel;
        String message;
        String result;
        if (continuation instanceof C217391) {
            c217391 = (C217391) continuation;
            int i = c217391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217391.label = i - Integer.MIN_VALUE;
            } else {
                c217391 = new C217391(continuation);
            }
        }
        Object objPostVote = c217391.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPostVote);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217391.L$0 = this;
            c217391.L$1 = str;
            c217391.L$2 = str2;
            c217391.L$3 = str3;
            c217391.label = 1;
            objPostVote = communityRepository.postVote(str, str2, str3, c217391);
            if (objPostVote == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c217391.L$3;
            str2 = (String) c217391.L$2;
            str = (String) c217391.L$1;
            postViewModel = (PostViewModel) c217391.L$0;
            ResultKt.throwOnFailure(objPostVote);
        }
        BaseResponse baseResponse = (BaseResponse) objPostVote;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        PostVoteStatus postVoteStatus = (PostVoteStatus) baseResponse.getData();
        if (postVoteStatus != null && (result = postVoteStatus.getResult()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(false))) {
            ToastUtils.showToast$default(Resource.getString(R$string.post_vote_failed), 0, 2, null);
            return Unit.INSTANCE;
        }
        postViewModel.postVoteLiveData.postValue(new PostVoteResult(str, str2, str3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadSendFlowerRank$1 */
    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadSendFlowerRank$1", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostViewModel.kt\ncom/tmall/campus/community/post/PostViewModel$loadSendFlowerRank$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    public static final class C217371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bizId;
        final /* synthetic */ String $bizType;
        final /* synthetic */ Function0<Unit> $complete;
        Object L$0;
        int label;
        final /* synthetic */ PostViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217371(String str, String str2, PostViewModel postViewModel, Function0<Unit> function0, Continuation<? super C217371> continuation) {
            super(2, continuation);
            this.$bizId = str;
            this.$bizType = str2;
            this.this$0 = postViewModel;
            this.$complete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217371(this.$bizId, this.$bizType, this.this$0, this.$complete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            APIResponse<SendFlowerBoardInfo> aPIResponseExecute;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    try {
                        APICall<SendFlowerBoardInfo> sendFlowerBoard = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).getSendFlowerBoard(this.$bizId, this.$bizType, this.this$0.curDetailPageNum, 20);
                        SendFlowerBoardInfo sendFlowerBoardInfoBody = (sendFlowerBoard == null || (aPIResponseExecute = sendFlowerBoard.execute()) == null) ? null : aPIResponseExecute.body();
                        if (sendFlowerBoardInfoBody == null) {
                            this.this$0.getFlowerBoardResult().postValue(null);
                            Unit unit = Unit.INSTANCE;
                            MainCoroutineDispatcher main = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$complete, null);
                            this.L$0 = unit;
                            this.label = 1;
                            return BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended ? coroutine_suspended : unit;
                        }
                        SendFlowerBoardInfo value = this.this$0.getFlowerBoardResult().getValue();
                        List<RankInfo> rankList = value != null ? value.getRankList() : null;
                        if (this.this$0.curDetailPageNum > 1) {
                            ArrayList arrayList = new ArrayList();
                            if (rankList != null) {
                                Boxing.boxBoolean(arrayList.addAll(rankList));
                            }
                            List<RankInfo> rankList2 = sendFlowerBoardInfoBody.getRankList();
                            if (rankList2 != null) {
                                Boxing.boxBoolean(arrayList.addAll(rankList2));
                            }
                            this.this$0.getFlowerBoardResult().postValue(new SendFlowerBoardInfo(sendFlowerBoardInfoBody.getHasMore(), arrayList, sendFlowerBoardInfoBody.getTotalGivePoint(), sendFlowerBoardInfoBody.getTotalGiverCount(), sendFlowerBoardInfoBody.getTotal()));
                        } else {
                            this.this$0.getFlowerBoardResult().postValue(sendFlowerBoardInfoBody);
                        }
                        this.this$0.curDetailPageNum++;
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass32 = new AnonymousClass3(this.$complete, null);
                        this.label = 2;
                        if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception unused) {
                        this.this$0.getFlowerBoardResult().postValue(null);
                        MainCoroutineDispatcher main3 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass33 = new AnonymousClass3(this.$complete, null);
                        this.label = 3;
                        if (BuildersKt.withContext(main3, anonymousClass33, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (Throwable th) {
                    MainCoroutineDispatcher main4 = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass34 = new AnonymousClass3(this.$complete, null);
                    this.L$0 = th;
                    this.label = 4;
                    if (BuildersKt.withContext(main4, anonymousClass34, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
            } else {
                if (i == 1) {
                    Unit unit2 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit2;
                }
                if (i != 2 && i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th2;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.post.PostViewModel$loadSendFlowerRank$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: PostViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostViewModel$loadSendFlowerRank$1$3", m86453f = "PostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $complete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$complete = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$complete, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function0<Unit> function0 = this.$complete;
                if (function0 == null) {
                    return null;
                }
                function0.invoke();
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job loadSendFlowerRank$default(PostViewModel postViewModel, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return postViewModel.loadSendFlowerRank(str, str2, function0);
    }

    @NotNull
    public final Job loadSendFlowerRank(@NotNull String bizId, @NotNull String bizType, @Nullable Function0<Unit> complete) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C217371(bizId, bizType, this, complete, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFindInspirationData(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C217291 c217291;
        PostViewModel postViewModel;
        String message;
        if (continuation instanceof C217291) {
            c217291 = (C217291) continuation;
            int i = c217291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217291.label = i - Integer.MIN_VALUE;
            } else {
                c217291 = new C217291(continuation);
            }
        }
        Object inspirationList = c217291.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(inspirationList);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217291.L$0 = this;
            c217291.label = 1;
            inspirationList = communityRepository.getInspirationList(str, c217291);
            if (inspirationList == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            postViewModel = (PostViewModel) c217291.L$0;
            ResultKt.throwOnFailure(inspirationList);
        }
        BaseResponse<InspirationResource> baseResponse = (BaseResponse) inspirationList;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            postViewModel.inspirationLiveData.postValue(null);
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        postViewModel.inspirationLiveData.postValue(baseResponse);
        KVPreferences.INSTANCE.put("community_inspiration_style", JSON.toJSONString(baseResponse.getData()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAIRealDetail(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        C217281 c217281;
        PostViewModel postViewModel;
        String message;
        if (continuation instanceof C217281) {
            c217281 = (C217281) continuation;
            int i = c217281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217281.label = i - Integer.MIN_VALUE;
            } else {
                c217281 = new C217281(continuation);
            }
        }
        Object aIRealDetail = c217281.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217281.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(aIRealDetail);
            if (!CommunityUtils.INSTANCE.enableAISwitchOpen()) {
                return Unit.INSTANCE;
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217281.L$0 = this;
            c217281.label = 1;
            aIRealDetail = communityRepository.getAIRealDetail(str, str2, c217281);
            if (aIRealDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
            postViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            postViewModel = (PostViewModel) c217281.L$0;
            ResultKt.throwOnFailure(aIRealDetail);
        }
        BaseResponse<AIPhotoDetailResource> baseResponse = (BaseResponse) aIRealDetail;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        postViewModel.aiRealDetailLiveData.postValue(baseResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: PostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/post/PostViewModel$CommentDetailWrapper;", "", "result", "Lcom/tmall/campus/community/post/bean/CommentDetailResult;", ProtocolConst.KEY_HAS_MORE, "", "(Lcom/tmall/campus/community/post/bean/CommentDetailResult;Z)V", "getHasMore", "()Z", "getResult", "()Lcom/tmall/campus/community/post/bean/CommentDetailResult;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class CommentDetailWrapper {
        public final boolean hasMore;

        @NotNull
        public final CommentDetailResult result;

        public CommentDetailWrapper(@NotNull CommentDetailResult result, boolean z) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
            this.hasMore = z;
        }

        public final boolean getHasMore() {
            return this.hasMore;
        }

        @NotNull
        public final CommentDetailResult getResult() {
            return this.result;
        }
    }
}
