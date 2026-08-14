package com.amap.api.col.p0933l;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.maps.model.LatLng;
import com.amap.api.trace.LBSTraceClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.fd */
/* JADX INFO: compiled from: TraceResultPool.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3942fd {

    /* JADX INFO: renamed from: b */
    public static volatile C3942fd f6661b;

    /* JADX INFO: renamed from: a */
    public Map<String, a> f6662a;

    public C3942fd() {
        this.f6662a = null;
        this.f6662a = Collections.synchronizedMap(new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public static C3942fd m4257a() {
        if (f6661b == null) {
            synchronized (C3942fd.class) {
                try {
                    if (f6661b == null) {
                        f6661b = new C3942fd();
                    }
                } finally {
                }
            }
        }
        return f6661b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4261a(String str, int i, List<LatLng> list) {
        Map<String, a> map = this.f6662a;
        if (map != null) {
            map.get(str).m4262a().put(Integer.valueOf(i), list);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4260a(String str, int i, int i2, int i3) {
        Map<String, a> map = this.f6662a;
        if (map != null) {
            map.put(str, new a(i, i2, i3, new HashMap(16)));
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized a m4259a(String str) {
        Map<String, a> map = this.f6662a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m4258a(Handler handler, int i, String str) {
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.obj = str;
        messageObtainMessage.what = 102;
        Bundle bundle = new Bundle();
        bundle.putInt("lineID", i);
        messageObtainMessage.setData(bundle);
        handler.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fd$a */
    /* JADX INFO: compiled from: TraceResultPool.java */
    public class a {

        /* JADX INFO: renamed from: b */
        public int f6664b;

        /* JADX INFO: renamed from: c */
        public int f6665c;

        /* JADX INFO: renamed from: e */
        public int f6667e;

        /* JADX INFO: renamed from: g */
        public HashMap<Integer, List<LatLng>> f6669g;

        /* JADX INFO: renamed from: d */
        public int f6666d = 0;

        /* JADX INFO: renamed from: f */
        public int f6668f = 0;

        /* JADX INFO: renamed from: h */
        public List<LatLng> f6670h = new ArrayList();

        public a(int i, int i2, int i3, HashMap<Integer, List<LatLng>> map) {
            this.f6664b = 0;
            this.f6665c = 0;
            this.f6667e = 0;
            this.f6664b = i2;
            this.f6669g = map;
            this.f6665c = i;
            this.f6667e = i3;
        }

        /* JADX INFO: renamed from: a */
        public final HashMap<Integer, List<LatLng>> m4262a() {
            return this.f6669g;
        }

        /* JADX INFO: renamed from: a */
        public final void m4263a(Handler handler) {
            List<LatLng> list;
            for (int i = this.f6666d; i <= this.f6664b && (list = this.f6669g.get(Integer.valueOf(i))) != null; i++) {
                this.f6670h.addAll(list);
                m4264a(handler, list);
            }
            if (this.f6666d == this.f6664b + 1) {
                m4265b(handler);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m4264a(Handler handler, List<LatLng> list) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.obj = list;
            messageObtainMessage.what = 100;
            messageObtainMessage.arg1 = this.f6666d;
            Bundle bundle = new Bundle();
            bundle.putInt("lineID", this.f6665c);
            messageObtainMessage.setData(bundle);
            handler.sendMessage(messageObtainMessage);
            this.f6666d++;
            this.f6668f++;
        }

        /* JADX INFO: renamed from: b */
        public final void m4265b(Handler handler) {
            if (this.f6668f > 0) {
                int iM4233a = C3939fa.m4233a(this.f6670h);
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.obj = this.f6670h;
                messageObtainMessage.what = 101;
                messageObtainMessage.arg1 = iM4233a;
                messageObtainMessage.arg2 = this.f6667e;
                Bundle bundle = new Bundle();
                bundle.putInt("lineID", this.f6665c);
                messageObtainMessage.setData(bundle);
                handler.sendMessage(messageObtainMessage);
                return;
            }
            C3942fd.m4258a(handler, this.f6665c, LBSTraceClient.MIN_GRASP_POINT_ERROR);
        }
    }
}
