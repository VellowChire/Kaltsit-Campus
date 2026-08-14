package com.ubix.ssp.open;

import android.text.TextUtils;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UBiXAdPrivacyManager {

    /* JADX INFO: renamed from: a */
    private int f73690a;

    /* JADX INFO: renamed from: b */
    private int f73691b;

    /* JADX INFO: renamed from: c */
    private boolean f73692c;

    /* JADX INFO: renamed from: d */
    private boolean f73693d;

    /* JADX INFO: renamed from: e */
    private boolean f73694e;

    /* JADX INFO: renamed from: f */
    private boolean f73695f;

    /* JADX INFO: renamed from: g */
    private boolean f73696g;

    /* JADX INFO: renamed from: h */
    private boolean f73697h;

    /* JADX INFO: renamed from: i */
    private boolean f73698i;

    /* JADX INFO: renamed from: j */
    private boolean f73699j;

    /* JADX INFO: renamed from: k */
    private String f73700k;

    /* JADX INFO: renamed from: l */
    private String f73701l;

    /* JADX INFO: renamed from: m */
    private Location f73702m;

    /* JADX INFO: renamed from: n */
    private String f73703n;

    /* JADX INFO: renamed from: o */
    private String f73704o;

    /* JADX INFO: renamed from: p */
    private List<String> f73705p;

    /* JADX INFO: renamed from: q */
    private int f73706q;

    public static class Builder {

        /* JADX INFO: renamed from: p */
        private List<String> f73722p;

        /* JADX INFO: renamed from: a */
        private int f73707a = 0;

        /* JADX INFO: renamed from: b */
        private int f73708b = 0;

        /* JADX INFO: renamed from: c */
        private boolean f73709c = true;

        /* JADX INFO: renamed from: d */
        private boolean f73710d = true;

        /* JADX INFO: renamed from: e */
        private boolean f73711e = true;

        /* JADX INFO: renamed from: f */
        private boolean f73712f = true;

        /* JADX INFO: renamed from: g */
        private boolean f73713g = true;

        /* JADX INFO: renamed from: h */
        private boolean f73714h = true;

        /* JADX INFO: renamed from: i */
        private boolean f73715i = true;

        /* JADX INFO: renamed from: j */
        private boolean f73716j = true;

        /* JADX INFO: renamed from: k */
        private String f73717k = "";

        /* JADX INFO: renamed from: l */
        private String f73718l = "";

        /* JADX INFO: renamed from: m */
        private Location f73719m = new Location(0.0d, 0.0d);

        /* JADX INFO: renamed from: n */
        private String f73720n = "";

        /* JADX INFO: renamed from: o */
        private String f73721o = "";

        /* JADX INFO: renamed from: q */
        private int f73723q = -1;

        public UBiXAdPrivacyManager build() {
            UBiXAdPrivacyManager uBiXAdPrivacyManager = new UBiXAdPrivacyManager();
            uBiXAdPrivacyManager.f73697h = this.f73713g;
            uBiXAdPrivacyManager.f73691b = this.f73707a;
            uBiXAdPrivacyManager.f73690a = this.f73708b;
            uBiXAdPrivacyManager.f73692c = this.f73709c;
            uBiXAdPrivacyManager.f73693d = this.f73710d;
            uBiXAdPrivacyManager.f73696g = this.f73711e;
            uBiXAdPrivacyManager.f73695f = this.f73712f;
            uBiXAdPrivacyManager.f73694e = this.f73714h;
            uBiXAdPrivacyManager.f73698i = this.f73715i;
            uBiXAdPrivacyManager.f73699j = this.f73716j;
            uBiXAdPrivacyManager.f73700k = this.f73717k;
            uBiXAdPrivacyManager.f73701l = this.f73718l;
            uBiXAdPrivacyManager.f73703n = this.f73720n;
            uBiXAdPrivacyManager.f73704o = this.f73721o;
            uBiXAdPrivacyManager.f73705p = this.f73722p;
            uBiXAdPrivacyManager.f73702m = this.f73719m;
            uBiXAdPrivacyManager.f73706q = this.f73723q;
            return uBiXAdPrivacyManager;
        }

        public Builder setAndroidId(String str) {
            this.f73720n = str;
            return this;
        }

        public Builder setAppList(List<String> list) {
            this.f73722p = list;
            return this;
        }

        public Builder setCanGetAppList(boolean z) {
            this.f73711e = z;
            return this;
        }

        public Builder setCanUseAndroidId(boolean z) {
            this.f73713g = z;
            return this;
        }

        public Builder setCanUseLocation(boolean z) {
            this.f73709c = z;
            return this;
        }

        public Builder setCanUseMacAddress(boolean z) {
            this.f73712f = z;
            return this;
        }

        public Builder setCanUseOaid(boolean z) {
            this.f73715i = z;
            return this;
        }

        public Builder setCanUsePhoneState(boolean z) {
            this.f73716j = z;
            return this;
        }

        public Builder setCanUseWifiState(boolean z) {
            this.f73710d = z;
            return this;
        }

        public Builder setCanUseWriteExternal(boolean z) {
            this.f73714h = z;
            return this;
        }

        public Builder setDevImei(String str) {
            this.f73718l = str;
            return this;
        }

        public Builder setDevOaid(String str) {
            this.f73717k = str;
            this.f73723q = 1;
            return this;
        }

        public Builder setLocation(double d, double d2) {
            this.f73719m = new Location(d, d2);
            return this;
        }

        public Builder setMacAddress(String str) {
            this.f73721o = str;
            return this;
        }

        public Builder setPersonalizedState(int i) {
            this.f73707a = i != 0 ? 1 : 0;
            return this;
        }

        public Builder setProgrammaticRecommendState(boolean z) {
            this.f73708b = z ? 0 : 1;
            return this;
        }
    }

    public static class Location {

        /* JADX INFO: renamed from: a */
        private double f73724a;

        /* JADX INFO: renamed from: b */
        private double f73725b;

        public Location(double d, double d2) {
            this.f73724a = d;
            this.f73725b = d2;
        }

        public double getLatitude() {
            return this.f73725b;
        }

        public double getLongitude() {
            return this.f73724a;
        }
    }

    private UBiXAdPrivacyManager() {
        this.f73690a = 0;
        this.f73691b = 0;
        this.f73692c = true;
        this.f73693d = true;
        this.f73694e = true;
        this.f73695f = true;
        this.f73696g = true;
        this.f73697h = true;
        this.f73698i = true;
        this.f73699j = true;
        this.f73700k = "";
        this.f73701l = "";
        this.f73702m = new Location(0.0d, 0.0d);
        this.f73703n = "";
        this.f73704o = "";
        this.f73706q = -1;
    }

    public String getAndroidId() {
        return this.f73703n;
    }

    public List<String> getAppList() {
        return this.f73705p;
    }

    public String getImei() {
        return this.f73701l;
    }

    public double[] getLocation() {
        Location location = this.f73702m;
        return location != null ? new double[]{location.f73724a, this.f73702m.f73725b} : new double[]{0.0d, 0.0d};
    }

    public String getMacAddr() {
        return this.f73704o;
    }

    public String getOaid() {
        if (this.f73706q != 0) {
            this.f73706q = 0;
            Log.w("UBiXWarn", !TextUtils.isEmpty(this.f73700k) ? "不允许获取OAID，请保持传入OAID的正确性" : "本次初始化未获取到OAID，将严重影响变现效果。建议允许自主获取OAID");
        }
        return this.f73700k;
    }

    public int getPersonalizedState() {
        return this.f73691b;
    }

    public int getProgrammaticRecommendState() {
        return this.f73690a;
    }

    public boolean isCanGetAppList() {
        return this.f73696g;
    }

    public boolean isCanUseAndroidId() {
        return this.f73697h;
    }

    public boolean isCanUseLocation() {
        return this.f73692c;
    }

    public boolean isCanUseMacAddress() {
        return this.f73695f;
    }

    public boolean isCanUseOaid() {
        return this.f73698i;
    }

    public boolean isCanUsePhoneState() {
        return this.f73699j;
    }

    public boolean isCanUseWifiStatus() {
        return this.f73693d;
    }

    public boolean isCanUseWriteExternal() {
        return this.f73694e;
    }

    public boolean isTrustOaid() {
        return this.f73706q != 1;
    }
}
