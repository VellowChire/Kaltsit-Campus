package com.kwad.sdk.core.adlog.p1103c;

import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.C15557al;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14554b {
    private final C14553a aMU = new C14553a();

    /* JADX INFO: renamed from: Jh */
    public final C14553a m67221Jh() {
        return this.aMU;
    }

    /* JADX INFO: renamed from: b */
    public final C14554b m67223b(C14543a.a aVar) {
        this.aMU.f59590QZ = aVar;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final C14554b m67247z(int i, int i2) {
        this.aMU.aMj = i + SymbolExpUtil.SYMBOL_COMMA + i2;
        return this;
    }

    /* JADX INFO: renamed from: ec */
    public final C14554b m67225ec(int i) {
        this.aMU.f59594nm = i;
        return this;
    }

    /* JADX INFO: renamed from: ed */
    public final C14554b m67227ed(int i) {
        this.aMU.aMh = i;
        return this;
    }

    /* JADX INFO: renamed from: ee */
    public final C14554b m67229ee(int i) {
        this.aMU.aMi = i;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C14554b m67245f(C15557al.a aVar) {
        this.aMU.f59595no = aVar;
        return this;
    }

    /* JADX INFO: renamed from: ec */
    public final C14554b m67226ec(String str) {
        this.aMU.f59589QY = str;
        return this;
    }

    /* JADX INFO: renamed from: ef */
    public final C14554b m67231ef(int i) {
        this.aMU.downloadSource = i;
        return this;
    }

    /* JADX INFO: renamed from: eg */
    public final C14554b m67233eg(int i) {
        this.aMU.aMA = i;
        return this;
    }

    /* JADX INFO: renamed from: ed */
    public final C14554b m67228ed(String str) {
        this.aMU.aMB = str;
        return this;
    }

    /* JADX INFO: renamed from: ee */
    public final C14554b m67230ee(String str) {
        this.aMU.aMC = str;
        return this;
    }

    /* JADX INFO: renamed from: eh */
    public final C14554b m67234eh(int i) {
        this.aMU.aMD = i;
        return this;
    }

    /* JADX INFO: renamed from: ei */
    public final C14554b m67235ei(int i) {
        this.aMU.aME = i;
        return this;
    }

    /* JADX INFO: renamed from: ej */
    public final C14554b m67236ej(int i) {
        this.aMU.aMs = i;
        return this;
    }

    /* JADX INFO: renamed from: aC */
    public final C14554b m67222aC(long j) {
        this.aMU.f59597zV = j;
        return this;
    }

    /* JADX INFO: renamed from: ek */
    public final C14554b m67237ek(int i) {
        this.aMU.aMK = i;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final C14554b m67246j(double d) {
        this.aMU.f59596np = d;
        return this;
    }

    /* JADX INFO: renamed from: ef */
    public final C14554b m67232ef(String str) {
        this.aMU.aMM = str;
        return this;
    }

    /* JADX INFO: renamed from: el */
    public final C14554b m67238el(int i) {
        this.aMU.aMO = i;
        return this;
    }

    /* JADX INFO: renamed from: em */
    public final C14554b m67239em(int i) {
        this.aMU.m67211dV(i);
        return this;
    }

    /* JADX INFO: renamed from: en */
    public final C14554b m67240en(int i) {
        this.aMU.aMQ = i;
        return this;
    }

    /* JADX INFO: renamed from: eo */
    public final C14554b m67241eo(int i) {
        this.aMU.f59593Rb = i;
        return this;
    }

    /* JADX INFO: renamed from: ep */
    public final C14554b m67242ep(int i) {
        this.aMU.aMS = i;
        return this;
    }

    /* JADX INFO: renamed from: eq */
    public final C14554b m67243eq(int i) {
        this.aMU.f59592Ra = i;
        return this;
    }

    /* JADX INFO: renamed from: er */
    public final C14554b m67244er(int i) {
        this.aMU.aMv = i;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C14554b m67224b(AdTemplate adTemplate, String str, String str2, InterfaceC15341a<AdTrackLog> interfaceC15341a) {
        C14553a c14553a = this.aMU;
        if (c14553a.f59590QZ == null) {
            c14553a.f59590QZ = new C14543a.a();
        }
        this.aMU.f59590QZ.m67057a(adTemplate, str, str2, interfaceC15341a);
        return this;
    }
}
