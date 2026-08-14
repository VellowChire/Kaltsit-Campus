package com.vivo.push.p1582b;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p545nl.PluginConstants;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;

/* JADX INFO: renamed from: com.vivo.push.b.c */
/* JADX INFO: compiled from: BaseAppCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23979c extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private String f75629a;

    /* JADX INFO: renamed from: b */
    private String f75630b;

    /* JADX INFO: renamed from: c */
    private long f75631c;

    /* JADX INFO: renamed from: d */
    private int f75632d;

    /* JADX INFO: renamed from: e */
    private int f75633e;

    /* JADX INFO: renamed from: f */
    private String f75634f;

    public C23979c(int i, String str) {
        super(i);
        this.f75631c = -1L;
        this.f75632d = -1;
        this.f75629a = null;
        this.f75630b = str;
    }

    /* JADX INFO: renamed from: f */
    public final int m83404f() {
        return this.f75633e;
    }

    /* JADX INFO: renamed from: a */
    public final void m83402a(int i) {
        this.f75633e = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m83405g() {
        this.f75634f = null;
    }

    /* JADX INFO: renamed from: a */
    public final int m83401a(Context context) {
        if (this.f75632d == -1) {
            String strM83562a = this.f75630b;
            if (TextUtils.isEmpty(strM83562a)) {
                C24077o.m83632a("BaseAppCommand", "pkg name is null");
                strM83562a = m83562a();
                if (TextUtils.isEmpty(strM83562a)) {
                    C24077o.m83632a("BaseAppCommand", "src is null");
                    return -1;
                }
            }
            this.f75632d = C24081s.m83656b(context, strM83562a);
            if (!TextUtils.isEmpty(this.f75634f)) {
                this.f75632d = 2;
            }
        }
        return this.f75632d;
    }

    /* JADX INFO: renamed from: h */
    public final String m83406h() {
        return this.f75629a;
    }

    /* JADX INFO: renamed from: b */
    public final void m83403b(String str) {
        this.f75629a = str;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public void mo83397c(C23974a c23974a) {
        c23974a.m83370a("req_id", this.f75629a);
        c23974a.m83370a("package_name", this.f75630b);
        c23974a.m83368a(PluginConstants.KEY_SDK_VERSION, 800L);
        c23974a.m83367a("PUSH_APP_STATUS", this.f75632d);
        if (TextUtils.isEmpty(this.f75634f)) {
            return;
        }
        c23974a.m83370a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f75634f);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public void mo83398d(C23974a c23974a) {
        this.f75629a = c23974a.m83366a("req_id");
        this.f75630b = c23974a.m83366a("package_name");
        this.f75631c = c23974a.m83375b(PluginConstants.KEY_SDK_VERSION, 0L);
        this.f75632d = c23974a.m83374b("PUSH_APP_STATUS", 0);
        this.f75634f = c23974a.m83366a("BaseAppCommand.EXTRA__HYBRIDVERSION");
    }

    @Override // com.vivo.push.AbstractC24057o
    public String toString() {
        return "BaseAppCommand";
    }
}
