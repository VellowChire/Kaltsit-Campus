package com.kwad.sdk.core.adlog.p1103c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.p1118h.C15045a;
import com.kwad.sdk.core.report.C15110h;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15557al;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.c.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14553a extends C15131a {

    /* JADX INFO: renamed from: QY */
    public String f59589QY;

    /* JADX INFO: renamed from: QZ */
    public C14543a.a f59590QZ;

    /* JADX INFO: renamed from: RD */
    public long f59591RD;
    public int aKI;
    public int aMA;
    public String aMB;
    public String aMC;
    public int aMD;
    public int aME;
    public long aMF;
    public long aMG;
    public int aMJ;
    public int aMK;
    public String aMM;
    public int aMO;
    public int aMP;
    public int aMQ;
    public int aMR;
    public String aMT;
    public JSONObject aMe;
    public int aMf;
    public int aMg;
    public int aMh;
    public int aMi;
    public String aMj;
    public String aMn;
    public String aMo;
    public String aMp;
    public int aMq;
    public int aMr;
    public int aMt;
    public String aMu;
    public int aMv;
    public int aMw;
    public String aMy;
    public int aMz;

    @NonNull
    public AdTemplate adTemplate;
    public int adnMaterialType;
    public String adnMaterialUrl;
    public String adnName;
    public int adnType;
    public int ads;
    public int downloadSource;

    /* JADX INFO: renamed from: nm */
    public int f59594nm;

    /* JADX INFO: renamed from: no */
    public C15557al.a f59595no;

    /* JADX INFO: renamed from: np */
    public double f59596np;

    /* JADX INFO: renamed from: zV */
    public long f59597zV;
    public long aMk = -1;
    public int aMl = -1;
    public long aMm = -1;
    public int aMs = -1;

    /* JADX INFO: renamed from: Ra */
    public int f59592Ra = 0;
    public String aMx = "";
    public int aMH = -1;
    public int aMI = -1;
    public int downloadStatus = 0;
    public int aML = -1;

    /* JADX INFO: renamed from: QX */
    public int f59588QX = -1;
    public int aMN = -1;
    public int adxResult = -1;

    /* JADX INFO: renamed from: Rb */
    public int f59593Rb = -1;
    public int aMS = 0;

    /* JADX INFO: renamed from: Jf */
    public static C14553a m67204Jf() {
        return new C14553a();
    }

    /* JADX INFO: renamed from: dV */
    public final void m67211dV(int i) {
        if (i == 0) {
            this.aMP = 1;
        } else if (i == 1) {
            this.aMP = 2;
        } else {
            if (i != 2) {
                return;
            }
            this.aMP = 3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m67207a(@Nullable C15110h c15110h) {
        if (c15110h != null) {
            this.aMT = c15110h.m68725Nb();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m67217e(AdTemplate adTemplate, String str, String str2) {
        C14543a.a aVar = this.f59590QZ;
        if (aVar == null) {
            C14543a.a aVar2 = new C14543a.a();
            this.f59590QZ = aVar2;
            aVar2.m67057a(adTemplate, null, null, null);
        } else if (aVar.aLF == null) {
            aVar.m67057a(adTemplate, null, null, null);
        }
    }

    /* JADX INFO: renamed from: cF */
    public final void m67210cF(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM66911bB;
        if (C15045a.m68521Oy() && (matrixTemplateM66911bB = C14484e.m66911bB(adTemplate)) != null) {
            String str = matrixTemplateM66911bB.templateId;
            String strValueOf = String.valueOf(matrixTemplateM66911bB.templateVersionCode);
            int i = matrixTemplateM66911bB.publishType;
            if (this.f59590QZ == null) {
                this.f59590QZ = new C14543a.a();
            }
            C14543a.a aVar = this.f59590QZ;
            aVar.tkPublishType = i;
            aVar.aLi = str;
            aVar.aLj = strValueOf;
        }
    }

    /* JADX INFO: renamed from: dW */
    public final C14553a m67212dW(int i) {
        this.f59594nm = i;
        return this;
    }

    /* JADX INFO: renamed from: eb */
    public final C14553a m67220eb(String str) {
        this.f59589QY = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C14553a m67216e(C15557al.a aVar) {
        this.f59595no = aVar;
        return this;
    }

    /* JADX INFO: renamed from: dX */
    public final C14553a m67213dX(int i) {
        this.f59592Ra = i;
        return this;
    }

    /* JADX INFO: renamed from: dY */
    public final C14553a m67214dY(int i) {
        this.f59593Rb = i;
        return this;
    }

    /* JADX INFO: renamed from: dZ */
    public final C14553a m67215dZ(int i) {
        this.f59588QX = i;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C14553a m67206a(C14543a.a aVar) {
        this.f59590QZ = aVar;
        return this;
    }

    /* JADX INFO: renamed from: aA */
    public final C14553a m67208aA(long j) {
        this.f59597zV = j;
        return this;
    }

    /* JADX INFO: renamed from: aB */
    public final C14553a m67209aB(long j) {
        this.f59591RD = j;
        return this;
    }

    /* JADX INFO: renamed from: ea */
    public final C14553a m67218ea(int i) {
        this.ads = i;
        return this;
    }

    /* JADX INFO: renamed from: eb */
    public final C14553a m67219eb(int i) {
        this.aMz = i;
        return this;
    }

    /* JADX INFO: renamed from: Jg */
    public final C14543a.a m67205Jg() {
        return this.f59590QZ;
    }
}
