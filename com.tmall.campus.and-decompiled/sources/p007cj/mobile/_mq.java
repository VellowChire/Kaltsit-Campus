package p007cj.mobile;

import com.kuaishou.weapon.p887p0.C12930bg;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public final class _mq {

    /* JADX INFO: renamed from: _a */
    public static String[] f2015_a = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};

    /* JADX INFO: renamed from: _a */
    public static boolean m974_a() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", C12930bg.f54285y});
            try {
                String line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                processExec.destroy();
                return line != null;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }
}
