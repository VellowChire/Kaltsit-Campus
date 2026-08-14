package com.tmall.campus.course.timetable;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TimeTableActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/course/timeTable")
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", "centerTitle", "Landroid/widget/TextView;", "timeTableAdapter", "Lcom/tmall/campus/course/timetable/TimeTableAdapter;", "timeTableRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/tmall/campus/course/timetable/TimeTableViewModel;", "getLayoutId", "", "getTrackPageName", "", "initRecyclerView", "", "initStatusBar", "initView", "initViewComponents", "initViewModel", "loadData", "observeViewModel", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "registerEvent", "setupAdapterListeners", "setupClickListeners", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimeTableActivity extends BaseActivity implements View.OnClickListener {
    public TextView centerTitle;
    public TimeTableAdapter timeTableAdapter;
    public RecyclerView timeTableRecyclerView;
    public TimeTableViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_time_table;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initStatusBar();
        initViewComponents();
        initRecyclerView();
        initViewModel();
        setupClickListeners();
        observeViewModel();
        registerEvent();
        loadData();
    }

    public final void registerEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(TimeTableChangeEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableActivity.registerEvent$lambda$0(this.f$0, (TimeTableChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerEvent$lambda$0(TimeTableActivity this$0, TimeTableChangeEvent timeTableChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.loadData();
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    private final void initViewComponents() {
        View viewFindViewById = findViewById(R$id.tv_center_title);
        TextView textView = (TextView) viewFindViewById;
        textView.setVisibility(0);
        textView.setText(Resource.getString(R$string.time_table_settings));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.centerTitle = textView;
        View viewFindViewById2 = findViewById(R$id.rv_time_table_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.timeTableRecyclerView = (RecyclerView) viewFindViewById2;
    }

    private final void initRecyclerView() {
        this.timeTableAdapter = new TimeTableAdapter(this);
        RecyclerView recyclerView = this.timeTableRecyclerView;
        TimeTableAdapter timeTableAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTableRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        TimeTableAdapter timeTableAdapter2 = this.timeTableAdapter;
        if (timeTableAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTableAdapter");
        } else {
            timeTableAdapter = timeTableAdapter2;
        }
        recyclerView.setAdapter(timeTableAdapter);
        setupAdapterListeners();
    }

    private final void initViewModel() {
        this.viewModel = (TimeTableViewModel) new ViewModelProvider(this).get(TimeTableViewModel.class);
    }

    public final void setupAdapterListeners() {
        TimeTableAdapter timeTableAdapter = this.timeTableAdapter;
        if (timeTableAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTableAdapter");
            timeTableAdapter = null;
        }
        timeTableAdapter.setOnItemClickListener(new Function2<TimeTableInfo, Integer, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableActivity$setupAdapterListeners$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(TimeTableInfo timeTableInfo, Integer num) {
                invoke(timeTableInfo, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull TimeTableInfo timeTableInfo, int i) {
                Intrinsics.checkNotNullParameter(timeTableInfo, "<anonymous parameter 0>");
                TimeTableViewModel timeTableViewModel = this.this$0.viewModel;
                if (timeTableViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    timeTableViewModel = null;
                }
                TimeTableSettingActivity.INSTANCE.start(this.this$0, timeTableViewModel.getCurrentTimeTable());
            }
        });
    }

    private final void setupClickListeners() {
        findViewById(R$id.iv_back).setOnClickListener(this);
        View viewFindViewById = findViewById(R$id.tv_right_text);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    private final void observeViewModel() {
        TimeTableViewModel timeTableViewModel = this.viewModel;
        TimeTableViewModel timeTableViewModel2 = null;
        if (timeTableViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableViewModel = null;
        }
        MutableLiveData<List<TimeTableInfo>> timeTableList = timeTableViewModel.getTimeTableList();
        final Function1<List<? extends TimeTableInfo>, Unit> function1 = new Function1<List<? extends TimeTableInfo>, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableActivity.observeViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends TimeTableInfo> list) {
                invoke2((List<TimeTableInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TimeTableInfo> list) {
                TimeTableAdapter timeTableAdapter = TimeTableActivity.this.timeTableAdapter;
                if (timeTableAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeTableAdapter");
                    timeTableAdapter = null;
                }
                Intrinsics.checkNotNull(list);
                timeTableAdapter.updateTimeTableList(list);
            }
        };
        timeTableList.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableActivity.observeViewModel$lambda$4(function1, obj);
            }
        });
        TimeTableViewModel timeTableViewModel3 = this.viewModel;
        if (timeTableViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableViewModel3 = null;
        }
        MutableLiveData<String> toastMessage = timeTableViewModel3.getToastMessage();
        final C221832 c221832 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableActivity.observeViewModel.2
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
        toastMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableActivity.observeViewModel$lambda$5(c221832, obj);
            }
        });
        TimeTableViewModel timeTableViewModel4 = this.viewModel;
        if (timeTableViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            timeTableViewModel2 = timeTableViewModel4;
        }
        MutableLiveData<Boolean> useTimeTableResult = timeTableViewModel2.getUseTimeTableResult();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.timetable.TimeTableActivity.observeViewModel.3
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
                    CourseToast.showToast(Resource.getString(R$string.time_table_setting_success));
                    TimeTableActivity.this.loadData();
                }
            }
        };
        useTimeTableResult.observe(this, new Observer() { // from class: com.tmall.campus.course.timetable.TimeTableActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeTableActivity.observeViewModel$lambda$6(function12, obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void loadData() {
        TimeTableViewModel timeTableViewModel = this.viewModel;
        if (timeTableViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            timeTableViewModel = null;
        }
        timeTableViewModel.loadTimeTableList();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.iv_back) {
            finish();
        } else if (id == R$id.tv_right_text) {
            TimeTableSettingActivity.INSTANCE.start(this, null);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_time_table";
    }
}
