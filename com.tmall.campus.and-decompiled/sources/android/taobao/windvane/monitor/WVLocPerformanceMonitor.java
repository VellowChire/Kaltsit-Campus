package android.taobao.windvane.monitor;

import android.content.Context;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes.dex */
public class WVLocPerformanceMonitor implements WVEventListener {
    public static String TAG = "WVLocPerformanceMonitor";
    public static WVLocPerformanceMonitor instance = null;
    public static boolean isOpenLocPerformanceMonitor = false;
    public HashMap<String, Object> monitorData;
    public float cpu_app = 0.0f;
    public float mem_app = 0.0f;
    public float cpu_webview = 0.0f;
    public float mem_webview = 0.0f;
    public long time_webview_start = 0;
    public long time_webview = 0;
    public float cpu_loadurl = 0.0f;
    public float mem_loadurl = 0.0f;
    public long time_load_start = 0;
    public long time_load = 0;
    public boolean isInit = false;

    public static WVLocPerformanceMonitor getInstance() {
        if (instance == null) {
            synchronized (WVLocPerformanceMonitor.class) {
                instance = new WVLocPerformanceMonitor();
            }
        }
        return instance;
    }

    public void setCpuAndMemery(Context context, int i) {
        if (!isOpenLocPerformanceMonitor()) {
            TaoLog.m17d(TAG, "非debug状态，不开启性能数据采集模式");
            return;
        }
        if (i == 1) {
            this.cpu_app = 0.0f;
            this.mem_app = 0.0f;
        } else if (i == 2) {
            this.cpu_webview = 0.0f;
            this.mem_webview = 0.0f;
        } else if (i == 3) {
            this.cpu_loadurl = 0.0f;
            this.mem_loadurl = 0.0f;
        }
        this.isInit = true;
    }

    public String toString() {
        if (this.isInit) {
            try {
                String jSONString = JSON.toJSONString(getInstance());
                TaoLog.m17d(TAG, ResponseProtocolType.DATA + jSONString);
                return jSONString;
            } catch (Exception e) {
                e.printStackTrace();
                TaoLog.m17d(TAG, "性能数据采集失败，json解析异常 json 解析异常：" + e.getMessage());
                return null;
            }
        }
        TaoLog.m17d(TAG, "性能数据未初始化");
        return null;
    }

    public HashMap<String, Object> getMonitorData() {
        return this.monitorData;
    }

    @Override // android.taobao.windvane.service.WVEventListener
    public WVEventResult onEvent(int i, WVEventContext wVEventContext, Object... objArr) {
        if (3009 == i) {
            setCpuAndMemery(GlobalConfig.context, 1);
            return null;
        }
        if (3008 == i) {
            this.time_webview_start = System.currentTimeMillis();
            return null;
        }
        if (3010 == i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.time_load_start = jCurrentTimeMillis;
            this.time_webview = jCurrentTimeMillis - this.time_webview_start;
            setCpuAndMemery(GlobalConfig.context, 2);
            return null;
        }
        if (1001 == i) {
            this.time_load_start = System.currentTimeMillis();
            return null;
        }
        if (1002 != i) {
            return null;
        }
        try {
            this.time_load = System.currentTimeMillis() - this.time_load_start;
            setCpuAndMemery(GlobalConfig.context, 3);
            IWVWebView iWVWebView = wVEventContext.webView;
            IWVWebView.JsbridgeHis.clear();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isOpenLocPerformanceMonitor() {
        return isOpenLocPerformanceMonitor;
    }

    public static void setOpenLocPerformanceMonitor(boolean z) {
        isOpenLocPerformanceMonitor = z;
    }
}
