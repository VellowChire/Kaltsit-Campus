package com.tmall.campus.ainote;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.tmall.campus.ainote.CreateTaskResult;
import com.tmall.campus.ainote.api.AINoteApiService;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.AINoteListResponse;
import com.tmall.campus.ainote.bean.NoteCourseResponse;
import com.tmall.campus.ainote.bean.NoteTransTask;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\bL\u0010MJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0015\u0010\fJ$\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00102\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0002\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u0004\u0018\u00010\u00102\b\u0010/\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102R%\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010#04038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000209038\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R0\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0)2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR#\u0010K\u001a\n F*\u0004\u0018\u00010E0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/ainote/AINoteViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/tmall/campus/ainote/NoteListAdapter;", "adapter", "", "setPostAdapter", "(Lcom/tmall/campus/ainote/NoteListAdapter;)V", "", "tab", "", "course", "getNoteList", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "hasNoteCache", "(I)Z", "", "noteId", "audioDurationMs", "removeNoteFromCache", "(IJJ)V", "loadMoreNoteList", "type", "homepageHavanaId", "loadCourseData", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupName", "Lcom/tmall/campus/ainote/CreateTaskResult;", "createTransTask", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "existingNoteId", "forceCreateTransTask", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNoteListCache", "(I)V", "Lcom/tmall/campus/ainote/bean/AINoteListResponse;", "data", "saveNoteListCache", "(ILcom/tmall/campus/ainote/bean/AINoteListResponse;)V", "getCacheKey", "(I)Ljava/lang/String;", "", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "list", DXBindingXConstant.RESET, "checkLoadState", "(Ljava/util/List;Z)V", "errorCode", "message", "parseStreamingExistNoteId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "noteListInfo", "Landroidx/lifecycle/MutableLiveData;", "getNoteListInfo", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "<set-?>", "courseData", "Ljava/util/List;", "getCourseData", "()Ljava/util/List;", "curPageNum", "I", "noteListAdapter", "Lcom/tmall/campus/ainote/NoteListAdapter;", "Lcom/tmall/campus/ainote/api/AINoteApiService;", "kotlin.jvm.PlatformType", "apiService$delegate", "Lkotlin/Lazy;", "getApiService", "()Lcom/tmall/campus/ainote/api/AINoteApiService;", "apiService", "<init>", "()V", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAINoteViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AINoteViewModel.kt\ncom/tmall/campus/ainote/AINoteViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n766#2:230\n857#2,2:231\n766#2:233\n857#2,2:234\n*S KotlinDebug\n*F\n+ 1 AINoteViewModel.kt\ncom/tmall/campus/ainote/AINoteViewModel\n*L\n140#1:230\n140#1:231,2\n191#1:233\n191#1:234,2\n*E\n"})
public final class AINoteViewModel extends ViewModel {

    @Nullable
    public NoteListAdapter noteListAdapter;

    @NotNull
    public final MutableLiveData<BaseResponse<AINoteListResponse>> noteListInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    @NotNull
    public List<String> courseData = CollectionsKt__CollectionsKt.emptyList();
    public int curPageNum = 1;

