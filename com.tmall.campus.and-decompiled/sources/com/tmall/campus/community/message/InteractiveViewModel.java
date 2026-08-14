package com.tmall.campus.community.message;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.message.bean.CommentAndMentionResponse;
import com.tmall.campus.community.message.bean.CommentWrapperInfo;
import com.tmall.campus.community.message.bean.FollowMessageInfo;
import com.tmall.campus.community.message.bean.InteractiveListInfo;
import com.tmall.campus.community.message.bean.MyCommentInfo;
import com.tmall.campus.community.message.bean.PagingWrapperInfo;
import com.tmall.campus.community.message.bean.PraiseInfo;
import com.tmall.campus.community.message.bean.PraiseMessageInfo;
import com.tmall.campus.community.message.bean.ReceiveCommentInfo;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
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
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InteractiveViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\b\u0001\u0012\u00020\u00060\u0004J\u0010\u0010\u001c\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001c\u0010\u001d\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0082@¢\u0006\u0002\u0010 J\u0012\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010#\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010$J\u000e\u0010&\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010$J\u0006\u0010'\u001a\u00020\u001aJ\u0010\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001fH\u0002J\b\u0010)\u001a\u00020\u001aH\u0014J(\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u00100J\u0006\u00101\u001a\u00020\u001aJ\u0006\u00102\u001a\u00020\u001aJ\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001fH\u0002J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u0002070\u001fH\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u0002090\u001fH\u0002J\b\u0010:\u001a\u00020\u001aH\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\b\u0001\u0012\u00020\u00060\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/community/message/InteractiveViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", InnoMain.INNO_KEY_CID, "", "commentCursor", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "currPageIndex", "", "hasMoreFromServer", "", "hasMoreLiveData", "Landroidx/lifecycle/MutableLiveData;", "getHasMoreLiveData", "()Landroidx/lifecycle/MutableLiveData;", "type", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "activeSession", "", "bindAdapter", "bindSession", "cache", "data", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearRedPoint", "lastMsgId", "generateKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCache", "loadCurrPage", "loadMore", "loadOnce", "onCleared", "praiseComment", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "commentId", "", "isPraise", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "startLoad", "transformComment", LiveConfigKey.ORIGIN, "Lcom/tmall/campus/community/message/bean/CommentWrapperInfo;", "transformFollow", "Lcom/tmall/campus/community/message/bean/FollowMessageInfo;", "transformPraise", "Lcom/tmall/campus/community/message/bean/PraiseMessageInfo;", "unActiveSession", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveViewModel.kt\ncom/tmall/campus/community/message/InteractiveViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1549#2:359\n1620#2,2:360\n1622#2:363\n1549#2:364\n1620#2,3:365\n1549#2:368\n1620#2,3:369\n1#3:362\n*S KotlinDebug\n*F\n+ 1 InteractiveViewModel.kt\ncom/tmall/campus/community/message/InteractiveViewModel\n*L\n178#1:359\n178#1:360,2\n178#1:363\n236#1:364\n236#1:365,3\n261#1:368\n261#1:369,3\n*E\n"})
public final class InteractiveViewModel extends ViewModel {
    public BaseQuickAdapter<InteractiveListInfo, ? extends RecyclerView.ViewHolder> adapter;

    @Nullable
    public String cid;

    @Nullable
    public volatile String commentCursor;

    @Nullable
    public AIMConversation conv;
    public volatile boolean hasMoreFromServer;

    @NotNull
    public String type = "xypraise";
    public volatile int currPageIndex = 1;

