package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareAndReportBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0016\u0010\u0011\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0016\u0010\u0012\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0016\u0010\u0013\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ShareAndReportBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "onReportPostListener", "Lkotlin/Function0;", "", "onSaveListener", "onSendTaFlowerListener", "onSharePostListener", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "setOnReportListener", "listener", "setOnSaveListener", "setOnSendFlowerListener", "setOnShareListener", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareAndReportBottomDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Function0<Unit> onReportPostListener;

    @Nullable
    public Function0<Unit> onSaveListener;

    @Nullable
    public Function0<Unit> onSendTaFlowerListener;

    @Nullable
    public Function0<Unit> onSharePostListener;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    /* JADX INFO: compiled from: ShareAndReportBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ShareAndReportBottomDialog$Companion;", "", "()V", "KEY_SHOW_SAVE", "", "KEY_SHOW_SEND_FLOWER", "KEY_SHOW_SHARE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/ShareAndReportBottomDialog;", "isShowShare", "", "isShowSendFlower", "isShowSave", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ ShareAndReportBottomDialog newInstance$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.newInstance(z, z2, z3);
        }

        @NotNull
        public final ShareAndReportBottomDialog newInstance(boolean isShowShare, boolean isShowSendFlower, boolean isShowSave) {
            ShareAndReportBottomDialog shareAndReportBottomDialog = new ShareAndReportBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("showShare", isShowShare);
            bundle.putBoolean("sendFlower", isShowSendFlower);
            bundle.putBoolean("save", isShowSave);
            shareAndReportBottomDialog.setArguments(bundle);
            return shareAndReportBottomDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_common_bottom;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R$id.cl_first_item);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_first_item);
        TextView textView = (TextView) view.findViewById(R$id.tv_first_item);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(R$id.cl_second_item);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_second_item);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_second_item);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(R$id.cl_third_item);
        ImageView imageView3 = (ImageView) view.findViewById(R$id.iv_third_item);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_third_item);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(R$id.cl_cancel);
        ConstraintLayout constraintLayout5 = (ConstraintLayout) view.findViewById(R$id.cl_save_item);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("showShare")) {
            imageView.setImageResource(R$drawable.ic_share_black);
            textView.setText(Resource.getString(R$string.dialog_share_title));
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
            Intrinsics.checkNotNull(constraintLayout);
            ViewExtensionsKt.visible(constraintLayout);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("sendFlower")) {
            imageView3.setImageResource(R$drawable.ic_flower_tag);
            textView3.setText(Resource.getString(R$string.send_ta_flower_bottom));
            textView3.setTextColor(Resource.INSTANCE.getColor(R$color.ct_official_tag));
            Intrinsics.checkNotNull(constraintLayout3);
            ViewExtensionsKt.visible(constraintLayout3);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.getBoolean("save")) {
            Intrinsics.checkNotNull(constraintLayout5);
            ViewExtensionsKt.visible(constraintLayout5);
        }
        imageView2.setImageResource(R$drawable.ic_warn);
        textView2.setText(Resource.getString(R$string.dialog_report_title));
        textView2.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
        Intrinsics.checkNotNull(constraintLayout2);
        ViewExtensionsKt.visible(constraintLayout2);
        Intrinsics.checkNotNull(constraintLayout4);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ShareAndReportBottomDialog.initView.1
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
                ShareAndReportBottomDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(constraintLayout);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ShareAndReportBottomDialog.initView.2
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
                Function0 function0 = ShareAndReportBottomDialog.this.onSharePostListener;
                if (function0 != null) {
                    function0.invoke();
                }
                ShareAndReportBottomDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ShareAndReportBottomDialog.initView.3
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
                Function0 function0 = ShareAndReportBottomDialog.this.onReportPostListener;
                if (function0 != null) {
                    function0.invoke();
                }
                ShareAndReportBottomDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(constraintLayout3);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ShareAndReportBottomDialog.initView.4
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
                Function0 function0 = ShareAndReportBottomDialog.this.onSendTaFlowerListener;
                if (function0 != null) {
                    function0.invoke();
                }
                ShareAndReportBottomDialog.this.dismiss();
            }
        });
        Intrinsics.checkNotNull(constraintLayout5);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout5, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ShareAndReportBottomDialog.initView.5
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
                Function0 function0 = ShareAndReportBottomDialog.this.onSaveListener;
                if (function0 != null) {
                    function0.invoke();
                }
                ShareAndReportBottomDialog.this.dismiss();
            }
        });
    }

    public final void setOnShareListener(@Nullable Function0<Unit> listener) {
        this.onSharePostListener = listener;
    }

    public final void setOnReportListener(@Nullable Function0<Unit> listener) {
        this.onReportPostListener = listener;
    }

    public final void setOnSendFlowerListener(@Nullable Function0<Unit> listener) {
        this.onSendTaFlowerListener = listener;
    }

    public final void setOnSaveListener(@Nullable Function0<Unit> listener) {
        this.onSaveListener = listener;
    }
}
