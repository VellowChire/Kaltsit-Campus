package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.C4009hq;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.ie */
/* JADX INFO: compiled from: LogEngine.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4024ie {
    /* JADX INFO: renamed from: a */
    public static void m5074a(String str, byte[] bArr, C4023id c4023id) throws Throwable {
        C4009hq c4009hqM4907a;
        OutputStream outputStreamM4943a = null;
        try {
            if (m5075a(c4023id.f7387a, str)) {
                return;
            }
            File file = new File(c4023id.f7387a);
            if (!file.exists()) {
                file.mkdirs();
            }
            c4009hqM4907a = C4009hq.m4907a(file, c4023id.f7388b);
            try {
                c4009hqM4907a.m4925a(c4023id.f7390d);
                byte[] bArrM4904b = c4023id.f7391e.m4904b(bArr);
                C4009hq.a aVarM4927b = c4009hqM4907a.m4927b(str);
                outputStreamM4943a = aVarM4927b.m4943a();
                outputStreamM4943a.write(bArrM4904b);
                aVarM4927b.m4944b();
                c4009hqM4907a.m4929c();
                try {
                    outputStreamM4943a.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    c4009hqM4907a.close();
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            c4009hqM4907a = null;
        }
        if (outputStreamM4943a != null) {
            try {
                outputStreamM4943a.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (c4009hqM4907a != null) {
            try {
                c4009hqM4907a.close();
                throw th;
            } catch (Throwable th6) {
                th6.printStackTrace();
                throw th;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public static int m5072a(C4023id c4023id) {
        C4009hq c4009hq = null;
        try {
            try {
                if (c4023id.f7392f.m5115d()) {
                    c4023id.f7392f.mo5114a_(true);
                    C4009hq c4009hqM4907a = C4009hq.m4907a(new File(c4023id.f7387a), c4023id.f7388b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrM5076a = m5076a(c4009hqM4907a, c4023id, arrayList);
                        if (bArrM5076a != null && bArrM5076a.length != 0) {
                            C3986gu c3986gu = new C3986gu(bArrM5076a, c4023id.f7389c);
                            C4012ht.m4964a();
                            JSONObject jSONObject = new JSONObject(new String(C4012ht.m4966a(c3986gu).f7381a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                AbstractC4043ix abstractC4043ix = c4023id.f7392f;
                                if (abstractC4043ix != null) {
                                    abstractC4043ix.mo5113a_(bArrM5076a.length);
                                }
                                if (c4023id.f7392f.mo4678a() < Integer.MAX_VALUE) {
                                    m5073a(c4009hqM4907a, arrayList);
                                } else {
                                    try {
                                        c4009hqM4907a.m4932d();
                                    } catch (Throwable th) {
                                        C3987gv.m4789b(th, "ofm", "dlo");
                                    }
                                }
                                return bArrM5076a.length;
                            }
                            c4009hq = c4009hqM4907a;
                        }
                        if (c4009hqM4907a != null) {
                            try {
                                c4009hqM4907a.close();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        c4009hq = c4009hqM4907a;
                        try {
                            C3987gv.m4789b(th, "leg", "uts");
                            if (c4009hq != null) {
                                c4009hq.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (c4009hq != null) {
                                try {
                                    c4009hq.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (c4009hq != null) {
            c4009hq.close();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5076a(C4009hq c4009hq, C4023id c4023id, List<String> list) {
        try {
            File fileM4928b = c4009hq.m4928b();
            if (fileM4928b != null && fileM4928b.exists()) {
                int length = 0;
                for (String str : fileM4928b.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrM5105a = C4030ik.m5105a(c4009hq, str2);
                        length += bArrM5105a.length;
                        list.add(str2);
                        if (length > c4023id.f7392f.mo4678a()) {
                            break;
                        }
                        c4023id.f7393g.mo5107b(bArrM5105a);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return c4023id.f7393g.m5110a();
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "leg", "gCo");
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    public static void m5073a(C4009hq c4009hq, List<String> list) {
        if (c4009hq != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    c4009hq.m4930c(it.next());
                }
                c4009hq.close();
            } catch (Throwable th) {
                C3987gv.m4789b(th, "ofm", "dlo");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5075a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "leg", IAdInterListener.AdReqParam.FET);
            return false;
        }
    }
}
