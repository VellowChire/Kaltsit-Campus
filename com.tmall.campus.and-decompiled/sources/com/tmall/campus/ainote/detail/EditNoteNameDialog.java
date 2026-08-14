package com.tmall.campus.ainote.detail;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.AINoteViewModel;
import com.tmall.campus.ainote.GroupFilterDialog;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EditNoteNameDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J>\u0010\u0019\u001a\u00020\u000026\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\n0\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/EditNoteNameDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "courseName", "", "noteName", "onConfirm", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "viewModel", "Lcom/tmall/campus/ainote/AINoteViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/AINoteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setCourseName", "setNoteName", "setOnConfirmListener", "listener", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class EditNoteNameDialog extends BaseBottomDialog {

    @Nullable
    public Function2<? super String, ? super String, Unit> onConfirm;

    @NotNull
    public String noteName = "";

    @NotNull
    public String courseName = "";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AINoteViewModel>() { // from class: com.tmall.campus.ainote.detail.EditNoteNameDialog$viewModel$2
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

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AINoteViewModel getViewModel() {
        return (AINoteViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_edit_note_name;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        TextView textView = (TextView) view.findViewById(R$id.tv_confirm);
        final EditText editText = (EditText) view.findViewById(R$id.et_note_name);
        final EditText editText2 = (EditText) view.findViewById(R$id.et_course_name);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_link_course);
        editText.setText(this.noteName);
        editText.setSelection(this.noteName.length());
        editText2.setText(this.courseName);
        editText2.setSelection(this.courseName.length());
        Intrinsics.checkNotNull(imageView);
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.EditNoteNameDialog.initView.1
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
                EditNoteNameDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(textView);
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.EditNoteNameDialog.initView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                Function2 function2 = EditNoteNameDialog.this.onConfirm;
                if (function2 != null) {
                    function2.mo86887invoke(StringsKt__StringsKt.trim((CharSequence) editText.getText().toString()).toString(), StringsKt__StringsKt.trim((CharSequence) editText2.getText().toString()).toString());
                }
                EditNoteNameDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.EditNoteNameDialog.initView.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                GroupFilterDialog initialSelected = GroupFilterDialog.Companion.newInstance$default(GroupFilterDialog.INSTANCE, AtomString.ATOM_EXT_create, null, 2, null).setCourses(EditNoteNameDialog.this.getViewModel().getCourseData()).setInitialSelected(editText2.getText().toString());
                final EditText editText3 = editText2;
                GroupFilterDialog onConfirmListener = initialSelected.setOnConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.detail.EditNoteNameDialog.initView.3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String selectedName) {
                        Intrinsics.checkNotNullParameter(selectedName, "selectedName");
                        editText3.setText(selectedName);
                        editText3.setSelection(selectedName.length());
                    }
                });
                FragmentManager childFragmentManager = EditNoteNameDialog.this.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                onConfirmListener.show(childFragmentManager, (String) null);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C211964(textView2, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.EditNoteNameDialog$initView$4 */
    /* JADX INFO: compiled from: EditNoteNameDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.EditNoteNameDialog$initView$4", m86453f = "EditNoteNameDialog.kt", m86454i = {}, m86455l = {64}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211964 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $tvLinkCourse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211964(TextView textView, Continuation<? super C211964> continuation) {
            super(2, continuation);
            this.$tvLinkCourse = textView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EditNoteNameDialog.this.new C211964(this.$tvLinkCourse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211964) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = EditNoteNameDialog.this.getViewModel();
                this.label = 1;
                if (AINoteViewModel.loadCourseData$default(viewModel, AtomString.ATOM_EXT_create, null, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String string = EditNoteNameDialog.this.getResources().getString(R$string.course_others);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            List<String> courseData = EditNoteNameDialog.this.getViewModel().getCourseData();
            if (courseData.isEmpty() || (courseData.size() == 1 && Intrinsics.areEqual(courseData.get(0), string))) {
                TextView tvLinkCourse = this.$tvLinkCourse;
                Intrinsics.checkNotNullExpressionValue(tvLinkCourse, "$tvLinkCourse");
                ViewExtensionsKt.gone(tvLinkCourse);
            } else {
                TextView tvLinkCourse2 = this.$tvLinkCourse;
                Intrinsics.checkNotNullExpressionValue(tvLinkCourse2, "$tvLinkCourse");
                ViewExtensionsKt.visible(tvLinkCourse2);
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final EditNoteNameDialog setNoteName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.noteName = name;
        return this;
    }

    @NotNull
    public final EditNoteNameDialog setCourseName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.courseName = name;
        return this;
    }

    @NotNull
    public final EditNoteNameDialog setOnConfirmListener(@NotNull Function2<? super String, ? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfirm = listener;
        return this;
    }
}
