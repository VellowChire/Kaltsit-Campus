package com.byazt.p453j;

import android.app.Notification;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.j.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 401, 16})
public abstract class AbstractC8488vf {

    /* JADX INFO: renamed from: a */
    public int f37385a;

    /* JADX INFO: renamed from: dt */
    public long f37386dt;

    /* JADX INFO: renamed from: g */
    public boolean f37387g;

    /* JADX INFO: renamed from: i */
    public String f37388i;

    /* JADX INFO: renamed from: mj */
    public long f37389mj;

    /* JADX INFO: renamed from: t */
    public long f37390t;

    /* JADX INFO: renamed from: vf */
    public Notification f37391vf;

    /* JADX INFO: renamed from: w */
    public int f37392w = 0;

    /* JADX INFO: renamed from: y */
    public int f37393y;

    /* JADX INFO: renamed from: vf */
    public abstract void mo36352vf(BaseException baseException, boolean z);

    public AbstractC8488vf(int i, String str) {
        this.f37385a = i;
        this.f37388i = str;
    }

    /* JADX INFO: renamed from: vf */
    public void mo36353vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.f37385a = downloadInfo.getId();
        this.f37388i = downloadInfo.getTitle();
    }

    /* JADX INFO: renamed from: vf */
    public int m38839vf() {
        return this.f37385a;
    }

    /* JADX INFO: renamed from: a */
    public long m38833a() {
        return this.f37390t;
    }

    /* JADX INFO: renamed from: vf */
    public void m38842vf(long j) {
        this.f37390t = j;
    }

    /* JADX INFO: renamed from: t */
    public long m38838t() {
        return this.f37386dt;
    }

    /* JADX INFO: renamed from: a */
    public void m38834a(long j) {
        this.f37386dt = j;
    }

    /* JADX INFO: renamed from: dt */
    public String m38835dt() {
        return this.f37388i;
    }

    /* JADX INFO: renamed from: i */
    public int m38836i() {
        return this.f37392w;
    }

    /* JADX INFO: renamed from: vf */
    public void m38840vf(int i, BaseException baseException, boolean z) {
        m38841vf(i, baseException, z, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m38841vf(int i, BaseException baseException, boolean z, boolean z2) {
        if (z2 || this.f37392w != i) {
            this.f37392w = i;
            mo36352vf(baseException, z);
        }
    }

    /* JADX INFO: renamed from: w */
    public long m38845w() {
        if (this.f37389mj == 0) {
            this.f37389mj = System.currentTimeMillis();
        }
        return this.f37389mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m38843vf(long j, long j2) {
        this.f37390t = j;
        this.f37386dt = j2;
        this.f37392w = 4;
        mo36352vf((BaseException) null, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m38844vf(Notification notification) {
        if (this.f37385a == 0 || notification == null) {
            return;
        }
        C8487a.m38822vf().m38829vf(this.f37385a, this.f37392w, notification);
    }

    /* JADX INFO: renamed from: mj */
    public synchronized void m38837mj() {
        this.f37393y++;
    }

    /* JADX INFO: renamed from: y */
    public boolean m38846y() {
        return this.f37387g;
    }
}
