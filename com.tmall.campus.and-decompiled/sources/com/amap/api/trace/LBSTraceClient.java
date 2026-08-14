package com.amap.api.trace;

import android.content.Context;
import com.amap.api.col.p0933l.C3908dx;
import com.amap.api.col.p0933l.C3941fc;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C3954fp;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LBSTraceClient {
    public static final String LOCATE_TIMEOUT_ERROR = "定位超时";
    public static final String MIN_GRASP_POINT_ERROR = "轨迹点太少或距离太近,轨迹纠偏失败";
    public static final String TRACE_SUCCESS = "纠偏成功";
    public static final int TYPE_AMAP = 1;
    public static final int TYPE_BAIDU = 3;
    public static final int TYPE_GPS = 2;

    /* JADX INFO: renamed from: a */
    private static LBSTraceBase f10133a;

    /* JADX INFO: renamed from: b */
    private static volatile LBSTraceClient f10134b;

    public LBSTraceClient(Context context) throws Exception {
        m7148a(context);
    }

    private LBSTraceClient() {
    }

    public static LBSTraceClient getInstance(Context context) throws Exception {
        if (f10134b == null) {
            synchronized (LBSTraceClient.class) {
                try {
                    if (f10134b == null) {
                        m7148a(context);
                        f10134b = new LBSTraceClient();
                    }
                } finally {
                }
            }
        }
        return f10134b;
    }

    /* JADX INFO: renamed from: a */
    private static void m7148a(Context context) throws Exception {
        C3954fp c3954fpM4472a = C3953fo.m4472a(context, C3908dx.m3941a());
        if (c3954fpM4472a.f6884a != C3953fo.c.SuccessCode) {
            throw new Exception(c3954fpM4472a.f6885b);
        }
        if (context != null) {
            f10133a = new C3941fc(context.getApplicationContext());
        }
    }

    public void queryProcessedTrace(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
        LBSTraceBase lBSTraceBase = f10133a;
        if (lBSTraceBase != null) {
            lBSTraceBase.queryProcessedTrace(i, list, i2, traceListener);
        }
    }

    public void startTrace(TraceStatusListener traceStatusListener) {
        LBSTraceBase lBSTraceBase = f10133a;
        if (lBSTraceBase != null) {
            lBSTraceBase.startTrace(traceStatusListener);
        }
    }

    public void stopTrace() {
        LBSTraceBase lBSTraceBase = f10133a;
        if (lBSTraceBase != null) {
            lBSTraceBase.stopTrace();
        }
    }

    public void destroy() {
        LBSTraceBase lBSTraceBase = f10133a;
        if (lBSTraceBase != null) {
            lBSTraceBase.destroy();
            m7147a();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7147a() {
        f10133a = null;
        f10134b = null;
    }
}
