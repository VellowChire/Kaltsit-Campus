package com.anythink.core.common.p191u;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5189c;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5132a {

    /* JADX INFO: renamed from: a */
    private static final String f17219a = "a";

    /* JADX INFO: renamed from: b */
    private static final long f17220b = 500;

    /* JADX INFO: renamed from: c */
    private static final Map<String, Long> f17221c = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static void m13902a(Context context, MotionEvent motionEvent, AbstractC4651bw abstractC4651bw) {
        if (motionEvent == null || abstractC4651bw == null || context == null) {
            return;
        }
        try {
            if (motionEvent.getAction() == 0 && (abstractC4651bw instanceof C4672n)) {
                String strM10357z = ((C4672n) abstractC4651bw).m10357z();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Map<String, Long> map = f17221c;
                Long l = map.get(strM10357z);
                if (l == null || jElapsedRealtime - l.longValue() >= 500) {
                    map.put(strM10357z, Long.valueOf(jElapsedRealtime));
                    C5189c.m14421a().m14427b().m13999b(abstractC4651bw);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13903a(String str) {
        try {
            f17221c.remove(str);
        } catch (Throwable unused) {
        }
    }
}
