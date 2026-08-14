package com.kwad.sdk.p1152h.p1153a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15592br;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.h.a.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15351b extends C15131a {
    public String aEX;
    public String bgG;
    public String bgH;
    public String bgI;
    public long bgJ;
    public boolean bgK;
    public int loadType;
    public int packageType;
    public String packageUrl;
    public String version;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C15351b c15351b = (C15351b) obj;
            if (C15592br.isEquals(this.bgG, c15351b.bgG) && C15592br.isEquals(this.aEX, c15351b.aEX) && C15592br.isEquals(this.version, c15351b.version)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Re */
    public final long m69945Re() {
        return this.bgJ;
    }

    /* JADX INFO: renamed from: aV */
    public final void m69946aV(long j) {
        this.bgJ = j;
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.bgG);
        sb.append("_");
        sb.append(this.aEX);
        sb.append("_");
        sb.append(this.version);
        return TextUtils.isEmpty(sb.toString()) ? super.hashCode() : sb.toString().hashCode();
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    @NonNull
    public String toString() {
        return "PackageInfoBean{packageId='" + this.bgG + DinamicTokenizer.TokenSQ + ", zipFileName='" + this.bgH + DinamicTokenizer.TokenSQ + ", zipPath='" + this.bgI + DinamicTokenizer.TokenSQ + ", startDownloadTime=" + this.bgJ + ", packageUrl='" + this.packageUrl + DinamicTokenizer.TokenSQ + ", version='" + this.version + DinamicTokenizer.TokenSQ + ", checksum='" + this.aEX + DinamicTokenizer.TokenSQ + ", loadType=" + this.loadType + ", packageType=" + this.packageType + ", isPublic=" + this.bgK + DinamicTokenizer.TokenRBR;
    }

    public final boolean isValid() {
        return (TextUtils.isEmpty(this.bgG) || TextUtils.isEmpty(this.packageUrl) || TextUtils.isEmpty(this.version) || TextUtils.isEmpty(this.bgH)) ? false : true;
    }
}
