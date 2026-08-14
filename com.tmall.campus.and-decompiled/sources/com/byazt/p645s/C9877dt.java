package com.byazt.p645s;

import android.text.TextUtils;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import java.io.IOException;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.byazt.s.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 71})
public class C9877dt {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8204mj f44466a;

    /* JADX INFO: renamed from: dt */
    public long f44467dt;

    /* JADX INFO: renamed from: i */
    public long f44468i;

    /* JADX INFO: renamed from: t */
    public final int f44469t;

    /* JADX INFO: renamed from: vf */
    public final String f44470vf;

    public C9877dt(String str, InterfaceC8204mj interfaceC8204mj) throws IOException {
        this.f44470vf = str;
        this.f44469t = interfaceC8204mj.mo32902a();
        this.f44466a = interfaceC8204mj;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m47625vf() {
        return C7703w.m33509t(this.f44469t);
    }

    /* JADX INFO: renamed from: a */
    public boolean m47618a() {
        return C7703w.m33550vf(this.f44469t, this.f44466a.mo32907vf("Accept-Ranges"));
    }

    /* JADX INFO: renamed from: t */
    public String m47624t() {
        return this.f44466a.mo32907vf("Etag");
    }

    /* JADX INFO: renamed from: dt */
    public String m47619dt() {
        return this.f44466a.mo32907vf("Content-Type");
    }

    /* JADX INFO: renamed from: i */
    public String m47622i() {
        return C7703w.m33467a(this.f44466a, "Content-Range");
    }

    /* JADX INFO: renamed from: w */
    public String m47626w() {
        String strM33467a = C7703w.m33467a(this.f44466a, HttpHeaderConstant.LAST_MODIFIED);
        return TextUtils.isEmpty(strM33467a) ? C7703w.m33467a(this.f44466a, "Last-Modified") : strM33467a;
    }

    /* JADX INFO: renamed from: mj */
    public String m47623mj() {
        return C7703w.m33467a(this.f44466a, "Cache-Control");
    }

    /* JADX INFO: renamed from: y */
    public long m47627y() {
        if (this.f44467dt <= 0) {
            this.f44467dt = C7703w.m33520vf(this.f44466a);
        }
        return this.f44467dt;
    }

    /* JADX INFO: renamed from: g */
    public boolean m47621g() {
        if (C7702vf.m33461vf(8)) {
            return C7703w.m33511t(this.f44466a);
        }
        return C7703w.m33474a(m47627y());
    }

    /* JADX INFO: renamed from: fo */
    public long m47620fo() {
        if (this.f44468i <= 0) {
            if (!m47621g()) {
                String strM47622i = m47622i();
                if (!TextUtils.isEmpty(strM47622i)) {
                    this.f44468i = C7703w.m33464a(strM47622i);
                }
            } else {
                this.f44468i = -1L;
            }
        }
        return this.f44468i;
    }

    /* JADX INFO: renamed from: z */
    public long m47628z() {
        return C7703w.m33491g(m47623mj());
    }
}