    @NotNull
    public final MutableLiveData<Boolean> hasMoreLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$cache$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel", m86453f = "InteractiveViewModel.kt", m86454i = {0}, m86455l = {320}, m86456m = "cache", m86457n = {"data"}, m86458s = {"L$0"})
    public static final class C216741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216741(Continuation<? super C216741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InteractiveViewModel.this.cache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$generateKey$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel", m86453f = "InteractiveViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST}, m86456m = "generateKey", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216751 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216751(Continuation<? super C216751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InteractiveViewModel.this.generateKey(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadCache$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel", m86453f = "InteractiveViewModel.kt", m86454i = {0}, m86455l = {303, 308}, m86456m = "loadCache", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216761(Continuation<? super C216761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InteractiveViewModel.this.loadCache(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadCurrPage$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel", m86453f = "InteractiveViewModel.kt", m86454i = {1, 1}, m86455l = {ScanResult.TX_POWER_NOT_PRESENT, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START}, m86456m = "loadCurrPage", m86457n = {"this", "result"}, m86458s = {"L$0", "L$1"})
    public static final class C216781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216781(Continuation<? super C216781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InteractiveViewModel.this.loadCurrPage(this);
        }
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasMoreLiveData() {
        return this.hasMoreLiveData;
    }

    public final List<InteractiveListInfo> loadOnce() {
        APICall<CommentAndMentionResponse> receivedCommentAndMention;
        APIResponse<CommentAndMentionResponse> aPIResponseExecute;
        CommentAndMentionResponse commentAndMentionResponseBody;
        APICall<PagingWrapperInfo<FollowMessageInfo>> receiveFollow;
        APIResponse<PagingWrapperInfo<FollowMessageInfo>> aPIResponseExecute2;
        PagingWrapperInfo<FollowMessageInfo> pagingWrapperInfoBody;
        List<FollowMessageInfo> list;
        APICall<PagingWrapperInfo<PraiseMessageInfo>> receivePraises;
        APIResponse<PagingWrapperInfo<PraiseMessageInfo>> aPIResponseExecute3;
        PagingWrapperInfo<PraiseMessageInfo> pagingWrapperInfoBody2;
        List<PraiseMessageInfo> list2;
        try {
            String str = this.type;
            int iHashCode = str.hashCode();
            if (iHashCode == -769119170) {
                if (!str.equals("xycomment") || (receivedCommentAndMention = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).getReceivedCommentAndMention(10, this.commentCursor)) == null || (aPIResponseExecute = receivedCommentAndMention.execute()) == null || (commentAndMentionResponseBody = aPIResponseExecute.body()) == null) {
                    return null;
                }
                this.commentCursor = commentAndMentionResponseBody.getNextCursor();
                this.hasMoreFromServer = commentAndMentionResponseBody.getHasMore();
                List<CommentWrapperInfo> list3 = commentAndMentionResponseBody.getList();
                if (list3 == null) {
                    list3 = CollectionsKt__CollectionsKt.emptyList();
                }
                return transformComment(list3);
            }
            if (iHashCode == 1723614706) {
                if (str.equals("xyfollow") && (receiveFollow = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).getReceiveFollow(this.currPageIndex, 10, UserCenter.INSTANCE.getUIDSync())) != null && (aPIResponseExecute2 = receiveFollow.execute()) != null && (pagingWrapperInfoBody = aPIResponseExecute2.body()) != null && (list = pagingWrapperInfoBody.getList()) != null) {
                    return transformFollow(list);
                }
                return null;
            }
            if (iHashCode == 2012346301 && str.equals("xypraise") && (receivePraises = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).getReceivePraises(this.currPageIndex, 10)) != null && (aPIResponseExecute3 = receivePraises.execute()) != null && (pagingWrapperInfoBody2 = aPIResponseExecute3.body()) != null && (list2 = pagingWrapperInfoBody2.getList()) != null) {
                return transformPraise(list2);
            }
            return null;
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void startLoad() {
        this.currPageIndex = 1;
        this.commentCursor = null;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C216831(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$startLoad$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$startLoad$1", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {100, 101}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216831(Continuation<? super C216831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InteractiveViewModel interactiveViewModel = InteractiveViewModel.this;
                this.label = 1;
                if (interactiveViewModel.loadCache(this) == coroutine_suspended) {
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
            InteractiveViewModel interactiveViewModel2 = InteractiveViewModel.this;
            this.label = 2;
            if (interactiveViewModel2.loadCurrPage(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void refresh() {
        this.currPageIndex = 1;
        this.commentCursor = null;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C216821(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$refresh$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$refresh$1", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {109}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216821(Continuation<? super C216821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InteractiveViewModel interactiveViewModel = InteractiveViewModel.this;
                this.label = 1;
                if (interactiveViewModel.loadCurrPage(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadMore$1 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$loadMore$1", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216811(Continuation<? super C216811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216811(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InteractiveViewModel.this.currPageIndex++;
                InteractiveViewModel interactiveViewModel = InteractiveViewModel.this;
                this.label = 1;
                if (interactiveViewModel.loadCurrPage(this) == coroutine_suspended) {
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

    public final void loadMore() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C216811(null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCurrPage(@NotNull Continuation<? super Unit> continuation) {
        C216781 c216781;
        List<InteractiveListInfo> listLoadOnce;
        InteractiveViewModel interactiveViewModel;
        List<InteractiveListInfo> list;
        if (continuation instanceof C216781) {
            c216781 = (C216781) continuation;
            int i = c216781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216781.label = i - Integer.MIN_VALUE;
            } else {
                c216781 = new C216781(continuation);
            }
        }
        Object obj = c216781.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216781.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.commentCursor;
            int i3 = this.currPageIndex;
            listLoadOnce = loadOnce();
            if (listLoadOnce == null) {
                if (i3 > 1) {
                    this.currPageIndex--;
                }
                this.commentCursor = str;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C216792 c216792 = new C216792(null);
                c216781.label = 1;
                if (BuildersKt.withContext(main, c216792, c216781) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (this.currPageIndex == 1 && (!listLoadOnce.isEmpty())) {
                c216781.L$0 = this;
                c216781.L$1 = listLoadOnce;
                c216781.label = 2;
                if (cache(listLoadOnce, c216781) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                interactiveViewModel = this;
                list = listLoadOnce;
                listLoadOnce = list;
            } else {
                interactiveViewModel = this;
            }
        } else {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            list = (List) c216781.L$1;
            interactiveViewModel = (InteractiveViewModel) c216781.L$0;
            ResultKt.throwOnFailure(obj);
            listLoadOnce = list;
        }
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        C216803 c216803 = interactiveViewModel.new C216803(listLoadOnce, null);
        c216781.L$0 = null;
        c216781.L$1 = null;
        c216781.label = 3;
        if (BuildersKt.withContext(main2, c216803, c216781) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadCurrPage$2 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$loadCurrPage$2", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216792(Continuation<? super C216792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InteractiveViewModel.this.getHasMoreLiveData().setValue(Boxing.boxBoolean(Intrinsics.areEqual(InteractiveViewModel.this.getType(), "xycomment") ? InteractiveViewModel.this.hasMoreFromServer : true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadCurrPage$3 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$loadCurrPage$3", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216803 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<InteractiveListInfo> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216803(List<InteractiveListInfo> list, Continuation<? super C216803> continuation) {
            super(2, continuation);
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216803(this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216803) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Boolean boolBoxBoolean;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseQuickAdapter baseQuickAdapter = InteractiveViewModel.this.adapter;
                BaseQuickAdapter baseQuickAdapter2 = null;
                if (baseQuickAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    baseQuickAdapter = null;
                }
                baseQuickAdapter.setStateViewEnable(true);
                if (InteractiveViewModel.this.currPageIndex == 1) {
                    BaseQuickAdapter baseQuickAdapter3 = InteractiveViewModel.this.adapter;
                    if (baseQuickAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        baseQuickAdapter2 = baseQuickAdapter3;
                    }
                    baseQuickAdapter2.submitList(this.$result);
                } else {
                    BaseQuickAdapter baseQuickAdapter4 = InteractiveViewModel.this.adapter;
                    if (baseQuickAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        baseQuickAdapter2 = baseQuickAdapter4;
                    }
                    baseQuickAdapter2.addAll(this.$result);
                }
                MutableLiveData<Boolean> hasMoreLiveData = InteractiveViewModel.this.getHasMoreLiveData();
                if (Intrinsics.areEqual(InteractiveViewModel.this.getType(), "xycomment")) {
                    boolBoxBoolean = Boxing.boxBoolean(InteractiveViewModel.this.hasMoreFromServer);
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(this.$result.size() >= 10);
                }
                hasMoreLiveData.setValue(boolBoxBoolean);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void bindSession(@Nullable AIMConversation conv) {
        AIMMessage aIMMessage;
        this.conv = conv;
        String str = null;
        String str2 = conv != null ? conv.cid : null;
        this.cid = str2;
        activeSession(str2);
        if (conv != null && (aIMMessage = conv.lastMsg) != null) {
            str = aIMMessage.mid;
        }
        clearRedPoint(str);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        unActiveSession();
    }

    public final void activeSession(String cid) {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null || cid == null) {
            return;
        }
        sessionConvService.setActiveCid(cid);
    }

    public final void unActiveSession() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.setActiveCid("");
    }

    public final void clearRedPoint(String lastMsgId) {
        String str;
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null || (str = this.cid) == null || lastMsgId == null) {
            return;
        }
        sessionConvService.clearRedPoint(str, lastMsgId, null);
    }

    public final void bindAdapter(@NotNull BaseQuickAdapter<InteractiveListInfo, ? extends RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<InteractiveListInfo> transformComment(List<CommentWrapperInfo> origin) {
        Integer num;
        int i;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean zBooleanValue;
        String string;
        String content;
        String str;
        MyCommentInfo myComment;
        String gmtCreate;
        ReceiveCommentInfo receiveComment;
        List<String> resizeImages;
        Boolean boolIsDelete;
        Boolean boolIsDelete2;
        String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
        List<CommentWrapperInfo> list = origin;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (CommentWrapperInfo commentWrapperInfo : list) {
            PostUserInfo user = commentWrapperInfo.getUser();
            String byAI = null;
            String avatarUrl = user != null ? user.getAvatarUrl() : null;
            PostUserInfo user2 = commentWrapperInfo.getUser();
            String campusNickName = user2 != null ? user2.getCampusNickName() : null;
            PostUserInfo user3 = commentWrapperInfo.getUser();
            String sex = user3 != null ? user3.getSex() : null;
            boolean z = true;
            if (Intrinsics.areEqual(sex, "0")) {
                i = 0;
            } else if (Intrinsics.areEqual(sex, "1")) {
                i = 1;
            } else {
                num = null;
                PostUserInfo user4 = commentWrapperInfo.getUser();
                String campusName = user4 == null ? user4.getCampusName() : null;
                String itemType = commentWrapperInfo.getItemType();
                zAreEqual = Intrinsics.areEqual(itemType, "AT_POST");
                zAreEqual2 = Intrinsics.areEqual(itemType, "AT_COMMENT");
                ReceiveCommentInfo receiveComment2 = commentWrapperInfo.getReceiveComment();
                zBooleanValue = (receiveComment2 != null || (boolIsDelete2 = receiveComment2.isDelete()) == null) ? false : boolIsDelete2.booleanValue();
                PostUserInfo refUser = commentWrapperInfo.getRefUser();
                String campusNickName2 = refUser == null ? refUser.getCampusNickName() : null;
                PostUserInfo refUser2 = commentWrapperInfo.getRefUser();
                String id = refUser2 == null ? refUser2.getId() : null;
                if (!zAreEqual2) {
                    string = Resource.getString(R$string.mention_in_comment_prefix);
                } else if (zAreEqual) {
                    string = Resource.getString(R$string.mention_in_post_prefix);
                } else if (campusNickName2 != null && campusNickName2.length() != 0 && !Intrinsics.areEqual(id, strEncryptUserId)) {
                    string = Resource.getString(R$string.comment_ref_user_tips, campusNickName2);
                } else {
                    MyCommentInfo myComment2 = commentWrapperInfo.getMyComment();
                    String id2 = myComment2 != null ? myComment2.getId() : null;
                    if (id2 == null || id2.length() == 0) {
                        string = Resource.getString(R$string.post_comment_action_keyword);
                    } else {
                        string = Resource.getString(R$string.comment_reply_action_keyword);
                    }
                }
                String string2 = Resource.getString(R$string.post_comment_delete_tooltip);
                if (!zAreEqual) {
                    content = commentWrapperInfo.getContentSnippet();
                    if (content == null) {
                        PostInfo post = commentWrapperInfo.getPost();
                        content = post != null ? post.getContent() : null;
                    }
                } else if (zAreEqual2) {
                    content = commentWrapperInfo.getContentSnippet();
                    if (content == null) {
                        ReceiveCommentInfo receiveComment3 = commentWrapperInfo.getReceiveComment();
                        if (receiveComment3 != null) {
                            content = receiveComment3.getContent();
                        }
                    }
                } else {
                    ReceiveCommentInfo receiveComment4 = commentWrapperInfo.getReceiveComment();
                    if (receiveComment4 != null) {
                        content = receiveComment4.getContent();
                    }
                }
                if (zBooleanValue || (content != null && content.length() != 0)) {
                    z = false;
                }
                if (z) {
                    string = string + string2;
                }
                if (!z) {
                    str = string;
                } else if (content != null) {
                    str = string + content;
                } else {
                    str = null;
                }
                PostInfo post2 = commentWrapperInfo.getPost();
                boolean zBooleanValue2 = (post2 != null || (boolIsDelete = post2.isDelete()) == null) ? false : boolIsDelete.booleanValue();
                PostInfo post3 = commentWrapperInfo.getPost();
                String str2 = (post3 != null || (resizeImages = post3.getResizeImages()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(resizeImages, 0);
                PostInfo post4 = commentWrapperInfo.getPost();
                String content2 = post4 == null ? post4.getContent() : null;
                String content3 = (zAreEqual && (myComment = commentWrapperInfo.getMyComment()) != null) ? myComment.getContent() : null;
                PostInfo post5 = commentWrapperInfo.getPost();
                String id3 = post5 == null ? post5.getId() : null;
                gmtCreate = commentWrapperInfo.getGmtCreate();
                if (gmtCreate == null) {
                    ReceiveCommentInfo receiveComment5 = commentWrapperInfo.getReceiveComment();
                    gmtCreate = receiveComment5 != null ? receiveComment5.getCommentTime() : null;
                }
                String strResolveTime = CommunityUIUtils.INSTANCE.resolveTime(gmtCreate == null ? StringsKt__StringNumberConversionsKt.toLongOrNull(gmtCreate) : null);
                PostUserInfo user5 = commentWrapperInfo.getUser();
                String id4 = user5 == null ? user5.getId() : null;
                ReceiveCommentInfo receiveComment6 = commentWrapperInfo.getReceiveComment();
                Boolean boolIsPraise = receiveComment6 == null ? receiveComment6.isPraise() : null;
                receiveComment = commentWrapperInfo.getReceiveComment();
                if (receiveComment == null) {
                    byAI = receiveComment.getByAI();
                }
                arrayList.add(new InteractiveListInfo(avatarUrl, campusNickName, num, campusName, str, string, str2, content2, content3, strResolveTime, zBooleanValue2, id3, id4, boolIsPraise, zBooleanValue, Intrinsics.areEqual(byAI, "true"), commentWrapperInfo));
            }
            num = i;
            PostUserInfo user42 = commentWrapperInfo.getUser();
            if (user42 == null) {
            }
            String itemType2 = commentWrapperInfo.getItemType();
            zAreEqual = Intrinsics.areEqual(itemType2, "AT_POST");
            zAreEqual2 = Intrinsics.areEqual(itemType2, "AT_COMMENT");
            ReceiveCommentInfo receiveComment22 = commentWrapperInfo.getReceiveComment();
            if (receiveComment22 != null) {
            }
            PostUserInfo refUser3 = commentWrapperInfo.getRefUser();
            if (refUser3 == null) {
            }
            PostUserInfo refUser22 = commentWrapperInfo.getRefUser();
            if (refUser22 == null) {
            }
            if (!zAreEqual2) {
            }
            String string22 = Resource.getString(R$string.post_comment_delete_tooltip);
            if (!zAreEqual) {
            }
            if (zBooleanValue) {
                z = false;
            }
            if (z) {
            }
            if (!z) {
            }
            PostInfo post22 = commentWrapperInfo.getPost();
            if (post22 != null) {
            }
            PostInfo post32 = commentWrapperInfo.getPost();
            if (post32 != null) {
            }
            PostInfo post42 = commentWrapperInfo.getPost();
            if (post42 == null) {
            }
            if (zAreEqual) {
            }
            PostInfo post52 = commentWrapperInfo.getPost();
            if (post52 == null) {
            }
            gmtCreate = commentWrapperInfo.getGmtCreate();
            if (gmtCreate == null) {
            }
            String strResolveTime2 = CommunityUIUtils.INSTANCE.resolveTime(gmtCreate == null ? StringsKt__StringNumberConversionsKt.toLongOrNull(gmtCreate) : null);
            PostUserInfo user52 = commentWrapperInfo.getUser();
            if (user52 == null) {
            }
            ReceiveCommentInfo receiveComment62 = commentWrapperInfo.getReceiveComment();
            if (receiveComment62 == null) {
            }
            receiveComment = commentWrapperInfo.getReceiveComment();
            if (receiveComment == null) {
            }
            arrayList.add(new InteractiveListInfo(avatarUrl, campusNickName, num, campusName, str, string, str2, content2, content3, strResolveTime2, zBooleanValue2, id3, id4, boolIsPraise, zBooleanValue, Intrinsics.areEqual(byAI, "true"), commentWrapperInfo));
        }
        return arrayList;
    }

    public final List<InteractiveListInfo> transformPraise(List<PraiseMessageInfo> origin) {
        String string;
        List<String> resizeImages;
        Boolean boolIsDelete;
        List<PraiseMessageInfo> list = origin;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (PraiseMessageInfo praiseMessageInfo : list) {
            PostUserInfo user = praiseMessageInfo.getUser();
            String id = null;
            String avatarUrl = user != null ? user.getAvatarUrl() : null;
            PostUserInfo user2 = praiseMessageInfo.getUser();
            String campusNickName = user2 != null ? user2.getCampusNickName() : null;
            PostUserInfo user3 = praiseMessageInfo.getUser();
            boolean zBooleanValue = true;
            int i = !Intrinsics.areEqual(user3 != null ? user3.getSex() : null, "0") ? 1 : 0;
            PostUserInfo user4 = praiseMessageInfo.getUser();
            String campusName = user4 != null ? user4.getCampusName() : null;
            MyCommentInfo comment = praiseMessageInfo.getComment();
            String id2 = comment != null ? comment.getId() : null;
            if (id2 == null || id2.length() == 0) {
                string = Resource.getString(R$string.post_praise_action_keyword);
            } else {
                string = Resource.getString(R$string.comment_praise_action_keyword);
            }
            String str = string;
            String str2 = praiseMessageInfo.getPraise() != null ? str : null;
            PostInfo post = praiseMessageInfo.getPost();
            if (post != null && (boolIsDelete = post.isDelete()) != null) {
                zBooleanValue = boolIsDelete.booleanValue();
            }
            boolean z = zBooleanValue;
            PostInfo post2 = praiseMessageInfo.getPost();
            String str3 = (post2 == null || (resizeImages = post2.getResizeImages()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(resizeImages, 0);
            PostInfo post3 = praiseMessageInfo.getPost();
            String content = post3 != null ? post3.getContent() : null;
            MyCommentInfo comment2 = praiseMessageInfo.getComment();
            String content2 = comment2 != null ? comment2.getContent() : null;
            PostInfo post4 = praiseMessageInfo.getPost();
            String id3 = post4 != null ? post4.getId() : null;
            PraiseInfo praise = praiseMessageInfo.getPraise();
            String praiseTime = praise != null ? praise.getPraiseTime() : null;
            String strResolveTime = CommunityUIUtils.INSTANCE.resolveTime(praiseTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(praiseTime) : null);
            PostUserInfo user5 = praiseMessageInfo.getUser();
            if (user5 != null) {
                id = user5.getId();
            }
            arrayList.add(new InteractiveListInfo(avatarUrl, campusNickName, Integer.valueOf(i), campusName, str2, str, str3, content, content2, strResolveTime, z, id3, id, Boolean.FALSE, false, false, null));
        }
        return arrayList;
    }

    public final List<InteractiveListInfo> transformFollow(List<FollowMessageInfo> origin) {
        List<FollowMessageInfo> list = origin;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (FollowMessageInfo followMessageInfo : list) {
            String avatarUrl = followMessageInfo.getAvatarUrl();
            String campusNickName = followMessageInfo.getCampusNickName();
            Integer sex = followMessageInfo.getSex();
            String campusName = followMessageInfo.getCampusName();
            String string = Resource.getString(R$string.follow_you_now);
            String followedUpdateTime = followMessageInfo.getFollowedUpdateTime();
            InteractiveListInfo interactiveListInfo = new InteractiveListInfo(avatarUrl, campusNickName, sex, campusName, string, string, null, null, null, CommunityUIUtils.INSTANCE.resolveTime(followedUpdateTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(followedUpdateTime) : null), false, null, followMessageInfo.getId(), Boolean.FALSE, false, false, null);
            interactiveListInfo.setFollowedStatus(followMessageInfo.getFollowedStatus());
            interactiveListInfo.setAuthStatus(followMessageInfo.getAuthStatus());
            arrayList.add(interactiveListInfo);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCache(Continuation<? super Unit> continuation) {
        C216761 c216761;
        InteractiveViewModel interactiveViewModel;
        if (continuation instanceof C216761) {
            c216761 = (C216761) continuation;
            int i = c216761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216761.label = i - Integer.MIN_VALUE;
            } else {
                c216761 = new C216761(continuation);
            }
        }
        Object objGenerateKey = c216761.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216761.label;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objGenerateKey);
            c216761.L$0 = this;
            c216761.label = 1;
            objGenerateKey = generateKey(c216761);
            if (objGenerateKey == coroutine_suspended) {
                return coroutine_suspended;
            }
            interactiveViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objGenerateKey);
                return Unit.INSTANCE;
            }
            interactiveViewModel = (InteractiveViewModel) c216761.L$0;
            ResultKt.throwOnFailure(objGenerateKey);
        }
        String str = (String) objGenerateKey;
        if (str == null) {
            return Unit.INSTANCE;
        }
        List list = (List) JSON.parseObject((String) KVPreferences.INSTANCE.get(str, ""), new TypeReference<List<? extends InteractiveListInfo>>() { // from class: com.tmall.campus.community.message.InteractiveViewModel$loadCache$cacheList$1
        }, new Feature[0]);
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            Logger.d$default(Logger.INSTANCE, "InteractiveViewModel", "load from cache list size: " + list.size(), null, 4, null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C216772 c216772 = interactiveViewModel.new C216772(list, null);
            c216761.L$0 = null;
            c216761.label = 2;
            if (BuildersKt.withContext(main, c216772, c216761) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.message.InteractiveViewModel$loadCache$2 */
    /* JADX INFO: compiled from: InteractiveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveViewModel$loadCache$2", m86453f = "InteractiveViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<InteractiveListInfo> $cacheList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216772(List<InteractiveListInfo> list, Continuation<? super C216772> continuation) {
            super(2, continuation);
            this.$cacheList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return InteractiveViewModel.this.new C216772(this.$cacheList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseQuickAdapter baseQuickAdapter = InteractiveViewModel.this.adapter;
                BaseQuickAdapter baseQuickAdapter2 = null;
                if (baseQuickAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    baseQuickAdapter = null;
                }
                baseQuickAdapter.setStateViewEnable(true);
                BaseQuickAdapter baseQuickAdapter3 = InteractiveViewModel.this.adapter;
                if (baseQuickAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    baseQuickAdapter2 = baseQuickAdapter3;
                }
                baseQuickAdapter2.submitList(this.$cacheList);
                InteractiveViewModel.this.getHasMoreLiveData().setValue(Boxing.boxBoolean(this.$cacheList.size() >= 10));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cache(List<InteractiveListInfo> list, Continuation<? super Unit> continuation) {
        C216741 c216741;
        String str;
        if (continuation instanceof C216741) {
            c216741 = (C216741) continuation;
            int i = c216741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216741.label = i - Integer.MIN_VALUE;
            } else {
                c216741 = new C216741(continuation);
            }
        }
        Object objGenerateKey = c216741.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216741.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objGenerateKey);
                c216741.L$0 = list;
                c216741.label = 1;
                objGenerateKey = generateKey(c216741);
                if (objGenerateKey == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c216741.L$0;
                ResultKt.throwOnFailure(objGenerateKey);
            }
            str = (String) objGenerateKey;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str == null) {
            return Unit.INSTANCE;
        }
        KVPreferences.INSTANCE.put(str, JSON.toJSONString(list));
        Logger.d$default(Logger.INSTANCE, "InteractiveViewModel", "cache list size: " + list.size(), null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object generateKey(Continuation<? super String> continuation) {
        C216751 c216751;
        InteractiveViewModel interactiveViewModel;
        String str;
        if (continuation instanceof C216751) {
            c216751 = (C216751) continuation;
            int i = c216751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216751.label = i - Integer.MIN_VALUE;
            } else {
                c216751 = new C216751(continuation);
            }
        }
        Object uid = c216751.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(uid);
            UserCenter userCenter = UserCenter.INSTANCE;
            c216751.L$0 = this;
            c216751.label = 1;
            uid = userCenter.getUID(c216751);
            if (uid == coroutine_suspended) {
                return coroutine_suspended;
            }
            interactiveViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interactiveViewModel = (InteractiveViewModel) c216751.L$0;
            ResultKt.throwOnFailure(uid);
        }
        String str2 = (String) uid;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        String str3 = interactiveViewModel.type;
        int iHashCode = str3.hashCode();
        if (iHashCode == -769119170) {
            if (str3.equals("xycomment")) {
                str = "message_comment_";
                return str + str2;
            }
            return null;
        }
        if (iHashCode == 1723614706) {
            if (str3.equals("xyfollow")) {
                str = "message_follow_";
                return str + str2;
            }
            return null;
        }
        if (iHashCode == 2012346301 && str3.equals("xypraise")) {
            str = "message_praise_";
            return str + str2;
        }
        return null;
    }

    @Nullable
    public final Object praiseComment(long j, boolean z, @NotNull Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        if (z) {
            VibratorUtil.INSTANCE.thumbUpVibration();
        }
        return CommunityRepository.INSTANCE.praise(j, 2, z ? 1 : 2, UUIDGenerator.INSTANCE.newOne(), continuation);
    }
}
