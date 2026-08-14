package com.tmall.campus.profile.p1496ui;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.p1496ui.IdentitySelectionDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IdentitySelectionDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u001a\u0010\u001c\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ\u0006\u0010\u001e\u001a\u00020\u000bJ\b\u0010\u001f\u001a\u00020\u000bH\u0016J\b\u0010 \u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/IdentitySelectionDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "clSeniorOption", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clStudentOption", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "onIdentitySelectedListener", "Lkotlin/Function1;", "Lcom/tmall/campus/profile/ui/IdentitySelectionDialogFragment$IdentityType;", "", "selectedIdentity", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "tvSenior", "tvStudent", "canCancelableOutside", "", "getDialogBackground", "Landroid/graphics/drawable/Drawable;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "selectIdentity", "identity", "setOnIdentitySelectedListener", "listener", "show", "startWork", "updateSelectionUI", "Companion", "IdentityType", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nIdentitySelectionDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentitySelectionDialogFragment.kt\ncom/tmall/campus/profile/ui/IdentitySelectionDialogFragment\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n441#2:121\n441#2:122\n441#2:123\n441#2:124\n1#3:125\n*S KotlinDebug\n*F\n+ 1 IdentitySelectionDialogFragment.kt\ncom/tmall/campus/profile/ui/IdentitySelectionDialogFragment\n*L\n95#1:121\n96#1:122\n102#1:123\n103#1:124\n*E\n"})
public final class IdentitySelectionDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ConstraintLayout clSeniorOption;
    public ConstraintLayout clStudentOption;

    @Nullable
    public FragmentManager mFragmentManager;

    @Nullable
    public Function1<? super IdentityType, Unit> onIdentitySelectedListener;

    @NotNull
    public IdentityType selectedIdentity = IdentityType.STUDENT;
    public TextView tvCancel;
    public TextView tvConfirm;
    public TextView tvSenior;
    public TextView tvStudent;

    /* JADX INFO: compiled from: IdentitySelectionDialogFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdentityType.values().length];
            try {
                iArr[IdentityType.SENIOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentityType.STUDENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IdentitySelectionDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/IdentitySelectionDialogFragment$IdentityType;", "", "(Ljava/lang/String;I)V", "SENIOR", "STUDENT", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class IdentityType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IdentityType[] $VALUES;
        public static final IdentityType SENIOR = new IdentityType("SENIOR", 0);
        public static final IdentityType STUDENT = new IdentityType("STUDENT", 1);

        private static final /* synthetic */ IdentityType[] $values() {
            return new IdentityType[]{SENIOR, STUDENT};
        }

        @NotNull
        public static EnumEntries<IdentityType> getEntries() {
            return $ENTRIES;
        }

        public static IdentityType valueOf(String str) {
            return (IdentityType) Enum.valueOf(IdentityType.class, str);
        }

        public static IdentityType[] values() {
            return (IdentityType[]) $VALUES.clone();
        }

        private IdentityType(String str, int i) {
        }

        static {
            IdentityType[] identityTypeArr$values = $values();
            $VALUES = identityTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(identityTypeArr$values);
        }
    }

    /* JADX INFO: compiled from: IdentitySelectionDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/IdentitySelectionDialogFragment$Companion;", "", "()V", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/profile/ui/IdentitySelectionDialogFragment;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final IdentitySelectionDialogFragment create(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            IdentitySelectionDialogFragment identitySelectionDialogFragment = new IdentitySelectionDialogFragment();
            identitySelectionDialogFragment.mFragmentManager = fragmentManager;
            return identitySelectionDialogFragment;
        }
    }

    public final void setOnIdentitySelectedListener(@NotNull Function1<? super IdentityType, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onIdentitySelectedListener = listener;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_identity_selection;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.cl_senior_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clSeniorOption = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.cl_student_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clStudentOption = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.tv_senior);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSenior = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.tv_student);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvStudent = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById6;
        ConstraintLayout constraintLayout = this.clSeniorOption;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSeniorOption");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.IdentitySelectionDialogFragment$initView$1$1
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
                this.this$0.selectIdentity(IdentitySelectionDialogFragment.IdentityType.SENIOR);
            }
        });
        ConstraintLayout constraintLayout2 = this.clStudentOption;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clStudentOption");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.IdentitySelectionDialogFragment$initView$1$2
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
                this.this$0.selectIdentity(IdentitySelectionDialogFragment.IdentityType.STUDENT);
            }
        });
        TextView textView2 = this.tvCancel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.IdentitySelectionDialogFragment$initView$1$3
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
                this.this$0.dismiss();
            }
        });
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.IdentitySelectionDialogFragment$initView$1$4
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
                Function1 function1 = this.this$0.onIdentitySelectedListener;
                if (function1 != null) {
                    function1.invoke(this.this$0.selectedIdentity);
                }
                this.this$0.dismiss();
            }
        });
        updateSelectionUI();
    }

    public final void selectIdentity(IdentityType identity) {
        this.selectedIdentity = identity;
        updateSelectionUI();
    }

    public final void updateSelectionUI() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.selectedIdentity.ordinal()];
        TextView textView = null;
        if (i == 1) {
            TextView textView2 = this.tvSenior;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSenior");
                textView2 = null;
            }
            textView2.setBackgroundResource(R$drawable.bg_auth_sel);
            TextView textView3 = this.tvStudent;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStudent");
                textView3 = null;
            }
            textView3.setBackgroundResource(R$drawable.bg_f4f4f4_corner_4);
            TextView textView4 = this.tvSenior;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSenior");
                textView4 = null;
            }
            textView4.setTextColor(Color.parseColor("#FF2842"));
            TextView textView5 = this.tvStudent;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStudent");
            } else {
                textView = textView5;
            }
            textView.setTextColor(Color.parseColor("#191919"));
            return;
        }
        if (i != 2) {
            return;
        }
        TextView textView6 = this.tvSenior;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSenior");
            textView6 = null;
        }
        textView6.setBackgroundResource(R$drawable.bg_f4f4f4_corner_4);
        TextView textView7 = this.tvStudent;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStudent");
            textView7 = null;
        }
        textView7.setBackgroundResource(R$drawable.bg_auth_sel);
        TextView textView8 = this.tvSenior;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSenior");
            textView8 = null;
        }
        textView8.setTextColor(Color.parseColor("#191919"));
        TextView textView9 = this.tvStudent;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStudent");
        } else {
            textView = textView9;
        }
        textView.setTextColor(Color.parseColor("#FF2842"));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.translate_black_70));
    }

    public final void show() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            show(fragmentManager, (String) null);
        }
    }
}
