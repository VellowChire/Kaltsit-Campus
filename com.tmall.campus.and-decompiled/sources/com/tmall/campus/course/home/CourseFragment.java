package com.tmall.campus.course.home;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.entity.LocalMedia;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.audio.AudioTransEntryHelper;
import com.tmall.campus.and.share.ShareUtils;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.CourseOnlineConfigs;
import com.tmall.campus.course.R$anim;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.adapter.BaseFragmentAdapter;
import com.tmall.campus.course.base.utils.CourseDateUtils;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.base.utils.SemesterDateUtils;
import com.tmall.campus.course.base.widget.CourseGuideDialog;
import com.tmall.campus.course.edit.week.WeekSwitchDialog;
import com.tmall.campus.course.event.CourseDataChangeEvent;
import com.tmall.campus.course.event.SemesterChangeEvent;
import com.tmall.campus.course.event.SuperCourseImportEvent;
import com.tmall.campus.course.home.AIImportingView;
import com.tmall.campus.course.home.AITaskStatusResult;
import com.tmall.campus.course.home.CourseAreaFragment;
import com.tmall.campus.course.home.CourseFragment;
import com.tmall.campus.course.home.CourseViewModel;
import com.tmall.campus.course.menu.CourseMenuAdapter;
import com.tmall.campus.course.menu.CourseMenuBean;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.timetable.TimeTableChangeEvent;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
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
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0016\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0086\u0001\u0087\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u00106\u001a\u000207H\u0002J \u00108\u001a\u0012\u0012\u0004\u0012\u00020:09j\b\u0012\u0004\u0012\u00020:`;2\u0006\u0010<\u001a\u00020\fH\u0002J\u0010\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020#H\u0002J\u001c\u0010?\u001a\u0002072\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u0002070AH\u0002J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\fH\u0016J\b\u0010F\u001a\u00020\fH\u0016J\b\u0010G\u001a\u00020HH\u0002J\n\u0010I\u001a\u0004\u0018\u00010HH\u0016J\n\u0010J\u001a\u0004\u0018\u00010KH\u0014J\u0010\u0010L\u001a\u00020H2\u0006\u0010M\u001a\u00020\fH\u0016J\u0010\u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020PH\u0002J\u0012\u0010Q\u001a\u0002072\b\u0010R\u001a\u0004\u0018\u00010SH\u0002J\u0010\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020)H\u0002J&\u0010V\u001a\u0002072\u0006\u0010W\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0C2\u0006\u0010U\u001a\u00020)H\u0002J\u0010\u0010[\u001a\u0002072\u0006\u0010O\u001a\u00020\\H\u0002J\b\u0010]\u001a\u000207H\u0002J\u0010\u0010^\u001a\u0002072\u0006\u0010O\u001a\u00020_H\u0002J\b\u0010`\u001a\u00020)H\u0002J\b\u0010a\u001a\u000207H\u0002J\b\u0010b\u001a\u000207H\u0002J\b\u0010c\u001a\u000207H\u0002J\b\u0010d\u001a\u000207H\u0002J\u0010\u0010e\u001a\u0002072\u0006\u0010>\u001a\u00020#H\u0016J\b\u0010f\u001a\u00020)H\u0016J\b\u0010g\u001a\u000207H\u0002J\b\u0010h\u001a\u000207H\u0002J\b\u0010i\u001a\u000207H\u0002J\b\u0010j\u001a\u000207H\u0002J\u0010\u0010k\u001a\u0002072\u0006\u0010l\u001a\u00020#H\u0017J\u0010\u0010m\u001a\u0002072\u0006\u0010n\u001a\u00020\fH\u0016J \u0010o\u001a\u0002072\u0006\u0010p\u001a\u00020\f2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\fH\u0016J\u0010\u0010t\u001a\u0002072\u0006\u0010p\u001a\u00020\fH\u0016J\b\u0010u\u001a\u000207H\u0002J\b\u0010v\u001a\u000207H\u0002J\b\u0010w\u001a\u000207H\u0002J\b\u0010x\u001a\u000207H\u0002J\b\u0010y\u001a\u000207H\u0002J\b\u0010z\u001a\u000207H\u0002J\b\u0010{\u001a\u000207H\u0002J\u0010\u0010|\u001a\u0002072\u0006\u0010}\u001a\u00020HH\u0002J\b\u0010~\u001a\u000207H\u0002J\b\u0010\u007f\u001a\u000207H\u0002J\t\u0010\u0080\u0001\u001a\u000207H\u0002J\t\u0010\u0081\u0001\u001a\u000207H\u0002J\t\u0010\u0082\u0001\u001a\u000207H\u0016J\t\u0010\u0083\u0001\u001a\u000207H\u0002J\t\u0010\u0084\u0001\u001a\u000207H\u0002J\t\u0010\u0085\u0001\u001a\u000207H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010,\u001a\u00060-R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b0\u00101R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0088\u0001"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lcom/tmall/campus/course/home/CourseAreaFragment$CourseDataProvider;", "()V", "addSemester", "Landroid/widget/ImageView;", "aiNoteEntry", "contactTv", "Landroid/widget/TextView;", "currSelectWeekNo", "", "currWeekNo", "currWeekSwitcher", "currentAITaskStatus", "Lcom/tmall/campus/course/home/AITaskStatusResult$AITaskStatus;", "drawLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "guideDialog", "Landroid/app/Dialog;", "getGuideDialog", "()Landroid/app/Dialog;", "guideDialog$delegate", "Lkotlin/Lazy;", "homeBackIv", "homeShare", "importOptionsPopup", "Lcom/tmall/campus/course/home/ImportOptionsPopupWindow;", "getImportOptionsPopup", "()Lcom/tmall/campus/course/home/ImportOptionsPopupWindow;", "importOptionsPopup$delegate", "importView", "Lcom/tmall/campus/course/home/AIImportingView;", "menuContainer", "Landroid/view/View;", "menusBackIv", "menusRv", "Landroidx/recyclerview/widget/RecyclerView;", "menusTitleTv", "semesterStartTimeSet", "", "semesterTv", "switchWeekLinear", "uiStateManager", "Lcom/tmall/campus/course/home/CourseFragment$CourseUIStateManager;", "viewModel", "Lcom/tmall/campus/course/home/CourseViewModel;", "getViewModel", "()Lcom/tmall/campus/course/home/CourseViewModel;", "viewModel$delegate", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "weekTv", "contactTech", "", "createCourseAreaFragments", "Ljava/util/ArrayList;", "Lcom/tmall/campus/course/home/CourseAreaFragment;", "Lkotlin/collections/ArrayList;", "displayWeekNo", "findViews", "contentView", "forEachCourseAreaFragment", "action", "Lkotlin/Function1;", "getCourseGroupsForWeek", "", "Lcom/tmall/campus/course/home/CourseGroup;", "weekNo", "getFragmentLayoutId", "getOwnerKey", "", "getPageName", "getStateViewContainer", "Landroid/view/ViewGroup;", "getTimeForSection", "section", "handleCourseDataChangeEvent", "event", "Lcom/tmall/campus/course/event/CourseDataChangeEvent;", "handleCourseShareSuccess", "shareInfo", "Lcom/tmall/campus/route/share/ShareInfo;", "handlePhotoImport", "fromOther", "handlePhotoSelectionResult", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "result", "Lcom/luck/picture/lib/entity/LocalMedia;", "handleSemesterChangeEvent", "Lcom/tmall/campus/course/event/SemesterChangeEvent;", "handleSemesterSwitch", "handleSuperCourseImportEvent", "Lcom/tmall/campus/course/event/SuperCourseImportEvent;", "hasAnyCourseData", "initComponents", "initHomeBackButton", "initImportView", "initSettingsDrawer", "initView", "isPreviewMode", "observeAITaskStatus", "observeCourseData", "observeCourseShare", "observeToastMessage", AtomString.ATOM_EXT_onClick, "view", "onPageScrollStateChanged", "state", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "openAudioNotePage", "rebuildCourseUI", "registerCourseDataChangeEvent", "registerEventListeners", "registerSemesterChangeEvent", "registerSuperCourseImportEvent", "registerTimeTableChangeEvent", "reloadAllCourseData", "message", "setupClickListeners", "setupObservers", "showImportOptionsPopup", "showWeekSwitchDialog", "startWork", "updateImportViewState", "updateInitialState", "updateSemesterDisplay", "Companion", "CourseUIStateManager", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCourseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseFragment.kt\ncom/tmall/campus/course/home/CourseFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,764:1\n254#2,2:765\n1855#3,2:767\n*S KotlinDebug\n*F\n+ 1 CourseFragment.kt\ncom/tmall/campus/course/home/CourseFragment\n*L\n196#1:765,2\n205#1:767,2\n*E\n"})
public final class CourseFragment extends BaseFragment implements View.OnClickListener, ViewPager.OnPageChangeListener, CourseAreaFragment.CourseDataProvider {
    public ImageView addSemester;
    public ImageView aiNoteEntry;
    public TextView contactTv;
    public TextView currWeekSwitcher;

