package com.byazt.orr;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C12995g;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.orr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1096, 15})
public final class C9362t {

    /* JADX INFO: renamed from: vf */
    public static final String f41519vf = "t";

    private C9362t() {
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44250vf(Context context, String str) {
        return m44249a(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m44249a(Context context, String str) {
        byte b;
        String lowerCase;
        int iCheckOp;
        String str2 = f41519vf;
        C8826qa.m41125dt(str2, "checkPermissinKITKATNew，permission：".concat(String.valueOf(str)));
        boolean z = true;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode == -1888586689) {
                if (str.equals(C12995g.f54646g)) {
                    b = 1;
                }
                if (b == 0) {
                }
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                C8826qa.m41125dt(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + SymbolExpUtil.SYMBOL_COMMA + lowerCase);
                if (iCheckOp == 0) {
                }
            } else if (iHashCode != -63024214) {
                b = (iHashCode == -5573545 && str.equals("android.permission.READ_PHONE_STATE")) ? (byte) 2 : (byte) -1;
                if (b == 0) {
                    lowerCase = "android:coarse_location";
                } else if (b == 1) {
                    lowerCase = "android:fine_location";
                } else if (b == 2) {
                    lowerCase = "android:read_phone_state";
                } else {
                    lowerCase = str.replaceFirst("android.permission.", "android:").toLowerCase();
                }
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                C8826qa.m41125dt(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + SymbolExpUtil.SYMBOL_COMMA + lowerCase);
                if (iCheckOp == 0) {
                    return true;
                }
                try {
                    C8826qa.m41125dt(str2, "checkPermissinKITKATNew，false,permission：".concat(String.valueOf(lowerCase)));
                    return false;
                } catch (Exception e) {
                    e = e;
                    z = false;
                }
            } else {
                if (str.equals(C12995g.f54647h)) {
                    b = 0;
                }
                if (b == 0) {
                }
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                C8826qa.m41125dt(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + SymbolExpUtil.SYMBOL_COMMA + lowerCase);
                if (iCheckOp == 0) {
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        C8826qa.m41128t(f41519vf, "权限检查出错时默认返回有权限，异常代码：".concat(String.valueOf(e)), e);
        return z;
    }
}
