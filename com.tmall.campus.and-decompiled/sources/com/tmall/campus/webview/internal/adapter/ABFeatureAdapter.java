package com.tmall.campus.webview.internal.adapter;

import android.content.Context;
import android.taobao.windvane.export.adapter.IABFeatureAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ABFeatureAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/webview/internal/adapter/ABFeatureAdapter;", "Landroid/taobao/windvane/export/adapter/IABFeatureAdapter;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "s", "", "isBizOpen", "(Landroid/content/Context;Ljava/lang/String;)Z", "<init>", "()V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ABFeatureAdapter implements IABFeatureAdapter {
    @Override // android.taobao.windvane.export.adapter.IABFeatureAdapter
    public boolean isBizOpen(@NotNull Context context, @NotNull String s) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        return false;
    }
}
