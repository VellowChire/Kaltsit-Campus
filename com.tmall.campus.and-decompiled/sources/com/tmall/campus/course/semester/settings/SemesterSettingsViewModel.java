package com.tmall.campus.course.semester.settings;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.anythink.core.common.p119f.C4576a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.course.base.utils.CourseDateUtils;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.SwitchSemesterRepository;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.ubixnow.ooooo.oOO000o;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterSettingsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\bl\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\"J'\u0010&\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010\u0004J#\u00100\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00112\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020\u001102¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\b\u0012\u0004\u0012\u00020\u001102¢\u0006\u0004\b5\u00104J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020\u001102¢\u0006\u0004\b6\u00104J\r\u00107\u001a\u00020\u0002¢\u0006\u0004\b7\u0010\u0004J%\u00109\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0002¢\u0006\u0004\b;\u0010\u0004R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R%\u0010A\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u000e0\u000e0?8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010CR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0006¢\u0006\f\n\u0004\bD\u0010B\u001a\u0004\bE\u0010CR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0006¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u0010CR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0011028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020\u0011028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0011028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR%\u0010L\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00050\u00050?8\u0006¢\u0006\f\n\u0004\bL\u0010B\u001a\u0004\bM\u0010CR%\u0010N\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00050\u00050?8\u0006¢\u0006\f\n\u0004\bN\u0010B\u001a\u0004\bO\u0010CR%\u0010P\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00050\u00050?8\u0006¢\u0006\f\n\u0004\bP\u0010B\u001a\u0004\bQ\u0010CR+\u0010X\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\bR+\u0010\\\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010\bR+\u0010`\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010T\u001a\u0004\b^\u0010V\"\u0004\b_\u0010\bR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0006¢\u0006\f\n\u0004\ba\u0010B\u001a\u0004\bb\u0010CR%\u0010c\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u000e0\u000e0?8\u0006¢\u0006\f\n\u0004\bc\u0010B\u001a\u0004\bc\u0010CR%\u0010d\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00110\u00110?8\u0006¢\u0006\f\n\u0004\bd\u0010B\u001a\u0004\be\u0010CR%\u0010f\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u000e0\u000e0?8\u0006¢\u0006\f\n\u0004\bf\u0010B\u001a\u0004\bf\u0010CR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020g0?8\u0006¢\u0006\f\n\u0004\bh\u0010B\u001a\u0004\bi\u0010CR\u0018\u0010j\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006n"}, m86443d2 = {"Lcom/tmall/campus/course/semester/settings/SemesterSettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "", "setupDatePickerData", "()V", "", "maxDays", "updateDayData", "(I)V", "yearPos", "monthPos", "updateDaysForSelectedMonth", "(II)V", "year", "", "isLeapYear", "(I)Z", "", "yearString", "extractYear", "(Ljava/lang/String;)I", "loadCurrentSemesterData", "startDateString", "Ljava/util/Calendar;", "parseStartDate", "(Ljava/lang/String;)Ljava/util/Calendar;", "calendar", "setDatePickersToDate", "(Ljava/util/Calendar;)V", "formatDateFromCalendar", "(Ljava/util/Calendar;)Ljava/lang/String;", "setupInitialDate", "refreshWeekDisplay", "getCurrentDate", "()Ljava/lang/String;", "getSelectedDate", C4576a.a.f11998j, C4576a.a.f11999k, "formatDate", "(III)Ljava/lang/String;", "currentDate", "selectedDate", "calculateWeekNumber", "(Ljava/lang/String;Ljava/lang/String;)I", "updateConfirmButtonState", "message", "", "exception", "handleError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "getYearData", "()Ljava/util/List;", "getMonthData", "getDayData", "initializeData", "dayPos", "onPickerPositionChanged", "(III)V", "saveSettings", "Lcom/tmall/campus/course/semester/SwitchSemesterRepository;", "repository", "Lcom/tmall/campus/course/semester/SwitchSemesterRepository;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", ErrorMessageInfo.KEY, "getErrorMessage", "successMessage", "getSuccessMessage", "yearDataList", "Ljava/util/List;", "monthDataList", "dayDataList", "yearPosition", "getYearPosition", "monthPosition", "getMonthPosition", "dayPosition", "getDayPosition", "<set-?>", "currentYearPos$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCurrentYearPos", "()I", "setCurrentYearPos", "currentYearPos", "currentMonthPos$delegate", "getCurrentMonthPos", "setCurrentMonthPos", "currentMonthPos", "currentDayPos$delegate", "getCurrentDayPos", "setCurrentDayPos", "currentDayPos", "weekDisplayText", "getWeekDisplayText", "isConfirmButtonEnabled", "confirmButtonText", "getConfirmButtonText", "isButtonStateChanged", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "currentSemester", "getCurrentSemester", "initialDate", "Ljava/lang/String;", "<init>", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSemesterSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterSettingsViewModel.kt\ncom/tmall/campus/course/semester/settings/SemesterSettingsViewModel\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,510:1\n33#2,3:511\n33#2,3:514\n33#2,3:517\n*S KotlinDebug\n*F\n+ 1 SemesterSettingsViewModel.kt\ncom/tmall/campus/course/semester/settings/SemesterSettingsViewModel\n*L\n60#1:511,3\n63#1:514,3\n66#1:517,3\n*E\n"})
public final class SemesterSettingsViewModel extends ViewModel {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemesterSettingsViewModel.class, "currentYearPos", "getCurrentYearPos()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemesterSettingsViewModel.class, "currentMonthPos", "getCurrentMonthPos()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemesterSettingsViewModel.class, "currentDayPos", "getCurrentDayPos()I", 0))};

    @NotNull
    public final MutableLiveData<String> confirmButtonText;

    /* JADX INFO: renamed from: currentDayPos$delegate, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty currentDayPos;

    /* JADX INFO: renamed from: currentMonthPos$delegate, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty currentMonthPos;

    @NotNull
    public final MutableLiveData<SemesterInfo> currentSemester;

    /* JADX INFO: renamed from: currentYearPos$delegate, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty currentYearPos;

    @NotNull
    public List<String> dayDataList;

    @NotNull
    public final MutableLiveData<Integer> dayPosition;

    @NotNull
    public final MutableLiveData<String> errorMessage;

    @Nullable
    public String initialDate;

    @NotNull
    public final MutableLiveData<Boolean> isButtonStateChanged;

    @NotNull
    public final MutableLiveData<Boolean> isConfirmButtonEnabled;

    @NotNull
    public final MutableLiveData<Boolean> isLoading;

    @NotNull
    public List<String> monthDataList;

    @NotNull
    public final MutableLiveData<Integer> monthPosition;

    @NotNull
    public final SwitchSemesterRepository repository = new SwitchSemesterRepository();

    @NotNull
    public final MutableLiveData<String> successMessage;

    @NotNull
    public final MutableLiveData<String> weekDisplayText;

    @NotNull
    public List<String> yearDataList;

    @NotNull
    public final MutableLiveData<Integer> yearPosition;

    public SemesterSettingsViewModel() {
        Boolean bool = Boolean.FALSE;
        this.isLoading = new MutableLiveData<>(bool);
        this.errorMessage = new MutableLiveData<>();
        this.successMessage = new MutableLiveData<>();
        this.yearDataList = CollectionsKt__CollectionsKt.emptyList();
        this.monthDataList = CollectionsKt__CollectionsKt.emptyList();
        this.dayDataList = CollectionsKt__CollectionsKt.emptyList();
        final int i = 0;
        this.yearPosition = new MutableLiveData<>(0);
        this.monthPosition = new MutableLiveData<>(0);
        this.dayPosition = new MutableLiveData<>(0);
        Delegates delegates = Delegates.INSTANCE;
        this.currentYearPos = new ObservableProperty<Integer>(i) { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(@NotNull KProperty<?> property, Integer oldValue, Integer newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = newValue.intValue();
                oldValue.intValue();
                this.getYearPosition().postValue(Integer.valueOf(iIntValue));
            }
        };
        this.currentMonthPos = new ObservableProperty<Integer>(i) { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(@NotNull KProperty<?> property, Integer oldValue, Integer newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = newValue.intValue();
                oldValue.intValue();
                this.getMonthPosition().postValue(Integer.valueOf(iIntValue));
            }
        };
        this.currentDayPos = new ObservableProperty<Integer>(i) { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$special$$inlined$observable$3
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(@NotNull KProperty<?> property, Integer oldValue, Integer newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = newValue.intValue();
                oldValue.intValue();
                this.getDayPosition().postValue(Integer.valueOf(iIntValue));
            }
        };
        this.weekDisplayText = new MutableLiveData<>();
        this.isConfirmButtonEnabled = new MutableLiveData<>(Boolean.TRUE);
        this.confirmButtonText = new MutableLiveData<>("确认");
        this.isButtonStateChanged = new MutableLiveData<>(bool);
        this.currentSemester = new MutableLiveData<>();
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
    public final MutableLiveData<String> getSuccessMessage() {
        return this.successMessage;
    }

    @NotNull
    public final List<String> getYearData() {
        return this.yearDataList;
    }

    @NotNull
    public final List<String> getMonthData() {
        return this.monthDataList;
    }

    @NotNull
    public final List<String> getDayData() {
        return this.dayDataList;
    }

    @NotNull
    public final MutableLiveData<Integer> getYearPosition() {
        return this.yearPosition;
    }

    @NotNull
    public final MutableLiveData<Integer> getMonthPosition() {
        return this.monthPosition;
    }

    @NotNull
    public final MutableLiveData<Integer> getDayPosition() {
        return this.dayPosition;
    }

    public final int getCurrentYearPos() {
        return ((Number) this.currentYearPos.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final void setCurrentYearPos(int i) {
        this.currentYearPos.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public final int getCurrentMonthPos() {
        return ((Number) this.currentMonthPos.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public final void setCurrentMonthPos(int i) {
        this.currentMonthPos.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final int getCurrentDayPos() {
        return ((Number) this.currentDayPos.getValue(this, $$delegatedProperties[2])).intValue();
    }

    public final void setCurrentDayPos(int i) {
        this.currentDayPos.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    @NotNull
    public final MutableLiveData<String> getWeekDisplayText() {
        return this.weekDisplayText;
    }

    @NotNull
    public final MutableLiveData<Boolean> isConfirmButtonEnabled() {
        return this.isConfirmButtonEnabled;
    }

    @NotNull
    public final MutableLiveData<String> getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final void initializeData() {
        setupDatePickerData();
        loadCurrentSemesterData();
    }

    public final void setupDatePickerData() {
        ArrayList arrayList = new ArrayList();
        int i = Calendar.getInstance().get(1);
        int i2 = 0;
        for (int i3 = 0; i3 < 10; i3++) {
            StringBuilder sb = new StringBuilder();
            sb.append((i + i3) - 5);
            sb.append((char) 24180);
            arrayList.add(sb.toString());
        }
        this.yearDataList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        while (i2 < 12) {
            StringBuilder sb2 = new StringBuilder();
            i2++;
            sb2.append(i2);
            sb2.append((char) 26376);
            arrayList2.add(sb2.toString());
        }
        this.monthDataList = arrayList2;
        updateDayData(31);
    }

    public final void updateDayData(int maxDays) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < maxDays) {
            StringBuilder sb = new StringBuilder();
            i++;
            sb.append(i);
            sb.append((char) 26085);
            arrayList.add(sb.toString());
        }
        this.dayDataList = arrayList;
    }

    public final void updateDaysForSelectedMonth(int yearPos, int monthPos) {
        if (yearPos >= this.yearDataList.size() || monthPos >= this.monthDataList.size()) {
            return;
        }
        int i = monthPos + 1;
        int iExtractYear = extractYear(this.yearDataList.get(yearPos));
        int i2 = 31;
        switch (i) {
            case 2:
                i2 = !isLeapYear(iExtractYear) ? 28 : 29;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                i2 = 30;
                break;
        }
        updateDayData(i2);
    }

    public final boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public final int extractYear(String yearString) {
        return Integer.parseInt(StringsKt__StringsJVMKt.replace$default(yearString, "年", "", false, 4, (Object) null));
    }

    public final void loadCurrentSemesterData() {
        try {
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            if (currentSemesterInfo != null) {
                this.currentSemester.postValue(currentSemesterInfo);
                if (currentSemesterInfo.getStartDate() != null) {
                    String startDate = currentSemesterInfo.getStartDate();
                    Intrinsics.checkNotNull(startDate);
                    Calendar startDate2 = parseStartDate(startDate);
                    if (startDate2 != null) {
                        setDatePickersToDate(startDate2);
                        return;
                    }
                }
            }
            setupInitialDate();
        } catch (Exception e) {
            handleError("加载学期数据失败", e);
            setupInitialDate();
        }
    }

    public final Calendar parseStartDate(String startDateString) {
        Date date;
        try {
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault());
            try {
                try {
                    date = simpleDateFormat.parse(startDateString);
                } catch (ParseException unused) {
                    date = simpleDateFormat2.parse(startDateString);
                }
            } catch (ParseException unused2) {
                date = null;
            }
            if (date == null) {
                return null;
            }
            calendar.setTime(date);
            return calendar;
        } catch (Exception unused3) {
            return null;
        }
    }

    public final void setDatePickersToDate(Calendar calendar) {
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        List<String> list = this.yearDataList;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append((char) 24180);
        int iIndexOf = list.indexOf(sb.toString());
        List<String> list2 = this.monthDataList;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i2);
        sb2.append((char) 26376);
        int iIndexOf2 = list2.indexOf(sb2.toString());
        updateDaysForSelectedMonth(RangesKt___RangesKt.coerceAtLeast(iIndexOf, 0), RangesKt___RangesKt.coerceAtLeast(iIndexOf2, 0));
        List<String> list3 = this.dayDataList;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i3);
        sb3.append((char) 26085);
        int iIndexOf3 = list3.indexOf(sb3.toString());
        if (iIndexOf >= 0) {
            setCurrentYearPos(iIndexOf);
        }
        if (iIndexOf2 >= 0) {
            setCurrentMonthPos(iIndexOf2);
        }
        if (iIndexOf3 >= 0) {
            setCurrentDayPos(iIndexOf3);
        }
        this.initialDate = formatDateFromCalendar(calendar);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221801(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$setDatePickersToDate$1 */
    /* JADX INFO: compiled from: SemesterSettingsViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$setDatePickersToDate$1", m86453f = "SemesterSettingsViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221801(Continuation<? super C221801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterSettingsViewModel.this.new C221801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SemesterSettingsViewModel.this.refreshWeekDisplay();
            SemesterSettingsViewModel.this.updateConfirmButtonState();
            return Unit.INSTANCE;
        }
    }

    public final String formatDateFromCalendar(Calendar calendar) {
        return formatDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    public final void setupInitialDate() {
        int i = Calendar.getInstance().get(1);
        List<String> list = this.yearDataList;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append((char) 24180);
        int iIndexOf = list.indexOf(sb.toString());
        List<String> list2 = this.monthDataList;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(9);
        sb2.append((char) 26376);
        int iIndexOf2 = list2.indexOf(sb2.toString());
        if (iIndexOf >= 0) {
            setCurrentYearPos(iIndexOf);
        }
        if (iIndexOf2 >= 0) {
            setCurrentMonthPos(iIndexOf2);
        }
        updateDaysForSelectedMonth(RangesKt___RangesKt.coerceAtLeast(iIndexOf, 0), RangesKt___RangesKt.coerceAtLeast(iIndexOf2, 0));
        List<String> list3 = this.dayDataList;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(1);
        sb3.append((char) 26085);
        int iIndexOf3 = list3.indexOf(sb3.toString());
        if (iIndexOf3 >= 0) {
            setCurrentDayPos(iIndexOf3);
        }
        this.initialDate = formatDate(i, 9, 1);
        updateConfirmButtonState();
    }

    public final void onPickerPositionChanged(int yearPos, int monthPos, int dayPos) {
        setCurrentYearPos(yearPos);
        setCurrentMonthPos(monthPos);
        setCurrentDayPos(dayPos);
        updateDaysForSelectedMonth(yearPos, monthPos);
        refreshWeekDisplay();
        updateConfirmButtonState();
    }

    public final void refreshWeekDisplay() {
        try {
            String currentDate = getCurrentDate();
            String selectedDate = getSelectedDate();
            if (currentDate.length() != 0 && selectedDate.length() != 0) {
                int iCalculateWeekNumber = calculateWeekNumber(currentDate, selectedDate);
                String string = "假期中";
                if (iCalculateWeekNumber >= 1 && iCalculateWeekNumber <= 25) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((char) 31532);
                    sb.append(iCalculateWeekNumber);
                    sb.append((char) 21608);
                    string = sb.toString();
                }
                this.weekDisplayText.postValue(string);
                return;
            }
            this.weekDisplayText.postValue("日期无效");
        } catch (Exception e) {
            handleError("计算周数失败", e);
            this.weekDisplayText.postValue("计算失败");
        }
    }

    public final String getCurrentDate() {
        try {
            Calendar calendar = Calendar.getInstance();
            return formatDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        } catch (Exception unused) {
            return "";
        }
    }

    public final String getSelectedDate() {
        try {
            int currentYearPos = getCurrentYearPos();
            int currentMonthPos = getCurrentMonthPos();
            int currentDayPos = getCurrentDayPos();
            if (currentYearPos < this.yearDataList.size() && currentMonthPos >= 0 && currentDayPos >= 0) {
                return formatDate(extractYear(this.yearDataList.get(currentYearPos)), currentMonthPos + 1, currentDayPos + 1);
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public final String formatDate(int year, int month, int day) {
        String strValueOf;
        String strValueOf2;
        if (month < 10) {
            StringBuilder sb = new StringBuilder();
            sb.append('0');
            sb.append(month);
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(month);
        }
        if (day < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(day);
            strValueOf2 = sb2.toString();
        } else {
            strValueOf2 = String.valueOf(day);
        }
        return year + '-' + strValueOf + '-' + strValueOf2;
    }

    public final int calculateWeekNumber(String currentDate, String selectedDate) {
        return CourseDateUtils.INSTANCE.calculateWeekNumber(currentDate, selectedDate, oOO000o.OooO00o);
    }

    public final void updateConfirmButtonState() {
        try {
            String selectedDate = getSelectedDate();
            String str = this.initialDate;
            this.isButtonStateChanged.postValue(Boolean.valueOf((str == null || Intrinsics.areEqual(selectedDate, str) || selectedDate.length() <= 0) ? false : true));
        } catch (Exception unused) {
            this.isButtonStateChanged.postValue(Boolean.FALSE);
        }
    }

    public static /* synthetic */ void handleError$default(SemesterSettingsViewModel semesterSettingsViewModel, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        semesterSettingsViewModel.handleError(str, th);
    }

    public final void handleError(String message, Throwable exception) {
        if (exception != null) {
            message = message + ResponseProtocolType.COMMENT + exception.getMessage();
        }
        this.errorMessage.postValue(message);
    }

    public final void saveSettings() {
        SemesterInfo value = this.currentSemester.getValue();
        if (value == null) {
            handleError$default(this, "获取当前学期信息失败", null, 2, null);
            return;
        }
        String selectedDate = getSelectedDate();
        if (selectedDate.length() == 0) {
            handleError$default(this, "获取选择日期失败", null, 2, null);
            return;
        }
        String str = this.initialDate;
        if (str != null && !Intrinsics.areEqual(selectedDate, str)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221791(value, selectedDate, null), 3, null);
        } else {
            handleError$default(this, "开学日期未发生变化", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$saveSettings$1 */
    /* JADX INFO: compiled from: SemesterSettingsViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.settings.SemesterSettingsViewModel$saveSettings$1", m86453f = "SemesterSettingsViewModel.kt", m86454i = {}, m86455l = {487, 490}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semester;
        final /* synthetic */ String $startDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221791(SemesterInfo semesterInfo, String str, Continuation<? super C221791> continuation) {
            super(2, continuation);
            this.$semester = semesterInfo;
            this.$startDate = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterSettingsViewModel.this.new C221791(this.$semester, this.$startDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                } catch (Exception e) {
                    SemesterSettingsViewModel.this.handleError("设置失败", e);
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SemesterSettingsViewModel.this.isLoading().postValue(Boxing.boxBoolean(true));
                    SemesterSettingsViewModel.this.isConfirmButtonEnabled().postValue(Boxing.boxBoolean(false));
                    SemesterSettingsViewModel.this.getConfirmButtonText().postValue("保存中...");
                    SwitchSemesterRepository switchSemesterRepository = SemesterSettingsViewModel.this.repository;
                    String id = this.$semester.getId();
                    String str = this.$startDate;
                    this.label = 1;
                    if (switchSemesterRepository.updateSemesterStartDate(id, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        SemesterSettingsViewModel.this.getSuccessMessage().postValue("开学日期设置成功");
                        SemesterSettingsViewModel.this.initialDate = this.$startDate;
                        SemesterSettingsViewModel.this.updateConfirmButtonState();
                        SemesterInfoManager.INSTANCE.switchToSemester(this.$semester);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$semester.setStartDate(this.$startDate);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                SemesterInfo semesterInfo = this.$semester;
                this.label = 2;
                if (SemesterInfoManager.updateSemesterInfo$default(semesterInfoManager, semesterInfo, false, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SemesterSettingsViewModel.this.getSuccessMessage().postValue("开学日期设置成功");
                SemesterSettingsViewModel.this.initialDate = this.$startDate;
                SemesterSettingsViewModel.this.updateConfirmButtonState();
                SemesterInfoManager.INSTANCE.switchToSemester(this.$semester);
                return Unit.INSTANCE;
            } finally {
                SemesterSettingsViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                SemesterSettingsViewModel.this.isConfirmButtonEnabled().postValue(Boxing.boxBoolean(true));
                SemesterSettingsViewModel.this.getConfirmButtonText().postValue("确认");
            }
        }
    }
}