    @Nullable
    public AITaskStatusResult.AITaskStatus currentAITaskStatus;
    public DrawerLayout drawLayout;
    public ImageView homeBackIv;
    public ImageView homeShare;
    public AIImportingView importView;
    public View menuContainer;
    public ImageView menusBackIv;
    public RecyclerView menusRv;
    public TextView menusTitleTv;
    public TextView semesterTv;
    public View switchWeekLinear;
    public ViewPager viewPager;
    public TextView weekTv;
    public final boolean semesterStartTimeSet = ((Boolean) KVPreferences.INSTANCE.get("semester_start_time_set", Boolean.FALSE)).booleanValue();

    /* JADX INFO: renamed from: guideDialog$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy guideDialog = LazyKt__LazyJVMKt.lazy(new Function0<CourseGuideDialog>() { // from class: com.tmall.campus.course.home.CourseFragment$guideDialog$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CourseGuideDialog invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return new CourseGuideDialog(fragmentActivityRequireActivity);
        }
    });

    /* JADX INFO: renamed from: importOptionsPopup$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy importOptionsPopup = LazyKt__LazyJVMKt.lazy(new Function0<ImportOptionsPopupWindow>() { // from class: com.tmall.campus.course.home.CourseFragment$importOptionsPopup$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImportOptionsPopupWindow invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ImportOptionsPopupWindow importOptionsPopupWindow = new ImportOptionsPopupWindow(fragmentActivityRequireActivity);
            final CourseFragment courseFragment = this.this$0;
            importOptionsPopupWindow.setOnPhotoImportListener(new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$importOptionsPopup$2$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AIImportingView aIImportingView = courseFragment.importView;
                    if (aIImportingView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("importView");
                        aIImportingView = null;
                    }
                    AIImportingView.ImportState currentState = aIImportingView.getCurrentState();
                    if (!courseFragment.getViewModel().getCourseData().isEmpty()) {
                        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.warm_tips_title), Resource.getString(R$string.course_import_confirmation_with_existing), null, null, 12, null);
                        final CourseFragment courseFragment2 = courseFragment;
                        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$importOptionsPopup$2$1$1$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$importOptionsPopup$2$1$1$1$1$1 */
                            /* JADX INFO: compiled from: CourseFragment.kt */
                            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                            @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$importOptionsPopup$2$1$1$1$1$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                            public static final class C220641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                int label;
                                final /* synthetic */ CourseFragment this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C220641(CourseFragment courseFragment, Continuation<? super C220641> continuation) {
                                    super(2, continuation);
                                    this.this$0 = courseFragment;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @NotNull
                                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                    return new C220641(this.this$0, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @Nullable
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                    return ((C220641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) {
                                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label != 0) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    this.this$0.handlePhotoImport(false);
                                    return Unit.INSTANCE;
                                }
                            }

                            public final void invoke(boolean z) {
                                if (z) {
                                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(courseFragment2), null, null, new C220641(courseFragment2, null), 3, null);
                                }
                            }
                        });
                        FragmentManager childFragmentManager = courseFragment.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                        normalConfirmDialogNewInstance$default.show(childFragmentManager, (String) null);
                        return;
                    }
                    if (currentState != AIImportingView.ImportState.AI_PROCESSING) {
                        courseFragment.handlePhotoImport(false);
                    } else {
                        CourseToast.showToast(Resource.getString(R$string.ai_processing_please_wait));
                    }
                }
            });
            return importOptionsPopupWindow;
        }
    });

    @NotNull
    public final CourseUIStateManager uiStateManager = new CourseUIStateManager();
    public int currWeekNo = 1;
    public int currSelectWeekNo = 1;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<CourseViewModel>() { // from class: com.tmall.campus.course.home.CourseFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CourseViewModel invoke() {
            return (CourseViewModel) new ViewModelProvider(this.this$0).get(CourseViewModel.class);
        }
    });

    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
                iArr[CourseDataChangeEvent.CourseAction.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CourseDataChangeEvent.CourseAction.AI_IMPORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SemesterChangeEvent.SemesterAction.values().length];
            try {
                iArr2[SemesterChangeEvent.SemesterAction.SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SemesterChangeEvent.SemesterAction.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SemesterChangeEvent.SemesterAction.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SemesterChangeEvent.SemesterAction.CLEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SuperCourseImportEvent.ImportAction.values().length];
            try {
                iArr3[SuperCourseImportEvent.ImportAction.PHOTO_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    public boolean isPreviewMode() {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    public final Dialog getGuideDialog() {
        return (Dialog) this.guideDialog.getValue();
    }

    public final ImportOptionsPopupWindow getImportOptionsPopup() {
        return (ImportOptionsPopupWindow) this.importOptionsPopup.getValue();
    }

    public final CourseViewModel getViewModel() {
        return (CourseViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    @NotNull
    public List<CourseGroup> getCourseGroupsForWeek(int weekNo) {
        List<CourseGroup> list;
        Map<Integer, List<CourseGroup>> value = getViewModel().getWeeklyGroupedCourseData().getValue();
        if (weekNo < 1 || weekNo > 25) {
            weekNo = -1;
        }
        return (value == null || (list = value.get(Integer.valueOf(weekNo))) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    @Override // com.tmall.campus.course.home.CourseAreaFragment.CourseDataProvider
    @NotNull
    public String getTimeForSection(int section) {
        String str = getViewModel().getSectionTimeMap().get(String.valueOf(section));
        return str == null ? "" : str;
    }

    public final void handleSemesterSwitch() {
        getViewModel().clearGuideDidShow();
        getViewModel().initializeData();
        updateSemesterDisplay();
        rebuildCourseUI();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        findViews(contentView);
        initComponents();
        updateInitialState();
    }

    private final void findViews(View contentView) {
        View viewFindViewById = contentView.findViewById(R$id.iv_ai_note);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.aiNoteEntry = (ImageView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.iv_home_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.homeShare = (ImageView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.iv_add_semester);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.addSemester = (ImageView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.menu_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.menuContainer = viewFindViewById4;
        View viewFindViewById5 = contentView.findViewById(R$id.tv_semester);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.semesterTv = (TextView) viewFindViewById5;
        View viewFindViewById6 = contentView.findViewById(R$id.tv_week);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.weekTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = contentView.findViewById(R$id.tv_current_week_switcher);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.currWeekSwitcher = (TextView) viewFindViewById7;
        View viewFindViewById8 = contentView.findViewById(R$id.ll_week_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.switchWeekLinear = viewFindViewById8;
        View viewFindViewById9 = contentView.findViewById(R$id.vp_week);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.viewPager = (ViewPager) viewFindViewById9;
        View viewFindViewById10 = contentView.findViewById(R$id.dl_drawer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.drawLayout = (DrawerLayout) viewFindViewById10;
        View viewFindViewById11 = contentView.findViewById(R$id.rv_menu);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.menusRv = (RecyclerView) viewFindViewById11;
        View viewFindViewById12 = contentView.findViewById(R$id.tv_course_settings);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.menusTitleTv = (TextView) viewFindViewById12;
        View viewFindViewById13 = contentView.findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.menusBackIv = (ImageView) viewFindViewById13;
        View viewFindViewById14 = contentView.findViewById(R$id.iv_home_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.homeBackIv = (ImageView) viewFindViewById14;
        View viewFindViewById15 = contentView.findViewById(R$id.contact_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.contactTv = (TextView) viewFindViewById15;
        View viewFindViewById16 = contentView.findViewById(R$id.ai_importing_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.importView = (AIImportingView) viewFindViewById16;
    }

    public final void initComponents() {
        ImageView imageView = null;
        if (VersionManager.INSTANCE.isLatestVersion()) {
            ImageView imageView2 = this.aiNoteEntry;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aiNoteEntry");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.gone(imageView);
        } else {
            ImageView imageView3 = this.aiNoteEntry;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aiNoteEntry");
            } else {
                imageView = imageView3;
            }
            ViewExtensionsKt.visible(imageView);
        }
        setupClickListeners();
        initHomeBackButton();
        initSettingsDrawer();
        initImportView();
        registerEventListeners();
    }

    public final void initHomeBackButton() {
        Intent intent;
        Bundle extras;
        FragmentActivity activity = getActivity();
        boolean z = true;
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            z = extras.getBoolean(C3793d.f5686q, true);
        }
        ImageView imageView = this.homeBackIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeBackIv");
            imageView = null;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    private final void setupClickListeners() {
        View[] viewArr = new View[7];
        ImageView imageView = this.homeBackIv;
        ViewPager viewPager = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeBackIv");
            imageView = null;
        }
        viewArr[0] = imageView;
        ImageView imageView2 = this.homeShare;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeShare");
            imageView2 = null;
        }
        viewArr[1] = imageView2;
        ImageView imageView3 = this.addSemester;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addSemester");
            imageView3 = null;
        }
        viewArr[2] = imageView3;
        View view = this.menuContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContainer");
            view = null;
        }
        viewArr[3] = view;
        TextView textView = this.currWeekSwitcher;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currWeekSwitcher");
            textView = null;
        }
        viewArr[4] = textView;
        View view2 = this.switchWeekLinear;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchWeekLinear");
            view2 = null;
        }
        viewArr[5] = view2;
        ImageView imageView4 = this.aiNoteEntry;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiNoteEntry");
            imageView4 = null;
        }
        viewArr[6] = imageView4;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) viewArr).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(this);
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager = viewPager2;
        }
        viewPager.addOnPageChangeListener(this);
    }

    public final void updateInitialState() {
        updateSemesterDisplay();
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$updateSemesterDisplay$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$updateSemesterDisplay$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {218}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220771(Continuation<? super C220771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            TextView textView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                this.label = 1;
                obj = SemesterInfoManager.loadSemesterInfo$default(semesterInfoManager, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String semesterDisplayText = SemesterInfoManager.INSTANCE.getSemesterDisplayText((SemesterInfo) obj);
            TextView textView2 = CourseFragment.this.semesterTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("semesterTv");
                textView2 = null;
            }
            textView2.setText(semesterDisplayText);
            TextView textView3 = CourseFragment.this.menusTitleTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menusTitleTv");
            } else {
                textView = textView3;
            }
            textView.setText(Resource.getString(R$string.semester_menus_title, semesterDisplayText));
            return Unit.INSTANCE;
        }
    }

    public final void updateSemesterDisplay() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220771(null), 3, null);
    }

    private final void registerEventListeners() {
        registerCourseDataChangeEvent();
        registerSemesterChangeEvent();
        registerSuperCourseImportEvent();
        registerTimeTableChangeEvent();
    }

    public final void registerTimeTableChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(TimeTableChangeEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.registerTimeTableChangeEvent$lambda$2(this.f$0, (TimeTableChangeEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerTimeTableChangeEvent$lambda$2(CourseFragment this$0, TimeTableChangeEvent timeTableChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new CourseFragment$registerTimeTableChangeEvent$1$1(this$0, null), 3, null);
    }

    public final void registerCourseDataChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CourseDataChangeEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.registerCourseDataChangeEvent$lambda$3(this.f$0, (CourseDataChangeEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerCourseDataChangeEvent$lambda$3(CourseFragment this$0, CourseDataChangeEvent courseDataChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(courseDataChangeEvent);
        this$0.handleCourseDataChangeEvent(courseDataChangeEvent);
    }

    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J&\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0003¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseFragment$CourseUIStateManager;", "", "(Lcom/tmall/campus/course/home/CourseFragment;)V", "hideCurrentWeekSwitcher", "", "currWeekSwitcher", "Landroid/widget/TextView;", "onWeekChanged", "weekNo", "", "weekTv", "currWeekNo", "showCurrentWeekSwitcher", "updateCurrentWeekSwitcherVisibility", "updateWeekDisplay", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCourseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseFragment.kt\ncom/tmall/campus/course/home/CourseFragment$CourseUIStateManager\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,764:1\n441#2:765\n441#2:766\n441#2:767\n252#3:768\n252#3:769\n*S KotlinDebug\n*F\n+ 1 CourseFragment.kt\ncom/tmall/campus/course/home/CourseFragment$CourseUIStateManager\n*L\n720#1:765\n723#1:766\n726#1:767\n733#1:768\n735#1:769\n*E\n"})
    public final class CourseUIStateManager {
        public final void updateCurrentWeekSwitcherVisibility(int weekNo, TextView currWeekSwitcher, int currWeekNo) {
            boolean z = currWeekNo != weekNo;
            if (!z || currWeekSwitcher.getVisibility() == 0) {
                if (z || currWeekSwitcher.getVisibility() != 0) {
                    return;
                }
                hideCurrentWeekSwitcher(currWeekSwitcher);
                return;
            }
            showCurrentWeekSwitcher(currWeekSwitcher);
        }

        public CourseUIStateManager() {
        }

        public final void onWeekChanged(int weekNo, @NotNull TextView weekTv, @NotNull TextView currWeekSwitcher, int currWeekNo) {
            Intrinsics.checkNotNullParameter(weekTv, "weekTv");
            Intrinsics.checkNotNullParameter(currWeekSwitcher, "currWeekSwitcher");
            updateWeekDisplay(weekNo, weekTv);
            updateCurrentWeekSwitcherVisibility(weekNo, currWeekSwitcher, currWeekNo);
        }

        @SuppressLint({"SetTextI18n"})
        public final void updateWeekDisplay(int weekNo, TextView weekTv) {
            if (weekNo >= 1 && weekNo <= 25) {
                if (weekNo == CourseFragment.this.currWeekNo) {
                    weekTv.setText(Resource.getString(R$string.week_number_format, String.valueOf(weekNo)));
                    weekTv.setTextColor(Color.parseColor("#FF000000"));
                    return;
                } else {
                    weekTv.setText(Resource.getString(R$string.week_number_format, String.valueOf(weekNo)));
                    weekTv.setTextColor(Color.parseColor("#F86344"));
                    return;
                }
            }
            weekTv.setText(Resource.getString(R$string.holiday_period));
            weekTv.setTextColor(Color.parseColor("#F86344"));
        }

        public final void showCurrentWeekSwitcher(TextView currWeekSwitcher) {
            currWeekSwitcher.startAnimation(AnimationUtils.loadAnimation(CourseFragment.this.getContext(), R$anim.slide_in_right));
            ViewExtensionsKt.visible(currWeekSwitcher);
        }

        public final void hideCurrentWeekSwitcher(TextView currWeekSwitcher) {
            currWeekSwitcher.startAnimation(AnimationUtils.loadAnimation(CourseFragment.this.getContext(), R$anim.slide_out_right));
            ViewExtensionsKt.gone(currWeekSwitcher);
        }
    }

    public final void registerSemesterChangeEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(SemesterChangeEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.registerSemesterChangeEvent$lambda$4(this.f$0, (SemesterChangeEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerSemesterChangeEvent$lambda$4(CourseFragment this$0, SemesterChangeEvent semesterChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(semesterChangeEvent);
        this$0.handleSemesterChangeEvent(semesterChangeEvent);
    }

    public final void registerSuperCourseImportEvent() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(SuperCourseImportEvent.class), this, getOwnerKey(), false, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.registerSuperCourseImportEvent$lambda$5(this.f$0, (SuperCourseImportEvent) obj);
            }
        }, 4, null);
    }

    public static final void registerSuperCourseImportEvent$lambda$5(CourseFragment this$0, SuperCourseImportEvent superCourseImportEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(superCourseImportEvent);
        this$0.handleSuperCourseImportEvent(superCourseImportEvent);
    }

    public final void handleCourseDataChangeEvent(final CourseDataChangeEvent event) {
        int i = WhenMappings.$EnumSwitchMapping$0[event.getAction().ordinal()];
        if (i == 1 || i == 2) {
            List<CourseInfo> courseList = event.getCourseList();
            if (courseList == null || courseList.isEmpty()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220591(event, null), 3, null);
            return;
        }
        if (i == 3) {
            View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        CourseFragment.handleCourseDataChangeEvent$lambda$6(this.f$0, event);
                    }
                });
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220614(null), 3, null);
        } else {
            String courseId = event.getCourseId();
            if (courseId == null || courseId.length() == 0) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220603(event, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CourseDataChangeEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220591(CourseDataChangeEvent courseDataChangeEvent, Continuation<? super C220591> continuation) {
            super(2, continuation);
            this.$event = courseDataChangeEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220591(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CourseViewModel.updateCourses$default(CourseFragment.this.getViewModel(), this.$event.getCourseList(), false, 2, null);
            return Unit.INSTANCE;
        }
    }

    public static final void handleCourseDataChangeEvent$lambda$6(CourseFragment this$0, CourseDataChangeEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        String message = event.getMessage();
        if (message == null) {
            message = Resource.getString(R$string.course_data_updated_notification);
        }
        this$0.reloadAllCourseData(message);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$3 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$3", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220603 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CourseDataChangeEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220603(CourseDataChangeEvent courseDataChangeEvent, Continuation<? super C220603> continuation) {
            super(2, continuation);
            this.$event = courseDataChangeEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220603(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220603) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CourseFragment.this.getViewModel().removeCourseById(this.$event.getCourseId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$4 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$handleCourseDataChangeEvent$4", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220614 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220614(Continuation<? super C220614> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220614(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220614) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CourseFragment.this.getViewModel().startAITaskPolling();
            return Unit.INSTANCE;
        }
    }

    public final void handleSemesterChangeEvent(SemesterChangeEvent event) {
        int i = WhenMappings.$EnumSwitchMapping$1[event.getAction().ordinal()];
        if (i == 1) {
            handleSemesterSwitch();
            return;
        }
        if (i == 2 || i == 3) {
            updateSemesterDisplay();
            rebuildCourseUI();
        } else {
            if (i != 4) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220631(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$handleSemesterChangeEvent$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$handleSemesterChangeEvent$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220631(Continuation<? super C220631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CourseFragment.this.getViewModel().updateCourses(CourseFragment.this.getViewModel().getCourseData(), true);
            return Unit.INSTANCE;
        }
    }

    private final String getOwnerKey() {
        String name = CourseFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final void forEachCourseAreaFragment(Function1<? super CourseAreaFragment, Unit> action) {
        ViewPager viewPager = this.viewPager;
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
                action.invoke(courseAreaFragment);
            }
        }
    }

    public final void reloadAllCourseData(String message) {
        forEachCourseAreaFragment(new Function1<CourseAreaFragment, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.reloadAllCourseData.1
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

    public final void initSettingsDrawer() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new CourseMenuBean[]{new CourseMenuBean(R$drawable.icon_semester_start_time, Resource.getString(R$string.semester_settings_menu_title), !this.semesterStartTimeSet), new CourseMenuBean(R$drawable.icon_semester_remind, Resource.getString(R$string.reminder_settings_menu_title), false)});
        RecyclerView recyclerView = this.menusRv;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menusRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        CourseMenuAdapter courseMenuAdapter = new CourseMenuAdapter(recyclerView.getContext(), listListOf);
        courseMenuAdapter.setOnMenuClickListener(new CourseFragment$initSettingsDrawer$1$1$1(this, recyclerView, listListOf, courseMenuAdapter));
        recyclerView.setAdapter(courseMenuAdapter);
        ImageView imageView = this.menusBackIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menusBackIv");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        String contactId = CourseOnlineConfigs.INSTANCE.getContactId();
        if (contactId == null || contactId.length() == 0) {
            TextView textView2 = this.contactTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactTv");
                textView2 = null;
            }
            ViewExtensionsKt.gone(textView2);
        } else {
            TextView textView3 = this.contactTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactTv");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
        }
        TextView textView4 = this.contactTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactTv");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(this);
    }

    public final void initImportView() {
        AIImportingView aIImportingView = this.importView;
        AIImportingView aIImportingView2 = null;
        if (aIImportingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importView");
            aIImportingView = null;
        }
        aIImportingView.setActionButtonClickListener(new Function1<View, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.initImportView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AIImportingView aIImportingView3 = CourseFragment.this.importView;
                AIImportingView aIImportingView4 = null;
                if (aIImportingView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("importView");
                    aIImportingView3 = null;
                }
                if (aIImportingView3.isShowing()) {
                    AIImportingView aIImportingView5 = CourseFragment.this.importView;
                    if (aIImportingView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("importView");
                    } else {
                        aIImportingView4 = aIImportingView5;
                    }
                    if (aIImportingView4.getCurrentState() == AIImportingView.ImportState.NO_COURSE_GUIDE) {
                        CourseFragment.this.handlePhotoImport(false);
                    }
                }
            }
        });
        AIImportingView aIImportingView3 = this.importView;
        if (aIImportingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importView");
        } else {
            aIImportingView2 = aIImportingView3;
        }
        aIImportingView2.setCloseButtonClickListener(new Function1<View, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.initImportView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AIImportingView aIImportingView4 = CourseFragment.this.importView;
                if (aIImportingView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("importView");
                    aIImportingView4 = null;
                }
                aIImportingView4.hide();
            }
        });
    }

    public final void updateImportViewState() {
        boolean zHasAnyCourseData = hasAnyCourseData();
        AITaskStatusResult value = getViewModel().getAiTaskStatusResult().getValue();
        AIImportingView aIImportingView = this.importView;
        if (aIImportingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importView");
            aIImportingView = null;
        }
        aIImportingView.updateState(value, zHasAnyCourseData);
        getViewModel().clearAITaskStatusResult();
    }

    public final boolean hasAnyCourseData() {
        Map<Integer, List<CourseGroup>> value = getViewModel().getWeeklyGroupedCourseData().getValue();
        return !(value == null || value.isEmpty());
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$startWork$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$startWork$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {426}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C220761(Continuation<? super C220761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CourseDateUtils courseDateUtils;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseFragment.this.setupObservers();
                CourseFragment.this.getViewModel().initializeData();
                CourseDateUtils courseDateUtils2 = CourseDateUtils.INSTANCE;
                SemesterDateUtils semesterDateUtils = SemesterDateUtils.INSTANCE;
                this.L$0 = courseDateUtils2;
                this.label = 1;
                Object startDate = semesterDateUtils.getStartDate(this);
                if (startDate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                courseDateUtils = courseDateUtils2;
                obj = startDate;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                courseDateUtils = (CourseDateUtils) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CourseFragment.this.currWeekNo = RangesKt___RangesKt.coerceIn(courseDateUtils.getCurrentWeekNumber((String) obj), 0, 26);
            int i2 = CourseFragment.this.currWeekNo >= 1 ? CourseFragment.this.currWeekNo : 0;
            ArrayList arrayListCreateCourseAreaFragments = CourseFragment.this.createCourseAreaFragments(i2);
            ViewPager viewPager = CourseFragment.this.viewPager;
            TextView textView = null;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            FragmentManager childFragmentManager = CourseFragment.this.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            viewPager.setAdapter(new BaseFragmentAdapter(childFragmentManager, arrayListCreateCourseAreaFragments, null));
            viewPager.setCurrentItem(i2);
            CourseUIStateManager courseUIStateManager = CourseFragment.this.uiStateManager;
            TextView textView2 = CourseFragment.this.weekTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekTv");
                textView2 = null;
            }
            TextView textView3 = CourseFragment.this.currWeekSwitcher;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currWeekSwitcher");
            } else {
                textView = textView3;
            }
            courseUIStateManager.onWeekChanged(i2, textView2, textView, CourseFragment.this.currWeekNo);
            MutableLiveData<Map<Integer, List<CourseGroup>>> weeklyGroupedCourseData = CourseFragment.this.getViewModel().getWeeklyGroupedCourseData();
            final CourseFragment courseFragment = CourseFragment.this;
            final Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit> function1 = new Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.startWork.1.2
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
                    if (map != null) {
                        courseFragment.forEachCourseAreaFragment(new Function1<CourseAreaFragment, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.startWork.1.2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CourseAreaFragment courseAreaFragment) {
                                invoke2(courseAreaFragment);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CourseAreaFragment fragment) {
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                                fragment.refreshCourseDataIfReady();
                            }
                        });
                    }
                }
            };
            weeklyGroupedCourseData.observe(courseFragment, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$startWork$1$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    function1.invoke(obj2);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220761(null), 3, null);
    }

    public final ArrayList<CourseAreaFragment> createCourseAreaFragments(int displayWeekNo) {
        ArrayList<CourseAreaFragment> arrayList = new ArrayList<>();
        int i = 0;
        while (i < 27) {
            CourseAreaFragment courseAreaFragment = new CourseAreaFragment();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.m86450to("weekNo", Integer.valueOf(i));
            pairArr[1] = TuplesKt.m86450to("isCurrWeek", Boolean.valueOf(i == displayWeekNo));
            courseAreaFragment.setArguments(BundleKt.bundleOf(pairArr));
            arrayList.add(courseAreaFragment);
            i++;
        }
        return arrayList;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (FragmentExtensionsKt.isAlive(this)) {
            this.currSelectWeekNo = position;
            CourseUIStateManager courseUIStateManager = this.uiStateManager;
            TextView textView = this.weekTv;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekTv");
                textView = null;
            }
            TextView textView3 = this.currWeekSwitcher;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currWeekSwitcher");
            } else {
                textView2 = textView3;
            }
            courseUIStateManager.onWeekChanged(position, textView, textView2, this.currWeekNo);
        }
    }

    public final void showImportOptionsPopup() {
        if (FragmentExtensionsKt.isAlive(this)) {
            ImageView imageView = this.addSemester;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addSemester");
                imageView = null;
            }
            if (imageView.getWindowToken() == null || getImportOptionsPopup().isShowing()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220751(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$showImportOptionsPopup$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$showImportOptionsPopup$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {497}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220751(Continuation<? super C220751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ImageView imageView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                this.label = 1;
                obj = SemesterInfoManager.loadSemesterInfo$default(semesterInfoManager, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String semesterDisplayText = SemesterInfoManager.INSTANCE.getSemesterDisplayText((SemesterInfo) obj);
            TextView textView = CourseFragment.this.semesterTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("semesterTv");
                textView = null;
            }
            textView.setText(semesterDisplayText);
            CourseFragment.this.getImportOptionsPopup().updateSemester(semesterDisplayText);
            ImportOptionsPopupWindow importOptionsPopup = CourseFragment.this.getImportOptionsPopup();
            ImageView imageView2 = CourseFragment.this.addSemester;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addSemester");
            } else {
                imageView = imageView2;
            }
            importOptionsPopup.showBelowAnchor(imageView);
            return Unit.INSTANCE;
        }
    }

    public final void handlePhotoImport(final boolean fromOther) {
        final Context context = getContext();
        if (context != null) {
            PhotoSelector.INSTANCE.openCameraAndGallery(context, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 2) != 0 ? 3 : 1, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 4) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 8) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 16) != 0 ? 30 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 32) != 0 ? 314572800L : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 64) != 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 128) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 256) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 512) == 0 ? new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.course.home.CourseFragment$handlePhotoImport$1$1
                @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
                public void onCancel() {
                }

                @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
                public void onResult(@NotNull List<? extends LocalMedia> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    CourseFragment courseFragment = this.this$0;
                    Context ctx = context;
                    Intrinsics.checkNotNullExpressionValue(ctx, "$ctx");
                    courseFragment.handlePhotoSelectionResult(ctx, result, fromOther);
                }
            } : null);
        }
    }

    public final void openAudioNotePage() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Logger.viewClick$default(Logger.INSTANCE, "page_course_home", BlockEnum.NOTE_COURSE_TOP_NOTE_ENTRY.getBlock(), null, 4, null);
            AudioTransEntryHelper.launch$default(AudioTransEntryHelper.INSTANCE, activity, null, 2, null);
        }
    }

    public final void handlePhotoSelectionResult(Context context, List<? extends LocalMedia> result, boolean fromOther) {
        List<String> realAbsolutePath = PhotoSelector.INSTANCE.getRealAbsolutePath(context, result);
        if (!realAbsolutePath.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220621((String) CollectionsKt___CollectionsKt.first((List) realAbsolutePath), fromOther, null), 3, null);
        } else {
            CourseToast.showToast(Resource.getString(R$string.no_image_selected));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$handlePhotoSelectionResult$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$handlePhotoSelectionResult$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $fromOther;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220621(String str, boolean z, Continuation<? super C220621> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$fromOther = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseFragment.this.new C220621(this.$path, this.$fromOther, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseViewModel viewModel = CourseFragment.this.getViewModel();
                String str = this.$path;
                boolean z = this.$fromOther;
                this.label = 1;
                if (viewModel.uploadCourseImage(str, z, this) == coroutine_suspended) {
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

    @Override // android.view.View.OnClickListener
    @SuppressLint({"RtlHardcoded"})
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Pair[] pairArr = new Pair[9];
        ImageView imageView = this.homeBackIv;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeBackIv");
            imageView = null;
        }
        pairArr[0] = TuplesKt.m86450to(Integer.valueOf(imageView.getId()), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Unit invoke() {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity == null) {
                    return null;
                }
                activity.finish();
                return Unit.INSTANCE;
            }
        });
        View view2 = this.menuContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContainer");
            view2 = null;
        }
        pairArr[1] = TuplesKt.m86450to(Integer.valueOf(view2.getId()), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DrawerLayout drawerLayout = this.this$0.drawLayout;
                if (drawerLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("drawLayout");
                    drawerLayout = null;
                }
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
        pairArr[2] = TuplesKt.m86450to(Integer.valueOf(R$id.iv_home_share), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!this.this$0.getViewModel().getCourseData().isEmpty()) {
                    this.this$0.getViewModel().shareCourseSchedule();
                } else {
                    CourseToast.showToast(Resource.getString(R$string.no_courses_added_yet));
                }
            }
        });
        pairArr[3] = TuplesKt.m86450to(Integer.valueOf(R$id.iv_add_semester), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.showImportOptionsPopup();
            }
        });
        pairArr[4] = TuplesKt.m86450to(Integer.valueOf(R$id.iv_ai_note), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.openAudioNotePage();
            }
        });
        pairArr[5] = TuplesKt.m86450to(Integer.valueOf(R$id.tv_current_week_switcher), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ViewPager viewPager = this.this$0.viewPager;
                if (viewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager = null;
                }
                viewPager.setCurrentItem(this.this$0.currWeekNo);
            }
        });
        ImageView imageView2 = this.menusBackIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menusBackIv");
            imageView2 = null;
        }
        pairArr[6] = TuplesKt.m86450to(Integer.valueOf(imageView2.getId()), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DrawerLayout drawerLayout = this.this$0.drawLayout;
                if (drawerLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("drawLayout");
                    drawerLayout = null;
                }
                drawerLayout.closeDrawers();
            }
        });
        View view3 = this.switchWeekLinear;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchWeekLinear");
            view3 = null;
        }
        pairArr[7] = TuplesKt.m86450to(Integer.valueOf(view3.getId()), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.showWeekSwitchDialog();
            }
        });
        TextView textView2 = this.contactTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactTv");
        } else {
            textView = textView2;
        }
        pairArr[8] = TuplesKt.m86450to(Integer.valueOf(textView.getId()), new Function0<Unit>() { // from class: com.tmall.campus.course.home.CourseFragment$onClick$clickActions$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.contactTech();
            }
        });
        Function0 function0 = (Function0) MapsKt__MapsKt.mapOf(pairArr).get(Integer.valueOf(view.getId()));
        if (function0 != null) {
        }
    }

    public final void contactTech() {
        ((Request) ((Request) DRouter.build("/chat/details").putExtra("uid", CourseOnlineConfigs.INSTANCE.getContactId())).putExtra("needDecode", false)).start(getContext());
    }

    public final void showWeekSwitchDialog() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        WeekSwitchDialog weekSwitchDialog = new WeekSwitchDialog(contextRequireContext, this.currSelectWeekNo, this.currWeekNo);
        weekSwitchDialog.setOnItemClickListener(new WeekSwitchDialog.OnItemClickListener() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda2
            @Override // com.tmall.campus.course.edit.week.WeekSwitchDialog.OnItemClickListener
            public final void onClick(int i, boolean z) {
                CourseFragment.showWeekSwitchDialog$lambda$13(this.f$0, i, z);
            }
        });
        weekSwitchDialog.show();
    }

    public static final void showWeekSwitchDialog$lambda$13(CourseFragment this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager viewPager = this$0.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(i);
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

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_course_home;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupObservers() {
        observeCourseShare();
        observeAITaskStatus();
        observeCourseData();
        observeToastMessage();
    }

    public static final void observeToastMessage$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeToastMessage() {
        MutableLiveData<String> toastMessage = getViewModel().getToastMessage();
        final C220721 c220721 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.observeToastMessage.1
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
        toastMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.observeToastMessage$lambda$14(c220721, obj);
            }
        });
    }

    public static final void observeCourseShare$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeCourseShare() {
        MutableLiveData<CourseViewModel.CourseShareResult> courseShareResult = getViewModel().getCourseShareResult();
        final Function1<CourseViewModel.CourseShareResult, Unit> function1 = new Function1<CourseViewModel.CourseShareResult, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.observeCourseShare.1

            /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$observeCourseShare$1$WhenMappings */
            /* JADX INFO: compiled from: CourseFragment.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CourseViewModel.CourseShareResult.Status.values().length];
                    try {
                        iArr[CourseViewModel.CourseShareResult.Status.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CourseViewModel.CourseShareResult.Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CourseViewModel.CourseShareResult courseShareResult2) {
                invoke2(courseShareResult2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CourseViewModel.CourseShareResult courseShareResult2) {
                int i = WhenMappings.$EnumSwitchMapping$0[courseShareResult2.getStatus().ordinal()];
                if (i == 1) {
                    CourseFragment.this.handleCourseShareSuccess(courseShareResult2.getShareInfo());
                } else {
                    if (i != 2) {
                        return;
                    }
                    CourseToast.showToast(Resource.getString(R$string.share_failed_prefix, courseShareResult2.getMessage()));
                }
            }
        };
        courseShareResult.observe(this, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.observeCourseShare$lambda$15(function1, obj);
            }
        });
    }

    public static final void observeAITaskStatus$lambda$16(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeAITaskStatus() {
        MutableLiveData<AITaskStatusResult> aiTaskStatusResult = getViewModel().getAiTaskStatusResult();
        final Function1<AITaskStatusResult, Unit> function1 = new Function1<AITaskStatusResult, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.observeAITaskStatus.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AITaskStatusResult aITaskStatusResult) {
                invoke2(aITaskStatusResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AITaskStatusResult aITaskStatusResult) {
                if (aITaskStatusResult != null && aITaskStatusResult.isPop()) {
                    CourseFragment courseFragment = CourseFragment.this;
                    String taskStatus = aITaskStatusResult.getTaskStatus();
                    courseFragment.currentAITaskStatus = taskStatus != null ? AITaskStatusResult.AITaskStatus.INSTANCE.fromCode(taskStatus) : null;
                    CourseFragment.this.updateImportViewState();
                    if (CourseFragment.this.currentAITaskStatus == AITaskStatusResult.AITaskStatus.SUCCESS) {
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(CourseFragment.this), null, null, new AnonymousClass2(CourseFragment.this, null), 3, null);
                    }
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$observeAITaskStatus$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: CourseFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$observeAITaskStatus$1$2", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {MediaPlayer.f51877xf1b57e33}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CourseFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CourseFragment courseFragment, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = courseFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CourseViewModel viewModel = this.this$0.getViewModel();
                        this.label = 1;
                        if (viewModel.loadCourseData(this) == coroutine_suspended) {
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
        };
        aiTaskStatusResult.observe(this, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.observeAITaskStatus$lambda$16(function1, obj);
            }
        });
    }

    public static final void observeCourseData$lambda$17(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeCourseData() {
        MutableLiveData<Map<Integer, List<CourseGroup>>> weeklyGroupedCourseData = getViewModel().getWeeklyGroupedCourseData();
        final Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit> function1 = new Function1<Map<Integer, ? extends List<? extends CourseGroup>>, Unit>() { // from class: com.tmall.campus.course.home.CourseFragment.observeCourseData.1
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
                if (CourseFragment.this.getViewModel().getCourseData().isEmpty() && !CourseFragment.this.getViewModel().getGuideDidShow()) {
                    CourseFragment.this.getGuideDialog().show();
                    CourseFragment.this.getViewModel().markGuideDidShow();
                }
                CourseFragment.this.updateImportViewState();
                CourseFragment.this.reloadAllCourseData(Resource.getString(R$string.course_data_updated_notification));
            }
        };
        weeklyGroupedCourseData.observe(this, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.observeCourseData$lambda$17(function1, obj);
            }
        });
        MutableLiveData<Boolean> courseDataLoading = getViewModel().getCourseDataLoading();
        final C220702 c220702 = new C220702();
        courseDataLoading.observe(this, new Observer() { // from class: com.tmall.campus.course.home.CourseFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseFragment.observeCourseData$lambda$18(c220702, obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$observeCourseData$2 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "isLoading", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C220702 extends Lambda implements Function1<Boolean, Unit> {
        public C220702() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke2(bool);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Boolean bool, CourseFragment this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                BaseFragment.showLoading$default(this$0, null, null, null, null, null, null, null, ScanResult.TX_POWER_NOT_PRESENT, null);
            } else {
                this$0.hideLoading();
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Boolean bool) {
            View view = CourseFragment.this.getView();
            if (view != null) {
                final CourseFragment courseFragment = CourseFragment.this;
                view.post(new Runnable() { // from class: com.tmall.campus.course.home.CourseFragment$observeCourseData$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CourseFragment.C220702.invoke$lambda$0(bool, courseFragment);
                    }
                });
            }
        }
    }

    public static final void observeCourseData$lambda$18(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void handleCourseShareSuccess(ShareInfo shareInfo) {
        FragmentActivity activity;
        if (shareInfo == null || (activity = getActivity()) == null) {
            return;
        }
        ShareUtils shareUtils = ShareUtils.INSTANCE;
        Intrinsics.checkNotNull(activity);
        shareUtils.shareTextPanel(activity, shareInfo);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseFragment$rebuildCourseUI$1 */
    /* JADX INFO: compiled from: CourseFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseFragment$rebuildCourseUI$1", m86453f = "CourseFragment.kt", m86454i = {}, m86455l = {691}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C220731(Continuation<? super C220731> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C220731 c220731 = CourseFragment.this.new C220731(continuation);
            c220731.L$0 = obj;
            return c220731;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM87511constructorimpl;
            CourseFragment courseFragment;
            CourseDateUtils courseDateUtils;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    courseFragment = CourseFragment.this;
                    Result.Companion companion = Result.INSTANCE;
                    CourseDateUtils courseDateUtils2 = CourseDateUtils.INSTANCE;
                    SemesterDateUtils semesterDateUtils = SemesterDateUtils.INSTANCE;
                    this.L$0 = courseFragment;
                    this.L$1 = courseDateUtils2;
                    this.label = 1;
                    Object startDate = semesterDateUtils.getStartDate(this);
                    if (startDate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    courseDateUtils = courseDateUtils2;
                    obj = startDate;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    courseDateUtils = (CourseDateUtils) this.L$1;
                    courseFragment = (CourseFragment) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                int iCoerceIn = RangesKt___RangesKt.coerceIn(courseDateUtils.getCurrentWeekNumber((String) obj), 0, 26);
                courseFragment.currWeekNo = iCoerceIn;
                ArrayList arrayListCreateCourseAreaFragments = courseFragment.createCourseAreaFragments(iCoerceIn);
                ViewPager viewPager = courseFragment.viewPager;
                TextView textView = null;
                if (viewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager = null;
                }
                FragmentManager childFragmentManager = courseFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                viewPager.setAdapter(new BaseFragmentAdapter(childFragmentManager, arrayListCreateCourseAreaFragments, null));
                ViewPager viewPager2 = courseFragment.viewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                viewPager2.setCurrentItem(iCoerceIn);
                CourseUIStateManager courseUIStateManager = courseFragment.uiStateManager;
                TextView textView2 = courseFragment.weekTv;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("weekTv");
                    textView2 = null;
                }
                TextView textView3 = courseFragment.currWeekSwitcher;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currWeekSwitcher");
                } else {
                    textView = textView3;
                }
                courseUIStateManager.onWeekChanged(iCoerceIn, textView2, textView, courseFragment.currWeekNo);
                objM87511constructorimpl = Result.m87511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
            Result.m87514exceptionOrNullimpl(objM87511constructorimpl);
            return Unit.INSTANCE;
        }
    }

    public final void rebuildCourseUI() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C220731(null), 3, null);
    }

    public final void handleSuperCourseImportEvent(SuperCourseImportEvent event) {
        if (WhenMappings.$EnumSwitchMapping$2[event.getAction().ordinal()] == 1) {
            handlePhotoImport(true);
        }
    }
}
