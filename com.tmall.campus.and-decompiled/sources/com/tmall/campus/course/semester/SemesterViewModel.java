package com.tmall.campus.course.semester;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.semester.bean.SemesterQueryInfo;
import com.tmall.campus.course.semester.bean.SemesterYearGroup;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0002J\u0016\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010(J&\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0086@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010(J\u0010\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018H\u0002J\u000e\u00101\u001a\u00020%H\u0086@¢\u0006\u0002\u00102J\u0006\u00103\u001a\u00020\u0005J\u0018\u00104\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020%2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0002J\u0016\u00109\u001a\u00020%2\u0006\u0010'\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010(J\u0006\u0010:\u001a\u00020%J\u0016\u0010;\u001a\u00020%2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0002R\u001f\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u001f\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001f\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00150\u00150\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00180\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u001f\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00180\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00180\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\b¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "actionBtnVisible", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "getActionBtnVisible", "()Landroidx/lifecycle/MutableLiveData;", "closePage", "getClosePage", "currentSemester", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "getCurrentSemester", "isEditMode", "isLoading", "listUpdateAll", "getListUpdateAll", "repository", "Lcom/tmall/campus/course/semester/SwitchSemesterRepository;", "rightButtonText", "", "getRightButtonText", "semesterList", "", "showCreateSemesterDialog", "getShowCreateSemesterDialog", "showSetStartDateDialog", "getShowSetStartDateDialog", "toastMessage", "getToastMessage", "updateSemesters", "getUpdateSemesters", "yearGroups", "Lcom/tmall/campus/course/semester/bean/SemesterYearGroup;", "getYearGroups", "clearAllSelections", "", "clearSemesterCourses", "semester", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSemester", "startYear", "", "endYear", "term", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSemesters", "getSemesterFromCache", WeexContainerFragment.KEY_INIT_DATA, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSemesterListEmpty", "loadSemesterData", "isShowLoading", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshYearGroups", "semesters", "switchSemester", "toggleEditMode", "updateSemesterCache", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSemesterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,184:1\n1549#2:185\n1620#2,3:186\n1477#2:189\n1502#2,3:190\n1505#2,3:200\n1045#2:206\n1054#2:208\n372#3,7:193\n125#4:203\n152#4,2:204\n154#4:207\n*S KotlinDebug\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel\n*L\n146#1:185\n146#1:186,3\n155#1:189\n155#1:190,3\n155#1:200,3\n157#1:206\n158#1:208\n155#1:193,7\n155#1:203\n155#1:204,2\n155#1:207\n*E\n"})
public final class SemesterViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<Boolean> actionBtnVisible;

    @NotNull
    public final MutableLiveData<Boolean> closePage;

    @NotNull
    public final MutableLiveData<Boolean> isEditMode;

    @NotNull
    public final MutableLiveData<Boolean> isLoading;

    @NotNull
    public final MutableLiveData<Boolean> listUpdateAll;

    @NotNull
    public final MutableLiveData<String> rightButtonText;

    @NotNull
    public final MutableLiveData<Boolean> showCreateSemesterDialog;

    @NotNull
    public final MutableLiveData<SemesterInfo> showSetStartDateDialog;

    @NotNull
    public final MutableLiveData<String> toastMessage;

    @NotNull
    public final MutableLiveData<List<SemesterYearGroup>> yearGroups;

    @NotNull
    public final SwitchSemesterRepository repository = new SwitchSemesterRepository();

    @NotNull
    public final MutableLiveData<List<SemesterInfo>> semesterList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<SemesterInfo> currentSemester = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<SemesterInfo>> updateSemesters = new MutableLiveData<>();

    public SemesterViewModel() {
        Boolean bool = Boolean.FALSE;
        this.listUpdateAll = new MutableLiveData<>(bool);
        this.yearGroups = new MutableLiveData<>();
        this.isEditMode = new MutableLiveData<>(bool);
        this.isLoading = new MutableLiveData<>(bool);
        this.toastMessage = new MutableLiveData<>();
        this.rightButtonText = new MutableLiveData<>(Resource.getString(R$string.semester_manage_title));
        this.actionBtnVisible = new MutableLiveData<>(Boolean.TRUE);
        this.showCreateSemesterDialog = new MutableLiveData<>();
        this.showSetStartDateDialog = new MutableLiveData<>();
        this.closePage = new MutableLiveData<>(bool);
    }

    @NotNull
    public final MutableLiveData<SemesterInfo> getCurrentSemester() {
        return this.currentSemester;
    }

    @NotNull
    public final MutableLiveData<List<SemesterInfo>> getUpdateSemesters() {
        return this.updateSemesters;
    }

    @NotNull
    public final MutableLiveData<Boolean> getListUpdateAll() {
        return this.listUpdateAll;
    }

    @NotNull
    public final MutableLiveData<List<SemesterYearGroup>> getYearGroups() {
        return this.yearGroups;
    }

    @NotNull
    public final MutableLiveData<Boolean> isEditMode() {
        return this.isEditMode;
    }

    @NotNull
    public final MutableLiveData<Boolean> isLoading() {
        return this.isLoading;
    }

    @NotNull
    public final MutableLiveData<String> getToastMessage() {
        return this.toastMessage;
    }

    @NotNull
    public final MutableLiveData<String> getRightButtonText() {
        return this.rightButtonText;
    }

    @NotNull
    public final MutableLiveData<Boolean> getActionBtnVisible() {
        return this.actionBtnVisible;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowCreateSemesterDialog() {
        return this.showCreateSemesterDialog;
    }

    @NotNull
    public final MutableLiveData<SemesterInfo> getShowSetStartDateDialog() {
        return this.showSetStartDateDialog;
    }

    @NotNull
    public final MutableLiveData<Boolean> getClosePage() {
        return this.closePage;
    }

    @Nullable
    public final Object initData(@NotNull Continuation<? super Unit> continuation) {
        Object objLoadSemesterData$default = loadSemesterData$default(this, false, continuation, 1, null);
        return objLoadSemesterData$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadSemesterData$default : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterViewModel$loadSemesterData$2 */
    /* JADX INFO: compiled from: SemesterViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterViewModel$loadSemesterData$2", m86453f = "SemesterViewModel.kt", m86454i = {0, 1, 1, 1}, m86455l = {51, 60}, m86456m = "invokeSuspend", m86457n = {"cache", "cache", "currSelectSemester", "isNeedShowLoading"}, m86458s = {"L$0", "L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nSemesterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel$loadSemesterData$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
    public static final class C221562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isShowLoading;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221562(boolean z, Continuation<? super C221562> continuation) {
            super(2, continuation);
            this.$isShowLoading = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterViewModel.this.new C221562(this.$isShowLoading, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221562) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|76|(1:(1:(9:6|77|7|39|(8:44|(1:48)|49|(1:51)(1:52)|53|(1:55)|71|72)|(1:59)|60|(1:62)|63)(2:13|14))(1:15))(2:16|(1:18)(1:19))|20|(1:25)|26|(1:32)(1:31)|(1:34)|78|35|(1:37)(7:38|39|(5:41|44|(6:46|48|49|(0)(0)|53|(0))(0)|71|72)|(2:57|59)|60|(0)|63)|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x012a, code lost:
        
            r9 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x012b, code lost:
        
            r0 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x012d, code lost:
        
            r9 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x012e, code lost:
        
            r0 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0138, code lost:
        
            if (r0 != 0) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x013a, code lost:
        
            r8.this$0.isLoading().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(false));
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0147, code lost:
        
            throw r9;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00c7 A[Catch: all -> 0x001e, Exception -> 0x0021, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:39:0x00ae, B:41:0x00b2, B:44:0x00b9, B:46:0x00c1, B:49:0x00cb, B:51:0x00db, B:53:0x00f2, B:52:0x00e5, B:48:0x00c7, B:57:0x0109, B:59:0x010f, B:60:0x0118, B:68:0x012f), top: B:76:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00db A[Catch: all -> 0x001e, Exception -> 0x0021, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:39:0x00ae, B:41:0x00b2, B:44:0x00b9, B:46:0x00c1, B:49:0x00cb, B:51:0x00db, B:53:0x00f2, B:52:0x00e5, B:48:0x00c7, B:57:0x0109, B:59:0x010f, B:60:0x0118, B:68:0x012f), top: B:76:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00e5 A[Catch: all -> 0x001e, Exception -> 0x0021, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:39:0x00ae, B:41:0x00b2, B:44:0x00b9, B:46:0x00c1, B:49:0x00cb, B:51:0x00db, B:53:0x00f2, B:52:0x00e5, B:48:0x00c7, B:57:0x0109, B:59:0x010f, B:60:0x0118, B:68:0x012f), top: B:76:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            List list;
            int i;
            SemesterInfo semesterInfo;
            List list2;
            BaseResponse baseResponse;
            String message;
            SemesterQueryInfo semesterQueryInfo;
            List<SemesterInfo> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List semesterFromCache = SemesterViewModel.this.getSemesterFromCache();
                    SwitchSemesterRepository switchSemesterRepository = SemesterViewModel.this.repository;
                    this.L$0 = semesterFromCache;
                    this.label = 1;
                    Object currentSemester = switchSemesterRepository.getCurrentSemester(this);
                    if (currentSemester == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = semesterFromCache;
                    obj = currentSemester;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = this.I$0;
                        semesterInfo = (SemesterInfo) this.L$1;
                        list2 = (List) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            baseResponse = (BaseResponse) obj;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (i != 0) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (baseResponse != null && baseResponse.getIsSuccessful()) {
                            semesterQueryInfo = (SemesterQueryInfo) baseResponse.getData();
                            if (semesterQueryInfo != null || (listEmptyList = semesterQueryInfo.getUserSemesterList()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            SemesterViewModel.this.semesterList.postValue(listEmptyList);
                            SemesterViewModel.this.updateSemesterCache(listEmptyList);
                            if (list2 == null) {
                                SemesterViewModel.this.getCurrentSemester().postValue(semesterInfo);
                            } else {
                                SemesterViewModel.this.getCurrentSemester().postValue(CollectionsKt___CollectionsKt.firstOrNull((List) listEmptyList));
                            }
                            SemesterViewModel.this.refreshYearGroups(listEmptyList);
                            if (i != 0) {
                                SemesterViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                            }
                            return Unit.INSTANCE;
                        }
                        if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                            SemesterViewModel.this.getToastMessage().postValue(message);
                        }
                        Unit unit = Unit.INSTANCE;
                        if (i != 0) {
                            SemesterViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                        }
                        return unit;
                    }
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                SemesterInfo semesterInfo2 = (SemesterInfo) obj;
                List list3 = list;
                if (list3 != null && !list3.isEmpty()) {
                    SemesterViewModel.this.semesterList.postValue(list);
                    SemesterViewModel.this.getCurrentSemester().postValue(semesterInfo2);
                    SemesterViewModel.this.refreshYearGroups(list);
                }
                int i3 = (this.$isShowLoading && (list3 == null || list3.isEmpty())) ? 1 : 0;
                if (i3 != 0) {
                    SemesterViewModel.this.isLoading().postValue(Boxing.boxBoolean(true));
                }
                SwitchSemesterRepository switchSemesterRepository2 = SemesterViewModel.this.repository;
                this.L$0 = list;
                this.L$1 = semesterInfo2;
                this.I$0 = i3;
                this.label = 2;
                Object semesterList = switchSemesterRepository2.getSemesterList(this);
                if (semesterList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i3;
                List list4 = list;
                semesterInfo = semesterInfo2;
                obj = semesterList;
                list2 = list4;
                baseResponse = (BaseResponse) obj;
                if (baseResponse != null) {
                    semesterQueryInfo = (SemesterQueryInfo) baseResponse.getData();
                    if (semesterQueryInfo != null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        SemesterViewModel.this.semesterList.postValue(listEmptyList);
                        SemesterViewModel.this.updateSemesterCache(listEmptyList);
                        if (list2 == null) {
                        }
                        SemesterViewModel.this.refreshYearGroups(listEmptyList);
                        if (i != 0) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (baseResponse != null) {
                    SemesterViewModel.this.getToastMessage().postValue(message);
                }
                Unit unit2 = Unit.INSTANCE;
                if (i != 0) {
                }
                return unit2;
            } catch (Throwable th) {
                th = th;
            }
        }
    }

    public static /* synthetic */ Object loadSemesterData$default(SemesterViewModel semesterViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return semesterViewModel.loadSemesterData(z, continuation);
    }

    public final Object loadSemesterData(boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221562(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void updateSemesterCache(List<SemesterInfo> semesters) {
        KVPreferences.INSTANCE.put("course_semester_list", JSON.toJSONString(semesters));
    }

    public final List<SemesterInfo> getSemesterFromCache() {
        try {
            return JSON.parseArray((String) KVPreferences.INSTANCE.get("course_semester_list", ""), SemesterInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void toggleEditMode() {
        Boolean value = this.isEditMode.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean z = !value.booleanValue();
        this.isEditMode.setValue(Boolean.valueOf(z));
        if (z) {
            this.rightButtonText.setValue(Resource.getString(R$string.semester_manage_completed));
            this.actionBtnVisible.postValue(Boolean.FALSE);
        } else {
            this.rightButtonText.setValue(Resource.getString(R$string.semester_manage_title));
            this.actionBtnVisible.postValue(Boolean.TRUE);
            clearAllSelections();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterViewModel$switchSemester$2 */
    /* JADX INFO: compiled from: SemesterViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterViewModel$switchSemester$2", m86453f = "SemesterViewModel.kt", m86454i = {}, m86455l = {107}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221582(SemesterInfo semesterInfo, Continuation<? super C221582> continuation) {
            super(2, continuation);
            this.$semester = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterViewModel.this.new C221582(this.$semester, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterInfo value = SemesterViewModel.this.getCurrentSemester().getValue();
                if (Intrinsics.areEqual(value != null ? value.getId() : null, this.$semester.getId())) {
                    return Unit.INSTANCE;
                }
                SemesterViewModel.this.getCurrentSemester().postValue(this.$semester);
                SwitchSemesterRepository switchSemesterRepository = SemesterViewModel.this.repository;
                SemesterInfo semesterInfo = this.$semester;
                this.label = 1;
                if (switchSemesterRepository.switchToSemester(semesterInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SemesterViewModel.this.getToastMessage().postValue(Resource.getString(R$string.semester_switch_success_tooltips, this.$semester.getStartYear(), this.$semester.getEndYear(), this.$semester.getTerm()));
            SemesterInfoManager.INSTANCE.switchToSemester(this.$semester);
            SemesterViewModel.this.getListUpdateAll().postValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object switchSemester(@NotNull SemesterInfo semesterInfo, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221582(semesterInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterViewModel$deleteSemesters$2 */
    /* JADX INFO: compiled from: SemesterViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterViewModel$deleteSemesters$2", m86453f = "SemesterViewModel.kt", m86454i = {}, m86455l = {114, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nSemesterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel$deleteSemesters$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
    public static final class C221552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221552(SemesterInfo semesterInfo, Continuation<? super C221552> continuation) {
            super(2, continuation);
            this.$semester = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterViewModel.this.new C221552(this.$semester, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SwitchSemesterRepository switchSemesterRepository = SemesterViewModel.this.repository;
                String id = this.$semester.getId();
                this.label = 1;
                obj = switchSemesterRepository.deleteSemester(id, this);
                if (obj == coroutine_suspended) {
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
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                if (baseResponse == null || (message = baseResponse.getMessage()) == null) {
                    return null;
                }
                SemesterViewModel.this.getToastMessage().postValue(message);
                return Unit.INSTANCE;
            }
            SemesterViewModel.this.getToastMessage().postValue(Resource.getString(R$string.semester_delete_success_tooltips));
            SemesterViewModel semesterViewModel = SemesterViewModel.this;
            this.label = 2;
            if (semesterViewModel.loadSemesterData(false, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object deleteSemesters(@NotNull SemesterInfo semesterInfo, @NotNull Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221552(semesterInfo, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterViewModel$createSemester$2 */
    /* JADX INFO: compiled from: SemesterViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterViewModel$createSemester$2", m86453f = "SemesterViewModel.kt", m86454i = {}, m86455l = {ScanResult.TX_POWER_NOT_PRESENT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nSemesterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel$createSemester$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
    public static final class C221542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $endYear;
        final /* synthetic */ int $startYear;
        final /* synthetic */ int $term;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221542(int i, int i2, int i3, Continuation<? super C221542> continuation) {
            super(2, continuation);
            this.$startYear = i;
            this.$endYear = i2;
            this.$term = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterViewModel.this.new C221542(this.$startYear, this.$endYear, this.$term, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SwitchSemesterRepository switchSemesterRepository = SemesterViewModel.this.repository;
                int i2 = this.$startYear;
                int i3 = this.$endYear;
                int i4 = this.$term;
                this.label = 1;
                obj = switchSemesterRepository.createSemester(i2, i3, i4, this);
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
            if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                    SemesterViewModel.this.getToastMessage().postValue(message);
                }
                return Unit.INSTANCE;
            }
            SemesterInfo semesterInfo = (SemesterInfo) baseResponse.getData();
            if (semesterInfo != null) {
                SemesterInfoManager.INSTANCE.switchToSemester(semesterInfo);
                SemesterViewModel.this.getCurrentSemester().postValue(semesterInfo);
                SemesterViewModel.this.getToastMessage().postValue(Resource.getString(R$string.semester_create_success_tooltips));
                SemesterViewModel.this.getClosePage().postValue(Boxing.boxBoolean(true));
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object createSemester(int i, int i2, int i3, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221542(i, i2, i3, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void clearAllSelections() {
        List mutableList;
        List<SemesterInfo> value = this.semesterList.getValue();
        if (value == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            return;
        }
        List list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SemesterInfo.copy$default((SemesterInfo) it.next(), null, null, null, null, null, null, false, 63, null));
        }
        this.semesterList.postValue(arrayList);
        refreshYearGroups(arrayList);
    }

    public final void refreshYearGroups(List<SemesterInfo> semesters) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : semesters) {
            SemesterInfo semesterInfo = (SemesterInfo) obj;
            String str = semesterInfo.getStartYear() + '-' + semesterInfo.getEndYear();
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"-"}, false, 0, 6, (Object) null);
            arrayList2.add(new SemesterYearGroup((String) listSplit$default.get(0), (String) listSplit$default.get(1), CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: com.tmall.campus.course.semester.SemesterViewModel$refreshYearGroups$lambda$3$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Integer intOrNull;
                    Integer intOrNull2;
                    String term = ((SemesterInfo) t).getTerm();
                    int iIntValue = 0;
                    Integer numValueOf = Integer.valueOf((term == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(term)) == null) ? 0 : intOrNull2.intValue());
                    String term2 = ((SemesterInfo) t2).getTerm();
                    if (term2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(term2)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue));
                }
            }))));
        }
        this.yearGroups.postValue(CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.tmall.campus.course.semester.SemesterViewModel$refreshYearGroups$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SemesterYearGroup semesterYearGroup = (SemesterYearGroup) t2;
                SemesterYearGroup semesterYearGroup2 = (SemesterYearGroup) t;
                return ComparisonsKt__ComparisonsKt.compareValues(semesterYearGroup.getStartYear() + '-' + semesterYearGroup.getEndYear(), semesterYearGroup2.getStartYear() + '-' + semesterYearGroup2.getEndYear());
            }
        }));
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterViewModel$clearSemesterCourses$2 */
    /* JADX INFO: compiled from: SemesterViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterViewModel$clearSemesterCourses$2", m86453f = "SemesterViewModel.kt", m86454i = {}, m86455l = {163, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nSemesterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterViewModel.kt\ncom/tmall/campus/course/semester/SemesterViewModel$clearSemesterCourses$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
    public static final class C221532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221532(SemesterInfo semesterInfo, Continuation<? super C221532> continuation) {
            super(2, continuation);
            this.$semester = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterViewModel.this.new C221532(this.$semester, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221532) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SwitchSemesterRepository switchSemesterRepository = SemesterViewModel.this.repository;
                String id = this.$semester.getId();
                this.label = 1;
                obj = switchSemesterRepository.clearSemesterCourse(id, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    SemesterInfoManager.INSTANCE.clearSemesterCourses(this.$semester);
                    SemesterViewModel.this.getToastMessage().postValue(Resource.getString(R$string.semester_clear_success_tooltips));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                    SemesterViewModel.this.getToastMessage().postValue(message);
                }
                return Unit.INSTANCE;
            }
            this.$semester.setHasCourse(Boxing.boxBoolean(false));
            SemesterInfo value = SemesterViewModel.this.getCurrentSemester().getValue();
            if (Intrinsics.areEqual(value != null ? value.getId() : null, this.$semester.getId())) {
                SemesterViewModel.this.getCurrentSemester().postValue(this.$semester);
                SemesterViewModel.this.getListUpdateAll().postValue(Boxing.boxBoolean(true));
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                SemesterInfo semesterInfo = this.$semester;
                this.label = 2;
                if (semesterInfoManager.updateSemesterInfo(semesterInfo, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SemesterInfoManager.INSTANCE.clearSemesterCourses(this.$semester);
            }
            SemesterViewModel.this.getToastMessage().postValue(Resource.getString(R$string.semester_clear_success_tooltips));
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object clearSemesterCourses(@NotNull SemesterInfo semesterInfo, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221532(semesterInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final boolean isSemesterListEmpty() {
        List<SemesterInfo> value = this.semesterList.getValue();
        if (value != null) {
            return value.isEmpty();
        }
        return true;
    }
}