    /* JADX INFO: renamed from: apiService$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy apiService = LazyKt__LazyJVMKt.lazy(new Function0<AINoteApiService>() { // from class: com.tmall.campus.ainote.AINoteViewModel$apiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AINoteApiService invoke() {
            return (AINoteApiService) APICenter.get().create(AINoteApiService.class);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$createTransTask$1 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel", m86453f = "AINoteViewModel.kt", m86454i = {0, 0, 0, 1, 1}, m86455l = {199, 212}, m86456m = "createTransTask", m86457n = {"this", "groupName", "attempt", "this", "groupName"}, m86458s = {"L$0", "L$1", "I$2", "L$0", "L$1"})
    public static final class C211521 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C211521(Continuation<? super C211521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AINoteViewModel.this.createTransTask(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$forceCreateTransTask$1 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel", m86453f = "AINoteViewModel.kt", m86454i = {0, 0}, m86455l = {219, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM}, m86456m = "forceCreateTransTask", m86457n = {"this", "groupName"}, m86458s = {"L$0", "L$1"})
    public static final class C211531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C211531(Continuation<? super C211531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AINoteViewModel.this.forceCreateTransTask(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$getNoteList$1 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel", m86453f = "AINoteViewModel.kt", m86454i = {0, 0, 0, 1, 1, 1, 1, 1}, m86455l = {72, 78}, m86456m = "getNoteList", m86457n = {"this", "course", "tab", "this", "course", "response", "list", "tab"}, m86458s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    public static final class C211541 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C211541(Continuation<? super C211541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AINoteViewModel.this.getNoteList(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$loadCourseData$1 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel", m86453f = "AINoteViewModel.kt", m86454i = {0}, m86455l = {187}, m86456m = "loadCourseData", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C211561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C211561(Continuation<? super C211561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AINoteViewModel.this.loadCourseData(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$loadMoreNoteList$1 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel", m86453f = "AINoteViewModel.kt", m86454i = {0}, m86455l = {155}, m86456m = "loadMoreNoteList", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C211571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C211571(Continuation<? super C211571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AINoteViewModel.this.loadMoreNoteList(0, null, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<AINoteListResponse>> getNoteListInfo() {
        return this.noteListInfo;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    @NotNull
    public final List<String> getCourseData() {
        return this.courseData;
    }

    public final AINoteApiService getApiService() {
        return (AINoteApiService) this.apiService.getValue();
    }

    public final void setPostAdapter(@NotNull NoteListAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.noteListAdapter = adapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getNoteList(int i, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C211541 c211541;
        AINoteViewModel aINoteViewModel;
        String str2;
        AINoteViewModel aINoteViewModel2;
        List<AINoteItem> list;
        BaseResponse baseResponse;
        List<AINoteItem> list2;
        if (continuation instanceof C211541) {
            c211541 = (C211541) continuation;
            int i2 = c211541.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c211541.label = i2 - Integer.MIN_VALUE;
            } else {
                c211541 = new C211541(continuation);
            }
        }
        Object aINoteList = c211541.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c211541.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(aINoteList);
            if (str == null) {
                loadNoteListCache(i);
            }
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c211541.L$0 = this;
            c211541.L$1 = str;
            c211541.I$0 = i;
            c211541.label = 1;
            aINoteList = aINoteRepository.getAINoteList(i, str, 1, 10, c211541);
            if (aINoteList == coroutine_suspended) {
                return coroutine_suspended;
            }
            aINoteViewModel = this;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c211541.I$0;
                list = (List) c211541.L$3;
                baseResponse = (BaseResponse) c211541.L$2;
                str2 = (String) c211541.L$1;
                aINoteViewModel2 = (AINoteViewModel) c211541.L$0;
                ResultKt.throwOnFailure(aINoteList);
                if (str2 == null) {
                    aINoteViewModel2.saveNoteListCache(i, (AINoteListResponse) baseResponse.getData());
                }
                aINoteViewModel2.noteListInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
                aINoteViewModel2.checkLoadState(list, true);
                return Unit.INSTANCE;
            }
            i = c211541.I$0;
            str = (String) c211541.L$1;
            aINoteViewModel = (AINoteViewModel) c211541.L$0;
            ResultKt.throwOnFailure(aINoteList);
        }
        BaseResponse baseResponse2 = (BaseResponse) aINoteList;
        if (baseResponse2 == null || !baseResponse2.getIsSuccessful()) {
            aINoteViewModel.noteListInfo.postValue(new BaseResponse<>(baseResponse2 != null ? baseResponse2.getCode() : null, baseResponse2 != null ? baseResponse2.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        AINoteListResponse aINoteListResponse = (AINoteListResponse) baseResponse2.getData();
        List<AINoteItem> listFilterNotNull = (aINoteListResponse == null || (list2 = aINoteListResponse.getList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(list2);
        if (listFilterNotNull == null) {
            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C211552 c211552 = aINoteViewModel.new C211552(listFilterNotNull, null);
        c211541.L$0 = aINoteViewModel;
        c211541.L$1 = str;
        c211541.L$2 = baseResponse2;
        c211541.L$3 = listFilterNotNull;
        c211541.I$0 = i;
        c211541.label = 2;
        if (BuildersKt.withContext(main, c211552, c211541) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        aINoteViewModel2 = aINoteViewModel;
        list = listFilterNotNull;
        baseResponse = baseResponse2;
        if (str2 == null) {
        }
        aINoteViewModel2.noteListInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, baseResponse.getMessage(), baseResponse.getData(), false, 8, null));
        aINoteViewModel2.checkLoadState(list, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteViewModel$getNoteList$2 */
    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel$getNoteList$2", m86453f = "AINoteViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AINoteItem> $list;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211552(List<AINoteItem> list, Continuation<? super C211552> continuation) {
            super(2, continuation);
            this.$list = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteViewModel.this.new C211552(this.$list, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NoteListAdapter noteListAdapter = AINoteViewModel.this.noteListAdapter;
                if (noteListAdapter != null) {
                    noteListAdapter.setStateViewEnable(true);
                }
                NoteListAdapter noteListAdapter2 = AINoteViewModel.this.noteListAdapter;
                if (noteListAdapter2 == null) {
                    return null;
                }
                noteListAdapter2.submitList(this.$list);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean hasNoteCache(int tab) {
        List<AINoteItem> list;
        String str = (String) KVPreferences.INSTANCE.get(getCacheKey(tab), "");
        if (StringsKt__StringsJVMKt.isBlank(str)) {
            return false;
        }
        try {
            AINoteListResponse aINoteListResponse = (AINoteListResponse) JSON.parseObject(str, AINoteListResponse.class);
            List listFilterNotNull = (aINoteListResponse == null || (list = aINoteListResponse.getList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(list);
            if (listFilterNotNull == null) {
                listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
            }
            return !listFilterNotNull.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void loadNoteListCache(int tab) {
        AINoteListResponse aINoteListResponse;
        String str = (String) KVPreferences.INSTANCE.get(getCacheKey(tab), "");
        if (StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            aINoteListResponse = (AINoteListResponse) JSON.parseObject(str, AINoteListResponse.class);
        } catch (Exception unused) {
            aINoteListResponse = null;
        }
        if (aINoteListResponse == null) {
            return;
        }
        List<AINoteItem> list = aINoteListResponse.getList();
        List<AINoteItem> listFilterNotNull = list != null ? CollectionsKt___CollectionsKt.filterNotNull(list) : null;
        if (listFilterNotNull == null) {
            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listFilterNotNull.isEmpty()) {
            return;
        }
        NoteListAdapter noteListAdapter = this.noteListAdapter;
        if (noteListAdapter != null) {
            noteListAdapter.setStateViewEnable(true);
        }
        NoteListAdapter noteListAdapter2 = this.noteListAdapter;
        if (noteListAdapter2 != null) {
            noteListAdapter2.submitList(listFilterNotNull);
        }
        this.noteListInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, aINoteListResponse, false, 8, null));
        checkLoadState(listFilterNotNull, true);
    }

    public final void saveNoteListCache(int tab, AINoteListResponse data) {
        if (data == null) {
            return;
        }
        KVPreferences.INSTANCE.put(getCacheKey(tab), JSON.toJSONString(data));
    }

    public final String getCacheKey(int tab) {
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        if (uIDSync == null) {
            uIDSync = "";
        }
        return "ai_note_list_cache_" + uIDSync + '_' + tab;
    }

    public final void removeNoteFromCache(int tab, long noteId, long audioDurationMs) {
        ArrayList arrayList;
        Long totalDurationMs;
        String myNoteCount;
        Integer intOrNull;
        List listFilterNotNull;
        String str = (String) KVPreferences.INSTANCE.get(getCacheKey(tab), "");
        if (StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            AINoteListResponse aINoteListResponse = (AINoteListResponse) JSON.parseObject(str, AINoteListResponse.class);
            if (aINoteListResponse == null) {
                return;
            }
            List<AINoteItem> list = aINoteListResponse.getList();
            if (list == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listFilterNotNull) {
                    Long noteId2 = ((AINoteItem) obj).getNoteId();
                    if (noteId2 == null || noteId2.longValue() != noteId) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            AINoteListResponse.MyNoteInfo stats = aINoteListResponse.getStats();
            int iIntValue = (stats == null || (myNoteCount = stats.getMyNoteCount()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(myNoteCount)) == null) ? 0 : intOrNull.intValue();
            AINoteListResponse.MyNoteInfo stats2 = aINoteListResponse.getStats();
            KVPreferences.INSTANCE.put(getCacheKey(tab), JSON.toJSONString(AINoteListResponse.copy$default(aINoteListResponse, null, new AINoteListResponse.MyNoteInfo(String.valueOf(RangesKt___RangesKt.coerceAtLeast(iIntValue - 1, 0)), Long.valueOf(RangesKt___RangesKt.coerceAtLeast(((stats2 == null || (totalDurationMs = stats2.getTotalDurationMs()) == null) ? 0L : totalDurationMs.longValue()) - audioDurationMs, 0L))), arrayList, 1, null)));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMoreNoteList(int i, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C211571 c211571;
        AINoteViewModel aINoteViewModel;
        List<AINoteItem> list;
        if (continuation instanceof C211571) {
            c211571 = (C211571) continuation;
            int i2 = c211571.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c211571.label = i2 - Integer.MIN_VALUE;
            } else {
                c211571 = new C211571(continuation);
            }
        }
        C211571 c2115712 = c211571;
        Object aINoteList = c2115712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2115712.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(aINoteList);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            int i4 = this.curPageNum;
            c2115712.L$0 = this;
            c2115712.label = 1;
            aINoteList = aINoteRepository.getAINoteList(i, str, i4, 10, c2115712);
            if (aINoteList == coroutine_suspended) {
                return coroutine_suspended;
            }
            aINoteViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aINoteViewModel = (AINoteViewModel) c2115712.L$0;
            ResultKt.throwOnFailure(aINoteList);
        }
        BaseResponse baseResponse = (BaseResponse) aINoteList;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            aINoteViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            return Unit.INSTANCE;
        }
        AINoteListResponse aINoteListResponse = (AINoteListResponse) baseResponse.getData();
        List listFilterNotNull = (aINoteListResponse == null || (list = aINoteListResponse.getList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(list);
        if (listFilterNotNull == null) {
            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
        }
        NoteListAdapter noteListAdapter = aINoteViewModel.noteListAdapter;
        if (noteListAdapter != null) {
            noteListAdapter.addAll(listFilterNotNull);
        }
        checkLoadState$default(aINoteViewModel, listFilterNotNull, false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void checkLoadState$default(AINoteViewModel aINoteViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        aINoteViewModel.checkLoadState(list, z);
    }

    public final void checkLoadState(List<AINoteItem> list, boolean reset) {
        if (reset) {
            this.curPageNum = 1;
        }
        if (list.isEmpty() && this.curPageNum == 1) {
            this.loadState.postValue(LoadState.None.INSTANCE);
        } else if (list.size() < 10) {
            this.loadState.postValue(new LoadState.NotLoading(true));
        } else {
            this.curPageNum++;
            this.loadState.postValue(new LoadState.NotLoading(false));
        }
    }

    public static /* synthetic */ Object loadCourseData$default(AINoteViewModel aINoteViewModel, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return aINoteViewModel.loadCourseData(str, str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCourseData(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super Unit> continuation) {
        C211561 c211561;
        AINoteViewModel aINoteViewModel;
        List<String> listEmptyList;
        List<String> courses;
        List listFilterNotNull;
        if (continuation instanceof C211561) {
            c211561 = (C211561) continuation;
            int i = c211561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c211561.label = i - Integer.MIN_VALUE;
            } else {
                c211561 = new C211561(continuation);
            }
        }
        Object allNoteCourses = c211561.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c211561.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allNoteCourses);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c211561.L$0 = this;
            c211561.label = 1;
            allNoteCourses = aINoteRepository.getAllNoteCourses(str, str2, c211561);
            if (allNoteCourses == coroutine_suspended) {
                return coroutine_suspended;
            }
            aINoteViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aINoteViewModel = (AINoteViewModel) c211561.L$0;
            ResultKt.throwOnFailure(allNoteCourses);
        }
        BaseResponse baseResponse = (BaseResponse) allNoteCourses;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            return Unit.INSTANCE;
        }
        NoteCourseResponse noteCourseResponse = (NoteCourseResponse) baseResponse.getData();
        if (noteCourseResponse == null || (courses = noteCourseResponse.getCourses()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(courses)) == null) {
            listEmptyList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (!StringsKt__StringsJVMKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            listEmptyList = CollectionsKt___CollectionsKt.distinct(arrayList);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        aINoteViewModel.courseData = listEmptyList;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d5 -> B:51:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00de -> B:53:0x00df). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createTransTask(@Nullable String str, @NotNull Continuation<? super CreateTaskResult> continuation) {
        C211521 c211521;
        AINoteViewModel aINoteViewModel;
        int i;
        String str2;
        int i2;
        String str3;
        int i3;
        ResponseException e;
        Long streamingExistNoteId;
        NoteTransTask noteTransTask;
        String meetingJoinUrl;
        String noteId;
        if (continuation instanceof C211521) {
            c211521 = (C211521) continuation;
            int i4 = c211521.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c211521.label = i4 - Integer.MIN_VALUE;
            } else {
                c211521 = new C211521(continuation);
            }
        }
        Object obj = c211521.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c211521.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            aINoteViewModel = this;
            i = 3;
            str2 = str;
            i2 = 0;
            if (i2 >= i) {
            }
        } else if (i5 == 1) {
            i2 = c211521.I$2;
            i3 = c211521.I$1;
            i = c211521.I$0;
            str3 = (String) c211521.L$1;
            aINoteViewModel = (AINoteViewModel) c211521.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (ResponseException e2) {
                e = e2;
                streamingExistNoteId = aINoteViewModel.parseStreamingExistNoteId(e.code(), e.message());
                if (streamingExistNoteId != null) {
                }
                if (i2 >= 2) {
                }
            }
            noteTransTask = (NoteTransTask) obj;
            if (noteTransTask != null) {
                return new CreateTaskResult.Success(noteTransTask);
            }
            if (i2 >= 2) {
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = c211521.I$1;
            int i7 = c211521.I$0;
            String str4 = (String) c211521.L$1;
            AINoteViewModel aINoteViewModel2 = (AINoteViewModel) c211521.L$0;
            ResultKt.throwOnFailure(obj);
            str2 = str4;
            aINoteViewModel = aINoteViewModel2;
            i = i7;
            i3 = i6;
            i2 = i3 + 1;
            if (i2 >= i) {
                try {
                } catch (ResponseException e3) {
                    str3 = str2;
                    e = e3;
                    i3 = i2;
                    streamingExistNoteId = aINoteViewModel.parseStreamingExistNoteId(e.code(), e.message());
                    if (streamingExistNoteId != null) {
                        return new CreateTaskResult.StreamingExist(streamingExistNoteId.longValue());
                    }
                    if (i2 >= 2) {
                    }
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AINoteViewModel$createTransTask$2$task$1 aINoteViewModel$createTransTask$2$task$1 = new AINoteViewModel$createTransTask$2$task$1(aINoteViewModel, str2, null);
                c211521.L$0 = aINoteViewModel;
                c211521.L$1 = str2;
                c211521.I$0 = i;
                c211521.I$1 = i2;
                c211521.I$2 = i2;
                c211521.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, aINoteViewModel$createTransTask$2$task$1, c211521);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                obj = objWithContext;
                i3 = i2;
                noteTransTask = (NoteTransTask) obj;
                if (noteTransTask != null && (meetingJoinUrl = noteTransTask.getMeetingJoinUrl()) != null && meetingJoinUrl.length() != 0 && (noteId = noteTransTask.getNoteId()) != null && noteId.length() != 0) {
                    return new CreateTaskResult.Success(noteTransTask);
                }
                if (i2 >= 2) {
                    c211521.L$0 = aINoteViewModel;
                    c211521.L$1 = str3;
                    c211521.I$0 = i;
                    c211521.I$1 = i3;
                    c211521.label = 2;
                    if (DelayKt.delay(1000L, c211521) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i6 = i3;
                    i7 = i;
                    str4 = str3;
                    aINoteViewModel2 = aINoteViewModel;
                    str2 = str4;
                    aINoteViewModel = aINoteViewModel2;
                    i = i7;
                    i3 = i6;
                    i2 = i3 + 1;
                    if (i2 >= i) {
                        return CreateTaskResult.Failed.INSTANCE;
                    }
                } else {
                    str2 = str3;
                    i2 = i3 + 1;
                    if (i2 >= i) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object forceCreateTransTask(long j, @Nullable String str, @NotNull Continuation<? super CreateTaskResult> continuation) {
        C211531 c211531;
        AINoteViewModel aINoteViewModel;
        if (continuation instanceof C211531) {
            c211531 = (C211531) continuation;
            int i = c211531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c211531.label = i - Integer.MIN_VALUE;
            } else {
                c211531 = new C211531(continuation);
            }
        }
        Object objCreateTransTask = c211531.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c211531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateTransTask);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c211531.L$0 = this;
            c211531.L$1 = str;
            c211531.label = 1;
            if (aINoteRepository.endAudioTransTask(j, 0L, str, c211531) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aINoteViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objCreateTransTask);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c211531.L$1;
            aINoteViewModel = (AINoteViewModel) c211531.L$0;
            ResultKt.throwOnFailure(objCreateTransTask);
        }
        c211531.L$0 = null;
        c211531.L$1 = null;
        c211531.label = 2;
        objCreateTransTask = aINoteViewModel.createTransTask(str, c211531);
        return objCreateTransTask == coroutine_suspended ? coroutine_suspended : objCreateTransTask;
    }

    public final Long parseStreamingExistNoteId(String errorCode, String message) {
        if (errorCode == null || message == null || StringsKt__StringsJVMKt.isBlank(message) || !Intrinsics.areEqual(errorCode, "BIZ_NOTE_STREAMING_EXIST")) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(message);
    }
}
