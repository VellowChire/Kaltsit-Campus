package com.tmall.campus.p1499ui.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$style;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.GooseInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GooseDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/GooseDialog;", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "gooseInfo", "Lcom/tmall/campus/ui/bean/GooseInfo;", "(Landroid/app/Activity;Lcom/tmall/campus/ui/bean/GooseInfo;)V", "clLoopContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ivClose", "Landroid/widget/ImageView;", "tvGoose", "Landroid/widget/TextView;", "tvInfo", "bindData", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupClickListeners", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class GooseDialog extends Dialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ConstraintLayout clLoopContainer;

    @NotNull
    public final GooseInfo gooseInfo;
    public ImageView ivClose;
    public TextView tvGoose;
    public TextView tvInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooseDialog(@NotNull Activity activity, @NotNull GooseInfo gooseInfo) {
        super(activity, R$style.FullScreenDialogTheme);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(gooseInfo, "gooseInfo");
        this.gooseInfo = gooseInfo;
    }

    /* JADX INFO: compiled from: GooseDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/GooseDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/GooseDialog;", "activity", "Landroid/app/Activity;", "gooseInfo", "Lcom/tmall/campus/ui/bean/GooseInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final GooseDialog newInstance(@NotNull Activity activity, @NotNull GooseInfo gooseInfo) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(gooseInfo, "gooseInfo");
            return new GooseDialog(activity, gooseInfo);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R$layout.dialog_loop);
        initView();
        setupClickListeners();
        bindData();
    }

    public final void initView() {
        View viewFindViewById = findViewById(R$id.cl_loop_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clLoopContainer = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvInfo = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_goose);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvGoose = (TextView) viewFindViewById4;
        Logger.INSTANCE.customExposure(BlockEnum.PAGE_GOOSE_POP_UP.getBlock(), "", "", BeanUtils.INSTANCE.beanToMap(this.gooseInfo));
    }

    public final void setupClickListeners() {
        ImageView imageView = this.ivClose;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.GooseDialog.setupClickListeners.1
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
                GooseDialog.this.dismiss();
            }
        });
        TextView textView2 = this.tvGoose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGoose");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.GooseDialog.setupClickListeners.2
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
                GooseDialog.this.dismiss();
                Logger.viewClick$default(Logger.INSTANCE, BlockEnum.PAGE_GOOSE_POP_UP.getBlock(), BlockEnum.GOOSE_CLICK.getBlock(), null, 4, null);
                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                if (iNavigator != null) {
                    Context context = GooseDialog.this.getContext();
                    String buttonJumpUrl = GooseDialog.this.gooseInfo.getButtonJumpUrl();
                    if (buttonJumpUrl != null) {
                        Uri uri = Uri.parse(buttonJumpUrl);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                        if (uri == null) {
                            return;
                        }
                        iNavigator.openPage(context, uri);
                    }
                }
            }
        });
    }

    public final void bindData() {
        TextView textView = this.tvInfo;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInfo");
            textView = null;
        }
        String content = this.gooseInfo.getContent();
        if (content == null) {
            content = "";
        }
        TextViewExtensionsKt.setHighlight(textView, content, String.valueOf(this.gooseInfo.getCount()), "#FF8D08");
        TextView textView3 = this.tvGoose;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGoose");
        } else {
            textView2 = textView3;
        }
        textView2.setText(this.gooseInfo.getButtonText());
    }
}
