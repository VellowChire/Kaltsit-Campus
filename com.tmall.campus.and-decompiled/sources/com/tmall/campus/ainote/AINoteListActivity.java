package com.tmall.campus.ainote;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.didi.drouter.annotation.Router;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.AINoteListFragment;
import com.tmall.campus.ainote.GroupFilterDialog;
import com.tmall.campus.ainote.audio.AudioTransEntryHelper;
import com.tmall.campus.ainote.audio.AudioTransRepository;
import com.tmall.campus.ainote.audio.AudioTransState;
import com.tmall.campus.ainote.bean.NoteCollectEvent;
import com.tmall.campus.ainote.bean.NoteDeleteEvent;
import com.tmall.campus.ainote.bean.NoteEditEvent;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: AINoteListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/ainote/list")
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020\u0004H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020)H\u0002J\b\u0010,\u001a\u00020)H\u0014J\b\u0010-\u001a\u00020)H\u0014J!\u0010.\u001a\u00020)2\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020100\"\u000201H\u0002¢\u0006\u0002\u00102J\b\u00103\u001a\u00020)H\u0002J\b\u00104\u001a\u00020)H\u0002J\b\u00105\u001a\u00020)H\u0002J\b\u00106\u001a\u00020)H\u0002J\u001f\u00107\u001a\u00020)2\b\u00108\u001a\u0004\u0018\u00010\u00102\b\u00109\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010:R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/ainote/AINoteListActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "currentNoteCount", "", "currentTotalDurationMs", "", "flAudioEntry", "Landroid/widget/FrameLayout;", "fragmentAdapter", "Lcom/tmall/campus/ainote/AINoteFragmentAdapter;", "ivBack", "Landroid/widget/ImageView;", "ivFilterCourse", "ivTimeLabel", "lastCategory", "", "llCourseFilter", "Landroidx/appcompat/widget/LinearLayoutCompat;", "mediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "pagIcon", "Lorg/libpag/PAGView;", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "tvFilterCourse", "Landroid/widget/TextView;", "tvGreeting", "tvNoteCount", "tvRecordDuration", "viewModel", "Lcom/tmall/campus/ainote/AINoteViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/AINoteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getLayoutId", "getTrackPageName", "initView", "", "initViewPager", "observeRecordingState", MessageID.onDestroy, "onResume", "refreshTabs", "types", "", "Lcom/tmall/campus/ainote/AINoteListFragment$Type;", "([Lcom/tmall/campus/ainote/AINoteListFragment$Type;)V", "registerListeners", "renderStats", "showFilterDialog", "updateGreeting", "updateStats", "noteCount", "totalDurationMs", "(Ljava/lang/String;Ljava/lang/Long;)V", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAINoteListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AINoteListActivity.kt\ncom/tmall/campus/ainote/AINoteListActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1#2:227\n800#3,11:228\n766#3:239\n857#3,2:240\n1855#3,2:242\n800#3,11:244\n1855#3,2:255\n*S KotlinDebug\n*F\n+ 1 AINoteListActivity.kt\ncom/tmall/campus/ainote/AINoteListActivity\n*L\n195#1:228,11\n196#1:239\n196#1:240,2\n197#1:242,2\n204#1:244,11\n204#1:255,2\n*E\n"})
public final class AINoteListActivity extends BaseActivity {
    public int currentNoteCount;
    public long currentTotalDurationMs;
    public FrameLayout flAudioEntry;
    public AINoteFragmentAdapter fragmentAdapter;
    public ImageView ivBack;
    public ImageView ivFilterCourse;
    public ImageView ivTimeLabel;
    public LinearLayoutCompat llCourseFilter;

