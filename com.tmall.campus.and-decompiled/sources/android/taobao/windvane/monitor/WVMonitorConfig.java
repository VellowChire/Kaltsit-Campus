package android.taobao.windvane.monitor;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitorConfig {

    /* JADX INFO: renamed from: v */
    public String f14v = "0";
    public StatRule stat = new StatRule();
    public boolean isErrorBlacklist = true;
    public List<ErrorRule> errorRule = new ArrayList();
    public double perfCheckSampleRate = 0.0d;
    public String perfCheckURL = "";

    public class ErrorRule {
        public String code;
        public String msg;
        public Pattern msgPattern;
        public String url;
        public Pattern urlPattern;
    }

    public class StatRule {
        public int resSample;
        public long onLoad = 0;
        public long onDomLoad = 0;
        public long resTime = 0;
        public boolean netstat = false;

        public StatRule() {
        }
    }
}
