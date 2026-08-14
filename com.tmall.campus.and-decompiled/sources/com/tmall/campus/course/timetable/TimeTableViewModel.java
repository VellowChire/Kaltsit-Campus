package com.tmall.campus.course.timetable;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p115b.C4541e;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0002J\u0014\u0010\u001f\u001a\u00020\u00192\n\u0010 \u001a\u00060!j\u0002`\"H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u001bH\u0002J\u0006\u0010%\u001a\u00020\u0019R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "courseApiService", "Lcom/tmall/campus/course/edit/CourseApiService;", "kotlin.jvm.PlatformType", "currentTimeTable", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "getCurrentTimeTable", "()Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "setCurrentTimeTable", "(Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)V", "timeTableList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tmall/campus/course/timetable/TimeTableInfo;", "getTimeTableList", "()Landroidx/lifecycle/MutableLiveData;", "toastMessage", "", "getToastMessage", "useTimeTableResult", "", "getUseTimeTableResult", "cacheTimeTableResult", "", "timeTable", "Lcom/tmall/campus/course/edit/CourseApiService$TimeTableQueryResult;", "createTimeTableItem", "createTime", "getCacheTimeTableResult", "handleError", C4541e.f11120a, "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleSuccessResponse", "data", "loadTimeTableList", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimeTableViewModel extends ViewModel {

    @Nullable
    public CourseTimeTableWrapper currentTimeTable;
    public final CourseApiService courseApiService = (CourseApiService) APICenter.get().create(CourseApiService.class);

    @NotNull
    public final MutableLiveData<List<TimeTableInfo>> timeTableList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> useTimeTableResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<TimeTableInfo>> getTimeTableList() {
        return this.timeTableList;
    }

    @NotNull
    public final MutableLiveData<String> getToastMessage() {
        return this.toastMessage;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUseTimeTableResult() {
        return this.useTimeTableResult;
    }

    @Nullable
    public final CourseTimeTableWrapper getCurrentTimeTable() {
        return this.currentTimeTable;
    }

    public final void setCurrentTimeTable(@Nullable CourseTimeTableWrapper courseTimeTableWrapper) {
        this.currentTimeTable = courseTimeTableWrapper;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.timetable.TimeTableViewModel$loadTimeTableList$1 */
    /* JADX INFO: compiled from: TimeTableViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.timetable.TimeTableViewModel$loadTimeTableList$1", m86453f = "TimeTableViewModel.kt", m86454i = {}, m86455l = {56}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nTimeTableViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeTableViewModel.kt\ncom/tmall/campus/course/timetable/TimeTableViewModel$loadTimeTableList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
    public static final class C221961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221961(Continuation<? super C221961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TimeTableViewModel.this.new C221961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                TimeTableViewModel.this.handleError(e);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseApiService.TimeTableQueryResult cacheTimeTableResult = TimeTableViewModel.this.getCacheTimeTableResult();
                if (cacheTimeTableResult != null) {
                    TimeTableViewModel timeTableViewModel = TimeTableViewModel.this;
                    String createTime = cacheTimeTableResult.getCreateTime();
                    CourseTimeTableWrapper timeTable = cacheTimeTableResult.getTimeTable();
                    if (createTime == null) {
                        createTime = "";
                    }
                    TimeTableInfo timeTableInfoCreateTimeTableItem = timeTableViewModel.createTimeTableItem(createTime);
                    timeTableViewModel.setCurrentTimeTable(timeTable);
                    timeTableViewModel.getTimeTableList().postValue(CollectionsKt__CollectionsJVMKt.listOf(timeTableInfoCreateTimeTableItem));
                }
                APICall<CourseApiService.TimeTableQueryResult> aPICallQueryTimeTable = TimeTableViewModel.this.courseApiService.queryTimeTable();
                if (aPICallQueryTimeTable == null) {
                    baseResponse = null;
                    if (baseResponse == null && baseResponse.getIsSuccessful()) {
                        CourseApiService.TimeTableQueryResult timeTableQueryResult = (CourseApiService.TimeTableQueryResult) baseResponse.getData();
                        if (timeTableQueryResult != null) {
                            TimeTableViewModel.this.handleSuccessResponse(timeTableQueryResult);
                        }
                    } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                        TimeTableViewModel.this.getToastMessage().postValue(message);
                    }
                    return Unit.INSTANCE;
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallQueryTimeTable, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            if (baseResponse == null) {
                if (baseResponse != null) {
                    TimeTableViewModel.this.getToastMessage().postValue(message);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void loadTimeTableList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C221961(null), 2, null);
    }

    public final void handleSuccessResponse(CourseApiService.TimeTableQueryResult data) {
        try {
            String createTime = data.getCreateTime();
            CourseTimeTableWrapper timeTable = data.getTimeTable();
            if (createTime == null || timeTable == null) {
                return;
            }
            TimeTableInfo timeTableInfoCreateTimeTableItem = createTimeTableItem(createTime);
            this.currentTimeTable = timeTable;
            this.timeTableList.postValue(CollectionsKt__CollectionsJVMKt.listOf(timeTableInfoCreateTimeTableItem));
            cacheTimeTableResult(data);
        } catch (Exception e) {
            handleError(e);
        }
    }

    public final void cacheTimeTableResult(CourseApiService.TimeTableQueryResult timeTable) {
        try {
            String uIDSync = UserCenter.INSTANCE.getUIDSync();
            KVPreferences.INSTANCE.put("user_time_table_uid_" + uIDSync, JSON.toJSONString(timeTable));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final CourseApiService.TimeTableQueryResult getCacheTimeTableResult() {
        try {
            String uIDSync = UserCenter.INSTANCE.getUIDSync();
            return (CourseApiService.TimeTableQueryResult) JSON.parseObject((String) KVPreferences.INSTANCE.get("user_time_table_uid_" + uIDSync, ""), CourseApiService.TimeTableQueryResult.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void handleError(Exception e) {
        this.timeTableList.postValue(CollectionsKt__CollectionsKt.emptyList());
        this.toastMessage.postValue(Resource.getString(R$string.load_time_table_list_failed));
    }

    public final TimeTableInfo createTimeTableItem(String createTime) {
        return new TimeTableInfo(null, Resource.getString(R$string.default_time_table), createTime, true, true, null, 33, null);
    }
}
