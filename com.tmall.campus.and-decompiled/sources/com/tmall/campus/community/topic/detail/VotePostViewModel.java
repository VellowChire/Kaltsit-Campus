package com.tmall.campus.community.topic.detail;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1574uc.webview.export.extension.UCExtension;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.adapter.VotePostAdapter;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.bean.VotePostType;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.UUIDGenerator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bV\u0010WJ8\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000f\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0010\u0010\u000eJ\"\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0018\u0010\u000eJ\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0019\u0010\u000eJ\"\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\"\u0010#J.\u0010%\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b%\u0010\u000bJ.\u0010&\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b&\u0010\u000bJ.\u0010*\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b*\u0010+J*\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010\b2\u0006\u0010'\u001a\u00020,2\u0006\u0010-\u001a\u00020!H\u0086@¢\u0006\u0004\b/\u00100J \u00103\u001a\u00020\f2\u0006\u00102\u001a\u0002012\u0006\u0010(\u001a\u00020,H\u0086@¢\u0006\u0004\b3\u00104R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00105R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0018\u0010>\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0016\u0010@\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u0016\u0010A\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00107R\u0018\u0010B\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00109R\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010D\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010<R(\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0E8\u0006¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010JR)\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020P0O0E8\u0006¢\u0006\f\n\u0004\bQ\u0010H\u001a\u0004\bR\u0010JR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020S0E8\u0006¢\u0006\f\n\u0004\bT\u0010H\u001a\u0004\bU\u0010J¨\u0006X"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "votePostArgument", "Lcom/tmall/campus/community/topic/bean/VotePostType;", "postType", "", "keyword", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "getResponseByPostByType", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;Lcom/tmall/campus/community/topic/bean/VotePostType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loadFirstVoteCache", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFirstVotePost", "loadFirstDiscussPost", "loadFirstSearchPost", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/tmall/campus/ui/bean/PostInfo;", "postList", "checkLoadState", "(Ljava/util/List;Lcom/tmall/campus/community/topic/bean/VotePostType;)V", "loadMoreVotePost", "loadMoreDiscussPost", "loadMoreSearchPost", "makeDiscussTag", "()Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;", "adapter", "setAdapter", "(Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;)V", "", "hasCache", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;)Z", "votePostType", "loadFirstPage", "loadMorePost", "postId", "voteId", "voteOptionId", "voteForPost", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isPraise", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "praisePost", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "num", "purchaseTicket", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/topic/adapter/VotePostAdapter;", "votePageNum", "I", "votePageCursor", "Ljava/lang/String;", "votePageExtra", "voteHasMore", "Z", "discussPageNum", "discussPageCursor", "discussPageExtra", "discussHasMore", "searchPageNum", "searchPageCursor", "searchPageExtra", "searchHasMore", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "Landroidx/lifecycle/MutableLiveData;", "getLoadState", "()Landroidx/lifecycle/MutableLiveData;", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "postInfo", "getPostInfo", "Lkotlin/Pair;", "Lcom/tmall/campus/community/community/bean/VoteResult;", "voteResult", "getVoteResult", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "exchangeResult", "getExchangeResult", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVotePostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostViewModel.kt\ncom/tmall/campus/community/topic/detail/VotePostViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,433:1\n1#2:434\n1549#3:435\n1620#3,3:436\n1549#3:439\n1620#3,3:440\n1549#3:443\n1620#3,3:444\n1549#3:447\n1620#3,3:448\n1549#3:451\n1620#3,3:452\n1549#3:455\n1620#3,3:456\n1549#3:459\n1620#3,3:460\n1549#3:463\n1620#3,3:464\n1549#3:467\n1620#3,3:468\n*S KotlinDebug\n*F\n+ 1 VotePostViewModel.kt\ncom/tmall/campus/community/topic/detail/VotePostViewModel\n*L\n145#1:435\n145#1:436,3\n167#1:439\n167#1:440,3\n185#1:443\n185#1:444,3\n214#1:447\n214#1:448,3\n243#1:451\n243#1:452,3\n324#1:455\n324#1:456,3\n338#1:459\n338#1:460,3\n359#1:463\n359#1:464,3\n380#1:467\n380#1:468,3\n*E\n"})
public final class VotePostViewModel extends ViewModel {

    @Nullable
    public VotePostAdapter adapter;
    public boolean discussHasMore;

    @Nullable
    public String discussPageCursor;
    public boolean searchHasMore;

    @Nullable
    public String searchPageCursor;
    public boolean voteHasMore;

    @Nullable
    public String votePageCursor;
    public int votePageNum = 1;

    @NotNull
    public String votePageExtra = "";
    public int discussPageNum = 1;

    @NotNull
    public String discussPageExtra = "";
    public int searchPageNum = 1;

