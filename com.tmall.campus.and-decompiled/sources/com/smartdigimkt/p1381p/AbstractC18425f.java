package com.smartdigimkt.p1381p;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1363m.AbstractC18198e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.core.bridge.entity.DeviceInfoEntity;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.smartdigimkt.p.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18425f {

    /* JADX INFO: renamed from: a */
    public static String f68131a = "";

    /* JADX INFO: renamed from: b */
    public static boolean f68132b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f68133c = false;

    /* JADX INFO: renamed from: g */
    public static volatile long f68137g;

    /* JADX INFO: renamed from: d */
    public static final AtomicInteger f68134d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    public static final AtomicLong f68135e = new AtomicLong(0);

    /* JADX INFO: renamed from: f */
    public static final Object f68136f = new Object();

    /* JADX INFO: renamed from: h */
    public static volatile boolean f68138h = false;

    /* JADX INFO: renamed from: a */
    public static void m77408a(Context context, String str, boolean z) {
        f68131a = str;
        AbstractC19244h.f70964h = str;
        if (!TextUtils.isEmpty(str)) {
            f68134d.set(11);
        }
        if (z) {
            AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "oaid", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77406a(Context context) {
        if (!C19229g.m78213f().m78221a("oaid")) {
            if (!TextUtils.isEmpty(f68131a)) {
                return f68131a;
            }
            synchronized (f68136f) {
                try {
                    if (!f68133c) {
                        f68133c = true;
                        f68131a = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "oaid");
                    }
                    if (!TextUtils.isEmpty(f68131a)) {
                        return f68131a;
                    }
                    if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
                        m77407a(AbstractC19230h.f70897f ? 3 : 2, "");
                        return "";
                    }
                    if (f68132b) {
                        return f68131a;
                    }
                    f68132b = true;
                    f68137g = System.currentTimeMillis();
                    Object obj = new Object();
                    boolean[] zArr = {false};
                    f68134d.incrementAndGet();
                    f68135e.set(System.currentTimeMillis());
                    AbstractC18198e.m77272a(context, new C18421b(context, obj, zArr));
                    if (!zArr[0]) {
                        try {
                            synchronized (obj) {
                                obj.wait(1500L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (!zArr[0] && TextUtils.isEmpty(f68131a)) {
                        m77407a(4, "");
                    }
                    String str = f68131a;
                    if (str == null) {
                        str = "";
                    }
                    return str;
                } finally {
                }
            }
        }
        m77407a(1, "");
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m77405a() {
        if (C19229g.m78213f().m78221a("oaid")) {
            return "";
        }
        if (TextUtils.isEmpty(f68131a)) {
            DeviceInfoEntity deviceInfoEntity = AbstractC19244h.f70957d0;
            if (deviceInfoEntity != null) {
                return deviceInfoEntity.getOaid();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f68135e;
            if (jCurrentTimeMillis - atomicLong.get() > 5000) {
                AtomicInteger atomicInteger = f68134d;
                if (atomicInteger.get() < 10 && C19229g.m78213f().f70877l) {
                    atomicInteger.incrementAndGet();
                    atomicLong.set(System.currentTimeMillis());
                    C19202e.m78157a().m78165c(new RunnableC18423d());
                }
            }
        }
        return f68131a;
    }

    /* JADX INFO: renamed from: a */
    public static void m77407a(int i, String str) {
        if (!f68138h || i == 6) {
            f68138h = true;
            C19202e.m78157a().m78165c(new RunnableC18424e(i, str, f68137g > 0 ? System.currentTimeMillis() - f68137g : 0L));
        }
    }
}
