package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.INavigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavigatorService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {INavigator.class})
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/NavigatorService;", "Lcom/tmall/campus/route/INavigator;", "()V", "openPage", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NavigatorService implements INavigator {
    @Override // com.tmall.campus.route.INavigator
    public void openPage(@Nullable Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Navigator.openPage$default(Navigator.INSTANCE, context, uri, null, 4, null);
    }
}
