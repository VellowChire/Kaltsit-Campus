package com.taobao.android.megautils;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MiuiUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/taobao/android/megautils/MiuiUtils;", "", "()V", "OPS_NFC", "", "getMIUIPermissionIntent", "Landroid/content/Intent;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "hasMIUINfcPermission", "", "hasPermission", "ops", "isMIUI", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MiuiUtils {

    @NotNull
    public static final MiuiUtils INSTANCE = new MiuiUtils();
    private static final int OPS_NFC = 10016;

    private MiuiUtils() {
    }

    @Nullable
    public final Intent getMIUIPermissionIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                Intent intent = new Intent();
                intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                intent.putExtra("extra_pkgname", context.getPackageName());
                return intent;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent2.putExtra("extra_pkgname", context.getPackageName());
            return intent2;
        }
    }

    private final boolean hasPermission(Context context, int ops) {
        Object systemService;
        if (!isMIUI()) {
            return true;
        }
        try {
            systemService = context.getSystemService("appops");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.AppOpsManager");
        }
        AppOpsManager appOpsManager = (AppOpsManager) systemService;
        Class<?> cls = appOpsManager.getClass();
        Class<?> cls2 = Integer.TYPE;
        Method checkOpNoThrow = cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class);
        Intrinsics.checkNotNullExpressionValue(checkOpNoThrow, "checkOpNoThrow");
        checkOpNoThrow.setAccessible(true);
        Object objInvoke = checkOpNoThrow.invoke(appOpsManager, Integer.valueOf(ops), Integer.valueOf(Process.myUid()), context.getPackageName());
        if (!(objInvoke instanceof Integer)) {
            objInvoke = null;
        }
        Integer num = (Integer) objInvoke;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isMIUI() {
        return StringsKt__StringsJVMKt.equals("xiaomi", Build.MANUFACTURER, true);
    }

    public final boolean hasMIUINfcPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NfcUtils.INSTANCE.nfcIsOpen(context) & hasPermission(context, 10016);
    }
}
