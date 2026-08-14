package com.tmall.campus.home.main.p1492ui;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.DialogChain;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerGuideDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/FlowerGuideDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "flCancel", "Landroid/widget/FrameLayout;", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "tvClose", "Landroid/widget/TextView;", "getDialogBackground", "Landroid/graphics/drawable/Drawable;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "intercept", "chain", "Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "stopFeatureGuide", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFlowerGuideDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowerGuideDialogFragment.kt\ncom/tmall/campus/home/main/ui/FlowerGuideDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class FlowerGuideDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public FrameLayout flCancel;

    @Nullable
    public FragmentManager mFragmentManager;
    public TextView tvClose;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
    }

    /* JADX INFO: compiled from: FlowerGuideDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/FlowerGuideDialogFragment$Companion;", "", "()V", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/home/main/ui/FlowerGuideDialogFragment;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FlowerGuideDialogFragment create(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            FlowerGuideDialogFragment flowerGuideDialogFragment = new FlowerGuideDialogFragment();
            flowerGuideDialogFragment.mFragmentManager = fragmentManager;
            return flowerGuideDialogFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_flower_guide;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.fl_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flCancel = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_close_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvClose = (TextView) viewFindViewById2;
        FrameLayout frameLayout = this.flCancel;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCancel");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.FlowerGuideDialogFragment$initView$1$1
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
                this.this$0.stopFeatureGuide();
            }
        });
        TextView textView2 = this.tvClose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.home.main.ui.FlowerGuideDialogFragment$initView$1$2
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
                this.this$0.stopFeatureGuide();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopFeatureGuide() {
        dismiss();
        KVPreferences.INSTANCE.put("guided", Boolean.TRUE);
        DialogChain mChain = getMChain();
        if (mChain != null) {
            mChain.process();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, com.tmall.campus.p1499ui.widget.dialog.IDialogInterceptor
    public void intercept(@NotNull DialogChain chain) {
        FragmentManager fragmentManager;
        Intrinsics.checkNotNullParameter(chain, "chain");
        super.intercept(chain);
        if (isAdded() || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        show(fragmentManager, (String) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.cb_feature_guide_dialog));
    }
}
