package com.tmall.campus.course.preview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.CourseSectionNoAdapter;
import com.tmall.campus.course.CourseSectionNoInfo;
import com.tmall.campus.course.CourseWeekNoAdapter;
import com.tmall.campus.course.CourseWeekNoBean;
import com.tmall.campus.course.R$dimen;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.adapter.BaseFragmentAdapter;
import com.tmall.campus.course.base.utils.CourseDateUtils;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.base.utils.SemesterDateUtils;
import com.tmall.campus.course.base.widget.ClickableConstraintLayout;
import com.tmall.campus.course.edit.week.WeekSwitchDialog;
import com.tmall.campus.course.event.CourseDataChangeEvent;
import com.tmall.campus.course.home.CourseAreaFragment;
import com.tmall.campus.course.home.CourseGroup;
import com.tmall.campus.course.preview.CoursePreviewFragment;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoursePreviewFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000 X2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001XB\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,H\u0002J\u001c\u0010-\u001a\u00020.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020.00H\u0002J\b\u00101\u001a\u00020\"H\u0002J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u00103\u001a\u00020\"H\u0016J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000205H\u0016J\n\u00107\u001a\u0004\u0018\u000108H\u0014J\u0010\u00109\u001a\u0002052\u0006\u0010:\u001a\u00020\"H\u0016J\u0010\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020.H\u0016J\b\u0010?\u001a\u00020.H\u0002J\u0010\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\u0007H\u0002J\u0010\u0010B\u001a\u00020.2\u0006\u0010A\u001a\u00020\u0007H\u0016J\u0010\u0010C\u001a\u00020.2\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010D\u001a\u00020.H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010E\u001a\u00020.H\u0002J\u0010\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020\u0007H\u0016J\u0010\u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020\"H\u0016J \u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\"H\u0016J\u0010\u0010O\u001a\u00020.2\u0006\u0010K\u001a\u00020\"H\u0016J\b\u0010P\u001a\u00020.H\u0002J\b\u0010Q\u001a\u00020.H\u0002J\b\u0010R\u001a\u00020.H\u0002J\b\u0010S\u001a\u00020.H\u0002J\b\u0010T\u001a\u00020.H\u0002J\b\u0010U\u001a\u00020.H\u0002J\b\u0010V\u001a\u00020.H\u0016J\u0010\u0010W\u001a\u00020.2\u0006\u0010!\u001a\u00020\"H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006Y"}, m86443d2 = {"Lcom/tmall/campus/course/preview/CoursePreviewFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDataProvider;", "()V", "addLayout", "Landroid/view/View;", "applyBtn", "Landroid/widget/Button;", "courseContainer", "Lcom/tmall/campus/course/base/widget/ClickableConstraintLayout;", "courseGroups", "", "Lcom/tmall/campus/course/home/CourseGroup;", "isCurrWeek", "", "isPreviewMode", "ivBack", "Landroid/widget/ImageView;", "mouthTv", "Landroid/widget/TextView;", "sectionList", "", "Lcom/tmall/campus/course/CourseSectionNoInfo;", "sectionTimeLineRv", "Landroidx/recyclerview/widget/RecyclerView;", "semesterTv", "switchWeekLinear", "viewModel", "Lcom/tmall/campus/course/preview/CoursePreviewViewModel;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "weekNo", "", "weekTimeLineAdapter", "Lcom/tmall/campus/course/CourseWeekNoAdapter;", "weekTimeLineList", "Lcom/tmall/campus/course/CourseWeekNoBean;", "weekTimeLineRv", "weekTv", "createCourseAreaFragments", "Ljava/util/ArrayList;", "Lcom/tmall/campus/course/home/CourseAreaFragment;", "Lkotlin/collections/ArrayList;", "forEachCourseAreaFragment", "", "action", "Lkotlin/Function1;", "getColHeight", "getCourseGroupsForWeek", "getFragmentLayoutId", "getOwnerKey", "", "getPageName", "getStateViewContainer", "Landroid/view/ViewGroup;", "getTimeForSection", "section", "handleCourseDataChangeEvent", "event", "Lcom/tmall/campus/course/event/CourseDataChangeEvent;", WeexContainerFragment.KEY_INIT_DATA, "initSectionList", "initSectionTimeLines", "contentView", "initView", "initViewComponents", "initWeekTimeLines", "observeViewModel", AtomString.ATOM_EXT_onClick, "view", "onPageScrollStateChanged", "state", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "registerCourseDataChangeEvent", "reloadAllCourseData", "setupObservers", "setupPreviewModeUI", "setupViewPagerWithFragments", "showWeekSwitchDialog", "startWork", "updateWeekDisplay", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCoursePreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoursePreviewFragment.kt\ncom/tmall/campus/course/preview/CoursePreviewFragment\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n441#2:488\n1#3:489\n*S KotlinDebug\n*F\n+ 1 CoursePreviewFragment.kt\ncom/tmall/campus/course/preview/CoursePreviewFragment\n*L\n306#1:488\n*E\n"})
public final class CoursePreviewFragment extends BaseFragment implements View.OnClickListener, ViewPager.OnPageChangeListener, CourseAreaFragment.CourseDataProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public View addLayout;
    public Button applyBtn;
    public ClickableConstraintLayout courseContainer;
    public boolean isCurrWeek;
    public ImageView ivBack;
    public TextView mouthTv;
    public RecyclerView sectionTimeLineRv;
    public TextView semesterTv;
    public View switchWeekLinear;
    public CoursePreviewViewModel viewModel;
    public ViewPager viewPager;
    public CourseWeekNoAdapter weekTimeLineAdapter;
    public RecyclerView weekTimeLineRv;
    public TextView weekTv;

    @NotNull
    public final List<CourseWeekNoBean> weekTimeLineList = new ArrayList();

    @NotNull
    public final List<CourseSectionNoInfo> sectionList = new ArrayList();

    @NotNull
    public List<CourseGroup> courseGroups = CollectionsKt__CollectionsKt.emptyList();
    public int weekNo = 1;
    public boolean isPreviewMode = true;

    /* JADX INFO: compiled from: CoursePreviewFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CourseDataChangeEvent.CourseAction.values().length];
            try {
                iArr[CourseDataChangeEvent.CourseAction.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.AI_IMPORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean initViewComponents$lambda$3$lambda$2(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    public boolean isPreviewMode() {
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    /* JADX INFO: compiled from: CoursePreviewFragment.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/course/preview/CoursePreviewFragment$Companion;", "", "()V", "CURR_WEEK_COLOR", "", "KEY_IS_PREVIEW_MODE", "NONE_CURR_WEEK_COLOR", "SECTION_MAX_COUNT", "", "TAG", "newInstance", "Lcom/tmall/campus/course/preview/CoursePreviewFragment;", "isPreviewMode", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CoursePreviewFragment newInstance(boolean isPreviewMode) {
            CoursePreviewFragment coursePreviewFragment = new CoursePreviewFragment();
            coursePreviewFragment.setArguments(BundleKt.bundleOf(TuplesKt.m86450to("is_preview_mode", Boolean.valueOf(isPreviewMode))));
            return coursePreviewFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_course_preview;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        this.weekNo = arguments != null ? arguments.getInt("weekNo") : 1;
        Bundle arguments2 = getArguments();
        this.isCurrWeek = arguments2 != null ? arguments2.getBoolean("isCurrWeek") : true;
        Bundle arguments3 = getArguments();
        this.isPreviewMode = arguments3 != null ? arguments3.getBoolean("is_preview_mode") : true;
        initSectionList();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    public ViewGroup getStateViewContainer() {
        View view = getView();
        if (view != null) {
            return (FrameLayout) view.findViewById(R$id.fl_main_content);
        }
        return null;
    }

    private final void initSectionList() {
        for (int i = 1; i < 15; i++) {
            this.sectionList.add(new CourseSectionNoInfo(i, null, 2, null));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        initViewComponents(contentView);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.tmall.campus.course.preview.CoursePreviewActivity");
        this.viewModel = ((CoursePreviewActivity) activity).getViewModel();
        setupObservers();
        initSectionTimeLines(contentView);
        initWeekTimeLines();
        observeViewModel();
        setupPreviewModeUI();
    }

    public final void setupPreviewModeUI() {
        ClickableConstraintLayout clickableConstraintLayout = null;
        if (this.isPreviewMode) {
            ClickableConstraintLayout clickableConstraintLayout2 = this.courseContainer;
            if (clickableConstraintLayout2 != null) {
                if (clickableConstraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
                    clickableConstraintLayout2 = null;
                }
                clickableConstraintLayout2.setClickable(false);
                ClickableConstraintLayout clickableConstraintLayout3 = this.courseContainer;
                if (clickableConstraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
                } else {
                    clickableConstraintLayout = clickableConstraintLayout3;
                }
                clickableConstraintLayout.setFocusable(false);
                return;
            }
            return;
        }
        ClickableConstraintLayout clickableConstraintLayout4 = this.courseContainer;
        if (clickableConstraintLayout4 != null) {
            if (clickableConstraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
                clickableConstraintLayout4 = null;
            }
            clickableConstraintLayout4.setClickable(true);
            ClickableConstraintLayout clickableConstraintLayout5 = this.courseContainer;
            if (clickableConstraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("courseContainer");
            } else {
                clickableConstraintLayout = clickableConstraintLayout5;
            }
            clickableConstraintLayout.setFocusable(true);
        }
    }

    private final void initViewComponents(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.tv_semester);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.semesterTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.tv_week);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.weekTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.ll_week_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.switchWeekLinear = viewFindViewById4;
        ImageView imageView = this.ivBack;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CoursePreviewFragment.initViewComponents$lambda$0(this.f$0, view2);
            }
        });
        View view2 = this.switchWeekLinear;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchWeekLinear");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CoursePreviewFragment.initViewComponents$lambda$1(this.f$0, view3);
            }
        });
        ViewPager viewPager = (ViewPager) contentView.findViewById(R$id.vp_week);
        if (viewPager != null) {
            viewPager.setVisibility(0);
            viewPager.addOnPageChangeListener(this);
            viewPager.setEnabled(false);
            viewPager.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    return CoursePreviewFragment.initViewComponents$lambda$3$lambda$2(view3, motionEvent);
                }
            });
        } else {
            viewPager = new ViewPager(requireContext());
        }
        this.viewPager = viewPager;
        Button button = (Button) contentView.findViewById(R$id.btn_apply);
        if (button == null) {
            button = new Button(requireContext());
        }
        this.applyBtn = button;
        button.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(R$id.rv_week_dates);
        if (recyclerView == null) {
            recyclerView = new RecyclerView(requireContext());
        }
        this.weekTimeLineRv = recyclerView;
        ClickableConstraintLayout clickableConstraintLayout = (ClickableConstraintLayout) contentView.findViewById(R$id.ccl_course_view);
        if (clickableConstraintLayout == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            clickableConstraintLayout = new ClickableConstraintLayout(contextRequireContext, null, 0, 6, null);
        }
        this.courseContainer = clickableConstraintLayout;
        TextView textView = (TextView) contentView.findViewById(R$id.tv_month_number);
        if (textView == null) {
            textView = new TextView(requireContext());
        }
        this.mouthTv = textView;
        registerCourseDataChangeEvent();
    }

    public static final void initViewComponents$lambda$0(CoursePreviewFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requireActivity().finish();
    }

    public static final void initViewComponents$lambda$1(CoursePreviewFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showWeekSwitchDialog();
    }

    private final void setupObservers() {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        CoursePreviewViewModel coursePreviewViewModel2 = null;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        coursePreviewViewModel.getCurrentWeekNo().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.setupObservers$lambda$4(this.f$0, (Integer) obj);
            }
        });
        CoursePreviewViewModel coursePreviewViewModel3 = this.viewModel;
        if (coursePreviewViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel3 = null;
        }
        coursePreviewViewModel3.isApplyEnabled().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.setupObservers$lambda$5(this.f$0, (Boolean) obj);
            }
        });
        CoursePreviewViewModel coursePreviewViewModel4 = this.viewModel;
        if (coursePreviewViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel4 = null;
        }
        coursePreviewViewModel4.getCourseDataLoading().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.setupObservers$lambda$7(this.f$0, (Boolean) obj);
            }
        });
        CoursePreviewViewModel coursePreviewViewModel5 = this.viewModel;
        if (coursePreviewViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel5 = null;
        }
        coursePreviewViewModel5.getErrorMessage().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.setupObservers$lambda$8((String) obj);
            }
        });
        CoursePreviewViewModel coursePreviewViewModel6 = this.viewModel;
        if (coursePreviewViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            coursePreviewViewModel2 = coursePreviewViewModel6;
        }
        coursePreviewViewModel2.getSemesterTitle().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.setupObservers$lambda$9(this.f$0, (String) obj);
            }
        });
    }

    public static final void setupObservers$lambda$4(CoursePreviewFragment this$0, Integer num) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager viewPager = this$0.viewPager;
        if (viewPager != null) {
            ViewPager viewPager2 = null;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            int currentItem = viewPager.getCurrentItem();
            if (num == null || currentItem != num.intValue()) {
                ViewPager viewPager3 = this$0.viewPager;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager2 = viewPager3;
                }
                Intrinsics.checkNotNull(num);
                viewPager2.setCurrentItem(num.intValue(), false);
                this$0.weekNo = num.intValue();
            }
        }
        Intrinsics.checkNotNull(num);
        this$0.updateWeekDisplay(num.intValue());
    }

    public static final void setupObservers$lambda$5(CoursePreviewFragment this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Button button = this$0.applyBtn;
        if (button != null) {
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applyBtn");
                button = null;
            }
            Intrinsics.checkNotNull(bool);
            button.setEnabled(bool.booleanValue());
        }
    }

    public static final void setupObservers$lambda$7(final CoursePreviewFragment this$0, final Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    CoursePreviewFragment.setupObservers$lambda$7$lambda$6(bool, this$0);
                }
            });
        }
    }

    public static final void setupObservers$lambda$7$lambda$6(Boolean bool, CoursePreviewFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            BaseFragment.showLoading$default(this$0, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
        } else {
            this$0.hideLoading();
        }
    }

    public static final void setupObservers$lambda$8(String str) {
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            CourseToast.showToast(str);
        }
    }

    public static final void setupObservers$lambda$9(CoursePreviewFragment this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.semesterTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("semesterTv");
            textView = null;
        }
        textView.setText(str);
    }

    private final void observeViewModel() {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        MutableLiveData<Map<Integer, List<CourseGroup>>> weeklyGroupedCourseData = coursePreviewViewModel.getWeeklyGroupedCourseData();
        final Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit> function1 = new Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit>() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment.observeViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<Integer, ? extends List<? extends CourseGroup>> map) {
                invoke2((Map<Integer, ? extends List<CourseGroup>>) map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<Integer, ? extends List<CourseGroup>> map) {
                List<CourseGroup> listEmptyList = map.get(-1);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<CourseGroup> list = map.get(Integer.valueOf(CoursePreviewFragment.this.weekNo));
                if (list != null) {
                    listEmptyList = list;
                }
                CoursePreviewFragment.this.courseGroups = listEmptyList;
            }
        };
        weeklyGroupedCourseData.observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.observeViewModel$lambda$10(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String getOwnerKey() {
        return CoursePreviewFragment.class.getName() + '_' + this.weekNo;
    }

    private final void initSectionTimeLines(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.rv_time_slots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.sectionTimeLineRv = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
            recyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = getColHeight() * 14;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView3 = this.sectionTimeLineRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(linearLayoutManager);
        CourseSectionNoAdapter courseSectionNoAdapter = new CourseSectionNoAdapter(requireContext(), this.sectionList);
        courseSectionNoAdapter.setOnItemClickListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment.initSectionTimeLines.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                View view = CoursePreviewFragment.this.addLayout;
                if (view == null) {
                    return;
                }
                view.setVisibility(8);
            }
        });
        RecyclerView recyclerView4 = this.sectionTimeLineRv;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionTimeLineRv");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.setAdapter(courseSectionNoAdapter);
    }

    private final void showWeekSwitchDialog() {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        Integer value = coursePreviewViewModel.getCurrentWeekNo().getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        WeekSwitchDialog weekSwitchDialog = new WeekSwitchDialog(contextRequireContext, iIntValue + 1, -1);
        weekSwitchDialog.getConfirmButton().setVisibility(8);
        weekSwitchDialog.setOnItemClickListener(new WeekSwitchDialog.OnItemClickListener() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda11
            @Override // com.tmall.campus.course.edit.week.WeekSwitchDialog.OnItemClickListener
            public final void onClick(int i, boolean z) {
                CoursePreviewFragment.showWeekSwitchDialog$lambda$11(this.f$0, i, z);
            }
        });
        weekSwitchDialog.show();
    }

    public static final void showWeekSwitchDialog$lambda$11(CoursePreviewFragment this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager viewPager = this$0.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(i - 1);
    }

    private final int getColHeight() {
        Resources resources;
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(R$dimen.dp_67);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        setupViewPagerWithFragments();
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        coursePreviewViewModel.initializeData();
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.preview.CoursePreviewFragment$setupViewPagerWithFragments$1 */
    /* JADX INFO: compiled from: CoursePreviewFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.preview.CoursePreviewFragment$setupViewPagerWithFragments$1", m86453f = "CoursePreviewFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220961(Continuation<? super C220961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoursePreviewFragment.this.new C220961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayListCreateCourseAreaFragments = CoursePreviewFragment.this.createCourseAreaFragments();
                final ViewPager viewPager = CoursePreviewFragment.this.viewPager;
                if (viewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager = null;
                }
                final CoursePreviewFragment coursePreviewFragment = CoursePreviewFragment.this;
                FragmentManager childFragmentManager = coursePreviewFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                viewPager.setAdapter(new BaseFragmentAdapter(childFragmentManager, arrayListCreateCourseAreaFragments, null));
                viewPager.post(new Runnable() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$setupViewPagerWithFragments$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CoursePreviewFragment.C220961.invokeSuspend$lambda$1$lambda$0(viewPager, coursePreviewFragment);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ViewPager viewPager, CoursePreviewFragment coursePreviewFragment) {
            viewPager.setCurrentItem(0, false);
            coursePreviewFragment.weekNo = 0;
        }
    }

    public final void setupViewPagerWithFragments() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220961(null), 3, null);
    }

    public final ArrayList<CourseAreaFragment> createCourseAreaFragments() {
        ArrayList<CourseAreaFragment> arrayList = new ArrayList<>();
        int i = 0;
        while (i < 25) {
            CourseAreaFragment courseAreaFragment = new CourseAreaFragment();
            i++;
            courseAreaFragment.setArguments(BundleKt.bundleOf(TuplesKt.m86450to("weekNo", Integer.valueOf(i)), TuplesKt.m86450to("isCurrWeek", Boolean.FALSE), TuplesKt.m86450to("is_preview_mode", Boolean.valueOf(this.isPreviewMode))));
            arrayList.add(courseAreaFragment);
        }
        return arrayList;
    }

    public final void updateWeekDisplay(int weekNo) {
        String strValueOf = String.valueOf(weekNo + 1);
        TextView textView = this.weekTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTv");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.week_number_format, strValueOf));
        TextView textView3 = this.weekTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTv");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(Color.parseColor("#F86344"));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.weekNo != position) {
            ViewPager viewPager = this.viewPager;
            CoursePreviewViewModel coursePreviewViewModel = null;
            if (viewPager != null) {
                if (viewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager = null;
                }
                viewPager.setCurrentItem(position, false);
            }
            CoursePreviewViewModel coursePreviewViewModel2 = this.viewModel;
            if (coursePreviewViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                coursePreviewViewModel = coursePreviewViewModel2;
            }
            coursePreviewViewModel.onWeekChanged(position);
            this.weekNo = position;
            initWeekTimeLines();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.preview.CoursePreviewFragment$initWeekTimeLines$1 */
    /* JADX INFO: compiled from: CoursePreviewFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.preview.CoursePreviewFragment$initWeekTimeLines$1", m86453f = "CoursePreviewFragment.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS}, m86456m = "invokeSuspend", m86457n = {"$this$launch", "calendar"}, m86458s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nCoursePreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoursePreviewFragment.kt\ncom/tmall/campus/course/preview/CoursePreviewFragment$initWeekTimeLines$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1864#2,3:488\n1855#2,2:491\n1#3:493\n*S KotlinDebug\n*F\n+ 1 CoursePreviewFragment.kt\ncom/tmall/campus/course/preview/CoursePreviewFragment$initWeekTimeLines$1\n*L\n344#1:488,3\n374#1:491,2\n*E\n"})
    public static final class C220931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C220931(Continuation<? super C220931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C220931 c220931 = CoursePreviewFragment.this.new C220931(continuation);
            c220931.L$0 = obj;
            return c220931;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object startDate;
            Calendar calendar;
            Object next;
            int iIntValue;
            String str;
            String string;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoursePreviewFragment.this.weekTimeLineList.clear();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(TimeUtils.INSTANCE.getNowMills());
                SemesterDateUtils semesterDateUtils = SemesterDateUtils.INSTANCE;
                this.L$0 = coroutineScope;
                this.L$1 = calendar2;
                this.label = 1;
                startDate = semesterDateUtils.getStartDate(this);
                if (startDate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                calendar = calendar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                calendar = (Calendar) this.L$1;
                ResultKt.throwOnFailure(obj);
                startDate = obj;
            }
            List<Long> weekTimestampsByNumber = CourseDateUtils.INSTANCE.getWeekTimestampsByNumber((String) startDate, CoursePreviewFragment.this.weekNo);
            List<Long> list = weekTimestampsByNumber;
            CoursePreviewFragment coursePreviewFragment = CoursePreviewFragment.this;
            int i3 = 0;
            for (Object obj2 : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                long jLongValue = ((Number) obj2).longValue();
                calendar.setTimeInMillis(jLongValue);
                int i5 = calendar.get(7);
                int i6 = calendar.get(5);
                switch (i5) {
                    case 2:
                        str = "一";
                        break;
                    case 3:
                        str = "二";
                        break;
                    case 4:
                        str = "三";
                        break;
                    case 5:
                        str = "四";
                        break;
                    case 6:
                        str = "五";
                        break;
                    case 7:
                        str = "六";
                        break;
                    default:
                        str = "日";
                        break;
                }
                if (i6 > 9) {
                    string = String.valueOf(i6);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append('0');
                    sb.append(i6);
                    string = sb.toString();
                }
                if (i6 == i2 && i3 > 0) {
                    int i7 = calendar.get(2) + i2;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append((char) 26376);
                    string = sb2.toString();
                }
                coursePreviewFragment.weekTimeLineList.add(new CourseWeekNoBean(str, string, CourseDateUtils.INSTANCE.isSameDay(TimeUtils.INSTANCE.getNowMills(), jLongValue)));
                i3 = i4;
                list = list;
                i2 = 1;
            }
            List<Long> list2 = list;
            CourseWeekNoAdapter courseWeekNoAdapter = null;
            if (!weekTimestampsByNumber.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    calendar.setTimeInMillis(((Number) it.next()).longValue());
                    int i8 = calendar.get(2) + 1;
                    linkedHashMap.put(Boxing.boxInt(i8), Boxing.boxInt(((Number) linkedHashMap.getOrDefault(Boxing.boxInt(i8), Boxing.boxInt(0))).intValue() + 1));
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
                TextView textView = CoursePreviewFragment.this.mouthTv;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mouthTv");
                    textView = null;
                }
                textView.setText(String.valueOf(iIntValue));
            }
            CoursePreviewFragment coursePreviewFragment2 = CoursePreviewFragment.this;
            coursePreviewFragment2.weekTimeLineAdapter = new CourseWeekNoAdapter(coursePreviewFragment2.requireContext(), CoursePreviewFragment.this.weekTimeLineList);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(CoursePreviewFragment.this.requireContext(), 7);
            RecyclerView recyclerView = CoursePreviewFragment.this.weekTimeLineRv;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineRv");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(gridLayoutManager);
            RecyclerView recyclerView2 = CoursePreviewFragment.this.weekTimeLineRv;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineRv");
                recyclerView2 = null;
            }
            CourseWeekNoAdapter courseWeekNoAdapter2 = CoursePreviewFragment.this.weekTimeLineAdapter;
            if (courseWeekNoAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekTimeLineAdapter");
            } else {
                courseWeekNoAdapter = courseWeekNoAdapter2;
            }
            recyclerView2.setAdapter(courseWeekNoAdapter);
            return Unit.INSTANCE;
        }
    }

    private final void initWeekTimeLines() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220931(null), 3, null);
    }

    private final void registerCourseDataChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CourseDataChangeEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewFragment.registerCourseDataChangeEvent$lambda$14(this.f$0, (CourseDataChangeEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerCourseDataChangeEvent$lambda$14(CoursePreviewFragment this$0, CourseDataChangeEvent courseDataChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(courseDataChangeEvent);
        this$0.handleCourseDataChangeEvent(courseDataChangeEvent);
    }

    private final void handleCourseDataChangeEvent(CourseDataChangeEvent event) {
        View view;
        int i = WhenMappings.$EnumSwitchMapping$0[event.getAction().ordinal()];
        if ((i == 1 || i == 2 || i == 3 || i == 4 || i == 5) && FragmentExtensionsKt.isAlive(this) && (view = getView()) != null) {
            view.post(new Runnable() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    CoursePreviewFragment.handleCourseDataChangeEvent$lambda$15(this.f$0);
                }
            });
        }
    }

    public static final void handleCourseDataChangeEvent$lambda$15(CoursePreviewFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (FragmentExtensionsKt.isAlive(this$0)) {
            this$0.reloadAllCourseData();
        }
    }

    public final void reloadAllCourseData() {
        if (FragmentExtensionsKt.isAlive(this)) {
            forEachCourseAreaFragment(new Function1<CourseAreaFragment, Unit>() { // from class: com.tmall.campus.course.preview.CoursePreviewFragment.reloadAllCourseData.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CourseAreaFragment courseAreaFragment) {
                    invoke2(courseAreaFragment);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull CourseAreaFragment it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.reloadCourseData();
                }
            });
        }
    }

    private final void forEachCourseAreaFragment(Function1<? super CourseAreaFragment, Unit> action) {
        ViewPager viewPager;
        if (!FragmentExtensionsKt.isAlive(this) || (viewPager = this.viewPager) == null) {
            return;
        }
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        BaseFragmentAdapter baseFragmentAdapter = adapter instanceof BaseFragmentAdapter ? (BaseFragmentAdapter) adapter : null;
        if (baseFragmentAdapter == null) {
            return;
        }
        int count = baseFragmentAdapter.getCount();
        for (int i = 0; i < count; i++) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            StringBuilder sb = new StringBuilder();
            sb.append("android:switcher:");
            ViewPager viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            sb.append(viewPager2.getId());
            sb.append(':');
            sb.append(i);
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(sb.toString());
            CourseAreaFragment courseAreaFragment = fragmentFindFragmentByTag instanceof CourseAreaFragment ? (CourseAreaFragment) fragmentFindFragmentByTag : null;
            if (courseAreaFragment != null) {
                if (!FragmentExtensionsKt.isAlive(courseAreaFragment)) {
                    courseAreaFragment = null;
                }
                if (courseAreaFragment != null) {
                    action.invoke(courseAreaFragment);
                }
            }
        }
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    @NotNull
    public List<CourseGroup> getCourseGroupsForWeek(int weekNo) {
        List<CourseGroup> list;
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        Map<Integer, List<CourseGroup>> value = coursePreviewViewModel.getWeeklyGroupedCourseData().getValue();
        if (weekNo < 1 || weekNo > 25) {
            weekNo = -1;
        }
        return (value == null || (list = value.get(Integer.valueOf(weekNo))) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    @NotNull
    public String getTimeForSection(int section) {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        String str = coursePreviewViewModel.getSectionTimeMap().get(String.valueOf(section));
        return str == null ? "" : str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.iv_back) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        if (id == R$id.btn_apply) {
            CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
            if (coursePreviewViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                coursePreviewViewModel = null;
            }
            coursePreviewViewModel.onApplyClicked();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "CoursePreview";
    }
}
