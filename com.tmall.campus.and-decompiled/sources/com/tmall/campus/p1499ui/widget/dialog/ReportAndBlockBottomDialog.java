package com.tmall.campus.p1499ui.widget.dialog;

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

/* JADX INFO: compiled from: ReportAndBlockBottomDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u000fR*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u000fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ReportAndBlockBottomDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "", "getDialogLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Lkotlin/Function0;", "listener", "setOnReportListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnBlockListener", "", "content", "setSecondTextContent", "(Ljava/lang/String;)V", "onReportUserListener", "Lkotlin/jvm/functions/Function0;", "getOnReportUserListener", "()Lkotlin/jvm/functions/Function0;", "setOnReportUserListener", "onBlockUserListener", "getOnBlockUserListener", "setOnBlockUserListener", "tvSecondContent", "Ljava/lang/String;", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ReportAndBlockBottomDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Function0<Unit> onBlockUserListener;

    @Nullable
    public Function0<Unit> onReportUserListener;

    @Nullable
    public String tvSecondContent;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    @Nullable
    public final Function0<Unit> getOnReportUserListener() {
        return this.onReportUserListener;
    }

    @Nullable
    public final Function0<Unit> getOnBlockUserListener() {
        return this.onBlockUserListener;
    }

    /* JADX INFO: compiled from: ReportAndBlockBottomDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ReportAndBlockBottomDialog$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/ReportAndBlockBottomDialog;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ReportAndBlockBottomDialog newInstance() {
            return new ReportAndBlockBottomDialog();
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
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(R$id.cl_cancel);
        imageView.setImageResource(R$drawable.ic_warn);
        textView.setText(Resource.getString(R$string.dialog_report_title));
        Resource resource = Resource.INSTANCE;
        textView.setTextColor(resource.getColor(R$color.color_191919));
        Intrinsics.checkNotNull(constraintLayout);
        ViewExtensionsKt.visible(constraintLayout);
        imageView2.setImageResource(R$drawable.ic_block_user);
        textView2.setText(this.tvSecondContent);
        textView2.setTextColor(resource.getColor(R$color.color_191919));
        Intrinsics.checkNotNull(constraintLayout2);
        ViewExtensionsKt.visible(constraintLayout2);
        Intrinsics.checkNotNull(constraintLayout3);
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout3, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ReportAndBlockBottomDialog.initView.1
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
                ReportAndBlockBottomDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ReportAndBlockBottomDialog.initView.2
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
                Function0<Unit> onReportUserListener = ReportAndBlockBottomDialog.this.getOnReportUserListener();
                if (onReportUserListener != null) {
                    onReportUserListener.invoke();
                }
                ReportAndBlockBottomDialog.this.dismiss();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ReportAndBlockBottomDialog.initView.3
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
                Function0<Unit> onBlockUserListener = ReportAndBlockBottomDialog.this.getOnBlockUserListener();
                if (onBlockUserListener != null) {
                    onBlockUserListener.invoke();
                }
                ReportAndBlockBottomDialog.this.dismiss();
            }
        });
    }

    public final void setOnReportListener(@Nullable Function0<Unit> listener) {
        this.onReportUserListener = listener;
    }

    public final void setOnBlockListener(@Nullable Function0<Unit> listener) {
        this.onBlockUserListener = listener;
    }

    public final void setSecondTextContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.tvSecondContent = content;
    }
}
