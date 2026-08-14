package com.anythink.core.common.res;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5208v;
import com.anythink.core.common.res.C5086a;
import com.baidu.mobads.sdk.internal.C5735bn;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.res.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5094d {

    /* JADX INFO: renamed from: a */
    public static final String f16966a = "about:blank";

    /* JADX INFO: renamed from: d */
    public static final String f16967d = "foldername";

    /* JADX INFO: renamed from: f */
    private static final String f16968f = "anythink_internal_resouce";

    /* JADX INFO: renamed from: g */
    private static final String f16969g = "anythink_custom_resouce";

    /* JADX INFO: renamed from: h */
    private static final String f16970h = "anythink_internal_extra_resource";

    /* JADX INFO: renamed from: i */
    private static final String f16971i = "anythink_internal_video_resource";

    /* JADX INFO: renamed from: j */
    private static final String f16972j = "anythink_internal_html_resouce";

    /* JADX INFO: renamed from: k */
    private static final String f16973k = "anythink_internal_html_template";

    /* JADX INFO: renamed from: l */
    private static volatile C5094d f16974l;

    /* JADX INFO: renamed from: m */
    private Context f16978m;

    /* JADX INFO: renamed from: n */
    private File f16979n;

    /* JADX INFO: renamed from: e */
    private final String f16977e = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<Integer, C5086a> f16975b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    final long f16976c = C5735bn.f21294e;

    private C5094d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f16978m = applicationContext;
        this.f16979n = C5208v.m14739a(applicationContext);
    }

    /* JADX INFO: renamed from: a */
    public static C5094d m13569a(Context context) {
        if (f16974l == null) {
            synchronized (C5094d.class) {
                try {
                    if (f16974l == null) {
                        f16974l = new C5094d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16974l;
    }

    /* JADX INFO: renamed from: c */
    private String m13575c() {
        return this.f16979n.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    private String m13570a(String str, C4682x c4682x, AbstractC4681w abstractC4681w) {
        FileOutputStream fileOutputStream;
        byte[] bytes;
        File file = new File(this.f16979n, f16972j);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, c4682x.f13647f + "_" + abstractC4681w.m10495i() + ".html");
        try {
            bytes = str.getBytes(SymbolExpUtil.CHARSET_UTF8);
            fileOutputStream = new FileOutputStream(file2);
        } catch (Throwable unused) {
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(bytes, 0, bytes.length);
            String string = file2.toURI().toString();
            try {
                fileOutputStream.close();
                return string;
            } catch (Throwable unused2) {
                return string;
            }
        } catch (Throwable unused3) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable unused4) {
                }
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13571a(C4682x c4682x, AbstractC4681w abstractC4681w) {
        try {
            File file = new File(new File(this.f16979n, f16972j), c4682x.f13647f + "_" + abstractC4681w.m10495i() + ".html");
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13581a() {
        File[] fileArrListFiles;
        try {
            File file = new File(this.f16979n, f16972j);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.isFile() && System.currentTimeMillis() - file2.lastModified() > 86400000) {
                        file2.delete();
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13573b() {
        try {
            long jM8312e = C4569s.m8182b().m8312e(1);
            String strM13579a = m13569a(C4569s.m8182b().m8317g()).m13579a(1);
            long jM14738a = C5208v.m14738a(strM13579a);
            if (jM14738a <= 0 || jM14738a <= jM8312e * 1.5d) {
                return;
            }
            File[] fileArrListFiles = new File(strM13579a).listFiles();
            ArrayList arrayList = new ArrayList();
            if (fileArrListFiles != null) {
                Collections.addAll(arrayList, fileArrListFiles);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    File file = (File) arrayList.get(i);
                    if (jCurrentTimeMillis - file.lastModified() > C5735bn.f21294e) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private File m13572b(C4682x c4682x, AbstractC4681w abstractC4681w) {
        File file = new File(new File(this.f16979n, f16972j), c4682x.f13647f + "_" + abstractC4681w.m10495i() + ".html");
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13582a(int i, String str, InputStream inputStream) throws Throwable {
        OutputStream outputStream;
        if (str == null || inputStream == null) {
            return false;
        }
        String strM13579a = m13579a(i);
        if (TextUtils.isEmpty(strM13579a)) {
            return false;
        }
        File file = new File(strM13579a);
        if (!file.exists()) {
            file.mkdirs();
        }
        C5086a c5086aM13568a = m13568a(i, file);
        if (c5086aM13568a == null) {
            return false;
        }
        C5086a.a aVar = null;
        outputStreamM13464a = null;
        outputStreamM13464a = null;
        OutputStream outputStreamM13464a = null;
        OutputStream outputStream2 = null;
        try {
            try {
                C5086a.c cVarM13455a = c5086aM13568a.m13455a(str);
                if (cVarM13455a == null) {
                    C5086a.a aVarM13456b = c5086aM13568a.m13456b(str);
                    if (aVarM13456b != null) {
                        try {
                            outputStreamM13464a = aVarM13456b.m13464a(0);
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                outputStreamM13464a.write(bArr, 0, i2);
                            }
                            aVarM13456b.m13465a();
                            outputStreamM13464a.close();
                        } catch (Exception unused) {
                            OutputStream outputStream3 = outputStreamM13464a;
                            aVar = aVarM13456b;
                            outputStream = outputStream3;
                            if (aVar != null) {
                                try {
                                    try {
                                        aVar.m13466b();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } catch (Throwable th) {
                                    outputStream2 = outputStream;
                                    th = th;
                                    if (outputStream2 != null) {
                                    }
                                    throw th;
                                }
                            }
                            if (outputStream == null) {
                                return false;
                            }
                            try {
                                outputStream.close();
                                return false;
                            } catch (IOException unused2) {
                                return false;
                            }
                        }
                    }
                } else {
                    cVarM13455a.m13483a().close();
                }
                if (outputStreamM13464a != null) {
                    try {
                        outputStreamM13464a.close();
                    } catch (IOException unused3) {
                    }
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m13578a(int i, String str) {
        InputStream inputStreamM13483a;
        if (i != 4) {
            String strM13579a = m13579a(i);
            if (TextUtils.isEmpty(strM13579a)) {
                return null;
            }
            File file = new File(strM13579a);
            if (!file.exists()) {
                file.mkdirs();
            }
            C5086a c5086aM13568a = m13568a(i, file);
            if (c5086aM13568a != null) {
                try {
                    C5086a.c cVarM13455a = c5086aM13568a.m13455a(str);
                    if (cVarM13455a != null && (inputStreamM13483a = cVarM13455a.m13483a()) != null) {
                        return (FileInputStream) inputStreamM13483a;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        try {
            return new FileInputStream(new File(m13583b(4, str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized C5086a m13568a(int i, File file) {
        C5086a c5086aM13422a;
        c5086aM13422a = this.f16975b.get(Integer.valueOf(i));
        if (c5086aM13422a == null) {
            try {
                c5086aM13422a = C5086a.m13422a(file, C4569s.m8182b().m8312e(i));
                this.f16975b.put(Integer.valueOf(i), c5086aM13422a);
            } catch (Throwable th) {
                if (C4569s.m8182b().m8231H()) {
                    Log.e(this.f16977e, "Create DiskCache error.");
                    th.printStackTrace();
                }
            }
        }
        return c5086aM13422a;
    }

    /* JADX INFO: renamed from: a */
    public final String m13579a(int i) {
        String str;
        if (i == 1) {
            str = f16968f;
        } else if (i == 3) {
            str = f16970h;
        } else if (i == 4) {
            str = f16971i;
        } else if (i != 5 && i != 6) {
            str = f16969g;
        } else {
            str = f16973k;
        }
        return new File(this.f16979n, str).getAbsolutePath();
    }

    /* JADX INFO: renamed from: b */
    private boolean m13574b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(m13583b(5, str)).exists();
    }

    /* JADX INFO: renamed from: b */
    public final String m13583b(int i, String str) {
        return m13579a(i) + File.separator + m13576c(i, str);
    }

    /* JADX INFO: renamed from: c */
    private static String m13576c(int i, String str) {
        if (i == 4) {
            return str;
        }
        if (i == 5) {
            return str + ".zip";
        }
        if (i == 6) {
            return str;
        }
        return str + ".0";
    }

    /* JADX INFO: renamed from: d */
    private void m13577d(int i, String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (i != 4) {
                file = new File(m13579a(i) + File.separator + str + ".0");
            } else {
                file = new File(m13579a(i) + File.separator + str);
            }
            file.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m13580a(String str) {
        String strM13583b = m13583b(6, C5200n.m14597a(str));
        try {
            if (new File(strM13583b).exists()) {
                String str2 = strM13583b + File.separator + "index.html";
                return !new File(str2).exists() ? "" : str2;
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
