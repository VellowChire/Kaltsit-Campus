package com.smartdigimkt.p1311d3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.d3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17714e extends AbstractC17713d {
    public C17714e(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: a */
    public final C17711b mo76622a() {
        String strM78366b;
        boolean z;
        if (System.currentTimeMillis() - this.f65576d > C17722m.m76626b().f65604j) {
            Context contextM78225d = this.f65574b;
            String str = this.f65573a;
            String str2 = AbstractC19244h.f70950a;
            if (contextM78225d == null) {
                contextM78225d = C19229g.m78213f().m78225d();
            }
            strM78366b = "";
            if (contextM78225d != null) {
                try {
                    strM78366b = contextM78225d.getPackageManager().getPackageInfo(str, 0).versionCode + "";
                } catch (Throwable unused) {
                }
            }
            AbstractC19261y.m78365a(this.f65574b, "sdm_adx_rp_sdk", "det" + this.f65575c, strM78366b);
            AbstractC19261y.m78364a(this.f65574b, "sdm_adx_rp_sdk", "det_time_" + this.f65575c, System.currentTimeMillis());
            z = true;
        } else {
            strM78366b = AbstractC19261y.m78366b(this.f65574b, "sdm_adx_rp_sdk", "det" + this.f65575c);
            z = false;
        }
        return new C17711b(this.f65573a, this.f65575c, z, z ? System.currentTimeMillis() : this.f65576d, !TextUtils.isEmpty(r14), strM78366b);
    }

    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: b */
    public final int mo76623b() {
        return 1;
    }
}
