package com.byazt.p720vi;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p809zf.C11065a;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.vi.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 429, 16})
public class C10340vf extends AbstractC10337dt {
    public C10340vf(C7898l c7898l) {
        super(c7898l);
    }

    /* JADX INFO: renamed from: vf */
    public void m50526vf(final AbstractC10149vf abstractC10149vf) {
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            vfVar.m34926vf((Object) m50502a());
            m50504a("Range", "bytes=0-");
            if (TextUtils.isEmpty(this.f46974w)) {
                abstractC10149vf.mo28624vf(this, new IOException("Url is Empty"));
                return;
            }
            vfVar.m34927vf(this.f46974w);
            m50509vf(vfVar);
            this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.vi.vf.1
                @Override // com.byazt.p378fv.InterfaceC7902t
                public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                    AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                    if (abstractC10149vf2 != null) {
                        abstractC10149vf2.mo28624vf(C10340vf.this, iOException);
                    }
                }

                @Override // com.byazt.p378fv.InterfaceC7902t
                public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                    int iIntValue;
                    byte[] bArr;
                    InputStream inputStreamMo34898t;
                    if (abstractC10149vf != null) {
                        HashMap map = new HashMap();
                        if (abstractC7901qa != null) {
                            C11065a c11065a = new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, null, abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                            if (abstractC7901qa.mo34990dt()) {
                                InputStream inputStream = null;
                                try {
                                    C7904w c7904wMo34992mj = abstractC7901qa.mo34992mj();
                                    if (c7904wMo34992mj != null) {
                                        for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                                            map.put(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i));
                                        }
                                    }
                                    iIntValue = Long.valueOf(abstractC7901qa.mo34997w().mo34899vf()).intValue();
                                    bArr = new byte[iIntValue];
                                    inputStreamMo34898t = abstractC7901qa.mo34997w().mo34898t();
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    if (inputStreamMo34898t.read(bArr) == iIntValue) {
                                        c11065a.m53985vf(bArr);
                                    } else {
                                        c11065a = new C11065a(false, abstractC7901qa.mo34993t(), "Byte opt fail", map, null, abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                                    }
                                    abstractC10149vf.mo28623vf(C10340vf.this, c11065a);
                                    try {
                                        inputStreamMo34898t.close();
                                        return;
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = inputStreamMo34898t;
                                    try {
                                        C8826qa.m41139vf(th);
                                        abstractC10149vf.mo28624vf(C10340vf.this, new IOException(th.getMessage()));
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                                return;
                                            } catch (Throwable unused2) {
                                                return;
                                            }
                                        }
                                        return;
                                    } catch (Throwable th3) {
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                        throw th3;
                                    }
                                }
                            }
                            abstractC10149vf.mo28623vf(C10340vf.this, c11065a);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p720vi.AbstractC10337dt
    /* JADX INFO: renamed from: vf */
    public C11065a mo50499vf() {
        InputStream inputStreamMo34898t;
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            vfVar.m34926vf((Object) m50502a());
            m50504a("Range", "bytes=0-");
            if (TextUtils.isEmpty(this.f46974w)) {
                C8826qa.m41125dt("ByteDownloadExecutor", "execute: Url is Empty");
                return null;
            }
            vfVar.m34927vf(this.f46974w);
            m50509vf(vfVar);
            AbstractC7901qa abstractC7901qaMo34890a = this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34890a();
            if (abstractC7901qaMo34890a == null || !abstractC7901qaMo34890a.mo34990dt()) {
                return null;
            }
            HashMap map = new HashMap();
            C7904w c7904wMo34992mj = abstractC7901qaMo34890a.mo34992mj();
            if (c7904wMo34992mj != null) {
                for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                    map.put(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i));
                }
            }
            long jMo34899vf = abstractC7901qaMo34890a.mo34997w().mo34899vf();
            byte[] bArr = new byte[Long.valueOf(jMo34899vf).intValue()];
            inputStreamMo34898t = abstractC7901qaMo34890a.mo34997w().mo34898t();
            try {
                if (inputStreamMo34898t.read(bArr) == jMo34899vf) {
                    C11065a c11065a = new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, null, abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
                    c11065a.m53985vf(bArr);
                    try {
                        inputStreamMo34898t.close();
                    } catch (Throwable unused) {
                    }
                    return c11065a;
                }
                C11065a c11065a2 = new C11065a(false, abstractC7901qaMo34890a.mo34993t(), "Byte opt fail", map, null, abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
                try {
                    inputStreamMo34898t.close();
                } catch (Throwable unused2) {
                }
                return c11065a2;
            } catch (Throwable th) {
                th = th;
                try {
                    C8826qa.m41139vf(th);
                    if (inputStreamMo34898t != null) {
                        try {
                            inputStreamMo34898t.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (inputStreamMo34898t != null) {
                        try {
                            inputStreamMo34898t.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamMo34898t = null;
        }
    }
}
