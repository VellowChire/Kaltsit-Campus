package com.tmall.campus.community.topic.detail;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.PostDetailHandler;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.bean.VoteOptionBestResponse;
import com.tmall.campus.community.topic.bean.VoteRankResponse;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\bM\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJh\u0010\u0017\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\"\u00101\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.R\"\u00104\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b4\u00106\"\u0004\b7\u00108R'\u0010;\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u0001090$8\u0006¢\u0006\f\n\u0004\b;\u0010&\u001a\u0004\b<\u0010(R'\u0010>\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u0001090$8\u0006¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b?\u0010(R\"\u0010@\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010*\u001a\u0004\bA\u0010,\"\u0004\bB\u0010.R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020C0$8\u0006¢\u0006\f\n\u0004\bD\u0010&\u001a\u0004\bE\u0010(R\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020F0$8\u0006¢\u0006\f\n\u0004\bG\u0010&\u001a\u0004\bH\u0010(R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010&\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010LR\u0011\u0010\u0019\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u00106¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/TopicDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "", DXBindingXConstant.RESET, "()V", "nextPage", "", "topicId", "", "hasCache", "(Ljava/lang/String;)Z", "loadFirstTopicDetailCache", "(Ljava/lang/String;)V", "havanaId", "campusAreaId", "", "cityCode", "", "pageNum", "pageSize", "address", "isCheckCache", "actType", "getTopicDetailData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFirstPage", "loadTopicRankPage", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "getCurrentStage", "()Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "postId", "loadPostInfo", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "getUserVotePost", "Landroidx/lifecycle/MutableLiveData;", "curStageIndex", "Landroidx/lifecycle/MutableLiveData;", "getCurStageIndex", "()Landroidx/lifecycle/MutableLiveData;", UTDataCollectorNodeColumn.PAGE, "I", "getPage", "()I", "setPage", "(I)V", "curPageCursor", "Ljava/lang/String;", "topCount", "getTopCount", "setTopCount", "isRefreshing", "Z", "()Z", "setRefreshing", "(Z)V", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "topicDetailInfo", "getTopicDetailInfo", "Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "topicRankData", "getTopicRankData", "rankCurrentPage", "getRankCurrentPage", "setRankCurrentPage", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "rankLoadState", "getRankLoadState", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "getPostInfo", "loadFinish", "getLoadFinish", "setLoadFinish", "(Landroidx/lifecycle/MutableLiveData;)V", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTopicDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicDetailViewModel.kt\ncom/tmall/campus/community/topic/detail/TopicDetailViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1855#2,2:198\n1#3:200\n*S KotlinDebug\n*F\n+ 1 TopicDetailViewModel.kt\ncom/tmall/campus/community/topic/detail/TopicDetailViewModel\n*L\n106#1:198,2\n*E\n"})
public final class TopicDetailViewModel extends ViewModel {

    @Nullable
    public String curPageCursor;
    public boolean isRefreshing;
    public int rankCurrentPage;
    public int topCount;

    @NotNull
    public final MutableLiveData<Integer> curStageIndex = new MutableLiveData<>();
    public int page = 1;

