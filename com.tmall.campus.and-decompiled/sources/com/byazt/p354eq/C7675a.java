package com.byazt.p354eq;

import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.eq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, 63})
public class C7675a extends AbstractC9905t {

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f32720vf;

    public C7675a(AbstractC10288t abstractC10288t) {
        this.f32720vf = abstractC10288t;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppName() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppVersion() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getVersionName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getDeveloperName() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAuthorName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPrivacyUrl() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPrivacyAgreement();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public Map<String, String> getPermissionsMap() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPermissionsMap();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPermissionUrl() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPermissionsUrl();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getFunctionDescUrl() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getFunctionDescUrl();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegNumber() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getRegNumber();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegUrl() {
        AbstractC10288t abstractC10288t = this.f32720vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getRegUrl();
        }
        return null;
    }
}
