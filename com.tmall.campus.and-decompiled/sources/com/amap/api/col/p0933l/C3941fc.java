package com.amap.api.col.p0933l;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.trace.LBSTraceBase;
import com.amap.api.trace.LBSTraceClient;
import com.amap.api.trace.TraceListener;
import com.amap.api.trace.TraceLocation;
import com.amap.api.trace.TraceStatusListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.amap.api.col.3l.fc */
/* JADX INFO: compiled from: TraceManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3941fc implements LocationSource.OnLocationChangedListener, LBSTraceBase {

    /* JADX INFO: renamed from: b */
    public Context f6630b;

    /* JADX INFO: renamed from: c */
    public CoordinateConverter f6631c;

    /* JADX INFO: renamed from: d */
    public C4047ja f6632d;

    /* JADX INFO: renamed from: e */
    public C4047ja f6633e;

    /* JADX INFO: renamed from: h */
    public TraceStatusListener f6636h;

    /* JADX INFO: renamed from: i */
    public C3828aw f6637i;

    /* JADX INFO: renamed from: n */
    public c f6642n;

    /* JADX INFO: renamed from: f */
    public long f6634f = 2000;

    /* JADX INFO: renamed from: g */
    public int f6635g = 5;

    /* JADX INFO: renamed from: j */
    public List<TraceLocation> f6638j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public int f6639k = 0;

    /* JADX INFO: renamed from: l */
    public int f6640l = 0;

    /* JADX INFO: renamed from: m */
    public long f6641m = 0;

    /* JADX INFO: renamed from: o */
    public TraceLocation f6643o = null;

    /* JADX INFO: renamed from: p */
    public List<LatLng> f6644p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public List<LatLng> f6645q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public List<LatLng> f6646r = new ArrayList();

    /* JADX INFO: renamed from: a */
    public int f6629a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: s */
    public BlockingQueue<Runnable> f6647s = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: t */
    public BlockingQueue<Runnable> f6648t = new LinkedBlockingQueue();

    public C3941fc(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f6630b = applicationContext;
        this.f6631c = new CoordinateConverter(applicationContext);
        this.f6642n = new c(Looper.getMainLooper());
        C3950fl.m4452a().m4457a(this.f6630b);
        this.f6632d = C3907dw.m3921a(this.f6629a * 2, this.f6647s, "AMapTraceManagerProcess");
        this.f6633e = C3907dw.m3921a(this.f6629a * 2, this.f6648t, "AMapTraceManagerRequest");
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void queryProcessedTrace(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
        try {
            this.f6632d.m5156a(new a(i, list, i2, traceListener));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void setLocationInterval(long j) {
        this.f6634f = j;
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void setTraceStatusInterval(int i) {
        this.f6635g = Math.max(i, 2);
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void startTrace(TraceStatusListener traceStatusListener) {
        if (this.f6630b == null) {
            Log.w("LBSTraceClient", "Context need to be initialized");
            return;
        }
        this.f6641m = System.currentTimeMillis();
        this.f6636h = traceStatusListener;
        if (this.f6637i == null) {
            C3828aw c3828aw = new C3828aw(this.f6630b);
            this.f6637i = c3828aw;
            c3828aw.m3380a(this.f6634f);
            this.f6637i.activate(this);
        }
    }

    @Override // com.amap.api.maps.LocationSource.OnLocationChangedListener
    public final void onLocationChanged(Location location) {
        TraceStatusListener traceStatusListener;
        if (this.f6636h != null) {
            try {
                if (System.currentTimeMillis() - this.f6641m >= 30000 && (traceStatusListener = this.f6636h) != null) {
                    traceStatusListener.onTraceStatus(null, null, LBSTraceClient.LOCATE_TIMEOUT_ERROR);
                }
                this.f6641m = System.currentTimeMillis();
                Bundle extras = location.getExtras();
                int i = extras.getInt("errorCode");
                if (i != 0) {
                    Log.w("LBSTraceClient", "Locate failed [errorCode:\"" + i + "\"  errorInfo:" + extras.getString(MyLocationStyle.ERROR_INFO) + "\"]");
                    return;
                }
                synchronized (this.f6638j) {
                    try {
                        TraceLocation traceLocation = new TraceLocation(location.getLatitude(), location.getLongitude(), location.getSpeed(), location.getBearing(), location.getTime());
                        if (m4239a(this.f6643o, traceLocation)) {
                            return;
                        }
                        this.f6638j.add(traceLocation);
                        this.f6643o = traceLocation;
                        int i2 = this.f6639k + 1;
                        this.f6639k = i2;
                        if (i2 == this.f6635g) {
                            this.f6640l += i2;
                            m4249a();
                            this.f6639k = 0;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4239a(TraceLocation traceLocation, TraceLocation traceLocation2) {
        return traceLocation != null && traceLocation.getLatitude() == traceLocation2.getLatitude() && traceLocation.getLongitude() == traceLocation2.getLongitude();
    }

    /* JADX INFO: renamed from: a */
    public final void m4249a() throws Throwable {
        int size = this.f6638j.size();
        if (size < this.f6635g) {
            return;
        }
        if (size <= 50) {
            ArrayList arrayList = new ArrayList(this.f6638j);
            queryProcessedTrace(0, arrayList, 1, new b(arrayList));
            return;
        }
        int i = size - 50;
        if (i < 0) {
            return;
        }
        m4250a(new ArrayList(this.f6638j.subList(i - this.f6635g, i)));
        ArrayList arrayList2 = new ArrayList(this.f6638j.subList(i, size));
        queryProcessedTrace(i, arrayList2, 1, new b(arrayList2));
    }

    /* JADX INFO: renamed from: a */
    public final void m4250a(List<TraceLocation> list) throws Throwable {
        C3941fc c3941fc = this;
        synchronized (c3941fc.f6646r) {
            try {
                if (list.size() <= 0) {
                    return;
                }
                if (c3941fc.f6646r.size() <= 0) {
                    return;
                }
                LatLng latLng = null;
                double dM4237a = 0.0d;
                TraceLocation traceLocation = null;
                double d = 0.0d;
                for (TraceLocation traceLocation2 : list) {
                    if (traceLocation2 != null) {
                        if (traceLocation != null) {
                            double dM4237a2 = m4237a(traceLocation.getLatitude(), traceLocation.getLongitude(), traceLocation2.getLatitude(), traceLocation2.getLongitude());
                            if (dM4237a2 <= 100.0d) {
                                d += dM4237a2;
                            }
                        }
                        traceLocation = traceLocation2;
                    }
                }
                Iterator<LatLng> it = c3941fc.f6646r.iterator();
                while (it.hasNext()) {
                    LatLng next = it.next();
                    if (next == null) {
                        it.remove();
                    } else {
                        if (latLng == null) {
                            c3941fc.f6644p.add(next);
                            it.remove();
                        } else {
                            Iterator<LatLng> it2 = it;
                            try {
                                dM4237a += m4237a(latLng.latitude, latLng.longitude, next.latitude, next.longitude);
                                if (dM4237a >= d) {
                                    break;
                                }
                                c3941fc = this;
                                c3941fc.f6644p.add(next);
                                it2.remove();
                                it = it2;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                        latLng = next;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m4237a(double d, double d2, double d3, double d4) {
        double d5 = d > d3 ? d - d3 : d3 - d;
        double d6 = d2 > d4 ? d2 - d4 : d4 - d2;
        return Math.sqrt((d5 * d5) + (d6 * d6));
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void stopTrace() {
        m4251b();
        m4252c();
    }

    /* JADX INFO: renamed from: b */
    public final void m4251b() {
        C3828aw c3828aw = this.f6637i;
        if (c3828aw != null) {
            c3828aw.deactivate();
            this.f6637i = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4252c() {
        this.f6647s.clear();
        this.f6648t.clear();
        List<TraceLocation> list = this.f6638j;
        if (list != null) {
            synchronized (list) {
                try {
                    List<TraceLocation> list2 = this.f6638j;
                    if (list2 != null) {
                        list2.clear();
                    }
                    this.f6640l = 0;
                    this.f6639k = 0;
                    this.f6641m = 0L;
                    this.f6643o = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public final void destroy() {
        try {
            stopTrace();
            C4047ja c4047ja = this.f6632d;
            if (c4047ja != null) {
                c4047ja.m5161e();
                this.f6632d = null;
            }
            C4047ja c4047ja2 = this.f6633e;
            if (c4047ja2 != null) {
                c4047ja2.m5161e();
                this.f6633e = null;
            }
            this.f6638j = null;
            this.f6636h = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f6630b = null;
        this.f6631c = null;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fc$b */
    /* JADX INFO: compiled from: TraceManager.java */
    public class b implements TraceListener {

        /* JADX INFO: renamed from: b */
        public final List<TraceLocation> f6659b;

        @Override // com.amap.api.trace.TraceListener
        public final void onTraceProcessing(int i, int i2, List<LatLng> list) {
        }

        public b(List<TraceLocation> list) {
            this.f6659b = list;
        }

        @Override // com.amap.api.trace.TraceListener
        public final void onRequestFailed(int i, String str) {
            ArrayList arrayList = new ArrayList();
            if (C3941fc.this.f6646r != null) {
                arrayList.addAll(C3941fc.this.f6646r);
            }
            List<TraceLocation> list = this.f6659b;
            if (list != null) {
                int size = list.size();
                if (this.f6659b.size() > C3941fc.this.f6635g) {
                    for (int i2 = size - C3941fc.this.f6635g; i2 < size; i2++) {
                        TraceLocation traceLocation = this.f6659b.get(i2);
                        if (traceLocation != null) {
                            arrayList.add(new LatLng(traceLocation.getLatitude(), traceLocation.getLongitude()));
                        }
                    }
                }
            }
            m4255a(i, arrayList);
        }

        @Override // com.amap.api.trace.TraceListener
        public final void onFinished(int i, List<LatLng> list, int i2, int i3) {
            m4255a(i, list);
        }

        /* JADX INFO: renamed from: a */
        public final void m4255a(int i, List<LatLng> list) {
            try {
                synchronized (C3941fc.this.f6646r) {
                    C3941fc.this.f6646r.clear();
                    C3941fc.this.f6646r.addAll(list);
                }
                C3941fc.this.f6645q.clear();
                if (i == 0) {
                    C3941fc.this.f6645q.addAll(C3941fc.this.f6646r);
                } else {
                    C3941fc.this.f6645q.addAll(C3941fc.this.f6644p);
                    C3941fc.this.f6645q.addAll(C3941fc.this.f6646r);
                }
                C3941fc.this.f6636h.onTraceStatus(C3941fc.this.f6638j, C3941fc.this.f6645q, LBSTraceClient.TRACE_SUCCESS);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fc$a */
    /* JADX INFO: compiled from: TraceManager.java */
    public class a extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: c */
        public int f6651c;

        /* JADX INFO: renamed from: d */
        public int f6652d;

        /* JADX INFO: renamed from: e */
        public List<TraceLocation> f6653e;

        /* JADX INFO: renamed from: h */
        public TraceListener f6655h;

        /* JADX INFO: renamed from: b */
        public List<TraceLocation> f6650b = new ArrayList();

        /* JADX INFO: renamed from: g */
        public String f6654g = C3900dp.m3878a();

        public a(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
            this.f6651c = i2;
            this.f6652d = i;
            this.f6653e = list;
            this.f6655h = traceListener;
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            try {
                C3941fc.this.f6642n.m4256a(this.f6655h);
                int iM4254a = m4254a();
                List<TraceLocation> list = this.f6653e;
                if (list != null && list.size() >= 2) {
                    Iterator<TraceLocation> it = this.f6653e.iterator();
                    while (it.hasNext()) {
                        TraceLocation traceLocationCopy = it.next().copy();
                        if (traceLocationCopy != null && traceLocationCopy.getLatitude() > 0.0d && traceLocationCopy.getLongitude() > 0.0d) {
                            this.f6650b.add(traceLocationCopy);
                        }
                    }
                    int size = (this.f6650b.size() - 2) / 500;
                    C3942fd.m4257a().m4260a(this.f6654g, this.f6652d, size, iM4254a);
                    int i = 0;
                    int size2 = 500;
                    while (i <= size) {
                        if (i == size) {
                            size2 = this.f6650b.size();
                        }
                        int i2 = size2;
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < i2; i3++) {
                            TraceLocation traceLocationRemove = this.f6650b.remove(0);
                            if (traceLocationRemove != null) {
                                int i4 = this.f6651c;
                                if (i4 != 1) {
                                    if (i4 == 3) {
                                        C3941fc.this.f6631c.from(CoordinateConverter.CoordType.BAIDU);
                                    } else if (i4 == 2) {
                                        C3941fc.this.f6631c.from(CoordinateConverter.CoordType.GPS);
                                    }
                                    C3941fc.this.f6631c.coord(new LatLng(traceLocationRemove.getLatitude(), traceLocationRemove.getLongitude()));
                                    LatLng latLngConvert = C3941fc.this.f6631c.convert();
                                    if (latLngConvert != null) {
                                        traceLocationRemove.setLatitude(latLngConvert.latitude);
                                        traceLocationRemove.setLongitude(latLngConvert.longitude);
                                    }
                                }
                                arrayList.add(traceLocationRemove);
                            }
                        }
                        if (arrayList.size() >= 2 && arrayList.size() <= 500) {
                            final RunnableC3940fb runnableC3940fb = new RunnableC3940fb(C3941fc.this.f6630b, C3941fc.this.f6642n, arrayList, this.f6654g, this.f6652d, i);
                            C3941fc.this.f6633e.m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fc.a.1
                                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                                public final void runTask() {
                                    runnableC3940fb.run();
                                }
                            });
                            i++;
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        size2 = i2;
                    }
                    return;
                }
                C3942fd.m4257a();
                C3942fd.m4258a(C3941fc.this.f6642n, this.f6652d, LBSTraceClient.MIN_GRASP_POINT_ERROR);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m4254a() {
            List<TraceLocation> list = this.f6653e;
            int iM4253a = 0;
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (TraceLocation traceLocation : this.f6653e) {
                    if (traceLocation != null) {
                        if (traceLocation.getSpeed() < 0.01d) {
                            arrayList.add(traceLocation);
                        } else {
                            iM4253a += m4253a(arrayList);
                            arrayList.clear();
                        }
                    }
                }
            }
            return iM4253a;
        }

        /* JADX INFO: renamed from: a */
        public static int m4253a(List<TraceLocation> list) {
            int size = list.size();
            if (size <= 1) {
                return 0;
            }
            TraceLocation traceLocation = list.get(0);
            TraceLocation traceLocation2 = list.get(size - 1);
            if (traceLocation == null || traceLocation2 == null) {
                return 0;
            }
            return (int) ((traceLocation2.getTime() - traceLocation.getTime()) / 1000);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fc$c */
    /* JADX INFO: compiled from: TraceManager.java */
    public static class c extends Handler {

        /* JADX INFO: renamed from: a */
        public TraceListener f6660a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final void m4256a(TraceListener traceListener) {
            this.f6660a = traceListener;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Bundle data;
            try {
                if (this.f6660a == null || (data = message.getData()) == null) {
                    return;
                }
                int i = data.getInt("lineID");
                switch (message.what) {
                    case 100:
                        this.f6660a.onTraceProcessing(i, message.arg1, (List) message.obj);
                        break;
                    case 101:
                        this.f6660a.onFinished(i, (List) message.obj, message.arg1, message.arg2);
                        break;
                    case 102:
                        this.f6660a.onRequestFailed(i, (String) message.obj);
                        break;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
