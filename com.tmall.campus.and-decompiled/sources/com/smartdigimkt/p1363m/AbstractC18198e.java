package com.smartdigimkt.p1363m;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.smartdigimkt.odopt.api.ATOaidBindHandler;
import com.smartdigimkt.p1369n.C18296x;
import com.smartdigimkt.p1381p.AbstractC18425f;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.Arrays;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.smartdigimkt.m.e */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18198e {
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[Catch: all -> 0x0018, TryCatch #2 {all -> 0x0018, blocks: (B:4:0x000e, B:6:0x0014, B:10:0x001b, B:13:0x002d, B:33:0x007f, B:35:0x0085, B:37:0x00d5, B:38:0x00e2, B:52:0x011a, B:53:0x011e, B:54:0x0122, B:56:0x012a, B:57:0x0134, B:17:0x0039, B:20:0x0049, B:23:0x0052, B:25:0x005c, B:28:0x0064, B:30:0x006f, B:41:0x00eb, B:43:0x00ff, B:45:0x0105, B:50:0x0115), top: B:69:0x000e, inners: #0, #5 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m77272a(Context context, InterfaceC18194a interfaceC18194a) {
        String str;
        String strM77331a = "";
        try {
            strM77331a = new C18197d(context).f67619a;
        } catch (Throwable unused) {
        }
        try {
            if (!TextUtils.isEmpty(strM77331a)) {
                interfaceC18194a.mo77270a(strM77331a, false);
                return;
            }
            String str2 = Build.MANUFACTURER;
            String strM77271a = m77271a("ro.build.freeme.label");
            if (TextUtils.isEmpty(strM77271a) || !strM77271a.equalsIgnoreCase("FREEMEOS")) {
                String strM77271a2 = m77271a("ro.ssui.product");
                if (TextUtils.isEmpty(strM77271a2) || strM77271a2.equalsIgnoreCase("unknown")) {
                    String strM77271a3 = m77271a("ro.build.freeme.label");
                    if (TextUtils.isEmpty(strM77271a3) || strM77271a3.equalsIgnoreCase("unknown")) {
                        try {
                            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
                            str2 = "COOLPAD";
                        } catch (Exception unused2) {
                            if (m77271a("ro.odm.manufacturer").equalsIgnoreCase("PRIZE")) {
                                str2 = "COOLSEA";
                            }
                        }
                    } else {
                        str2 = "FREEME";
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String upperCase = str2.toUpperCase();
                        if (Arrays.asList("ASUS", "HUAWEI", "OPPO", "ONEPLUS", "SAMSUNG", "MEIZU", "MOTOLORA", "LENOVO", "FREEME", "COOLPAD", "COOLSEA", RomHelper.MANUFACTURER_HONOR, "REALME").contains(upperCase)) {
                            C19202e.m78157a().m78165c(new RunnableC18196c(interfaceC18194a, context, upperCase));
                        } else if ("VIVO".equals(upperCase)) {
                            try {
                                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                                if (cursorQuery != null) {
                                    string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
                                    cursorQuery.close();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            strM77331a = string;
                        } else if ("NUBIA".equals(upperCase)) {
                            strM77331a = new C18296x(context).m77331a();
                        } else {
                            ATOaidBindHandler.handleInitOaidBind(context, interfaceC18194a);
                        }
                    }
                } else {
                    str = "SSUI";
                }
            } else {
                str = "FERRMEOS";
            }
            str2 = str;
            if (!TextUtils.isEmpty(str2)) {
            }
        } catch (Throwable th2) {
            if (TextUtils.isEmpty(strM77331a)) {
                AbstractC18425f.m77407a(5, th2.getMessage());
            }
        }
        if (TextUtils.isEmpty(strM77331a)) {
            return;
        }
        interfaceC18194a.mo77270a(strM77331a, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m77271a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return null;
        }
    }
}
