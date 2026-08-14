package p007cj.mobile.p013jt.core.modle;

/* JADX INFO: loaded from: classes.dex */
public class AppInformation {
    private final String appDesc;
    private final String appPackageName;
    private final String appVersion;
    private final String permissionLink;
    private final String privacyAgreement;
    private final String publisher;

    public AppInformation(C2504w c2504w) {
        this.appDesc = c2504w.f3790a;
        this.appVersion = c2504w.f3791b;
        this.appPackageName = c2504w.f3792c;
        this.permissionLink = c2504w.f3793d;
        this.privacyAgreement = c2504w.f3794e;
        this.publisher = c2504w.f3795f;
    }

    public String getAppDesc() {
        return this.appDesc;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getPermissionLink() {
        return this.permissionLink;
    }

    public String getPrivacyAgreement() {
        return this.privacyAgreement;
    }

    public String getPublisher() {
        return this.publisher;
    }
}
