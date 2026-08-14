package com.tmall.campus.and.p1484dp;

import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.utils.ActivityStack;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: DeepLink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/and/dp/DeepLink;", "", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "", "setPendingSchemeUri", "(Landroid/net/Uri;)V", "", "isCoolLaunch", "()Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "handle", "(Landroid/content/Context;)Z", "(Landroid/content/Context;Landroid/net/Uri;)V", "pendingUri", "Landroid/net/Uri;", "getPendingUri", "()Landroid/net/Uri;", "setPendingUri", "<init>", "()V", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLink.kt\ncom/tmall/campus/and/dp/DeepLink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class DeepLink {

    @NotNull
    public static final DeepLink INSTANCE = new DeepLink();

    @Nullable
    public static Uri pendingUri;

    public final void setPendingSchemeUri(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        pendingUri = uri;
    }

    public final boolean isCoolLaunch() {
        return ActivityStack.INSTANCE.getActivityCount() == 1;
    }

    public final boolean handle(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = pendingUri;
        if (uri == null) {
            return false;
        }
        INSTANCE.handle(context, uri);
        pendingUri = null;
        return true;
    }

    public final void handle(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Navigator.openPage$default(Navigator.INSTANCE, context, uri, null, 4, null);
        if (Intrinsics.areEqual(uri.getQueryParameter("source_from"), "KEY_SHORTCUT")) {
            Logger.INSTANCE.viewClick(BlockEnum.PAGE_SHORTCUT.getBlock(), BlockEnum.SHORTCUT_CLICK.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(FileProvider.ATTR_PATH, uri.getPath())));
        }
        DeepLinkTracker.INSTANCE.info("openUri", String.valueOf(uri));
    }
}
