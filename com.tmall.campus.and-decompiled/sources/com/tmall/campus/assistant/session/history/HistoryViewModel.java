package com.tmall.campus.assistant.session.history;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.session.AISessionRepository;
import com.tmall.campus.assistant.session.apiservice.AISessionInfo;
import com.tmall.campus.assistant.session.bean.AIChatConversationResponse;
import com.tmall.campus.assistant.session.bean.SessionDeleteResponse;
import com.tmall.campus.assistant.session.event.SessionDeleteEvent;
import com.tmall.campus.assistant.session.history.bean.HistoryItem;
import com.tmall.campus.assistant.session.history.bean.HistoryListItem;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.utils.ToastUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b/\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020$8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010(R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0$8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0$8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "", "refresh", "", "loadHistoryList", "(Z)V", "loadMoreHistoryList", "()V", "onClearAllHistory", "", ChannelProtocol.SessionId, "deleteSession", "(Ljava/lang/String;)V", "clearAllSessions", "deleteId", "onDeleteHistoryItem", "timeStr", "formatTime", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "items", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "groupHistoryItems", "(Ljava/util/List;)Ljava/util/List;", "dateKey", "", "currentYear", "", "parseDateFromKey", "(Ljava/lang/String;I)J", "currentPageCursor", "Ljava/lang/String;", "hasMoreData", "Z", "Landroidx/lifecycle/MutableLiveData;", "historyListData", "Landroidx/lifecycle/MutableLiveData;", "getHistoryListData", "()Landroidx/lifecycle/MutableLiveData;", "isLoading", ErrorMessageInfo.KEY, "getErrorMessage", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "<init>", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,308:1\n1054#2:309\n1855#2:310\n1856#2:319\n1855#2:320\n1855#2,2:321\n1856#2:323\n1#3:311\n372#4,7:312\n*S KotlinDebug\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel\n*L\n210#1:309\n215#1:310\n215#1:319\n251#1:320\n255#1:321,2\n251#1:323\n234#1:312,7\n*E\n"})
public final class HistoryViewModel extends ViewModel {

    @Nullable
    public String currentPageCursor;
    public boolean hasMoreData = true;

    @NotNull
    public final MutableLiveData<List<HistoryListItem>> historyListData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<HistoryListItem>> getHistoryListData() {
        return this.historyListData;
    }

    @NotNull
    public final MutableLiveData<Boolean> isLoading() {
        return this.isLoading;
    }

    @NotNull
    public final MutableLiveData<String> getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    public final void loadHistoryList(boolean refresh) {
        if (refresh) {
            this.currentPageCursor = null;
            this.hasMoreData = true;
        }
        this.isLoading.postValue(Boolean.TRUE);
        if (!refresh) {
            this.loadState.postValue(LoadState.Loading.INSTANCE);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C214141(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryViewModel$loadHistoryList$1 */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryViewModel$loadHistoryList$1", m86453f = "HistoryViewModel.kt", m86454i = {}, m86455l = {47}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel$loadHistoryList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1549#2:309\n1620#2,3:310\n*S KotlinDebug\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel$loadHistoryList$1\n*L\n50#1:309\n50#1:310,3\n*E\n"})
    public static final class C214141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214141(Continuation<? super C214141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryViewModel.this.new C214141(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object conversationList;
            String message;
            String message2;
            List listEmptyList;
            ArrayList<AISessionInfo> list;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        AISessionRepository aISessionRepository = AISessionRepository.INSTANCE;
                        String str = HistoryViewModel.this.currentPageCursor;
                        this.label = 1;
                        conversationList = aISessionRepository.getConversationList(str, this);
                        if (conversationList == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        conversationList = obj;
                    }
                    BaseResponse baseResponse = (BaseResponse) conversationList;
                    if (baseResponse != null && baseResponse.getIsSuccessful()) {
                        AIChatConversationResponse aIChatConversationResponse = (AIChatConversationResponse) baseResponse.getData();
                        if (aIChatConversationResponse == null || (list = aIChatConversationResponse.getList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<AISessionInfo> list2 = listEmptyList;
                        HistoryViewModel historyViewModel = HistoryViewModel.this;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (AISessionInfo aISessionInfo : list2) {
                            String sessionId = aISessionInfo.getSessionId();
                            if (sessionId == null) {
                                sessionId = "";
                            }
                            String str2 = sessionId;
                            String title = aISessionInfo.getTitle();
                            if (title == null) {
                                title = "未知对话";
                            }
                            String str3 = title;
                            String time = historyViewModel.formatTime(aISessionInfo.getLastMessageTime());
                            Long lastMessageTimestamp = aISessionInfo.getLastMessageTimestamp();
                            arrayList.add(new HistoryItem(str2, str3, time, lastMessageTimestamp != null ? lastMessageTimestamp.longValue() : 0L, aISessionInfo, 0, 32, null));
                        }
                        HistoryViewModel.this.getHistoryListData().postValue(HistoryViewModel.this.groupHistoryItems(arrayList));
                        HistoryViewModel historyViewModel2 = HistoryViewModel.this;
                        AIChatConversationResponse aIChatConversationResponse2 = (AIChatConversationResponse) baseResponse.getData();
                        historyViewModel2.currentPageCursor = aIChatConversationResponse2 != null ? aIChatConversationResponse2.getPageCursor() : null;
                        HistoryViewModel historyViewModel3 = HistoryViewModel.this;
                        String str4 = historyViewModel3.currentPageCursor;
                        historyViewModel3.hasMoreData = (str4 == null || str4.length() == 0 || !(listEmptyList.isEmpty() ^ true)) ? false : true;
                        HistoryViewModel.this.getLoadState().postValue(new LoadState.NotLoading(true ^ HistoryViewModel.this.hasMoreData));
                    } else {
                        MutableLiveData<String> errorMessage = HistoryViewModel.this.getErrorMessage();
                        String str5 = "加载失败";
                        if (baseResponse == null || (message = baseResponse.getMessage()) == null) {
                            message = "加载失败";
                        }
                        errorMessage.postValue(message);
                        MutableLiveData<LoadState> loadState = HistoryViewModel.this.getLoadState();
                        if (baseResponse != null && (message2 = baseResponse.getMessage()) != null) {
                            str5 = message2;
                        }
                        loadState.postValue(new LoadState.Error(new Exception(str5)));
                    }
                } catch (Exception e) {
                    HistoryViewModel.this.getErrorMessage().postValue("网络错误: " + e.getMessage());
                    HistoryViewModel.this.getLoadState().postValue(new LoadState.Error(e));
                }
                return Unit.INSTANCE;
            } finally {
                HistoryViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
            }
        }
    }

    public final void loadMoreHistoryList() {
        if (!this.hasMoreData || Intrinsics.areEqual(this.isLoading.getValue(), Boolean.TRUE)) {
            return;
        }
        this.loadState.postValue(LoadState.Loading.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C214151(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryViewModel$loadMoreHistoryList$1 */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryViewModel$loadMoreHistoryList$1", m86453f = "HistoryViewModel.kt", m86454i = {}, m86455l = {94}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel$loadMoreHistoryList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1549#2:309\n1620#2,3:310\n1855#2,2:313\n*S KotlinDebug\n*F\n+ 1 HistoryViewModel.kt\ncom/tmall/campus/assistant/session/history/HistoryViewModel$loadMoreHistoryList$1\n*L\n97#1:309\n97#1:310,3\n112#1:313,2\n*E\n"})
    public static final class C214151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214151(Continuation<? super C214151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryViewModel.this.new C214151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object conversationList;
            String message;
            List listEmptyList;
            Iterable<HistoryListItem> arrayList;
            ArrayList<AISessionInfo> list;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AISessionRepository aISessionRepository = AISessionRepository.INSTANCE;
                    String str = HistoryViewModel.this.currentPageCursor;
                    this.label = 1;
                    conversationList = aISessionRepository.getConversationList(str, this);
                    if (conversationList == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    conversationList = obj;
                }
                BaseResponse baseResponse = (BaseResponse) conversationList;
                if (baseResponse != null && baseResponse.getIsSuccessful()) {
                    AIChatConversationResponse aIChatConversationResponse = (AIChatConversationResponse) baseResponse.getData();
                    if (aIChatConversationResponse == null || (list = aIChatConversationResponse.getList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<AISessionInfo> list2 = listEmptyList;
                    HistoryViewModel historyViewModel = HistoryViewModel.this;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (AISessionInfo aISessionInfo : list2) {
                        String sessionId = aISessionInfo.getSessionId();
                        if (sessionId == null) {
                            sessionId = "";
                        }
                        String str2 = sessionId;
                        String title = aISessionInfo.getTitle();
                        if (title == null) {
                            title = "未知对话";
                        }
                        String str3 = title;
                        String time = historyViewModel.formatTime(aISessionInfo.getLastMessageTime());
                        Long lastMessageTimestamp = aISessionInfo.getLastMessageTimestamp();
                        arrayList2.add(new HistoryItem(str2, str3, time, lastMessageTimestamp != null ? lastMessageTimestamp.longValue() : 0L, aISessionInfo, 0, 32, null));
                    }
                    List<HistoryListItem> value = HistoryViewModel.this.getHistoryListData().getValue();
                    if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (HistoryListItem historyListItem : arrayList) {
                        if (historyListItem instanceof HistoryListItem.Item) {
                            arrayList3.add(((HistoryListItem.Item) historyListItem).getHistoryItem());
                        }
                    }
                    arrayList3.addAll(arrayList2);
                    HistoryViewModel.this.getHistoryListData().postValue(HistoryViewModel.this.groupHistoryItems(arrayList3));
                    HistoryViewModel historyViewModel2 = HistoryViewModel.this;
                    AIChatConversationResponse aIChatConversationResponse2 = (AIChatConversationResponse) baseResponse.getData();
                    historyViewModel2.currentPageCursor = aIChatConversationResponse2 != null ? aIChatConversationResponse2.getPageCursor() : null;
                    HistoryViewModel historyViewModel3 = HistoryViewModel.this;
                    String str4 = historyViewModel3.currentPageCursor;
                    boolean z = false;
                    if (str4 != null && str4.length() != 0 && (!listEmptyList.isEmpty())) {
                        z = true;
                    }
                    historyViewModel3.hasMoreData = z;
                    HistoryViewModel.this.getLoadState().postValue(new LoadState.NotLoading(true ^ HistoryViewModel.this.hasMoreData));
                } else {
                    MutableLiveData<LoadState> loadState = HistoryViewModel.this.getLoadState();
                    if (baseResponse == null || (message = baseResponse.getMessage()) == null) {
                        message = "加载更多失败";
                    }
                    loadState.postValue(new LoadState.Error(new Exception(message)));
                }
            } catch (Exception e) {
                HistoryViewModel.this.getLoadState().postValue(new LoadState.Error(e));
            }
            return Unit.INSTANCE;
        }
    }

    public final void onDeleteHistoryItem(String deleteId) {
        List<HistoryListItem> mutableList;
        Object next;
        List<HistoryListItem> value = this.historyListData.getValue();
        if (value == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            return;
        }
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            HistoryListItem historyListItem = (HistoryListItem) next;
            if ((historyListItem instanceof HistoryListItem.Item) && Intrinsics.areEqual(((HistoryListItem.Item) historyListItem).getHistoryItem().getId(), deleteId)) {
                break;
            }
        }
        HistoryListItem historyListItem2 = (HistoryListItem) next;
        if (historyListItem2 != null) {
            mutableList.remove(historyListItem2);
            this.historyListData.postValue(mutableList);
        }
    }

    public final void onClearAllHistory() {
        this.historyListData.postValue(CollectionsKt__CollectionsKt.emptyList());
    }

    public final String formatTime(String timeStr) {
        if (timeStr == null || timeStr.length() == 0) {
            return "";
        }
        try {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(timeStr);
            if (longOrNull == null) {
                return timeStr;
            }
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(longOrNull.longValue()));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return timeStr;
        }
    }

    public final List<HistoryListItem> groupHistoryItems(List<HistoryItem> items) {
        String str;
        if (items.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        final int i = calendar.get(1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        List<HistoryItem> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(items, new Comparator() { // from class: com.tmall.campus.assistant.session.history.HistoryViewModel$groupHistoryItems$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((HistoryItem) t2).getTimestamp()), Long.valueOf(((HistoryItem) t).getTimestamp()));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (HistoryItem historyItem : listSortedWith) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(historyItem.getTimestamp());
            if (historyItem.getTimestamp() >= timeInMillis) {
                str = "今天";
            } else {
                int i2 = calendar2.get(1);
                int i3 = calendar2.get(2) + 1;
                int i4 = calendar2.get(5);
                if (i2 == i) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str = String.format("%02d月%02d日", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    str = String.format("%d年%02d月%02d日", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
            }
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(historyItem);
        }
        Set setKeySet = linkedHashMap.keySet();
        final Function2<String, String, Integer> function2 = new Function2<String, String, Integer>() { // from class: com.tmall.campus.assistant.session.history.HistoryViewModel$groupHistoryItems$sortedDateKeys$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Integer mo86887invoke(String str2, String str3) {
                int iCompare;
                if (Intrinsics.areEqual(str2, "今天")) {
                    iCompare = -1;
                } else if (Intrinsics.areEqual(str3, "今天")) {
                    iCompare = 1;
                } else {
                    HistoryViewModel historyViewModel = this.this$0;
                    Intrinsics.checkNotNull(str2);
                    long dateFromKey = historyViewModel.parseDateFromKey(str2, i);
                    HistoryViewModel historyViewModel2 = this.this$0;
                    Intrinsics.checkNotNull(str3);
                    iCompare = Intrinsics.compare(historyViewModel2.parseDateFromKey(str3, i), dateFromKey);
                }
                return Integer.valueOf(iCompare);
            }
        };
        for (String str2 : CollectionsKt___CollectionsKt.sortedWith(setKeySet, new Comparator() { // from class: com.tmall.campus.assistant.session.history.HistoryViewModel$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return HistoryViewModel.groupHistoryItems$lambda$6(function2, obj, obj2);
            }
        })) {
            List list = (List) linkedHashMap.get(str2);
            if (list != null && (!list.isEmpty())) {
                arrayList.add(new HistoryListItem.Header(str2));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new HistoryListItem.Item((HistoryItem) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static final int groupHistoryItems$lambda$6(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.mo86887invoke(obj, obj2)).intValue();
    }

    public final long parseDateFromKey(String dateKey, int currentYear) {
        try {
            Calendar calendar = Calendar.getInstance();
            if (StringsKt__StringsKt.contains$default((CharSequence) dateKey, (CharSequence) "年", false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(dateKey, "年", "-", false, 4, (Object) null), "月", "-", false, 4, (Object) null), "日", "", false, 4, (Object) null), new String[]{"-"}, false, 0, 6, (Object) null);
                calendar.set(Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1)) - 1, Integer.parseInt((String) listSplit$default.get(2)), 0, 0, 0);
            } else {
                calendar.set(currentYear, Integer.parseInt((String) r0.get(0)) - 1, Integer.parseInt((String) StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(dateKey, "月", "-", false, 4, (Object) null), "日", "", false, 4, (Object) null), new String[]{"-"}, false, 0, 6, (Object) null).get(1)), 0, 0, 0);
            }
            return calendar.getTimeInMillis();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryViewModel$deleteSession$1 */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryViewModel$deleteSession$1", m86453f = "HistoryViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ HistoryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214131(String str, HistoryViewModel historyViewModel, Continuation<? super C214131> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.this$0 = historyViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214131(this.$sessionId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SessionDeleteResponse sessionDeleteResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISessionRepository aISessionRepository = AISessionRepository.INSTANCE;
                String str = this.$sessionId;
                this.label = 1;
                obj = aISessionRepository.deleteSession(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            boolean zAreEqual = (baseResponse == null || (sessionDeleteResponse = (SessionDeleteResponse) baseResponse.getData()) == null) ? false : Intrinsics.areEqual(sessionDeleteResponse.getSuccess(), Boxing.boxBoolean(true));
            if (zAreEqual) {
                this.this$0.onDeleteHistoryItem(this.$sessionId);
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new SessionDeleteEvent(true, this.$sessionId), false, false, 4, null);
            }
            ToastUtils.showToast$default(zAreEqual ? "删除成功" : "删除失败", 0, 2, null);
            return Unit.INSTANCE;
        }
    }

    public final void deleteSession(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C214131(sessionId, this, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryViewModel$clearAllSessions$1 */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryViewModel$clearAllSessions$1", m86453f = "HistoryViewModel.kt", m86454i = {}, m86455l = {299}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214121(Continuation<? super C214121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryViewModel.this.new C214121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SessionDeleteResponse sessionDeleteResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISessionRepository aISessionRepository = AISessionRepository.INSTANCE;
                this.label = 1;
                obj = aISessionRepository.clearSession(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            boolean zAreEqual = (baseResponse == null || (sessionDeleteResponse = (SessionDeleteResponse) baseResponse.getData()) == null) ? false : Intrinsics.areEqual(sessionDeleteResponse.getSuccess(), Boxing.boxBoolean(true));
            if (zAreEqual) {
                HistoryViewModel.this.onClearAllHistory();
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new SessionDeleteEvent(true, null), false, false, 4, null);
            }
            ToastUtils.showToast$default(zAreEqual ? "清空成功" : "清空失败", 0, 2, null);
            return Unit.INSTANCE;
        }
    }

    public final void clearAllSessions() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C214121(null), 2, null);
    }
}
