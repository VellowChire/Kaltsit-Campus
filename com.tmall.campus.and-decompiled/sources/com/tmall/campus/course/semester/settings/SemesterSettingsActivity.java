package com.tmall.campus.course.semester.settings;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.semester.settings.SemesterSettingsActivity;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterSettingsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\b\u0010 \u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/course/semester/settings/SemesterSettingsActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", "centerTitle", "Landroid/widget/TextView;", "confirmButton", "dayPicker", "Lcom/tmall/campus/ui/widget/wheelpicker/WheelPicker;", "monthPicker", "viewModel", "Lcom/tmall/campus/course/semester/settings/SemesterSettingsViewModel;", "weekNumberTextView", "yearPicker", "getLayoutId", "", "getTrackPageName", "", "initStatusBar", "", "initView", "initViewModel", "initializeViews", "observeViewModel", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "onPickerPositionChanged", "setupDatePickers", "setupPickerData", "setupPickerListeners", "setupTitleBar", "startWork", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SemesterSettingsActivity extends BaseActivity implements View.OnClickListener {

    @NotNull
    public static final String TAG = "SemesterSettingsActivity";
    public TextView centerTitle;
    public TextView confirmButton;
    public WheelPicker dayPicker;
    public WheelPicker monthPicker;
    public SemesterSettingsViewModel viewModel;
    public TextView weekNumberTextView;
    public WheelPicker yearPicker;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_semester_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initStatusBar();
        initViewModel();
        setupTitleBar();
        initializeViews();
        setupDatePickers();
        observeViewModel();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return "page_semester_settings";
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    private final void initViewModel() {
        this.viewModel = (SemesterSettingsViewModel) new ViewModelProvider(this).get(SemesterSettingsViewModel.class);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$startWork$1 */
    /* JADX INFO: compiled from: SemesterSettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.settings.SemesterSettingsActivity$startWork$1", m86453f = "SemesterSettingsActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221781(Continuation<? super C221781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterSettingsActivity.this.new C221781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterSettingsViewModel semesterSettingsViewModel = SemesterSettingsActivity.this.viewModel;
                if (semesterSettingsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    semesterSettingsViewModel = null;
                }
                semesterSettingsViewModel.initializeData();
                SemesterSettingsActivity.this.setupPickerData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C221781(null), 3, null);
    }

    public final void setupTitleBar() {
        View viewFindViewById = findViewById(R$id.tv_center_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.centerTitle = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centerTitle");
            textView = null;
        }
        textView.setVisibility(0);
        textView.setText(getString(R$string.semester_start_date));
    }

    public final void initializeViews() {
        View viewFindViewById = findViewById(R$id.tv_week_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.weekNumberTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.wp_year_selector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.yearPicker = (WheelPicker) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.wp_month_selector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.monthPicker = (WheelPicker) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.wp_day_selector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.dayPicker = (WheelPicker) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.confirmButton = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            textView = null;
        }
        textView.setOnClickListener(this);
        findViewById(R$id.iv_back).setOnClickListener(this);
    }

    public final void setupDatePickers() {
        setupPickerListeners();
    }

    public final void setupPickerData() {
        WheelPicker wheelPicker = this.yearPicker;
        SemesterSettingsViewModel semesterSettingsViewModel = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        SemesterSettingsViewModel semesterSettingsViewModel2 = this.viewModel;
        if (semesterSettingsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel2 = null;
        }
        wheelPicker.setData(semesterSettingsViewModel2.getYearData());
        WheelPicker wheelPicker2 = this.monthPicker;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker2 = null;
        }
        SemesterSettingsViewModel semesterSettingsViewModel3 = this.viewModel;
        if (semesterSettingsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel3 = null;
        }
        wheelPicker2.setData(semesterSettingsViewModel3.getMonthData());
        WheelPicker wheelPicker3 = this.dayPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
            wheelPicker3 = null;
        }
        SemesterSettingsViewModel semesterSettingsViewModel4 = this.viewModel;
        if (semesterSettingsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            semesterSettingsViewModel = semesterSettingsViewModel4;
        }
        wheelPicker3.setData(semesterSettingsViewModel.getDayData());
    }

    public final void setupPickerListeners() {
        WheelPicker wheelPicker = this.yearPicker;
        WheelPicker wheelPicker2 = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        wheelPicker.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda0
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker3, Object obj, int i) {
                SemesterSettingsActivity.setupPickerListeners$lambda$1(this.f$0, wheelPicker3, obj, i);
            }
        });
        WheelPicker wheelPicker3 = this.monthPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker3 = null;
        }
        wheelPicker3.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker4, Object obj, int i) {
                SemesterSettingsActivity.setupPickerListeners$lambda$2(this.f$0, wheelPicker4, obj, i);
            }
        });
        WheelPicker wheelPicker4 = this.dayPicker;
        if (wheelPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
        } else {
            wheelPicker2 = wheelPicker4;
        }
        wheelPicker2.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda2
            @Override // com.tmall.campus.ui.widget.wheelpicker.WheelPicker.OnItemSelectedListener
            public final void onItemSelected(WheelPicker wheelPicker5, Object obj, int i) {
                SemesterSettingsActivity.setupPickerListeners$lambda$3(this.f$0, wheelPicker5, obj, i);
            }
        });
    }

    public static final void setupPickerListeners$lambda$1(SemesterSettingsActivity this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onPickerPositionChanged();
    }

    public static final void setupPickerListeners$lambda$2(SemesterSettingsActivity this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onPickerPositionChanged();
    }

    public static final void setupPickerListeners$lambda$3(SemesterSettingsActivity this$0, WheelPicker wheelPicker, Object obj, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onPickerPositionChanged();
    }

    public final void onPickerPositionChanged() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                SemesterSettingsActivity.onPickerPositionChanged$lambda$4(this.f$0);
            }
        }, 100L);
    }

    public static final void onPickerPositionChanged$lambda$4(SemesterSettingsActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WheelPicker wheelPicker = this$0.yearPicker;
        SemesterSettingsViewModel semesterSettingsViewModel = null;
        if (wheelPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
            wheelPicker = null;
        }
        int currentItemPosition = wheelPicker.getCurrentItemPosition();
        WheelPicker wheelPicker2 = this$0.monthPicker;
        if (wheelPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
            wheelPicker2 = null;
        }
        int currentItemPosition2 = wheelPicker2.getCurrentItemPosition();
        WheelPicker wheelPicker3 = this$0.dayPicker;
        if (wheelPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
            wheelPicker3 = null;
        }
        int currentItemPosition3 = wheelPicker3.getCurrentItemPosition();
        SemesterSettingsViewModel semesterSettingsViewModel2 = this$0.viewModel;
        if (semesterSettingsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            semesterSettingsViewModel = semesterSettingsViewModel2;
        }
        semesterSettingsViewModel.onPickerPositionChanged(currentItemPosition, currentItemPosition2, currentItemPosition3);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$1 */
    /* JADX INFO: compiled from: SemesterSettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "position", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Integer;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C221661 extends Lambda implements Function1<Integer, Unit> {
        public C221661() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke2(num);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(SemesterSettingsActivity this$0, Integer num) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            WheelPicker wheelPicker = this$0.yearPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
                wheelPicker = null;
            }
            Intrinsics.checkNotNull(num);
            wheelPicker.setSelectedItemPosition(num.intValue(), true);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Integer num) {
            WheelPicker wheelPicker = SemesterSettingsActivity.this.yearPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yearPicker");
                wheelPicker = null;
            }
            final SemesterSettingsActivity semesterSettingsActivity = SemesterSettingsActivity.this;
            wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SemesterSettingsActivity.C221661.invoke$lambda$0(semesterSettingsActivity, num);
                }
            });
        }
    }

    private final void observeViewModel() {
        SemesterSettingsViewModel semesterSettingsViewModel = this.viewModel;
        SemesterSettingsViewModel semesterSettingsViewModel2 = null;
        if (semesterSettingsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel = null;
        }
        MutableLiveData<Integer> yearPosition = semesterSettingsViewModel.getYearPosition();
        final C221661 c221661 = new C221661();
        yearPosition.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$5(c221661, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel3 = this.viewModel;
        if (semesterSettingsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel3 = null;
        }
        MutableLiveData<Integer> monthPosition = semesterSettingsViewModel3.getMonthPosition();
        final C221682 c221682 = new C221682();
        monthPosition.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$6(c221682, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel4 = this.viewModel;
        if (semesterSettingsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel4 = null;
        }
        MutableLiveData<Integer> dayPosition = semesterSettingsViewModel4.getDayPosition();
        final C221703 c221703 = new C221703();
        dayPosition.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$7(c221703, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel5 = this.viewModel;
        if (semesterSettingsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel5 = null;
        }
        MutableLiveData<String> weekDisplayText = semesterSettingsViewModel5.getWeekDisplayText();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.4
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
                TextView textView = SemesterSettingsActivity.this.weekNumberTextView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("weekNumberTextView");
                    textView = null;
                }
                textView.setText(str);
            }
        };
        weekDisplayText.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$8(function1, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel6 = this.viewModel;
        if (semesterSettingsViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel6 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsConfirmButtonEnabled = semesterSettingsViewModel6.isConfirmButtonEnabled();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.5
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
                TextView textView = SemesterSettingsActivity.this.confirmButton;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
                    textView = null;
                }
                Intrinsics.checkNotNull(bool);
                textView.setEnabled(bool.booleanValue());
            }
        };
        mutableLiveDataIsConfirmButtonEnabled.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$9(function12, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel7 = this.viewModel;
        if (semesterSettingsViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel7 = null;
        }
        MutableLiveData<String> confirmButtonText = semesterSettingsViewModel7.getConfirmButtonText();
        final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.6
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
                TextView textView = SemesterSettingsActivity.this.confirmButton;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
                    textView = null;
                }
                textView.setText(str);
            }
        };
        confirmButtonText.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$10(function13, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel8 = this.viewModel;
        if (semesterSettingsViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel8 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsLoading = semesterSettingsViewModel8.isLoading();
        final Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.7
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
                    SemesterSettingsActivity.this.showLoading();
                } else {
                    SemesterSettingsActivity.this.hideLoading();
                }
            }
        };
        mutableLiveDataIsLoading.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$11(function14, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel9 = this.viewModel;
        if (semesterSettingsViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterSettingsViewModel9 = null;
        }
        MutableLiveData<String> errorMessage = semesterSettingsViewModel9.getErrorMessage();
        final C221768 c221768 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.8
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
        errorMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$12(c221768, obj);
            }
        });
        SemesterSettingsViewModel semesterSettingsViewModel10 = this.viewModel;
        if (semesterSettingsViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            semesterSettingsViewModel2 = semesterSettingsViewModel10;
        }
        MutableLiveData<String> successMessage = semesterSettingsViewModel2.getSuccessMessage();
        final Function1<String, Unit> function15 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity.observeViewModel.9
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
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    CourseToast.showToast(str);
                    SemesterSettingsActivity.this.finish();
                }
            }
        };
        successMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterSettingsActivity.observeViewModel$lambda$13(function15, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$2 */
    /* JADX INFO: compiled from: SemesterSettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "position", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Integer;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C221682 extends Lambda implements Function1<Integer, Unit> {
        public C221682() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke2(num);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(SemesterSettingsActivity this$0, Integer num) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            WheelPicker wheelPicker = this$0.monthPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
                wheelPicker = null;
            }
            Intrinsics.checkNotNull(num);
            wheelPicker.setSelectedItemPosition(num.intValue(), true);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Integer num) {
            WheelPicker wheelPicker = SemesterSettingsActivity.this.monthPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("monthPicker");
                wheelPicker = null;
            }
            final SemesterSettingsActivity semesterSettingsActivity = SemesterSettingsActivity.this;
            wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SemesterSettingsActivity.C221682.invoke$lambda$0(semesterSettingsActivity, num);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$3 */
    /* JADX INFO: compiled from: SemesterSettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "position", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Integer;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C221703 extends Lambda implements Function1<Integer, Unit> {
        public C221703() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke2(num);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(SemesterSettingsActivity this$0, Integer num) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            WheelPicker wheelPicker = this$0.dayPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
                wheelPicker = null;
            }
            Intrinsics.checkNotNull(num);
            wheelPicker.setSelectedItemPosition(num.intValue(), true);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Integer num) {
            WheelPicker wheelPicker = SemesterSettingsActivity.this.dayPicker;
            if (wheelPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayPicker");
                wheelPicker = null;
            }
            final SemesterSettingsActivity semesterSettingsActivity = SemesterSettingsActivity.this;
            wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.semester.settings.SemesterSettingsActivity$observeViewModel$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SemesterSettingsActivity.C221703.invoke$lambda$0(semesterSettingsActivity, num);
                }
            });
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != R$id.tv_confirm) {
            if (id == R$id.iv_back) {
                finish();
            }
        } else {
            SemesterSettingsViewModel semesterSettingsViewModel = this.viewModel;
            if (semesterSettingsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                semesterSettingsViewModel = null;
            }
            semesterSettingsViewModel.saveSettings();
        }
    }
}
