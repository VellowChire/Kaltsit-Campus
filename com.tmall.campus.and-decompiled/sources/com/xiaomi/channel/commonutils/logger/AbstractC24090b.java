package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.C24414l;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.xiaomi.channel.commonutils.logger.b */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24090b {

    /* JADX INFO: renamed from: a */
    public static int f75864a = 2;

    /* JADX INFO: renamed from: a */
    public static Context f75865a = null;

    /* JADX INFO: renamed from: a */
    public static boolean f75871a = false;

    /* JADX INFO: renamed from: a */
    public static String f75868a = "XMPush-" + Process.myPid();

    /* JADX INFO: renamed from: a */
    public static LoggerInterface f75866a = new a();

    /* JADX INFO: renamed from: a */
    public static final HashMap<Integer, Long> f75869a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static final HashMap<Integer, String> f75872b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Integer f75867a = -1;

    /* JADX INFO: renamed from: a */
    public static AtomicInteger f75870a = new AtomicInteger(1);

    /* JADX INFO: renamed from: com.xiaomi.channel.commonutils.logger.b$a */
    public static class a implements LoggerInterface {

        /* JADX INFO: renamed from: a */
        public String f75873a = AbstractC24090b.f75868a;

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.f75873a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
            Log.v(this.f75873a, str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m83698a() {
        return f75864a;
    }

    /* JADX INFO: renamed from: a */
    public static Integer m83699a(String str) {
        if (f75864a > 1) {
            return f75867a;
        }
        Integer numValueOf = Integer.valueOf(f75870a.incrementAndGet());
        f75869a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
        f75872b.put(numValueOf, str);
        f75866a.log(str + " starts");
        return numValueOf;
    }

    /* JADX INFO: renamed from: a */
    public static String m83701a(String str) {
        return m83714b() + str;
    }

    /* JADX INFO: renamed from: a */
    public static String m83702a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m83703a(int i) {
        if (i < 0 || i > 5) {
            m83704a(2, "set log level as " + i);
        }
        f75864a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m83704a(int i, String str) {
        if (i >= f75864a) {
            f75866a.log(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83705a(int i, String str, Throwable th) {
        if (i >= f75864a) {
            f75866a.log(str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83706a(int i, Throwable th) {
        if (i >= f75864a) {
            f75866a.log("", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83707a(Context context) {
        f75865a = context;
        if (C24414l.m85851a(context)) {
            f75871a = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83708a(LoggerInterface loggerInterface) {
        f75866a = loggerInterface;
    }

    /* JADX INFO: renamed from: a */
    public static void m83709a(Integer num) {
        if (f75864a <= 1) {
            HashMap<Integer, Long> map = f75869a;
            if (map.containsKey(num)) {
                long jLongValue = map.remove(num).longValue();
                String strRemove = f75872b.remove(num);
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                f75866a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83710a(String str) {
        m83704a(2, m83701a(str));
    }

    /* JADX INFO: renamed from: a */
    public static void m83711a(String str, String str2) {
        m83704a(2, m83715b(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public static void m83712a(String str, Throwable th) {
        m83705a(4, m83701a(str), th);
    }

    /* JADX INFO: renamed from: a */
    public static void m83713a(Throwable th) {
        m83706a(4, th);
    }

    /* JADX INFO: renamed from: b */
    public static String m83714b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    /* JADX INFO: renamed from: b */
    public static String m83715b(String str, String str2) {
        return m83714b() + m83702a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m83716b(String str) {
        m83704a(0, m83701a(str));
    }

    /* JADX INFO: renamed from: c */
    public static void m83717c(String str) {
        m83704a(1, m83701a(str));
    }

    /* JADX INFO: renamed from: d */
    public static void m83718d(String str) {
        m83704a(4, m83701a(str));
    }

    /* JADX INFO: renamed from: e */
    public static void m83719e(String str) {
        if (f75871a) {
            m83710a(str);
        } else {
            Log.i(f75868a, m83701a(str));
        }
    }
}
