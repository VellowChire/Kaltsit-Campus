package com.tmall.campus.profile.p1496ui.profilepost;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$color;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostStateView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ5\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\tJ\u0016\u0010\u0013\u001a\u00020\u000f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/PostStateView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "resId", "", "content", "", "backgroundResId", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/Integer;)V", "(Landroid/content/Context;)V", "ivEmpty", "Landroid/widget/ImageView;", "onItemClickListener", "Lkotlin/Function0;", "", "tvEmpty", "Landroid/widget/TextView;", "initView", "setOnRichTextClickListener", "listener", "setRichText", "start", "end", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostStateView extends ConstraintLayout {
    public ImageView ivEmpty;

    @Nullable
    public Function0<Unit> onItemClickListener;
    public TextView tvEmpty;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostStateView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostStateView(@NotNull Context context, int i, @Nullable String str, @Nullable Integer num) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, i, str, num);
    }

    public final void initView(Context context, int resId, String content, Integer backgroundResId) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_data_empty, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivEmpty = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvEmpty = (TextView) viewFindViewById2;
        ImageView imageView = this.ivEmpty;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmpty");
            imageView = null;
        }
        imageView.setImageResource(resId);
        if (content != null && !StringsKt__StringsJVMKt.isBlank(content)) {
            TextView textView2 = this.tvEmpty;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEmpty");
            } else {
                textView = textView2;
            }
            textView.setText(content);
        }
        if (backgroundResId != null) {
            viewInflate.setBackgroundResource(backgroundResId.intValue());
        } else {
            viewInflate.setBackgroundResource(R$color.white);
        }
    }

    public final void setRichText(@NotNull String content, int start, int end) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.tmall.campus.profile.ui.profilepost.PostStateView$setRichText$clickableSpan$1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Function0 function0 = this.this$0.onItemClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(Resource.INSTANCE.getColor(R$color.ct_community_convention));
                }
            };
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            spannableStringBuilder.setSpan(clickableSpan, start, end, 33);
            TextView textView = this.tvEmpty;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEmpty");
                textView = null;
            }
            textView.setText(spannableStringBuilder);
            TextView textView3 = this.tvEmpty;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEmpty");
            } else {
                textView2 = textView3;
            }
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setOnRichTextClickListener(@Nullable Function0<Unit> listener) {
        this.onItemClickListener = listener;
    }
}
