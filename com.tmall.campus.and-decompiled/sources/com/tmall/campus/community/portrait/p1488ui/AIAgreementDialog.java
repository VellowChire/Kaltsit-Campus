package com.tmall.campus.community.portrait.p1488ui;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.RouterExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIAgreementDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIAgreementDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "onActionListener", "Lkotlin/Function1;", "", "", "getOnActionListener", "()Lkotlin/jvm/functions/Function1;", "setOnActionListener", "(Lkotlin/jvm/functions/Function1;)V", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "tvContent", "tvTitle", "getDialogLayoutId", "", "initView", "registerListeners", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIAgreementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAgreementDialog.kt\ncom/tmall/campus/community/portrait/ui/AIAgreementDialog\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,67:1\n151#2,6:68\n*S KotlinDebug\n*F\n+ 1 AIAgreementDialog.kt\ncom/tmall/campus/community/portrait/ui/AIAgreementDialog\n*L\n35#1:68,6\n*E\n"})
public final class AIAgreementDialog extends BaseDialogFragment {

    @Nullable
    public Function1<? super Boolean, Unit> onActionListener;
    public TextView tvCancel;
    public TextView tvConfirm;
    public TextView tvContent;
    public TextView tvTitle;

    @Nullable
    public final Function1<Boolean, Unit> getOnActionListener() {
        return this.onActionListener;
    }

    public final void setOnActionListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onActionListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        final View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvContent = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById4;
        String string = Resource.getString(R$string.agreement_content);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int length = spannableStringBuilder.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (spannableStringBuilder.charAt(i) == 12298) {
                break;
            } else {
                i++;
            }
        }
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.community.portrait.ui.AIAgreementDialog$initView$1$1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                RouterExtensionsKt.openWebViewUrl(this.this$0, "https://terms.alicdn.com/legal-agreement/terms/c_end_product_protocol/20241212180629970/20241212180629970.html");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(rootView.getResources().getColor(R$color.cb_portrait_btn_start, null));
                ds.setUnderlineText(false);
            }
        }, i, string.length(), 33);
        TextView textView = this.tvContent;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
        TextView textView3 = this.tvContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        } else {
            textView2 = textView3;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        registerListeners();
    }

    private final void registerListeners() {
        TextView textView = this.tvConfirm;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIAgreementDialog.registerListeners.1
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
                Function1<Boolean, Unit> onActionListener = AIAgreementDialog.this.getOnActionListener();
                if (onActionListener != null) {
                    onActionListener.invoke(Boolean.TRUE);
                }
                AIAgreementDialog.this.dismiss();
            }
        });
        TextView textView3 = this.tvCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIAgreementDialog.registerListeners.2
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
                Function1<Boolean, Unit> onActionListener = AIAgreementDialog.this.getOnActionListener();
                if (onActionListener != null) {
                    onActionListener.invoke(Boolean.FALSE);
                }
                AIAgreementDialog.this.dismiss();
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_ai_agreement;
    }
}
