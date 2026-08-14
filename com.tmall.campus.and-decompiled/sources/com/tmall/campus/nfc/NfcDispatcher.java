package com.tmall.campus.nfc;

import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.ActivityStack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\n\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/nfc/NfcDispatcher;", "", "", ContentProviderManager.PROVIDER_URI, "", "setPendingUri", "(Ljava/lang/String;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "handle", "(Landroid/content/Context;)Z", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;)V", "isCoolLaunch", "()Z", "nfcUri", "Ljava/lang/String;", "getNfcUri", "()Ljava/lang/String;", "setNfcUri", "<init>", "()V", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class NfcDispatcher {

    @NotNull
    public static final NfcDispatcher INSTANCE = new NfcDispatcher();

    @Nullable
    public static String nfcUri;

    public final void setPendingUri(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        nfcUri = uri;
    }

    public final boolean handle(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = nfcUri;
        if (str == null) {
            return false;
        }
        NfcDispatcher nfcDispatcher = INSTANCE;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        nfcDispatcher.handle(context, uri);
        nfcUri = null;
        return true;
    }

    public final void handle(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        if (iNavigator != null) {
            iNavigator.openPage(context, uri);
        }
    }

    public final boolean isCoolLaunch() {
        return ActivityStack.INSTANCE.getActivityCount() == 1;
    }
}
