package com.tmall.campus.community.community.p1487ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.PostDetailHandler;
import com.tmall.campus.community.PostTabType;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.community.CommunityExtensionsKt;
import com.tmall.campus.community.community.adapter.LBSPostAdapter;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.bean.PartnerSquareBgResourceCode;
import com.tmall.campus.community.recommend.widget.InterestUserView;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.RecommendUserInfo;
import com.tmall.campus.p1499ui.widget.community.TopExposureManager;
import com.tmall.campus.p1499ui.widget.community.TopPostRetractManager;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: CommunityViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 l2\u00020\u0001:\u0001lB\u0007¢\u0006\u0004\bk\u00106J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0004\b\u001d\u0010\nJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\nJ\u0019\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J(\u0010*\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0086@¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b,\u0010-J&\u00100\u001a\u00020\u00112\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b0\u00101J$\u00102\u001a\u00020\u00112\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0004\b2\u00103J\"\u00104\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0011¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b7\u0010\nJ\u0010\u00108\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b8\u0010\nJ\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0016H\u0086@¢\u0006\u0004\b9\u0010\nJ\r\u0010:\u001a\u00020\u0011¢\u0006\u0004\b:\u00106R\"\u0010;\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010A\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R*\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010L\u001a\b\u0012\u0004\u0012\u00020\b0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR%\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010S0R0K8\u0006¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\bU\u0010OR#\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u00160K8\u0006¢\u0006\f\n\u0004\bW\u0010M\u001a\u0004\bX\u0010OR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00020K8\u0006¢\u0006\f\n\u0004\bY\u0010M\u001a\u0004\b8\u0010OR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010M\u001a\u0004\b\\\u0010O\"\u0004\b]\u0010QR\u0016\u0010^\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010<R\u0018\u0010_\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010<R\u0018\u0010b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010j¨\u0006m"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/CommunityViewModel;", "Landroidx/lifecycle/ViewModel;", "", "getResourceId", "()Ljava/lang/String;", "getTabFrameId", "getBackgroundFrameId", "getBannerFrameId", "", "hasCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/PostTabType;", "tabType", "", "pageNum", "pageSize", "extra", "", "loadCommunityPage", "(Lcom/tmall/campus/community/PostTabType;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFirstPagePostCache", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/tmall/campus/ui/bean/PostInfo;", "postList", DXBindingXConstant.RESET, "checkLoadState", "(Ljava/util/List;Z)V", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "loadRecommendCache", "getRecommendUser", "recommendUser", "makeRecommendUserInfo", "(Lcom/tmall/campus/ui/bean/RecommendUserInfo;)Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", "bannerList", "makeBannerList", "(Ljava/util/List;)Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "adapter", "setPostAdapter", "(Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;)V", "refreshChildCommunityPage", "(Lcom/tmall/campus/community/PostTabType;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasPostCache", "(Ljava/lang/Integer;)Z", "", "cityCode", "loadLBSPost", "(Ljava/lang/Long;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFirstPagePost", "(Ljava/lang/Long;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMorePost", "loadCommunityTabCache", "()V", "refreshCommunityTabs", "getPartnerSquareBackground", "getPartnerSquareBanner", "updateStudentAuthInfo", "topCount", "I", "getTopCount", "()I", "setTopCount", "(I)V", "bannerCount", "getBannerCount", "setBannerCount", "Lkotlin/Function0;", "onLBSRefreshListener", "Lkotlin/jvm/functions/Function0;", "getOnLBSRefreshListener", "()Lkotlin/jvm/functions/Function0;", "setOnLBSRefreshListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/MutableLiveData;", "hasFollow", "Landroidx/lifecycle/MutableLiveData;", "getHasFollow", "()Landroidx/lifecycle/MutableLiveData;", "setHasFollow", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "innerPageCommunityInfo", "getInnerPageCommunityInfo", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "communityTabs", "getCommunityTabs", "partnerSquareBackground", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "curPageNum", "postAdapter", "Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "exposureTimes", "curPageCursor", "Ljava/lang/String;", "curPageExtra", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommunityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityViewModel.kt\ncom/tmall/campus/community/community/ui/CommunityViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,402:1\n1855#2,2:403\n1855#2,2:416\n1855#2,2:418\n1855#2,2:420\n1855#2,2:422\n766#2:424\n857#2,2:425\n1#3:405\n107#4,10:406\n*S KotlinDebug\n*F\n+ 1 CommunityViewModel.kt\ncom/tmall/campus/community/community/ui/CommunityViewModel\n*L\n127#1:403,2\n212#1:416,2\n224#1:418,2\n262#1:420,2\n272#1:422,2\n290#1:424\n290#1:425,2\n196#1:406,10\n*E\n"})
public final class CommunityViewModel extends ViewModel {
    public int bannerCount;

    @Nullable
    public String curPageCursor;

    @Nullable
    public Function0<Unit> onLBSRefreshListener;

    @Nullable
    public LBSPostAdapter postAdapter;

    @Nullable
    public RecommendUserInfo recommendUser;
    public int topCount;

    @NotNull
    public MutableLiveData<Boolean> hasFollow = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<FindPartnerResourceCode>> innerPageCommunityInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CommunityTabResourceCode.CommunityTabInfo>> communityTabs = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> partnerSquareBackground = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();
    public int curPageNum = 1;
    public final int exposureTimes = ConfigUtils.readIntConfig("toppost_exposure_times", 3);

    @NotNull
    public String curPageExtra = "";

    @NotNull
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    @NotNull
    public final CopyOnWriteArrayList<PartnerSquareBannerResourceCode.BannerInfo> bannerList = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$getPartnerSquareBackground$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME}, m86456m = "getPartnerSquareBackground", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216041(Continuation<? super C216041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.getPartnerSquareBackground(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$getPartnerSquareBanner$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY}, m86456m = "getPartnerSquareBanner", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216051(Continuation<? super C216051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.getPartnerSquareBanner(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$getRecommendUser$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE}, m86456m = "getRecommendUser", m86457n = {}, m86458s = {})
    public static final class C216061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C216061(Continuation<? super C216061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.getRecommendUser(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadCommunityPage$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0}, m86455l = {120}, m86456m = "loadCommunityPage", m86457n = {"this", "tabType"}, m86458s = {"L$0", "L$1"})
    public static final class C216081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216081(Continuation<? super C216081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.loadCommunityPage(null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePost$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 6, 6}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 408, 198, 204, 228, 233, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR}, m86456m = "loadFirstPagePost", m86457n = {"this", "postList", "responseD", "tabType", "this", "postList", "responseD", "bannerD", "$this$withLock_u24default$iv", "tabType", "this", "postList", "responseD", "$this$withLock_u24default$iv", "tabType", "this", "postList", "tabType", "this", "postList", AdvanceSetting.NETWORK_TYPE, "this", "postList", "this", "postList"}, m86458s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1"})
    public static final class C216091 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C216091(Continuation<? super C216091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.loadFirstPagePost(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePostCache$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0, 1, 1}, m86455l = {165, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE}, m86456m = "loadFirstPagePostCache", m86457n = {"this", "postList", "this", "postList"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C216111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216111(Continuation<? super C216111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.loadFirstPagePostCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadLBSPost$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0, 0}, m86455l = {Opcodes.FCMPL, 151}, m86456m = "loadLBSPost", m86457n = {"this", "cityCode", "tabType"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C216131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C216131(Continuation<? super C216131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.loadLBSPost(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadMorePost$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0}, m86455l = {257}, m86456m = "loadMorePost", m86457n = {"this", "postList"}, m86458s = {"L$0", "L$1"})
    public static final class C216141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216141(Continuation<? super C216141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.loadMorePost(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$refreshChildCommunityPage$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0, 0, 0}, m86455l = {105, 109}, m86456m = "refreshChildCommunityPage", m86457n = {"this", "tabType", "pageNum", "pageSize"}, m86458s = {"L$0", "L$1", "I$0", "I$1"})
    public static final class C216161 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216161(Continuation<? super C216161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.refreshChildCommunityPage(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$refreshCommunityTabs$1 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel", m86453f = "CommunityViewModel.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF}, m86456m = "refreshCommunityTabs", m86457n = {"this", "result"}, m86458s = {"L$0", "L$1"})
    public static final class C216171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C216171(Continuation<? super C216171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityViewModel.this.refreshCommunityTabs(this);
        }
    }

    public final int getTopCount() {
        return this.topCount;
    }

    public final int getBannerCount() {
        return this.bannerCount;
    }

    public final void setOnLBSRefreshListener(@Nullable Function0<Unit> function0) {
        this.onLBSRefreshListener = function0;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasFollow() {
        return this.hasFollow;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<FindPartnerResourceCode>> getInnerPageCommunityInfo() {
        return this.innerPageCommunityInfo;
    }

    @NotNull
    public final MutableLiveData<List<CommunityTabResourceCode.CommunityTabInfo>> getCommunityTabs() {
        return this.communityTabs;
    }

    @NotNull
    public final MutableLiveData<String> getPartnerSquareBackground() {
        return this.partnerSquareBackground;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    public final void setPostAdapter(@NotNull LBSPostAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.postAdapter = adapter;
    }

    public final String getResourceId() {
        return AppInfo.INSTANCE.getEnv() == 0 ? "85" : "77";
    }

    public final String getTabFrameId() {
        return AppInfo.INSTANCE.getEnv() == 0 ? BasicPushStatus.SUCCESS_CODE : "165";
    }

    public final String getBackgroundFrameId() {
        return AppInfo.INSTANCE.getEnv() == 0 ? "399" : "397";
    }

    public final String getBannerFrameId() {
        return AppInfo.INSTANCE.getEnv() == 0 ? "415" : "405";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshChildCommunityPage(@NotNull PostTabType postTabType, int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        C216161 c216161;
        int i3;
        PostTabType postTabType2;
        int i4;
        CommunityViewModel communityViewModel;
        FindPartnerResourceCode communityPageInfo;
        if (continuation instanceof C216161) {
            c216161 = (C216161) continuation;
            int i5 = c216161.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c216161.label = i5 - Integer.MIN_VALUE;
            } else {
                c216161 = new C216161(continuation);
            }
        }
        C216161 c2161612 = c216161;
        Object obj = c2161612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c2161612.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            c2161612.L$0 = this;
            c2161612.L$1 = postTabType;
            c2161612.I$0 = i;
            c2161612.I$1 = i2;
            c2161612.label = 1;
            Object objHasCache = hasCache(c2161612);
            if (objHasCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            i3 = i2;
            postTabType2 = postTabType;
            obj = objHasCache;
            i4 = i;
            communityViewModel = this;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            int i7 = c2161612.I$1;
            i4 = c2161612.I$0;
            postTabType2 = (PostTabType) c2161612.L$1;
            CommunityViewModel communityViewModel2 = (CommunityViewModel) c2161612.L$0;
            ResultKt.throwOnFailure(obj);
            i3 = i7;
            communityViewModel = communityViewModel2;
        }
        if (((Boolean) obj).booleanValue() && (communityPageInfo = CommunityUtils.INSTANCE.getCommunityPageInfo(Boxing.boxInt(PostTabType.FIND_TAB.getType()))) != null) {
            communityViewModel.innerPageCommunityInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, communityPageInfo, false, 8, null));
        }
        c2161612.L$0 = null;
        c2161612.L$1 = null;
        c2161612.label = 2;
        if (communityViewModel.loadCommunityPage(postTabType2, i4, i3, "", c2161612) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$hasCache$2 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel$hasCache$2", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C216072(Continuation<? super C216072> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216072(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C216072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunityUtils communityUtils = CommunityUtils.INSTANCE;
            return Boxing.boxBoolean(communityUtils.getCommunityPageInfo(Boxing.boxInt(PostTabType.FIND_TAB.getType())) != null && communityUtils.isPartnerSquareAndFindTab());
        }
    }

    private final Object hasCache(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C216072(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCommunityPage(PostTabType postTabType, int i, int i2, String str, Continuation<? super Unit> continuation) {
        C216081 c216081;
        PostTabType postTabType2;
        Object communityPage;
        CommunityViewModel communityViewModel;
        List<PostInfo> posts;
        String hasFollow;
        List<PostInfo> posts2;
        PostInfo.Vote vote;
        if (continuation instanceof C216081) {
            c216081 = (C216081) continuation;
            int i3 = c216081.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c216081.label = i3 - Integer.MIN_VALUE;
            } else {
                c216081 = new C216081(continuation);
            }
        }
        C216081 c2160812 = c216081;
        Object obj = c2160812.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c2160812.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            int type = postTabType.getType();
            c2160812.L$0 = this;
            postTabType2 = postTabType;
            c2160812.L$1 = postTabType2;
            c2160812.label = 1;
            communityPage = communityRepository.getCommunityPage(null, null, i, i2, type, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? "" : str, c2160812);
            if (communityPage == coroutine_suspended) {
                return coroutine_suspended;
            }
            communityViewModel = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PostTabType postTabType3 = (PostTabType) c2160812.L$1;
            CommunityViewModel communityViewModel2 = (CommunityViewModel) c2160812.L$0;
            ResultKt.throwOnFailure(obj);
            communityPage = obj;
            postTabType2 = postTabType3;
            communityViewModel = communityViewModel2;
        }
        BaseResponse baseResponse = (BaseResponse) communityPage;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            communityViewModel.innerPageCommunityInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() != null) {
            FindPartnerResourceCode findPartnerResourceCode = (FindPartnerResourceCode) baseResponse.getData();
            if (findPartnerResourceCode != null && (posts2 = findPartnerResourceCode.getPosts()) != null) {
                for (PostInfo postInfo : posts2) {
                    if (postInfo != null && (vote = postInfo.getVote()) != null) {
                        vote.prepareVoteOptions();
                    }
                }
            }
            KVPreferences.INSTANCE.put(CommunityUtils.INSTANCE.getCategoryKey(Boxing.boxInt(postTabType2.getType())), JSON.toJSONString(baseResponse.getData()));
            communityViewModel.innerPageCommunityInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
            MutableLiveData<Boolean> mutableLiveData = communityViewModel.hasFollow;
            FindPartnerResourceCode findPartnerResourceCode2 = (FindPartnerResourceCode) baseResponse.getData();
            mutableLiveData.postValue(Boxing.boxBoolean((findPartnerResourceCode2 == null || (hasFollow = findPartnerResourceCode2.getHasFollow()) == null) ? false : Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(hasFollow), Boxing.boxBoolean(true))));
            FindPartnerResourceCode findPartnerResourceCode3 = (FindPartnerResourceCode) baseResponse.getData();
            if (findPartnerResourceCode3 != null && (posts = findPartnerResourceCode3.getPosts()) != null) {
                PostDetailHandler.INSTANCE.sendPostDetailMessage(posts);
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean hasPostCache(@Nullable Integer tabType) {
        if (CommunityUtils.INSTANCE.getCommunityPageInfo(tabType) == null) {
            return false;
        }
        return !CommunityExtensionsKt.getPostList(r2).isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadLBSPost(@Nullable Long l, @Nullable Integer num, @NotNull Continuation<? super Unit> continuation) {
        C216131 c216131;
        CommunityViewModel communityViewModel;
        if (continuation instanceof C216131) {
            c216131 = (C216131) continuation;
            int i = c216131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216131.label = i - Integer.MIN_VALUE;
            } else {
                c216131 = new C216131(continuation);
            }
        }
        Object obj = c216131.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!hasPostCache(num)) {
                Function0<Unit> function0 = this.onLBSRefreshListener;
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                c216131.L$0 = this;
                c216131.L$1 = l;
                c216131.L$2 = num;
                c216131.label = 1;
                if (loadFirstPagePostCache(num, c216131) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            communityViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            num = (Integer) c216131.L$2;
            l = (Long) c216131.L$1;
            communityViewModel = (CommunityViewModel) c216131.L$0;
            ResultKt.throwOnFailure(obj);
        }
        int iIntValue = num != null ? num.intValue() : PostTabType.FIND_TAB.getType();
        c216131.L$0 = null;
        c216131.L$1 = null;
        c216131.L$2 = null;
        c216131.label = 2;
        if (communityViewModel.loadFirstPagePost(l, iIntValue, c216131) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstPagePostCache(Integer num, Continuation<? super Unit> continuation) {
        C216111 c216111;
        CommunityViewModel communityViewModel;
        List list;
        List<PostInfo> postList;
        MainCoroutineDispatcher main;
        C216123 c216123;
        CommunityViewModel communityViewModel2;
        LBSPostAdapter lBSPostAdapter;
        if (continuation instanceof C216111) {
            c216111 = (C216111) continuation;
            int i = c216111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216111.label = i - Integer.MIN_VALUE;
            } else {
                c216111 = new C216111(continuation);
            }
        }
        Object obj = c216111.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            CommunityUtils communityUtils = CommunityUtils.INSTANCE;
            FindPartnerResourceCode communityPageInfo = communityUtils.getCommunityPageInfo(num);
            if (communityPageInfo != null && (postList = CommunityExtensionsKt.getPostList(communityPageInfo)) != null) {
                Boxing.boxBoolean(arrayList.addAll(postList));
            }
            this.topCount = communityUtils.getTopPostCount(communityPageInfo);
            int type = PostTabType.FIND_TAB.getType();
            if (num != null && num.intValue() == type) {
                c216111.L$0 = this;
                c216111.L$1 = arrayList;
                c216111.label = 1;
                Object objLoadRecommendCache = loadRecommendCache(c216111);
                if (objLoadRecommendCache == coroutine_suspended) {
                    return coroutine_suspended;
                }
                communityViewModel = this;
                obj = objLoadRecommendCache;
                list = arrayList;
            } else {
                communityViewModel = this;
                list = arrayList;
                main = Dispatchers.getMain();
                c216123 = communityViewModel.new C216123(list, null);
                c216111.L$0 = communityViewModel;
                c216111.L$1 = list;
                c216111.label = 2;
                if (BuildersKt.withContext(main, c216123, c216111) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                communityViewModel2 = communityViewModel;
                checkLoadState$default(communityViewModel2, list, false, 2, null);
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c216111.L$1;
                communityViewModel2 = (CommunityViewModel) c216111.L$0;
                ResultKt.throwOnFailure(obj);
                checkLoadState$default(communityViewModel2, list, false, 2, null);
                return Unit.INSTANCE;
            }
            list = (List) c216111.L$1;
            communityViewModel = (CommunityViewModel) c216111.L$0;
            ResultKt.throwOnFailure(obj);
        }
        RecommendUserInfo recommendUserInfo = (RecommendUserInfo) obj;
        if (recommendUserInfo != null) {
            int size = list.size();
            InterestUserView.Companion companion = InterestUserView.INSTANCE;
            if (size >= companion.getPOSITION() && (lBSPostAdapter = communityViewModel.postAdapter) != null && !lBSPostAdapter.haveRecommendUser()) {
                list.add(companion.getPOSITION(), communityViewModel.makeRecommendUserInfo(recommendUserInfo));
            }
        }
        main = Dispatchers.getMain();
        c216123 = communityViewModel.new C216123(list, null);
        c216111.L$0 = communityViewModel;
        c216111.L$1 = list;
        c216111.label = 2;
        if (BuildersKt.withContext(main, c216123, c216111) != coroutine_suspended) {
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePostCache$3 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePostCache$3", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216123 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216123(List<PostInfo> list, Continuation<? super C216123> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommunityViewModel.this.new C216123(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216123) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LBSPostAdapter lBSPostAdapter = CommunityViewModel.this.postAdapter;
                if (lBSPostAdapter != null) {
                    lBSPostAdapter.setStateViewEnable(true);
                }
                LBSPostAdapter lBSPostAdapter2 = CommunityViewModel.this.postAdapter;
                if (lBSPostAdapter2 == null) {
                    return null;
                }
                lBSPostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x038d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0159 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0161 A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #0 {all -> 0x008d, blocks: (B:17:0x0088, B:37:0x015d, B:39:0x0161, B:33:0x013f), top: B:171:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x0328 -> B:96:0x0261). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x032b -> B:97:0x0263). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFirstPagePost(@Nullable Long l, int i, @NotNull Continuation<? super Unit> continuation) {
        C216091 c216091;
        List<PostInfo> arrayList;
        Deferred deferredAsync$default;
        CommunityViewModel communityViewModel;
        CommunityViewModel communityViewModel2;
        CommunityViewModel communityViewModel3;
        Mutex mutex;
        CommunityViewModel communityViewModel4;
        List<PostInfo> list;
        Deferred deferred;
        Deferred deferred2;
        Mutex mutex2;
        List<PostInfo> list2;
        CommunityViewModel communityViewModel5;
        List list3;
        BaseResponse baseResponse;
        Iterator it;
        List<PostInfo> posts;
        String extra;
        String pageCursor;
        List<PostInfo> postList;
        String hasFollow;
        List<PostInfo> posts2;
        PostInfo.Vote vote;
        PostInfo postInfo;
        Iterator it2;
        List<PostInfo> list4;
        CommunityViewModel communityViewModel6;
        PostInfo postInfo2;
        boolean z;
        C216091 c2160912;
        CommunityViewModel communityViewModel7;
        String id;
        List<PostInfo> list5;
        MainCoroutineDispatcher main;
        C2161010 c2161010;
        LBSPostAdapter lBSPostAdapter;
        int i2 = i;
        if (continuation instanceof C216091) {
            c216091 = (C216091) continuation;
            int i3 = c216091.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c216091.label = i3 - Integer.MIN_VALUE;
            } else {
                c216091 = new C216091(continuation);
            }
        }
        Object objAwait = c216091.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = c216091.label;
        try {
            switch (r5) {
                case 0:
                    ResultKt.throwOnFailure(objAwait);
                    arrayList = new ArrayList<>();
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this), null, null, new CommunityViewModel$loadFirstPagePost$responseD$1(this, l, i2, null), 3, null);
                    if (i2 == PostTabType.FIND_TAB.getType()) {
                        Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this), null, null, new CommunityViewModel$loadFirstPagePost$recommendUserD$1(this, null), 3, null);
                        c216091.L$0 = this;
                        c216091.L$1 = arrayList;
                        c216091.L$2 = deferredAsync$default;
                        c216091.L$3 = this;
                        c216091.I$0 = i2;
                        c216091.label = 1;
                        objAwait = deferredAsync$default2.await(c216091);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        communityViewModel2 = this;
                        communityViewModel3 = communityViewModel2;
                        communityViewModel2.recommendUser = (RecommendUserInfo) objAwait;
                        Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(communityViewModel3), null, null, new CommunityViewModel$loadFirstPagePost$bannerD$1(communityViewModel3, null), 3, null);
                        mutex = communityViewModel3.mutex;
                        c216091.L$0 = communityViewModel3;
                        c216091.L$1 = arrayList;
                        c216091.L$2 = deferredAsync$default;
                        c216091.L$3 = deferredAsync$default3;
                        c216091.L$4 = mutex;
                        c216091.I$0 = i2;
                        c216091.label = 2;
                        if (mutex.lock(null, c216091) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        communityViewModel4 = communityViewModel3;
                        list = arrayList;
                        deferred = deferredAsync$default;
                        deferred2 = deferredAsync$default3;
                        mutex2 = mutex;
                        communityViewModel4.bannerList.clear();
                        c216091.L$0 = communityViewModel4;
                        c216091.L$1 = list;
                        c216091.L$2 = deferred;
                        c216091.L$3 = mutex2;
                        c216091.L$4 = null;
                        c216091.I$0 = i2;
                        c216091.label = 3;
                        objAwait = deferred2.await(c216091);
                        if (objAwait != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        deferredAsync$default = deferred;
                        arrayList = list;
                        communityViewModel = communityViewModel4;
                        r5 = mutex2;
                        list3 = (List) objAwait;
                        if (list3 != null) {
                            Boxing.boxBoolean(communityViewModel.bannerList.addAll(list3));
                            break;
                        }
                        list2 = arrayList;
                        c216091.L$0 = communityViewModel;
                        c216091.L$1 = list2;
                        c216091.L$2 = null;
                        c216091.L$3 = null;
                        c216091.I$0 = i2;
                        c216091.label = 4;
                        objAwait = deferredAsync$default.await(c216091);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        communityViewModel5 = communityViewModel;
                        baseResponse = (BaseResponse) objAwait;
                        communityViewModel5.topCount = CommunityUtils.INSTANCE.getTopPostCount(baseResponse == null ? (FindPartnerResourceCode) baseResponse.getData() : null);
                        if (baseResponse != null || !baseResponse.getIsSuccessful()) {
                            communityViewModel5.innerPageCommunityInfo.postValue(new BaseResponse<>(baseResponse == null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
                            return Unit.INSTANCE;
                        }
                        FindPartnerResourceCode findPartnerResourceCode = (FindPartnerResourceCode) baseResponse.getData();
                        if (findPartnerResourceCode != null && (posts2 = findPartnerResourceCode.getPosts()) != null) {
                            for (PostInfo postInfo3 : posts2) {
                                if (postInfo3 != null && (vote = postInfo3.getVote()) != null) {
                                    vote.prepareVoteOptions();
                                }
                            }
                        }
                        KVPreferences kVPreferences = KVPreferences.INSTANCE;
                        CommunityUtils communityUtils = CommunityUtils.INSTANCE;
                        kVPreferences.put(communityUtils.getCategoryKey(Boxing.boxInt(i2)), JSON.toJSONString(baseResponse.getData()));
                        MutableLiveData<Boolean> mutableLiveData = communityViewModel5.hasFollow;
                        FindPartnerResourceCode findPartnerResourceCode2 = (FindPartnerResourceCode) baseResponse.getData();
                        mutableLiveData.postValue(Boxing.boxBoolean((findPartnerResourceCode2 == null || (hasFollow = findPartnerResourceCode2.getHasFollow()) == null) ? false : Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(hasFollow), Boxing.boxBoolean(true))));
                        FindPartnerResourceCode findPartnerResourceCode3 = (FindPartnerResourceCode) baseResponse.getData();
                        if (findPartnerResourceCode3 != null && (postList = communityUtils.getPostList(findPartnerResourceCode3)) != null) {
                            Boxing.boxBoolean(list2.addAll(postList));
                        }
                        FindPartnerResourceCode findPartnerResourceCode4 = (FindPartnerResourceCode) baseResponse.getData();
                        if (findPartnerResourceCode4 != null && (pageCursor = findPartnerResourceCode4.getPageCursor()) != null) {
                            communityViewModel5.curPageCursor = pageCursor;
                        }
                        FindPartnerResourceCode findPartnerResourceCode5 = (FindPartnerResourceCode) baseResponse.getData();
                        if (findPartnerResourceCode5 != null && (extra = findPartnerResourceCode5.getExtra()) != null) {
                            communityViewModel5.curPageExtra = extra;
                        }
                        FindPartnerResourceCode findPartnerResourceCode6 = (FindPartnerResourceCode) baseResponse.getData();
                        if (findPartnerResourceCode6 != null && (posts = findPartnerResourceCode6.getPosts()) != null) {
                            PostDetailHandler.INSTANCE.sendPostDetailMessage(posts);
                        }
                        it = list2.iterator();
                        c2160912 = c216091;
                        communityViewModel7 = communityViewModel5;
                        List<PostInfo> list6 = list2;
                        it2 = it;
                        list5 = list6;
                        while (it2.hasNext()) {
                            postInfo2 = (PostInfo) it2.next();
                            String strIsRealTop = postInfo2.isRealTop();
                            if (strIsRealTop != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boxing.boxBoolean(true))) {
                                String id2 = postInfo2.getId();
                                if (id2 != null && TopPostRetractManager.INSTANCE.isRetracted(id2)) {
                                    postInfo2.setRetract(true);
                                } else {
                                    String id3 = postInfo2.getId();
                                    if (id3 != null) {
                                        TopExposureManager topExposureManager = TopExposureManager.INSTANCE;
                                        c2160912.L$0 = communityViewModel7;
                                        c2160912.L$1 = list5;
                                        c2160912.L$2 = it2;
                                        c2160912.L$3 = postInfo2;
                                        c2160912.label = 5;
                                        Object objNeedExposureFold = topExposureManager.needExposureFold(id3, c2160912);
                                        if (objNeedExposureFold == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        list4 = list5;
                                        postInfo = postInfo2;
                                        CommunityViewModel communityViewModel8 = communityViewModel7;
                                        c216091 = c2160912;
                                        objAwait = objNeedExposureFold;
                                        communityViewModel6 = communityViewModel8;
                                        z = !((Boolean) objAwait).booleanValue();
                                        List<PostInfo> list7 = list4;
                                        postInfo2 = postInfo;
                                        it = it2;
                                        list2 = list7;
                                        if (z) {
                                            String id4 = postInfo2.getId();
                                            if ((id4 != null ? TopExposureManager.INSTANCE.getExposureCount(id4) : 0) >= communityViewModel6.exposureTimes) {
                                                String id5 = postInfo2.getId();
                                                if (id5 != null) {
                                                    TopPostRetractManager.INSTANCE.addRetractPost(id5);
                                                }
                                                postInfo2.setRetract(true);
                                            } else {
                                                String id6 = postInfo2.getId();
                                                if ((id6 != null ? TopExposureManager.INSTANCE.getExposureCount(id6) : 0) < communityViewModel6.exposureTimes && (id = postInfo2.getId()) != null) {
                                                    TopExposureManager topExposureManager2 = TopExposureManager.INSTANCE;
                                                    c216091.L$0 = communityViewModel6;
                                                    c216091.L$1 = list2;
                                                    c216091.L$2 = it;
                                                    c216091.L$3 = null;
                                                    c216091.label = 6;
                                                    if (topExposureManager2.addExposurePost(id, c216091) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    communityViewModel5 = communityViewModel6;
                                                    c2160912 = c216091;
                                                    communityViewModel7 = communityViewModel5;
                                                    List<PostInfo> list62 = list2;
                                                    it2 = it;
                                                    list5 = list62;
                                                    while (it2.hasNext()) {
                                                    }
                                                }
                                            }
                                        }
                                        c2160912 = c216091;
                                        communityViewModel7 = communityViewModel6;
                                        List<PostInfo> list622 = list2;
                                        it2 = it;
                                        list5 = list622;
                                        while (it2.hasNext()) {
                                        }
                                    } else {
                                        communityViewModel6 = communityViewModel7;
                                        c216091 = c2160912;
                                        z = false;
                                        list2 = list5;
                                        it = it2;
                                        if (z) {
                                        }
                                        c2160912 = c216091;
                                        communityViewModel7 = communityViewModel6;
                                        List<PostInfo> list6222 = list2;
                                        it2 = it;
                                        list5 = list6222;
                                        while (it2.hasNext()) {
                                        }
                                    }
                                }
                            }
                        }
                        if (!communityViewModel7.bannerList.isEmpty()) {
                            CommunityUtils.INSTANCE.setBannerCount(1);
                            list5.add(0, communityViewModel7.makeBannerList(communityViewModel7.bannerList));
                        } else {
                            CommunityUtils.INSTANCE.setBannerCount(0);
                        }
                        if (communityViewModel7.recommendUser != null) {
                            int size = list5.size();
                            InterestUserView.Companion companion = InterestUserView.INSTANCE;
                            if (size >= companion.getPOSITION() && (lBSPostAdapter = communityViewModel7.postAdapter) != null && !lBSPostAdapter.haveRecommendUser()) {
                                list5.add(companion.getPOSITION(), communityViewModel7.makeRecommendUserInfo(communityViewModel7.recommendUser));
                            }
                        }
                        main = Dispatchers.getMain();
                        c2161010 = communityViewModel7.new C2161010(list5, null);
                        c2160912.L$0 = communityViewModel7;
                        c2160912.L$1 = list5;
                        c2160912.L$2 = null;
                        c2160912.L$3 = null;
                        c2160912.label = 7;
                        if (BuildersKt.withContext(main, c2161010, c2160912) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        communityViewModel7.checkLoadState(list5, true);
                        return Unit.INSTANCE;
                    }
                    communityViewModel = this;
                    list2 = arrayList;
                    c216091.L$0 = communityViewModel;
                    c216091.L$1 = list2;
                    c216091.L$2 = null;
                    c216091.L$3 = null;
                    c216091.I$0 = i2;
                    c216091.label = 4;
                    objAwait = deferredAsync$default.await(c216091);
                    if (objAwait == coroutine_suspended) {
                    }
                    break;
                case 1:
                    i2 = c216091.I$0;
                    communityViewModel2 = (CommunityViewModel) c216091.L$3;
                    deferredAsync$default = (Deferred) c216091.L$2;
                    arrayList = (List) c216091.L$1;
                    communityViewModel3 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    communityViewModel2.recommendUser = (RecommendUserInfo) objAwait;
                    Deferred deferredAsync$default32 = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(communityViewModel3), null, null, new CommunityViewModel$loadFirstPagePost$bannerD$1(communityViewModel3, null), 3, null);
                    mutex = communityViewModel3.mutex;
                    c216091.L$0 = communityViewModel3;
                    c216091.L$1 = arrayList;
                    c216091.L$2 = deferredAsync$default;
                    c216091.L$3 = deferredAsync$default32;
                    c216091.L$4 = mutex;
                    c216091.I$0 = i2;
                    c216091.label = 2;
                    if (mutex.lock(null, c216091) != coroutine_suspended) {
                    }
                    break;
                case 2:
                    i2 = c216091.I$0;
                    Mutex mutex3 = (Mutex) c216091.L$4;
                    deferred2 = (Deferred) c216091.L$3;
                    deferred = (Deferred) c216091.L$2;
                    list = (List) c216091.L$1;
                    communityViewModel4 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    mutex2 = mutex3;
                    communityViewModel4.bannerList.clear();
                    c216091.L$0 = communityViewModel4;
                    c216091.L$1 = list;
                    c216091.L$2 = deferred;
                    c216091.L$3 = mutex2;
                    c216091.L$4 = null;
                    c216091.I$0 = i2;
                    c216091.label = 3;
                    objAwait = deferred2.await(c216091);
                    if (objAwait != coroutine_suspended) {
                    }
                    break;
                case 3:
                    i2 = c216091.I$0;
                    Mutex mutex4 = (Mutex) c216091.L$3;
                    deferredAsync$default = (Deferred) c216091.L$2;
                    arrayList = (List) c216091.L$1;
                    communityViewModel = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    r5 = mutex4;
                    list3 = (List) objAwait;
                    if (list3 != null) {
                    }
                    list2 = arrayList;
                    c216091.L$0 = communityViewModel;
                    c216091.L$1 = list2;
                    c216091.L$2 = null;
                    c216091.L$3 = null;
                    c216091.I$0 = i2;
                    c216091.label = 4;
                    objAwait = deferredAsync$default.await(c216091);
                    if (objAwait == coroutine_suspended) {
                    }
                    break;
                case 4:
                    i2 = c216091.I$0;
                    list2 = (List) c216091.L$1;
                    communityViewModel5 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    baseResponse = (BaseResponse) objAwait;
                    communityViewModel5.topCount = CommunityUtils.INSTANCE.getTopPostCount(baseResponse == null ? (FindPartnerResourceCode) baseResponse.getData() : null);
                    if (baseResponse != null) {
                        break;
                    }
                    communityViewModel5.innerPageCommunityInfo.postValue(new BaseResponse<>(baseResponse == null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
                    return Unit.INSTANCE;
                case 5:
                    postInfo = (PostInfo) c216091.L$3;
                    it2 = (Iterator) c216091.L$2;
                    list4 = (List) c216091.L$1;
                    communityViewModel6 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    if (!((Boolean) objAwait).booleanValue()) {
                    }
                    List<PostInfo> list72 = list4;
                    postInfo2 = postInfo;
                    it = it2;
                    list2 = list72;
                    if (z) {
                    }
                    c2160912 = c216091;
                    communityViewModel7 = communityViewModel6;
                    List<PostInfo> list62222 = list2;
                    it2 = it;
                    list5 = list62222;
                    while (it2.hasNext()) {
                    }
                    if (!communityViewModel7.bannerList.isEmpty()) {
                    }
                    if (communityViewModel7.recommendUser != null) {
                    }
                    main = Dispatchers.getMain();
                    c2161010 = communityViewModel7.new C2161010(list5, null);
                    c2160912.L$0 = communityViewModel7;
                    c2160912.L$1 = list5;
                    c2160912.L$2 = null;
                    c2160912.L$3 = null;
                    c2160912.label = 7;
                    if (BuildersKt.withContext(main, c2161010, c2160912) == coroutine_suspended) {
                    }
                    communityViewModel7.checkLoadState(list5, true);
                    return Unit.INSTANCE;
                case 6:
                    it = (Iterator) c216091.L$2;
                    list2 = (List) c216091.L$1;
                    communityViewModel5 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    c2160912 = c216091;
                    communityViewModel7 = communityViewModel5;
                    List<PostInfo> list622222 = list2;
                    it2 = it;
                    list5 = list622222;
                    while (it2.hasNext()) {
                    }
                    if (!communityViewModel7.bannerList.isEmpty()) {
                    }
                    if (communityViewModel7.recommendUser != null) {
                    }
                    main = Dispatchers.getMain();
                    c2161010 = communityViewModel7.new C2161010(list5, null);
                    c2160912.L$0 = communityViewModel7;
                    c2160912.L$1 = list5;
                    c2160912.L$2 = null;
                    c2160912.L$3 = null;
                    c2160912.label = 7;
                    if (BuildersKt.withContext(main, c2161010, c2160912) == coroutine_suspended) {
                    }
                    communityViewModel7.checkLoadState(list5, true);
                    return Unit.INSTANCE;
                case 7:
                    list5 = (List) c216091.L$1;
                    communityViewModel7 = (CommunityViewModel) c216091.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    communityViewModel7.checkLoadState(list5, true);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
            r5.unlock(null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePost$10 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePost$10", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C2161010 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PostInfo> $postList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2161010(List<PostInfo> list, Continuation<? super C2161010> continuation) {
            super(2, continuation);
            this.$postList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommunityViewModel.this.new C2161010(this.$postList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C2161010) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LBSPostAdapter lBSPostAdapter = CommunityViewModel.this.postAdapter;
                if (lBSPostAdapter != null) {
                    lBSPostAdapter.setStateViewEnable(true);
                }
                LBSPostAdapter lBSPostAdapter2 = CommunityViewModel.this.postAdapter;
                if (lBSPostAdapter2 == null) {
                    return null;
                }
                lBSPostAdapter2.submitList(this.$postList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMorePost(@Nullable Long l, int i, @NotNull Continuation<? super Unit> continuation) {
        C216141 c216141;
        CommunityViewModel communityViewModel;
        List<PostInfo> list;
        LBSPostAdapter lBSPostAdapter;
        LBSPostAdapter lBSPostAdapter2;
        List<PostInfo> items;
        String id;
        List<PostInfo> posts;
        String extra;
        String pageCursor;
        List<PostInfo> postList;
        List<PostInfo> posts2;
        PostInfo.Vote vote;
        if (continuation instanceof C216141) {
            c216141 = (C216141) continuation;
            int i2 = c216141.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c216141.label = i2 - Integer.MIN_VALUE;
            } else {
                c216141 = new C216141(continuation);
            }
        }
        C216141 c2161412 = c216141;
        Object obj = c2161412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2161412.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            int i4 = this.curPageNum;
            String str = this.curPageCursor;
            String str2 = this.curPageExtra;
            c2161412.L$0 = this;
            c2161412.L$1 = arrayList;
            c2161412.label = 1;
            Object communityPage = communityRepository.getCommunityPage(null, l, i4, 10, i, str, str2, c2161412);
            if (communityPage == coroutine_suspended) {
                return coroutine_suspended;
            }
            communityViewModel = this;
            obj = communityPage;
            list = arrayList;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c2161412.L$1;
            communityViewModel = (CommunityViewModel) c2161412.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            communityViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            return Unit.INSTANCE;
        }
        FindPartnerResourceCode findPartnerResourceCode = (FindPartnerResourceCode) baseResponse.getData();
        if (findPartnerResourceCode != null && (posts2 = findPartnerResourceCode.getPosts()) != null) {
            for (PostInfo postInfo : posts2) {
                if (postInfo != null && (vote = postInfo.getVote()) != null) {
                    vote.prepareVoteOptions();
                }
            }
        }
        FindPartnerResourceCode findPartnerResourceCode2 = (FindPartnerResourceCode) baseResponse.getData();
        if (findPartnerResourceCode2 != null && (postList = CommunityUtils.INSTANCE.getPostList(findPartnerResourceCode2)) != null) {
            Boxing.boxBoolean(list.addAll(postList));
        }
        FindPartnerResourceCode findPartnerResourceCode3 = (FindPartnerResourceCode) baseResponse.getData();
        if (findPartnerResourceCode3 != null && (pageCursor = findPartnerResourceCode3.getPageCursor()) != null) {
            communityViewModel.curPageCursor = pageCursor;
        }
        FindPartnerResourceCode findPartnerResourceCode4 = (FindPartnerResourceCode) baseResponse.getData();
        if (findPartnerResourceCode4 != null && (extra = findPartnerResourceCode4.getExtra()) != null) {
            communityViewModel.curPageExtra = extra;
        }
        FindPartnerResourceCode findPartnerResourceCode5 = (FindPartnerResourceCode) baseResponse.getData();
        if (findPartnerResourceCode5 != null && (posts = findPartnerResourceCode5.getPosts()) != null) {
            PostDetailHandler.INSTANCE.sendPostDetailMessage(posts);
        }
        for (PostInfo postInfo2 : list) {
            String strIsRealTop = postInfo2.isRealTop();
            if (strIsRealTop != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRealTop), Boxing.boxBoolean(true)) && (id = postInfo2.getId()) != null && TopPostRetractManager.INSTANCE.isRetracted(id)) {
                postInfo2.setRetract(true);
            }
        }
        LBSPostAdapter lBSPostAdapter3 = communityViewModel.postAdapter;
        if (lBSPostAdapter3 != null) {
            lBSPostAdapter3.addAll(list);
        }
        if (communityViewModel.recommendUser != null) {
            LBSPostAdapter lBSPostAdapter4 = communityViewModel.postAdapter;
            int size = (lBSPostAdapter4 == null || (items = lBSPostAdapter4.getItems()) == null) ? 0 : items.size();
            InterestUserView.Companion companion = InterestUserView.INSTANCE;
            if (size >= companion.getPOSITION() && (lBSPostAdapter = communityViewModel.postAdapter) != null && !lBSPostAdapter.haveRecommendUser() && (lBSPostAdapter2 = communityViewModel.postAdapter) != null) {
                lBSPostAdapter2.add(companion.getPOSITION(), communityViewModel.makeRecommendUserInfo(communityViewModel.recommendUser));
            }
        }
        checkLoadState$default(communityViewModel, list, false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void checkLoadState$default(CommunityViewModel communityViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        communityViewModel.checkLoadState(list, z);
    }

    private final void checkLoadState(List<PostInfo> postList, boolean reset) {
        int size;
        if (postList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : postList) {
                if (((PostInfo) obj).getRecommendUserInfo() == null) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (reset) {
            this.curPageNum = 1;
        }
        if (size == 0 && this.curPageNum == 1) {
            this.loadState.postValue(LoadState.None.INSTANCE);
        } else if (size < 10) {
            this.loadState.postValue(new LoadState.NotLoading(true));
        } else {
            this.curPageNum++;
            this.loadState.postValue(new LoadState.NotLoading(false));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.CommunityViewModel$loadRecommendCache$2 */
    /* JADX INFO: compiled from: CommunityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel$loadRecommendCache$2", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecommendUserInfo>, Object> {
        int label;

        public C216152(Continuation<? super C216152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216152(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super RecommendUserInfo> continuation) {
            return ((C216152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String str = (String) KVPreferences.INSTANCE.get("post_recommend_cache", "");
                if (!StringsKt__StringsJVMKt.isBlank(str)) {
                    return (RecommendUserInfo) JSON.parseObject(str, RecommendUserInfo.class);
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public final Object loadRecommendCache(Continuation<? super RecommendUserInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C216152(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRecommendUser(Continuation<? super RecommendUserInfo> continuation) {
        C216061 c216061;
        RecommendUserInfo recommendUserInfo;
        if (continuation instanceof C216061) {
            c216061 = (C216061) continuation;
            int i = c216061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216061.label = i - Integer.MIN_VALUE;
            } else {
                c216061 = new C216061(continuation);
            }
        }
        Object recommendUser$default = c216061.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recommendUser$default);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c216061.label = 1;
            recommendUser$default = CommunityRepository.getRecommendUser$default(communityRepository, null, c216061, 1, null);
            if (recommendUser$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(recommendUser$default);
        }
        BaseResponse baseResponse = (BaseResponse) recommendUser$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || (recommendUserInfo = (RecommendUserInfo) baseResponse.getData()) == null) {
            return null;
        }
        KVPreferences.INSTANCE.put("post_recommend_cache", JSON.toJSONString(recommendUserInfo));
        return recommendUserInfo;
    }

    public final void loadCommunityTabCache() {
        this.communityTabs.postValue(CommunityUtils.INSTANCE.getTabCache());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshCommunityTabs(@NotNull Continuation<? super Unit> continuation) {
        C216171 c216171;
        List<CommunityTabResourceCode.CommunityTabInfo> list;
        CommunityViewModel communityViewModel;
        List<CommunityTabResourceCode.ResourceFrame> resourceFrameList;
        CommunityTabResourceCode.ResourceFrame resourceFrame;
        CommunityTabResourceCode.CommunityTabs planData;
        if (continuation instanceof C216171) {
            c216171 = (C216171) continuation;
            int i = c216171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216171.label = i - Integer.MIN_VALUE;
            } else {
                c216171 = new C216171(continuation);
            }
        }
        Object obj = c216171.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(CommunityUtils.INSTANCE.getDefaultTabList());
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String resourceId = getResourceId();
            String tabFrameId = getTabFrameId();
            c216171.L$0 = this;
            c216171.L$1 = arrayList;
            c216171.label = 1;
            Object communityTabs = communityRepository.getCommunityTabs(resourceId, tabFrameId, c216171);
            if (communityTabs == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = communityTabs;
            communityViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c216171.L$1;
            communityViewModel = (CommunityViewModel) c216171.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            CommunityTabResourceCode communityTabResourceCode = (CommunityTabResourceCode) baseResponse.getData();
            List<CommunityTabResourceCode.CommunityTabInfo> communityTabs2 = null;
            List<CommunityTabResourceCode.ResourceFrame> resourceFrameList2 = communityTabResourceCode != null ? communityTabResourceCode.getResourceFrameList() : null;
            if (resourceFrameList2 != null && !resourceFrameList2.isEmpty()) {
                CommunityTabResourceCode communityTabResourceCode2 = (CommunityTabResourceCode) baseResponse.getData();
                if (communityTabResourceCode2 != null && (resourceFrameList = communityTabResourceCode2.getResourceFrameList()) != null && (resourceFrame = resourceFrameList.get(0)) != null && (planData = resourceFrame.getPlanData()) != null) {
                    communityTabs2 = planData.getCommunityTabs();
                }
                List<CommunityTabResourceCode.CommunityTabInfo> list2 = communityTabs2;
                if (list2 != null && !list2.isEmpty()) {
                    list.addAll(CollectionsKt___CollectionsKt.filterNotNull(communityTabs2));
                    communityViewModel.communityTabs.postValue(list);
                    KVPreferences.INSTANCE.put("community_tab_cache", JSON.toJSONString(baseResponse.getData()));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPartnerSquareBackground(@NotNull Continuation<? super Unit> continuation) {
        C216041 c216041;
        CommunityViewModel communityViewModel;
        List<PartnerSquareBgResourceCode.PartnerSquareBgFrame> resourceFrameList;
        PartnerSquareBgResourceCode.PartnerSquareBgFrame partnerSquareBgFrame;
        PartnerSquareBgResourceCode.PartnerSquareBackground planData;
        if (continuation instanceof C216041) {
            c216041 = (C216041) continuation;
            int i = c216041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216041.label = i - Integer.MIN_VALUE;
            } else {
                c216041 = new C216041(continuation);
            }
        }
        Object partnerSquareBackground = c216041.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(partnerSquareBackground);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String resourceId = getResourceId();
            String backgroundFrameId = getBackgroundFrameId();
            String campusId = SchoolUtils.INSTANCE.getCampusId();
            if (campusId == null) {
                campusId = BiddingConst.ADN_ID.OTHER;
            }
            c216041.L$0 = this;
            c216041.label = 1;
            partnerSquareBackground = communityRepository.getPartnerSquareBackground(resourceId, backgroundFrameId, campusId, c216041);
            if (partnerSquareBackground == coroutine_suspended) {
                return coroutine_suspended;
            }
            communityViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            communityViewModel = (CommunityViewModel) c216041.L$0;
            ResultKt.throwOnFailure(partnerSquareBackground);
        }
        BaseResponse baseResponse = (BaseResponse) partnerSquareBackground;
        if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            PartnerSquareBgResourceCode partnerSquareBgResourceCode = (PartnerSquareBgResourceCode) baseResponse.getData();
            List<PartnerSquareBgResourceCode.PartnerSquareBgFrame> resourceFrameList2 = partnerSquareBgResourceCode != null ? partnerSquareBgResourceCode.getResourceFrameList() : null;
            if (resourceFrameList2 != null && !resourceFrameList2.isEmpty()) {
                PartnerSquareBgResourceCode partnerSquareBgResourceCode2 = (PartnerSquareBgResourceCode) baseResponse.getData();
                List<PartnerSquareBgResourceCode.BackgroundInfo> background = (partnerSquareBgResourceCode2 == null || (resourceFrameList = partnerSquareBgResourceCode2.getResourceFrameList()) == null || (partnerSquareBgFrame = resourceFrameList.get(0)) == null || (planData = partnerSquareBgFrame.getPlanData()) == null) ? null : planData.getBackground();
                List<PartnerSquareBgResourceCode.BackgroundInfo> list = background;
                if (list != null && !list.isEmpty()) {
                    MutableLiveData<String> mutableLiveData = communityViewModel.partnerSquareBackground;
                    PartnerSquareBgResourceCode.BackgroundInfo backgroundInfo = background.get(0);
                    mutableLiveData.postValue(backgroundInfo != null ? backgroundInfo.getUrl() : null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPartnerSquareBanner(@NotNull Continuation<? super List<PartnerSquareBannerResourceCode.BannerInfo>> continuation) {
        C216051 c216051;
        CommunityViewModel communityViewModel;
        List<PartnerSquareBannerResourceCode.PartnerSquareBannerFrame> resourceFrameList;
        PartnerSquareBannerResourceCode.PartnerSquareBannerFrame partnerSquareBannerFrame;
        PartnerSquareBannerResourceCode.PartnerSquareBanner planData;
        if (continuation instanceof C216051) {
            c216051 = (C216051) continuation;
            int i = c216051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216051.label = i - Integer.MIN_VALUE;
            } else {
                c216051 = new C216051(continuation);
            }
        }
        Object partnerSquareBanner = c216051.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c216051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(partnerSquareBanner);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            String resourceId = getResourceId();
            String bannerFrameId = getBannerFrameId();
            String campusId = SchoolUtils.INSTANCE.getCampusId();
            if (campusId == null) {
                campusId = BiddingConst.ADN_ID.OTHER;
            }
            c216051.L$0 = this;
            c216051.label = 1;
            partnerSquareBanner = communityRepository.getPartnerSquareBanner(resourceId, bannerFrameId, campusId, c216051);
            if (partnerSquareBanner == coroutine_suspended) {
                return coroutine_suspended;
            }
            communityViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            communityViewModel = (CommunityViewModel) c216051.L$0;
            ResultKt.throwOnFailure(partnerSquareBanner);
        }
        BaseResponse baseResponse = (BaseResponse) partnerSquareBanner;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || baseResponse.getData() == null) {
            return null;
        }
        PartnerSquareBannerResourceCode partnerSquareBannerResourceCode = (PartnerSquareBannerResourceCode) baseResponse.getData();
        List<PartnerSquareBannerResourceCode.PartnerSquareBannerFrame> resourceFrameList2 = partnerSquareBannerResourceCode != null ? partnerSquareBannerResourceCode.getResourceFrameList() : null;
        if (resourceFrameList2 == null || resourceFrameList2.isEmpty()) {
            return null;
        }
        PartnerSquareBannerResourceCode partnerSquareBannerResourceCode2 = (PartnerSquareBannerResourceCode) baseResponse.getData();
        List<PartnerSquareBannerResourceCode.BannerInfo> banner = (partnerSquareBannerResourceCode2 == null || (resourceFrameList = partnerSquareBannerResourceCode2.getResourceFrameList()) == null || (partnerSquareBannerFrame = resourceFrameList.get(0)) == null || (planData = partnerSquareBannerFrame.getPlanData()) == null) ? null : planData.getBanner();
        List<PartnerSquareBannerResourceCode.BannerInfo> list = banner;
        if (list != null && !list.isEmpty()) {
            communityViewModel.bannerCount = 1;
            return CollectionsKt___CollectionsKt.filterNotNull(banner);
        }
        communityViewModel.bannerCount = 0;
        return null;
    }

    public final PostInfo makeRecommendUserInfo(RecommendUserInfo recommendUser) {
        PostInfo postInfoEmpty = PostInfo.INSTANCE.empty();
        postInfoEmpty.setRecommendUserInfo(recommendUser);
        return postInfoEmpty;
    }

    public final PostInfo makeBannerList(List<PartnerSquareBannerResourceCode.BannerInfo> bannerList) {
        PostInfo postInfoEmpty = PostInfo.INSTANCE.empty();
        postInfoEmpty.setBannerList(bannerList);
        return postInfoEmpty;
    }

    public final void updateStudentAuthInfo() {
        UserCenter.INSTANCE.updateCommunityAuthInfo();
    }
}
