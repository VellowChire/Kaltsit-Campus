package com.tmall.campus.assistant.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIMainView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/AIMainView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ivLogo", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "initView", "", "setupPAGAnimation", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIMainView extends FrameLayout {
    public FixedPAGView ivLogo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIMainView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIMainView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AIMainView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIMainView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.view_ai_main, this);
        initView();
    }

    public final void initView() {
        View viewFindViewById = findViewById(R$id.pag_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivLogo = (FixedPAGView) viewFindViewById;
        setupPAGAnimation();
    }

    public final void setupPAGAnimation() {
        FixedPAGView fixedPAGView = this.ivLogo;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLogo");
            fixedPAGView = null;
        }
        fixedPAGView.setPath("assets://pag/ai_logo_small.pag");
        FixedPAGView fixedPAGView3 = this.ivLogo;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLogo");
            fixedPAGView3 = null;
        }
        fixedPAGView3.setRepeatCount(-1);
        FixedPAGView fixedPAGView4 = this.ivLogo;
        if (fixedPAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLogo");
        } else {
            fixedPAGView2 = fixedPAGView4;
        }
        fixedPAGView2.play();
    }
}
