package com.tmall.campus.home.commodity;

import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.nativead.api.NativeAd;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.home.api.MainRepository;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommodityPagingSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001@B=\u0012\u0006\u0010!\u001a\u00020\u0018\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0018\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020%\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J%\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@¢\u0006\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\"R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u00108\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00103R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/CommodityPagingSource;", "Landroidx/paging/PagingSource;", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "Landroidx/paging/PagingState;", "state", "getRefreshKey", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "Landroidx/paging/PagingSource$LoadParams;", "params", "Landroidx/paging/PagingSource$LoadResult;", MUSEvent.ON_LOAD, "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "", "listener", "setPageSizeListener", "(Lkotlin/jvm/functions/Function1;)V", "", "commodityInfoList", "rearrangeCommodityAd", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "programList", "addProgramAdToCommodityList", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "operateList", "addOperateAdToCommodityList", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/anythink/nativead/api/NativeAd;", "getTakuBannerData", "pageId", "Ljava/lang/String;", "channelType", "searchKeyword", "Lkotlinx/coroutines/flow/StateFlow;", "totalItemsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/tmall/campus/home/commodity/CommodityMapper;", "commodityMapper$delegate", "Lkotlin/Lazy;", "getCommodityMapper", "()Lcom/tmall/campus/home/commodity/CommodityMapper;", "commodityMapper", "pageSizeListener", "Lkotlin/jvm/functions/Function1;", "isAdLoop", "Z", "loopInterVal", "I", "adResourceCount", "Ljava/lang/Integer;", "defaultChannel", "lastAdEndCount", "totalItems", "Lkotlinx/coroutines/Job;", "totalItemsJob", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/CoroutineScope;)V", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommodityPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityPagingSource.kt\ncom/tmall/campus/home/commodity/CommodityPagingSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1#2:267\n1#2:278\n1#2:299\n1603#3,9:268\n1855#3:277\n1856#3:279\n1612#3:280\n1045#3:281\n1549#3:282\n1620#3,3:283\n1864#3,3:286\n1603#3,9:289\n1855#3:298\n1856#3:300\n1612#3:301\n1045#3:302\n1549#3:303\n1620#3,3:304\n1855#3,2:307\n*S KotlinDebug\n*F\n+ 1 CommodityPagingSource.kt\ncom/tmall/campus/home/commodity/CommodityPagingSource\n*L\n189#1:278\n220#1:299\n189#1:268,9\n189#1:277\n189#1:279\n189#1:280\n194#1:281\n195#1:282\n195#1:283,3\n201#1:286,3\n220#1:289,9\n220#1:298\n220#1:300\n220#1:301\n225#1:302\n226#1:303\n226#1:304,3\n228#1:307,2\n*E\n"})
public final class CommodityPagingSource extends PagingSource<Integer, CommodityInfo> {

    @Nullable
    public final Integer adResourceCount;

    @Nullable
    public final String channelType;