    @Nullable
    public TabLayoutMediator mediator;
    public PAGView pagIcon;
    public TabLayout tabLayout;
    public TextView tvFilterCourse;
    public TextView tvGreeting;
    public TextView tvNoteCount;
    public TextView tvRecordDuration;
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AINoteViewModel>() { // from class: com.tmall.campus.ainote.AINoteListActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AINoteViewModel invoke() {
            return (AINoteViewModel) new ViewModelProvider(this.this$0).get(AINoteViewModel.class);
        }
    });

    @NotNull
    public String lastCategory = Resource.getString(com.tmall.campus.p1499ui.R$string.all_group);

    public final AINoteViewModel getViewModel() {
        return (AINoteViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.tab_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tabLayout = (TabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_time_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivTimeLabel = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_greeting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvGreeting = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.ll_course_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.llCourseFilter = (LinearLayoutCompat) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_filter_course);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvFilterCourse = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_filter_course);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivFilterCourse = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_record_duration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvRecordDuration = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.tv_note_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvNoteCount = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.fl_audio_entry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.flAudioEntry = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.pag_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.pagIcon = (PAGView) viewFindViewById12;
        TabLayout tabLayout = this.tabLayout;
        PAGView pAGView = null;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        tabLayout.setElevation(0.0f);
        PAGView pAGView2 = this.pagIcon;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
            pAGView2 = null;
        }
        pAGView2.setPath("assets://pag/ainote_icon.pag");
        PAGView pAGView3 = this.pagIcon;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
        } else {
            pAGView = pAGView3;
        }
        pAGView.setRepeatCount(-1);
        updateStats("0", 0L);
        updateGreeting();
        initViewPager();
        registerListeners();
        observeRecordingState();
    }

    public final void initViewPager() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        this.fragmentAdapter = new AINoteFragmentAdapter(supportFragmentManager, lifecycle);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        AINoteFragmentAdapter aINoteFragmentAdapter = this.fragmentAdapter;
        if (aINoteFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            aINoteFragmentAdapter = null;
        }
        viewPager2.setAdapter(aINoteFragmentAdapter);
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        AINoteFragmentAdapter aINoteFragmentAdapter2 = this.fragmentAdapter;
        if (aINoteFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            aINoteFragmentAdapter2 = null;
        }
        viewPager23.setOffscreenPageLimit(aINoteFragmentAdapter2.getItemCount());
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager24;
        }
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout, viewPager22, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.ainote.AINoteListActivity$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                AINoteListActivity.initViewPager$lambda$0(this.f$0, tab, i);
            }
        });
        tabLayoutMediator.attach();
        this.mediator = tabLayoutMediator;
    }

    public static final void initViewPager$lambda$0(AINoteListActivity this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        AINoteFragmentAdapter aINoteFragmentAdapter = this$0.fragmentAdapter;
        if (aINoteFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            aINoteFragmentAdapter = null;
        }
        tab.setText(aINoteFragmentAdapter.getTitles().get(i));
    }

    public final void updateGreeting() {
        String str;
        int i = Calendar.getInstance().get(11);
        if (i < 12) {
            str = "早上好，同学️";
        } else if (i < 18) {
            str = "下午好，同学";
        } else {
            str = "晚上好，同学";
        }
        TextView textView = this.tvGreeting;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGreeting");
            textView = null;
        }
        textView.setText(str);
        ImageView imageView2 = this.ivTimeLabel;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTimeLabel");
        } else {
            imageView = imageView2;
        }
        imageView.setImageResource(i < 18 ? R$drawable.ic_note_home_sun : R$drawable.ic_note_home_moon);
    }

    public final void registerListeners() {
        LinearLayoutCompat linearLayoutCompat = this.llCourseFilter;
        FrameLayout frameLayout = null;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCourseFilter");
            linearLayoutCompat = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayoutCompat, new Function0<Unit>() { // from class: com.tmall.campus.ainote.AINoteListActivity.registerListeners.1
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
                AINoteListActivity.this.showFilterDialog();
            }
        });
        ImageView imageView = this.ivBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.AINoteListActivity.registerListeners.2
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
                AINoteListActivity.this.finish();
            }
        });
        FrameLayout frameLayout2 = this.flAudioEntry;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAudioEntry");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.AINoteListActivity.registerListeners.3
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
                Logger.INSTANCE.viewClick("page_note_home", BlockEnum.NOTE_FLOAT_RECORD_BUTTON.getBlock(), (Map<String, String>) null);
                AudioTransEntryHelper.launch$default(AudioTransEntryHelper.INSTANCE, AINoteListActivity.this, null, 2, null);
            }
        });
        LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(NoteDeleteEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.ainote.AINoteListActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListActivity.registerListeners$lambda$2(this.f$0, (NoteDeleteEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(NoteCollectEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.ainote.AINoteListActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListActivity.registerListeners$lambda$3(this.f$0, (NoteCollectEvent) obj);
            }
        }, 6, null);
        LiveEventBus.Bus.observe$default(liveEventBus.m78653on(NoteEditEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.ainote.AINoteListActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AINoteListActivity.registerListeners$lambda$4(this.f$0, (NoteEditEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerListeners$lambda$2(AINoteListActivity this$0, NoteDeleteEvent noteDeleteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currentNoteCount = RangesKt___RangesKt.coerceAtLeast(this$0.currentNoteCount - 1, 0);
        this$0.currentTotalDurationMs = RangesKt___RangesKt.coerceAtLeast(this$0.currentTotalDurationMs - noteDeleteEvent.getAudioDurationMs(), 0L);
        this$0.renderStats();
    }

    public static final void registerListeners$lambda$3(AINoteListActivity this$0, NoteCollectEvent noteCollectEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.refreshTabs(AINoteListFragment.Type.ALL, AINoteListFragment.Type.FAV);
    }

    public static final void registerListeners$lambda$4(AINoteListActivity this$0, NoteEditEvent noteEditEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new AINoteListActivity$registerListeners$6$1(this$0, null), 3, null);
    }

    public final void updateStats(@Nullable String noteCount, @Nullable Long totalDurationMs) {
        Integer intOrNull;
        this.currentNoteCount = (noteCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(noteCount)) == null) ? 0 : intOrNull.intValue();
        this.currentTotalDurationMs = totalDurationMs != null ? totalDurationMs.longValue() : 0L;
        renderStats();
    }

    public final void renderStats() {
        String string;
        TextView textView = this.tvNoteCount;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoteCount");
            textView = null;
        }
        textView.setText(String.valueOf(this.currentNoteCount));
        int i = (int) (this.currentTotalDurationMs / ((long) 60000));
        int i2 = i / 60;
        int i3 = i % 60;
        TextView textView3 = this.tvRecordDuration;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordDuration");
        } else {
            textView2 = textView3;
        }
        if (i2 <= 0) {
            string = i3 + "min";
        } else if (i3 > 0) {
            string = i2 + "h " + i3 + "min";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i2);
            sb.append('h');
            string = sb.toString();
        }
        textView2.setText(string);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListActivity$showFilterDialog$1 */
    /* JADX INFO: compiled from: AINoteListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListActivity$showFilterDialog$1", m86453f = "AINoteListActivity.kt", m86454i = {}, m86455l = {158}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211391(Continuation<? super C211391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListActivity.this.new C211391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = AINoteListActivity.this.getViewModel();
                this.label = 1;
                if (AINoteViewModel.loadCourseData$default(viewModel, AtomString.ATOM_EXT_filter, null, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GroupFilterDialog groupFilterDialogNewInstance$default = GroupFilterDialog.Companion.newInstance$default(GroupFilterDialog.INSTANCE, AtomString.ATOM_EXT_filter, null, 2, null);
            final AINoteListActivity aINoteListActivity = AINoteListActivity.this;
            groupFilterDialogNewInstance$default.setCourses(aINoteListActivity.getViewModel().getCourseData());
            groupFilterDialogNewInstance$default.setInitialSelected(aINoteListActivity.lastCategory);
            groupFilterDialogNewInstance$default.setOnConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.AINoteListActivity$showFilterDialog$1$dialog$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TextView textView = aINoteListActivity.tvFilterCourse;
                    AINoteFragmentAdapter aINoteFragmentAdapter = null;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvFilterCourse");
                        textView = null;
                    }
                    textView.setText(it);
                    boolean zAreEqual = Intrinsics.areEqual(it, Resource.getString(com.tmall.campus.p1499ui.R$string.all_group));
                    TextView textView2 = aINoteListActivity.tvFilterCourse;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvFilterCourse");
                        textView2 = null;
                    }
                    textView2.setTextColor(Resource.INSTANCE.getColor(zAreEqual ? com.tmall.campus.p1499ui.R$color.color_191919 : com.tmall.campus.p1499ui.R$color.color_8474FF));
                    ImageView imageView = aINoteListActivity.ivFilterCourse;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivFilterCourse");
                        imageView = null;
                    }
                    imageView.setImageResource(zAreEqual ? R$drawable.ic_default_filter : R$drawable.ic_selected_filter);
                    if (Intrinsics.areEqual(aINoteListActivity.lastCategory, it)) {
                        return;
                    }
                    aINoteListActivity.lastCategory = it;
                    if (zAreEqual) {
                        it = null;
                    }
                    AINoteFragmentAdapter aINoteFragmentAdapter2 = aINoteListActivity.fragmentAdapter;
                    if (aINoteFragmentAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                    } else {
                        aINoteFragmentAdapter = aINoteFragmentAdapter2;
                    }
                    aINoteFragmentAdapter.updateCourse(it);
                    List<Fragment> fragments = aINoteListActivity.getSupportFragmentManager().getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : fragments) {
                        if (obj2 instanceof AINoteListFragment) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((AINoteListFragment) it2.next()).updateCourse(it);
                    }
                }
            });
            FragmentManager supportFragmentManager = AINoteListActivity.this.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            groupFilterDialogNewInstance$default.show(supportFragmentManager, "course_filter");
            return Unit.INSTANCE;
        }
    }

    public final void showFilterDialog() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C211391(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.AINoteListActivity$observeRecordingState$1 */
    /* JADX INFO: compiled from: AINoteListActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteListActivity$observeRecordingState$1", m86453f = "AINoteListActivity.kt", m86454i = {}, m86455l = {184}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211351(Continuation<? super C211351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AINoteListActivity.this.new C211351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<AudioTransState> state = AudioTransRepository.INSTANCE.getState();
                final AINoteListActivity aINoteListActivity = AINoteListActivity.this;
                FlowCollector<? super AudioTransState> flowCollector = new FlowCollector() { // from class: com.tmall.campus.ainote.AINoteListActivity.observeRecordingState.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AudioTransState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull AudioTransState audioTransState, @NotNull Continuation<? super Unit> continuation) {
                        PAGView pAGView = null;
                        if (audioTransState.getIsRecording()) {
                            PAGView pAGView2 = aINoteListActivity.pagIcon;
                            if (pAGView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
                            } else {
                                pAGView = pAGView2;
                            }
                            pAGView.pause();
                        } else {
                            PAGView pAGView3 = aINoteListActivity.pagIcon;
                            if (pAGView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
                            } else {
                                pAGView = pAGView3;
                            }
                            PAGViewExtensionsKt.safePlay(pAGView);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (state.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void observeRecordingState() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C211351(null), 3, null);
    }

    public final void refreshTabs(AINoteListFragment.Type... types) {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof AINoteListFragment) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (ArraysKt___ArraysKt.contains(types, ((AINoteListFragment) obj2).getType())) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((AINoteListFragment) it.next()).refreshList();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        NoteDetailActivity.Companion companion = NoteDetailActivity.INSTANCE;
        if (companion.getNeedRefreshList()) {
            companion.setNeedRefreshList(false);
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : fragments) {
                if (obj instanceof AINoteListFragment) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AINoteListFragment) it.next()).refreshList();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        PAGView pAGView = this.pagIcon;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
            pAGView = null;
        }
        PAGViewExtensionsKt.stopAndReset(pAGView);
        PAGView pAGView2 = this.pagIcon;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagIcon");
            pAGView2 = null;
        }
        pAGView2.freeCache();
        TabLayoutMediator tabLayoutMediator = this.mediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.mediator = null;
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_ai_note_list;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_note_home";
    }
}
