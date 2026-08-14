package android.taobao.windvane.config;

/* JADX INFO: loaded from: classes.dex */
public class UCHASettings {
    public boolean debug;
    public String appid = "";
    public String appSecret = "";
    public int logUploadMode = 0;
    public int configUpdateMode = 0;

    public static class ConfigRate {
        public boolean u4CollectUrlQuery = true;
        public boolean u4CollectUrlRef = true;
        public int u4BkpgSamplingRate = 100;
        public int u4T1t3detailSamplingRate = 30;
        public int u4ResloadfailSamplingRate = 10;
        public int u4XhrSamplingRate = 1;
        public int u4JserrSamplingRate = 100;
        public double u4HarSamplingRate = 0.01d;
        public int u4InteractionJsErrorSamplingRate = 100;
        public int u4WebglErrorStateApiSamplingRate = 100;
        public float u4MapsGroupsSamplingRate = 1.0f;
        public int u4MapsGroupsTpuploadDefine = 20;
        public int u4MapsGroupsMaxScriptMemory = 100;
        public int u4MapsGroupsMaxGlMemory = 100;
        public int u4UcLargeAllocSize = 50;
    }
}
