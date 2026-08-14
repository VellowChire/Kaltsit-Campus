package com.tmall.campus.course.home;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.api.DRouter;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.audio.AudioTransEntryHelper;
import com.tmall.campus.course.CoursePreviewDialog;
import com.tmall.campus.course.CourseSectionNoAdapter;
import com.tmall.campus.course.CourseSectionNoInfo;
import com.tmall.campus.course.CourseWeekNoAdapter;
import com.tmall.campus.course.CourseWeekNoBean;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseDateUtils;
import com.tmall.campus.course.base.utils.SemesterDateUtils;
import com.tmall.campus.course.base.widget.ClickableConstraintLayout;
import com.tmall.campus.course.beautify.CourseColor;
import com.tmall.campus.course.beautify.DrawableUtils;
import com.tmall.campus.course.edit.CourseEditActivity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.TimeUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseAreaFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0003[\\]B\u0007¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u0018J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\bJ\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\bJ\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010FR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020L0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010JR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020(0,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010V\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010SR\u0016\u0010W\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Y\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u00104¨\u0006^"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseAreaFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "", "getFragmentLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "refreshCourseDataIfReady", "reloadCourseData", "contentView", "initView", "(Landroid/view/View;)V", "startWork", "", "getPageName", "()Ljava/lang/String;", AtomString.ATOM_EXT_onClick, "refreshCourseData", "initSectionList", "initViewComponents", "initSectionTimeLines", "getColWidth", "getColHeight", "section", "createDividerView", "(I)Landroid/view/View;", "initCourseViews", "Lcom/tmall/campus/course/home/CourseGroup;", "courseGroup", "createCourseView", "(Lcom/tmall/campus/course/home/CourseGroup;)Landroid/view/View;", "", "Lcom/tmall/campus/course/home/CourseInfo;", "courses", "showCourseDetailDialog", "(Ljava/util/List;)V", "initWeekTimeLines", "", "isInCurrSemester", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "weekTimeLineRv", "Landroidx/recyclerview/widget/RecyclerView;", "sectionTimeLineRv", "Lcom/tmall/campus/course/CourseWeekNoAdapter;", "weekTimeLineAdapter", "Lcom/tmall/campus/course/CourseWeekNoAdapter;", "Lcom/tmall/campus/course/CourseSectionNoAdapter;", "sectionTimeLineAdapter", "Lcom/tmall/campus/course/CourseSectionNoAdapter;", "Lcom/tmall/campus/course/base/widget/ClickableConstraintLayout;", "courseContainer", "Lcom/tmall/campus/course/base/widget/ClickableConstraintLayout;", "Landroid/widget/TextView;", "mouthTv", "Landroid/widget/TextView;", "weekContainer", "Landroid/view/View;", "", "Lcom/tmall/campus/course/CourseWeekNoBean;", "weekTimeLineList", "Ljava/util/List;", "addLayout", "Lcom/tmall/campus/course/CourseSectionNoInfo;", "sectionList", "courseGroups", "Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDataProvider;", "dataProvider", "Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDataProvider;", "addWeek", "I", "addStart", "addEnd", "weekNo", "isCurrWeek", "Z", "isPreviewMode", "<init>", "Companion", "CourseDataProvider", "CourseDisplayData", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCourseAreaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseAreaFragment.kt\ncom/tmall/campus/course/home/CourseAreaFragment\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,575:1\n441#2:576\n441#2:578\n441#2:579\n441#2:580\n441#2:581\n441#2:582\n1#3:577\n1045#4:583\n1855#4,2:584\n1864#4,3:586\n1855#4,2:589\n*S KotlinDebug\n*F\n+ 1 CourseAreaFragment.kt\ncom/tmall/campus/course/home/CourseAreaFragment\n*L\n213#1:576\n309#1:578\n311#1:579\n313#1:580\n318#1:581\n319#1:582\n407#1:583\n429#1:584,2\n515#1:586,3\n545#1:589,2\n*E\n"})
public final class CourseAreaFragment extends BaseFragment implements View.OnClickListener {
    public int addEnd;

    @Nullable
    public View addLayout;
    public int addStart;
    public int addWeek;
    public ClickableConstraintLayout courseContainer;

    @Nullable
    public CourseDataProvider dataProvider;
    public boolean isCurrWeek;
    public TextView mouthTv;
    public CourseSectionNoAdapter sectionTimeLineAdapter;
    public RecyclerView sectionTimeLineRv;
    public View weekContainer;
    public CourseWeekNoAdapter weekTimeLineAdapter;
    public RecyclerView weekTimeLineRv;

    @NotNull
    public final List<CourseWeekNoBean> weekTimeLineList = new ArrayList();

    @NotNull
    public final List<CourseSectionNoInfo> sectionList = new ArrayList();

    @NotNull
    public List<CourseGroup> courseGroups = CollectionsKt__CollectionsKt.emptyList();
    public int weekNo = 1;

    /* JADX INFO: compiled from: CourseAreaFragment.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDataProvider;", "", "getCourseGroupsForWeek", "", "Lcom/tmall/campus/course/home/CourseGroup;", "weekNo", "", "getTimeForSection", "", "section", "isPreviewMode", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface CourseDataProvider {
        @NotNull
        List<CourseGroup> getCourseGroupsForWeek(int weekNo);

        @NotNull
        String getTimeForSection(int section);

        boolean isPreviewMode();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPreviewMode() {
        CourseDataProvider courseDataProvider = this.dataProvider;
        if (courseDataProvider != null) {
            return courseDataProvider.isPreviewMode();
        }
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_course_area;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        this.weekNo = arguments != null ? arguments.getInt("weekNo") : 1;
        Bundle arguments2 = getArguments();
        this.isCurrWeek = arguments2 != null ? arguments2.getBoolean("isCurrWeek") : false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ActivityResultCaller parentFragment = getParentFragment();
        this.dataProvider = parentFragment instanceof CourseDataProvider ? (CourseDataProvider) parentFragment : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        refreshCourseDataIfReady();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        refreshCourseDataIfReady();
    }

    public final void refreshCourseDataIfReady() {
        if (this.dataProvider == null || this.courseContainer == null) {
            return;
        }
        refreshCourseData();
    }

    public final void refreshCourseData() {
        CourseDataProvider courseDataProvider = this.dataProvider;
        if (courseDataProvider != null) {
            this.courseGroups = courseDataProvider.getCourseGroupsForWeek(this.weekNo);
            initSectionList();
            CourseSectionNoAdapter courseSectionNoAdapter = this.sectionTimeLineAdapter;
            if (courseSectionNoAdapter != null) {
                if (courseSectionNoAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineAdapter");
                    courseSectionNoAdapter = null;
                }
                courseSectionNoAdapter.notifyDataSetChanged();
            }
            initCourseViews();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void initSectionList() {
        String timeForSection;
        this.sectionList.clear();
        for (int i = 1; i < 15; i++) {
            CourseDataProvider courseDataProvider = this.dataProvider;
            if (courseDataProvider == null || (timeForSection = courseDataProvider.getTimeForSection(i)) == null) {
                timeForSection = "";
            }
            this.sectionList.add(new CourseSectionNoInfo(i, timeForSection));
        }
    }

    public final void reloadCourseData() {
        refreshCourseDataIfReady();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        initViewComponents(contentView);
        initSectionTimeLines(contentView);
        initWeekTimeLines();
    }

    public final void initViewComponents(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.rv_week_dates);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.weekTimeLineRv = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.ccl_course_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.courseContainer = (ClickableConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.ll_week_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.weekContainer = viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.tv_month_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mouthTv = (TextView) viewFindViewById4;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        initCourseViews();
    }

    public final void initSectionTimeLines(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.rv_time_slots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.sectionTimeLineRv = recyclerView;
        CourseSectionNoAdapter courseSectionNoAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
            recyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = getColHeight() * 14;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView2 = this.sectionTimeLineRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        CourseSectionNoAdapter courseSectionNoAdapter2 = new CourseSectionNoAdapter(requireContext(), this.sectionList);
        this.sectionTimeLineAdapter = courseSectionNoAdapter2;
        courseSectionNoAdapter2.setOnItemClickListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.course.home.CourseAreaFragment.initSectionTimeLines.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                View view = CourseAreaFragment.this.addLayout;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (CourseAreaFragment.this.isPreviewMode()) {
                    return;
                }
                DRouter.build("/course/timeTable").start(CourseAreaFragment.this.requireContext());
            }
        });
        RecyclerView recyclerView3 = this.sectionTimeLineRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
            recyclerView3 = null;
        }
        CourseSectionNoAdapter courseSectionNoAdapter3 = this.sectionTimeLineAdapter;
        if (courseSectionNoAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineAdapter");
        } else {
            courseSectionNoAdapter = courseSectionNoAdapter3;
        }
        recyclerView3.setAdapter(courseSectionNoAdapter);
    }

    public final int getColWidth() {
        Resources resources;
        int screenWidth = DeviceUtils.INSTANCE.getScreenWidth();
        Context context = getContext();
        return (screenWidth - ((context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.dp_47))) / 7;
    }

    public final int getColHeight() {
        Resources resources;
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(R$dimen.dp_65);
    }

    public final View createDividerView(int section) {
        View view = new View(requireContext());
        view.setBackgroundColor(Color.parseColor("#E1E1E1"));
        Integer numValueOf = Integer.valueOf((int) Resource.getDimens(R$dimen.dp_0_5));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-1, numValueOf != null ? numValueOf.intValue() : 1);
        layoutParams.topToTop = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getColHeight() * section;
        layoutParams.leftToLeft = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) Resource.getDimens(com.tmall.campus.course.R$dimen.dp_12);
        layoutParams.rightToRight = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) Resource.getDimens(com.tmall.campus.course.R$dimen.dp_12);
        view.setLayoutParams(layoutParams);
        return view;
    }

    public final void initCourseViews() {
        final int colWidth = getColWidth();
        final int colHeight = getColHeight();
        ClickableConstraintLayout clickableConstraintLayout = this.courseContainer;
        if (clickableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
            clickableConstraintLayout = null;
        }
        clickableConstraintLayout.setClickCallback(new ClickableConstraintLayout.ClickCallback() { // from class: com.tmall.campus.course.home.CourseAreaFragment.initCourseViews.1
            @Override // com.tmall.campus.course.base.widget.ClickableConstraintLayout.ClickCallback
            public void onChildViewClick(@NotNull View view, float x, float y) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (CourseAreaFragment.this.isPreviewMode()) {
                    return;
                }
                int i = colWidth;
                int i2 = (int) (x / i);
                int i3 = colHeight;
                int i4 = (int) (y / i3);
                float f = i * i2;
                float f2 = i3 * i4;
                CourseAreaFragment.this.addWeek = i2 + 1;
                int i5 = i4 + 1;
                CourseAreaFragment.this.addStart = i5;
                CourseAreaFragment.this.addEnd = i5;
                View view2 = CourseAreaFragment.this.addLayout;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = CourseAreaFragment.this.addLayout;
                ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToTop = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) f2;
                layoutParams2.leftToLeft = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) f;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = colHeight;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = colWidth;
                View view4 = CourseAreaFragment.this.addLayout;
                if (view4 == null) {
                    return;
                }
                view4.setLayoutParams(layoutParams2);
            }
        });
        ClickableConstraintLayout clickableConstraintLayout2 = this.courseContainer;
        if (clickableConstraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
            clickableConstraintLayout2 = null;
        }
        clickableConstraintLayout2.removeAllViews();
        View viewInflate = View.inflate(getContext(), R$layout.item_course_add, null);
        this.addLayout = viewInflate;
        if (viewInflate != null) {
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.CourseAreaFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseAreaFragment.initCourseViews$lambda$3(this.f$0, view);
                }
            });
        }
        View view = this.addLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        ClickableConstraintLayout clickableConstraintLayout3 = this.courseContainer;
        if (clickableConstraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
            clickableConstraintLayout3 = null;
        }
        clickableConstraintLayout3.addView(this.addLayout);
        for (int i = 1; i < 15; i++) {
            ClickableConstraintLayout clickableConstraintLayout4 = this.courseContainer;
            if (clickableConstraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
                clickableConstraintLayout4 = null;
            }
            clickableConstraintLayout4.addView(createDividerView(i));
        }
        ClickableConstraintLayout clickableConstraintLayout5 = this.courseContainer;
        if (clickableConstraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
            clickableConstraintLayout5 = null;
        }
        clickableConstraintLayout5.requestLayout();
        for (CourseGroup courseGroup : this.courseGroups) {
            ClickableConstraintLayout clickableConstraintLayout6 = this.courseContainer;
            if (clickableConstraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
                clickableConstraintLayout6 = null;
            }
            clickableConstraintLayout6.addView(createCourseView(courseGroup));
        }
    }

    public static final void initCourseViews$lambda$3(CourseAreaFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view2 = this$0.addLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        Intent intent = new Intent(this$0.requireContext(), (Class<?>) CourseEditActivity.class);
        intent.putExtra("addWeek", this$0.addWeek);
        intent.putExtra("addStart", this$0.addStart);
        intent.putExtra("addEnd", this$0.addEnd);
        this$0.startActivity(intent);
    }

    public final View createCourseView(final CourseGroup courseGroup) {
        CourseInfo displayCourse = courseGroup.getDisplayCourse();
        int size = courseGroup.getAllCourses().size();
        View viewInflate = View.inflate(getContext(), R$layout.item_course_content, null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.class_container);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_content);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_badge);
        if (size > 1) {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.visible(textView3);
            textView3.setText(String.valueOf(size));
        } else {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.gone(textView3);
        }
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.CourseAreaFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseAreaFragment.createCourseView$lambda$4(courseGroup, this, view);
            }
        });
        boolean zIsCurrentWeek = courseGroup.isCurrentWeek();
        Intrinsics.checkNotNull(textView);
        if (zIsCurrentWeek) {
            ViewExtensionsKt.gone(textView);
        } else {
            ViewExtensionsKt.visible(textView);
        }
        if (courseGroup.isCurrentWeek() && isInCurrSemester()) {
            CourseColor color = courseGroup.getColor();
            textView2.setTextColor(Color.parseColor(color.getText()));
            linearLayout.setBackground(DrawableUtils.INSTANCE.createShapeDrawable(Color.parseColor(color.getBackground()), getResources().getDimensionPixelSize(com.tmall.campus.course.R$dimen.dp_1), Color.parseColor(color.getBorder()), getResources().getDimension(com.tmall.campus.course.R$dimen.dp_5)));
        } else {
            int color2 = Color.parseColor("#EAEEF3");
            textView2.setTextColor(Color.parseColor("#9B9B9B"));
            linearLayout.setBackground(DrawableUtils.INSTANCE.createShapeDrawable(color2, getResources().getDimensionPixelSize(com.tmall.campus.course.R$dimen.dp_1), color2, getResources().getDimension(com.tmall.campus.course.R$dimen.dp_5)));
        }
        String displayName = courseGroup.getDisplayName();
        String str = "";
        if (displayName.length() == 0 && (displayName = displayCourse.getName()) == null) {
            displayName = "";
        }
        String classroom = displayCourse.getClassroom();
        StringBuilder sb = new StringBuilder();
        sb.append(displayName);
        if (classroom != null && classroom.length() != 0) {
            str = DinamicConstant.DINAMIC_PREFIX_AT;
        }
        sb.append(str);
        textView2.setText(sb.toString() + classroom);
        int sectionEnd = (courseGroup.getSectionEnd() - courseGroup.getSectionStart()) + 1;
        int colWidth = getColWidth();
        int colHeight = getColHeight();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(colWidth, sectionEnd * colHeight);
        layoutParams.topToTop = 0;
        layoutParams.leftToLeft = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = colHeight * (courseGroup.getSectionStart() - 1);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = colWidth * (courseGroup.getDayOfWeek() - 1);
        viewInflate.setLayoutParams(layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public static final void createCourseView$lambda$4(CourseGroup courseGroup, CourseAreaFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(courseGroup, "$courseGroup");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCourseDetailDialog(courseGroup.getAllCourses());
    }

    public final void showCourseDetailDialog(List<CourseInfo> courses) {
        if (isPreviewMode()) {
            final Comparator comparator = new Comparator() { // from class: com.tmall.campus.course.home.CourseAreaFragment$showCourseDetailDialog$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CourseInfo) t).getSectionStart()), Integer.valueOf(((CourseInfo) t2).getSectionStart()));
                }
            };
            List<CourseInfo> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(courses, new Comparator() { // from class: com.tmall.campus.course.home.CourseAreaFragment$showCourseDetailDialog$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CourseInfo) t).getGmtCreate()), Long.valueOf(((CourseInfo) t2).getGmtCreate()));
                }
            });
            CoursePreviewDialog.Companion companion = CoursePreviewDialog.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            CoursePreviewDialog coursePreviewDialogCreateMultiple = companion.createMultiple(contextRequireContext, listSortedWith, true);
            coursePreviewDialogCreateMultiple.setOnEditCourseCallback(null);
            coursePreviewDialogCreateMultiple.show();
            return;
        }
        final Comparator comparator2 = new Comparator() { // from class: com.tmall.campus.course.home.CourseAreaFragment$showCourseDetailDialog$$inlined$compareBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CourseInfo) t).getSectionStart()), Integer.valueOf(((CourseInfo) t2).getSectionStart()));
            }
        };
        List<CourseInfo> listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(courses, new Comparator() { // from class: com.tmall.campus.course.home.CourseAreaFragment$showCourseDetailDialog$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CourseInfo) t).getGmtCreate()), Long.valueOf(((CourseInfo) t2).getGmtCreate()));
            }
        });
        CoursePreviewDialog.Companion companion2 = CoursePreviewDialog.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        CoursePreviewDialog coursePreviewDialogCreateMultiple2 = companion2.createMultiple(contextRequireContext2, listSortedWith2, false);
        coursePreviewDialogCreateMultiple2.setOnEditCourseCallback(new Function1<CourseInfo, Unit>() { // from class: com.tmall.campus.course.home.CourseAreaFragment.showCourseDetailDialog.1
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
                Intent intent = new Intent(CourseAreaFragment.this.requireContext(), (Class<?>) CourseEditActivity.class);
                intent.putExtra("courseInfo", courseInfo);
                CourseAreaFragment.this.startActivity(intent);
            }
        });
        coursePreviewDialogCreateMultiple2.setOnStartAudioNoteCallback(new Function1<CourseInfo, Unit>() { // from class: com.tmall.campus.course.home.CourseAreaFragment.showCourseDetailDialog.2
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
                FragmentActivity activity = CourseAreaFragment.this.getActivity();
                if (activity != null) {
                    Logger.INSTANCE.viewClick("page_course_home", BlockEnum.NOTE_COURSE_DETAIL_NOTE_ENTRY.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, courseInfo));
                    AudioTransEntryHelper.INSTANCE.launch(activity, courseInfo.getName());
                }
            }
        });
        coursePreviewDialogCreateMultiple2.show();
        coursePreviewDialogCreateMultiple2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tmall.campus.course.home.CourseAreaFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CourseAreaFragment.showCourseDetailDialog$lambda$10(this.f$0, dialogInterface);
            }
        });
    }

    public static final void showCourseDetailDialog$lambda$10(CourseAreaFragment this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.reloadCourseData();
    }

    /* JADX INFO: compiled from: CourseAreaFragment.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDisplayData;", "", "course", "Lcom/tmall/campus/course/home/CourseInfo;", "conflictCount", "", "(Lcom/tmall/campus/course/home/CourseInfo;I)V", "getConflictCount", "()I", "getCourse", "()Lcom/tmall/campus/course/home/CourseInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseDisplayData {
        private final int conflictCount;

        @NotNull
        private final CourseInfo course;

        public static /* synthetic */ CourseDisplayData copy$default(CourseDisplayData courseDisplayData, CourseInfo courseInfo, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                courseInfo = courseDisplayData.course;
            }
            if ((i2 & 2) != 0) {
                i = courseDisplayData.conflictCount;
            }
            return courseDisplayData.copy(courseInfo, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CourseInfo getCourse() {
            return this.course;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getConflictCount() {
            return this.conflictCount;
        }

        @NotNull
        public final CourseDisplayData copy(@NotNull CourseInfo course, int conflictCount) {
            Intrinsics.checkNotNullParameter(course, "course");
            return new CourseDisplayData(course, conflictCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseDisplayData)) {
                return false;
            }
            CourseDisplayData courseDisplayData = (CourseDisplayData) other;
            return Intrinsics.areEqual(this.course, courseDisplayData.course) && this.conflictCount == courseDisplayData.conflictCount;
        }

        public int hashCode() {
            return (this.course.hashCode() * 31) + Integer.hashCode(this.conflictCount);
        }

        @NotNull
        public String toString() {
            return "CourseDisplayData(course=" + this.course + ", conflictCount=" + this.conflictCount + DinamicTokenizer.TokenRPR;
        }

        public CourseDisplayData(@NotNull CourseInfo course, int i) {
            Intrinsics.checkNotNullParameter(course, "course");
            this.course = course;
            this.conflictCount = i;
        }

        @NotNull
        public final CourseInfo getCourse() {
            return this.course;
        }

        public final int getConflictCount() {
            return this.conflictCount;
        }
    }

    public final void initWeekTimeLines() {
        Object next;
        int iIntValue;
        String string;
        String string2;
        this.weekTimeLineList.clear();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUtils.INSTANCE.getNowMills());
        List<Long> weekTimestampsByNumber = CourseDateUtils.INSTANCE.getWeekTimestampsByNumber(SemesterDateUtils.INSTANCE.getStartDateSync(), this.weekNo);
        List<Long> list = weekTimestampsByNumber;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            long jLongValue = ((Number) obj).longValue();
            calendar.setTimeInMillis(jLongValue);
            int i3 = calendar.get(7);
            int i4 = calendar.get(5);
            switch (i3) {
                case 2:
                    string = Resource.getString(R$string.weekday_monday);
                    break;
                case 3:
                    string = Resource.getString(R$string.weekday_tuesday);
                    break;
                case 4:
                    string = Resource.getString(R$string.weekday_wednesday);
                    break;
                case 5:
                    string = Resource.getString(R$string.weekday_thursday);
                    break;
                case 6:
                    string = Resource.getString(R$string.weekday_friday);
                    break;
                case 7:
                    string = Resource.getString(R$string.weekday_saturday);
                    break;
                default:
                    string = Resource.getString(R$string.weekday_sunday);
                    break;
            }
            if (i4 > 9) {
                string2 = String.valueOf(i4);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append('0');
                sb.append(i4);
                string2 = sb.toString();
            }
            if (i4 == 1 && i > 0) {
                string2 = Resource.getString(R$string.month_format, String.valueOf(calendar.get(2) + 1));
            }
            this.weekTimeLineList.add(new CourseWeekNoBean(string, string2, CourseDateUtils.INSTANCE.isSameDay(TimeUtils.INSTANCE.getNowMills(), jLongValue)));
            i = i2;
        }
        CourseWeekNoAdapter courseWeekNoAdapter = null;
        if (!weekTimestampsByNumber.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                calendar.setTimeInMillis(((Number) it.next()).longValue());
                int i5 = calendar.get(2) + 1;
                linkedHashMap.put(Integer.valueOf(i5), Integer.valueOf(((Number) linkedHashMap.getOrDefault(Integer.valueOf(i5), 0)).intValue() + 1));
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iIntValue2 = ((Number) ((Map.Entry) next).getValue()).intValue();
                    do {
                        Object next2 = it2.next();
                        int iIntValue3 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                        if (iIntValue2 < iIntValue3) {
                            next = next2;
                            iIntValue2 = iIntValue3;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                iIntValue = ((Number) entry.getKey()).intValue();
            } else {
                calendar.setTimeInMillis(weekTimestampsByNumber.get(0).longValue());
                iIntValue = calendar.get(2) + 1;
            }
            TextView textView = this.mouthTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mouthTv");
                textView = null;
            }
            textView.setText(String.valueOf(iIntValue));
        }
        this.weekTimeLineAdapter = new CourseWeekNoAdapter(requireContext(), this.weekTimeLineList);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 7);
        RecyclerView recyclerView = this.weekTimeLineRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView2 = this.weekTimeLineRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineRv");
            recyclerView2 = null;
        }
        CourseWeekNoAdapter courseWeekNoAdapter2 = this.weekTimeLineAdapter;
        if (courseWeekNoAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineAdapter");
        } else {
            courseWeekNoAdapter = courseWeekNoAdapter2;
        }
        recyclerView2.setAdapter(courseWeekNoAdapter);
    }

    public final boolean isInCurrSemester() {
        int i = this.weekNo;
        return 1 <= i && i < 26;
    }
}
