package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.o */
/* JADX INFO: compiled from: PushCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private int f75773a;

    /* JADX INFO: renamed from: b */
    private String f75774b;

    /* JADX INFO: renamed from: c */
    public abstract void mo83397c(C23974a c23974a);

    /* JADX INFO: renamed from: c */
    public boolean mo83436c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo83398d(C23974a c23974a);

    public AbstractC24057o(int i) {
        this.f75773a = -1;
        if (i < 0) {
            throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
        }
        this.f75773a = i;
    }

    /* JADX INFO: renamed from: a */
    public final String m83562a() {
        return this.f75774b;
    }

    /* JADX INFO: renamed from: a */
    public final void m83565a(String str) {
        this.f75774b = str;
    }

    /* JADX INFO: renamed from: b */
    public final int m83566b() {
        return this.f75773a;
    }

    /* JADX INFO: renamed from: a */
    public final void m83563a(Intent intent) {
        C23974a c23974aM83364a = C23974a.m83364a(intent);
        if (c23974aM83364a == null) {
            C24077o.m83639b("PushCommand", "bundleWapper is null");
            return;
        }
        m83564a(c23974aM83364a);
        Bundle bundleM83376b = c23974aM83364a.m83376b();
        if (bundleM83376b != null) {
            intent.putExtras(bundleM83376b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83564a(C23974a c23974a) {
        String strM83569a = C24058p.m83569a(this.f75773a);
        if (strM83569a == null) {
            strM83569a = "";
        }
        c23974a.m83370a("method", strM83569a);
        m83561e(c23974a);
    }

    /* JADX INFO: renamed from: b */
    public final void m83567b(Intent intent) {
        C23974a c23974aM83364a = C23974a.m83364a(intent);
        if (c23974aM83364a == null) {
            C24077o.m83639b("PushCommand", "bundleWapper is null");
            return;
        }
        c23974aM83364a.m83367a("method", this.f75773a);
        m83561e(c23974aM83364a);
        Bundle bundleM83376b = c23974aM83364a.m83376b();
        if (bundleM83376b != null) {
            intent.putExtras(bundleM83376b);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m83561e(C23974a c23974a) {
        c23974a.m83367a("command", this.f75773a);
        c23974a.m83370a("client_pkgname", this.f75774b);
        mo83397c(c23974a);
    }

    /* JADX INFO: renamed from: b */
    public final void m83568b(C23974a c23974a) {
        String strM83365a = c23974a.m83365a();
        if (!TextUtils.isEmpty(strM83365a)) {
            this.f75774b = strM83365a;
        } else {
            this.f75774b = c23974a.m83366a("client_pkgname");
        }
        mo83398d(c23974a);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
