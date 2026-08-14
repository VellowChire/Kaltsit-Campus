package com.tmall.campus.community.widget;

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

/* JADX INFO: compiled from: WidgetDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/widget/WidgetDispatcher;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "handle", "(Landroid/content/Context;)Z", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "", "(Landroid/content/Context;Landroid/net/Uri;)V", "isCoolLaunch", "()Z", "", "pendingUri", "Ljava/lang/String;", "getPendingUri", "()Ljava/lang/String;", "setPendingUri", "(Ljava/lang/String;)V", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WidgetDispatcher {

    @NotNull
    public static final WidgetDispatcher INSTANCE = new WidgetDispatcher();

    @Nullable
    public static String pendingUri;

    public final void setPendingUri(@Nullable String str) {
        pendingUri = str;
    }

    public final boolean handle(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = pendingUri;
        if (str == null) {
            return false;
        }
        WidgetDispatcher widgetDispatcher = INSTANCE;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        widgetDispatcher.handle(context, uri);
        pendingUri = null;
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
