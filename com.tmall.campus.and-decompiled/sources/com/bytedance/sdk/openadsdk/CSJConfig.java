package com.bytedance.sdk.openadsdk;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 1963})
public class CSJConfig implements AdConfig {

    /* JADX INFO: renamed from: a */
    private String f51985a;

    /* JADX INFO: renamed from: cz */
    private IMediationConfig f51986cz;

    /* JADX INFO: renamed from: dt */
    private String f51987dt;

    /* JADX INFO: renamed from: fo */
    private boolean f51988fo;

    /* JADX INFO: renamed from: g */
    private int[] f51989g;

    /* JADX INFO: renamed from: h */
    private int f51990h;

    /* JADX INFO: renamed from: i */
    private String f51991i;

    /* JADX INFO: renamed from: ju */
    private int f51992ju;

    /* JADX INFO: renamed from: l */
    private TTCustomController f51993l;

    /* JADX INFO: renamed from: lg */
    private int f51994lg;

    /* JADX INFO: renamed from: mj */
    private boolean f51995mj;

    /* JADX INFO: renamed from: qa */
    private boolean f51996qa;

    /* JADX INFO: renamed from: t */
    private boolean f51997t;

    /* JADX INFO: renamed from: vf */
    private String f51998vf;

    /* JADX INFO: renamed from: w */
    private int f51999w;

    /* JADX INFO: renamed from: y */
    private boolean f52000y;

    /* JADX INFO: renamed from: z */
    private Map<String, Object> f52001z;

    public CSJConfig(C11433vf c11433vf) {
        this.f51997t = false;
        this.f51999w = 0;
        this.f51995mj = true;
        this.f52000y = false;
        this.f51988fo = false;
        this.f51998vf = c11433vf.f52015vf;
        this.f51985a = c11433vf.f52002a;
        this.f51997t = c11433vf.f52014t;
        this.f51987dt = c11433vf.f52004dt;
        this.f51991i = c11433vf.f52008i;
        this.f51999w = c11433vf.f52016w;
        this.f51995mj = c11433vf.f52012mj;
        this.f52000y = c11433vf.f52017y;
        this.f51989g = c11433vf.f52006g;
        this.f51988fo = c11433vf.f52005fo;
        this.f51993l = c11433vf.f52018z;
        this.f51992ju = c11433vf.f52010l;
        this.f51994lg = c11433vf.f52007h;
        this.f51990h = c11433vf.f52009ju;
        this.f51996qa = c11433vf.f52011lg;
        this.f51986cz = c11433vf.f52013qa;
        this.f52001z = c11433vf.f52003cz;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Object getExtra(String str) {
        Map<String, Object> map = this.f52001z;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppId() {
        return this.f51998vf;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppName() {
        return this.f51985a;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isPaid() {
        return this.f51997t;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getKeywords() {
        return this.f51987dt;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getData() {
        return this.f51991i;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getTitleBarTheme() {
        return this.f51999w;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isAllowShowNotify() {
        return this.f51995mj;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isDebug() {
        return this.f52000y;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int[] getDirectDownloadNetworkType() {
        return this.f51989g;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isSupportMultiProcess() {
        return this.f51988fo;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public TTCustomController getCustomController() {
        return this.f51993l;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getPluginUpdateConfig() {
        return this.f51990h;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getAgeGroup() {
        return this.f51994lg;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getThemeStatus() {
        return this.f51992ju;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public IMediationConfig getMediationConfig() {
        return this.f51986cz;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isUseMediation() {
        return this.f51996qa;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Map<String, Object> getInitExtra() {
        return this.f52001z;
    }

    public void setAppId(String str) {
        this.f51998vf = str;
    }

    public void setAppName(String str) {
        this.f51985a = str;
    }

    public void setPaid(boolean z) {
        this.f51997t = z;
    }

    public void setKeywords(String str) {
        this.f51987dt = str;
    }

    public void setData(String str) {
        this.f51991i = str;
    }

    public void setTitleBarTheme(int i) {
        this.f51999w = i;
    }

    public void setAllowShowNotify(boolean z) {
        this.f51995mj = z;
    }

    public void setDebug(boolean z) {
        this.f52000y = z;
    }

    public void setDirectDownloadNetworkType(int... iArr) {
        this.f51989g = iArr;
    }

    public void setSupportMultiProcess(boolean z) {
        this.f51988fo = z;
    }

    public void setAgeGroup(int i) {
        this.f51994lg = i;
    }

    public void setThemeStatus(int i) {
        this.f51992ju = i;
    }

    public void setCustomController(TTCustomController tTCustomController) {
        this.f51993l = tTCustomController;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.CSJConfig$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, DXUtils.SCREEN_WIDTH})
    public static class C11433vf {

        /* JADX INFO: renamed from: a */
        private String f52002a;

        /* JADX INFO: renamed from: dt */
        private String f52004dt;

        /* JADX INFO: renamed from: g */
        private int[] f52006g;

        /* JADX INFO: renamed from: i */
        private String f52008i;

        /* JADX INFO: renamed from: l */
        private int f52010l;

        /* JADX INFO: renamed from: lg */
        private boolean f52011lg;

        /* JADX INFO: renamed from: qa */
        private IMediationConfig f52013qa;

        /* JADX INFO: renamed from: vf */
        private String f52015vf;

        /* JADX INFO: renamed from: z */
        private TTCustomController f52018z;

        /* JADX INFO: renamed from: t */
        private boolean f52014t = false;

        /* JADX INFO: renamed from: w */
        private int f52016w = 0;

        /* JADX INFO: renamed from: mj */
        private boolean f52012mj = true;

        /* JADX INFO: renamed from: y */
        private boolean f52017y = false;

        /* JADX INFO: renamed from: fo */
        private boolean f52005fo = false;

        /* JADX INFO: renamed from: ju */
        private int f52009ju = 2;

        /* JADX INFO: renamed from: h */
        private int f52007h = 0;

        /* JADX INFO: renamed from: cz */
        private Map<String, Object> f52003cz = null;

        /* JADX INFO: renamed from: vf */
        public C11433vf m55438vf(String str) {
            this.f52015vf = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C11433vf m55426a(String str) {
            this.f52002a = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55440vf(boolean z) {
            this.f52014t = z;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public C11433vf m55433t(String str) {
            this.f52004dt = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public C11433vf m55429dt(String str) {
            this.f52008i = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55435vf(int i) {
            this.f52016w = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C11433vf m55427a(boolean z) {
            this.f52012mj = z;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public C11433vf m55434t(boolean z) {
            this.f52017y = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55441vf(int... iArr) {
            this.f52006g = iArr;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public C11433vf m55430dt(boolean z) {
            this.f52005fo = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55436vf(TTCustomController tTCustomController) {
            this.f52018z = tTCustomController;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C11433vf m55425a(int i) {
            this.f52010l = i;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public C11433vf m55432t(int i) {
            this.f52009ju = i;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public C11433vf m55428dt(int i) {
            this.f52007h = i;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C11433vf m55431i(boolean z) {
            this.f52011lg = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55437vf(IMediationConfig iMediationConfig) {
            this.f52013qa = iMediationConfig;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C11433vf m55439vf(String str, Object obj) {
            if (this.f52003cz == null) {
                this.f52003cz = new HashMap();
            }
            this.f52003cz.put(str, obj);
            return this;
        }
    }
}