    @NotNull
    public String searchPageExtra = "";

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<TopicResourceCode>> postInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Pair<String, VoteResult>> voteResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PurchaseTicketResult> exchangeResult = new MutableLiveData<>();

    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VotePostType.values().length];
            try {
                iArr[VotePostType.VOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VotePostType.DISCUSS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VotePostType.SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstDiscussPost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 1, 1, 1}, m86455l = {207, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM}, m86456m = "loadFirstDiscussPost", m86457n = {"this", "this", "discussResponse", "postList"}, m86458s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class C219561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C219561(Continuation<? super C219561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadFirstDiscussPost(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstPage$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, Opcodes.IAND, 129, 130}, m86456m = "loadFirstPage", m86457n = {"this", "votePostArgument"}, m86458s = {"L$0", "L$1"})
    public static final class C219581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C219581(Continuation<? super C219581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadFirstPage(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstSearchPost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 1, 1, 1}, m86455l = {236, 250}, m86456m = "loadFirstSearchPost", m86457n = {"this", "this", "discussResponse", "postList"}, m86458s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class C219591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C219591(Continuation<? super C219591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadFirstSearchPost(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVoteCache$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK}, m86456m = "loadFirstVoteCache", m86457n = {"this", "postList"}, m86458s = {"L$0", "L$1"})
    public static final class C219611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C219611(Continuation<? super C219611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadFirstVoteCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVotePost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0, 1, 1, 1, 2, 2, 2}, m86455l = {160, 182, 192}, m86456m = "loadFirstVotePost", m86457n = {"this", "votePostArgument", "this", "voteResponse", "postList", "this", "voteResponse", "postList"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C219631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C219631(Continuation<? super C219631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadFirstVotePost(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadMoreDiscussPost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY}, m86456m = "loadMoreDiscussPost", m86457n = {"this", "postList"}, m86458s = {"L$0", "L$1"})
    public static final class C219651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C219651(Continuation<? super C219651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadMoreDiscussPost(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadMoreSearchPost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0}, m86455l = {375}, m86456m = "loadMoreSearchPost", m86457n = {"this", "postList"}, m86458s = {"L$0", "L$1"})
    public static final class C219661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C219661(Continuation<? super C219661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadMoreSearchPost(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadMoreVotePost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0, 0, 1, 1}, m86455l = {317, MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS}, m86456m = "loadMoreVotePost", m86457n = {"this", "votePostArgument", "postList", "this", "postList"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class C219671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C219671(Continuation<? super C219671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.loadMoreVotePost(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$purchaseTicket$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0}, m86455l = {TypedValues.CycleType.TYPE_WAVE_PHASE}, m86456m = "purchaseTicket", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C219681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C219681(Continuation<? super C219681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.purchaseTicket(0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$voteForPost$1 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel", m86453f = "VotePostViewModel.kt", m86454i = {0, 0}, m86455l = {405}, m86456m = "voteForPost", m86457n = {"this", "postId"}, m86458s = {"L$0", "L$1"})
    public static final class C219691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C219691(Continuation<? super C219691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VotePostViewModel.this.voteForPost(null, null, null, this);
        }
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<TopicResourceCode>> getPostInfo() {
        return this.postInfo;
    }

    @NotNull
    public final MutableLiveData<Pair<String, VoteResult>> getVoteResult() {
        return this.voteResult;
    }

    @NotNull
    public final MutableLiveData<PurchaseTicketResult> getExchangeResult() {
        return this.exchangeResult;
    }

    public final void setAdapter(@NotNull VotePostAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    public final boolean hasCache(@Nullable VotePostArgument votePostArgument) {
        if (votePostArgument == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(votePostArgument.getTopicId());
        sb.append('_');
        VotePostArgument.ActParam actParas = votePostArgument.getActParas();
        sb.append(actParas != null ? Integer.valueOf(actParas.getStageIdx()) : null);
        return PostDetailCacheHelper.INSTANCE.hasCacheForKey(sb.toString());
    }

    public static /* synthetic */ Object getResponseByPostByType$default(VotePostViewModel votePostViewModel, VotePostArgument votePostArgument, VotePostType votePostType, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return votePostViewModel.getResponseByPostByType(votePostArgument, votePostType, str, continuation);
    }

    public final Object getResponseByPostByType(VotePostArgument votePostArgument, VotePostType votePostType, String str, Continuation<? super BaseResponse<TopicResourceCode>> continuation) {
        int i;
        String str2;
        VotePostArgument.ActParam actParas;
        String str3 = null;
        if (votePostArgument == null) {
            return null;
        }
        VotePostArgument.ActParam actParas2 = votePostArgument.getActParas();
        if (actParas2 != null) {
            actParas2.setTab(votePostType.name());
        }
        if (str != null && (actParas = votePostArgument.getActParas()) != null) {
            actParas.setKeyword(str);
        }
        CommunityRepository communityRepository = CommunityRepository.INSTANCE;
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        String topicId = votePostArgument.getTopicId();
        String campusId = SchoolUtils.INSTANCE.getCampusId();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i2 = iArr[votePostType.ordinal()];
        if (i2 == 1) {
            i = this.votePageNum;
        } else if (i2 == 2) {
            i = this.discussPageNum;
        } else {
            i = i2 != 3 ? 1 : this.searchPageNum;
        }
        Integer numBoxInt = Boxing.boxInt(i);
        Integer numBoxInt2 = Boxing.boxInt(10);
        int i3 = iArr[votePostType.ordinal()];
        if (i3 == 1) {
            str3 = this.votePageCursor;
        } else if (i3 == 2) {
            str3 = this.discussPageCursor;
        } else if (i3 == 3) {
            str3 = this.searchPageCursor;
        }
        String str4 = str3;
        int i4 = iArr[votePostType.ordinal()];
        if (i4 == 1) {
            str2 = this.votePageExtra;
        } else if (i4 == 2) {
            str2 = this.discussPageExtra;
        } else if (i4 == 3) {
            str2 = this.searchPageExtra;
        } else {
            str2 = "";
        }
        return communityRepository.getTopicDetail(uIDSync, topicId, campusId, null, numBoxInt, numBoxInt2, false, str4, str2, votePostArgument.getActType(), true, JSON.toJSONString(votePostArgument.getActParas()), continuation);
    }

    public static /* synthetic */ Object loadFirstPage$default(VotePostViewModel votePostViewModel, VotePostArgument votePostArgument, VotePostType votePostType, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return votePostViewModel.loadFirstPage(votePostArgument, votePostType, str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstPage(@Nullable VotePostArgument votePostArgument, @NotNull VotePostType votePostType, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C219581 c219581;
        VotePostViewModel votePostViewModel;
        if (continuation instanceof C219581) {
            c219581 = (C219581) continuation;
            int i = c219581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219581.label = i - Integer.MIN_VALUE;
            } else {
                c219581 = new C219581(continuation);
            }
        }
        Object obj = c219581.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219581.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (votePostArgument == null) {
                return Unit.INSTANCE;
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[votePostType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    c219581.label = 3;
                    if (loadFirstDiscussPost(votePostArgument, c219581) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i3 != 3) {
                    return Unit.INSTANCE;
                }
                c219581.label = 4;
                if (loadFirstSearchPost(votePostArgument, str, c219581) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(votePostArgument.getTopicId());
            sb.append('_');
            VotePostArgument.ActParam actParas = votePostArgument.getActParas();
            sb.append(actParas != null ? Boxing.boxInt(actParas.getStageIdx()) : null);
            if (PostDetailCacheHelper.INSTANCE.hasCacheForKey(sb.toString())) {
                c219581.L$0 = this;
                c219581.L$1 = votePostArgument;
                c219581.label = 1;
                if (loadFirstVoteCache(votePostArgument, c219581) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            votePostViewModel = this;
            c219581.L$0 = null;
            c219581.L$1 = null;
            c219581.label = 2;
            if (votePostViewModel.loadFirstVotePost(votePostArgument, c219581) == coroutine_suspended) {
            }
        } else if (i2 == 1) {
            votePostArgument = (VotePostArgument) c219581.L$1;
            votePostViewModel = (VotePostViewModel) c219581.L$0;
            ResultKt.throwOnFailure(obj);
            c219581.L$0 = null;
            c219581.L$1 = null;
            c219581.label = 2;
            if (votePostViewModel.loadFirstVotePost(votePostArgument, c219581) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstVoteCache(VotePostArgument votePostArgument, Continuation<? super Unit> continuation) {
        C219611 c219611;
        VotePostViewModel votePostViewModel;
        List<PostInfo> list;
        List<PostInfo> posts;
        List listFilterNotNull;
        if (continuation instanceof C219611) {
            c219611 = (C219611) continuation;
            int i = c219611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219611.label = i - Integer.MIN_VALUE;
            } else {
                c219611 = new C219611(continuation);
            }
        }
        Object obj = c219611.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219611.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (votePostArgument == null) {
                return Unit.INSTANCE;
            }
            PostDetailCacheHelper postDetailCacheHelper = PostDetailCacheHelper.INSTANCE;
            if (!postDetailCacheHelper.isDiskCacheOpen()) {
                return Unit.INSTANCE;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(votePostArgument.getTopicId());
            sb.append('_');
            VotePostArgument.ActParam actParas = votePostArgument.getActParas();
            sb.append(actParas != null ? Boxing.boxInt(actParas.getStageIdx()) : null);
            TopicResourceCode topicResourceCode = (TopicResourceCode) postDetailCacheHelper.getObject(sb.toString());
            if (topicResourceCode != null) {
                FindPartnerResourceCode postTabVO = topicResourceCode.getPostTabVO();
                List<PostInfo> posts2 = postTabVO != null ? postTabVO.getPosts() : null;
                if (posts2 != null && !posts2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    FindPartnerResourceCode postTabVO2 = topicResourceCode.getPostTabVO();
                    if (postTabVO2 != null && (posts = postTabVO2.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
                        List<PostInfo> list2 = listFilterNotNull;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (PostInfo postInfo : list2) {
                            arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "VOTE", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
                        }
                        Boxing.boxBoolean(arrayList.addAll(arrayList2));
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C219624 c219624 = new C219624(arrayList, null);
                    c219611.L$0 = this;
                    c219611.L$1 = arrayList;
                    c219611.label = 1;
                    if (BuildersKt.withContext(main, c219624, c219611) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    votePostViewModel = this;
                    list = arrayList;
                }
            }
            this.postInfo.postValue(null);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = (List) c219611.L$1;
        votePostViewModel = (VotePostViewModel) c219611.L$0;
        ResultKt.throwOnFailure(obj);
        votePostViewModel.checkLoadState(list, VotePostType.VOTE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVoteCache$4 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVoteCache$4", m86453f = "VotePostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219624 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219624(List<PostInfo> list, Continuation<? super C219624> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostViewModel.this.new C219624(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219624) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostAdapter votePostAdapter = VotePostViewModel.this.adapter;
                if (votePostAdapter != null) {
                    votePostAdapter.setStateViewEnable(true);
                }
                VotePostAdapter votePostAdapter2 = VotePostViewModel.this.adapter;
                if (votePostAdapter2 == null) {
                    return null;
                }
                votePostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0341 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0261 A[LOOP:0: B:91:0x025b->B:93:0x0261, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstVotePost(VotePostArgument votePostArgument, Continuation<? super Unit> continuation) {
        C219631 c219631;
        VotePostArgument votePostArgument2;
        VotePostViewModel votePostViewModel;
        BaseResponse baseResponse;
        Continuation continuation2;
        Object obj;
        List<PostInfo> list;
        boolean z;
        int i;
        List<PostInfo> list2;
        VotePostViewModel votePostViewModel2;
        BaseResponse baseResponse2;
        FindPartnerResourceCode postTabVO;
        String extra;
        FindPartnerResourceCode postTabVO2;
        String pageCursor;
        FindPartnerResourceCode postTabVO3;
        FindPartnerResourceCode postTabVO4;
        List<PostInfo> posts;
        List listFilterNotNull;
        MainCoroutineDispatcher main;
        C2196411 c2196411;
        BaseResponse baseResponse3;
        TopicResourceCode topicResourceCode;
        FindPartnerResourceCode postTabVO5;
        List<PostInfo> posts2;
        TopicResourceCode topicResourceCode2;
        TopicResourceCode topicResourceCode3;
        TopicResourceCode topicResourceCode4;
        TopicResourceCode topicResourceCode5;
        FindPartnerResourceCode postTabVO6;
        String extra2;
        FindPartnerResourceCode postTabVO7;
        String pageCursor2;
        FindPartnerResourceCode postTabVO8;
        Boolean hasMore;
        FindPartnerResourceCode postTabVO9;
        List<PostInfo> posts3;
        List listFilterNotNull2;
        if (continuation instanceof C219631) {
            c219631 = (C219631) continuation;
            int i2 = c219631.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c219631.label = i2 - Integer.MIN_VALUE;
            } else {
                c219631 = new C219631(continuation);
            }
        }
        C219631 c2196312 = c219631;
        Object responseByPostByType$default = c2196312.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2196312.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(responseByPostByType$default);
            this.votePageNum = 1;
            this.votePageCursor = null;
            this.votePageExtra = "";
            VotePostType votePostType = VotePostType.VOTE;
            c2196312.L$0 = this;
            c2196312.L$1 = votePostArgument;
            c2196312.label = 1;
            responseByPostByType$default = getResponseByPostByType$default(this, votePostArgument, votePostType, null, c2196312, 4, null);
            if (responseByPostByType$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostArgument2 = votePostArgument;
            votePostViewModel = this;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) c2196312.L$2;
                    baseResponse = (BaseResponse) c2196312.L$1;
                    votePostViewModel = (VotePostViewModel) c2196312.L$0;
                    ResultKt.throwOnFailure(responseByPostByType$default);
                    votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
                    votePostViewModel.checkLoadState(list, VotePostType.VOTE);
                    return Unit.INSTANCE;
                }
                List<PostInfo> list3 = (List) c2196312.L$2;
                BaseResponse baseResponse4 = (BaseResponse) c2196312.L$1;
                VotePostViewModel votePostViewModel3 = (VotePostViewModel) c2196312.L$0;
                ResultKt.throwOnFailure(responseByPostByType$default);
                votePostViewModel2 = votePostViewModel3;
                continuation2 = null;
                i = 10;
                obj = coroutine_suspended;
                baseResponse2 = baseResponse4;
                list2 = list3;
                z = true;
                baseResponse3 = (BaseResponse) responseByPostByType$default;
                if (baseResponse3 != null && baseResponse3.getIsSuccessful() == z && (topicResourceCode = (TopicResourceCode) baseResponse3.getData()) != null && (postTabVO5 = topicResourceCode.getPostTabVO()) != null && (posts2 = postTabVO5.getPosts()) != null && (posts2.isEmpty() ^ z) == z) {
                    list2.add(votePostViewModel2.makeDiscussTag());
                    topicResourceCode2 = (TopicResourceCode) baseResponse3.getData();
                    if (topicResourceCode2 != null && (postTabVO9 = topicResourceCode2.getPostTabVO()) != null && (posts3 = postTabVO9.getPosts()) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(posts3)) != null) {
                        List<PostInfo> list4 = listFilterNotNull2;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, i));
                        for (PostInfo postInfo : list4) {
                            arrayList.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "DISCUSS", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
                        }
                        Boxing.boxBoolean(list2.addAll(arrayList));
                    }
                    topicResourceCode3 = (TopicResourceCode) baseResponse3.getData();
                    if (topicResourceCode3 != null && (postTabVO8 = topicResourceCode3.getPostTabVO()) != null && (hasMore = postTabVO8.getHasMore()) != null) {
                        votePostViewModel2.discussHasMore = hasMore.booleanValue();
                    }
                    topicResourceCode4 = (TopicResourceCode) baseResponse3.getData();
                    if (topicResourceCode4 != null && (postTabVO7 = topicResourceCode4.getPostTabVO()) != null && (pageCursor2 = postTabVO7.getPageCursor()) != null) {
                        votePostViewModel2.discussPageCursor = pageCursor2;
                    }
                    topicResourceCode5 = (TopicResourceCode) baseResponse3.getData();
                    if (topicResourceCode5 != null && (postTabVO6 = topicResourceCode5.getPostTabVO()) != null && (extra2 = postTabVO6.getExtra()) != null) {
                        votePostViewModel2.discussPageExtra = extra2;
                    }
                }
                list = list2;
                baseResponse = baseResponse2;
                votePostViewModel = votePostViewModel2;
                main = Dispatchers.getMain();
                c2196411 = votePostViewModel.new C2196411(list, continuation2);
                c2196312.L$0 = votePostViewModel;
                c2196312.L$1 = baseResponse;
                c2196312.L$2 = list;
                c2196312.label = 3;
                if (BuildersKt.withContext(main, c2196411, c2196312) == obj) {
                    return obj;
                }
                votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
                votePostViewModel.checkLoadState(list, VotePostType.VOTE);
                return Unit.INSTANCE;
            }
            votePostArgument2 = (VotePostArgument) c2196312.L$1;
            VotePostViewModel votePostViewModel4 = (VotePostViewModel) c2196312.L$0;
            ResultKt.throwOnFailure(responseByPostByType$default);
            votePostViewModel = votePostViewModel4;
        }
        baseResponse = (BaseResponse) responseByPostByType$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        TopicResourceCode topicResourceCode6 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode6 != null && (postTabVO4 = topicResourceCode6.getPostTabVO()) != null && (posts = postTabVO4.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list5 = listFilterNotNull;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            for (PostInfo postInfo2 : list5) {
                arrayList3.add(postInfo2.copy(((-1) & 1) != 0 ? postInfo2.id : null, ((-1) & 2) != 0 ? postInfo2.user : null, ((-1) & 4) != 0 ? postInfo2.status : null, ((-1) & 8) != 0 ? postInfo2.teamStatus : null, ((-1) & 16) != 0 ? postInfo2.title : null, ((-1) & 32) != 0 ? postInfo2.content : null, ((-1) & 64) != 0 ? postInfo2.isGreet : null, ((-1) & 128) != 0 ? postInfo2.isOneself : null, ((-1) & 256) != 0 ? postInfo2.images : null, ((-1) & 512) != 0 ? postInfo2.resizeImages : null, ((-1) & 1024) != 0 ? postInfo2.praiseCount : null, ((-1) & 2048) != 0 ? postInfo2.commentCount : null, ((-1) & 4096) != 0 ? postInfo2.isPraise : null, ((-1) & 8192) != 0 ? postInfo2.isTop : null, ((-1) & 16384) != 0 ? postInfo2.isRealTop : null, ((-1) & 32768) != 0 ? postInfo2.auditTime : null, ((-1) & 65536) != 0 ? postInfo2.comments : null, ((-1) & 131072) != 0 ? postInfo2.isDelete : null, ((-1) & 262144) != 0 ? postInfo2.isAI : null, ((-1) & 524288) != 0 ? postInfo2.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo2.category : null, ((-1) & 2097152) != 0 ? postInfo2.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo2.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo2.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo2.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo2.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo2.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo2.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo2.preload : null, ((-1) & 536870912) != 0 ? postInfo2.vote : null, ((-1) & 1073741824) != 0 ? postInfo2.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo2.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo2.paidContent : null, (32767 & 2) != 0 ? postInfo2.themeInfo : null, (32767 & 4) != 0 ? postInfo2.mediaList : null, (32767 & 8) != 0 ? postInfo2.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo2.postVote : null, (32767 & 32) != 0 ? postInfo2.votePostType : "VOTE", (32767 & 64) != 0 ? postInfo2.discussLabel : false, (32767 & 128) != 0 ? postInfo2.disableHuhu : false, (32767 & 256) != 0 ? postInfo2.isRetract : false, (32767 & 512) != 0 ? postInfo2.preloadTag : false, (32767 & 1024) != 0 ? postInfo2.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo2.bannerList : null, (32767 & 4096) != 0 ? postInfo2.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo2.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo2.mentionList : null));
            }
            arrayList2.addAll(arrayList3);
            StringBuilder sb = new StringBuilder();
            sb.append(votePostArgument2.getTopicId());
            sb.append('_');
            VotePostArgument.ActParam actParas = votePostArgument2.getActParas();
            sb.append(actParas != null ? Boxing.boxInt(actParas.getStageIdx()) : null);
            PostDetailCacheHelper.INSTANCE.put(sb.toString(), baseResponse.getData());
        }
        TopicResourceCode topicResourceCode7 = (TopicResourceCode) baseResponse.getData();
        votePostViewModel.voteHasMore = (topicResourceCode7 == null || (postTabVO3 = topicResourceCode7.getPostTabVO()) == null) ? false : Intrinsics.areEqual(postTabVO3.getHasMore(), Boxing.boxBoolean(true));
        TopicResourceCode topicResourceCode8 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode8 != null && (postTabVO2 = topicResourceCode8.getPostTabVO()) != null && (pageCursor = postTabVO2.getPageCursor()) != null) {
            votePostViewModel.votePageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode9 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode9 != null && (postTabVO = topicResourceCode9.getPostTabVO()) != null && (extra = postTabVO.getExtra()) != null) {
            votePostViewModel.votePageExtra = extra;
        }
        if (votePostViewModel.voteHasMore) {
            continuation2 = null;
            obj = coroutine_suspended;
            list = arrayList2;
            main = Dispatchers.getMain();
            c2196411 = votePostViewModel.new C2196411(list, continuation2);
            c2196312.L$0 = votePostViewModel;
            c2196312.L$1 = baseResponse;
            c2196312.L$2 = list;
            c2196312.label = 3;
            if (BuildersKt.withContext(main, c2196411, c2196312) == obj) {
            }
            votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
            votePostViewModel.checkLoadState(list, VotePostType.VOTE);
            return Unit.INSTANCE;
        }
        votePostViewModel.discussPageNum = 1;
        votePostViewModel.discussPageCursor = null;
        votePostViewModel.discussPageExtra = "";
        VotePostType votePostType2 = VotePostType.DISCUSS;
        c2196312.L$0 = votePostViewModel;
        c2196312.L$1 = baseResponse;
        c2196312.L$2 = arrayList2;
        c2196312.label = 2;
        VotePostArgument votePostArgument3 = votePostArgument2;
        z = true;
        continuation2 = null;
        i = 10;
        obj = coroutine_suspended;
        Object responseByPostByType$default2 = getResponseByPostByType$default(votePostViewModel, votePostArgument3, votePostType2, null, c2196312, 4, null);
        if (responseByPostByType$default2 == obj) {
            return obj;
        }
        list2 = arrayList2;
        responseByPostByType$default = responseByPostByType$default2;
        votePostViewModel2 = votePostViewModel;
        baseResponse2 = baseResponse;
        baseResponse3 = (BaseResponse) responseByPostByType$default;
        if (baseResponse3 != null) {
            list2.add(votePostViewModel2.makeDiscussTag());
            topicResourceCode2 = (TopicResourceCode) baseResponse3.getData();
            if (topicResourceCode2 != null) {
                List<PostInfo> list42 = listFilterNotNull2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list42, i));
                while (r1.hasNext()) {
                }
                Boxing.boxBoolean(list2.addAll(arrayList4));
            }
            topicResourceCode3 = (TopicResourceCode) baseResponse3.getData();
            if (topicResourceCode3 != null) {
                votePostViewModel2.discussHasMore = hasMore.booleanValue();
            }
            topicResourceCode4 = (TopicResourceCode) baseResponse3.getData();
            if (topicResourceCode4 != null) {
                votePostViewModel2.discussPageCursor = pageCursor2;
            }
            topicResourceCode5 = (TopicResourceCode) baseResponse3.getData();
            if (topicResourceCode5 != null) {
                votePostViewModel2.discussPageExtra = extra2;
            }
        }
        list = list2;
        baseResponse = baseResponse2;
        votePostViewModel = votePostViewModel2;
        main = Dispatchers.getMain();
        c2196411 = votePostViewModel.new C2196411(list, continuation2);
        c2196312.L$0 = votePostViewModel;
        c2196312.L$1 = baseResponse;
        c2196312.L$2 = list;
        c2196312.label = 3;
        if (BuildersKt.withContext(main, c2196411, c2196312) == obj) {
        }
        votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
        votePostViewModel.checkLoadState(list, VotePostType.VOTE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVotePost$11 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstVotePost$11", m86453f = "VotePostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C2196411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2196411(List<PostInfo> list, Continuation<? super C2196411> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostViewModel.this.new C2196411(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C2196411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostAdapter votePostAdapter = VotePostViewModel.this.adapter;
                if (votePostAdapter != null) {
                    votePostAdapter.setStateViewEnable(true);
                }
                VotePostAdapter votePostAdapter2 = VotePostViewModel.this.adapter;
                if (votePostAdapter2 == null) {
                    return null;
                }
                votePostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstDiscussPost(VotePostArgument votePostArgument, Continuation<? super Unit> continuation) {
        C219561 c219561;
        VotePostViewModel votePostViewModel;
        BaseResponse baseResponse;
        List<PostInfo> arrayList;
        FindPartnerResourceCode postTabVO;
        String extra;
        FindPartnerResourceCode postTabVO2;
        String pageCursor;
        FindPartnerResourceCode postTabVO3;
        List<PostInfo> posts;
        List listFilterNotNull;
        if (continuation instanceof C219561) {
            c219561 = (C219561) continuation;
            int i = c219561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219561.label = i - Integer.MIN_VALUE;
            } else {
                c219561 = new C219561(continuation);
            }
        }
        C219561 c2195612 = c219561;
        Object responseByPostByType$default = c2195612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2195612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(responseByPostByType$default);
            this.discussPageNum = 1;
            this.discussPageCursor = null;
            this.discussPageExtra = "";
            VotePostType votePostType = VotePostType.DISCUSS;
            c2195612.L$0 = this;
            c2195612.label = 1;
            responseByPostByType$default = getResponseByPostByType$default(this, votePostArgument, votePostType, null, c2195612, 4, null);
            if (responseByPostByType$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList = (List) c2195612.L$2;
                baseResponse = (BaseResponse) c2195612.L$1;
                votePostViewModel = (VotePostViewModel) c2195612.L$0;
                ResultKt.throwOnFailure(responseByPostByType$default);
                votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
                votePostViewModel.checkLoadState(arrayList, VotePostType.DISCUSS);
                return Unit.INSTANCE;
            }
            VotePostViewModel votePostViewModel2 = (VotePostViewModel) c2195612.L$0;
            ResultKt.throwOnFailure(responseByPostByType$default);
            votePostViewModel = votePostViewModel2;
        }
        baseResponse = (BaseResponse) responseByPostByType$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        arrayList = new ArrayList<>();
        TopicResourceCode topicResourceCode = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode != null && (postTabVO3 = topicResourceCode.getPostTabVO()) != null && (posts = postTabVO3.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list = listFilterNotNull;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PostInfo postInfo : list) {
                arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "DISCUSS", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
            }
            Boxing.boxBoolean(arrayList.addAll(arrayList2));
        }
        TopicResourceCode topicResourceCode2 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode2 != null && (postTabVO2 = topicResourceCode2.getPostTabVO()) != null && (pageCursor = postTabVO2.getPageCursor()) != null) {
            votePostViewModel.discussPageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode3 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode3 != null && (postTabVO = topicResourceCode3.getPostTabVO()) != null && (extra = postTabVO.getExtra()) != null) {
            votePostViewModel.discussPageExtra = extra;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C219576 c219576 = votePostViewModel.new C219576(arrayList, null);
        c2195612.L$0 = votePostViewModel;
        c2195612.L$1 = baseResponse;
        c2195612.L$2 = arrayList;
        c2195612.label = 2;
        if (BuildersKt.withContext(main, c219576, c2195612) == coroutine_suspended) {
            return coroutine_suspended;
        }
        votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
        votePostViewModel.checkLoadState(arrayList, VotePostType.DISCUSS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstDiscussPost$6 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstDiscussPost$6", m86453f = "VotePostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219576 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219576(List<PostInfo> list, Continuation<? super C219576> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostViewModel.this.new C219576(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219576) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostAdapter votePostAdapter = VotePostViewModel.this.adapter;
                if (votePostAdapter != null) {
                    votePostAdapter.setStateViewEnable(true);
                }
                VotePostAdapter votePostAdapter2 = VotePostViewModel.this.adapter;
                if (votePostAdapter2 == null) {
                    return null;
                }
                votePostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstSearchPost(VotePostArgument votePostArgument, String str, Continuation<? super Unit> continuation) {
        C219591 c219591;
        VotePostViewModel votePostViewModel;
        VotePostViewModel votePostViewModel2;
        List<PostInfo> list;
        BaseResponse baseResponse;
        FindPartnerResourceCode postTabVO;
        Boolean hasMore;
        FindPartnerResourceCode postTabVO2;
        String extra;
        FindPartnerResourceCode postTabVO3;
        String pageCursor;
        FindPartnerResourceCode postTabVO4;
        List<PostInfo> posts;
        List listFilterNotNull;
        if (continuation instanceof C219591) {
            c219591 = (C219591) continuation;
            int i = c219591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219591.label = i - Integer.MIN_VALUE;
            } else {
                c219591 = new C219591(continuation);
            }
        }
        Object responseByPostByType = c219591.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(responseByPostByType);
            this.searchPageNum = 1;
            this.searchPageCursor = null;
            this.searchPageExtra = "";
            VotePostType votePostType = VotePostType.SEARCH;
            c219591.L$0 = this;
            c219591.label = 1;
            responseByPostByType = getResponseByPostByType(votePostArgument, votePostType, str, c219591);
            if (responseByPostByType == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c219591.L$2;
                baseResponse = (BaseResponse) c219591.L$1;
                votePostViewModel2 = (VotePostViewModel) c219591.L$0;
                ResultKt.throwOnFailure(responseByPostByType);
                votePostViewModel2.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
                votePostViewModel2.checkLoadState(list, VotePostType.SEARCH);
                return Unit.INSTANCE;
            }
            votePostViewModel = (VotePostViewModel) c219591.L$0;
            ResultKt.throwOnFailure(responseByPostByType);
        }
        BaseResponse baseResponse2 = (BaseResponse) responseByPostByType;
        if (baseResponse2 == null || !baseResponse2.getIsSuccessful()) {
            votePostViewModel.postInfo.postValue(new BaseResponse<>(baseResponse2 != null ? baseResponse2.getCode() : null, baseResponse2 != null ? baseResponse2.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        TopicResourceCode topicResourceCode = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode != null && (postTabVO4 = topicResourceCode.getPostTabVO()) != null && (posts = postTabVO4.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list2 = listFilterNotNull;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (PostInfo postInfo : list2) {
                arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "SEARCH", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
            }
            Boxing.boxBoolean(arrayList.addAll(arrayList2));
        }
        TopicResourceCode topicResourceCode2 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode2 != null && (postTabVO3 = topicResourceCode2.getPostTabVO()) != null && (pageCursor = postTabVO3.getPageCursor()) != null) {
            votePostViewModel.searchPageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode3 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode3 != null && (postTabVO2 = topicResourceCode3.getPostTabVO()) != null && (extra = postTabVO2.getExtra()) != null) {
            votePostViewModel.searchPageExtra = extra;
        }
        TopicResourceCode topicResourceCode4 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode4 != null && (postTabVO = topicResourceCode4.getPostTabVO()) != null && (hasMore = postTabVO.getHasMore()) != null) {
            votePostViewModel.searchHasMore = hasMore.booleanValue();
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C219607 c219607 = votePostViewModel.new C219607(arrayList, null);
        c219591.L$0 = votePostViewModel;
        c219591.L$1 = baseResponse2;
        c219591.L$2 = arrayList;
        c219591.label = 2;
        if (BuildersKt.withContext(main, c219607, c219591) == coroutine_suspended) {
            return coroutine_suspended;
        }
        votePostViewModel2 = votePostViewModel;
        list = arrayList;
        baseResponse = baseResponse2;
        votePostViewModel2.postInfo.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
        votePostViewModel2.checkLoadState(list, VotePostType.SEARCH);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstSearchPost$7 */
    /* JADX INFO: compiled from: VotePostViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VotePostViewModel$loadFirstSearchPost$7", m86453f = "VotePostViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219607 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219607(List<PostInfo> list, Continuation<? super C219607> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VotePostViewModel.this.new C219607(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219607) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VotePostAdapter votePostAdapter = VotePostViewModel.this.adapter;
                if (votePostAdapter != null) {
                    votePostAdapter.setStateViewEnable(true);
                }
                VotePostAdapter votePostAdapter2 = VotePostViewModel.this.adapter;
                if (votePostAdapter2 == null) {
                    return null;
                }
                votePostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void checkLoadState(List<PostInfo> postList, VotePostType postType) {
        if (postType == VotePostType.SEARCH) {
            List<PostInfo> list = postList;
            if (list == null || list.isEmpty()) {
                this.loadState.postValue(LoadState.None.INSTANCE);
                return;
            } else if (!this.searchHasMore) {
                this.loadState.postValue(new LoadState.NotLoading(true));
                return;
            } else {
                this.loadState.postValue(new LoadState.NotLoading(false));
                this.searchPageNum++;
                return;
            }
        }
        List<PostInfo> list2 = postList;
        if ((list2 == null || list2.isEmpty()) && !this.voteHasMore && !this.discussHasMore) {
            this.loadState.postValue(LoadState.None.INSTANCE);
            return;
        }
        if (!this.voteHasMore && !this.discussHasMore) {
            this.loadState.postValue(new LoadState.NotLoading(true));
            return;
        }
        this.loadState.postValue(new LoadState.NotLoading(false));
        if (this.voteHasMore) {
            this.votePageNum++;
        } else if (this.discussHasMore) {
            this.discussPageNum++;
        }
    }

    public static /* synthetic */ Object loadMorePost$default(VotePostViewModel votePostViewModel, VotePostArgument votePostArgument, VotePostType votePostType, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return votePostViewModel.loadMorePost(votePostArgument, votePostType, str, continuation);
    }

    @Nullable
    public final Object loadMorePost(@Nullable VotePostArgument votePostArgument, @NotNull VotePostType votePostType, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        if (votePostArgument == null) {
            return Unit.INSTANCE;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[votePostType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Object objLoadMoreDiscussPost = loadMoreDiscussPost(votePostArgument, continuation);
                return objLoadMoreDiscussPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadMoreDiscussPost : Unit.INSTANCE;
            }
            if (i == 3) {
                Object objLoadMoreSearchPost = loadMoreSearchPost(votePostArgument, str, continuation);
                return objLoadMoreSearchPost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadMoreSearchPost : Unit.INSTANCE;
            }
        } else {
            if (this.voteHasMore) {
                Object objLoadMoreVotePost = loadMoreVotePost(votePostArgument, continuation);
                return objLoadMoreVotePost == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadMoreVotePost : Unit.INSTANCE;
            }
            if (this.discussHasMore) {
                Object objLoadMoreDiscussPost2 = loadMoreDiscussPost(votePostArgument, continuation);
                return objLoadMoreDiscussPost2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadMoreDiscussPost2 : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0207 A[LOOP:0: B:87:0x0201->B:89:0x0207, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMoreVotePost(VotePostArgument votePostArgument, Continuation<? super Unit> continuation) {
        C219671 c219671;
        VotePostViewModel votePostViewModel;
        List<PostInfo> list;
        VotePostArgument votePostArgument2;
        boolean z;
        int i;
        Object responseByPostByType$default;
        FindPartnerResourceCode postTabVO;
        String extra;
        FindPartnerResourceCode postTabVO2;
        String pageCursor;
        FindPartnerResourceCode postTabVO3;
        List<PostInfo> posts;
        List listFilterNotNull;
        FindPartnerResourceCode postTabVO4;
        VotePostAdapter votePostAdapter;
        BaseResponse baseResponse;
        TopicResourceCode topicResourceCode;
        FindPartnerResourceCode postTabVO5;
        List<PostInfo> posts2;
        TopicResourceCode topicResourceCode2;
        TopicResourceCode topicResourceCode3;
        TopicResourceCode topicResourceCode4;
        TopicResourceCode topicResourceCode5;
        FindPartnerResourceCode postTabVO6;
        String extra2;
        FindPartnerResourceCode postTabVO7;
        String pageCursor2;
        FindPartnerResourceCode postTabVO8;
        Boolean hasMore;
        FindPartnerResourceCode postTabVO9;
        List<PostInfo> posts3;
        List listFilterNotNull2;
        if (continuation instanceof C219671) {
            c219671 = (C219671) continuation;
            int i2 = c219671.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c219671.label = i2 - Integer.MIN_VALUE;
            } else {
                c219671 = new C219671(continuation);
            }
        }
        C219671 c2196712 = c219671;
        Object responseByPostByType$default2 = c2196712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2196712.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(responseByPostByType$default2);
            ArrayList arrayList = new ArrayList();
            VotePostType votePostType = VotePostType.VOTE;
            c2196712.L$0 = this;
            c2196712.L$1 = votePostArgument;
            c2196712.L$2 = arrayList;
            c2196712.label = 1;
            responseByPostByType$default2 = getResponseByPostByType$default(this, votePostArgument, votePostType, null, c2196712, 4, null);
            if (responseByPostByType$default2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
            list = arrayList;
            votePostArgument2 = votePostArgument;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c2196712.L$1;
                votePostViewModel = (VotePostViewModel) c2196712.L$0;
                ResultKt.throwOnFailure(responseByPostByType$default2);
                responseByPostByType$default = responseByPostByType$default2;
                z = true;
                i = 10;
                baseResponse = (BaseResponse) responseByPostByType$default;
                if (baseResponse != null && baseResponse.getIsSuccessful() == z && (topicResourceCode = (TopicResourceCode) baseResponse.getData()) != null && (postTabVO5 = topicResourceCode.getPostTabVO()) != null && (posts2 = postTabVO5.getPosts()) != null && (posts2.isEmpty() ^ z) == z) {
                    list.add(votePostViewModel.makeDiscussTag());
                    topicResourceCode2 = (TopicResourceCode) baseResponse.getData();
                    if (topicResourceCode2 != null && (postTabVO9 = topicResourceCode2.getPostTabVO()) != null && (posts3 = postTabVO9.getPosts()) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(posts3)) != null) {
                        List<PostInfo> list2 = listFilterNotNull2;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i));
                        for (PostInfo postInfo : list2) {
                            arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "DISCUSS", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
                        }
                        Boxing.boxBoolean(list.addAll(arrayList2));
                    }
                    topicResourceCode3 = (TopicResourceCode) baseResponse.getData();
                    if (topicResourceCode3 != null && (postTabVO8 = topicResourceCode3.getPostTabVO()) != null && (hasMore = postTabVO8.getHasMore()) != null) {
                        votePostViewModel.discussHasMore = hasMore.booleanValue();
                    }
                    topicResourceCode4 = (TopicResourceCode) baseResponse.getData();
                    if (topicResourceCode4 != null && (postTabVO7 = topicResourceCode4.getPostTabVO()) != null && (pageCursor2 = postTabVO7.getPageCursor()) != null) {
                        votePostViewModel.discussPageCursor = pageCursor2;
                    }
                    topicResourceCode5 = (TopicResourceCode) baseResponse.getData();
                    if (topicResourceCode5 != null && (postTabVO6 = topicResourceCode5.getPostTabVO()) != null && (extra2 = postTabVO6.getExtra()) != null) {
                        votePostViewModel.discussPageExtra = extra2;
                    }
                }
                votePostAdapter = votePostViewModel.adapter;
                if (votePostAdapter != null) {
                    votePostAdapter.addAll(list);
                }
                votePostViewModel.checkLoadState(list, VotePostType.VOTE);
                return Unit.INSTANCE;
            }
            list = (List) c2196712.L$2;
            VotePostArgument votePostArgument3 = (VotePostArgument) c2196712.L$1;
            VotePostViewModel votePostViewModel2 = (VotePostViewModel) c2196712.L$0;
            ResultKt.throwOnFailure(responseByPostByType$default2);
            votePostArgument2 = votePostArgument3;
            votePostViewModel = votePostViewModel2;
        }
        BaseResponse baseResponse2 = (BaseResponse) responseByPostByType$default2;
        if (baseResponse2 == null || !baseResponse2.getIsSuccessful()) {
            votePostViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse2 != null ? baseResponse2.getMessage() : null)));
            return Unit.INSTANCE;
        }
        TopicResourceCode topicResourceCode6 = (TopicResourceCode) baseResponse2.getData();
        votePostViewModel.voteHasMore = (topicResourceCode6 == null || (postTabVO4 = topicResourceCode6.getPostTabVO()) == null) ? false : Intrinsics.areEqual(postTabVO4.getHasMore(), Boxing.boxBoolean(true));
        TopicResourceCode topicResourceCode7 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode7 != null && (postTabVO3 = topicResourceCode7.getPostTabVO()) != null && (posts = postTabVO3.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list3 = listFilterNotNull;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (PostInfo postInfo2 : list3) {
                arrayList3.add(postInfo2.copy(((-1) & 1) != 0 ? postInfo2.id : null, ((-1) & 2) != 0 ? postInfo2.user : null, ((-1) & 4) != 0 ? postInfo2.status : null, ((-1) & 8) != 0 ? postInfo2.teamStatus : null, ((-1) & 16) != 0 ? postInfo2.title : null, ((-1) & 32) != 0 ? postInfo2.content : null, ((-1) & 64) != 0 ? postInfo2.isGreet : null, ((-1) & 128) != 0 ? postInfo2.isOneself : null, ((-1) & 256) != 0 ? postInfo2.images : null, ((-1) & 512) != 0 ? postInfo2.resizeImages : null, ((-1) & 1024) != 0 ? postInfo2.praiseCount : null, ((-1) & 2048) != 0 ? postInfo2.commentCount : null, ((-1) & 4096) != 0 ? postInfo2.isPraise : null, ((-1) & 8192) != 0 ? postInfo2.isTop : null, ((-1) & 16384) != 0 ? postInfo2.isRealTop : null, ((-1) & 32768) != 0 ? postInfo2.auditTime : null, ((-1) & 65536) != 0 ? postInfo2.comments : null, ((-1) & 131072) != 0 ? postInfo2.isDelete : null, ((-1) & 262144) != 0 ? postInfo2.isAI : null, ((-1) & 524288) != 0 ? postInfo2.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo2.category : null, ((-1) & 2097152) != 0 ? postInfo2.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo2.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo2.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo2.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo2.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo2.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo2.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo2.preload : null, ((-1) & 536870912) != 0 ? postInfo2.vote : null, ((-1) & 1073741824) != 0 ? postInfo2.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo2.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo2.paidContent : null, (32767 & 2) != 0 ? postInfo2.themeInfo : null, (32767 & 4) != 0 ? postInfo2.mediaList : null, (32767 & 8) != 0 ? postInfo2.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo2.postVote : null, (32767 & 32) != 0 ? postInfo2.votePostType : "VOTE", (32767 & 64) != 0 ? postInfo2.discussLabel : false, (32767 & 128) != 0 ? postInfo2.disableHuhu : false, (32767 & 256) != 0 ? postInfo2.isRetract : false, (32767 & 512) != 0 ? postInfo2.preloadTag : false, (32767 & 1024) != 0 ? postInfo2.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo2.bannerList : null, (32767 & 4096) != 0 ? postInfo2.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo2.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo2.mentionList : null));
            }
            Boxing.boxBoolean(list.addAll(arrayList3));
        }
        TopicResourceCode topicResourceCode8 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode8 != null && (postTabVO2 = topicResourceCode8.getPostTabVO()) != null && (pageCursor = postTabVO2.getPageCursor()) != null) {
            votePostViewModel.votePageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode9 = (TopicResourceCode) baseResponse2.getData();
        if (topicResourceCode9 != null && (postTabVO = topicResourceCode9.getPostTabVO()) != null && (extra = postTabVO.getExtra()) != null) {
            votePostViewModel.votePageExtra = extra;
        }
        if (!votePostViewModel.voteHasMore) {
            if (votePostViewModel.discussPageNum == 1) {
                votePostViewModel.discussPageExtra = "";
                votePostViewModel.discussPageCursor = null;
            }
            VotePostType votePostType2 = VotePostType.DISCUSS;
            c2196712.L$0 = votePostViewModel;
            c2196712.L$1 = list;
            c2196712.L$2 = null;
            c2196712.label = 2;
            z = true;
            i = 10;
            responseByPostByType$default = getResponseByPostByType$default(votePostViewModel, votePostArgument2, votePostType2, null, c2196712, 4, null);
            if (responseByPostByType$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseResponse = (BaseResponse) responseByPostByType$default;
            if (baseResponse != null) {
                list.add(votePostViewModel.makeDiscussTag());
                topicResourceCode2 = (TopicResourceCode) baseResponse.getData();
                if (topicResourceCode2 != null) {
                    List<PostInfo> list22 = listFilterNotNull2;
                    ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, i));
                    while (r0.hasNext()) {
                    }
                    Boxing.boxBoolean(list.addAll(arrayList22));
                }
                topicResourceCode3 = (TopicResourceCode) baseResponse.getData();
                if (topicResourceCode3 != null) {
                    votePostViewModel.discussHasMore = hasMore.booleanValue();
                }
                topicResourceCode4 = (TopicResourceCode) baseResponse.getData();
                if (topicResourceCode4 != null) {
                    votePostViewModel.discussPageCursor = pageCursor2;
                }
                topicResourceCode5 = (TopicResourceCode) baseResponse.getData();
                if (topicResourceCode5 != null) {
                    votePostViewModel.discussPageExtra = extra2;
                }
            }
        }
        votePostAdapter = votePostViewModel.adapter;
        if (votePostAdapter != null) {
        }
        votePostViewModel.checkLoadState(list, VotePostType.VOTE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMoreDiscussPost(VotePostArgument votePostArgument, Continuation<? super Unit> continuation) {
        C219651 c219651;
        VotePostViewModel votePostViewModel;
        List<PostInfo> list;
        FindPartnerResourceCode postTabVO;
        Boolean hasMore;
        FindPartnerResourceCode postTabVO2;
        String extra;
        FindPartnerResourceCode postTabVO3;
        String pageCursor;
        FindPartnerResourceCode postTabVO4;
        List<PostInfo> posts;
        List listFilterNotNull;
        if (continuation instanceof C219651) {
            c219651 = (C219651) continuation;
            int i = c219651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219651.label = i - Integer.MIN_VALUE;
            } else {
                c219651 = new C219651(continuation);
            }
        }
        C219651 c2196512 = c219651;
        Object responseByPostByType$default = c2196512.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2196512.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(responseByPostByType$default);
            ArrayList arrayList = new ArrayList();
            VotePostType votePostType = VotePostType.DISCUSS;
            c2196512.L$0 = this;
            c2196512.L$1 = arrayList;
            c2196512.label = 1;
            responseByPostByType$default = getResponseByPostByType$default(this, votePostArgument, votePostType, null, c2196512, 4, null);
            if (responseByPostByType$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
            list = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c2196512.L$1;
            votePostViewModel = (VotePostViewModel) c2196512.L$0;
            ResultKt.throwOnFailure(responseByPostByType$default);
        }
        BaseResponse baseResponse = (BaseResponse) responseByPostByType$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            votePostViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            return Unit.INSTANCE;
        }
        TopicResourceCode topicResourceCode = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode != null && (postTabVO4 = topicResourceCode.getPostTabVO()) != null && (posts = postTabVO4.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list2 = listFilterNotNull;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (PostInfo postInfo : list2) {
                arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "DISCUSS", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
            }
            Boxing.boxBoolean(list.addAll(arrayList2));
        }
        TopicResourceCode topicResourceCode2 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode2 != null && (postTabVO3 = topicResourceCode2.getPostTabVO()) != null && (pageCursor = postTabVO3.getPageCursor()) != null) {
            votePostViewModel.discussPageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode3 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode3 != null && (postTabVO2 = topicResourceCode3.getPostTabVO()) != null && (extra = postTabVO2.getExtra()) != null) {
            votePostViewModel.discussPageExtra = extra;
        }
        TopicResourceCode topicResourceCode4 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode4 != null && (postTabVO = topicResourceCode4.getPostTabVO()) != null && (hasMore = postTabVO.getHasMore()) != null) {
            votePostViewModel.discussHasMore = hasMore.booleanValue();
        }
        VotePostAdapter votePostAdapter = votePostViewModel.adapter;
        if (votePostAdapter != null) {
            votePostAdapter.addAll(list);
        }
        votePostViewModel.checkLoadState(list, VotePostType.DISCUSS);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMoreSearchPost(VotePostArgument votePostArgument, String str, Continuation<? super Unit> continuation) {
        C219661 c219661;
        List<PostInfo> list;
        VotePostViewModel votePostViewModel;
        FindPartnerResourceCode postTabVO;
        Boolean hasMore;
        FindPartnerResourceCode postTabVO2;
        String extra;
        FindPartnerResourceCode postTabVO3;
        String pageCursor;
        FindPartnerResourceCode postTabVO4;
        List<PostInfo> posts;
        List listFilterNotNull;
        if (continuation instanceof C219661) {
            c219661 = (C219661) continuation;
            int i = c219661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219661.label = i - Integer.MIN_VALUE;
            } else {
                c219661 = new C219661(continuation);
            }
        }
        Object obj = c219661.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219661.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            VotePostType votePostType = VotePostType.SEARCH;
            c219661.L$0 = this;
            c219661.L$1 = arrayList;
            c219661.label = 1;
            Object responseByPostByType = getResponseByPostByType(votePostArgument, votePostType, str, c219661);
            if (responseByPostByType == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = responseByPostByType;
            votePostViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c219661.L$1;
            votePostViewModel = (VotePostViewModel) c219661.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            votePostViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            return Unit.INSTANCE;
        }
        TopicResourceCode topicResourceCode = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode != null && (postTabVO4 = topicResourceCode.getPostTabVO()) != null && (posts = postTabVO4.getPosts()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(posts)) != null) {
            List<PostInfo> list2 = listFilterNotNull;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (PostInfo postInfo : list2) {
                arrayList2.add(postInfo.copy(((-1) & 1) != 0 ? postInfo.id : null, ((-1) & 2) != 0 ? postInfo.user : null, ((-1) & 4) != 0 ? postInfo.status : null, ((-1) & 8) != 0 ? postInfo.teamStatus : null, ((-1) & 16) != 0 ? postInfo.title : null, ((-1) & 32) != 0 ? postInfo.content : null, ((-1) & 64) != 0 ? postInfo.isGreet : null, ((-1) & 128) != 0 ? postInfo.isOneself : null, ((-1) & 256) != 0 ? postInfo.images : null, ((-1) & 512) != 0 ? postInfo.resizeImages : null, ((-1) & 1024) != 0 ? postInfo.praiseCount : null, ((-1) & 2048) != 0 ? postInfo.commentCount : null, ((-1) & 4096) != 0 ? postInfo.isPraise : null, ((-1) & 8192) != 0 ? postInfo.isTop : null, ((-1) & 16384) != 0 ? postInfo.isRealTop : null, ((-1) & 32768) != 0 ? postInfo.auditTime : null, ((-1) & 65536) != 0 ? postInfo.comments : null, ((-1) & 131072) != 0 ? postInfo.isDelete : null, ((-1) & 262144) != 0 ? postInfo.isAI : null, ((-1) & 524288) != 0 ? postInfo.aiCategory : null, ((-1) & 1048576) != 0 ? postInfo.category : null, ((-1) & 2097152) != 0 ? postInfo.aiCategoryName : null, ((-1) & 4194304) != 0 ? postInfo.isSystemPost : null, ((-1) & 8388608) != 0 ? postInfo.isVoicePost : null, ((-1) & 16777216) != 0 ? postInfo.sameCampusVisible : null, ((-1) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? postInfo.topicTags : null, ((-1) & TTAdConstant.KEY_CLICK_AREA) != 0 ? postInfo.linkTags : null, ((-1) & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0 ? postInfo.isCompatible : null, ((-1) & 268435456) != 0 ? postInfo.preload : null, ((-1) & 536870912) != 0 ? postInfo.vote : null, ((-1) & 1073741824) != 0 ? postInfo.pointLeaderboard : null, ((-1) & Integer.MIN_VALUE) != 0 ? postInfo.aiPhotoStyle : null, (32767 & 1) != 0 ? postInfo.paidContent : null, (32767 & 2) != 0 ? postInfo.themeInfo : null, (32767 & 4) != 0 ? postInfo.mediaList : null, (32767 & 8) != 0 ? postInfo.audioMediaInfo : null, (32767 & 16) != 0 ? postInfo.postVote : null, (32767 & 32) != 0 ? postInfo.votePostType : "SEARCH", (32767 & 64) != 0 ? postInfo.discussLabel : false, (32767 & 128) != 0 ? postInfo.disableHuhu : false, (32767 & 256) != 0 ? postInfo.isRetract : false, (32767 & 512) != 0 ? postInfo.preloadTag : false, (32767 & 1024) != 0 ? postInfo.recommendUserInfo : null, (32767 & 2048) != 0 ? postInfo.bannerList : null, (32767 & 4096) != 0 ? postInfo.isGroupBuyPost : false, (32767 & 8192) != 0 ? postInfo.groupBuyInfo : null, (32767 & 16384) != 0 ? postInfo.mentionList : null));
            }
            Boxing.boxBoolean(list.addAll(arrayList2));
        }
        TopicResourceCode topicResourceCode2 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode2 != null && (postTabVO3 = topicResourceCode2.getPostTabVO()) != null && (pageCursor = postTabVO3.getPageCursor()) != null) {
            votePostViewModel.searchPageCursor = pageCursor;
        }
        TopicResourceCode topicResourceCode3 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode3 != null && (postTabVO2 = topicResourceCode3.getPostTabVO()) != null && (extra = postTabVO2.getExtra()) != null) {
            votePostViewModel.searchPageExtra = extra;
        }
        TopicResourceCode topicResourceCode4 = (TopicResourceCode) baseResponse.getData();
        if (topicResourceCode4 != null && (postTabVO = topicResourceCode4.getPostTabVO()) != null && (hasMore = postTabVO.getHasMore()) != null) {
            votePostViewModel.searchHasMore = hasMore.booleanValue();
        }
        VotePostAdapter votePostAdapter = votePostViewModel.adapter;
        if (votePostAdapter != null) {
            votePostAdapter.addAll(list);
        }
        votePostViewModel.checkLoadState(list, VotePostType.SEARCH);
        return Unit.INSTANCE;
    }

    public final PostInfo makeDiscussTag() {
        PostInfo postInfoEmpty = PostInfo.INSTANCE.empty();
        postInfoEmpty.setDiscussLabel(true);
        return postInfoEmpty;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object voteForPost(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super Unit> continuation) {
        C219691 c219691;
        VotePostViewModel votePostViewModel;
        if (continuation instanceof C219691) {
            c219691 = (C219691) continuation;
            int i = c219691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219691.label = i - Integer.MIN_VALUE;
            } else {
                c219691 = new C219691(continuation);
            }
        }
        Object objVoteForPost = c219691.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219691.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objVoteForPost);
            if (str == null || StringsKt__StringsJVMKt.isBlank(str) || str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || str3 == null || StringsKt__StringsJVMKt.isBlank(str3)) {
                return Unit.INSTANCE;
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c219691.L$0 = this;
            c219691.L$1 = str;
            c219691.label = 1;
            objVoteForPost = communityRepository.voteForPost(str2, str3, c219691);
            if (objVoteForPost == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c219691.L$1;
            votePostViewModel = (VotePostViewModel) c219691.L$0;
            ResultKt.throwOnFailure(objVoteForPost);
        }
        BaseResponse baseResponse = (BaseResponse) objVoteForPost;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            return Unit.INSTANCE;
        }
        VoteResult voteResult = (VoteResult) baseResponse.getData();
        if (voteResult != null) {
            votePostViewModel.voteResult.postValue(new Pair<>(str, voteResult));
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object praisePost(long j, boolean z, @NotNull Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        return CommunityRepository.INSTANCE.praise(j, 1, z ? 1 : 2, UUIDGenerator.INSTANCE.newOne(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object purchaseTicket(int i, long j, @NotNull Continuation<? super Unit> continuation) {
        C219681 c219681;
        VotePostViewModel votePostViewModel;
        PurchaseTicketResult purchaseTicketResult;
        if (continuation instanceof C219681) {
            c219681 = (C219681) continuation;
            int i2 = c219681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c219681.label = i2 - Integer.MIN_VALUE;
            } else {
                c219681 = new C219681(continuation);
            }
        }
        C219681 c2196812 = c219681;
        Object objPurchaseTicket = c2196812.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2196812.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objPurchaseTicket);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String strNewOne = UUIDGenerator.INSTANCE.newOne();
            c2196812.L$0 = this;
            c2196812.label = 1;
            objPurchaseTicket = communityRepository.purchaseTicket(strNewOne, i, j, c2196812);
            if (objPurchaseTicket == coroutine_suspended) {
                return coroutine_suspended;
            }
            votePostViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            votePostViewModel = (VotePostViewModel) c2196812.L$0;
            ResultKt.throwOnFailure(objPurchaseTicket);
        }
        BaseResponse baseResponse = (BaseResponse) objPurchaseTicket;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || (purchaseTicketResult = (PurchaseTicketResult) baseResponse.getData()) == null || !Intrinsics.areEqual(purchaseTicketResult.getSuccess(), Boxing.boxBoolean(true))) {
            return Unit.INSTANCE;
        }
        PurchaseTicketResult purchaseTicketResult2 = (PurchaseTicketResult) baseResponse.getData();
        if (purchaseTicketResult2 != null) {
            votePostViewModel.exchangeResult.postValue(purchaseTicketResult2);
        }
        return Unit.INSTANCE;
    }
}
