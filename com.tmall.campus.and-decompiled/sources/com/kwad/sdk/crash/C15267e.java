package com.kwad.sdk.crash;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.sdk.crash.C15265c;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.p1143b.C15264b;

/* JADX INFO: renamed from: com.kwad.sdk.crash.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15267e {
    private C15264b beg;
    private C15265c beh;
    private long bei;

    public /* synthetic */ C15267e(byte b) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public final void m69705b(int i, ExceptionMessage exceptionMessage) {
        InterfaceC15268f interfaceC15268fM69632Qa = this.beh.m69632Qa();
        if (interfaceC15268fM69632Qa != null) {
            interfaceC15268fM69632Qa.mo63085a(i, exceptionMessage);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.e$a */
    public static class a {
        private static final C15267e bej = new C15267e(0);
    }

    private C15267e() {
        this.beg = new C15264b();
        this.beh = new C15265c.a().m69665Qc();
    }

    /* JADX INFO: renamed from: Qd */
    public static C15267e m69696Qd() {
        return a.bej;
    }

    /* JADX INFO: renamed from: Qe */
    public final String[] m69697Qe() {
        return this.beg.m69629Qq();
    }

    /* JADX INFO: renamed from: Qf */
    public final String[] m69698Qf() {
        return this.beg.m69628Qf();
    }

    public final String getAppId() {
        return this.beh.bdF.mAppId;
    }

    /* JADX INFO: renamed from: Qg */
    public final String m69699Qg() {
        return this.beh.bdE.beK;
    }

    public final String getSdkVersion() {
        return this.beh.bdE.mSdkVersion;
    }

    /* JADX INFO: renamed from: Qh */
    public final int m69700Qh() {
        return this.beh.bdE.beO;
    }

    /* JADX INFO: renamed from: a */
    public final void m69704a(@NonNull C15265c c15265c) {
        this.beh = c15265c;
        this.bei = SystemClock.elapsedRealtime();
        this.beg.m69630a(c15265c.bdH, c15265c.bdI);
    }

    public final Context getContext() {
        return this.beh.context;
    }

    /* JADX INFO: renamed from: Qi */
    public final C15265c m69701Qi() {
        return this.beh;
    }

    /* JADX INFO: renamed from: Qj */
    public final InterfaceC15270h m69702Qj() {
        return this.beh.bdG;
    }

    /* JADX INFO: renamed from: Qk */
    public final long m69703Qk() {
        return SystemClock.elapsedRealtime() - this.bei;
    }

    public final boolean isDebug() {
        return this.beh.isDebugMode();
    }
}
