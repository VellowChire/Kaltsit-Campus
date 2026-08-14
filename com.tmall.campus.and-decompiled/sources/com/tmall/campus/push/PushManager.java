package com.tmall.campus.push;

import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.push.agoo.AgooTracker;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PushManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0004R$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/push/PushManager;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "init", "()V", "", "isPushEnabled", "()Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "handle", "(Landroid/content/Context;)Z", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "(Landroid/content/Context;Landroid/net/Uri;)V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "initNotification", "notificationUrl", "Ljava/lang/String;", "getNotificationUrl", "()Ljava/lang/String;", "setNotificationUrl", "(Ljava/lang/String;)V", "pushEnable", "Z", "<init>", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PushManager implements IConfigListener {

    @Nullable
    public static volatile String notificationUrl;

    @NotNull
    public static final PushManager INSTANCE = new PushManager();
    public static boolean pushEnable = true;

    public final void setNotificationUrl(@Nullable String str) {
        notificationUrl = str;
    }

    public final void init() {
        pushEnable = ((Boolean) KVPreferences.INSTANCE.get("enable_push_notification", Boolean.TRUE)).booleanValue();
        Configuration.INSTANCE.observe("enable_push_notification", this);
        AgooTracker.INSTANCE.reportInit("pushEnable: init " + pushEnable);
    }

    public final boolean isPushEnabled() {
        return pushEnable;
    }

    public final boolean handle(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = notificationUrl;
        if (str == null) {
            return false;
        }
        PushManager pushManager = INSTANCE;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        pushManager.handle(context, uri);
        notificationUrl = null;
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

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "enable_push_notification")) {
            pushEnable = (value == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(value)) == null) ? true : booleanStrictOrNull.booleanValue();
            AgooTracker.INSTANCE.reportInit("PushManager", "onConfigChanged: " + pushEnable);
            KVPreferences.INSTANCE.put("enable_push_notification", Boolean.valueOf(pushEnable));
        }
    }

    public final void initNotification() {
        NotificationUtils.INSTANCE.init();
    }
}
