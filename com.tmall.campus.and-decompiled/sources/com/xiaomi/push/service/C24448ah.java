package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24232cr;
import com.xiaomi.push.C24342gx;
import com.xiaomi.push.C24532z;
import com.xiaomi.push.dt$a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.xiaomi.push.service.ah */
/* JADX INFO: loaded from: classes8.dex */
public class C24448ah {

    /* JADX INFO: renamed from: a */
    public static final Pattern f77903a = Pattern.compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");

    /* JADX INFO: renamed from: a */
    public static long f77901a = 0;

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor f77902a = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a */
    public static String m86017a(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File(str)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String string = sb.toString();
                        C24532z.m86369a(bufferedReader);
                        return string;
                    }
                    sb.append("\n");
                    sb.append(line);
                }
            } catch (Exception unused) {
                C24532z.m86369a(bufferedReader);
                return null;
            } catch (Throwable th2) {
                th = th2;
                C24532z.m86369a(bufferedReader);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86018a() {
        dt$a dt_aM86187a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((f77902a.getActiveCount() <= 0 || jCurrentTimeMillis - f77901a >= C4598c.f12292a) && C24342gx.m85088a().m85097a() && (dt_aM86187a = C24478bl.m86182a().m86187a()) != null && dt_aM86187a.m84478e() > 0) {
            f77901a = jCurrentTimeMillis;
            m86019a(dt_aM86187a.m84467a(), true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86019a(List<String> list, boolean z) {
        f77902a.execute(new RunnableC24449ai(list, z));
    }

    /* JADX INFO: renamed from: b */
    public static void m86021b() throws Throwable {
        String strM86017a = m86017a("/proc/self/net/tcp");
        if (!TextUtils.isEmpty(strM86017a)) {
            AbstractC24090b.m83710a("dump tcp for uid = " + Process.myUid());
            AbstractC24090b.m83710a(strM86017a);
        }
        String strM86017a2 = m86017a("/proc/self/net/tcp6");
        if (TextUtils.isEmpty(strM86017a2)) {
            return;
        }
        AbstractC24090b.m83710a("dump tcp6 for uid = " + Process.myUid());
        AbstractC24090b.m83710a(strM86017a2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86022b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            AbstractC24090b.m83710a("ConnectivityTest: begin to connect to " + str);
            Socket socket = new Socket();
            socket.connect(C24232cr.m84341a(str, 5222), 5000);
            socket.setTcpNoDelay(true);
            AbstractC24090b.m83710a("ConnectivityTest: connect to " + str + " in " + (System.currentTimeMillis() - jCurrentTimeMillis));
            socket.close();
            return true;
        } catch (Throwable th) {
            AbstractC24090b.m83718d("ConnectivityTest: could not connect to:" + str + " exception: " + th.getClass().getSimpleName() + " description: " + th.getMessage());
            return false;
        }
    }
}
