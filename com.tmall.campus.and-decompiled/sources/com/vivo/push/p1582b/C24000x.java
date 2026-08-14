package com.vivo.push.p1582b;

import android.text.TextUtils;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;
import com.vivo.push.util.C24077o;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.b.x */
/* JADX INFO: compiled from: ReporterCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24000x extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> f75665a;

    /* JADX INFO: renamed from: b */
    private long f75666b;

    public C24000x() {
        super(GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP);
    }

    public C24000x(long j) {
        this();
        this.f75666b = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m83438a(HashMap<String, String> map) {
        this.f75665a = map;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        c23974a.m83369a("ReporterCommand.EXTRA_PARAMS", this.f75665a);
        c23974a.m83368a("ReporterCommand.EXTRA_REPORTER_TYPE", this.f75666b);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        this.f75665a = (HashMap) c23974a.m83379d("ReporterCommand.EXTRA_PARAMS");
        this.f75666b = c23974a.m83375b("ReporterCommand.EXTRA_REPORTER_TYPE", this.f75666b);
    }

    @Override // com.vivo.push.AbstractC24057o
    public final String toString() {
        return "ReporterCommand（" + this.f75666b + ")";
    }

    /* JADX INFO: renamed from: d */
    public final void m83439d() {
        if (this.f75665a == null) {
            C24077o.m83645d("ReporterCommand", "reportParams is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("report message reportType:");
        sb.append(this.f75666b);
        sb.append(",msgId:");
        String str = this.f75665a.get("messageID");
        if (TextUtils.isEmpty(str)) {
            str = this.f75665a.get("message_id");
        }
        sb.append(str);
        C24077o.m83645d("ReporterCommand", sb.toString());
    }
}
