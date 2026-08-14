package com.tmall.campus.course.remind;

import android.annotation.SuppressLint;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.login4android.constants.LoginConstants;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseRemindViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 F2\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150,J\b\u0010\u001d\u001a\u00020\u0007H\u0003J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0002J\b\u0010/\u001a\u00020*H\u0002J\u0010\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0005H\u0002J\u0016\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020*J\b\u00106\u001a\u00020*H\u0002J\b\u00107\u001a\u00020*H\u0002J\u0006\u00108\u001a\u00020*J\u0016\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005J\u0006\u0010;\u001a\u00020*J\b\u0010<\u001a\u00020*H\u0002J\u0010\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020\u0005H\u0002J \u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u0015H\u0007J\u000e\u0010C\u001a\u00020*H\u0082@¢\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020*2\u0006\u0010\u0016\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u00104R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006G"}, m86443d2 = {"Lcom/tmall/campus/course/remind/CourseRemindViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_reminderEnabledLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "_reminderTimeDescription", "", "_resetSwitchToOff", "_semesterDisplayText", "_showPermissionDialog", "_showToast", "courseApiService", "Lcom/tmall/campus/course/edit/CourseApiService;", "getCourseApiService", "()Lcom/tmall/campus/course/edit/CourseApiService;", "courseApiService$delegate", "Lkotlin/Lazy;", "currentUserId", "isReminderEnabled", "reminderDay", "", "reminderEnabled", "Landroidx/lifecycle/LiveData;", "getReminderEnabled", "()Landroidx/lifecycle/LiveData;", "reminderHour", "reminderMinute", "reminderTimeDescription", "getReminderTimeDescription", "resetSwitchToOff", "getResetSwitchToOff", "semesterDisplayText", "getSemesterDisplayText", "showPermissionDialog", "getShowPermissionDialog", LoginConstants.SHOW_TOAST, "getShowToast", "toastMessage", "getToastMessage", "()Landroidx/lifecycle/MutableLiveData;", "enableReminderDirectly", "", "getCurrentReminderSettings", "Lkotlin/Triple;", "getUserSpecificKey", "keyPrefix", "handleReminderDisable", "handleReminderEnable", "hasCalendarPermission", "handleServerStatusSync", "serverReminderEnabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialize", "loadSettingsAndUpdateUI", "loadSettingsFromKV", "onPermissionDenied", "onReminderSwitchChanged", "isChecked", "resetEvents", "saveSettingsToKV", "setReminderEnabled", "enabled", "setReminderTime", C4576a.a.f11999k, C4576a.a.f12000l, "minute", "syncFromServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncReminderToServer", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CourseRemindViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<Boolean> _reminderEnabledLiveData;

    @NotNull
    public final MutableLiveData<String> _reminderTimeDescription;

    @NotNull
    public final MutableLiveData<Boolean> _resetSwitchToOff;

    @NotNull
    public final MutableLiveData<String> _semesterDisplayText;

    @NotNull
    public final MutableLiveData<Boolean> _showPermissionDialog;

    @NotNull
    public final MutableLiveData<String> _showToast;

    @Nullable
    public String currentUserId;
    public boolean isReminderEnabled;
    public int reminderDay;

    @NotNull
    public final LiveData<Boolean> reminderEnabled;
    public int reminderMinute;

    @NotNull
    public final LiveData<String> reminderTimeDescription;

    @NotNull
    public final LiveData<Boolean> resetSwitchToOff;

    @NotNull
    public final LiveData<String> semesterDisplayText;

    @NotNull
    public final LiveData<Boolean> showPermissionDialog;

    @NotNull
    public final LiveData<String> showToast;
    public int reminderHour = 8;

    @NotNull
    public final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    /* JADX INFO: renamed from: courseApiService$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy courseApiService = LazyKt__LazyJVMKt.lazy(new Function0<CourseApiService>() { // from class: com.tmall.campus.course.remind.CourseRemindViewModel$courseApiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CourseApiService invoke() {
            return (CourseApiService) APICenter.get().create(CourseApiService.class);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$syncFromServer$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel", m86453f = "CourseRemindViewModel.kt", m86454i = {0}, m86455l = {250, 258}, m86456m = "syncFromServer", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C221221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C221221(Continuation<? super C221221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseRemindViewModel.this.syncFromServer(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$syncReminderToServer$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel", m86453f = "CourseRemindViewModel.kt", m86454i = {0}, m86455l = {290}, m86456m = "syncReminderToServer", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C221231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C221231(Continuation<? super C221231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseRemindViewModel.this.syncReminderToServer(false, this);
        }
    }

    public CourseRemindViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._reminderEnabledLiveData = mutableLiveData;
        this.reminderEnabled = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._reminderTimeDescription = mutableLiveData2;
        this.reminderTimeDescription = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._semesterDisplayText = mutableLiveData3;
        this.semesterDisplayText = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._showPermissionDialog = mutableLiveData4;
        this.showPermissionDialog = mutableLiveData4;
        MutableLiveData<String> mutableLiveData5 = new MutableLiveData<>();
        this._showToast = mutableLiveData5;
        this.showToast = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this._resetSwitchToOff = mutableLiveData6;
        this.resetSwitchToOff = mutableLiveData6;
        this.currentUserId = UserCenter.INSTANCE.getUIDSync();
        loadSettingsFromKV();
    }

    @NotNull
    public final MutableLiveData<String> getToastMessage() {
        return this.toastMessage;
    }

    public final CourseApiService getCourseApiService() {
        Object value = this.courseApiService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CourseApiService) value;
    }

    @NotNull
    public final LiveData<Boolean> getReminderEnabled() {
        return this.reminderEnabled;
    }

    @NotNull
    public final LiveData<String> getReminderTimeDescription() {
        return this.reminderTimeDescription;
    }

    @NotNull
    public final LiveData<String> getSemesterDisplayText() {
        return this.semesterDisplayText;
    }

    @NotNull
    public final LiveData<Boolean> getShowPermissionDialog() {
        return this.showPermissionDialog;
    }

    @NotNull
    public final LiveData<String> getShowToast() {
        return this.showToast;
    }

    @NotNull
    public final LiveData<Boolean> getResetSwitchToOff() {
        return this.resetSwitchToOff;
    }

    public final String getUserSpecificKey(String keyPrefix) {
        StringBuilder sb = new StringBuilder();
        sb.append(keyPrefix);
        String str = this.currentUserId;
        if (str == null) {
            str = "default";
        }
        sb.append(str);
        return sb.toString();
    }

    public final void loadSettingsFromKV() {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        this.reminderDay = ((Number) kVPreferences.get(getUserSpecificKey("course_reminder_day_"), 0)).intValue();
        this.reminderHour = ((Number) kVPreferences.get(getUserSpecificKey("course_reminder_hour_"), 8)).intValue();
        this.reminderMinute = ((Number) kVPreferences.get(getUserSpecificKey("course_reminder_minute_"), 0)).intValue();
        this.isReminderEnabled = ((Boolean) kVPreferences.get(getUserSpecificKey("course_reminder_enabled_"), Boolean.FALSE)).booleanValue();
    }

    public final void saveSettingsToKV() {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.put(getUserSpecificKey("course_reminder_day_"), Integer.valueOf(this.reminderDay));
        kVPreferences.put(getUserSpecificKey("course_reminder_hour_"), Integer.valueOf(this.reminderHour));
        kVPreferences.put(getUserSpecificKey("course_reminder_minute_"), Integer.valueOf(this.reminderMinute));
        kVPreferences.put(getUserSpecificKey("course_reminder_enabled_"), Boolean.valueOf(this.isReminderEnabled));
    }

    public final void initialize() {
        loadSettingsAndUpdateUI();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C221181(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$initialize$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$initialize$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {110}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221181(Continuation<? super C221181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel courseRemindViewModel = CourseRemindViewModel.this;
                this.label = 1;
                if (courseRemindViewModel.syncFromServer(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$loadSettingsAndUpdateUI$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$loadSettingsAndUpdateUI$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221191(Continuation<? super C221191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String strM87352getReminderTimeDescription = CourseRemindViewModel.this.m87352getReminderTimeDescription();
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                String semesterDisplayText = semesterInfoManager.getSemesterDisplayText(semesterInfoManager.getCurrentSemesterInfo());
                CourseRemindViewModel.this._reminderEnabledLiveData.setValue(Boxing.boxBoolean(CourseRemindViewModel.this.isReminderEnabled));
                CourseRemindViewModel.this._reminderTimeDescription.setValue(strM87352getReminderTimeDescription);
                CourseRemindViewModel.this._semesterDisplayText.setValue(semesterDisplayText);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void loadSettingsAndUpdateUI() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221191(null), 3, null);
    }

    public final void onReminderSwitchChanged(boolean isChecked, boolean hasCalendarPermission) {
        if (isChecked) {
            handleReminderEnable(hasCalendarPermission);
        } else {
            handleReminderDisable();
        }
    }

    public final void handleReminderEnable(boolean hasCalendarPermission) {
        if (hasCalendarPermission) {
            enableReminderDirectly();
        } else {
            this._showPermissionDialog.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$handleReminderDisable$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$handleReminderDisable$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221161(Continuation<? super C221161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221161(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel.this.setReminderEnabled(false);
                CourseRemindViewModel.this._showToast.setValue(Resource.getString(R$string.course_reminder_disabled));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void handleReminderDisable() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221161(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$enableReminderDirectly$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$enableReminderDirectly$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221151(Continuation<? super C221151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel.this.setReminderEnabled(true);
                CourseRemindViewModel.this._showToast.setValue(Resource.getString(R$string.course_reminder_enabled));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void enableReminderDirectly() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221151(null), 3, null);
    }

    public final void onPermissionDenied() {
        this._resetSwitchToOff.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$setReminderTime$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$setReminderTime$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {200}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $day;
        final /* synthetic */ int $hour;
        final /* synthetic */ int $minute;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221211(int i, int i2, int i3, Continuation<? super C221211> continuation) {
            super(2, continuation);
            this.$day = i;
            this.$hour = i2;
            this.$minute = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221211(this.$day, this.$hour, this.$minute, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel.this.reminderDay = this.$day;
                CourseRemindViewModel.this.reminderHour = this.$hour;
                CourseRemindViewModel.this.reminderMinute = this.$minute;
                CourseRemindViewModel.this.saveSettingsToKV();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Boxing.boxInt(this.$hour), Boxing.boxInt(this.$minute)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                if (this.$day == 0) {
                    string = Resource.getString(R$string.previous_day_time_format, str);
                } else {
                    string = Resource.getString(R$string.current_day_time_format, str);
                }
                CourseRemindViewModel.this._reminderTimeDescription.setValue(string);
                CourseRemindViewModel courseRemindViewModel = CourseRemindViewModel.this;
                boolean z = courseRemindViewModel.isReminderEnabled;
                this.label = 1;
                if (courseRemindViewModel.syncReminderToServer(z, this) == coroutine_suspended) {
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

    @SuppressLint({"DefaultLocale"})
    public final void setReminderTime(int day, int hour, int minute) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221211(day, hour, minute, null), 3, null);
    }

    @NotNull
    public final Triple<Integer, Integer, Integer> getCurrentReminderSettings() {
        return new Triple<>(Integer.valueOf(this.reminderDay), Integer.valueOf(this.reminderHour), Integer.valueOf(this.reminderMinute));
    }

    public final void resetEvents() {
        MutableLiveData<Boolean> mutableLiveData = this._showPermissionDialog;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this._resetSwitchToOff.setValue(bool);
    }

    public final void setReminderEnabled(boolean enabled) {
        if (this.isReminderEnabled == enabled) {
            return;
        }
        this.isReminderEnabled = enabled;
        saveSettingsToKV();
        this._reminderEnabledLiveData.setValue(Boolean.valueOf(enabled));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C221201(enabled, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$setReminderEnabled$1 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$setReminderEnabled$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {233}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221201(boolean z, Continuation<? super C221201> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221201(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel courseRemindViewModel = CourseRemindViewModel.this;
                boolean z = this.$enabled;
                this.label = 1;
                if (courseRemindViewModel.syncReminderToServer(z, this) == coroutine_suspended) {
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

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: getReminderTimeDescription, reason: collision with other method in class */
    public final String m87352getReminderTimeDescription() {
        StringBuilder sb;
        String str;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.reminderHour), Integer.valueOf(this.reminderMinute)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (this.reminderDay == 0) {
            sb = new StringBuilder();
            str = "前一天 ";
        } else {
            sb = new StringBuilder();
            str = "当天 ";
        }
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncFromServer(Continuation<? super Unit> continuation) {
        C221221 c221221;
        CourseRemindViewModel courseRemindViewModel;
        CourseApiService.CourseReminderStatus courseReminderStatus;
        if (continuation instanceof C221221) {
            c221221 = (C221221) continuation;
            int i = c221221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c221221.label = i - Integer.MIN_VALUE;
            } else {
                c221221 = new C221221(continuation);
            }
        }
        Object objWithContext = c221221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c221221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CourseRemindViewModel$syncFromServer$response$1 courseRemindViewModel$syncFromServer$response$1 = new CourseRemindViewModel$syncFromServer$response$1(this, null);
            c221221.L$0 = this;
            c221221.label = 1;
            objWithContext = BuildersKt.withContext(io2, courseRemindViewModel$syncFromServer$response$1, c221221);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            courseRemindViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Unit.INSTANCE;
            }
            courseRemindViewModel = (CourseRemindViewModel) c221221.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        BaseResponse baseResponse = (BaseResponse) objWithContext;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || baseResponse.getData() == null || (courseReminderStatus = (CourseApiService.CourseReminderStatus) baseResponse.getData()) == null) {
            return Unit.INSTANCE;
        }
        boolean reminderEnabled = courseReminderStatus.getReminderEnabled();
        c221221.L$0 = null;
        c221221.label = 2;
        if (courseRemindViewModel.handleServerStatusSync(reminderEnabled, c221221) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object handleServerStatusSync(boolean z, Continuation<? super Unit> continuation) {
        if (z == this.isReminderEnabled) {
            return Unit.INSTANCE;
        }
        this.isReminderEnabled = z;
        saveSettingsToKV();
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C221172(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.remind.CourseRemindViewModel$handleServerStatusSync$2 */
    /* JADX INFO: compiled from: CourseRemindViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$handleServerStatusSync$2", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221172(Continuation<? super C221172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseRemindViewModel.this.new C221172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CourseRemindViewModel.this._reminderEnabledLiveData.setValue(Boxing.boxBoolean(CourseRemindViewModel.this.isReminderEnabled));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncReminderToServer(boolean z, Continuation<? super Unit> continuation) {
        C221231 c221231;
        CourseRemindViewModel courseRemindViewModel;
        CourseApiService.CourseReminderResult courseReminderResult;
        if (continuation instanceof C221231) {
            c221231 = (C221231) continuation;
            int i = c221231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c221231.label = i - Integer.MIN_VALUE;
            } else {
                c221231 = new C221231(continuation);
            }
        }
        Object objWithContext = c221231.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c221231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            String str = this.reminderDay == 0 ? "previousDay" : "currentDay";
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Boxing.boxInt(this.reminderHour), Boxing.boxInt(this.reminderMinute)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CourseRemindViewModel$syncReminderToServer$response$1 courseRemindViewModel$syncReminderToServer$response$1 = new CourseRemindViewModel$syncReminderToServer$response$1(this, z, str, str2, null);
            c221231.L$0 = this;
            c221231.label = 1;
            objWithContext = BuildersKt.withContext(io2, courseRemindViewModel$syncReminderToServer$response$1, c221231);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            courseRemindViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            courseRemindViewModel = (CourseRemindViewModel) c221231.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        BaseResponse baseResponse = (BaseResponse) objWithContext;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || (courseReminderResult = (CourseApiService.CourseReminderResult) baseResponse.getData()) == null || !courseReminderResult.getSuccess()) {
            courseRemindViewModel.toastMessage.postValue("设置提醒失败");
        }
        return Unit.INSTANCE;
    }
}
