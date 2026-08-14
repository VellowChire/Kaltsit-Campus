package com.amap.api.col.p0933l;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.amap.api.col.3l.ec */
/* JADX INFO: compiled from: OverlayerStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3914ec implements InterfaceC3912ea {

    /* JADX INFO: renamed from: a */
    public static Map<String, a> f6364a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.amap.api.col.3l.ec$a */
    /* JADX INFO: compiled from: OverlayerStrategy.java */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f6365a;

        /* JADX INFO: renamed from: b */
        public String f6366b;

        /* JADX INFO: renamed from: c */
        public int f6367c;

        /* JADX INFO: renamed from: d */
        public final AtomicInteger f6368d = new AtomicInteger(0);

        public a(int i, String str, String str2) {
            this.f6365a = str;
            this.f6366b = str2;
            this.f6367c = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m4033a() {
            return this.f6368d.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4031b(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3912ea
    /* JADX INFO: renamed from: a */
    public final void mo4029a(int i, String str, String str2) {
        try {
            String strM4031b = m4031b(i, str, str2);
            a aVar = f6364a.get(strM4031b);
            if (aVar == null) {
                aVar = new a(i, str, str2);
                f6364a.put(strM4031b, aVar);
            }
            if (aVar.m4033a() > 100) {
                m4030a(aVar.f6367c, aVar.f6365a, aVar.f6366b, aVar.f6368d.get());
                f6364a.remove(strM4031b);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3912ea
    /* JADX INFO: renamed from: a */
    public final void mo4028a() {
        try {
            Iterator<Map.Entry<String, a>> it = f6364a.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (value != null) {
                    m4030a(value.f6367c, value.f6365a, value.f6366b, value.f6368d.get());
                }
            }
            f6364a.clear();
            C3968gc.m4651a(C3908dx.m3941a()).m4659a();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4030a(int i, String str, String str2, int i2) {
        if (i == 0) {
            C3968gc.m4651a(C3908dx.m3941a()).m4662a(C3967gb.m4640a(str, str2 + " counter " + i2));
        } else {
            C3968gc.m4651a(C3908dx.m3941a()).m4662a(C3967gb.m4640a(str, str2 + " counter " + i2));
        }
        if (C3909dy.f6329b) {
            m4032c(i, str, str2 + " counter " + i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4032c(int i, String str, String str2) {
        if (i == 0) {
            Log.i("linklog", str + TextNode.PADDING_TEXT + str2);
            return;
        }
        Log.e("linklog", str + TextNode.PADDING_TEXT + str2);
    }
}
