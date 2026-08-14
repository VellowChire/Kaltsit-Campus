package com.volcengine.mobsecBiz.metasec.p1585ml;

import java.util.Map;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25420p0;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0;

/* JADX INFO: loaded from: classes8.dex */
public final class PglMSManager implements C25423q0.pgla {

    /* JADX INFO: renamed from: a */
    private final C25423q0.pgla f75862a;

    public PglMSManager(C25420p0 c25420p0) {
        this.f75862a = c25420p0;
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        return this.f75862a.getFeatureHash(str, bArr);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public String getToken() {
        return this.f75862a.getToken();
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public void report(String str) {
        this.f75862a.report(str);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public void setBDDeviceID(String str) {
        this.f75862a.setBDDeviceID(str);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public void setCollectMode(int i) {
        this.f75862a.setCollectMode(i);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public void setDeviceID(String str) {
        this.f75862a.setDeviceID(str);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public void setInstallID(String str) {
        this.f75862a.setInstallID(str);
    }
}
