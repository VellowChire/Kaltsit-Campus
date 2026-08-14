package com.tmall.campus.ainote;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.FragmentExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GroupFilterDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020\u0010H\u0002J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0010H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002J\u0014\u0010&\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0010\u0010'\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J)\u0010(\u001a\u00020\u00002!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R+\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/ainote/GroupFilterDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "adapter", "Lcom/tmall/campus/ainote/GroupFilterAdapter;", "courses", "", "", "homepageHavanaId", "initialSelectedName", "ivClose", "Landroid/widget/ImageView;", "onConfirm", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "preloadedCourses", "rvTags", "Landroidx/recyclerview/widget/RecyclerView;", "scene", "tvConfirm", "Landroid/widget/TextView;", "viewModel", "Lcom/tmall/campus/ainote/AINoteViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/AINoteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "view", "Landroid/view/View;", "loadCourses", "registerListeners", "setCourses", "setInitialSelected", "setOnConfirmListener", "listener", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGroupFilterDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupFilterDialog.kt\ncom/tmall/campus/ainote/GroupFilterDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class GroupFilterDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String homepageHavanaId;

    @Nullable
    public String initialSelectedName;
    public ImageView ivClose;

    @Nullable
    public Function1<? super String, Unit> onConfirm;

    @Nullable
    public List<String> preloadedCourses;
    public RecyclerView rvTags;
    public TextView tvConfirm;

    @NotNull
    public final GroupFilterAdapter adapter = new GroupFilterAdapter();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AINoteViewModel>() { // from class: com.tmall.campus.ainote.GroupFilterDialog$viewModel$2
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
    public String scene = AtomString.ATOM_EXT_create;

    @NotNull
    public List<String> courses = CollectionsKt__CollectionsKt.emptyList();

    /* JADX INFO: Access modifiers changed from: private */
    public final AINoteViewModel getViewModel() {
        return (AINoteViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: GroupFilterDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ainote/GroupFilterDialog$Companion;", "", "()V", "KEY_HAVANA_ID", "", "KEY_SCENE", "SPAN_COUNT", "", "newInstance", "Lcom/tmall/campus/ainote/GroupFilterDialog;", "scene", "homepageHavanaId", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nGroupFilterDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupFilterDialog.kt\ncom/tmall/campus/ainote/GroupFilterDialog$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ GroupFilterDialog newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, str2);
        }

        @NotNull
        public final GroupFilterDialog newInstance(@NotNull String scene, @Nullable String homepageHavanaId) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            GroupFilterDialog groupFilterDialog = new GroupFilterDialog();
            Bundle bundle = new Bundle();
            bundle.putString("scene", scene);
            if (homepageHavanaId != null) {
                bundle.putString("havanaId", homepageHavanaId);
            }
            groupFilterDialog.setArguments(bundle);
            return groupFilterDialog;
        }
    }

    @NotNull
    public final GroupFilterDialog setInitialSelected(@Nullable String name) {
        this.initialSelectedName = name;
        return this;
    }

    @NotNull
    public final GroupFilterDialog setCourses(@NotNull List<String> courses) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        this.preloadedCourses = courses;
        return this;
    }

    @NotNull
    public final GroupFilterDialog setOnConfirmListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfirm = listener;
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_group_filter;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("scene") : null;
        if (string == null) {
            string = "";
        }
        this.scene = string;
        Bundle arguments2 = getArguments();
        this.homepageHavanaId = arguments2 != null ? arguments2.getString("havanaId") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.rv_tags);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.rvTags = (RecyclerView) viewFindViewById3;
        initRecyclerView();
        registerListeners();
        loadCourses();
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.rvTags;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTags");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        final int dimens = (int) Resource.getDimens(R$dimen.dp_12);
        RecyclerView recyclerView3 = this.rvTags;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTags");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.ainote.GroupFilterDialog.initRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == -1) {
                    return;
                }
                int i = childAdapterPosition % 2;
                int i2 = dimens;
                outRect.left = (i * i2) / 2;
                outRect.right = i2 - (((i + 1) * i2) / 2);
                if (childAdapterPosition >= 2) {
                    outRect.top = i2;
                }
            }
        });
        RecyclerView recyclerView4 = this.rvTags;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTags");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.setAdapter(this.adapter);
    }

    private final void registerListeners() {
        ImageView imageView = this.ivClose;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.GroupFilterDialog.registerListeners.1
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
                GroupFilterDialog.this.dismiss();
            }
        });
        TextView textView2 = this.tvConfirm;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.GroupFilterDialog.registerListeners.2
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
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(GroupFilterDialog.this.courses, GroupFilterDialog.this.adapter.getSelectedIndex());
                if (str == null) {
                    str = "";
                }
                Function1 function1 = GroupFilterDialog.this.onConfirm;
                if (function1 != null) {
                    function1.invoke(str);
                }
                GroupFilterDialog.this.dismiss();
            }
        });
    }

    public final void loadCourses() {
        String string = getString(com.tmall.campus.p1499ui.R$string.all_group);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        boolean zAreEqual = Intrinsics.areEqual(this.scene, AtomString.ATOM_EXT_filter);
        List<String> list = this.preloadedCourses;
        int iIntValue = 0;
        if (list != null) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (zAreEqual) {
                listCreateListBuilder.add(string);
            }
            listCreateListBuilder.addAll(list);
            List<String> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
            this.courses = listBuild;
            this.adapter.submitList(listBuild);
            String str = this.initialSelectedName;
            if (str != null) {
                Integer numValueOf = Integer.valueOf(this.courses.indexOf(str));
                Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
            this.adapter.setSelectedIndex(iIntValue);
            return;
        }
        this.adapter.submitList(this.courses);
        this.adapter.setSelectedIndex(0);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new C211592(zAreEqual, string, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.GroupFilterDialog$loadCourses$2 */
    /* JADX INFO: compiled from: GroupFilterDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.GroupFilterDialog$loadCourses$2", m86453f = "GroupFilterDialog.kt", m86454i = {}, m86455l = {ScanResult.TX_POWER_NOT_PRESENT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nGroupFilterDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupFilterDialog.kt\ncom/tmall/campus/ainote/GroupFilterDialog$loadCourses$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class C211592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $allCoursesText;
        final /* synthetic */ boolean $showAllCourse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211592(boolean z, String str, Continuation<? super C211592> continuation) {
            super(2, continuation);
            this.$showAllCourse = z;
            this.$allCoursesText = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GroupFilterDialog.this.new C211592(this.$showAllCourse, this.$allCoursesText, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            int iIntValue;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = GroupFilterDialog.this.getViewModel();
                String str = GroupFilterDialog.this.scene;
                String str2 = GroupFilterDialog.this.homepageHavanaId;
                this.label = 1;
                if (viewModel.loadCourseData(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!FragmentExtensionsKt.isAlive(GroupFilterDialog.this)) {
                return Unit.INSTANCE;
            }
            List<String> courseData = GroupFilterDialog.this.getViewModel().getCourseData();
            GroupFilterDialog groupFilterDialog = GroupFilterDialog.this;
            boolean z = this.$showAllCourse;
            String str3 = this.$allCoursesText;
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (z) {
                listCreateListBuilder.add(str3);
            }
            listCreateListBuilder.addAll(courseData);
            groupFilterDialog.courses = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
            GroupFilterDialog.this.adapter.submitList(GroupFilterDialog.this.courses);
            String str4 = GroupFilterDialog.this.initialSelectedName;
            if (str4 != null) {
                Integer numBoxInt = Boxing.boxInt(GroupFilterDialog.this.courses.indexOf(str4));
                if (numBoxInt.intValue() < 0) {
                    numBoxInt = null;
                }
                iIntValue = numBoxInt != null ? numBoxInt.intValue() : 0;
            }
            GroupFilterDialog.this.adapter.setSelectedIndex(iIntValue);
            return Unit.INSTANCE;
        }
    }
}
