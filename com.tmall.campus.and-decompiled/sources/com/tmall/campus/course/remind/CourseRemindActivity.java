package com.tmall.campus.course.remind;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.remind.ChooseDailyTipDialog;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.wheelpicker.WheelPicker;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionScene;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseRemindActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b3\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010'R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m86443d2 = {"Lcom/tmall/campus/course/remind/CourseRemindActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "", "checkNotificationPermission", "()V", "setupObservers", "initListener", "setupSwitchListeners", "", "checkCalendarPermission", "()Z", "requestCalendarPermission", "", "title", "content", "showPermissionGuideDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "resetSwitchToOff", "showDailyTime", "", "getLayoutId", "()I", "initView", "getTrackPageName", "()Ljava/lang/String;", WeexContainerFragment.KEY_INIT_DATA, "onResume", "Lcom/tmall/campus/course/remind/CourseRemindViewModel;", "viewModel", "Lcom/tmall/campus/course/remind/CourseRemindViewModel;", "Landroid/widget/Switch;", "aDay", "Landroid/widget/Switch;", "getADay", "()Landroid/widget/Switch;", "setADay", "(Landroid/widget/Switch;)V", "Landroid/widget/TextView;", "dailyTime", "Landroid/widget/TextView;", "getDailyTime", "()Landroid/widget/TextView;", "setDailyTime", "(Landroid/widget/TextView;)V", "Landroid/widget/RelativeLayout;", "rlDailyTime", "Landroid/widget/RelativeLayout;", "tvSemester", "Landroid/widget/LinearLayout;", "pushSwitchTip", "Landroid/widget/LinearLayout;", "<init>", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseRemindActivity extends BaseActivity {

    @SuppressLint({"UseSwitchCompatOrMaterialCode"})
    @Nullable
    public Switch aDay;

    @Nullable
    public TextView dailyTime;

    @Nullable
    public LinearLayout pushSwitchTip;

    @Nullable
    public RelativeLayout rlDailyTime;

    @Nullable
    public TextView tvSemester;
    public CourseRemindViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_course_remind;
    }

    @Nullable
    public final Switch getADay() {
        return this.aDay;
    }

    @Nullable
    public final TextView getDailyTime() {
        return this.dailyTime;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        this.viewModel = (CourseRemindViewModel) new ViewModelProvider(this).get(CourseRemindViewModel.class);
        this.dailyTime = (TextView) findViewById(R$id.tvdailyTime);
        this.rlDailyTime = (RelativeLayout) findViewById(R$id.rlDailyTime);
        this.tvSemester = (TextView) findViewById(R$id.tv_semester);
        this.aDay = (Switch) findViewById(R$id.aDay);
        this.pushSwitchTip = (LinearLayout) findViewById(R$id.push_switch_tip);
        TextView textView = this.dailyTime;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseRemindActivity.initView$lambda$0(this.f$0, view);
                }
            });
        }
        LinearLayout linearLayout = this.pushSwitchTip;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseRemindActivity.initView$lambda$1(this.f$0, view);
                }
            });
        }
        CourseRemindViewModel courseRemindViewModel = this.viewModel;
        if (courseRemindViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel = null;
        }
        courseRemindViewModel.initialize();
        setupObservers();
        checkNotificationPermission();
    }

    public static final void initView$lambda$0(CourseRemindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDailyTime();
    }

    public static final void initView$lambda$1(CourseRemindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            JumpPathUtils.INSTANCE.openNotifySettings(this$0);
        } catch (Exception e) {
            e.printStackTrace();
            JumpPathUtils.openSettings(this$0);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_course_remind";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        initListener();
    }

    public final void checkNotificationPermission() {
        boolean zCheckNotifyPermission = RTPermissions.INSTANCE.checkNotifyPermission();
        LinearLayout linearLayout = this.pushSwitchTip;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(zCheckNotifyPermission ? 8 : 0);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        checkNotificationPermission();
    }

    private final void setupObservers() {
        CourseRemindViewModel courseRemindViewModel = this.viewModel;
        CourseRemindViewModel courseRemindViewModel2 = null;
        if (courseRemindViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel = null;
        }
        LiveData<Boolean> reminderEnabled = courseRemindViewModel.getReminderEnabled();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.1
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
                Switch aDay = CourseRemindActivity.this.getADay();
                if (aDay != null) {
                    aDay.setOnCheckedChangeListener(null);
                }
                Switch aDay2 = CourseRemindActivity.this.getADay();
                if (aDay2 != null) {
                    Intrinsics.checkNotNull(bool);
                    aDay2.setChecked(bool.booleanValue());
                }
                RelativeLayout relativeLayout = CourseRemindActivity.this.rlDailyTime;
                if (relativeLayout != null) {
                    Intrinsics.checkNotNull(bool);
                    relativeLayout.setVisibility(bool.booleanValue() ? 0 : 8);
                }
                CourseRemindActivity.this.setupSwitchListeners();
            }
        };
        reminderEnabled.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$2(function1, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel3 = this.viewModel;
        if (courseRemindViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel3 = null;
        }
        LiveData<String> reminderTimeDescription = courseRemindViewModel3.getReminderTimeDescription();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.2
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
                TextView dailyTime = CourseRemindActivity.this.getDailyTime();
                if (dailyTime == null) {
                    return;
                }
                dailyTime.setText(str);
            }
        };
        reminderTimeDescription.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$3(function12, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel4 = this.viewModel;
        if (courseRemindViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel4 = null;
        }
        LiveData<String> semesterDisplayText = courseRemindViewModel4.getSemesterDisplayText();
        final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.3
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
                TextView textView = CourseRemindActivity.this.tvSemester;
                if (textView == null) {
                    return;
                }
                textView.setText(str);
            }
        };
        semesterDisplayText.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$4(function13, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel5 = this.viewModel;
        if (courseRemindViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel5 = null;
        }
        LiveData<Boolean> showPermissionDialog = courseRemindViewModel5.getShowPermissionDialog();
        final Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.4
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
                    CourseRemindActivity.this.requestCalendarPermission();
                    CourseRemindViewModel courseRemindViewModel6 = CourseRemindActivity.this.viewModel;
                    if (courseRemindViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        courseRemindViewModel6 = null;
                    }
                    courseRemindViewModel6.resetEvents();
                }
            }
        };
        showPermissionDialog.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$5(function14, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel6 = this.viewModel;
        if (courseRemindViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel6 = null;
        }
        LiveData<String> showToast = courseRemindViewModel6.getShowToast();
        final C221115 c221115 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                Intrinsics.checkNotNull(str);
                CourseToast.showToast(str);
            }
        };
        showToast.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$6(c221115, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel7 = this.viewModel;
        if (courseRemindViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel7 = null;
        }
        LiveData<Boolean> resetSwitchToOff = courseRemindViewModel7.getResetSwitchToOff();
        final Function1<Boolean, Unit> function15 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.6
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
                    CourseRemindActivity.this.resetSwitchToOff();
                    CourseRemindViewModel courseRemindViewModel8 = CourseRemindActivity.this.viewModel;
                    if (courseRemindViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        courseRemindViewModel8 = null;
                    }
                    courseRemindViewModel8.resetEvents();
                }
            }
        };
        resetSwitchToOff.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$7(function15, obj);
            }
        });
        CourseRemindViewModel courseRemindViewModel8 = this.viewModel;
        if (courseRemindViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            courseRemindViewModel2 = courseRemindViewModel8;
        }
        MutableLiveData<String> toastMessage = courseRemindViewModel2.getToastMessage();
        final C221137 c221137 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.setupObservers.7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                Intrinsics.checkNotNull(str);
                CourseToast.showToast(str);
            }
        };
        toastMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseRemindActivity.setupObservers$lambda$8(c221137, obj);
            }
        });
    }

    public static final void setupObservers$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void setupObservers$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initListener() {
        setupSwitchListeners();
    }

    public final void setupSwitchListeners() {
        Switch r0 = this.aDay;
        if (r0 != null) {
            r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    CourseRemindActivity.setupSwitchListeners$lambda$9(this.f$0, compoundButton, z);
                }
            });
        }
    }

    public static final void setupSwitchListeners$lambda$9(CourseRemindActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.rlDailyTime;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z ? 0 : 8);
        }
        boolean zCheckCalendarPermission = this$0.checkCalendarPermission();
        CourseRemindViewModel courseRemindViewModel = this$0.viewModel;
        if (courseRemindViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel = null;
        }
        courseRemindViewModel.onReminderSwitchChanged(z, zCheckCalendarPermission);
    }

    public final boolean checkCalendarPermission() {
        return RTPermissions.getPermissionState(this, new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}) == PermissionState.ALLOWED;
    }

    public final void requestCalendarPermission() {
        PermissionState permissionState = RTPermissions.getPermissionState(this, new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"});
        CourseRemindViewModel courseRemindViewModel = null;
        if (permissionState == PermissionState.ALLOWED) {
            CourseRemindViewModel courseRemindViewModel2 = this.viewModel;
            if (courseRemindViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                courseRemindViewModel = courseRemindViewModel2;
            }
            courseRemindViewModel.enableReminderDirectly();
            return;
        }
        if (permissionState == PermissionState.DENY) {
            showPermissionGuideDialog(Resource.getString(R$string.calendar_guide_title), Resource.getString(R$string.calendar_permission_tip_course));
            CourseRemindViewModel courseRemindViewModel3 = this.viewModel;
            if (courseRemindViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                courseRemindViewModel = courseRemindViewModel3;
            }
            courseRemindViewModel.onPermissionDenied();
            return;
        }
        RTPermissions.requestPermissions(PermissionManager.INSTANCE.getCalendarPermissions(), Resource.getString(R$string.calendar_permission_tip), PermissionScene.COURSE_REMINDER, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.requestCalendarPermission.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                CourseRemindViewModel courseRemindViewModel4 = null;
                if (z) {
                    CourseRemindViewModel courseRemindViewModel5 = CourseRemindActivity.this.viewModel;
                    if (courseRemindViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        courseRemindViewModel4 = courseRemindViewModel5;
                    }
                    courseRemindViewModel4.enableReminderDirectly();
                    return;
                }
                CourseRemindViewModel courseRemindViewModel6 = CourseRemindActivity.this.viewModel;
                if (courseRemindViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    courseRemindViewModel4 = courseRemindViewModel6;
                }
                courseRemindViewModel4.onPermissionDenied();
            }
        });
    }

    public final void showPermissionGuideDialog(String title, String content) {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(title, content, Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_confirm), Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.remind.CourseRemindActivity.showPermissionGuideDialog.1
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
                    JumpPathUtils.openSettings(CourseRemindActivity.this);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void resetSwitchToOff() {
        Switch r0 = this.aDay;
        if (r0 != null) {
            r0.setChecked(false);
        }
        RelativeLayout relativeLayout = this.rlDailyTime;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    public final void showDailyTime() {
        final ChooseDailyTipDialog chooseDailyTipDialog = new ChooseDailyTipDialog(this);
        CourseRemindViewModel courseRemindViewModel = this.viewModel;
        if (courseRemindViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseRemindViewModel = null;
        }
        Triple<Integer, Integer, Integer> currentReminderSettings = courseRemindViewModel.getCurrentReminderSettings();
        final int iIntValue = currentReminderSettings.component1().intValue();
        final int iIntValue2 = currentReminderSettings.component2().intValue();
        final int iIntValue3 = currentReminderSettings.component3().intValue();
        chooseDailyTipDialog.setOnDialogClickListener(new ChooseDailyTipDialog.OnDialogClickListener() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$showDailyTime$listener$1
            @Override // com.tmall.campus.course.remind.ChooseDailyTipDialog.OnDialogClickListener
            public void onDismiss() {
                chooseDailyTipDialog.dismiss();
            }

            @Override // com.tmall.campus.course.remind.ChooseDailyTipDialog.OnDialogClickListener
            public void onEnsure(int day, int hour, int minu) {
                chooseDailyTipDialog.dismiss();
                CourseRemindViewModel courseRemindViewModel2 = this.viewModel;
                if (courseRemindViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseRemindViewModel2 = null;
                }
                courseRemindViewModel2.setReminderTime(day, hour, minu);
            }
        });
        chooseDailyTipDialog.show();
        WheelPicker wheelPicker = (WheelPicker) chooseDailyTipDialog.findViewById(R$id.yearWheel);
        if (wheelPicker != null) {
            wheelPicker.post(new Runnable() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CourseRemindActivity.showDailyTime$lambda$10(chooseDailyTipDialog, iIntValue);
                }
            });
        }
        WheelPicker wheelPicker2 = (WheelPicker) chooseDailyTipDialog.findViewById(R$id.collageWheel);
        if (wheelPicker2 != null) {
            wheelPicker2.post(new Runnable() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CourseRemindActivity.showDailyTime$lambda$11(chooseDailyTipDialog, iIntValue2);
                }
            });
        }
        WheelPicker wheelPicker3 = (WheelPicker) chooseDailyTipDialog.findViewById(R$id.collageWheel3);
        if (wheelPicker3 != null) {
            wheelPicker3.post(new Runnable() { // from class: com.tmall.campus.course.remind.CourseRemindActivity$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    CourseRemindActivity.showDailyTime$lambda$12(chooseDailyTipDialog, iIntValue3);
                }
            });
        }
    }

    public static final void showDailyTime$lambda$10(ChooseDailyTipDialog chooseYearDialog, int i) {
        Intrinsics.checkNotNullParameter(chooseYearDialog, "$chooseYearDialog");
        WheelPicker wheelPicker = (WheelPicker) chooseYearDialog.findViewById(R$id.yearWheel);
        if (wheelPicker != null) {
            wheelPicker.setSelectedItemPosition(i, true);
        }
    }

    public static final void showDailyTime$lambda$11(ChooseDailyTipDialog chooseYearDialog, int i) {
        Intrinsics.checkNotNullParameter(chooseYearDialog, "$chooseYearDialog");
        WheelPicker wheelPicker = (WheelPicker) chooseYearDialog.findViewById(R$id.collageWheel);
        if (wheelPicker != null) {
            wheelPicker.setSelectedItemPosition(i, true);
        }
    }

    public static final void showDailyTime$lambda$12(ChooseDailyTipDialog chooseYearDialog, int i) {
        Intrinsics.checkNotNullParameter(chooseYearDialog, "$chooseYearDialog");
        WheelPicker wheelPicker = (WheelPicker) chooseYearDialog.findViewById(R$id.collageWheel3);
        if (wheelPicker != null) {
            wheelPicker.setSelectedItemPosition(i, true);
        }
    }
}
