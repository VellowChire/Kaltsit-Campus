package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1334h0.C18003d;
import com.smartdigimkt.p1395r0.InterfaceC18545f0;
import com.smartdigimkt.p1420v0.InterfaceC19087g;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.e0.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17743a {

    /* JADX INFO: renamed from: a */
    public final int f65639a;

    /* JADX INFO: renamed from: b */
    public C17754f0 f65640b;

    /* JADX INFO: renamed from: c */
    public int f65641c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18545f0 f65642d;

    /* JADX INFO: renamed from: e */
    public C17775s[] f65643e;

    /* JADX INFO: renamed from: f */
    public long f65644f;

    /* JADX INFO: renamed from: g */
    public boolean f65645g = true;

    /* JADX INFO: renamed from: h */
    public boolean f65646h;

    public AbstractC17743a(int i) {
        this.f65639a = i;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo76632a(C17775s c17775s);

    /* JADX INFO: renamed from: a */
    public void mo76634a(int i, Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo76635a(long j, long j2);

    /* JADX INFO: renamed from: a */
    public abstract void mo76636a(long j, boolean z);

    /* JADX INFO: renamed from: a */
    public void mo76637a(C17775s[] c17775sArr, long j) {
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC19087g mo76638c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo76639d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo76640e();

    /* JADX INFO: renamed from: f */
    public abstract void mo76641f();

    /* JADX INFO: renamed from: g */
    public void mo76642g() {
    }

    /* JADX INFO: renamed from: h */
    public void mo76643h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo76644i() {
    }

    /* JADX INFO: renamed from: j */
    public int mo76645j() {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m76633a(C17776t c17776t, C18003d c18003d, boolean z) {
        int iMo77499a = this.f65642d.mo77499a(c17776t, c18003d, z);
        if (iMo77499a == -4) {
            if (c18003d.m77009b(4)) {
                this.f65645g = true;
                return this.f65646h ? -4 : -3;
            }
            c18003d.f66570d += this.f65644f;
        } else if (iMo77499a == -5) {
            C17775s c17775s = c17776t.f65809a;
            long j = c17775s.f65792j;
            if (j != LongCompanionObject.MAX_VALUE) {
                c17776t.f65809a = new C17775s(c17775s.f65783a, c17775s.f65787e, c17775s.f65788f, c17775s.f65785c, c17775s.f65784b, c17775s.f65789g, c17775s.f65793k, c17775s.f65794l, c17775s.f65795m, c17775s.f65796n, c17775s.f65797o, c17775s.f65799q, c17775s.f65798p, c17775s.f65800r, c17775s.f65801s, c17775s.f65802t, c17775s.f65803u, c17775s.f65804v, c17775s.f65805w, c17775s.f65806x, c17775s.f65807y, c17775s.f65808z, j + this.f65644f, c17775s.f65790h, c17775s.f65791i, c17775s.f65786d);
            }
        }
        return iMo77499a;
    }
}