    @NotNull
    public final MutableLiveData<BaseResponse<TopicResourceCode>> topicDetailInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<VoteRankResponse>> topicRankData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<LoadState> rankLoadState = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PostInfo> postInfo = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<Boolean> loadFinish = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailViewModel$getTopicDetailData$1 */
    /* JADX INFO: compiled from: TopicDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailViewModel", m86453f = "TopicDetailViewModel.kt", m86454i = {0, 0, 0, 0, 0}, m86455l = {104}, m86456m = "getTopicDetailData", m86457n = {"this", "topicId", "pageNum", "address", "isCheckCache"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    public static final class C219341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C219341(Continuation<? super C219341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopicDetailViewModel.this.getTopicDetailData(null, null, null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailViewModel$loadPostInfo$1 */
    /* JADX INFO: compiled from: TopicDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailViewModel", m86453f = "TopicDetailViewModel.kt", m86454i = {0}, m86455l = {170}, m86456m = "loadPostInfo", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C219361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C219361(Continuation<? super C219361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopicDetailViewModel.this.loadPostInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailViewModel$loadTopicRankPage$1 */
    /* JADX INFO: compiled from: TopicDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailViewModel", m86453f = "TopicDetailViewModel.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID}, m86456m = "loadTopicRankPage", m86457n = {"this", "isFirstPage"}, m86458s = {"L$0", "Z$0"})
    public static final class C219371 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C219371(Continuation<? super C219371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopicDetailViewModel.this.loadTopicRankPage(false, this);
        }
    }

    @NotNull
    public final MutableLiveData<Integer> getCurStageIndex() {
        return this.curStageIndex;
    }

    public final int getPage() {
        return this.page;
    }

    public final void reset() {
        this.page = 1;
    }

    public final void nextPage() {
        this.page++;
    }

    public final boolean isFirstPage() {
        return this.page == 1;
    }

    public final int getTopCount() {
        return this.topCount;
    }

    /* JADX INFO: renamed from: isRefreshing, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    public final void setRefreshing(boolean z) {
        this.isRefreshing = z;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<TopicResourceCode>> getTopicDetailInfo() {
        return this.topicDetailInfo;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<VoteRankResponse>> getTopicRankData() {
        return this.topicRankData;
    }

    public final int getRankCurrentPage() {
        return this.rankCurrentPage;
    }

    @NotNull
    public final MutableLiveData<LoadState> getRankLoadState() {
        return this.rankLoadState;
    }

    @NotNull
    public final MutableLiveData<PostInfo> getPostInfo() {
        return this.postInfo;
    }

    @NotNull
    public final MutableLiveData<Boolean> getLoadFinish() {
        return this.loadFinish;
    }

    public final boolean hasCache(@Nullable String topicId) {
        if (topicId == null || StringsKt__StringsJVMKt.isBlank(topicId)) {
            return false;
        }
        return PostDetailCacheHelper.INSTANCE.hasCacheForKey("topicdetail" + topicId);
    }

    public final void loadFirstTopicDetailCache(@NotNull String topicId) throws Throwable {
        TopicResourceCode topicResourceCode;
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        PostDetailCacheHelper postDetailCacheHelper = PostDetailCacheHelper.INSTANCE;
        if (postDetailCacheHelper.isDiskCacheOpen()) {
            String string = postDetailCacheHelper.getString("topicdetail" + topicId);
            if (string == null) {
                this.topicDetailInfo.postValue(null);
                return;
            }
            try {
                if (!(!StringsKt__StringsJVMKt.isBlank(string)) || (topicResourceCode = (TopicResourceCode) JSON.parseObject(string, TopicResourceCode.class)) == null) {
                    return;
                }
                this.topicDetailInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, AdvertCacheDBModel.COLUMN_CACHE_DATA, topicResourceCode, false, 8, null));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTopicDetailData(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull String str4, boolean z, @Nullable String str5, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C219341 c219341;
        String str6;
        String str7;
        Integer num3;
        String str8;
        boolean z2;
        TopicDetailViewModel topicDetailViewModel;
        int i;
        FindPartnerResourceCode postTabVO;
        String pageCursor;
        FindPartnerResourceCode postTabVO2;
        List<PostInfo> posts;
        FindPartnerResourceCode postTabVO3;
        List<PostInfo> posts2;
        PostInfo.Vote vote;
        if (continuation instanceof C219341) {
            c219341 = (C219341) continuation;
            int i2 = c219341.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c219341.label = i2 - Integer.MIN_VALUE;
            } else {
                c219341 = new C219341(continuation);
            }
        }
        C219341 c2193412 = c219341;
        Object topicDetail = c2193412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2193412.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(topicDetail);
            boolean zBooleanValue = ((Boolean) KVPreferences.INSTANCE.get(str4 + "validPv", Boxing.boxBoolean(true))).booleanValue();
            if (num != null && num.intValue() == 1) {
                this.curPageCursor = null;
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String str9 = this.curPageCursor;
            c2193412.L$0 = this;
            c2193412.L$1 = str2;
            c2193412.L$2 = num;
            c2193412.L$3 = str4;
            c2193412.Z$0 = z;
            c2193412.label = 1;
            str6 = "validPv";
            topicDetail = communityRepository.getTopicDetail((3328 & 1) != 0 ? null : str, str2, (3328 & 4) != 0 ? null : str3, (3328 & 8) != 0 ? null : l, (3328 & 16) != 0 ? null : num, (3328 & 32) != 0 ? null : num2, (3328 & 64) != 0 ? true : zBooleanValue, (3328 & 128) != 0 ? null : str9, (3328 & 256) != 0 ? "" : null, (3328 & 512) != 0 ? null : str5, (3328 & 1024) != 0 ? false : false, (3328 & 2048) != 0 ? null : null, c2193412);
            if (topicDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
            str7 = str2;
            num3 = num;
            str8 = str4;
            z2 = z;
            topicDetailViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = c2193412.Z$0;
            str8 = (String) c2193412.L$3;
            num3 = (Integer) c2193412.L$2;
            str7 = (String) c2193412.L$1;
            topicDetailViewModel = (TopicDetailViewModel) c2193412.L$0;
            ResultKt.throwOnFailure(topicDetail);
            str6 = "validPv";
        }
        BaseResponse<TopicResourceCode> baseResponse = (BaseResponse) topicDetail;
        if (baseResponse != null) {
            i = 1;
            if (baseResponse.getIsSuccessful()) {
                TopicResourceCode data = baseResponse.getData();
                if (data != null && (postTabVO3 = data.getPostTabVO()) != null && (posts2 = postTabVO3.getPosts()) != null) {
                    for (PostInfo postInfo : posts2) {
                        if (postInfo != null && (vote = postInfo.getVote()) != null) {
                            vote.prepareVoteOptions();
                        }
                    }
                }
                KVPreferences.INSTANCE.put(str8 + str6, Boxing.boxBoolean(false));
                TopicResourceCode data2 = baseResponse.getData();
                if (data2 != null && (postTabVO2 = data2.getPostTabVO()) != null && (posts = postTabVO2.getPosts()) != null) {
                    PostDetailHandler.INSTANCE.sendPostDetailMessage(posts);
                }
                TopicResourceCode data3 = baseResponse.getData();
                if (data3 != null && (postTabVO = data3.getPostTabVO()) != null && (pageCursor = postTabVO.getPageCursor()) != null) {
                    topicDetailViewModel.curPageCursor = pageCursor;
                }
                if (z2 && topicDetailViewModel.isFirstPage()) {
                    String jSONString = JSON.toJSONString(baseResponse.getData());
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    PostDetailCacheHelper.INSTANCE.put("topicdetail" + str7, jSONString);
                }
                topicDetailViewModel.topicDetailInfo.postValue(baseResponse);
            }
            return Unit.INSTANCE;
        }
        i = 1;
        if (num3 != null && num3.intValue() == i && topicDetailViewModel.hasCache(str7)) {
            topicDetailViewModel.loadFirstTopicDetailCache(str7);
        } else {
            topicDetailViewModel.topicDetailInfo.postValue(baseResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadTopicRankPage(boolean z, @NotNull Continuation<? super Unit> continuation) {
        C219371 c219371;
        TopicResourceCode.ActStage actStage;
        TopicDetailViewModel topicDetailViewModel;
        Long voteId;
        List<TopicResourceCode.ActStage> actStageList;
        VoteRankResponse data;
        Boolean hasMore;
        if (continuation instanceof C219371) {
            c219371 = (C219371) continuation;
            int i = c219371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219371.label = i - Integer.MIN_VALUE;
            } else {
                c219371 = new C219371(continuation);
            }
        }
        Object voteRankPage = c219371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c219371.label;
        boolean zBooleanValue = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(voteRankPage);
            BaseResponse<TopicResourceCode> value = this.topicDetailInfo.getValue();
            TopicResourceCode data2 = value != null ? value.getData() : null;
            if (data2 == null || (actStageList = data2.getActStageList()) == null) {
                actStage = null;
            } else {
                Integer value2 = this.curStageIndex.getValue();
                if (value2 == null) {
                    value2 = Boxing.boxInt(0);
                }
                actStage = (TopicResourceCode.ActStage) CollectionsKt___CollectionsKt.getOrNull(actStageList, value2.intValue());
            }
            String string = (actStage == null || (voteId = actStage.getVoteId()) == null) ? null : voteId.toString();
            if (string == null || StringsKt__StringsJVMKt.isBlank(string)) {
                return Unit.INSTANCE;
            }
            if (z) {
                this.rankCurrentPage = 0;
            } else {
                this.rankLoadState.postValue(LoadState.Loading.INSTANCE);
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            int i3 = this.rankCurrentPage + 1;
            c219371.L$0 = this;
            c219371.Z$0 = z;
            c219371.label = 1;
            voteRankPage = communityRepository.getVoteRankPage(string, i3, 20, c219371);
            if (voteRankPage == coroutine_suspended) {
                return coroutine_suspended;
            }
            topicDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c219371.Z$0;
            topicDetailViewModel = (TopicDetailViewModel) c219371.L$0;
            ResultKt.throwOnFailure(voteRankPage);
        }
        BaseResponse<VoteRankResponse> baseResponse = (BaseResponse) voteRankPage;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            int i4 = topicDetailViewModel.rankCurrentPage + 1;
            topicDetailViewModel.rankCurrentPage = i4;
            if (i4 < 5 && (data = baseResponse.getData()) != null && (hasMore = data.getHasMore()) != null) {
                zBooleanValue = hasMore.booleanValue();
            }
            topicDetailViewModel.rankLoadState.postValue(new LoadState.NotLoading(!zBooleanValue));
        } else if (!z) {
            topicDetailViewModel.rankLoadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
        }
        topicDetailViewModel.topicRankData.postValue(baseResponse);
        return Unit.INSTANCE;
    }

    @Nullable
    public final TopicResourceCode.ActStage getCurrentStage() {
        TopicResourceCode data;
        List<TopicResourceCode.ActStage> actStageList;
        BaseResponse<TopicResourceCode> value = this.topicDetailInfo.getValue();
        if (value == null || (data = value.getData()) == null || (actStageList = data.getActStageList()) == null) {
            return null;
        }
        Integer value2 = this.curStageIndex.getValue();
        if (value2 == null) {
            value2 = 0;
        }
        return (TopicResourceCode.ActStage) CollectionsKt___CollectionsKt.getOrNull(actStageList, value2.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadPostInfo(@Nullable Long l, @NotNull Continuation<? super Unit> continuation) {
        C219361 c219361;
        TopicDetailViewModel topicDetailViewModel;
        if (continuation instanceof C219361) {
            c219361 = (C219361) continuation;
            int i = c219361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c219361.label = i - Integer.MIN_VALUE;
            } else {
                c219361 = new C219361(continuation);
            }
        }
        C219361 c2193612 = c219361;
        Object postDetail = c2193612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2193612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(postDetail);
            if (l == null) {
                this.loadFinish.postValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            long jLongValue = l.longValue();
            c2193612.L$0 = this;
            c2193612.label = 1;
            postDetail = communityRepository.getPostDetail(jLongValue, 1, 10, true, c2193612);
            if (postDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
            topicDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            topicDetailViewModel = (TopicDetailViewModel) c2193612.L$0;
            ResultKt.throwOnFailure(postDetail);
        }
        BaseResponse baseResponse = (BaseResponse) postDetail;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            topicDetailViewModel.postInfo.postValue((PostInfo) baseResponse.getData());
        }
        topicDetailViewModel.loadFinish.postValue(Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.detail.TopicDetailViewModel$getUserVotePost$1 */
    /* JADX INFO: compiled from: TopicDetailViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.TopicDetailViewModel$getUserVotePost$1", m86453f = "TopicDetailViewModel.kt", m86454i = {}, m86455l = {188, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C219351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C219351(String str, Continuation<? super C219351> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TopicDetailViewModel.this.new C219351(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C219351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            TopicResourceCode.ActStage actStage;
            Object userVoteOptionBest;
            Integer stageIdx;
            String topicId;
            List<TopicResourceCode.ActStage> actStageList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseResponse<TopicResourceCode> value = TopicDetailViewModel.this.getTopicDetailInfo().getValue();
                TopicResourceCode data = value != null ? value.getData() : null;
                if (data == null || (actStageList = data.getActStageList()) == null) {
                    actStage = null;
                } else {
                    Integer value2 = TopicDetailViewModel.this.getCurStageIndex().getValue();
                    if (value2 == null) {
                        value2 = Boxing.boxInt(0);
                    }
                    actStage = (TopicResourceCode.ActStage) CollectionsKt___CollectionsKt.getOrNull(actStageList, value2.intValue());
                }
                Long voteId = actStage != null ? actStage.getVoteId() : null;
                Long longOrNull = (actStage == null || (topicId = actStage.getTopicId()) == null) ? null : StringsKt__StringNumberConversionsKt.toLongOrNull(topicId);
                Long lBoxLong = (actStage == null || (stageIdx = actStage.getStageIdx()) == null) ? null : Boxing.boxLong(stageIdx.intValue());
                if (voteId == null || longOrNull == null || lBoxLong == null) {
                    TopicDetailViewModel.this.getLoadFinish().postValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                String str = this.$userId;
                long jLongValue = voteId.longValue();
                long jLongValue2 = longOrNull.longValue();
                long jLongValue3 = lBoxLong.longValue();
                this.label = 1;
                userVoteOptionBest = communityRepository.getUserVoteOptionBest(str, jLongValue, jLongValue2, jLongValue3, this);
                if (userVoteOptionBest == coroutine_suspended) {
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
                userVoteOptionBest = obj;
            }
            BaseResponse baseResponse = (BaseResponse) userVoteOptionBest;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                TopicDetailViewModel topicDetailViewModel = TopicDetailViewModel.this;
                VoteOptionBestResponse voteOptionBestResponse = (VoteOptionBestResponse) baseResponse.getData();
                Long postId = voteOptionBestResponse != null ? voteOptionBestResponse.getPostId() : null;
                this.label = 2;
                if (topicDetailViewModel.loadPostInfo(postId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                TopicDetailViewModel.this.getLoadFinish().postValue(Boxing.boxBoolean(true));
            }
            return Unit.INSTANCE;
        }
    }

    public final void getUserVotePost(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C219351(userId, null), 3, null);
    }
}
