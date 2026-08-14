package com.beizi.fusion;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.j */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6294j implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private final Context f24636a;

    /* JADX INFO: renamed from: b */
    private Thread.UncaughtExceptionHandler f24637b;

    /* JADX INFO: renamed from: com.beizi.fusion.j$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Throwable f24638a;

        /* JADX INFO: renamed from: b */
        private final Context f24639b;

        /* JADX INFO: renamed from: a */
        private boolean m22188a(String str) {
            return str.contains("biz.beizi.adn") || str.contains("xyz.adscope.common");
        }

        /* JADX INFO: renamed from: b */
        private void m22189b(String str) {
            if (TextUtils.isEmpty(str) || !m22188a(str)) {
                return;
            }
            AbstractC6479p0.m23557a(this.f24639b, C6294j.m22178b(AbstractC6379m0.m22877a()), "asnpCause", true);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String strM22186a = m22186a(this.f24638a);
            m22189b(strM22186a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM22185a = m22185a();
            try {
                if (TextUtils.isEmpty(strM22185a)) {
                    return;
                }
                m22187a(String.format(strM22185a, Thread.currentThread().getId() + "t" + AbstractC6530qn.m24025b(), Long.valueOf(jCurrentTimeMillis)), jCurrentTimeMillis, strM22186a);
            } catch (IOException e) {
                AbstractC6556rm.m24193a(e);
            }
        }

        private b(Context context, Throwable th) {
            this.f24639b = context;
            this.f24638a = th;
        }

        /* JADX INFO: renamed from: a */
        private String m22185a() {
            File fileM21004a = AbstractC6163e8.m21004a(this.f24639b);
            if (fileM21004a == null) {
                return "";
            }
            String str = fileM21004a.getPath() + "/AdScope/crash/log/";
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.mkdirs();
                } catch (Exception unused) {
                    return "";
                }
            }
            return str + "asnp_crash_%s_%d.trace";
        }

        /* JADX INFO: renamed from: a */
        private String m22186a(Throwable th) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            return stringWriter.toString();
        }

        /* JADX INFO: renamed from: a */
        private void m22187a(String str, long j, String str2) throws Throwable {
            AbstractC6163e8.m21008a(str, j, str2);
        }
    }

    public C6294j(Context context) {
        this.f24636a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    private void m22180b(Throwable th) {
        AbstractC6556rm.m24195b("ASNPCrashHandler", "handle uncaught exception..." + th.getMessage());
        m22177a(th);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m22183c(Context context) {
        return AbstractC6479p0.m23563b(context, m22178b(AbstractC6379m0.m22877a()), "asnpCause");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m22180b(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f24637b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22184a() {
        this.f24637b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m22178b(String str) {
        return String.format("asnpCrash_%s", str);
    }

    /* JADX INFO: renamed from: a */
    private void m22177a(Throwable th) {
        Thread thread = new Thread(new b(this.f24636a, th));
        thread.setPriority(10);
        thread.start();
        try {
            thread.join(1000L);
        } catch (InterruptedException e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List m22179b(Context context) throws Throwable {
        File[] fileArrListFiles;
        final File fileM22174a = m22174a(context);
        if (fileM22174a == null || !fileM22174a.exists() || (fileArrListFiles = fileM22174a.listFiles(new FileFilter() { // from class: com.beizi.fusion.j$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C6294j.m22181b(file);
            }
        })) == null || fileArrListFiles.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.exists()) {
                String strM21012b = AbstractC6163e8.m21012b(file);
                if (!TextUtils.isEmpty(strM21012b)) {
                    arrayList.add(new C6301j6(strM21012b, m22175a(file)));
                }
            }
        }
        Runnable runnable = new Runnable() { // from class: com.beizi.fusion.j$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6163e8.m21006a(fileM22174a, (Set) null);
            }
        };
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(context);
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21090a(runnable);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static File m22174a(Context context) {
        File fileM21004a = AbstractC6163e8.m21004a(context);
        if (fileM21004a == null) {
            return null;
        }
        File file = new File(fileM21004a.getPath() + "/AdScope/crash/log/");
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m22175a(File file) {
        if (file != null) {
            String name = file.getName();
            if (!TextUtils.isEmpty(name)) {
                return name.substring(name.lastIndexOf("_") + 1, name.lastIndexOf("."));
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m22181b(File file) {
        String name = file.getName();
        return !TextUtils.isEmpty(name) && name.endsWith(".trace");
    }
}
