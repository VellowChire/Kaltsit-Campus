package com.byazt.p360f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Process;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.f.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 85, 80})
public class C7737w {

    /* JADX INFO: renamed from: vf */
    public static Boolean f33001vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m33823vf() {
        Boolean bool = f33001vf;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static synchronized void m33822vf(@NonNull Context context) {
        try {
            if (f33001vf == null) {
                f33001vf = Boolean.valueOf((m33813a() || m33814a(context) || m33820t(context) || !m33816dt(context) || m33819t() || m33818i(context)) ? false : true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33813a() {
        if (m33815dt() == 0) {
            return true;
        }
        return m33817i();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33814a(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: dt */
    private static int m33815dt() {
        String str = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, m33821vf("726f2e736563757265"));
            if (objInvoke != null) {
                str = (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return (str == null || !"0".equals(str)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m33817i() {
        String[] strArr = {m33821vf("2f7362696e2f7375"), m33821vf("2f73797374656d2f62696e2f7375"), m33821vf("2f73797374656d2f7862696e2f7375"), m33821vf("2f646174612f6c6f63616c2f7862696e2f7375"), m33821vf("2f646174612f6c6f63616c2f62696e2f7375"), m33821vf("2f73797374656d2f73642f7862696e2f7375"), m33821vf("2f73797374656d2f62696e2f6661696c736166652f7375"), m33821vf("2f646174612f6c6f63616c2f7375")};
        for (int i = 0; i < 8; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33820t(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return intentRegisterReceiver != null && intentRegisterReceiver.getIntExtra("plugged", -1) == 2;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33816dt(Context context) {
        int simState;
        try {
            simState = ((TelephonyManager) context.getSystemService("phone")).getSimState();
        } catch (Throwable unused) {
        }
        return (simState == 1 || simState == 0) ? false : true;
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    public static boolean m33819t() {
        try {
            InetAddress.getByName(m33821vf("3132372e302e302e31"));
            new Socket(m33821vf("3132372e302e302e31"), Integer.parseInt(m33821vf("3237303432")));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: i */
    public static boolean m33818i(Context context) {
        return m33824w() || m33825w(context);
    }

    /* JADX INFO: renamed from: w */
    private static boolean m33824w() {
        try {
            HashSet<String> hashSet = new HashSet();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".so") || line.endsWith(".jar")) {
                    hashSet.add(line.substring(line.lastIndexOf(TextNode.PADDING_TEXT) + 1));
                }
            }
            bufferedReader.close();
            for (String str : hashSet) {
                if (str.contains(m33821vf("636f6d2e73617572696b2e737562737472617465")) || str.contains(m33821vf("58706f7365644272696467652e6a6172")) || str.contains(m33821vf("6c696273616e64686f6f6b2e656478702e736f"))) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m33825w(Context context) {
        List listAsList = Arrays.asList(m33821vf("64652e726f62762e616e64726f69642e78706f736564"), m33821vf("636f6d2e746f706a6f686e77752e6d616769736b"), m33821vf("696f2e76612e6578706f736564"), m33821vf("636f6d2e77696e642e636f74746572"), m33821vf("6f72672e6d656f776361742e656478706f7365642e6d616e61676572"), m33821vf("6d652e7765697368752e657870"), m33821vf("636f6d2e73617572696b2e737562737472617465"));
        PackageManager packageManager = context.getPackageManager();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            try {
            } catch (PackageManager.NameNotFoundException e) {
                C8826qa.m41139vf(e);
            }
            if (packageManager.getPackageInfo((String) it.next(), 0) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static String m33821vf(@NonNull String str) {
        return C7703w.m33526vf(str);
    }
}
