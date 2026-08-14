package com.tmall.campus.course.semester;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.semester.bean.SemesterYearGroup;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterManageActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterManageActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "actionBtn", "Landroid/widget/TextView;", "adapter", "Lcom/tmall/campus/course/semester/SemesterGroupAdapter;", "groupRv", "Landroidx/recyclerview/widget/RecyclerView;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleTv", "viewModel", "Lcom/tmall/campus/course/semester/SemesterViewModel;", "getLayoutId", "", "getTrackPageName", "", "initView", "", "initViewComponents", "initViewModel", "initializeData", "observeViewModel", "setupClickListeners", "setupRecyclerView", "showCreateSemesterDialog", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SemesterManageActivity extends BaseActivity {
    public TextView actionBtn;
    public SemesterGroupAdapter adapter;
    public RecyclerView groupRv;
    public CampusTitleBar titleBar;
    public TextView titleTv;
    public SemesterViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_semester_manage;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initViewModel();
        initViewComponents();
        setupRecyclerView();
        setupClickListeners();
        observeViewModel();
        initializeData();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_semester_manage";
    }

    private final void initViewModel() {
        this.viewModel = (SemesterViewModel) new ViewModelProvider(this).get(SemesterViewModel.class);
    }

    private final void initViewComponents() {
        View viewFindViewById = findViewById(R$id.createSemester);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.actionBtn = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.groupRv = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.switchYear);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.titleTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.titleBar = (CampusTitleBar) viewFindViewById4;
    }

    private final void setupRecyclerView() {
        SemesterViewModel semesterViewModel = this.viewModel;
        SemesterGroupAdapter semesterGroupAdapter = null;
        if (semesterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel = null;
        }
        SemesterGroupAdapter semesterGroupAdapter2 = new SemesterGroupAdapter(semesterViewModel);
        this.adapter = semesterGroupAdapter2;
        semesterGroupAdapter2.setOnSemesterChangeListener(new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.setupRecyclerView.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: SemesterManageActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$1$1", m86453f = "SemesterManageActivity.kt", m86454i = {}, m86455l = {58}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ SemesterInfo $new;
                int label;
                final /* synthetic */ SemesterManageActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(SemesterManageActivity semesterManageActivity, SemesterInfo semesterInfo, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = semesterManageActivity;
                    this.$new = semesterInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$new, continuation);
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
                        SemesterViewModel semesterViewModel = this.this$0.viewModel;
                        if (semesterViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            semesterViewModel = null;
                        }
                        SemesterInfo semesterInfo = this.$new;
                        this.label = 1;
                        if (semesterViewModel.switchSemester(semesterInfo, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfo semesterInfo) {
                invoke2(semesterInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SemesterInfo semesterInfo) {
                Intrinsics.checkNotNullParameter(semesterInfo, "new");
                CoroutineExtensionsKt.launch$default((AppCompatActivity) SemesterManageActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(SemesterManageActivity.this, semesterInfo, null), 2, (Object) null);
            }
        });
        SemesterGroupAdapter semesterGroupAdapter3 = this.adapter;
        if (semesterGroupAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            semesterGroupAdapter3 = null;
        }
        semesterGroupAdapter3.setOnSemesterDeleteListener(new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.setupRecyclerView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfo semesterInfo) {
                invoke2(semesterInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final SemesterInfo semester) {
                Intrinsics.checkNotNullParameter(semester, "semester");
                NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.warm_tips_title), Resource.getString(R$string.semester_delete_no_course), null, null, 12, null);
                final SemesterManageActivity semesterManageActivity = SemesterManageActivity.this;
                normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$2$1$1$1 */
                    /* JADX INFO: compiled from: SemesterManageActivity.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$2$1$1$1", m86453f = "SemesterManageActivity.kt", m86454i = {}, m86455l = {64}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    public static final class C221491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ SemesterInfo $semester;
                        int label;
                        final /* synthetic */ SemesterManageActivity this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C221491(SemesterManageActivity semesterManageActivity, SemesterInfo semesterInfo, Continuation<? super C221491> continuation) {
                            super(2, continuation);
                            this.this$0 = semesterManageActivity;
                            this.$semester = semesterInfo;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C221491(this.this$0, this.$semester, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C221491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                SemesterViewModel semesterViewModel = this.this$0.viewModel;
                                if (semesterViewModel == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    semesterViewModel = null;
                                }
                                SemesterInfo semesterInfo = this.$semester;
                                this.label = 1;
                                if (semesterViewModel.deleteSemesters(semesterInfo, this) == coroutine_suspended) {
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
                            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(semesterManageActivity), null, null, new C221491(semesterManageActivity, semester, null), 3, null);
                        }
                    }
                });
                FragmentManager supportFragmentManager = SemesterManageActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
            }
        });
        SemesterGroupAdapter semesterGroupAdapter4 = this.adapter;
        if (semesterGroupAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            semesterGroupAdapter4 = null;
        }
        semesterGroupAdapter4.setOnSemesterCourseClearListener(new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.setupRecyclerView.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfo semesterInfo) {
                invoke2(semesterInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final SemesterInfo semester) {
                Intrinsics.checkNotNullParameter(semester, "semester");
                NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.warm_tips_title), Resource.getString(R$string.semester_clear_course_tooltips), null, null, 12, null);
                final SemesterManageActivity semesterManageActivity = SemesterManageActivity.this;
                normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$3$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$3$1$1$1 */
                    /* JADX INFO: compiled from: SemesterManageActivity.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterManageActivity$setupRecyclerView$3$1$1$1", m86453f = "SemesterManageActivity.kt", m86454i = {}, m86455l = {73}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    public static final class C221511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ SemesterInfo $semester;
                        int label;
                        final /* synthetic */ SemesterManageActivity this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C221511(SemesterManageActivity semesterManageActivity, SemesterInfo semesterInfo, Continuation<? super C221511> continuation) {
                            super(2, continuation);
                            this.this$0 = semesterManageActivity;
                            this.$semester = semesterInfo;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C221511(this.this$0, this.$semester, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C221511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                SemesterViewModel semesterViewModel = this.this$0.viewModel;
                                if (semesterViewModel == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    semesterViewModel = null;
                                }
                                SemesterInfo semesterInfo = this.$semester;
                                this.label = 1;
                                if (semesterViewModel.clearSemesterCourses(semesterInfo, this) == coroutine_suspended) {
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
                            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(semesterManageActivity), null, null, new C221511(semesterManageActivity, semester, null), 3, null);
                        }
                    }
                });
                FragmentManager supportFragmentManager = SemesterManageActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
            }
        });
        RecyclerView recyclerView = this.groupRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupRv");
            recyclerView = null;
        }
        SemesterGroupAdapter semesterGroupAdapter5 = this.adapter;
        if (semesterGroupAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            semesterGroupAdapter = semesterGroupAdapter5;
        }
        recyclerView.setAdapter(semesterGroupAdapter);
    }

    private final void setupClickListeners() {
        CampusTitleBar campusTitleBar = this.titleBar;
        TextView textView = null;
        if (campusTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            campusTitleBar = null;
        }
        campusTitleBar.setOnRightClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SemesterManageActivity.setupClickListeners$lambda$0(this.f$0, view);
            }
        });
        TextView textView2 = this.actionBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.setupClickListeners.2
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
                SemesterManageActivity.this.showCreateSemesterDialog();
            }
        });
    }

    public static final void setupClickListeners$lambda$0(SemesterManageActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SemesterViewModel semesterViewModel = this$0.viewModel;
        SemesterViewModel semesterViewModel2 = null;
        if (semesterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel = null;
        }
        if (semesterViewModel.isSemesterListEmpty()) {
            CourseToast.showToast(Resource.getString(R$string.no_semester_currently));
            return;
        }
        SemesterViewModel semesterViewModel3 = this$0.viewModel;
        if (semesterViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            semesterViewModel2 = semesterViewModel3;
        }
        semesterViewModel2.toggleEditMode();
    }

    private final void observeViewModel() {
        SemesterViewModel semesterViewModel = this.viewModel;
        SemesterViewModel semesterViewModel2 = null;
        if (semesterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel = null;
        }
        MutableLiveData<List<SemesterYearGroup>> yearGroups = semesterViewModel.getYearGroups();
        final Function1<List<? extends SemesterYearGroup>, Unit> function1 = new Function1<List<? extends SemesterYearGroup>, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends SemesterYearGroup> list) {
                invoke2((List<SemesterYearGroup>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SemesterYearGroup> list) {
                SemesterGroupAdapter semesterGroupAdapter = SemesterManageActivity.this.adapter;
                if (semesterGroupAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    semesterGroupAdapter = null;
                }
                Intrinsics.checkNotNull(list);
                semesterGroupAdapter.updateData(list);
            }
        };
        yearGroups.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$1(function1, obj);
            }
        });
        SemesterViewModel semesterViewModel3 = this.viewModel;
        if (semesterViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel3 = null;
        }
        MutableLiveData<Boolean> listUpdateAll = semesterViewModel3.getListUpdateAll();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.2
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
                    SemesterGroupAdapter semesterGroupAdapter = SemesterManageActivity.this.adapter;
                    if (semesterGroupAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        semesterGroupAdapter = null;
                    }
                    semesterGroupAdapter.notifyDataSetChanged();
                }
            }
        };
        listUpdateAll.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$2(function12, obj);
            }
        });
        SemesterViewModel semesterViewModel4 = this.viewModel;
        if (semesterViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel4 = null;
        }
        MutableLiveData<SemesterInfo> currentSemester = semesterViewModel4.getCurrentSemester();
        final Function1<SemesterInfo, Unit> function13 = new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.3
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
                    SemesterManageActivity semesterManageActivity = SemesterManageActivity.this;
                    String string = Resource.getString(R$string.semester_manage_title_tooltip, semesterInfo.getStartYear(), semesterInfo.getEndYear(), semesterInfo.getTerm());
                    TextView textView = semesterManageActivity.titleTv;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                        textView = null;
                    }
                    textView.setText(string);
                }
            }
        };
        currentSemester.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$3(function13, obj);
            }
        });
        SemesterViewModel semesterViewModel5 = this.viewModel;
        if (semesterViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel5 = null;
        }
        MutableLiveData<Boolean> closePage = semesterViewModel5.getClosePage();
        final Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.4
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
                    SemesterManageActivity.this.finish();
                }
            }
        };
        closePage.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$4(function14, obj);
            }
        });
        SemesterViewModel semesterViewModel6 = this.viewModel;
        if (semesterViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel6 = null;
        }
        MutableLiveData<String> rightButtonText = semesterViewModel6.getRightButtonText();
        final Function1<String, Unit> function15 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.5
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
                CampusTitleBar campusTitleBar = SemesterManageActivity.this.titleBar;
                CampusTitleBar campusTitleBar2 = null;
                if (campusTitleBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                    campusTitleBar = null;
                }
                campusTitleBar.setRightTitleColor(Resource.INSTANCE.getColor(R$color.color_FF2842));
                CampusTitleBar campusTitleBar3 = SemesterManageActivity.this.titleBar;
                if (campusTitleBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                } else {
                    campusTitleBar2 = campusTitleBar3;
                }
                Intrinsics.checkNotNull(str);
                campusTitleBar2.setRightTitle(str);
            }
        };
        rightButtonText.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$5(function15, obj);
            }
        });
        SemesterViewModel semesterViewModel7 = this.viewModel;
        if (semesterViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel7 = null;
        }
        MutableLiveData<Boolean> actionBtnVisible = semesterViewModel7.getActionBtnVisible();
        final Function1<Boolean, Unit> function16 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.6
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
                TextView textView = null;
                if (bool.booleanValue()) {
                    TextView textView2 = SemesterManageActivity.this.actionBtn;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
                    } else {
                        textView = textView2;
                    }
                    ViewExtensionsKt.visible(textView);
                    return;
                }
                TextView textView3 = SemesterManageActivity.this.actionBtn;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
                } else {
                    textView = textView3;
                }
                ViewExtensionsKt.gone(textView);
            }
        };
        actionBtnVisible.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$6(function16, obj);
            }
        });
        SemesterViewModel semesterViewModel8 = this.viewModel;
        if (semesterViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel8 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsEditMode = semesterViewModel8.isEditMode();
        final Function1<Boolean, Unit> function17 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.7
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
                SemesterGroupAdapter semesterGroupAdapter = SemesterManageActivity.this.adapter;
                if (semesterGroupAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    semesterGroupAdapter = null;
                }
                Intrinsics.checkNotNull(bool);
                semesterGroupAdapter.setEditMode(bool.booleanValue());
            }
        };
        mutableLiveDataIsEditMode.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$7(function17, obj);
            }
        });
        SemesterViewModel semesterViewModel9 = this.viewModel;
        if (semesterViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel9 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsLoading = semesterViewModel9.isLoading();
        final Function1<Boolean, Unit> function18 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.8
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
                    SemesterManageActivity.this.showLoading();
                } else {
                    SemesterManageActivity.this.hideLoading();
                }
            }
        };
        mutableLiveDataIsLoading.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$8(function18, obj);
            }
        });
        SemesterViewModel semesterViewModel10 = this.viewModel;
        if (semesterViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel10 = null;
        }
        MutableLiveData<String> toastMessage = semesterViewModel10.getToastMessage();
        final C221459 c221459 = new Function1<String, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.9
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
        toastMessage.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$9(c221459, obj);
            }
        });
        SemesterViewModel semesterViewModel11 = this.viewModel;
        if (semesterViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel11 = null;
        }
        MutableLiveData<Boolean> showCreateSemesterDialog = semesterViewModel11.getShowCreateSemesterDialog();
        final Function1<Boolean, Unit> function19 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.10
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
                    SemesterManageActivity.this.showCreateSemesterDialog();
                }
            }
        };
        showCreateSemesterDialog.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$10(function19, obj);
            }
        });
        SemesterViewModel semesterViewModel12 = this.viewModel;
        if (semesterViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            semesterViewModel12 = null;
        }
        MutableLiveData<SemesterInfo> showSetStartDateDialog = semesterViewModel12.getShowSetStartDateDialog();
        final Function1<SemesterInfo, Unit> function110 = new Function1<SemesterInfo, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.11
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
                    SemesterViewModel semesterViewModel13 = SemesterManageActivity.this.viewModel;
                    if (semesterViewModel13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        semesterViewModel13 = null;
                    }
                    semesterViewModel13.getShowSetStartDateDialog().setValue(null);
                }
            }
        };
        showSetStartDateDialog.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$11(function110, obj);
            }
        });
        SemesterViewModel semesterViewModel13 = this.viewModel;
        if (semesterViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            semesterViewModel2 = semesterViewModel13;
        }
        MutableLiveData<List<SemesterInfo>> updateSemesters = semesterViewModel2.getUpdateSemesters();
        final Function1<List<? extends SemesterInfo>, Unit> function111 = new Function1<List<? extends SemesterInfo>, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.observeViewModel.12
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends SemesterInfo> list) {
                invoke2((List<SemesterInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<SemesterInfo> list) {
                if (list != null) {
                    SemesterGroupAdapter semesterGroupAdapter = SemesterManageActivity.this.adapter;
                    if (semesterGroupAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        semesterGroupAdapter = null;
                    }
                    semesterGroupAdapter.updateDataRange(list);
                }
            }
        };
        updateSemesters.observe(this, new Observer() { // from class: com.tmall.campus.course.semester.SemesterManageActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SemesterManageActivity.observeViewModel$lambda$12(function111, obj);
            }
        });
    }

    public static final void observeViewModel$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterManageActivity$initializeData$1 */
    /* JADX INFO: compiled from: SemesterManageActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterManageActivity$initializeData$1", m86453f = "SemesterManageActivity.kt", m86454i = {}, m86455l = {160}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221331(Continuation<? super C221331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SemesterManageActivity.this.new C221331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterViewModel semesterViewModel = SemesterManageActivity.this.viewModel;
                if (semesterViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    semesterViewModel = null;
                }
                this.label = 1;
                if (semesterViewModel.initData(this) == coroutine_suspended) {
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

    private final void initializeData() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C221331(null), 3, null);
    }

    public final void showCreateSemesterDialog() {
        SemesterManageDialog semesterManageDialog = new SemesterManageDialog(this);
        semesterManageDialog.setOnChooseListener(new Function2<String, Integer, Unit>() { // from class: com.tmall.campus.course.semester.SemesterManageActivity.showCreateSemesterDialog.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String year, int i) {
                Intrinsics.checkNotNullParameter(year, "year");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) year, new String[]{"-"}, false, 0, 6, (Object) null);
                int i2 = Integer.parseInt((String) listSplit$default.get(0));
                int i3 = Integer.parseInt((String) listSplit$default.get(1));
                SemesterManageActivity semesterManageActivity = SemesterManageActivity.this;
                CoroutineExtensionsKt.launch$default((AppCompatActivity) semesterManageActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new AnonymousClass1(semesterManageActivity, i2, i3, i, null), 3, (Object) null);
            }

            /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterManageActivity$showCreateSemesterDialog$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: SemesterManageActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterManageActivity$showCreateSemesterDialog$1$1", m86453f = "SemesterManageActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ int $endYear;
                final /* synthetic */ int $startYear;
                final /* synthetic */ int $term;
                int label;
                final /* synthetic */ SemesterManageActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(SemesterManageActivity semesterManageActivity, int i, int i2, int i3, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = semesterManageActivity;
                    this.$startYear = i;
                    this.$endYear = i2;
                    this.$term = i3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$startYear, this.$endYear, this.$term, continuation);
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
                        SemesterViewModel semesterViewModel = this.this$0.viewModel;
                        if (semesterViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            semesterViewModel = null;
                        }
                        int i2 = this.$startYear;
                        int i3 = this.$endYear;
                        int i4 = this.$term;
                        this.label = 1;
                        if (semesterViewModel.createSemester(i2, i3, i4, this) == coroutine_suspended) {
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
        });
        semesterManageDialog.show();
    }
}
