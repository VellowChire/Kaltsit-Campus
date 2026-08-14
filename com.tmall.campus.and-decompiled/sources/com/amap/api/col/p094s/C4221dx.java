package com.amap.api.col.p094s;

import com.amap.api.col.p094s.C4209dl;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.dx */
/* JADX INFO: compiled from: LogEngine.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4221dx {
    /* JADX INFO: renamed from: a */
    public static void m6524a(String str, byte[] bArr, C4220dw c4220dw) throws Throwable {
        C4209dl c4209dlM6357a;
        OutputStream outputStreamM6392a = null;
        try {
            if (m6525a(c4220dw.f8880a, str)) {
                return;
            }
            File file = new File(c4220dw.f8880a);
            if (!file.exists()) {
                file.mkdirs();
            }
            c4209dlM6357a = C4209dl.m6357a(file, c4220dw.f8881b);
            try {
                c4209dlM6357a.m6375a(c4220dw.f8883d);
                byte[] bArrM6354b = c4220dw.f8884e.m6354b(bArr);
                C4209dl.a aVarM6377b = c4209dlM6357a.m6377b(str);
                outputStreamM6392a = aVarM6377b.m6392a();
                outputStreamM6392a.write(bArrM6354b);
                aVarM6377b.m6393b();
                c4209dlM6357a.m6378b();
                try {
                    outputStreamM6392a.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    c4209dlM6357a.close();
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
            c4209dlM6357a = null;
        }
        if (outputStreamM6392a != null) {
            try {
                outputStreamM6392a.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (c4209dlM6357a != null) {
            try {
                c4209dlM6357a.close();
                throw th;
            } catch (Throwable th6) {
                th6.printStackTrace();
                throw th;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public static int m6522a(C4220dw c4220dw) {
        C4209dl c4209dl = null;
        try {
            try {
                if (c4220dw.f8885f.m6558c()) {
                    c4220dw.f8885f.mo6557a(true);
                    C4209dl c4209dlM6357a = C4209dl.m6357a(new File(c4220dw.f8880a), c4220dw.f8881b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrM6526a = m6526a(c4209dlM6357a, c4220dw, arrayList);
                        if (bArrM6526a != null && bArrM6526a.length != 0) {
                            C4196cz c4196cz = new C4196cz(bArrM6526a, c4220dw.f8882c);
                            C4212do.m6413a();
                            JSONObject jSONObject = new JSONObject(new String(C4212do.m6415a(c4196cz).f8874a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                AbstractC4239ep abstractC4239ep = c4220dw.f8885f;
                                if (abstractC4239ep != null) {
                                    abstractC4239ep.mo6554a(bArrM6526a.length);
                                }
                                if (c4220dw.f8885f.mo6556b() < Integer.MAX_VALUE) {
                                    m6523a(c4209dlM6357a, arrayList);
                                } else {
                                    try {
                                        c4209dlM6357a.m6379c();
                                    } catch (Throwable th) {
                                        C4198da.m6321c(th, "ofm", "dlo");
                                    }
                                }
                                return bArrM6526a.length;
                            }
                            c4209dl = c4209dlM6357a;
                        }
                        if (c4209dlM6357a != null) {
                            try {
                                c4209dlM6357a.close();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        c4209dl = c4209dlM6357a;
                        try {
                            C4198da.m6321c(th, "leg", "uts");
                            if (c4209dl != null) {
                                c4209dl.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (c4209dl != null) {
                                try {
                                    c4209dl.close();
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
        if (c4209dl != null) {
            c4209dl.close();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6526a(C4209dl c4209dl, C4220dw c4220dw, List<String> list) {
        try {
            File fileM6374a = c4209dl.m6374a();
            if (fileM6374a != null && fileM6374a.exists()) {
                int length = 0;
                for (String str : fileM6374a.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrM6546a = C4226ec.m6546a(c4209dl, str2);
                        length += bArrM6546a.length;
                        list.add(str2);
                        if (length > c4220dw.f8885f.mo6556b()) {
                            break;
                        }
                        c4220dw.f8886g.mo6548b(bArrM6546a);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return c4220dw.f8886g.m6551a();
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    public static void m6523a(C4209dl c4209dl, List<String> list) {
        if (c4209dl != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    c4209dl.m6380c(it.next());
                }
                c4209dl.close();
            } catch (Throwable th) {
                C4198da.m6321c(th, "ofm", "dlo");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6525a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            C4198da.m6321c(th, "leg", IAdInterListener.AdReqParam.FET);
            return false;
        }
    }
}
