package com.meishu.sdk.core.utils;

import com.meishu.sdk.activity.C15897a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class PackageBean implements Serializable {

    /* JADX INFO: renamed from: ad */
    private AdBean f60070ad;
    private AppBean app;
    private DClick dclk;
    private List<String> defImages;
    private List<DpFlagBean> dpflag;
    private int due;
    private Integer fieldExport;
    private HappyBean happy;
    private List<String> jbUrlPrefixes;
    private int noldp;
    private int olp;
    private long shakeTimeout;
    private SplashBean sty;
    private int syncSave;
    private int useBrowser;
    private String ver;
    private int verbosity;
    public List<String> webviewBlackSchemes;
    public HashMap<String, Integer> webviewLimitedSchemes;
    public int dpstay = 2;
    private int useHttps = 3;

    public static class AdBean {
        private int crdpf;
        private FeedConfigBean feed;
        private RewardConfigBean reward;
        private SplashConfigBean splash;

        public int getCrdpf() {
            return this.crdpf;
        }

        public FeedConfigBean getFeed() {
            return this.feed;
        }

        public RewardConfigBean getReward() {
            return this.reward;
        }

        public SplashConfigBean getSplash() {
            return this.splash;
        }

        public void setSplash(SplashConfigBean splashConfigBean) {
            this.splash = splashConfigBean;
        }
    }

    public static class AppBean implements Serializable {

        /* JADX INFO: renamed from: a */
        private Integer f60071a;

        /* JADX INFO: renamed from: b */
        private Integer f60072b;

        /* JADX INFO: renamed from: c */
        private Integer f60073c;

        /* JADX INFO: renamed from: d */
        private Integer f60074d;

        /* JADX INFO: renamed from: e */
        private Integer f60075e;
        private List<PackBean> others;
        private List<PackBean> required;
        private Integer ttl;
        private String url;

        public static class PackBean implements Serializable {
            private String app_package;
            private long expirationTime;

            /* JADX INFO: renamed from: id */
            private String f60076id;
            private boolean isInstalled;
            private long lastCheckTime;

            public String getApp_package() {
                return this.app_package;
            }

            public long getExpirationTime() {
                return this.expirationTime;
            }

            public String getId() {
                return this.f60076id;
            }

            public boolean getInstalled() {
                return this.isInstalled;
            }

            public long getLastCheckTime() {
                return this.lastCheckTime;
            }

            public void setApp_package(String str) {
                this.app_package = str;
            }

            public void setExpirationTime(long j) {
                this.expirationTime = j;
            }

            public void setId(String str) {
                this.f60076id = str;
            }

            public void setInstalled(boolean z) {
                this.isInstalled = z;
            }

            public void setLastCheckTime(long j) {
                this.lastCheckTime = j;
            }
        }

        public Integer getA() {
            return this.f60071a;
        }

        public Integer getB() {
            return this.f60072b;
        }

        public Integer getC() {
            return this.f60073c;
        }

        public Integer getD() {
            return this.f60074d;
        }

        public Integer getE() {
            return this.f60075e;
        }

        public List<PackBean> getOthers() {
            return this.others;
        }

        public List<PackBean> getRequired() {
            return this.required;
        }

        public Integer getTtl() {
            return this.ttl;
        }

        public String getUrl() {
            return this.url;
        }

        public void setA(Integer num) {
            this.f60071a = num;
        }

        public void setB(Integer num) {
            this.f60072b = num;
        }

        public void setC(Integer num) {
            this.f60073c = num;
        }

        public void setD(Integer num) {
            this.f60074d = num;
        }

        public void setE(Integer num) {
            this.f60075e = num;
        }

        public void setOthers(List<PackBean> list) {
            this.others = list;
        }

        public void setRequired(List<PackBean> list) {
            this.required = list;
        }

        public void setTtl(Integer num) {
            this.ttl = num;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public static class DClick implements Serializable {
        private int status;

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public String toString() {
            StringBuilder sbM71655a = C15897a.m71655a("DClick{status=");
            sbM71655a.append(this.status);
            sbM71655a.append(DinamicTokenizer.TokenRBR);
            return sbM71655a.toString();
        }
    }

    public static class DpFlagBean implements Serializable {
        private List<String> flag;
        private String scheme;

        public List<String> getFlag() {
            return this.flag;
        }

        public String getScheme() {
            return this.scheme;
        }

        public void setFlag(List<String> list) {
            this.flag = list;
        }

        public void setScheme(String str) {
            this.scheme = str;
        }
    }

    public static class FeedConfigBean {
        private int norlsc;
        private int useOldStyle;

        public int getNorlsc() {
            return this.norlsc;
        }

        public int getUseOldStyle() {
            return this.useOldStyle;
        }
    }

    public static class HappyBean {

        /* JADX INFO: renamed from: i */
        private int f60077i;

        /* JADX INFO: renamed from: k */
        private List<String> f60078k;
        private long lastTime;

        /* JADX INFO: renamed from: r */
        private Map<String, Integer> f60079r;

        /* JADX INFO: renamed from: x */
        private int f60080x;

        public int getI() {
            return this.f60077i;
        }

        public List<String> getK() {
            return this.f60078k;
        }

        public long getLastTime() {
            return this.lastTime;
        }

        public Map<String, Integer> getR() {
            return this.f60079r;
        }

        public int getX() {
            return this.f60080x;
        }

        public void setI(int i) {
            this.f60077i = i;
        }

        public void setK(List<String> list) {
            this.f60078k = list;
        }

        public void setLastTime(long j) {
            this.lastTime = j;
        }

        public void setR(Map<String, Integer> map) {
            this.f60079r = map;
        }

        public void setX(int i) {
            this.f60080x = i;
        }
    }

    public static class RewardConfigBean {

        /* JADX INFO: renamed from: ar */
        private int f60081ar;

        public int getAr() {
            return this.f60081ar;
        }
    }

    public static class SplashBean implements Serializable {

        /* JADX INFO: renamed from: v */
        private int f60082v;

        public int getV() {
            return this.f60082v;
        }

        public void setV(int i) {
            this.f60082v = i;
        }
    }

    public static class SplashConfigBean {

        /* JADX INFO: renamed from: ar */
        private int f60083ar;

        /* JADX INFO: renamed from: ic */
        private int f60084ic;
        private int nie;
        private int videoCacheTime;

        /* JADX INFO: renamed from: to */
        private int f60086to = -1;

        /* JADX INFO: renamed from: rs */
        private int f60085rs = 1;
        private int wwtt = 0;

        public int getAr() {
            return this.f60083ar;
        }

        public int getIc() {
            return this.f60084ic;
        }

        public int getNie() {
            return this.nie;
        }

        public int getRs() {
            return this.f60085rs;
        }

        public int getTo() {
            return this.f60086to;
        }

        public int getVideoCacheTime() {
            return this.videoCacheTime;
        }

        public int getWwtt() {
            return this.wwtt;
        }

        public void setAr(int i) {
            this.f60083ar = i;
        }

        public void setRs(int i) {
            this.f60085rs = i;
        }

        public void setTo(int i) {
            this.f60086to = i;
        }

        public void setVideoCacheTime(int i) {
            this.videoCacheTime = i;
        }

        public void setWwtt(int i) {
            this.wwtt = i;
        }
    }

    public AdBean getAd() {
        return this.f60070ad;
    }

    public AppBean getApp() {
        return this.app;
    }

    public DClick getDclk() {
        return this.dclk;
    }

    public List<String> getDefImages() {
        return this.defImages;
    }

    public List<DpFlagBean> getDpflag() {
        return this.dpflag;
    }

    public int getDpstay() {
        return this.dpstay;
    }

    public int getDue() {
        return this.due;
    }

    public Integer getFieldExport() {
        return this.fieldExport;
    }

    public HappyBean getHappy() {
        return this.happy;
    }

    public List<String> getJbUrlPrefixes() {
        return this.jbUrlPrefixes;
    }

    public int getNoldp() {
        return this.noldp;
    }

    public int getOlp() {
        return this.olp;
    }

    public long getShakeTimeout() {
        return this.shakeTimeout;
    }

    public SplashBean getSty() {
        return this.sty;
    }

    public int getSyncSave() {
        return this.syncSave;
    }

    public int getUseBrowser() {
        return this.useBrowser;
    }

    public int getUseHttps() {
        return this.useHttps;
    }

    public String getVer() {
        return this.ver;
    }

    public int getVerbosity() {
        return this.verbosity;
    }

    public List<String> getWebviewBlackSchemes() {
        return this.webviewBlackSchemes;
    }

    public HashMap<String, Integer> getWebviewLimitedSchemes() {
        return this.webviewLimitedSchemes;
    }

    public void setAd(AdBean adBean) {
        this.f60070ad = adBean;
    }

    public void setApp(AppBean appBean) {
        this.app = appBean;
    }

    public void setDclk(DClick dClick) {
        this.dclk = dClick;
    }

    public void setDefImages(List<String> list) {
        this.defImages = list;
    }

    public void setDpflag(List<DpFlagBean> list) {
        this.dpflag = list;
    }

    public void setDpstay(int i) {
        this.dpstay = i;
    }

    public void setDue(int i) {
        this.due = i;
    }

    public void setFieldExport(Integer num) {
        this.fieldExport = num;
    }

    public void setHappy(HappyBean happyBean) {
        this.happy = happyBean;
    }

    public void setOlp(int i) {
        this.olp = i;
    }

    public void setShakeTimeout(long j) {
        this.shakeTimeout = j;
    }

    public void setSty(SplashBean splashBean) {
        this.sty = splashBean;
    }

    public void setSyncSave(int i) {
        this.syncSave = i;
    }

    public void setUseBrowser(int i) {
        this.useBrowser = i;
    }

    public void setUseHttps(int i) {
        this.useHttps = i;
    }

    public void setVer(String str) {
        this.ver = str;
    }

    public void setVerbosity(int i) {
        this.verbosity = i;
    }

    public void setWebviewBlackSchemes(List<String> list) {
        this.webviewBlackSchemes = list;
    }

    public void setWebviewLimitedSchemes(HashMap<String, Integer> map) {
        this.webviewLimitedSchemes = map;
    }
}
