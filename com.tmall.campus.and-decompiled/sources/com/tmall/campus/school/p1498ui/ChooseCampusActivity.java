package com.tmall.campus.school.p1498ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseschool.SchoolLogger;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CleanableEditText;
import com.tmall.campus.p1499ui.widget.CleanableSearchEditText;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.school.R$drawable;
import com.tmall.campus.school.R$id;
import com.tmall.campus.school.R$layout;
import com.tmall.campus.school.R$string;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChooseCampusActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/school/choose")
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0015H\u0016J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0016J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020*H\u0016J\u0010\u00101\u001a\u00020-2\u0006\u00100\u001a\u00020*H\u0016J\b\u00102\u001a\u00020-H\u0016J\u0010\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u0019H\u0002J\b\u00105\u001a\u00020-H\u0014J\b\u00106\u001a\u00020-H\u0002J\b\u00107\u001a\u00020-H\u0002J\b\u00108\u001a\u00020-H\u0002J\b\u00109\u001a\u00020-H\u0002J\u0016\u0010:\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020-2\u0006\u0010=\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020-H\u0082@¢\u0006\u0002\u0010@J\b\u0010A\u001a\u00020-H\u0002J\u0010\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020&H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/school/ui/ChooseCampusActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "campusViewModel", "Lcom/tmall/campus/school/ui/CampusViewModel;", "getCampusViewModel", "()Lcom/tmall/campus/school/ui/CampusViewModel;", "campusViewModel$delegate", "Lkotlin/Lazy;", "cetSearch", "Lcom/tmall/campus/ui/widget/CleanableSearchEditText;", "clCurrentChoose", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clCurrentLocation", "clNearbyCampus", "currentLocation", "Lcom/tmall/campus/map/bean/LatLon;", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "keyword", "", "nearbyCampusAdapter", "Lcom/tmall/campus/school/ui/NearbyCampusRecyclerAdapter;", "nearestCampus", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "rvNearbyCampus", "Landroidx/recyclerview/widget/RecyclerView;", "searchJob", "Lkotlinx/coroutines/Job;", "searchKeyword", "selectedCampusInfo", "tvCurrentChoose", "Landroid/widget/TextView;", "tvCurrentSchool", "tvNearbyLabel", "tvRelocate", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "getLayoutId", "", "getTrackPageName", "initRecyclerView", "", "initView", "keyBoardHide", "height", "keyBoardShow", "onBackPressed", "onCampusSelected", "campusInfo", "onResume", "registerCampusChangeListener", "registerEditTextChangeListener", "registerKeyBoardChangeListener", "registerRelocateClickListener", "requestLocationListByKeyword", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestLocationNearBy", "latLon", "(Lcom/tmall/campus/map/bean/LatLon;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMyLocation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showNoCampusView", "showSearchedUI", "isSearching", "Companion", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ChooseCampusActivity extends BaseActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: campusViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy campusViewModel = LazyKt__LazyJVMKt.lazy(new Function0<CampusViewModel>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$campusViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusViewModel invoke() {
            return (CampusViewModel) new ViewModelProvider(this.this$0).get(CampusViewModel.class);
        }
    });
    public CleanableSearchEditText cetSearch;
    public ConstraintLayout clCurrentChoose;
    public ConstraintLayout clCurrentLocation;
    public ConstraintLayout clNearbyCampus;

    @Nullable
    public LatLon currentLocation;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;

    @Nullable
    public String keyword;

    @Nullable
    public NearbyCampusRecyclerAdapter nearbyCampusAdapter;

    @Nullable
    public CampusInfo nearestCampus;
    public RecyclerView rvNearbyCampus;

    @Nullable
    public Job searchJob;

    @Nullable
    public String searchKeyword;

    @Nullable
    public CampusInfo selectedCampusInfo;
    public TextView tvCurrentChoose;
    public TextView tvCurrentSchool;
    public TextView tvNearbyLabel;
    public TextView tvRelocate;

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
    }

    public final CampusViewModel getCampusViewModel() {
        return (CampusViewModel) this.campusViewModel.getValue();
    }

    /* JADX INFO: compiled from: ChooseCampusActivity.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/school/ui/ChooseCampusActivity$Companion;", "", "()V", "LOCATION_PERMISSION", "", "TAG", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) ChooseCampusActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_main_choose_school;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.cet_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cetSearch = (CleanableSearchEditText) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_current_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCurrentSchool = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_relocate);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvRelocate = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.cl_current_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clCurrentLocation = (ConstraintLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.cl_nearby_campus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clNearbyCampus = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.rv_campus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.rvNearbyCampus = (RecyclerView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_nearby_campus_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvNearbyLabel = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.cl_current_choose);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.clCurrentChoose = (ConstraintLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_current_choose_campus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvCurrentChoose = (TextView) viewFindViewById9;
        ConstraintLayout constraintLayout = this.clCurrentLocation;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCurrentLocation");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.initView.1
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
                CampusInfo campusInfo = ChooseCampusActivity.this.nearestCampus;
                if (campusInfo != null) {
                    ChooseCampusActivity.this.onCampusSelected(campusInfo);
                }
            }
        });
        initRecyclerView();
        registerKeyBoardChangeListener();
        registerCampusChangeListener();
        registerRelocateClickListener();
        registerEditTextChangeListener();
    }

    private final void initRecyclerView() {
        NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter = new NearbyCampusRecyclerAdapter();
        nearbyCampusRecyclerAdapter.setOnItemClickListener(new Function1<CampusInfo, Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$initRecyclerView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CampusInfo campusInfo) {
                invoke2(campusInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CampusInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.onCampusSelected(it);
            }
        });
        this.nearbyCampusAdapter = nearbyCampusRecyclerAdapter;
        RecyclerView recyclerView = this.rvNearbyCampus;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvNearbyCampus");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.nearbyCampusAdapter);
        RecyclerView recyclerView3 = this.rvNearbyCampus;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvNearbyCampus");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
    }

    public final void onCampusSelected(CampusInfo campusInfo) {
        this.selectedCampusInfo = campusInfo;
        SchoolUtils.INSTANCE.updateCurrentCampus(this, campusInfo);
        onBackPressed();
    }

    public static final void registerCampusChangeListener$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerCampusChangeListener() {
        MutableLiveData<LatLon> myLocation = getCampusViewModel().getMyLocation();
        final Function1<LatLon, Unit> function1 = new Function1<LatLon, Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerCampusChangeListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LatLon latLon) {
                invoke2(latLon);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable LatLon latLon) {
                ChooseCampusActivity.this.hideLoading();
                ConstraintLayout constraintLayout = null;
                if (latLon == null) {
                    ConstraintLayout constraintLayout2 = ChooseCampusActivity.this.clNearbyCampus;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                    } else {
                        constraintLayout = constraintLayout2;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    return;
                }
                ChooseCampusActivity.this.currentLocation = latLon;
                ChooseCampusActivity chooseCampusActivity = ChooseCampusActivity.this;
                CoroutineExtensionsKt.launch$default((AppCompatActivity) chooseCampusActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new AnonymousClass1(chooseCampusActivity, latLon, null), 3, (Object) null);
            }

            /* JADX INFO: renamed from: com.tmall.campus.school.ui.ChooseCampusActivity$registerCampusChangeListener$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ChooseCampusActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.school.ui.ChooseCampusActivity$registerCampusChangeListener$1$1", m86453f = "ChooseCampusActivity.kt", m86454i = {}, m86455l = {129}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ LatLon $it;
                int label;
                final /* synthetic */ ChooseCampusActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ChooseCampusActivity chooseCampusActivity, LatLon latLon, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = chooseCampusActivity;
                    this.$it = latLon;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ChooseCampusActivity chooseCampusActivity = this.this$0;
                        LatLon latLon = this.$it;
                        this.label = 1;
                        if (chooseCampusActivity.requestLocationNearBy(latLon, this) == coroutine_suspended) {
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
        myLocation.observe(this, new Observer() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChooseCampusActivity.registerCampusChangeListener$lambda$1(function1, obj);
            }
        });
        MutableLiveData<CampusInfo> nearestCampus = getCampusViewModel().getNearestCampus();
        final Function1<CampusInfo, Unit> function12 = new Function1<CampusInfo, Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerCampusChangeListener.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CampusInfo campusInfo) {
                invoke2(campusInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable CampusInfo campusInfo) {
                Log.d("ChooseSchoolActivity", "registerCampusChangeListener: nearest: " + campusInfo);
                TextView textView = null;
                ConstraintLayout constraintLayout = null;
                if (campusInfo == null) {
                    ConstraintLayout constraintLayout2 = ChooseCampusActivity.this.clCurrentLocation;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCurrentLocation");
                    } else {
                        constraintLayout = constraintLayout2;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    return;
                }
                ConstraintLayout constraintLayout3 = ChooseCampusActivity.this.clCurrentLocation;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCurrentLocation");
                    constraintLayout3 = null;
                }
                ViewExtensionsKt.visible(constraintLayout3);
                ChooseCampusActivity.this.nearestCampus = campusInfo;
                TextView textView2 = ChooseCampusActivity.this.tvCurrentSchool;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCurrentSchool");
                } else {
                    textView = textView2;
                }
                textView.setText(campusInfo.getCampusName());
            }
        };
        nearestCampus.observe(this, new Observer() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChooseCampusActivity.registerCampusChangeListener$lambda$2(function12, obj);
            }
        });
        MutableLiveData<List<CampusInfo>> nearbyCampusList = getCampusViewModel().getNearbyCampusList();
        final Function1<List<? extends CampusInfo>, Unit> function13 = new Function1<List<? extends CampusInfo>, Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerCampusChangeListener.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CampusInfo> list) {
                invoke2((List<CampusInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<CampusInfo> list) {
                List<CampusInfo> list2 = list;
                ConstraintLayout constraintLayout = null;
                if (list2 == null || list2.isEmpty()) {
                    ConstraintLayout constraintLayout2 = ChooseCampusActivity.this.clNearbyCampus;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                    } else {
                        constraintLayout = constraintLayout2;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    return;
                }
                ChooseCampusActivity.this.hideErrorView();
                ConstraintLayout constraintLayout3 = ChooseCampusActivity.this.clNearbyCampus;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                } else {
                    constraintLayout = constraintLayout3;
                }
                ViewExtensionsKt.visible(constraintLayout);
                NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter = ChooseCampusActivity.this.nearbyCampusAdapter;
                if (nearbyCampusRecyclerAdapter != null) {
                    nearbyCampusRecyclerAdapter.setData(list);
                }
            }
        };
        nearbyCampusList.observe(this, new Observer() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChooseCampusActivity.registerCampusChangeListener$lambda$3(function13, obj);
            }
        });
        MutableLiveData<List<CampusInfo>> searchCampusList = getCampusViewModel().getSearchCampusList();
        final Function1<List<? extends CampusInfo>, Unit> function14 = new Function1<List<? extends CampusInfo>, Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerCampusChangeListener.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CampusInfo> list) {
                invoke2((List<CampusInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<CampusInfo> list) {
                NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter;
                List<CampusInfo> list2 = list;
                ConstraintLayout constraintLayout = null;
                if (list2 == null || list2.isEmpty()) {
                    ChooseCampusActivity.this.showNoCampusView();
                    ConstraintLayout constraintLayout2 = ChooseCampusActivity.this.clNearbyCampus;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                    } else {
                        constraintLayout = constraintLayout2;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    return;
                }
                ChooseCampusActivity.this.hideErrorView();
                ConstraintLayout constraintLayout3 = ChooseCampusActivity.this.clNearbyCampus;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                } else {
                    constraintLayout = constraintLayout3;
                }
                ViewExtensionsKt.visible(constraintLayout);
                String str = ChooseCampusActivity.this.keyword;
                if (str != null && (nearbyCampusRecyclerAdapter = ChooseCampusActivity.this.nearbyCampusAdapter) != null) {
                    nearbyCampusRecyclerAdapter.setColoredWord(str);
                }
                NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter2 = ChooseCampusActivity.this.nearbyCampusAdapter;
                if (nearbyCampusRecyclerAdapter2 != null) {
                    nearbyCampusRecyclerAdapter2.setData(list);
                }
            }
        };
        searchCampusList.observe(this, new Observer() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChooseCampusActivity.registerCampusChangeListener$lambda$4(function14, obj);
            }
        });
    }

    public static final void registerCampusChangeListener$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerCampusChangeListener$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void registerCampusChangeListener$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void registerRelocateClickListener() {
        TextView textView = this.tvRelocate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerRelocateClickListener.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.school.ui.ChooseCampusActivity$registerRelocateClickListener$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ChooseCampusActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.school.ui.ChooseCampusActivity$registerRelocateClickListener$1$1", m86453f = "ChooseCampusActivity.kt", m86454i = {}, m86455l = {168}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ChooseCampusActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ChooseCampusActivity chooseCampusActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = chooseCampusActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ChooseCampusActivity chooseCampusActivity = this.this$0;
                        this.label = 1;
                        if (chooseCampusActivity.requestMyLocation(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView2 = ChooseCampusActivity.this.tvRelocate;
                TextView textView3 = null;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                    textView2 = null;
                }
                if (!Intrinsics.areEqual(textView2.getText(), Resource.getString(R$string.relocate))) {
                    TextView textView4 = ChooseCampusActivity.this.tvRelocate;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                    } else {
                        textView3 = textView4;
                    }
                    if (Intrinsics.areEqual(textView3.getText(), Resource.getString(R$string.turn_on))) {
                        if (DeviceUtils.INSTANCE.isLocationEnabled(ChooseCampusActivity.this)) {
                            JumpPathUtils.openSettings(ChooseCampusActivity.this);
                            return;
                        } else {
                            JumpPathUtils.INSTANCE.openLocationSettings(ChooseCampusActivity.this);
                            return;
                        }
                    }
                    return;
                }
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ChooseCampusActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(ChooseCampusActivity.this, null), 2, (Object) null);
            }
        });
    }

    private final void registerEditTextChangeListener() {
        CleanableSearchEditText cleanableSearchEditText = this.cetSearch;
        if (cleanableSearchEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText = null;
        }
        cleanableSearchEditText.setTextChangeListener(new CleanableEditText.EditTextChangeListener() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.registerEditTextChangeListener.1
            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void beforeTextChanged(@Nullable String s) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void onTextChanged(@Nullable String s, int count) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void afterTextChanged(@Nullable String s) {
                Job job;
                ChooseCampusActivity.this.searchKeyword = s;
                if (ChooseCampusActivity.this.searchJob != null && ((job = ChooseCampusActivity.this.searchJob) == null || !job.isCompleted())) {
                    Job job2 = ChooseCampusActivity.this.searchJob;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, null, 1, null);
                    }
                    ChooseCampusActivity.this.searchJob = null;
                    return;
                }
                ChooseCampusActivity chooseCampusActivity = ChooseCampusActivity.this;
                chooseCampusActivity.searchJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) chooseCampusActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C22848x90487612(s, ChooseCampusActivity.this, null), 2, (Object) null);
            }
        });
    }

    public final Object requestLocationListByKeyword(String str, Continuation<? super Unit> continuation) {
        Object objQueryCampusByKeyword = getCampusViewModel().queryCampusByKeyword(str, continuation);
        return objQueryCampusByKeyword == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQueryCampusByKeyword : Unit.INSTANCE;
    }

    public final Object requestLocationNearBy(LatLon latLon, Continuation<? super Unit> continuation) {
        CampusViewModel campusViewModel = getCampusViewModel();
        Intrinsics.checkNotNullExpressionValue(campusViewModel, "<get-campusViewModel>(...)");
        Object nearbyCampusList = campusViewModel.getNearbyCampusList(latLon.getLatitude(), latLon.getLongitude(), (12 & 4) != 0 ? campusViewModel.mCurrentRadius : 0, (12 & 8) != 0 ? campusViewModel.mNearbyRadius : 0, continuation);
        return nearbyCampusList == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? nearbyCampusList : Unit.INSTANCE;
    }

    public final void showSearchedUI(boolean isSearching) {
        TextView textView = null;
        if (isSearching) {
            ConstraintLayout constraintLayout = this.clCurrentChoose;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCurrentChoose");
                constraintLayout = null;
            }
            ViewExtensionsKt.gone(constraintLayout);
            ConstraintLayout constraintLayout2 = this.clCurrentLocation;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clCurrentLocation");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.gone(constraintLayout2);
            TextView textView2 = this.tvNearbyLabel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNearbyLabel");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
            return;
        }
        NearbyCampusRecyclerAdapter nearbyCampusRecyclerAdapter = this.nearbyCampusAdapter;
        if (nearbyCampusRecyclerAdapter != null) {
            nearbyCampusRecyclerAdapter.setColoredWord(null);
        }
        ConstraintLayout constraintLayout3 = this.clCurrentChoose;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCurrentChoose");
            constraintLayout3 = null;
        }
        ViewExtensionsKt.visible(constraintLayout3);
        ConstraintLayout constraintLayout4 = this.clCurrentLocation;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCurrentLocation");
            constraintLayout4 = null;
        }
        ViewExtensionsKt.visible(constraintLayout4);
        TextView textView3 = this.tvNearbyLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNearbyLabel");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.visible(textView);
    }

    public final void showNoCampusView() {
        String string = Resource.getString(R$string.no_campus_tip);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.school.ui.ChooseCampusActivity.showNoCampusView.1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                RouterExtensionsKt.openWebViewUrl((Activity) ChooseCampusActivity.this, LocalUrlConfig.getFeedbackUrl$default(LocalUrlConfig.INSTANCE, null, 1, null));
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(ChooseCampusActivity.this.getResources().getColor(R$color.color_FF2842, null));
                ds.setUnderlineText(true);
            }
        }, string.length() - 3, string.length(), 33);
        showErrorView(R$drawable.ic_no_campus_found, spannableStringBuilder, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
            if (softKeyBoardHelper != null && softKeyBoardHelper.isShouldHideKeyboard(currentFocus, ev)) {
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
                SoftKeyBoardHelper softKeyBoardHelper2 = this.keyboardHelper;
                if (softKeyBoardHelper2 != null) {
                    softKeyBoardHelper2.hideKeyboard(currentFocus != null ? currentFocus.getWindowToken() : null);
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private final void registerKeyBoardChangeListener() {
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        this.keyboardHelper = softKeyBoardHelper;
        softKeyBoardHelper.setListener(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.school.ui.ChooseCampusActivity$onResume$1 */
    /* JADX INFO: compiled from: ChooseCampusActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.ui.ChooseCampusActivity$onResume$1", m86453f = "ChooseCampusActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 299}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228421(Continuation<? super C228421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChooseCampusActivity.this.new C228421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0190  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0194  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            TextView textView;
            TextView textView2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ConstraintLayout constraintLayout = null;
            TextView textView3 = null;
            TextView textView4 = null;
            ConstraintLayout constraintLayout2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampusInfo currentCampus = SchoolUtils.INSTANCE.getCurrentCampus();
                if (currentCampus != null) {
                    ChooseCampusActivity chooseCampusActivity = ChooseCampusActivity.this;
                    ConstraintLayout constraintLayout3 = chooseCampusActivity.clCurrentChoose;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCurrentChoose");
                        constraintLayout3 = null;
                    }
                    ViewExtensionsKt.visible(constraintLayout3);
                    TextView textView5 = chooseCampusActivity.tvCurrentChoose;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCurrentChoose");
                        textView5 = null;
                    }
                    textView5.setText(currentCampus.getCampusName());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ConstraintLayout constraintLayout4 = ChooseCampusActivity.this.clCurrentChoose;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clCurrentChoose");
                        constraintLayout4 = null;
                    }
                    ViewExtensionsKt.gone(constraintLayout4);
                }
                if (!DeviceUtils.INSTANCE.isLocationEnabled(ChooseCampusActivity.this)) {
                    TextView textView6 = ChooseCampusActivity.this.tvCurrentSchool;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCurrentSchool");
                        textView6 = null;
                    }
                    textView6.setText(Resource.getString(R$string.location_service_not_enabled));
                    TextView textView7 = ChooseCampusActivity.this.tvRelocate;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                        textView7 = null;
                    }
                    textView7.setText(Resource.getString(R$string.turn_on));
                    ConstraintLayout constraintLayout5 = ChooseCampusActivity.this.clNearbyCampus;
                    if (constraintLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                    } else {
                        constraintLayout2 = constraintLayout5;
                    }
                    ViewExtensionsKt.gone(constraintLayout2);
                    SchoolLogger.INSTANCE.reportPermission(1621, new String[0]);
                    return Unit.INSTANCE;
                }
                if (RTPermissions.checkPermission(ChooseCampusActivity.this, new String[]{C12995g.f54646g})) {
                    if (ChooseCampusActivity.this.searchKeyword == null) {
                        ChooseCampusActivity chooseCampusActivity2 = ChooseCampusActivity.this;
                        this.label = 1;
                        if (chooseCampusActivity2.requestMyLocation(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    textView = ChooseCampusActivity.this.tvRelocate;
                    if (textView != null) {
                    }
                    textView4.setText(Resource.getString(R$string.relocate));
                    SchoolLogger.INSTANCE.reportPermission(SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_SEED, new String[0]);
                    return Unit.INSTANCE;
                }
                if (!RTPermissions.checkPermission(ChooseCampusActivity.this, new String[]{C12995g.f54646g}) && ((Boolean) KVPreferences.INSTANCE.get(C12995g.f54646g, Boxing.boxBoolean(false))).booleanValue()) {
                    TextView textView8 = ChooseCampusActivity.this.tvCurrentSchool;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCurrentSchool");
                        textView8 = null;
                    }
                    textView8.setText(Resource.getString(R$string.location_permission_not_enabled));
                    TextView textView9 = ChooseCampusActivity.this.tvRelocate;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                        textView9 = null;
                    }
                    textView9.setText(Resource.getString(R$string.turn_on));
                    ConstraintLayout constraintLayout6 = ChooseCampusActivity.this.clNearbyCampus;
                    if (constraintLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clNearbyCampus");
                    } else {
                        constraintLayout = constraintLayout6;
                    }
                    ViewExtensionsKt.gone(constraintLayout);
                    SchoolLogger.INSTANCE.reportPermission(1621, new String[0]);
                    return Unit.INSTANCE;
                }
                this.label = 2;
                obj = RTPermissions.requestLocation(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    textView = ChooseCampusActivity.this.tvRelocate;
                    if (textView != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                    } else {
                        textView4 = textView;
                    }
                    textView4.setText(Resource.getString(R$string.relocate));
                    SchoolLogger.INSTANCE.reportPermission(SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_SEED, new String[0]);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        ChooseCampusActivity chooseCampusActivity3 = ChooseCampusActivity.this;
                        this.label = 3;
                        if (chooseCampusActivity3.requestMyLocation(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        textView2 = ChooseCampusActivity.this.tvRelocate;
                        if (textView2 != null) {
                        }
                        textView3.setText(Resource.getString(R$string.relocate));
                        SchoolLogger.INSTANCE.reportPermission(SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_SEED, new String[0]);
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    textView2 = ChooseCampusActivity.this.tvRelocate;
                    if (textView2 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRelocate");
                    } else {
                        textView3 = textView2;
                    }
                    textView3.setText(Resource.getString(R$string.relocate));
                    SchoolLogger.INSTANCE.reportPermission(SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_SEED, new String[0]);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C228421(null), 2, (Object) null);
    }

    public final Object requestMyLocation(Continuation<? super Unit> continuation) {
        showLoading();
        Object objRequestMyCampusByLocate = getCampusViewModel().requestMyCampusByLocate(this, continuation);
        return objRequestMyCampusByLocate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRequestMyCampusByLocate : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        CleanableSearchEditText cleanableSearchEditText = this.cetSearch;
        CleanableSearchEditText cleanableSearchEditText2 = null;
        if (cleanableSearchEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            cleanableSearchEditText = null;
        }
        cleanableSearchEditText.clearFocus();
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            CleanableSearchEditText cleanableSearchEditText3 = this.cetSearch;
            if (cleanableSearchEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cetSearch");
            } else {
                cleanableSearchEditText2 = cleanableSearchEditText3;
            }
            softKeyBoardHelper.hideKeyboard(cleanableSearchEditText2.getWindowToken());
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.school.ui.ChooseCampusActivity$onBackPressed$1 */
    /* JADX INFO: compiled from: ChooseCampusActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.ui.ChooseCampusActivity$onBackPressed$1", m86453f = "ChooseCampusActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228411(Continuation<? super C228411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChooseCampusActivity.this.new C228411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (ChooseCampusActivity.this.selectedCampusInfo == null) {
                    WVCallbackManager wVCallbackManager = WVCallbackManager.INSTANCE;
                    Intent intent = ChooseCampusActivity.this.getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                    WVCallbackManager.callbackError$default(wVCallbackManager, intent, "HY_USER_CANCELLED", "choose school canceled", null, 8, null);
                } else {
                    Intent intent2 = ChooseCampusActivity.this.getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                    WVCallbackManager.setCallbackResult(intent2, ChooseCampusActivity.this.selectedCampusInfo);
                }
                ChooseCampusActivity.super.onBackPressed();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C228411(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_School";
    }
}
