package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bt */
/* JADX INFO: loaded from: classes5.dex */
public class C12943bt {
    /* JADX INFO: renamed from: a */
    public static String m58351a(Context context) {
        int intExtra;
        try {
            if (m58354d(context) != null) {
                intExtra = (int) ((r3.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1) / r3.getIntExtra("scale", -1)) * 100.0f);
            } else {
                intExtra = 0;
            }
            return intExtra + "%";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58352b(Context context) {
        try {
            int intExtra = m58354d(context).getIntExtra("plugged", -1);
            if (intExtra == 1) {
                return "AC charger";
            }
            if (intExtra == 2) {
                return "USB charger";
            }
            if (intExtra == 4) {
                return "Wireless charger";
            }
            return "";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m58353c(Context context) {
        int i = -1;
        try {
            int intExtra = m58354d(context).getIntExtra("health", -1);
            i = 3;
            if (intExtra != 2) {
                if (intExtra == 3) {
                    return 4;
                }
                if (intExtra == 4) {
                    return 2;
                }
                if (intExtra != 5) {
                    return intExtra != 7 ? 6 : 1;
                }
                return 5;
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    /* JADX INFO: renamed from: d */
    private static Intent m58354d(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }
}
