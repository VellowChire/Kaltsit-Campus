package com.tmall.campus.p1499ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$styleable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusTitleBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bF\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bF\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010G\u001a\u00020\u001a¢\u0006\u0004\bF\u0010HJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0015J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000fJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001dJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010 J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b%\u0010\u001dJ\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b&\u0010\u001dJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010\u000fR\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010*R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00107\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00105R\u0016\u00109\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00105R\u0018\u0010:\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010BR\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010BR\u0016\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006I"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/CampusTitleBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "", "init", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initView", "(Landroid/content/Context;)V", "initTypedArray", "Landroid/view/View$OnClickListener;", "listener", "setOnLeftClickListener", "(Landroid/view/View$OnClickListener;)V", "setOnRightClickListener", "setOnCancelClickListener", "", "leftTitle", "setLeftTitle", "(Ljava/lang/String;)V", "title", C3793d.f5684o, "rightTitle", "setRightTitle", "", "color", "setRightTitleColor", "(I)V", "setOnTitleClickListener", "disableRightIcon", "()V", "disableBackBtn", "resId", "setRightIcon", "enableCloseBtn", "setTitleImage", "setRightSecondIcon", "setOnRightSecondClickListener", "Landroid/widget/LinearLayout;", "llLeft", "Landroid/widget/LinearLayout;", "clRight", "Landroidx/constraintlayout/widget/ConstraintLayout;", "llCancel", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "tvLeftTitle", "tvRightTitle", "Landroid/widget/ImageView;", "ivRight", "Landroid/widget/ImageView;", "ivClose", "ivBack", "ivTitle", "ivRightSecond", "onLeftClickListener", "Landroid/view/View$OnClickListener;", "onRightClickListener", "onCancelClickListener", "onTitleClickListener", "onRightSecondClickListener", "bgColor", "Ljava/lang/Integer;", "Ljava/lang/String;", "", "needRightIcon", "Z", "<init>", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCampusTitleBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusTitleBar.kt\ncom/tmall/campus/ui/widget/CampusTitleBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1#2:243\n*E\n"})
public final class CampusTitleBar extends ConstraintLayout {

    @Nullable
    public Integer bgColor;
    public ConstraintLayout clRight;
    public ImageView ivBack;
    public ImageView ivClose;
    public ImageView ivRight;
    public ImageView ivRightSecond;
    public ImageView ivTitle;
    public String leftTitle;
    public LinearLayout llCancel;
    public LinearLayout llLeft;
    public boolean needRightIcon;

    @Nullable
    public View.OnClickListener onCancelClickListener;

    @Nullable
    public View.OnClickListener onLeftClickListener;

    @Nullable
    public View.OnClickListener onRightClickListener;

    @Nullable
    public View.OnClickListener onRightSecondClickListener;