    /* JADX INFO: renamed from: commodityMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commodityMapper;

    @Nullable
    public final String defaultChannel;
    public final boolean isAdLoop;
    public int lastAdEndCount;
    public final int loopInterVal;

    @NotNull
    public final String pageId;

    @Nullable
    public Function1<? super Boolean, Unit> pageSizeListener;

    @Nullable
    public final String searchKeyword;
    public int totalItems;

    @NotNull
    public final StateFlow<Integer> totalItemsFlow;

    @NotNull
    public final Job totalItemsJob;

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.CommodityPagingSource$addProgramAdToCommodityList$1 */
    /* JADX INFO: compiled from: CommodityPagingSource.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.CommodityPagingSource", m86453f = "CommodityPagingSource.kt", m86454i = {0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY}, m86456m = "addProgramAdToCommodityList", m86457n = {"commodityInfoList", "resultList", "startIndex"}, m86458s = {"L$0", "L$1", "I$0"})
    public static final class C222411 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C222411(Continuation<? super C222411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommodityPagingSource.this.addProgramAdToCommodityList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.CommodityPagingSource$load$1 */
    /* JADX INFO: compiled from: CommodityPagingSource.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.CommodityPagingSource", m86453f = "CommodityPagingSource.kt", m86454i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, m86455l = {98, 109, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED}, m86456m = MUSEvent.ON_LOAD, m86457n = {"this", "operatingCommodityList", "recommendAdCommodityInfo", "preKey", "pageIndex", "this", "recommendAdCommodityInfo", "preKey", "nextKey", "commodityInfoList", "preKey", "nextKey", "commodityInfoList"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    public static final class C222431 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C222431(Continuation<? super C222431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommodityPagingSource.this.load(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.CommodityPagingSource$rearrangeCommodityAd$1 */
    /* JADX INFO: compiled from: CommodityPagingSource.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.CommodityPagingSource", m86453f = "CommodityPagingSource.kt", m86454i = {}, m86455l = {177}, m86456m = "rearrangeCommodityAd", m86457n = {}, m86458s = {})
    public static final class C222441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C222441(Continuation<? super C222441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommodityPagingSource.this.rearrangeCommodityAd(null, this);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.paging.PagingSource
    @Nullable
    public Integer getRefreshKey(@NotNull PagingState<Integer, CommodityInfo> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return null;
    }

    public CommodityPagingSource(@NotNull String pageId, @Nullable String str, @Nullable String str2, @NotNull StateFlow<Integer> totalItemsFlow, @NotNull CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(totalItemsFlow, "totalItemsFlow");
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.pageId = pageId;
        this.channelType = str;
        this.searchKeyword = str2;
        this.totalItemsFlow = totalItemsFlow;
        this.commodityMapper = LazyKt__LazyJVMKt.lazy(new Function0<CommodityMapper>() { // from class: com.tmall.campus.home.commodity.CommodityPagingSource$commodityMapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CommodityMapper invoke() {
                return new CommodityMapper();
            }
        });
        CommodityUtils commodityUtils = CommodityUtils.INSTANCE;
        this.isAdLoop = commodityUtils.isInListAdLoop();
        this.loopInterVal = commodityUtils.getAdInterval();
        this.adResourceCount = commodityUtils.getResourceCount();
        this.defaultChannel = commodityUtils.getFirstFeedsChannel();
        this.lastAdEndCount = -1;
        this.totalItemsJob = BuildersKt__Builders_commonKt.launch$default(viewModelScope, null, null, new CommodityPagingSource$totalItemsJob$1(this, null), 3, null);
    }

    public final CommodityMapper getCommodityMapper() {
        return (CommodityMapper) this.commodityMapper.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f0 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:14:0x003d, B:93:0x0215, B:21:0x0061, B:84:0x01f0, B:85:0x01f3, B:87:0x01f7, B:24:0x0078, B:57:0x0171, B:59:0x0175, B:61:0x017b, B:63:0x0181, B:65:0x0194, B:67:0x019c, B:69:0x01af, B:72:0x01b9, B:76:0x01c7, B:78:0x01d1, B:79:0x01d6, B:88:0x01ff, B:96:0x021f, B:100:0x022c, B:102:0x0233, B:104:0x023e, B:105:0x0241, B:107:0x0245, B:108:0x024c, B:110:0x0255, B:112:0x0259, B:113:0x0260, B:115:0x026a, B:53:0x0136), top: B:121:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f7 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:14:0x003d, B:93:0x0215, B:21:0x0061, B:84:0x01f0, B:85:0x01f3, B:87:0x01f7, B:24:0x0078, B:57:0x0171, B:59:0x0175, B:61:0x017b, B:63:0x0181, B:65:0x0194, B:67:0x019c, B:69:0x01af, B:72:0x01b9, B:76:0x01c7, B:78:0x01d1, B:79:0x01d6, B:88:0x01ff, B:96:0x021f, B:100:0x022c, B:102:0x0233, B:104:0x023e, B:105:0x0241, B:107:0x0245, B:108:0x024c, B:110:0x0255, B:112:0x0259, B:113:0x0260, B:115:0x026a, B:53:0x0136), top: B:121:0x0029 }] */
    @Override // androidx.paging.PagingSource
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object load(@NotNull PagingSource.LoadParams<Integer> loadParams, @NotNull Continuation<? super PagingSource.LoadResult<Integer, CommodityInfo>> continuation) {
        C222431 c222431;
        CommodityInfo commodityAd;
        boolean z;
        CommodityPagingSource commodityPagingSource;
        CommodityInfo commodityInfo;
        Integer num;
        List<CommodityInfo> list;
        int i;
        Function1<? super Boolean, Unit> function1;
        Integer num2;
        List<CommodityInfo> list2;
        Integer num3;
        CommodityInfo commodityInfo2;
        CommodityPagingSource commodityPagingSource2;
        Integer num4;
        Function1<? super Boolean, Unit> function12;
        if (continuation instanceof C222431) {
            c222431 = (C222431) continuation;
            int i2 = c222431.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c222431.label = i2 - Integer.MIN_VALUE;
            } else {
                c222431 = new C222431(continuation);
            }
        }
        Object obj = c222431.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c222431.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                Integer key = loadParams.getKey();
                int iIntValue = key != null ? key.intValue() : 2;
                int loadSize = loadParams.getLoadSize();
                CampusInfo campusInfo = SchoolUtils.INSTANCE.parseCampusInfo((String) KVPreferences.INSTANCE.get("campus", ""));
                String id = campusInfo != null ? campusInfo.getId() : null;
                List<CommodityInfo> listResolveOperationCommodity = Intrinsics.areEqual(this.channelType, this.defaultChannel) ? CommodityUtils.INSTANCE.resolveOperationCommodity() : CollectionsKt__CollectionsKt.emptyList();
                if (Intrinsics.areEqual(this.channelType, this.defaultChannel)) {
                    CommodityUtils commodityUtils = CommodityUtils.INSTANCE;
                    String moduleName = HomeModuleType.TYPE_RECOMMEND_AD.getModuleName();
                    Intrinsics.checkNotNull(moduleName);
                    commodityAd = commodityUtils.getCommodityAd(moduleName, AdNode.RECOMMAND.getNode(), (16 & 4) != 0 ? null : null, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
                } else {
                    commodityAd = null;
                }
                Integer numBoxInt = iIntValue == 2 ? null : Boxing.boxInt(iIntValue - 1);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pageNum", iIntValue);
                jSONObject.put("pageSize", loadSize);
                jSONObject.put("campusId", id);
                jSONObject.put("platform", "android");
                jSONObject.put("clientVersion", AppInfo.INSTANCE.getAppVersionName());
                String str = this.channelType;
                if (str != null) {
                    jSONObject.put("channelType", str);
                }
                String str2 = this.searchKeyword;
                if (str2 != null) {
                    jSONObject.put("searchKeyword", str2);
                }
                if (iIntValue >= 2) {
                    MainRepository mainRepository = MainRepository.INSTANCE;
                    String str3 = this.pageId;
                    String string = jSONObject.toString();
                    c222431.L$0 = this;
                    c222431.L$1 = listResolveOperationCommodity;
                    c222431.L$2 = commodityAd;
                    c222431.L$3 = numBoxInt;
                    c222431.I$0 = iIntValue;
                    c222431.label = 1;
                    Integer num5 = numBoxInt;
                    CommodityInfo commodityInfo3 = commodityAd;
                    z = true;
                    Object mainPageFramework = mainRepository.getMainPageFramework(str3, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, string, c222431);
                    if (mainPageFramework == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    commodityPagingSource = this;
                    commodityInfo = commodityInfo3;
                    num = num5;
                    list = listResolveOperationCommodity;
                    i = iIntValue;
                    obj = mainPageFramework;
                }
                return new PagingSource.LoadResult.Error(new ResponseException());
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) c222431.L$2;
                    num3 = (Integer) c222431.L$1;
                    num2 = (Integer) c222431.L$0;
                    ResultKt.throwOnFailure(obj);
                    num4 = num2;
                    return new PagingSource.LoadResult.Page(list2, num4, num3);
                }
                list2 = (List) c222431.L$4;
                num3 = (Integer) c222431.L$3;
                num4 = (Integer) c222431.L$2;
                commodityInfo2 = (CommodityInfo) c222431.L$1;
                commodityPagingSource2 = (CommodityPagingSource) c222431.L$0;
                ResultKt.throwOnFailure(obj);
                if (commodityInfo2 != null) {
                    list2.add(0, commodityInfo2);
                }
                function12 = commodityPagingSource2.pageSizeListener;
                if (function12 != null) {
                    function12.invoke(Boxing.boxBoolean(false));
                }
                return new PagingSource.LoadResult.Page(list2, num4, num3);
            }
            i = c222431.I$0;
            num = (Integer) c222431.L$3;
            commodityInfo = (CommodityInfo) c222431.L$2;
            list = (List) c222431.L$1;
            commodityPagingSource = (CommodityPagingSource) c222431.L$0;
            ResultKt.throwOnFailure(obj);
            z = true;
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null) {
                if (baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
                    CommodityMapper commodityMapper = commodityPagingSource.getCommodityMapper();
                    Object data = baseResponse.getData();
                    Intrinsics.checkNotNull(data);
                    List list3 = (List) BaseMapper.transform$default(commodityMapper, data, 0, 2, null);
                    List<CommodityInfo> mutableList = list3 != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list3) : null;
                    CommodityMapper commodityMapper2 = commodityPagingSource.getCommodityMapper();
                    Object data2 = baseResponse.getData();
                    Intrinsics.checkNotNull(data2);
                    Integer numBoxInt2 = commodityMapper2.hasNextPage((MainPageInfo) data2) ? Boxing.boxInt(i + 1) : null;
                    if (mutableList == null || (mutableList.isEmpty() ^ z) != z) {
                        if (i != 2 || ((list == null || (list.isEmpty() ^ z) != z) && commodityInfo == null)) {
                            if (i == 2 && (function1 = commodityPagingSource.pageSizeListener) != null) {
                                function1.invoke(Boxing.boxBoolean(z));
                            }
                            return new PagingSource.LoadResult.Page(CollectionsKt__CollectionsKt.emptyList(), num, null);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (list != null) {
                            Boxing.boxBoolean(arrayList.addAll(list));
                        }
                        if (commodityInfo != null) {
                            arrayList.add(0, commodityInfo);
                        }
                        Function1<? super Boolean, Unit> function13 = commodityPagingSource.pageSizeListener;
                        if (function13 != null) {
                            function13.invoke(Boxing.boxBoolean(false));
                        }
                        return new PagingSource.LoadResult.Page(arrayList, null, null);
                    }
                    if (i == 2) {
                        if (list != null && (list.isEmpty() ^ z) == z) {
                            mutableList.addAll(0, list);
                        }
                        c222431.L$0 = commodityPagingSource;
                        c222431.L$1 = commodityInfo;
                        c222431.L$2 = num;
                        c222431.L$3 = numBoxInt2;
                        c222431.L$4 = mutableList;
                        c222431.label = 2;
                        if (commodityPagingSource.rearrangeCommodityAd(mutableList, c222431) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        commodityInfo2 = commodityInfo;
                        commodityPagingSource2 = commodityPagingSource;
                        list2 = mutableList;
                        num4 = num;
                        num3 = numBoxInt2;
                        if (commodityInfo2 != null) {
                        }
                        function12 = commodityPagingSource2.pageSizeListener;
                        if (function12 != null) {
                        }
                        return new PagingSource.LoadResult.Page(list2, num4, num3);
                    }
                    c222431.L$0 = num;
                    c222431.L$1 = numBoxInt2;
                    c222431.L$2 = mutableList;
                    c222431.L$3 = null;
                    c222431.label = 3;
                    if (commodityPagingSource.rearrangeCommodityAd(mutableList, c222431) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    num2 = num;
                    list2 = mutableList;
                    num3 = numBoxInt2;
                    num4 = num2;
                    return new PagingSource.LoadResult.Page(list2, num4, num3);
                }
                return new PagingSource.LoadResult.Error(new ResponseException());
            }
            return new PagingSource.LoadResult.Error(new ResponseException());
        } catch (Exception e) {
            return new PagingSource.LoadResult.Error(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object rearrangeCommodityAd(List<CommodityInfo> list, Continuation<? super Unit> continuation) {
        C222441 c222441;
        if (continuation instanceof C222441) {
            c222441 = (C222441) continuation;
            int i = c222441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222441.label = i - Integer.MIN_VALUE;
            } else {
                c222441 = new C222441(continuation);
            }
        }
        Object obj = c222441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222441.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.channelType, this.defaultChannel)) {
                    return Unit.INSTANCE;
                }
                CommodityUtils commodityUtils = CommodityUtils.INSTANCE;
                List<String> adLocation = commodityUtils.getAdLocation(AdNode.INLIST.getNode());
                List<String> adLocation2 = commodityUtils.getAdLocation(AdConfigNode.INDEX_ITEM.getProgramNode());
                addOperateAdToCommodityList(list, adLocation);
                c222441.label = 1;
                if (addProgramAdToCommodityList(list, adLocation2, c222441) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addProgramAdToCommodityList(List<CommodityInfo> list, List<String> list2, Continuation<? super Unit> continuation) {
        C222411 c222411;
        int i;
        List<CommodityInfo> list3;
        List<String> list4;
        List list5;
        int i2;
        if (continuation instanceof C222411) {
            c222411 = (C222411) continuation;
            int i3 = c222411.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c222411.label = i3 - Integer.MIN_VALUE;
            } else {
                c222411 = new C222411(continuation);
            }
        }
        Object obj = c222411.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c222411.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                int i5 = this.totalItems;
                int size = list.size() + i5;
                ArrayList arrayList = new ArrayList();
                for (String str : list2) {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(str, "_", (String) null, 2, (Object) null));
                    Pair pair = (intOrNull == null || !RangesKt___RangesKt.until(i5, size).contains(intOrNull.intValue())) ? null : new Pair(str, intOrNull);
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tmall.campus.home.commodity.CommodityPagingSource$addProgramAdToCommodityList$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t).getSecond(), (Integer) ((Pair) t2).getSecond());
                    }
                });
                List<String> arrayList2 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) ((Pair) it.next()).getFirst());
                }
                c222411.L$0 = list;
                c222411.L$1 = arrayList2;
                c222411.I$0 = i5;
                c222411.label = 1;
                Object takuBannerData = getTakuBannerData(arrayList2, c222411);
                if (takuBannerData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i5;
                obj = takuBannerData;
                list3 = list;
                list4 = arrayList2;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c222411.I$0;
                list4 = (List) c222411.L$1;
                list3 = (List) c222411.L$0;
                ResultKt.throwOnFailure(obj);
            }
            list5 = (List) obj;
            i2 = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Object obj2 : CollectionsKt___CollectionsKt.take(list4, Math.min(list4.size(), list5.size()))) {
            int i6 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj2;
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(str2, "_", (String) null, 2, (Object) null));
            if (intOrNull2 == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = intOrNull2.intValue();
            int i7 = (iIntValue - i) - 1;
            if (i7 <= 0) {
                i7 = 0;
            }
            String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(str2, "_", (String) null, 2, (Object) null);
            CommodityUtils commodityUtils = CommodityUtils.INSTANCE;
            String moduleName = HomeModuleType.TYPE_INLIST_AD.getModuleName();
            Intrinsics.checkNotNull(moduleName);
            CommodityInfo commodityAd = commodityUtils.getCommodityAd(moduleName, strSubstringBeforeLast$default, AdConfigNode.INDEX_ITEM.getProgramNode(), Boxing.boxInt(iIntValue), (NativeAd) list5.get(i2));
            if (commodityAd != null) {
                list3.add(i7, commodityAd);
            }
            i2 = i6;
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void addOperateAdToCommodityList(List<CommodityInfo> commodityInfoList, List<String> operateList) {
        try {
            int i = this.totalItems;
            int size = commodityInfoList.size() + i;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = operateList.iterator();
            while (true) {
                Pair pair = null;
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(str, "_", (String) null, 2, (Object) null));
                if (intOrNull != null && RangesKt___RangesKt.until(i, size).contains(intOrNull.intValue())) {
                    pair = new Pair(str, intOrNull);
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tmall.campus.home.commodity.CommodityPagingSource$addOperateAdToCommodityList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t).getSecond(), (Integer) ((Pair) t2).getSecond());
                }
            });
            ArrayList<String> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it2 = listSortedWith.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Pair) it2.next()).getFirst());
            }
            for (String str2 : arrayList2) {
                Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(str2, "_", (String) null, 2, (Object) null));
                if (intOrNull2 == null) {
                    return;
                }
                int iIntValue = (intOrNull2.intValue() - i) - 1;
                if (iIntValue <= 0) {
                    iIntValue = 0;
                }
                String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(str2, "_", (String) null, 2, (Object) null);
                CommodityUtils commodityUtils = CommodityUtils.INSTANCE;
                String moduleName = HomeModuleType.TYPE_INLIST_AD.getModuleName();
                Intrinsics.checkNotNull(moduleName);
                CommodityInfo commodityAd = commodityUtils.getCommodityAd(moduleName, strSubstringBeforeLast$default, (16 & 4) != 0 ? null : AdConfigNode.INDEX_ITEM.getProgramNode(), (16 & 8) != 0 ? null : intOrNull2, (16 & 16) != 0 ? null : null);
                if (commodityAd != null) {
                    commodityInfoList.add(iIntValue, commodityAd);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.CommodityPagingSource$getTakuBannerData$2 */
    /* JADX INFO: compiled from: CommodityPagingSource.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/anythink/nativead/api/NativeAd;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.CommodityPagingSource$getTakuBannerData$2", m86453f = "CommodityPagingSource.kt", m86454i = {}, m86455l = {256}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCommodityPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityPagingSource.kt\ncom/tmall/campus/home/commodity/CommodityPagingSource$getTakuBannerData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1549#2:267\n1620#2,3:268\n*S KotlinDebug\n*F\n+ 1 CommodityPagingSource.kt\ncom/tmall/campus/home/commodity/CommodityPagingSource$getTakuBannerData$2\n*L\n251#1:267\n251#1:268,3\n*E\n"})
    public static final class C222422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends NativeAd>>, Object> {
        final /* synthetic */ List<String> $programList;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222422(List<String> list, Continuation<? super C222422> continuation) {
            super(2, continuation);
            this.$programList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C222422 c222422 = new C222422(this.$programList, continuation);
            c222422.L$0 = obj;
            return c222422;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<? extends NativeAd>> continuation) {
            return ((C222422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                String adid$default = CampusAd.getAdid$default(null, AdConfigNode.INDEX_ITEM.getProgramNode(), null, null, 13, null);
                if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default) || this.$programList.isEmpty()) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                IntRange intRange = new IntRange(1, this.$programList.size());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    ((IntIterator) it).nextInt();
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1(null), 3, null));
                }
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull((List) obj);
            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.INDEX_ITEM.getProgramNode(), null, 2, null);
            return listFilterNotNull;
        }
    }

    public final Object getTakuBannerData(List<String> list, Continuation<? super List<? extends NativeAd>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C222422(list, null), continuation);
    }

    public final void setPageSizeListener(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.pageSizeListener = listener;
    }
}
