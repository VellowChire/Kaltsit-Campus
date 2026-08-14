package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.p */
/* JADX INFO: loaded from: classes8.dex */
public class C24514p {

    /* JADX INFO: renamed from: a */
    public static final Map<String, byte[]> f78138a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static ArrayList<Pair<String, byte[]>> f78137a = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public static void m86302a(Context context, int i, String str) {
        Map<String, byte[]> map = f78138a;
        synchronized (map) {
            try {
                for (String str2 : map.keySet()) {
                    m86303a(context, str2, f78138a.get(str2), i, str);
                }
                f78138a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86303a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, C24525z.m86342a(str));
    }

    /* JADX INFO: renamed from: a */
    public static void m86304a(XMPushService xMPushService) {
        try {
            Map<String, byte[]> map = f78138a;
            synchronized (map) {
                try {
                    for (String str : map.keySet()) {
                        C24525z.m86347a(xMPushService, str, f78138a.get(str));
                    }
                    f78138a.clear();
                } finally {
                }
            }
        } catch (C24314fw e) {
            AbstractC24090b.m83718d("fail to deal with pending register request. " + e);
            xMPushService.m85904a(10, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86305a(String str, byte[] bArr) {
        Map<String, byte[]> map = f78138a;
        synchronized (map) {
            map.put(str, bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m86306b(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f78137a) {
                arrayList = f78137a;
                f78137a = new ArrayList<>();
            }
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (Pair<String, byte[]> pair : arrayList) {
                C24525z.m86347a(xMPushService, (String) pair.first, (byte[]) pair.second);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (C24314fw e) {
            AbstractC24090b.m83718d("meet error when process pending message. " + e);
            xMPushService.m85904a(10, e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m86307b(String str, byte[] bArr) {
        synchronized (f78137a) {
            try {
                f78137a.add(new Pair<>(str, bArr));
                if (f78137a.size() > 50) {
                    f78137a.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
