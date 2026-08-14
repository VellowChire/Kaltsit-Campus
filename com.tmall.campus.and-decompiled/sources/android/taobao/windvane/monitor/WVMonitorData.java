package android.taobao.windvane.monitor;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitorData {
    public String url;
    public boolean isInit = false;
    public long startTime = 0;
    public long init = 0;
    public String performanceInfo = "";
    public int wvAppMonitor = 1;
    public stat stat = new stat();
    public extra args = new extra();
    public String protocolType = "";

    public String[] toJsonStringDict() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("fromType=" + this.stat.fromType);
        if (!TextUtils.isEmpty(this.stat.appSeq)) {
            arrayList.add("PackageApp-Seq=" + this.stat.appSeq);
            arrayList.add("PackageApp-Version=" + this.stat.packageAppVersion);
            arrayList.add("PackageApp-Name=" + this.stat.packageAppName);
        }
        if (this.stat.onDomLoad > 0) {
            arrayList.add("domLoad=" + this.stat.onDomLoad);
        }
        if (((int) Math.ceil((Math.random() * 100.0d) + 0.5d)) <= WVMonitorConfigManager.getInstance().config.stat.resSample && !this.args.resStat.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, resStat> entry : this.args.resStat.entrySet()) {
                if (entry.getValue().end - entry.getValue().start >= WVMonitorConfigManager.getInstance().config.stat.resTime) {
                    Map<String, String> utMap = entry.getValue().toUtMap();
                    utMap.put("url", entry.getKey());
                    jSONArray.put(new JSONObject((Map<?, ?>) utMap));
                }
            }
            arrayList.add("resStat=" + jSONArray.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static resStat createNewResStatInstance() {
        return new resStat();
    }

    public class stat {
        public long onLoad = 0;
        public long onDomLoad = 0;
        public int finish = 0;
        public int fromType = 1;
        public long firstByteTime = 0;
        public String packageAppVersion = "";
        public String packageAppName = "";
        public String appSeq = "";
        public long matchCost = -1;
        public int verifyError = 0;
        public long verifyResTime = 0;
        public long verifyTime = 0;
        public long allVerifyTime = 0;
        public int verifyCacheSize = 0;

        public stat() {
        }
    }

    public static class resStat {
        public long end;
        public int fromType;
        public long start;
        public int statusCode;
        public String via;
        public int verifyError = 0;
        public long verifyResTime = 0;
        public long verifyTime = 0;
        public long tcpTime = 0;
        public String protocolType = "";

        public Map<String, String> toUtMap() {
            HashMap map = new HashMap();
            int i = this.statusCode;
            if (i > 0) {
                map.put("statusCode", String.valueOf(i));
            }
            String str = this.via;
            if (str != null) {
                map.put("via", str);
            }
            long j = this.start;
            if (j > 0) {
                map.put("start", String.valueOf(j));
            }
            long j2 = this.end;
            if (j2 > 0) {
                map.put("end", String.valueOf(j2));
            }
            map.put("fromType", String.valueOf(this.fromType));
            map.put("protocolType", this.protocolType);
            map.put("tcpTime", String.valueOf(this.tcpTime));
            map.put("verifyError", String.valueOf(this.verifyError));
            map.put("verifyResTime", String.valueOf(this.verifyResTime));
            map.put("verifyTime", String.valueOf(this.verifyTime));
            return map;
        }
    }

    public class extra {
        public int statusCode;
        public String via;
        public Map<String, Long> selfDefine = new ConcurrentHashMap();
        public Map<String, resStat> resStat = new ConcurrentHashMap();

        public extra() {
        }
    }
}