    @Nullable
    public View.OnClickListener onTitleClickListener;
    public String rightTitle;
    public String title;
    public TextView tvLeftTitle;
    public TextView tvRightTitle;
    public TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CampusTitleBar(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CampusTitleBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampusTitleBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, attributeSet);
    }

    private final void init(Context context, AttributeSet attrs) {
        initView(context);
        initTypedArray(context, attrs);
    }

    private final void initView(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_title_bar, this);
        View viewFindViewById = viewInflate.findViewById(R$id.ll_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llLeft = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.cl_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clRight = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.ll_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.llCancel = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_left_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvLeftTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.tv_right_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvRightTitle = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.iv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivRight = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.iv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivTitle = (ImageView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.iv_right_second);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.ivRightSecond = (ImageView) viewFindViewById11;
        LinearLayout linearLayout = this.llLeft;
        ImageView imageView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llLeft");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.1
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
                if (CampusTitleBar.this.onLeftClickListener == null) {
                    Context context2 = context;
                    if (context2 instanceof BaseActivity) {
                        ((BaseActivity) context2).onBackPressed();
                    }
                }
                View.OnClickListener onClickListener = CampusTitleBar.this.onLeftClickListener;
                if (onClickListener != null) {
                    LinearLayout linearLayout2 = CampusTitleBar.this.llLeft;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llLeft");
                        linearLayout2 = null;
                    }
                    onClickListener.onClick(linearLayout2);
                }
            }
        });
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.2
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
                Context context2 = context;
                if (context2 instanceof Activity) {
                    ((Activity) context2).finish();
                }
            }
        });
        ConstraintLayout constraintLayout = this.clRight;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRight");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.3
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
                View.OnClickListener onClickListener = CampusTitleBar.this.onRightClickListener;
                if (onClickListener != null) {
                    ConstraintLayout constraintLayout2 = CampusTitleBar.this.clRight;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clRight");
                        constraintLayout2 = null;
                    }
                    onClickListener.onClick(constraintLayout2);
                }
            }
        });
        LinearLayout linearLayout2 = this.llCancel;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCancel");
            linearLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.4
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
                View.OnClickListener onClickListener = CampusTitleBar.this.onCancelClickListener;
                if (onClickListener != null) {
                    LinearLayout linearLayout3 = CampusTitleBar.this.llCancel;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llCancel");
                        linearLayout3 = null;
                    }
                    onClickListener.onClick(linearLayout3);
                }
            }
        });
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.5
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
                View.OnClickListener onClickListener = CampusTitleBar.this.onTitleClickListener;
                if (onClickListener != null) {
                    TextView textView2 = CampusTitleBar.this.tvTitle;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                        textView2 = null;
                    }
                    onClickListener.onClick(textView2);
                }
            }
        });
        ImageView imageView3 = this.ivTitle;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.6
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
                View.OnClickListener onClickListener = CampusTitleBar.this.onTitleClickListener;
                if (onClickListener != null) {
                    ImageView imageView4 = CampusTitleBar.this.ivTitle;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
                        imageView4 = null;
                    }
                    onClickListener.onClick(imageView4);
                }
            }
        });
        ImageView imageView4 = this.ivRightSecond;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightSecond");
        } else {
            imageView = imageView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.CampusTitleBar.initView.7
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
                View.OnClickListener onClickListener = CampusTitleBar.this.onRightSecondClickListener;
                if (onClickListener != null) {
                    ImageView imageView5 = CampusTitleBar.this.ivRightSecond;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivRightSecond");
                        imageView5 = null;
                    }
                    onClickListener.onClick(imageView5);
                }
            }
        });
    }

    private final void initTypedArray(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.CampusTitleBar);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.CampusTitleBar_left_title);
            String str = "";
            if (string == null) {
                string = "";
            } else {
                Intrinsics.checkNotNull(string);
            }
            this.leftTitle = string;
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.CampusTitleBar_right_title);
            if (string2 == null) {
                string2 = "";
            } else {
                Intrinsics.checkNotNull(string2);
            }
            this.rightTitle = string2;
            String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.CampusTitleBar_title);
            if (string3 != null) {
                Intrinsics.checkNotNull(string3);
                str = string3;
            }
            this.title = str;
            this.bgColor = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.CampusTitleBar_bg_color, R$color.white));
            this.needRightIcon = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CampusTitleBar_need_right_icon, false);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CampusTitleBar_title_image, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CampusTitleBar_right_second_icon, 0);
            Integer num = this.bgColor;
            if (num != null) {
                setBackgroundColor(Resource.INSTANCE.getColor(num.intValue()));
            }
            String str2 = this.leftTitle;
            String str3 = null;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftTitle");
                str2 = null;
            }
            setLeftTitle(str2);
            String str4 = this.title;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                str4 = null;
            }
            setTitle(str4);
            String str5 = this.rightTitle;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightTitle");
            } else {
                str3 = str5;
            }
            setRightTitle(str3);
            if (resourceId != 0) {
                setTitleImage(resourceId);
            }
            if (resourceId2 != 0) {
                setRightSecondIcon(resourceId2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setOnLeftClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onLeftClickListener = listener;
    }

    public final void setOnRightClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRightClickListener = listener;
    }

    public final void setOnCancelClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinearLayout linearLayout = this.llCancel;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCancel");
            linearLayout = null;
        }
        ViewExtensionsKt.visible(linearLayout);
        this.onCancelClickListener = listener;
    }

    public final void setLeftTitle(@NotNull String leftTitle) {
        Intrinsics.checkNotNullParameter(leftTitle, "leftTitle");
        if (StringsKt__StringsJVMKt.isBlank(leftTitle)) {
            return;
        }
        TextView textView = this.tvLeftTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLeftTitle");
            textView = null;
        }
        ViewExtensionsKt.visible(textView);
        TextView textView3 = this.tvLeftTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLeftTitle");
        } else {
            textView2 = textView3;
        }
        textView2.setText(leftTitle);
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.tvTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setSingleLine(true);
        TextView textView4 = this.tvTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView4 = null;
        }
        textView4.setSelected(true);
        TextView textView5 = this.tvTitle;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView5 = null;
        }
        textView5.setFocusable(true);
        TextView textView6 = this.tvTitle;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView6 = null;
        }
        textView6.setFocusableInTouchMode(true);
        if (StringsKt__StringsJVMKt.isBlank(title)) {
            return;
        }
        TextView textView7 = this.tvTitle;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView7 = null;
        }
        ViewExtensionsKt.visible(textView7);
        TextView textView8 = this.tvTitle;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        } else {
            textView2 = textView8;
        }
        textView2.setText(title);
    }

    public final void setRightTitle(@NotNull String rightTitle) {
        Intrinsics.checkNotNullParameter(rightTitle, "rightTitle");
        ConstraintLayout constraintLayout = this.clRight;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRight");
            constraintLayout = null;
        }
        ViewExtensionsKt.visible(constraintLayout);
        if (this.needRightIcon) {
            ImageView imageView = this.ivRight;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
        } else {
            ImageView imageView2 = this.ivRight;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
                imageView2 = null;
            }
            ViewExtensionsKt.gone(imageView2);
        }
        if (StringsKt__StringsJVMKt.isBlank(rightTitle)) {
            return;
        }
        TextView textView2 = this.tvRightTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightTitle");
            textView2 = null;
        }
        ViewExtensionsKt.visible(textView2);
        TextView textView3 = this.tvRightTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightTitle");
        } else {
            textView = textView3;
        }
        textView.setText(rightTitle);
    }

    public final void setRightTitleColor(int color) {
        TextView textView = this.tvRightTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightTitle");
            textView = null;
        }
        textView.setTextColor(color);
    }

    public final void setOnTitleClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = this.title;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            str = null;
        }
        if (str.length() > 0) {
            this.onTitleClickListener = listener;
        }
    }

    public final void disableRightIcon() {
        ConstraintLayout constraintLayout = this.clRight;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRight");
            constraintLayout = null;
        }
        ViewExtensionsKt.gone(constraintLayout);
    }

    public final void disableBackBtn() {
        ImageView imageView = this.ivBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void setRightIcon(int resId) {
        ConstraintLayout constraintLayout = this.clRight;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRight");
            constraintLayout = null;
        }
        ViewExtensionsKt.visible(constraintLayout);
        ImageView imageView2 = this.ivRight;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        String str = this.rightTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTitle");
            str = null;
        }
        if (!StringsKt__StringsJVMKt.isBlank(str)) {
            TextView textView = this.tvRightTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRightTitle");
                textView = null;
            }
            ViewExtensionsKt.visible(textView);
        } else {
            TextView textView2 = this.tvRightTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRightTitle");
                textView2 = null;
            }
            ViewExtensionsKt.gone(textView2);
        }
        ImageView imageView3 = this.ivRight;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(resId);
    }

    public final void enableCloseBtn() {
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
    }

    public final void setTitleImage(int resId) {
        TextView textView = this.tvTitle;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        ImageView imageView2 = this.ivTitle;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        ImageView imageView3 = this.ivTitle;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(resId);
    }

    public final void setRightSecondIcon(int resId) {
        ConstraintLayout constraintLayout = this.clRight;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRight");
            constraintLayout = null;
        }
        ViewExtensionsKt.visible(constraintLayout);
        ImageView imageView2 = this.ivRightSecond;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightSecond");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        ImageView imageView3 = this.ivRightSecond;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightSecond");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(resId);
    }

    public final void setOnRightSecondClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRightSecondClickListener = listener;
    }
}
