package com.smartdigimkt.p1385p3;

import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19253q;
import com.taobao.aranger.constant.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.p3.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18479n {

    /* JADX INFO: renamed from: d */
    public static volatile C18479n f68311d;

    /* JADX INFO: renamed from: a */
    public final String f68312a = C18479n.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f68314c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final File f68313b = AbstractC19253q.m78353a(C19229g.m78213f().m78225d());

    /* JADX INFO: renamed from: a */
    public static C18479n m77464a() {
        if (f68311d == null) {
            synchronized (C18479n.class) {
                try {
                    if (f68311d == null) {
                        f68311d = new C18479n();
                    }
                } finally {
                }
            }
        }
        return f68311d;
    }

    /* JADX INFO: renamed from: b */
    public final String m77472b(String str) {
        String strM77471b = m77471b(6, AbstractC19245i.m78314b(str));
        try {
            if (!new File(strM77471b).exists()) {
                return "";
            }
            String str2 = strM77471b + File.separator + "index.html";
            return !new File(str2).exists() ? "" : str2;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m77463a(int i) {
        if (i != 1 && i != 4 && i != 5) {
            return 26214400L;
        }
        C19111d c19111dM78055c = C19111d.m78055c();
        return ((c19111dM78055c.f70397b == null || c19111dM78055c.f70397b.f70679s == 0) ? Constants.MAX_SIZE : c19111dM78055c.f70397b.f70679s) * 1024;
    }

    /* JADX INFO: renamed from: a */
    public final void m77467a(AbstractC18074c abstractC18074c, C18016a c18016a) {
        try {
            File file = new File(new File(this.f68313b, "sdm_internal_html_resouce"), c18016a.f66593f + "_" + abstractC18074c.f66765a + ".html");
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m77469a(int i, String str, InputStream inputStream) throws Throwable {
        C18467b c18467b;
        C18470e c18470eM77447b;
        byte[] bArr;
        boolean z = false;
        if (str != null && inputStream != null) {
            String strM77470b = m77470b(i);
            if (TextUtils.isEmpty(strM77470b)) {
                return false;
            }
            File file = new File(strM77470b);
            if (!file.exists()) {
                file.mkdirs();
            }
            C18471f c18471fM77465a = m77465a(i, file);
            if (c18471fM77465a != null) {
                C18468c c18468c = null;
                c18467bM77437b = null;
                c18467bM77437b = null;
                C18467b c18467bM77437b = null;
                C18467b c18467b2 = null;
                try {
                    try {
                        c18470eM77447b = c18471fM77465a.m77447b(str);
                    } catch (Throwable th) {
                        th = th;
                        if (c18467b2 != null) {
                            try {
                                c18467b2.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    c18467b = null;
                }
                if (c18470eM77447b == null) {
                    C18468c c18468cM77445a = c18471fM77465a.m77445a(str);
                    if (c18468cM77445a != null) {
                        try {
                            c18467bM77437b = c18468cM77445a.m77437b();
                            bArr = new byte[2048];
                        } catch (Exception e2) {
                            e = e2;
                            C18467b c18467b3 = c18467bM77437b;
                            c18468c = c18468cM77445a;
                            c18467b = c18467b3;
                            try {
                                e.toString();
                                if (c18468c != null) {
                                    try {
                                        C18471f.m77442a(c18468c.f68265c, c18468c, false);
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (c18467b != null) {
                                    c18467bM77437b = c18467b;
                                }
                                return z;
                            } catch (Throwable th2) {
                                c18467b2 = c18467b;
                                th = th2;
                                if (c18467b2 != null) {
                                }
                                throw th;
                            }
                        }
                        while (true) {
                            int i2 = inputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            c18467bM77437b.write(bArr, 0, i2);
                            try {
                                c18467bM77437b.close();
                            } catch (IOException unused2) {
                            }
                        }
                        c18468cM77445a.m77436a();
                        c18467bM77437b.close();
                    }
                } else {
                    c18470eM77447b.f68271a[0].close();
                }
                z = true;
                if (c18467bM77437b != null) {
                    c18467bM77437b.close();
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final String m77470b(int i) {
        String str;
        if (i == 1) {
            str = "sdm_internal_resouce";
        } else if (i == 3) {
            str = "sdm_internal_extra_resource";
        } else if (i == 4) {
            str = "sdm_internal_video_resource";
        } else if (i != 5 && i != 6) {
            str = "sdm_custom_resouce";
        } else {
            str = "sdm_internal_html_template";
        }
        return new File(this.f68313b, str).getAbsolutePath();
    }

    /* JADX INFO: renamed from: b */
    public final String m77471b(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m77470b(i));
        sb.append(File.separator);
        if (i != 4) {
            if (i == 5) {
                str = AbstractC18152a.m77238a(str, ".zip");
            } else if (i != 6) {
                str = AbstractC18152a.m77238a(str, ".0");
            }
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m77466a(int i, String str) {
        InputStream inputStream;
        if (i != 4) {
            String strM77470b = m77470b(i);
            if (TextUtils.isEmpty(strM77470b)) {
                return null;
            }
            File file = new File(strM77470b);
            if (!file.exists()) {
                file.mkdirs();
            }
            C18471f c18471fM77465a = m77465a(i, file);
            if (c18471fM77465a != null) {
                try {
                    C18470e c18470eM77447b = c18471fM77465a.m77447b(str);
                    if (c18470eM77447b != null && (inputStream = c18470eM77447b.f68271a[0]) != null) {
                        return (FileInputStream) inputStream;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        try {
            return new FileInputStream(new File(m77471b(4, str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C18471f m77465a(int i, File file) {
        C18471f c18471fM77440a;
        c18471fM77440a = (C18471f) this.f68314c.get(Integer.valueOf(i));
        if (c18471fM77440a == null) {
            try {
                c18471fM77440a = C18471f.m77440a(file, m77463a(i));
                this.f68314c.put(Integer.valueOf(i), c18471fM77440a);
            } catch (Throwable th) {
                if (C19229g.m78213f().m78231k()) {
                    Log.e(this.f68312a, "Create DiskCache error.");
                    th.printStackTrace();
                }
            }
        }
        return c18471fM77440a;
    }

    /* JADX INFO: renamed from: a */
    public final void m77468a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new File(m77470b(3) + File.separator + str + ".0").delete();
        } catch (Throwable unused) {
        }
    }
}
