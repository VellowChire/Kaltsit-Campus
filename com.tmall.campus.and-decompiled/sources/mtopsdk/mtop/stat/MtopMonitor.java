package mtopsdk.mtop.stat;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class MtopMonitor {
    private static volatile IMtopMonitor headerMonitor;
    private static volatile IMtopMonitor monitor;
    private static volatile ConcurrentHashMap<String, IMtopMonitor> responseHeaderMonitors = new ConcurrentHashMap<>();

    public static void addMtopMonitor(@NonNull IMtopMonitor iMtopMonitor) {
        monitor = new Proxy(iMtopMonitor);
    }

    public static void addHeaderMonitor(@NonNull IMtopMonitor iMtopMonitor) {
        headerMonitor = new Proxy(iMtopMonitor);
    }

    public static void addResponseHeaderMonitor(String str, IMtopMonitor iMtopMonitor) {
        if (responseHeaderMonitors != null) {
            responseHeaderMonitors.put(str, new Proxy(iMtopMonitor));
        }
    }

    public static void removeResponseHeaderMonitor(String str) {
        if (responseHeaderMonitors != null) {
            responseHeaderMonitors.remove(str);
        }
    }

    public static IMtopMonitor getInstance() {
        return monitor;
    }

    public static IMtopMonitor getHeaderMonitor() {
        return headerMonitor;
    }

    public static ConcurrentHashMap<String, IMtopMonitor> getResponseHeaderMonitors() {
        return responseHeaderMonitors;
    }

    public static class Proxy implements IMtopMonitor {
        IMtopMonitor mtopMonitor;

        public Proxy(IMtopMonitor iMtopMonitor) {
            this.mtopMonitor = iMtopMonitor;
        }

        @Override // mtopsdk.mtop.stat.IMtopMonitor
        public void onCommit(String str, HashMap<String, String> map) {
            IMtopMonitor iMtopMonitor = this.mtopMonitor;
            if (iMtopMonitor != null) {
                iMtopMonitor.onCommit(str, map);
            }
        }
    }
}
