package com.tmall.campus.p1481ad.ubixad.feedad.p1483ui;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdDataCacheView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/feedad/ui/AdDataCacheView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "", "", "onAdCloseListener", "Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;)V", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AdDataCacheView extends ConstraintLayout {

    @Nullable
    public Function1<? super Boolean, Unit> onAdCloseListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDataCacheView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
