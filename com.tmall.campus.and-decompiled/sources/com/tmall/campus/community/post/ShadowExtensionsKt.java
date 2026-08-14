package com.tmall.campus.community.post;

import android.widget.TextView;
import com.tmall.campus.community.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShadowExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m86443d2 = {"setShadow", "", "Landroid/widget/TextView;", "biz_community_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShadowExtensionsKt {
    public static final void setShadow(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setShadowLayer(Resource.getDimens(R$dimen.dp_1), 0.0f, 2.0f, Resource.INSTANCE.getColor(R$color.topic_shadow));
    }
}
