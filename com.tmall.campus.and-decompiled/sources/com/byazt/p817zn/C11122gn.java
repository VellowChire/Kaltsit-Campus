package com.byazt.p817zn;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.cxp.C7461dt;
import com.byazt.cxp.C7462i;
import com.byazt.cxp.C7463t;
import com.byazt.p399gv.C8065dt;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p572os.C9365a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p699ui.C10219vf;
import com.byazt.p763xd.C10673y;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.xft.C10707dt;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zn.gn */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 1750})
public class C11122gn {

    /* JADX INFO: renamed from: vf */
    public String f50983vf;

    /* JADX INFO: renamed from: vf */
    public static C11122gn m54352vf() {
        return new C11122gn();
    }

    private C11122gn() {
        m54350a();
    }

    /* JADX INFO: renamed from: a */
    private void m54350a() {
        File fileM41058vf;
        Context context = C9390c.getContext();
        if (context == null) {
            return;
        }
        try {
            if ("mounted".equals(C8065dt.m36149vf()) && (fileM41058vf = C8821mj.m41058vf(context, "TTCache", false, null)) != null) {
                fileM41058vf.mkdirs();
                this.f50983vf = fileM41058vf.getPath();
            }
            if (TextUtils.isEmpty(this.f50983vf)) {
                File file = new File(C8821mj.m41059vf(context, false, null), "TTCache");
                file.mkdirs();
                this.f50983vf = file.getPath();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54354vf(Thread thread, Throwable th, String str) {
        boolean zContains = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                if (TextUtils.isEmpty(str)) {
                    str = TTAdConstant.class.getPackage().getName();
                }
                zContains = string.contains(str);
            }
            C10707dt.m52517vf().m52521vf(thread, th);
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
        if (zContains) {
            m54353vf(thread, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m54353vf(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        boolean z;
        int i;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.f50983vf)) {
                m54350a();
            }
            if (TextUtils.isEmpty(this.f50983vf)) {
                return;
            }
            File file = new File(this.f50983vf, "tt_crash_count.properties");
            if (file.exists() && file.isFile() && file.canRead()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream3);
                    String property = properties.getProperty("crash_count", "0");
                    String property2 = properties.getProperty("crash_last_time", "0");
                    int iIntValue = Integer.valueOf(property).intValue();
                    int i2 = 0;
                    boolean z2 = true;
                    if (System.currentTimeMillis() - Long.valueOf(property2).longValue() < 300000) {
                        i = iIntValue + 1;
                        z = false;
                    } else {
                        z = true;
                        i = 1;
                    }
                    if (i < 3) {
                        z2 = false;
                    }
                    if (!z2) {
                        i2 = i;
                    }
                    C8826qa.m41125dt("TTCrashHandler", "==" + i2 + ", " + z2 + ", " + z);
                    if (z2) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    } else {
                        properties.setProperty("crash_count", String.valueOf(i2));
                        if (z) {
                            properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                        }
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            properties.store(fileOutputStream, "tt_crash_info");
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            C8826qa.m41128t("TTCrashHandler", "crash count error", th);
                            if (fileInputStream != null) {
                            }
                            if (fileOutputStream == null) {
                            }
                        }
                    }
                    if (z2) {
                        m54351t();
                    }
                    fileOutputStream = fileOutputStream2;
                    fileInputStream2 = fileInputStream3;
                    if (fileInputStream2 != null) {
                    }
                    if (fileOutputStream == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } else {
                Properties properties2 = new Properties();
                properties2.setProperty("crash_count", "1");
                properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties2.store(fileOutputStream, "tt_crash_info");
                    C8826qa.m41125dt("TTCrashHandler", "==first");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        C8826qa.m41128t("TTCrashHandler", "crash count error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileOutputStream == null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m54351t() {
        try {
            AbstractC11218vf.m55073vf().mo55054t();
        } catch (Throwable unused) {
        }
        try {
            C10219vf.m49880vf().m49883a();
        } catch (Throwable unused2) {
        }
        try {
            C10673y.m52170a();
        } catch (Throwable unused3) {
        }
        try {
            C8102a.m36382a();
            C9365a.m44260a().m44269w();
        } catch (Throwable unused4) {
        }
        try {
            Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
            if (functionM44927po != null) {
                functionM44927po.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Void.class).m43887a());
            }
        } catch (Throwable unused5) {
        }
        try {
            C7463t.m31802vf().m31822z();
            C7461dt.m31667vf().m31688jq();
            C7462i.m31753vf().m31770qa();
        } catch (Throwable unused6) {
        }
    }
}
