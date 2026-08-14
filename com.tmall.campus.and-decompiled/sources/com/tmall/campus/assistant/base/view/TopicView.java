package com.tmall.campus.assistant.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010#\u001a\u00020\u0018H\u0002J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0018H\u0002J\b\u0010(\u001a\u00020\u0018H\u0002J\b\u0010)\u001a\u00020\u0018H\u0002R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/TopicView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "groupView", "Lcom/tmall/campus/assistant/base/view/TopicListView;", "getGroupView", "()Lcom/tmall/campus/assistant/base/view/TopicListView;", "setGroupView", "(Lcom/tmall/campus/assistant/base/view/TopicListView;)V", "ivClose", "Landroid/widget/ImageView;", "ivLogo", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "llFooter", "llHeader", "Landroid/widget/FrameLayout;", "onCloseClickListener", "Lkotlin/Function0;", "", "getOnCloseClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnCloseClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onFullScreenClickListener", "getOnFullScreenClickListener", "setOnFullScreenClickListener", "tvFullScreen", "Landroid/widget/TextView;", "tvTitle", "initView", C3793d.f5684o, "title", "", "setupClickListeners", "setupPAGAnimation", "setupTouchInterception", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TopicView extends LinearLayout {
    public TopicListView groupView;
    public ImageView ivClose;
    public FixedPAGView ivLogo;
    public LinearLayout llFooter;
    public FrameLayout llHeader;

    @Nullable
    public Function0<Unit> onCloseClickListener;

    @Nullable
    public Function0<Unit> onFullScreenClickListener;
    public TextView tvFullScreen;
    public TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupTouchInterception$lambda$2(View view) {
    }

    public /* synthetic */ TopicView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
        setupClickListeners();
        setupTouchInterception();
    }

    @NotNull
    public final TopicListView getGroupView() {
        TopicListView topicListView = this.groupView;
        if (topicListView != null) {
            return topicListView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("groupView");
        return null;
    }

    public final void setGroupView(@NotNull TopicListView topicListView) {
        Intrinsics.checkNotNullParameter(topicListView, "<set-?>");
        this.groupView = topicListView;
    }

    @Nullable
    public final Function0<Unit> getOnCloseClickListener() {
        return this.onCloseClickListener;
    }

    public final void setOnCloseClickListener(@Nullable Function0<Unit> function0) {
        this.onCloseClickListener = function0;
    }

    @Nullable
    public final Function0<Unit> getOnFullScreenClickListener() {
        return this.onFullScreenClickListener;
    }

    public final void setOnFullScreenClickListener(@Nullable Function0<Unit> function0) {
        this.onFullScreenClickListener = function0;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R$layout.view_preset_topic, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.ll_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llHeader = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivLogo = (FixedPAGView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.ll_footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.llFooter = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_full_screen);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvFullScreen = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.ll_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setGroupView((TopicListView) viewFindViewById7);
        getGroupView().setBackgroundResource(R$drawable.bg_white_8);
        setupPAGAnimation();
    }

    public final void setupClickListeners() {
        ImageView imageView = this.ivClose;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.TopicView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopicView.setupClickListeners$lambda$0(this.f$0, view);
            }
        });
        TextView textView2 = this.tvFullScreen;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFullScreen");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.TopicView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopicView.setupClickListeners$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void setupClickListeners$lambda$0(TopicView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onCloseClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void setupClickListeners$lambda$1(TopicView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onFullScreenClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        textView.setText(title);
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

    public final void setupTouchInterception() {
        setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.TopicView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopicView.setupTouchInterception$lambda$2(view);
            }
        });
        if (getBackground() == null) {
            setBackgroundColor(0);
        }
        setClickable(true);
        setFocusable(true);
    }
}
