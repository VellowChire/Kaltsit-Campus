package com.tmall.campus.course;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0212R;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.base.utils.CourseUtils;
import com.tmall.campus.course.detail.CourseDetailAdapter;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.launcher.review.VersionManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoursePreviewDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0001;B\u001b\b\u0003\u0012\u0006\u00107\u001a\u000206\u0012\b\b\u0003\u00108\u001a\u00020\f¢\u0006\u0004\b9\u0010:J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R0\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/course/CoursePreviewDialog;", "Landroid/app/Dialog;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupSingleCourseLayout", "()V", "setupMultipleCourseLayout", "setupRecyclerView", "bindSingleCourseUI", "", C4576a.a.f11999k, "", "getWeekStr", "(I)Ljava/lang/String;", "", "Lcom/tmall/campus/course/home/CourseInfo;", "courseList", "Ljava/util/List;", "", "isMultipleCourses", "Z", "isPreviewMode", "Lkotlin/Function1;", "onEditCourseCallback", "Lkotlin/jvm/functions/Function1;", "getOnEditCourseCallback", "()Lkotlin/jvm/functions/Function1;", "setOnEditCourseCallback", "(Lkotlin/jvm/functions/Function1;)V", "onStartAudioNoteCallback", "getOnStartAudioNoteCallback", "setOnStartAudioNoteCallback", "Landroid/view/View;", "editBtn", "Landroid/view/View;", "Landroid/widget/TextView;", "titleTv", "Landroid/widget/TextView;", "weekRangeTv", "weekTimeTv", "locationTv", "teacherTv", "Landroid/widget/LinearLayout;", "audioNoteLL", "Landroid/widget/LinearLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "rvCourseList", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tmall/campus/course/detail/CourseDetailAdapter;", "courseDetailAdapter", "Lcom/tmall/campus/course/detail/CourseDetailAdapter;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "themeResId", "<init>", "(Landroid/content/Context;I)V", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCoursePreviewDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoursePreviewDialog.kt\ncom/tmall/campus/course/CoursePreviewDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n27#2:212\n1#3:213\n*S KotlinDebug\n*F\n+ 1 CoursePreviewDialog.kt\ncom/tmall/campus/course/CoursePreviewDialog\n*L\n79#1:212\n*E\n"})
public final class CoursePreviewDialog extends Dialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public LinearLayout audioNoteLL;

    @Nullable
    public CourseDetailAdapter courseDetailAdapter;

    @NotNull
    public List<CourseInfo> courseList;

    @Nullable
    public View editBtn;
    public boolean isMultipleCourses;
    public boolean isPreviewMode;

    @Nullable
    public TextView locationTv;

    @Nullable
    public Function1<? super CourseInfo, Unit> onEditCourseCallback;

    @Nullable
    public Function1<? super CourseInfo, Unit> onStartAudioNoteCallback;

    @Nullable
    public RecyclerView rvCourseList;

    @Nullable
    public TextView teacherTv;

    @Nullable
    public TextView titleTv;

    @Nullable
    public TextView weekRangeTv;

    @Nullable
    public TextView weekTimeTv;

    public /* synthetic */ CoursePreviewDialog(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? C0212R.style.Theme_AppCompat_Light_NoActionBar : i);
    }

    @JvmOverloads
    public CoursePreviewDialog(Context context, @StyleRes int i) {
        super(context, i);
        this.courseList = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX INFO: compiled from: CoursePreviewDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/course/CoursePreviewDialog$Companion;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "Lcom/tmall/campus/course/home/CourseInfo;", "courseList", "", "isPreviewMode", "Lcom/tmall/campus/course/CoursePreviewDialog;", "createMultiple", "(Landroid/content/Context;Ljava/util/List;Z)Lcom/tmall/campus/course/CoursePreviewDialog;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CoursePreviewDialog createMultiple(@NotNull Context context, @NotNull List<CourseInfo> courseList, boolean isPreviewMode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(courseList, "courseList");
            CoursePreviewDialog coursePreviewDialog = new CoursePreviewDialog(context, 0 == true ? 1 : 0, 2, null);
            coursePreviewDialog.courseList = courseList;
            coursePreviewDialog.isMultipleCourses = courseList.size() > 1;
            coursePreviewDialog.isPreviewMode = isPreviewMode;
            return coursePreviewDialog;
        }
    }

    @Nullable
    public final Function1<CourseInfo, Unit> getOnEditCourseCallback() {
        return this.onEditCourseCallback;
    }

    public final void setOnEditCourseCallback(@Nullable Function1<? super CourseInfo, Unit> function1) {
        this.onEditCourseCallback = function1;
    }

    public final void setOnStartAudioNoteCallback(@Nullable Function1<? super CourseInfo, Unit> function1) {
        this.onStartAudioNoteCallback = function1;
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(window.getContext().getColor(com.tmall.campus.p1499ui.R$color.white_70)));
            window.setLayout(-1, -1);
            window.setStatusBarColor(-1);
        }
        setCanceledOnTouchOutside(true);
        if (this.isMultipleCourses) {
            setupMultipleCourseLayout();
        } else {
            setupSingleCourseLayout();
        }
    }

    public final void setupSingleCourseLayout() {
        LinearLayout linearLayout;
        setContentView(R$layout.dialog_edit_course_detail);
        findViewById(R$id.outside_view).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.CoursePreviewDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoursePreviewDialog.setupSingleCourseLayout$lambda$1(this.f$0, view);
            }
        });
        this.titleTv = (TextView) findViewById(R$id.tv_title);
        this.editBtn = findViewById(R$id.btn_edit);
        this.weekRangeTv = (TextView) findViewById(R$id.week_range_tv);
        this.weekTimeTv = (TextView) findViewById(R$id.week_time_tv);
        this.locationTv = (TextView) findViewById(R$id.location_tv);
        this.teacherTv = (TextView) findViewById(R$id.teacher_tv);
        this.audioNoteLL = (LinearLayout) findViewById(R$id.btn_start_listen);
        if (VersionManager.INSTANCE.isLatestVersion() && (linearLayout = this.audioNoteLL) != null) {
            linearLayout.setVisibility(8);
        }
        if (this.isPreviewMode || this.onEditCourseCallback == null) {
            View view = this.editBtn;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.editBtn;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.editBtn;
            if (view3 != null) {
                view3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.CoursePreviewDialog$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        CoursePreviewDialog.setupSingleCourseLayout$lambda$2(this.f$0, view4);
                    }
                });
            }
            LinearLayout linearLayout2 = this.audioNoteLL;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.CoursePreviewDialog$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        CoursePreviewDialog.setupSingleCourseLayout$lambda$3(this.f$0, view4);
                    }
                });
            }
        }
        bindSingleCourseUI();
    }

    public static final void setupSingleCourseLayout$lambda$1(CoursePreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public static final void setupSingleCourseLayout$lambda$2(CoursePreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this$0.courseList);
        if (courseInfo == null) {
            return;
        }
        Function1<? super CourseInfo, Unit> function1 = this$0.onEditCourseCallback;
        if (function1 != null) {
            function1.invoke(courseInfo);
        }
        this$0.dismiss();
    }

    public static final void setupSingleCourseLayout$lambda$3(CoursePreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this$0.courseList);
        if (courseInfo == null) {
            return;
        }
        Function1<? super CourseInfo, Unit> function1 = this$0.onStartAudioNoteCallback;
        if (function1 != null) {
            function1.invoke(courseInfo);
        }
        this$0.dismiss();
    }

    public final void setupMultipleCourseLayout() {
        setContentView(R$layout.dialog_course_preview);
        findViewById(R$id.outside_view).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.CoursePreviewDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoursePreviewDialog.setupMultipleCourseLayout$lambda$4(this.f$0, view);
            }
        });
        this.rvCourseList = (RecyclerView) findViewById(R$id.rv_course_list);
        setupRecyclerView();
    }

    public static final void setupMultipleCourseLayout$lambda$4(CoursePreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public final void setupRecyclerView() {
        RecyclerView recyclerView = this.rvCourseList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        CourseDetailAdapter courseDetailAdapter = new CourseDetailAdapter(this.courseList, (this.isPreviewMode || this.onEditCourseCallback == null) ? null : new Function1<CourseInfo, Unit>() { // from class: com.tmall.campus.course.CoursePreviewDialog$setupRecyclerView$editCallback$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CourseInfo courseInfo) {
                invoke2(courseInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CourseInfo courseInfo) {
                Intrinsics.checkNotNullParameter(courseInfo, "courseInfo");
                Function1<CourseInfo, Unit> onEditCourseCallback = this.this$0.getOnEditCourseCallback();
                if (onEditCourseCallback != null) {
                    onEditCourseCallback.invoke(courseInfo);
                }
                this.this$0.dismiss();
            }
        });
        this.courseDetailAdapter = courseDetailAdapter;
        RecyclerView recyclerView2 = this.rvCourseList;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(courseDetailAdapter);
        }
        final RecyclerView recyclerView3 = this.rvCourseList;
        if (recyclerView3 != null) {
            Object systemService = getContext().getSystemService(AtomString.ATOM_EXT_window);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            final int i = (getContext().getResources().getDisplayMetrics().heightPixels * 2) / 3;
            if (recyclerView3.getLayoutParams().height == -2) {
                recyclerView3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.course.CoursePreviewDialog$$ExternalSyntheticLambda4
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        CoursePreviewDialog.setupRecyclerView$lambda$6$lambda$5(recyclerView3, i);
                    }
                });
            }
        }
    }

    public static final void setupRecyclerView$lambda$6$lambda$5(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        if (recyclerView.getHeight() > i) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = i;
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void bindSingleCourseUI() {
        CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.courseList);
        if (courseInfo == null) {
            return;
        }
        TextView textView = this.titleTv;
        if (textView != null) {
            textView.setText(courseInfo.getName());
        }
        String weeks = CourseUtils.getWeeks(courseInfo.getWeeks());
        TextView textView2 = this.weekRangeTv;
        if (textView2 != null) {
            textView2.setText(String.valueOf(weeks));
        }
        TextView textView3 = this.weekTimeTv;
        if (textView3 != null) {
            textView3.setText(getWeekStr(courseInfo.getDayOfWeek()) + " | 第" + courseInfo.getSectionStart() + '-' + courseInfo.getSectionEnd() + (char) 33410);
        }
        TextView textView4 = this.locationTv;
        if (textView4 != null) {
            textView4.setText("教室: " + courseInfo.getClassroom());
        }
        TextView textView5 = this.teacherTv;
        if (textView5 == null) {
            return;
        }
        textView5.setText("老师: " + courseInfo.getTeacher());
    }

    public final String getWeekStr(int day) {
        switch (day) {
            case 1:
                return "星期一";
            case 2:
                return "星期二";
            case 3:
                return "星期三";
            case 4:
                return "星期四";
            case 5:
                return "星期五";
            case 6:
                return "星期六";
            default:
                return "星期日";
        }
    }
}
