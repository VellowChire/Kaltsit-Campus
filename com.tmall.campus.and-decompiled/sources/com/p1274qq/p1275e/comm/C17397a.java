package com.p1274qq.p1275e.comm;

import android.content.Context;
import android.content.Intent;
import com.kuaishou.weapon.p887p0.C12995g;
import com.p1274qq.p1275e.comm.constants.CustomPkgConstants;
import com.p1274qq.p1275e.comm.util.GDTLogger;

/* JADX INFO: renamed from: com.qq.e.comm.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17397a {
    /* JADX INFO: renamed from: a */
    public static boolean m76205a(Context context) {
        try {
            if (m76207b(context) && m76206a(context, Class.forName(CustomPkgConstants.getADActivityName())) && m76206a(context, Class.forName(CustomPkgConstants.getPortraitADActivityName())) && m76206a(context, Class.forName(CustomPkgConstants.getLandscapeADActivityName()))) {
                return m76208b(context, Class.forName(CustomPkgConstants.getDownLoadServiceName()));
            }
            return false;
        } catch (Throwable th) {
            GDTLogger.m76283e("检查AndroidManifest.xml时发生异常", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76207b(Context context) {
        String[] strArr = {C12995g.f54640a, C12995g.f54641b};
        for (int i = 0; i < 2; i++) {
            try {
                String str = strArr[i];
                if (context.checkCallingOrSelfPermission(str) == -1) {
                    GDTLogger.m76282e(String.format("Permission[%s]需要在AndroidManifest.xml中声明", str));
                    return false;
                }
            } catch (Throwable th) {
                GDTLogger.m76283e("检查权限时发生异常", th);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76206a(Context context, Class<?>... clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            try {
                Intent intent = new Intent();
                intent.setClass(context, clsArr[i]);
                if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                    GDTLogger.m76282e(String.format("Activity[%s]需要在AndroidManifest.xml中声明", clsArr[i].getName()));
                    return false;
                }
            } catch (Throwable th) {
                GDTLogger.m76283e("检查Activity时发生异常", th);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76208b(Context context, Class<?>... clsArr) {
        try {
            for (Class<?> cls : clsArr) {
                Intent intent = new Intent();
                intent.setClass(context, cls);
                if (context.getPackageManager().resolveService(intent, 65536) == null) {
                    GDTLogger.m76282e(String.format("Service[%s]需要在AndroidManifest.xml中声明", cls.getName()));
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            GDTLogger.m76283e("检查Service时发生异常", th);
            return false;
        }
    }
}
