package com.tmall.campus.profile.p1496ui.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.profile.R$color;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileFragmentStateView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ5\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/ProfileFragmentStateView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "resId", "", "content", "", "backgroundResId", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/Integer;)V", "(Landroid/content/Context;)V", "ivEmpty", "Landroid/widget/ImageView;", "tvTip", "Landroid/widget/TextView;", "initView", "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfileFragmentStateView extends ConstraintLayout {
    public ImageView ivEmpty;
    public TextView tvTip;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileFragmentStateView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileFragmentStateView(@NotNull Context context, int i, @Nullable String str, @Nullable Integer num) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, i, str, num);
    }

    public /* synthetic */ ProfileFragmentStateView(Context context, int i, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num);
    }

    private final void initView(Context context, int resId, String content, Integer backgroundResId) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_empty_profile_post, (ViewGroup) this, true);
        viewInflate.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R$id.iv_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivEmpty = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTip = (TextView) viewFindViewById2;
        ImageView imageView = this.ivEmpty;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmpty");
            imageView = null;
        }
        imageView.setImageResource(resId);
        if (content != null && !StringsKt__StringsJVMKt.isBlank(content)) {
            TextView textView2 = this.tvTip;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTip");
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
}
