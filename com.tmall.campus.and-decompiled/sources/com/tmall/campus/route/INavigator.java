package com.tmall.campus.route;

import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: INavigator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/route/INavigator;", "", "openPage", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface INavigator {
    void openPage(@Nullable Context context, @NotNull Uri uri);
}
