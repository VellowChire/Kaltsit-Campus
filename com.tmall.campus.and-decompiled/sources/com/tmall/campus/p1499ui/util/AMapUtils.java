package com.tmall.campus.p1499ui.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.InstallAppUtil;
import com.tmall.campus.utils.R$string;
import com.tmall.campus.utils.ToastUtils;
import java.security.InvalidParameterException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AMapUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Je\u0010\u0013\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/util/AMapUtils;", "", "", "gotoInstallAMap", "()V", "", "isInstallAMap", "()Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "slat", "slon", "sname", "dlat", "dlon", "dname", "t", "rideType", "gotoAMap", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AMapUtils {

    @NotNull
    public static final AMapUtils INSTANCE = new AMapUtils();

    public final void gotoInstallAMap() {
        if (InstallAppUtil.INSTANCE.isAppInstalled("com.xiaomi.market")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://wap.amap.com/"));
                intent.setFlags(268435456);
                AppInfo.getAppContext().startActivity(intent);
                return;
            } catch (Exception unused) {
                ToastUtils.showToast$default(Resource.getString(R$string.install_self), 0, 2, null);
                return;
            }
        }
        DeviceUtils.INSTANCE.goToAppMarket(AppInfo.getAppContext(), "com.autonavi.minimap");
    }

    public final boolean isInstallAMap() {
        return InstallAppUtil.INSTANCE.isAppInstalled("com.autonavi.minimap");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void gotoAMap(@NotNull Context context, @Nullable String slat, @Nullable String slon, @Nullable String sname, @Nullable String dlat, @Nullable String dlon, @Nullable String dname, @Nullable String t, @Nullable String rideType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentAddCategory = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.DEFAULT");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        Uri.Builder builderBuildUpon = Uri.parse("androidamap://route/plan/?sourceApplication=" + context.getPackageName() + "&dev=0").buildUpon();
        if (slat == null || StringsKt__StringsJVMKt.isBlank(slat)) {
            throw new InvalidParameterException("slat is null");
        }
        builderBuildUpon.appendQueryParameter("slat", slat);
        if (slon == null || StringsKt__StringsJVMKt.isBlank(slon)) {
            throw new InvalidParameterException("slon is null");
        }
        builderBuildUpon.appendQueryParameter("slon", slon);
        if (sname != null && !StringsKt__StringsJVMKt.isBlank(sname)) {
            builderBuildUpon.appendQueryParameter("sname", sname);
        }
        if (dlat == null || StringsKt__StringsJVMKt.isBlank(dlat)) {
            throw new InvalidParameterException("dlat is null");
        }
        builderBuildUpon.appendQueryParameter("dlat", dlat);
        if (dlon == null || StringsKt__StringsJVMKt.isBlank(dlon)) {
            throw new InvalidParameterException("dlon is null");
        }
        builderBuildUpon.appendQueryParameter("dlon", dlon);
        if (dname == null || StringsKt__StringsJVMKt.isBlank(dname)) {
            throw new InvalidParameterException("dname is null");
        }
        builderBuildUpon.appendQueryParameter("dname", dname);
        if (t != null) {
            switch (t.hashCode()) {
                case 48:
                    if (t.equals("0")) {
                        builderBuildUpon.appendQueryParameter("t", t);
                    } else {
                        builderBuildUpon.appendQueryParameter("t", "3");
                    }
                    break;
                case 49:
                    if (!t.equals("1")) {
                    }
                    break;
                case 50:
                    if (!t.equals("2")) {
                    }
                    break;
                case 51:
                    if (t.equals("3")) {
                    }
                    break;
            }
        }
        if (Intrinsics.areEqual(rideType, "elebike")) {
            builderBuildUpon.appendQueryParameter("rideType", rideType);
        } else {
            builderBuildUpon.appendQueryParameter("rideType", "bike");
        }
        intentAddCategory.setData(builderBuildUpon.build());
        try {
            context.startActivity(intentAddCategory);
        } catch (Exception unused) {
        }
    }
}
