package com.tmall.campus.community.topic.hot;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.community.topic.bean.LocalHotTopicMapper;
import com.tmall.campus.community.topic.bean.PostCreateTopic;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotTopicViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\bC\u0010DJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\u0004J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\f\u0010\u000bJ \u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010\u001f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R)\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R)\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180(0'8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R%\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0(0'8\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,R(\u00103\u001a\b\u0012\u0004\u0012\u0002020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010*\u001a\u0004\b4\u0010,\"\u0004\b5\u00106R\"\u00107\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010=\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicViewModel;", "Landroidx/lifecycle/ViewModel;", "", "loadFirstHotTopicPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextHotTopicPage", "loadFirstTopicPage", "loadNextTopicPage", "", "topicName", "searchFirstPage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchNextPage", "havanaId", "createTopic", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageNum", "queryType", "pageSize", "", "showFail", "getTopic", "(ILjava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "list", "checkLoadState", "(Ljava/util/List;)V", "loadHotTopicCache", "()Ljava/util/List;", "searchTopic", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/topic/bean/LocalHotTopicMapper;", "mapper$delegate", "Lkotlin/Lazy;", "getMapper", "()Lcom/tmall/campus/community/topic/bean/LocalHotTopicMapper;", "mapper", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "hotTopicList", "Landroidx/lifecycle/MutableLiveData;", "getHotTopicList", "()Landroidx/lifecycle/MutableLiveData;", "searchTopicList", "getSearchTopicList", "Lcom/tmall/campus/community/topic/bean/PostCreateTopic;", "postCreateTopic", "getPostCreateTopic", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "curPage", "I", "getCurPage", "()I", "setCurPage", "(I)V", "showHotTopic", "Z", "getShowHotTopic", "()Z", "setShowHotTopic", "(Z)V", "<init>", "()V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHotTopicViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotTopicViewModel.kt\ncom/tmall/campus/community/topic/hot/HotTopicViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1549#2:150\n1620#2,3:151\n1549#2:154\n1620#2,3:155\n*S KotlinDebug\n*F\n+ 1 HotTopicViewModel.kt\ncom/tmall/campus/community/topic/hot/HotTopicViewModel\n*L\n52#1:150\n52#1:151,3\n119#1:154\n119#1:155,3\n*E\n"})
public final class HotTopicViewModel extends ViewModel {
    public int curPage;

    /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapper = LazyKt__LazyJVMKt.lazy(new Function0<LocalHotTopicMapper>() { // from class: com.tmall.campus.community.topic.hot.HotTopicViewModel$mapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LocalHotTopicMapper invoke() {
            return new LocalHotTopicMapper();
        }
    });

    @NotNull
    public final MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> hotTopicList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> searchTopicList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<PostCreateTopic>> postCreateTopic = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();
    public boolean showHotTopic = true;

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicViewModel$createTopic$1 */
    /* JADX INFO: compiled from: HotTopicViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicViewModel", m86453f = "HotTopicViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m86456m = "createTopic", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220111(Continuation<? super C220111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotTopicViewModel.this.createTopic(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicViewModel$getTopic$1 */
    /* JADX INFO: compiled from: HotTopicViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicViewModel", m86453f = "HotTopicViewModel.kt", m86454i = {0, 0, 0}, m86455l = {37}, m86456m = "getTopic", m86457n = {"this", "pageNum", "showFail"}, m86458s = {"L$0", "I$0", "Z$0"})
    public static final class C220121 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C220121(Continuation<? super C220121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotTopicViewModel.this.getTopic(0, null, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicViewModel$searchTopic$1 */
    /* JADX INFO: compiled from: HotTopicViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicViewModel", m86453f = "HotTopicViewModel.kt", m86454i = {0, 0}, m86455l = {110}, m86456m = "searchTopic", m86457n = {"this", "pageNum"}, m86458s = {"L$0", "I$0"})
    public static final class C220141 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220141(Continuation<? super C220141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotTopicViewModel.this.searchTopic(null, 0, 0, this);
        }
    }

    @NotNull
    public final LocalHotTopicMapper getMapper() {
        return (LocalHotTopicMapper) this.mapper.getValue();
    }

    @NotNull
    public final MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> getHotTopicList() {
        return this.hotTopicList;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<List<PostHotTopic.LocalHotTopic>>> getSearchTopicList() {
        return this.searchTopicList;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<PostCreateTopic>> getPostCreateTopic() {
        return this.postCreateTopic;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    public final int getCurPage() {
        return this.curPage;
    }

    public final boolean getShowHotTopic() {
        return this.showHotTopic;
    }

    public final void setShowHotTopic(boolean z) {
        this.showHotTopic = z;
    }

    public static /* synthetic */ Object getTopic$default(HotTopicViewModel hotTopicViewModel, int i, String str, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            z = true;
        }
        return hotTopicViewModel.getTopic(i, str, i4, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTopic(int i, String str, int i2, boolean z, Continuation<? super Unit> continuation) {
        C220121 c220121;
        int i3;
        boolean z2;
        Object topicMore$default;
        HotTopicViewModel hotTopicViewModel;
        ArrayList arrayList;
        List<HotTopic> list;
        List listFilterNotNull;
        if (continuation instanceof C220121) {
            c220121 = (C220121) continuation;
            int i4 = c220121.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c220121.label = i4 - Integer.MIN_VALUE;
            } else {
                c220121 = new C220121(continuation);
            }
        }
        C220121 c2201212 = c220121;
        Object obj = c2201212.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c2201212.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c2201212.L$0 = this;
            i3 = i;
            c2201212.I$0 = i3;
            z2 = z;
            c2201212.Z$0 = z2;
            c2201212.label = 1;
            topicMore$default = CommunityRepository.getTopicMore$default(communityRepository, i, i2, str, null, c2201212, 8, null);
            if (topicMore$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            hotTopicViewModel = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c2201212.Z$0;
            int i6 = c2201212.I$0;
            hotTopicViewModel = (HotTopicViewModel) c2201212.L$0;
            ResultKt.throwOnFailure(obj);
            z2 = z3;
            topicMore$default = obj;
            i3 = i6;
        }
        BaseResponse baseResponse = (BaseResponse) topicMore$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (!z2) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(hotTopicViewModel), Dispatchers.getMain(), null, new C220132(baseResponse, null), 2, null);
            } else {
                hotTopicViewModel.hotTopicList.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            }
            if (i3 > 1) {
                hotTopicViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            }
            return Unit.INSTANCE;
        }
        hotTopicViewModel.curPage = i3;
        PostHotTopic postHotTopic = (PostHotTopic) baseResponse.getData();
        if (postHotTopic == null || (list = postHotTopic.getList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
            arrayList = new ArrayList();
        } else {
            List list2 = listFilterNotNull;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((PostHotTopic.LocalHotTopic) BaseMapper.transform$default(hotTopicViewModel.getMapper(), (HotTopic) it.next(), 0, 2, null));
            }
        }
        hotTopicViewModel.hotTopicList.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), arrayList, false, 8, null));
        hotTopicViewModel.checkLoadState(arrayList);
        if (hotTopicViewModel.curPage == 1) {
            KVPreferences.INSTANCE.put("hot_topic_cache", JSON.toJSONString(arrayList));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.topic.hot.HotTopicViewModel$getTopic$2 */
    /* JADX INFO: compiled from: HotTopicViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.topic.hot.HotTopicViewModel$getTopic$2", m86453f = "HotTopicViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nHotTopicViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotTopicViewModel.kt\ncom/tmall/campus/community/topic/hot/HotTopicViewModel$getTopic$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
    public static final class C220132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResponse<PostHotTopic> $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220132(BaseResponse<PostHotTopic> baseResponse, Continuation<? super C220132> continuation) {
            super(2, continuation);
            this.$response = baseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220132(this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse<PostHotTopic> baseResponse = this.$response;
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkLoadState(List<PostHotTopic.LocalHotTopic> list) {
        if (list.size() >= 20) {
            this.loadState.postValue(new LoadState.NotLoading(false));
        } else {
            this.loadState.postValue(new LoadState.NotLoading(true));
        }
    }

    public final List<PostHotTopic.LocalHotTopic> loadHotTopicCache() {
        try {
            String str = (String) KVPreferences.INSTANCE.get("hot_topic_cache", "");
            if (StringsKt__StringsJVMKt.isBlank(str)) {
                return null;
            }
            return JSON.parseArray(str, PostHotTopic.LocalHotTopic.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Object loadFirstHotTopicPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        List<PostHotTopic.LocalHotTopic> listLoadHotTopicCache = loadHotTopicCache();
        if (listLoadHotTopicCache == null) {
            Object topic$default = getTopic$default(this, 1, "HOT_MORE", 0, false, continuation, 12, null);
            return topic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topic$default : Unit.INSTANCE;
        }
        this.curPage = 1;
        this.hotTopicList.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, listLoadHotTopicCache, false, 8, null));
        checkLoadState(listLoadHotTopicCache);
        Object topic$default2 = getTopic$default(this, 1, "HOT_MORE", 0, false, continuation, 4, null);
        return topic$default2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topic$default2 : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextHotTopicPage(@NotNull Continuation<? super Unit> continuation) {
        Object topic$default = getTopic$default(this, this.curPage + 1, "HOT_MORE", 0, false, continuation, 12, null);
        return topic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topic$default : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadFirstTopicPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        Object topic$default = getTopic$default(this, 1, "MORE", 0, false, continuation, 12, null);
        return topic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topic$default : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextTopicPage(@NotNull Continuation<? super Unit> continuation) {
        Object topic$default = getTopic$default(this, this.curPage + 1, "MORE", 0, false, continuation, 12, null);
        return topic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topic$default : Unit.INSTANCE;
    }

    public static /* synthetic */ Object searchTopic$default(HotTopicViewModel hotTopicViewModel, String str, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        return hotTopicViewModel.searchTopic(str, i, i2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object searchTopic(String str, int i, int i2, Continuation<? super Unit> continuation) {
        C220141 c220141;
        HotTopicViewModel hotTopicViewModel;
        ArrayList arrayList;
        List<HotTopic> list;
        List listFilterNotNull;
        if (continuation instanceof C220141) {
            c220141 = (C220141) continuation;
            int i3 = c220141.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c220141.label = i3 - Integer.MIN_VALUE;
            } else {
                c220141 = new C220141(continuation);
            }
        }
        C220141 c2201412 = c220141;
        Object topicMore = c2201412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c2201412.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(topicMore);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c2201412.L$0 = this;
            c2201412.I$0 = i;
            c2201412.label = 1;
            topicMore = communityRepository.getTopicMore(i, i2, "MORE", str, c2201412);
            if (topicMore == coroutine_suspended) {
                return coroutine_suspended;
            }
            hotTopicViewModel = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c2201412.I$0;
            hotTopicViewModel = (HotTopicViewModel) c2201412.L$0;
            ResultKt.throwOnFailure(topicMore);
        }
        BaseResponse baseResponse = (BaseResponse) topicMore;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            hotTopicViewModel.searchTopicList.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            if (hotTopicViewModel.curPage != 0) {
                hotTopicViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            }
            return Unit.INSTANCE;
        }
        hotTopicViewModel.curPage = i;
        PostHotTopic postHotTopic = (PostHotTopic) baseResponse.getData();
        if (postHotTopic == null || (list = postHotTopic.getList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
            arrayList = new ArrayList();
        } else {
            List list2 = listFilterNotNull;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((PostHotTopic.LocalHotTopic) BaseMapper.transform$default(hotTopicViewModel.getMapper(), (HotTopic) it.next(), 0, 2, null));
            }
        }
        hotTopicViewModel.searchTopicList.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), arrayList, false, 8, null));
        if (arrayList.size() >= 20) {
            hotTopicViewModel.loadState.postValue(new LoadState.NotLoading(false));
        } else {
            hotTopicViewModel.loadState.postValue(LoadState.None.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object searchFirstPage(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        Object objSearchTopic$default = searchTopic$default(this, str, 1, 0, continuation, 4, null);
        return objSearchTopic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSearchTopic$default : Unit.INSTANCE;
    }

    @Nullable
    public final Object searchNextPage(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objSearchTopic$default = searchTopic$default(this, str, this.curPage + 1, 0, continuation, 4, null);
        return objSearchTopic$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSearchTopic$default : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createTopic(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        C220111 c220111;
        HotTopicViewModel hotTopicViewModel;
        if (continuation instanceof C220111) {
            c220111 = (C220111) continuation;
            int i = c220111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220111.label = i - Integer.MIN_VALUE;
            } else {
                c220111 = new C220111(continuation);
            }
        }
        Object objCreateNewTopic = c220111.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateNewTopic);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c220111.L$0 = this;
            c220111.label = 1;
            objCreateNewTopic = communityRepository.createNewTopic(str, str2, c220111);
            if (objCreateNewTopic == coroutine_suspended) {
                return coroutine_suspended;
            }
            hotTopicViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hotTopicViewModel = (HotTopicViewModel) c220111.L$0;
            ResultKt.throwOnFailure(objCreateNewTopic);
        }
        BaseResponse baseResponse = (BaseResponse) objCreateNewTopic;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            hotTopicViewModel.postCreateTopic.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, baseResponse.getData(), false, 8, null));
        } else {
            hotTopicViewModel.postCreateTopic.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
        }
        return Unit.INSTANCE;
    }
}
