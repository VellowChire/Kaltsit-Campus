package p007cj.mobile.p013jt.core;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiInitConfig {

    /* JADX INFO: renamed from: a */
    public final String f3513a;

    /* JADX INFO: renamed from: b */
    public final String f3514b;

    /* JADX INFO: renamed from: c */
    public final boolean f3515c;

    /* JADX INFO: renamed from: d */
    public final boolean f3516d;

    /* JADX INFO: renamed from: e */
    public final JuTuiPrivacyController f3517e;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public String f3518a;

        /* JADX INFO: renamed from: b */
        public boolean f3519b;

        /* JADX INFO: renamed from: c */
        public String f3520c;

        /* JADX INFO: renamed from: d */
        public boolean f3521d;

        /* JADX INFO: renamed from: e */
        public JuTuiPrivacyController f3522e;

        public JuTuiInitConfig build() {
            return new JuTuiInitConfig(this);
        }

        public Builder setAppId(String str) {
            this.f3518a = str;
            return this;
        }

        public Builder setEnable(boolean z) {
            this.f3519b = z;
            return this;
        }

        public Builder setNeedPersonalRecommend(boolean z) {
            this.f3521d = z;
            return this;
        }

        public Builder setPrivateController(JuTuiPrivacyController juTuiPrivacyController) {
            this.f3522e = juTuiPrivacyController;
            return this;
        }

        public Builder setToken(String str) {
            this.f3520c = str;
            return this;
        }
    }

    public JuTuiInitConfig(Builder builder) {
        this.f3513a = builder.f3518a;
        this.f3515c = builder.f3519b;
        this.f3514b = builder.f3520c;
        this.f3516d = builder.f3521d;
        this.f3517e = builder.f3522e;
    }

    public String getAppId() {
        return this.f3513a;
    }

    public JuTuiPrivacyController getPrivateController() {
        return this.f3517e;
    }

    public String getToken() {
        return this.f3514b;
    }

    public boolean isEnable() {
        return this.f3515c;
    }

    public boolean isNeedPersonalRecommend() {
        return this.f3516d;
    }
}
