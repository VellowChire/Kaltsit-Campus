package com.tmall.campus.course.edit;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.detail.TimePeriodAdapter;
import com.tmall.campus.course.edit.CourseEditActivity;
import com.tmall.campus.course.edit.CourseEditViewModel;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseEditActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*H\u0002R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseEditActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", "courseInfo", "Lcom/tmall/campus/course/home/CourseInfo;", "getCourseInfo", "()Lcom/tmall/campus/course/home/CourseInfo;", "courseInfo$delegate", "Lkotlin/Lazy;", "courseTimeRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "leftTitle", "Landroid/widget/TextView;", "rightText", "semester", "timePeriodAdapter", "Lcom/tmall/campus/course/detail/TimePeriodAdapter;", "viewModel", "Lcom/tmall/campus/course/edit/CourseEditViewModel;", "getLayoutId", "", "getTrackPageName", "", "initStatusBar", "", "initView", "initViewComponents", "initViewModel", "initializeData", "initializeSemesterInfo", "observeViewModel", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setupAdapterListener", "setupClickListeners", "setupRecyclerView", "showConflictDialog", "showDeleteConfirmDialog", "updateCourseWithSemesterInfo", "semesterInfo", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "updateSemesterDisplay", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCourseEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseEditActivity.kt\ncom/tmall/campus/course/edit/CourseEditActivity\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,354:1\n441#2:355\n1549#3:356\n1620#3,3:357\n*S KotlinDebug\n*F\n+ 1 CourseEditActivity.kt\ncom/tmall/campus/course/edit/CourseEditActivity\n*L\n91#1:355\n331#1:356\n331#1:357,3\n*E\n"})
public final class CourseEditActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: courseInfo$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy courseInfo = LazyKt__LazyJVMKt.lazy(new Function0<CourseInfo>() { // from class: com.tmall.campus.course.edit.CourseEditActivity$courseInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final CourseInfo invoke() {
            return (CourseInfo) this.this$0.getIntent().getParcelableExtra("courseInfo");
        }
    });
    public RecyclerView courseTimeRecycler;
    public TextView leftTitle;
    public TextView rightText;
    public TextView semester;
    public TimePeriodAdapter timePeriodAdapter;
    public CourseEditViewModel viewModel;

    public final CourseInfo getCourseInfo() {
        return (CourseInfo) this.courseInfo.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_course_add;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initStatusBar();
        initViewModel();
        initViewComponents();
        setupRecyclerView();
        setupClickListeners();
        observeViewModel();
        initializeData();
        initializeSemesterInfo();
    }

    public final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return Resource.getString(R$string.page_course_edit);
    }

    public final void initViewModel() {
        CourseEditViewModel courseEditViewModel = (CourseEditViewModel) new ViewModelProvider(this).get(CourseEditViewModel.class);
        this.viewModel = courseEditViewModel;
        if (courseEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel = null;
        }
        courseEditViewModel.setOnCourseDeletedCallback(new Function1<String, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.initViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String courseId) {
                Intrinsics.checkNotNullParameter(courseId, "courseId");
                Intent intent = new Intent();
                intent.putExtra("deleted_course_id", courseId);
                intent.putExtra("action", AtomString.ATOM_delete);
                CourseEditActivity.this.setResult(-1, intent);
            }
        });
    }

    public final void initViewComponents() {
        View viewFindViewById = findViewById(R$id.tv_center_title);
        TextView textView = (TextView) viewFindViewById;
        textView.setVisibility(0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.leftTitle = textView;
        View viewFindViewById2 = findViewById(R$id.tv_right_text);
        TextView textView2 = (TextView) viewFindViewById2;
        textView2.setVisibility(0);
        textView2.setText(Resource.getString(R$string.save_button_text));
        textView2.setTextColor(Color.parseColor("#FF2842"));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.rightText = textView2;
        View viewFindViewById3 = findViewById(R$id.rv_course_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.courseTimeRecycler = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_semester);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.semester = (TextView) viewFindViewById4;
    }

    public final void initializeSemesterInfo() {
        SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
        SemesterInfo currentSemesterInfo = semesterInfoManager.getCurrentSemesterInfo();
        if (currentSemesterInfo != null) {
            updateSemesterDisplay(currentSemesterInfo);
            updateCourseWithSemesterInfo(currentSemesterInfo);
        } else {
            TextView textView = this.semester;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("semester");
                textView = null;
            }
            textView.setText(Resource.getString(R$string.semester_not_selected));
        }
        MutableLiveData<SemesterInfo> currentSemester = semesterInfoManager.getCurrentSemester();
        final Function1<SemesterInfo, Unit> function1 = new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.initializeSemesterInfo.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfo semesterInfo) {
                invoke2(semesterInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable SemesterInfo semesterInfo) {
                if (semesterInfo != null) {
                    CourseEditActivity courseEditActivity = CourseEditActivity.this;
                    courseEditActivity.updateSemesterDisplay(semesterInfo);
                    courseEditActivity.updateCourseWithSemesterInfo(semesterInfo);
                }
            }
        };
        currentSemester.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.initializeSemesterInfo$lambda$2(function1, obj);
            }
        });
    }

    public static final void initializeSemesterInfo$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void setupRecyclerView() {
        this.timePeriodAdapter = new TimePeriodAdapter(this, CollectionsKt__CollectionsKt.emptyList());
        RecyclerView recyclerView = this.courseTimeRecycler;
        TimePeriodAdapter timePeriodAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseTimeRecycler");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        TimePeriodAdapter timePeriodAdapter2 = this.timePeriodAdapter;
        if (timePeriodAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePeriodAdapter");
        } else {
            timePeriodAdapter = timePeriodAdapter2;
        }
        recyclerView.setAdapter(timePeriodAdapter);
        setupAdapterListener();
    }

    public final void setupAdapterListener() {
        TimePeriodAdapter timePeriodAdapter = this.timePeriodAdapter;
        if (timePeriodAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePeriodAdapter");
            timePeriodAdapter = null;
        }
        timePeriodAdapter.setOnItemClickListener(new TimePeriodAdapter.OnItemClickListener() { // from class: com.tmall.campus.course.edit.CourseEditActivity.setupAdapterListener.1
            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void onRemoveClick(int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.removeCourseTime(position);
                Object systemService = CourseEditActivity.this.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                View currentFocus = CourseEditActivity.this.getCurrentFocus();
                inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
            }

            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void nameChange(@Nullable String string, int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.updateCourseName(string, position);
            }

            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void addressChange(@Nullable String string, int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.updateCourseLocation(string, position);
            }

            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void teacherChange(@Nullable String string, int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.updateCourseTeacher(string, position);
            }

            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void weeksChange(@Nullable String string, int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.updateCourseWeeks(string, position);
            }

            @Override // com.tmall.campus.course.detail.TimePeriodAdapter.OnItemClickListener
            public void courseScheduleChange(int dayOfWeek, int startLesson, int endLesson, int position) {
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                courseEditViewModel.updateCourseSchedule(dayOfWeek, startLesson, endLesson, position);
            }
        });
    }

    public final void setupClickListeners() {
        findViewById(R$id.tv_delete).setOnClickListener(this);
        findViewById(R$id.iv_back).setOnClickListener(this);
        findViewById(R$id.tv_add_course_time).setOnClickListener(this);
        TextView textView = this.rightText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
            textView = null;
        }
        textView.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditActivity$observeViewModel$1 */
    /* JADX INFO: compiled from: CourseEditActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, m86443d2 = {"<anonymous>", "", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "kotlin.jvm.PlatformType", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C220321 extends Lambda implements Function1<List<CourseInfo>, Unit> {
        public C220321() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<CourseInfo> list) {
            invoke2(list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<CourseInfo> list) {
            TimePeriodAdapter timePeriodAdapter = CourseEditActivity.this.timePeriodAdapter;
            RecyclerView recyclerView = null;
            if (timePeriodAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timePeriodAdapter");
                timePeriodAdapter = null;
            }
            timePeriodAdapter.updateCourseList(list);
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                final int size = list.size() - 1;
                RecyclerView recyclerView2 = CourseEditActivity.this.courseTimeRecycler;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("courseTimeRecycler");
                } else {
                    recyclerView = recyclerView2;
                }
                final CourseEditActivity courseEditActivity = CourseEditActivity.this;
                recyclerView.post(new Runnable() { // from class: com.tmall.campus.course.edit.CourseEditActivity$observeViewModel$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CourseEditActivity.C220321.invoke$lambda$0(courseEditActivity, size);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(CourseEditActivity this$0, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            RecyclerView recyclerView = this$0.courseTimeRecycler;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("courseTimeRecycler");
                recyclerView = null;
            }
            recyclerView.smoothScrollToPosition(i);
        }
    }

    private final void observeViewModel() {
        CourseEditViewModel courseEditViewModel = this.viewModel;
        CourseEditViewModel courseEditViewModel2 = null;
        if (courseEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel = null;
        }
        MutableLiveData<List<CourseInfo>> courseList = courseEditViewModel.getCourseList();
        final C220321 c220321 = new C220321();
        courseList.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$4(c220321, obj);
            }
        });
        CourseEditViewModel courseEditViewModel3 = this.viewModel;
        if (courseEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel3 = null;
        }
        MutableLiveData<String> pageTitle = courseEditViewModel3.getPageTitle();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.2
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
                TextView textView = CourseEditActivity.this.leftTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftTitle");
                    textView = null;
                }
                textView.setText(str);
            }
        };
        pageTitle.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$5(function1, obj);
            }
        });
        CourseEditViewModel courseEditViewModel4 = this.viewModel;
        if (courseEditViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel4 = null;
        }
        MutableLiveData<Boolean> deleteButtonVisible = courseEditViewModel4.getDeleteButtonVisible();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.3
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
                View viewFindViewById = CourseEditActivity.this.findViewById(R$id.tv_delete);
                Intrinsics.checkNotNull(bool);
                viewFindViewById.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        };
        deleteButtonVisible.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$6(function12, obj);
            }
        });
        CourseEditViewModel courseEditViewModel5 = this.viewModel;
        if (courseEditViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel5 = null;
        }
        MutableLiveData<CourseEditViewModel.SaveResult> saveResult = courseEditViewModel5.getSaveResult();
        final Function1<CourseEditViewModel.SaveResult, Unit> function13 = new Function1<CourseEditViewModel.SaveResult, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.4

            /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditActivity$observeViewModel$4$WhenMappings */
            /* JADX INFO: compiled from: CourseEditActivity.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CourseEditViewModel.SaveResult.Status.values().length];
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.SUCCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CourseEditViewModel.SaveResult saveResult2) {
                invoke2(saveResult2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CourseEditViewModel.SaveResult saveResult2) {
                int i = WhenMappings.$EnumSwitchMapping$0[saveResult2.getStatus().ordinal()];
                TextView textView = null;
                if (i == 1) {
                    TextView textView2 = CourseEditActivity.this.rightText;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rightText");
                    } else {
                        textView = textView2;
                    }
                    textView.setEnabled(false);
                    return;
                }
                if (i == 2) {
                    TextView textView3 = CourseEditActivity.this.rightText;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rightText");
                    } else {
                        textView = textView3;
                    }
                    textView.setEnabled(true);
                    String data = saveResult2.getData();
                    if (data == null) {
                        data = Resource.getString(R$string.save_success_default);
                    }
                    CourseToast.showToast(data);
                    CourseEditActivity.this.finish();
                    return;
                }
                if (i != 3) {
                    return;
                }
                TextView textView4 = CourseEditActivity.this.rightText;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightText");
                } else {
                    textView = textView4;
                }
                textView.setEnabled(true);
                String message = saveResult2.getMessage();
                if (message == null) {
                    message = Resource.getString(R$string.save_failed_default);
                }
                CourseToast.showToast(message);
            }
        };
        saveResult.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$7(function13, obj);
            }
        });
        CourseEditViewModel courseEditViewModel6 = this.viewModel;
        if (courseEditViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel6 = null;
        }
        MutableLiveData<CourseEditViewModel.SaveResult> deleteResult = courseEditViewModel6.getDeleteResult();
        final Function1<CourseEditViewModel.SaveResult, Unit> function14 = new Function1<CourseEditViewModel.SaveResult, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.5

            /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditActivity$observeViewModel$5$WhenMappings */
            /* JADX INFO: compiled from: CourseEditActivity.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CourseEditViewModel.SaveResult.Status.values().length];
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.SUCCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CourseEditViewModel.SaveResult.Status.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CourseEditViewModel.SaveResult saveResult2) {
                invoke2(saveResult2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CourseEditViewModel.SaveResult saveResult2) {
                int i = WhenMappings.$EnumSwitchMapping$0[saveResult2.getStatus().ordinal()];
                if (i == 2) {
                    String data = saveResult2.getData();
                    if (data == null) {
                        data = Resource.getString(R$string.delete_success_default);
                    }
                    CourseToast.showToast(data);
                    CourseEditActivity.this.finish();
                    return;
                }
                if (i != 3) {
                    return;
                }
                String message = saveResult2.getMessage();
                if (message == null) {
                    message = Resource.getString(R$string.delete_failed_default);
                }
                CourseToast.showToast(message);
            }
        };
        deleteResult.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$8(function14, obj);
            }
        });
        CourseEditViewModel courseEditViewModel7 = this.viewModel;
        if (courseEditViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel7 = null;
        }
        MutableLiveData<List<CourseInfo>> courseConflict = courseEditViewModel7.getCourseConflict();
        final Function1<List<? extends CourseInfo>, Unit> function15 = new Function1<List<? extends CourseInfo>, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CourseInfo> list) {
                invoke2((List<CourseInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CourseInfo> list) {
                CourseEditActivity.this.showConflictDialog();
            }
        };
        courseConflict.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$9(function15, obj);
            }
        });
        CourseEditViewModel courseEditViewModel8 = this.viewModel;
        if (courseEditViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            courseEditViewModel2 = courseEditViewModel8;
        }
        MutableLiveData<SemesterInfo> semesterInfo = courseEditViewModel2.getSemesterInfo();
        final Function1<SemesterInfo, Unit> function16 = new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity.observeViewModel.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfo semesterInfo2) {
                invoke2(semesterInfo2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SemesterInfo semesterInfo2) {
                if (semesterInfo2 != null) {
                    CourseEditActivity courseEditActivity = CourseEditActivity.this;
                    courseEditActivity.updateCourseWithSemesterInfo(semesterInfo2);
                    courseEditActivity.updateSemesterDisplay(semesterInfo2);
                }
            }
        };
        semesterInfo.observe(this, new Observer() { // from class: com.tmall.campus.course.edit.CourseEditActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseEditActivity.observeViewModel$lambda$10(function16, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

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

    public final void initializeData() {
        getIntent().getStringExtra("course_id");
        int intExtra = getIntent().getIntExtra("addWeek", 0);
        int intExtra2 = getIntent().getIntExtra("addStart", 0);
        int intExtra3 = getIntent().getIntExtra("addEnd", 0);
        CourseEditViewModel courseEditViewModel = this.viewModel;
        if (courseEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel = null;
        }
        courseEditViewModel.initializeData(getCourseInfo(), intExtra, intExtra2, intExtra3);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.iv_back) {
            finish();
            return;
        }
        CourseEditViewModel courseEditViewModel = null;
        if (id == R$id.tv_add_course_time) {
            CourseEditViewModel courseEditViewModel2 = this.viewModel;
            if (courseEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                courseEditViewModel = courseEditViewModel2;
            }
            courseEditViewModel.addNewCourseTime();
            return;
        }
        if (id == R$id.tv_right_text) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220391(null), 3, null);
        } else if (id == R$id.tv_delete) {
            showDeleteConfirmDialog();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditActivity$onClick$1 */
    /* JADX INFO: compiled from: CourseEditActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditActivity$onClick$1", m86453f = "CourseEditActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220391(Continuation<? super C220391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseEditActivity.this.new C220391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseEditViewModel courseEditViewModel = CourseEditActivity.this.viewModel;
                if (courseEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    courseEditViewModel = null;
                }
                this.label = 1;
                if (courseEditViewModel.saveCourse(this) == coroutine_suspended) {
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

    public final void showConflictDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.conflict_dialog_title), Resource.getString(R$string.conflict_dialog_content), Resource.getString(R$string.conflict_dialog_confirm), null, 8, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity$showConflictDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditActivity$showConflictDialog$1$1$1 */
            /* JADX INFO: compiled from: CourseEditActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditActivity$showConflictDialog$1$1$1", m86453f = "CourseEditActivity.kt", m86454i = {}, m86455l = {300}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C220411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CourseEditActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C220411(CourseEditActivity courseEditActivity, Continuation<? super C220411> continuation) {
                    super(2, continuation);
                    this.this$0 = courseEditActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C220411(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C220411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CourseEditViewModel courseEditViewModel = this.this$0.viewModel;
                        if (courseEditViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            courseEditViewModel = null;
                        }
                        this.label = 1;
                        if (courseEditViewModel.forceSaveCourse(this) == coroutine_suspended) {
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

            public final void invoke(boolean z) {
                if (z) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new C220411(this.this$0, null), 3, null);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    public final void showDeleteConfirmDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.warm_tips_title), Resource.getString(R$string.delete_course_dialog_content), Resource.getString(R$string.delete_dialog_confirm), Resource.getString(R$string.delete_dialog_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.edit.CourseEditActivity$showDeleteConfirmDialog$1$1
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
                    CourseEditViewModel courseEditViewModel = this.this$0.viewModel;
                    if (courseEditViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        courseEditViewModel = null;
                    }
                    courseEditViewModel.deleteCourse();
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void updateCourseWithSemesterInfo(SemesterInfo semesterInfo) {
        CourseEditViewModel courseEditViewModel = this.viewModel;
        CourseEditViewModel courseEditViewModel2 = null;
        if (courseEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            courseEditViewModel = null;
        }
        List<CourseInfo> value = courseEditViewModel.getCourseList().getValue();
        List<CourseInfo> list = value;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<CourseInfo> list2 = value;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CourseInfo courseInfo : list2) {
            String startYear = semesterInfo.getStartYear();
            String str = startYear == null ? "" : startYear;
            String endYear = semesterInfo.getEndYear();
            String str2 = endYear == null ? "" : endYear;
            String term = semesterInfo.getTerm();
            arrayList.add(courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : str, (16383 & 8) != 0 ? courseInfo.endYear : str2, (16383 & 16) != 0 ? courseInfo.semester : term == null ? "" : term, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
        }
        List<CourseInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        CourseEditViewModel courseEditViewModel3 = this.viewModel;
        if (courseEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            courseEditViewModel2 = courseEditViewModel3;
        }
        courseEditViewModel2.getCourseList().setValue(mutableList);
    }

    public final void updateSemesterDisplay(SemesterInfo semesterInfo) {
        String semesterDisplayText = SemesterInfoManager.INSTANCE.getSemesterDisplayText(semesterInfo);
        TextView textView = this.semester;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("semester");
            textView = null;
        }
        textView.setText(semesterDisplayText);
    }
}
