package com.tmall.campus.p1499ui.util;

import android.content.Context;
import android.content.pm.PackageManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.utils.ToastUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShareToThirdUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/util/ShareToThirdUtil;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "shareToWeChatByPackageName", "(Landroid/content/Context;)V", "shareToQQByPackageName", "shareToWeiBoByPackageName", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ShareToThirdUtil {

    @NotNull
    public static final ShareToThirdUtil INSTANCE = new ShareToThirdUtil();

    public final void shareToWeChatByPackageName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            context.startActivity(packageManager.getLaunchIntentForPackage("com.tencent.mm"));
        } catch (Exception unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.share_failed_tip), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_wx)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ToastUtils.showToast$default(str, 0, 2, null);
        }
    }

    public final void shareToQQByPackageName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            context.startActivity(packageManager.getLaunchIntentForPackage("com.tencent.mobileqq"));
        } catch (Exception unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.share_failed_tip), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_qq)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ToastUtils.showToast$default(str, 0, 2, null);
        }
    }

    public final void shareToWeiBoByPackageName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            context.startActivity(packageManager.getLaunchIntentForPackage("com.sina.weibo"));
        } catch (Exception unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.share_failed_tip), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_weibo)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ToastUtils.showToast$default(str, 0, 2, null);
        }
    }
}
