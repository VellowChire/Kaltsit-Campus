package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.flowlayout.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BubbleView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u001b\u0010\u0005\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0012R\u0014\u0010-\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/BubbleView;", "", "", "", "data", "setData", "(Ljava/util/List;)Lcom/tmall/campus/ui/widget/BubbleView;", "Landroid/view/View;", "anchorView", "", "xOffset", "yOffset", "", "show", "(Landroid/view/View;II)V", "Lkotlin/Function0;", "listener", "setOnBubbleDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "initListener", "()V", "list", "addLabels", "(Ljava/util/List;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/widget/PopupWindow;", "popupWindow", "Landroid/widget/PopupWindow;", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "flowLayout", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "", "list$delegate", "Lkotlin/Lazy;", "getList", "()Ljava/util/List;", "onBubbleViewDismissListener", "Lkotlin/jvm/functions/Function0;", "getOnBubbleViewDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnBubbleViewDismissListener", "margin300", "I", "<init>", "(Landroid/content/Context;)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class BubbleView {

    @NotNull
    public final Context context;

    @NotNull
    public FlowLayout flowLayout;

    /* JADX INFO: renamed from: list$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy list;
    public final int margin300;

    @Nullable
    public Function0<Unit> onBubbleViewDismissListener;

    @NotNull
    public final PopupWindow popupWindow;

    public BubbleView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.list = LazyKt__LazyJVMKt.lazy(new Function0<List<String>>() { // from class: com.tmall.campus.ui.widget.BubbleView$list$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<String> invoke() {
                return new ArrayList();
            }
        });
        int dimens = (int) Resource.getDimens(R$dimen.dp_300);
        this.margin300 = dimens;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_bubble, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        PopupWindow popupWindow = new PopupWindow(viewInflate, dimens, -2);
        this.popupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOverlapAnchor(true);
        View viewFindViewById = viewInflate.findViewById(R$id.flowlayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flowLayout = (FlowLayout) viewFindViewById;
        initListener();
    }

    public final List<String> getList() {
        return (List) this.list.getValue();
    }

    public final void initListener() {
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tmall.campus.ui.widget.BubbleView$$ExternalSyntheticLambda0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                BubbleView.initListener$lambda$0(this.f$0);
            }
        });
    }

    public static final void initListener$lambda$0(BubbleView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onBubbleViewDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @NotNull
    public final BubbleView setData(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getList().clear();
        getList().addAll(data);
        addLabels(getList());
        return this;
    }

    public final void show(@NotNull View anchorView, int xOffset, int yOffset) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        int height = anchorView.getHeight() + yOffset;
        this.popupWindow.getContentView().measure(View.MeasureSpec.makeMeasureSpec(this.margin300, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.popupWindow.showAsDropDown(anchorView, (-(this.popupWindow.getContentView().getMeasuredWidth() - anchorView.getWidth())) + xOffset, height);
    }

    public final void addLabels(List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.item_flow, (ViewGroup) this.flowLayout, false);
            ((TextView) viewInflate.findViewById(R$id.tv_label)).setText(list.get(i));
            this.flowLayout.addView(viewInflate);
        }
    }

    public final void setOnBubbleDismissListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBubbleViewDismissListener = listener;
    }
}
