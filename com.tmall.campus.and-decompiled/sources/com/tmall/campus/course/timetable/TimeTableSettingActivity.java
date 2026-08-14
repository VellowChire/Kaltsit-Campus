package com.tmall.campus.course.timetable;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$color;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.timetable.TimeTableSettingItem;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/course/timeTableSetting")
@Metadata(m86442d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0016J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0016J\u0010\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\u0019H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002J\b\u0010/\u001a\u00020\u0019H\u0002J\b\u00100\u001a\u00020\u0019H\u0002J<\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00152\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001907H\u0002J*\u00108\u001a\u00020\u00192\u0006\u00109\u001a\u00020:2\u0018\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190;H\u0002J\b\u0010<\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", "adapter", "Lcom/tmall/campus/course/timetable/TimeTableSettingAdapter;", "centerTitle", "Landroid/widget/TextView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "rightText", "viewModel", "Lcom/tmall/campus/course/timetable/TimeTableSettingViewModel;", "buildAdapterItems", "", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "buildPeriodItems", "periodType", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "buildSettingItems", "getLayoutId", "", "getTrackPageName", "", "handleBackAction", "", "handleSectionCountChange", TypedValues.CycleType.S_WAVE_PERIOD, "isIncrease", "", "handleSettingClick", "settingType", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "initRecyclerView", "initStatusBar", "initView", "initViewComponents", "initViewModel", "loadInitialData", "observeViewModel", "onBackPressed", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setupAdapterListeners", "setupClickListeners", "showBreakDurationPicker", "showClassDurationPicker", "showExitConfirmDialog", "showMinutePicker", "title", "currentValue", "minValue", "maxValue", "onConfirm", "Lkotlin/Function1;", "showTimeRangePickerDialog", "item", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "Lkotlin/Function2;", "updateAdapterItems", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTimeTableSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeTableSettingActivity.kt\ncom/tmall/campus/course/timetable/TimeTableSettingActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,463:1\n1855#2,2:464\n1864#2,3:466\n1549#2:470\n1620#2,3:471\n27#3:469\n1#4:474\n*S KotlinDebug\n*F\n+ 1 TimeTableSettingActivity.kt\ncom/tmall/campus/course/timetable/TimeTableSettingActivity\n*L\n185#1:464,2\n290#1:466,3\n412#1:470\n412#1:471,3\n399#1:469\n*E\n"})
public final class TimeTableSettingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TimeTableSettingAdapter adapter;
    public TextView centerTitle;
    public RecyclerView recyclerView;
    public TextView rightText;
    public TimeTableSettingViewModel viewModel;

    /* JADX INFO: compiled from: TimeTableSettingActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TimeTableSettingItem.SettingType.values().length];
            try {
                iArr[TimeTableSettingItem.SettingType.CLASS_DURATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeTableSettingItem.SettingType.BREAK_DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TimeTableConstants$PeriodType.values().length];
            try {
                iArr2[TimeTableConstants$PeriodType.MORNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TimeTableConstants$PeriodType.AFTERNOON.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TimeTableConstants$PeriodType.EVENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingActivity$Companion;", "", "()V", "KEY_TIME_TABLE", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "data", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @Nullable CourseTimeTableWrapper data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) TimeTableSettingActivity.class);
            if (data != null) {
                intent.putExtra("timeTable", data);
            }
            context.startActivity(intent);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_time_table_setting;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initStatusBar();
        initViewComponents();
        initRecyclerView();
        initViewModel();
        setupClickListeners();
        observeViewModel();
        loadInitialData();
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    private final void initViewComponents() {
        View viewFindViewById = findViewById(R$id.tv_center_title);
        TextView textView = (TextView) viewFindViewById;
        textView.setVisibility(0);
        textView.setText(Resource.getString(R$string.default_time_table));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.centerTitle = textView;
        View viewFindViewById2 = findViewById(R$id.tv_right_text);
        TextView textView2 = (TextView) viewFindViewById2;
        textView2.setVisibility(0);
        textView2.setText(Resource.getString(R$string.save_and_use));
        textView2.setTextColor(getColor(R$color.semester_text_blue));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.rightText = textView2;
        View viewFindViewById3 = findViewById(R$id.rv_time_table_settings);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
    }

    private final void initRecyclerView() {
        this.adapter = new TimeTableSettingAdapter(this);
        RecyclerView recyclerView = this.recyclerView;
        TimeTableSettingAdapter timeTableSettingAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        TimeTableSettingAdapter timeTableSettingAdapter2 = this.adapter;
        if (timeTableSettingAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            timeTableSettingAdapter = timeTableSettingAdapter2;
        }
        recyclerView.setAdapter(timeTableSettingAdapter);
        setupAdapterListeners();
    }

    private final void initViewModel() {
        this.viewModel = (TimeTableSettingViewModel) new ViewModelProvider(this).get(TimeTableSettingViewModel.class);
    }

    private final void setupAdapterListeners() {
        TimeTableSettingAdapter timeTableSettingAdapter = this.adapter;
        if (timeTableSettingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            timeTableSettingAdapter = null;
        }
        timeTableSettingAdapter.setOnSettingClickListener(new Function1<TimeTableSettingItem.SettingType, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$setupAdapterListeners$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TimeTableSettingItem.SettingType settingType) {
                invoke2(settingType);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TimeTableSettingItem.SettingType settingType) {
                Intrinsics.checkNotNullParameter(settingType, "settingType");
                this.this$0.handleSettingClick(settingType);
            }
        });
        timeTableSettingAdapter.setOnSectionCountChangeListener(new Function2<String, Boolean, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$setupAdapterListeners$1$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String period, boolean z) {
                Intrinsics.checkNotNullParameter(period, "period");
                this.this$0.handleSectionCountChange(period, z);
            }
        });
        timeTableSettingAdapter.setOnScheduleClickListener(new Function3<CourseTimeTableItem, String, Integer, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$setupAdapterListeners$1$3
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(CourseTimeTableItem courseTimeTableItem, String str, Integer num) {
                invoke(courseTimeTableItem, str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull final CourseTimeTableItem item, @NotNull final String period, final int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(period, "period");
                final TimeTableSettingActivity timeTableSettingActivity = this.this$0;
                timeTableSettingActivity.showTimeRangePickerDialog(item, new Function2<String, String, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$setupAdapterListeners$1$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, String str2) {
                        invoke2(str, str2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String startTime, @NotNull String endTime) {
                        Intrinsics.checkNotNullParameter(startTime, "startTime");
                        Intrinsics.checkNotNullParameter(endTime, "endTime");
                        TimeTableSettingViewModel timeTableSettingViewModel = timeTableSettingActivity.viewModel;
                        if (timeTableSettingViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            timeTableSettingViewModel = null;
                        }
                        timeTableSettingViewModel.updateScheduleTime(item, startTime, endTime, period, i);
                    }
                });
            }
        });
    }

    private final void setupClickListeners() {
        findViewById(R$id.iv_back).setOnClickListener(this);
        TextView textView = this.rightText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
            textView = null;
        }
        textView.setOnClickListener(this);
    }

    public final void handleSettingClick(TimeTableSettingItem.SettingType settingType) {
        int i = WhenMappings.$EnumSwitchMapping$0[settingType.ordinal()];
        if (i == 1) {
            showClassDurationPicker();
        } else {
            if (i != 2) {
                return;
            }
            showBreakDurationPicker();
        }
    }

    public final void handleSectionCountChange(String period, boolean isIncrease) {
        TimeTableConstants$PeriodType timeTableConstants$PeriodTypeFromDisplayName = TimeTableConstants$PeriodType.INSTANCE.fromDisplayName(period);
        if (timeTableConstants$PeriodTypeFromDisplayName == null) {
            return;
        }
        TimeTableSettingViewModel timeTableSettingViewModel = null;
        if (isIncrease) {
            TimeTableSettingViewModel timeTableSettingViewModel2 = this.viewModel;
            if (timeTableSettingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                timeTableSettingViewModel = timeTableSettingViewModel2;
            }
            timeTableSettingViewModel.increaseClassCount(timeTableConstants$PeriodTypeFromDisplayName);
            return;
        }
        TimeTableSettingViewModel timeTableSettingViewModel3 = this.viewModel;
        if (timeTableSettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            timeTableSettingViewModel = timeTableSettingViewModel3;
        }
        timeTableSettingViewModel.decreaseClassCount(timeTableConstants$PeriodTypeFromDisplayName);
    }

    private final void observeViewModel() {
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        TimeTableSettingViewModel timeTableSettingViewModel2 = null;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        MutableLiveData<String> timeTableName = timeTableSettingViewModel.getTimeTableName();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity.observeViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                TextView textView = TimeTableSettingActivity.this.centerTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("centerTitle");
                    textView = null;
                }
                textView.setText(str);
                TimeTableSettingActivity.this.updateAdapterItems();
            }
        };
        timeTableName.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableSettingActivity.observeViewModel$lambda$4(function1, obj);
            }
        });
        MutableLiveData[] mutableLiveDataArr = new MutableLiveData[8];
        TimeTableSettingViewModel timeTableSettingViewModel3 = this.viewModel;
        if (timeTableSettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel3 = null;
        }
        mutableLiveDataArr[0] = timeTableSettingViewModel3.getClassDuration();
        TimeTableSettingViewModel timeTableSettingViewModel4 = this.viewModel;
        if (timeTableSettingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel4 = null;
        }
        mutableLiveDataArr[1] = timeTableSettingViewModel4.getBreakDuration();
        TimeTableSettingViewModel timeTableSettingViewModel5 = this.viewModel;
        if (timeTableSettingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel5 = null;
        }
        mutableLiveDataArr[2] = timeTableSettingViewModel5.getMorningClassCount();
        TimeTableSettingViewModel timeTableSettingViewModel6 = this.viewModel;
        if (timeTableSettingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel6 = null;
        }
        mutableLiveDataArr[3] = timeTableSettingViewModel6.getAfternoonClassCount();
        TimeTableSettingViewModel timeTableSettingViewModel7 = this.viewModel;
        if (timeTableSettingViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel7 = null;
        }
        mutableLiveDataArr[4] = timeTableSettingViewModel7.getEveningClassCount();
        TimeTableSettingViewModel timeTableSettingViewModel8 = this.viewModel;
        if (timeTableSettingViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel8 = null;
        }
        mutableLiveDataArr[5] = timeTableSettingViewModel8.getMorningScheduleList();
        TimeTableSettingViewModel timeTableSettingViewModel9 = this.viewModel;
        if (timeTableSettingViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel9 = null;
        }
        mutableLiveDataArr[6] = timeTableSettingViewModel9.getAfternoonScheduleList();
        TimeTableSettingViewModel timeTableSettingViewModel10 = this.viewModel;
        if (timeTableSettingViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel10 = null;
        }
        mutableLiveDataArr[7] = timeTableSettingViewModel10.getEveningScheduleList();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) mutableLiveDataArr).iterator();
        while (it.hasNext()) {
            ((MutableLiveData) it.next()).observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TimeTableSettingActivity.observeViewModel$lambda$6$lambda$5(this.f$0, obj);
                }
            });
        }
        TimeTableSettingViewModel timeTableSettingViewModel11 = this.viewModel;
        if (timeTableSettingViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel11 = null;
        }
        MutableLiveData<String> toastMessage = timeTableSettingViewModel11.getToastMessage();
        final C221863 c221863 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity.observeViewModel.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    CourseToast.showToast(str);
                }
            }
        };
        toastMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableSettingActivity.observeViewModel$lambda$7(c221863, obj);
            }
        });
        TimeTableSettingViewModel timeTableSettingViewModel12 = this.viewModel;
        if (timeTableSettingViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            timeTableSettingViewModel2 = timeTableSettingViewModel12;
        }
        MutableLiveData<Boolean> saveResult = timeTableSettingViewModel2.getSaveResult();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity.observeViewModel.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    TimeTableSettingActivity.this.finish();
                }
            }
        };
        saveResult.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableSettingActivity.observeViewModel$lambda$8(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$6$lambda$5(TimeTableSettingActivity this$0, Object obj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateAdapterItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateAdapterItems() {
        List<TimeTableSettingItem> listBuildAdapterItems = buildAdapterItems();
        TimeTableSettingAdapter timeTableSettingAdapter = this.adapter;
        if (timeTableSettingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            timeTableSettingAdapter = null;
        }
        timeTableSettingAdapter.updateItems(listBuildAdapterItems);
    }

    public final List<TimeTableSettingItem> buildAdapterItems() {
        ArrayList arrayList = new ArrayList();
        TimeTableSettingItem.SpacerItem spacerItem = TimeTableSettingItem.SpacerItem.INSTANCE;
        arrayList.add(spacerItem);
        arrayList.addAll(buildSettingItems());
        arrayList.add(spacerItem);
        arrayList.addAll(buildPeriodItems(TimeTableConstants$PeriodType.MORNING));
        arrayList.add(spacerItem);
        arrayList.addAll(buildPeriodItems(TimeTableConstants$PeriodType.AFTERNOON));
        arrayList.add(spacerItem);
        arrayList.addAll(buildPeriodItems(TimeTableConstants$PeriodType.EVENING));
        arrayList.add(spacerItem);
        return arrayList;
    }

    public final List<TimeTableSettingItem> buildSettingItems() {
        TimeTableSettingItem.SettingItem[] settingItemArr = new TimeTableSettingItem.SettingItem[2];
        String string = Resource.getString(R$string.set_class_duration);
        StringBuilder sb = new StringBuilder();
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        TimeTableSettingViewModel timeTableSettingViewModel2 = null;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        Integer value = timeTableSettingViewModel.getClassDuration().getValue();
        if (value == null) {
            value = 45;
        }
        sb.append(value.intValue());
        sb.append(" min");
        settingItemArr[0] = new TimeTableSettingItem.SettingItem(string, sb.toString(), TimeTableSettingItem.SettingType.CLASS_DURATION);
        String string2 = Resource.getString(R$string.set_break_duration);
        StringBuilder sb2 = new StringBuilder();
        TimeTableSettingViewModel timeTableSettingViewModel3 = this.viewModel;
        if (timeTableSettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            timeTableSettingViewModel2 = timeTableSettingViewModel3;
        }
        Integer value2 = timeTableSettingViewModel2.getBreakDuration().getValue();
        if (value2 == null) {
            value2 = 15;
        }
        sb2.append(value2.intValue());
        sb2.append(" min");
        settingItemArr[1] = new TimeTableSettingItem.SettingItem(string2, sb2.toString(), TimeTableSettingItem.SettingType.BREAK_DURATION);
        return CollectionsKt__CollectionsKt.listOf((Object[]) settingItemArr);
    }

    public final List<TimeTableSettingItem> buildPeriodItems(TimeTableConstants$PeriodType periodType) {
        Triple triple;
        String string;
        ArrayList arrayList = new ArrayList();
        int[] iArr = WhenMappings.$EnumSwitchMapping$1;
        int i = iArr[periodType.ordinal()];
        int i2 = 0;
        TimeTableSettingViewModel timeTableSettingViewModel = null;
        if (i == 1) {
            TimeTableSettingViewModel timeTableSettingViewModel2 = this.viewModel;
            if (timeTableSettingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                timeTableSettingViewModel2 = null;
            }
            Integer value = timeTableSettingViewModel2.getMorningClassCount().getValue();
            if (value == null) {
                value = 0;
            }
            TimeTableSettingViewModel timeTableSettingViewModel3 = this.viewModel;
            if (timeTableSettingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                timeTableSettingViewModel = timeTableSettingViewModel3;
            }
            List<CourseTimeTableItem> value2 = timeTableSettingViewModel.getMorningScheduleList().getValue();
            if (value2 == null) {
                value2 = CollectionsKt__CollectionsKt.emptyList();
            }
            triple = new Triple(value, value2, Integer.valueOf(R$drawable.icon_morning));
        } else if (i == 2) {
            TimeTableSettingViewModel timeTableSettingViewModel4 = this.viewModel;
            if (timeTableSettingViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                timeTableSettingViewModel4 = null;
            }
            Integer value3 = timeTableSettingViewModel4.getAfternoonClassCount().getValue();
            if (value3 == null) {
                value3 = 0;
            }
            TimeTableSettingViewModel timeTableSettingViewModel5 = this.viewModel;
            if (timeTableSettingViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                timeTableSettingViewModel = timeTableSettingViewModel5;
            }
            List<CourseTimeTableItem> value4 = timeTableSettingViewModel.getAfternoonScheduleList().getValue();
            if (value4 == null) {
                value4 = CollectionsKt__CollectionsKt.emptyList();
            }
            triple = new Triple(value3, value4, Integer.valueOf(R$drawable.icon_afternoon));
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            TimeTableSettingViewModel timeTableSettingViewModel6 = this.viewModel;
            if (timeTableSettingViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                timeTableSettingViewModel6 = null;
            }
            Integer value5 = timeTableSettingViewModel6.getEveningClassCount().getValue();
            if (value5 == null) {
                value5 = 0;
            }
            TimeTableSettingViewModel timeTableSettingViewModel7 = this.viewModel;
            if (timeTableSettingViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                timeTableSettingViewModel = timeTableSettingViewModel7;
            }
            List<CourseTimeTableItem> value6 = timeTableSettingViewModel.getEveningScheduleList().getValue();
            if (value6 == null) {
                value6 = CollectionsKt__CollectionsKt.emptyList();
            }
            triple = new Triple(value5, value6, Integer.valueOf(R$drawable.icon_night));
        }
        Integer num = (Integer) triple.component1();
        List list = (List) triple.component2();
        int iIntValue = ((Number) triple.component3()).intValue();
        int i3 = iArr[periodType.ordinal()];
        if (i3 == 1) {
            string = getString(R$string.morning_class_section);
        } else if (i3 == 2) {
            string = getString(R$string.afternoon_class_section);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = getString(R$string.evening_class_section);
        }
        Intrinsics.checkNotNull(string);
        Intrinsics.checkNotNull(num);
        arrayList.add(new TimeTableSettingItem.SectionCountItem(string, iIntValue, num.intValue(), periodType.getDisplayName()));
        for (Object obj : list) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new TimeTableSettingItem.ScheduleItem((CourseTimeTableItem) obj, periodType.getDisplayName(), i2));
            i2 = i4;
        }
        return arrayList;
    }

    public final void loadInitialData() {
        CourseTimeTableWrapper courseTimeTableWrapper = (CourseTimeTableWrapper) getIntent().getParcelableExtra("timeTable");
        if (courseTimeTableWrapper != null) {
            TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
            if (timeTableSettingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                timeTableSettingViewModel = null;
            }
            timeTableSettingViewModel.loadTimeTableFromData(courseTimeTableWrapper);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.iv_back) {
            handleBackAction();
            return;
        }
        if (id == R$id.tv_right_text) {
            TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
            if (timeTableSettingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                timeTableSettingViewModel = null;
            }
            timeTableSettingViewModel.saveTimeTableSettings();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        handleBackAction();
    }

    public final void handleBackAction() {
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        if (timeTableSettingViewModel.isTimeTableChanged()) {
            showExitConfirmDialog();
        } else {
            finish();
        }
    }

    public final void showExitConfirmDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, null, Resource.getString(R$string.course_timetable_save_tooltips), Resource.getString(R$string.course_save_and_use), Resource.getString(R$string.cancel_button), 1, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$showExitConfirmDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    TimeTableSettingViewModel timeTableSettingViewModel = this.this$0.viewModel;
                    if (timeTableSettingViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        timeTableSettingViewModel = null;
                    }
                    timeTableSettingViewModel.saveTimeTableSettings();
                    return;
                }
                this.this$0.finish();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    public final void showClassDurationPicker() {
        String string = Resource.getString(R$string.set_class_duration);
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        Integer value = timeTableSettingViewModel.getClassDuration().getValue();
        if (value == null) {
            value = 45;
        }
        showMinutePicker(string, value.intValue(), 10, 120, new Function1<Integer, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity.showClassDurationPicker.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                TimeTableSettingViewModel timeTableSettingViewModel2 = TimeTableSettingActivity.this.viewModel;
                if (timeTableSettingViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    timeTableSettingViewModel2 = null;
                }
                timeTableSettingViewModel2.updateClassDuration(i);
                String string2 = TimeTableSettingActivity.this.getString(R$string.class_duration_set_to_minutes, String.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                CourseToast.showToast(string2);
            }
        });
    }

    public final void showBreakDurationPicker() {
        String string = Resource.getString(R$string.set_break_duration);
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        Integer value = timeTableSettingViewModel.getBreakDuration().getValue();
        if (value == null) {
            value = 15;
        }
        showMinutePicker(string, value.intValue(), 1, 60, new Function1<Integer, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity.showBreakDurationPicker.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                TimeTableSettingViewModel timeTableSettingViewModel2 = TimeTableSettingActivity.this.viewModel;
                if (timeTableSettingViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    timeTableSettingViewModel2 = null;
                }
                timeTableSettingViewModel2.updateBreakDuration(i);
                String string2 = TimeTableSettingActivity.this.getString(R$string.break_duration_set_to_minutes, String.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                CourseToast.showToast(string2);
            }
        });
    }

    public final void showMinutePicker(String title, int currentValue, final int minValue, int maxValue, final Function1<? super Integer, Unit> onConfirm) {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R$layout.dialog_minute_picker);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        ((TextView) dialog.findViewById(R$id.tv_title)).setText(title);
        final WheelPicker wheelPicker = (WheelPicker) dialog.findViewById(R$id.wp_minute_selector);
        IntRange intRange = new IntRange(minValue, maxValue);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(getString(R$string.minutes_unit_format, String.valueOf(((IntIterator) it).nextInt())));
        }
        wheelPicker.setData(arrayList);
        final int iCoerceIn = RangesKt___RangesKt.coerceIn(currentValue - minValue, 0, arrayList.size() - 1);
        wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                wheelPicker.setSelectedItemPosition(iCoerceIn);
            }
        });
        ((TextView) dialog.findViewById(R$id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeTableSettingActivity.showMinutePicker$lambda$16(dialog, view);
            }
        });
        ((TextView) dialog.findViewById(R$id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.timetable.TimeTableSettingActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeTableSettingActivity.showMinutePicker$lambda$17(wheelPicker, minValue, onConfirm, dialog, view);
            }
        });
        dialog.show();
    }

    public static final void showMinutePicker$lambda$16(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    public static final void showMinutePicker$lambda$17(WheelPicker wheelPicker, int i, Function1 onConfirm, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(onConfirm, "$onConfirm");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        onConfirm.invoke(Integer.valueOf(i + wheelPicker.getCurrentItemPosition()));
        dialog.dismiss();
    }

    public final void showTimeRangePickerDialog(CourseTimeTableItem item, Function2<? super String, ? super String, Unit> onConfirm) {
        String string = getString(R$string.section_class_title, String.valueOf(item.getSectionNO()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ArrayList arrayList = new ArrayList();
        TimeTableSettingViewModel timeTableSettingViewModel = this.viewModel;
        TimeTableSettingViewModel timeTableSettingViewModel2 = null;
        if (timeTableSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel = null;
        }
        List<CourseTimeTableItem> value = timeTableSettingViewModel.getMorningScheduleList().getValue();
        if (value != null) {
            Intrinsics.checkNotNull(value);
            arrayList.addAll(value);
        }
        TimeTableSettingViewModel timeTableSettingViewModel3 = this.viewModel;
        if (timeTableSettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableSettingViewModel3 = null;
        }
        List<CourseTimeTableItem> value2 = timeTableSettingViewModel3.getAfternoonScheduleList().getValue();
        if (value2 != null) {
            Intrinsics.checkNotNull(value2);
            arrayList.addAll(value2);
        }
        TimeTableSettingViewModel timeTableSettingViewModel4 = this.viewModel;
        if (timeTableSettingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            timeTableSettingViewModel2 = timeTableSettingViewModel4;
        }
        List<CourseTimeTableItem> value3 = timeTableSettingViewModel2.getEveningScheduleList().getValue();
        if (value3 != null) {
            Intrinsics.checkNotNull(value3);
            arrayList.addAll(value3);
        }
        new TimeRangePickerDialog(this, string, item.getStartTime(), item.getEndTime(), item.getSectionNO(), arrayList, onConfirm).show();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_time_table_setting";
    }
}
