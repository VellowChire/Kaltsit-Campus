package com.kwad.sdk.crash.handler;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.InterfaceC15268f;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.C15307f;
import com.kwad.sdk.crash.report.InterfaceC15306e;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.p1162m.C15441b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.crash.handler.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15283c extends AbstractC15282b {
    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final int getCrashType() {
        return 1;
    }

    public /* synthetic */ C15283c(byte b) {
        this();
    }

    private C15283c() {
    }

    /* JADX INFO: renamed from: Qs */
    public static C15283c m69716Qs() {
        return a.bev;
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final void init(File file, InterfaceC15268f interfaceC15268f, InterfaceC15306e interfaceC15306e) {
        super.init(file, interfaceC15268f, interfaceC15306e);
        if (C15267e.m69696Qd().isDebug()) {
            AbstractC15282b.initBackupDir(new File("sdcard/kwad_ex/java_crash/dump"));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m69718a(@NonNull Throwable th, @NonNull ExceptionMessage exceptionMessage, @Nullable Context context) throws Throwable {
        m69717a(th, exceptionMessage, context, ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu());
    }

    /* JADX INFO: renamed from: a */
    private void m69717a(@NonNull Throwable th, @NonNull ExceptionMessage exceptionMessage, @Nullable Context context, boolean z) throws Throwable {
        boolean z2;
        int andIncrement = this.mIndex.getAndIncrement();
        File file = this.mDumpDir;
        File file2 = this.mLogcatFile;
        File file3 = this.mJavaTraceFile;
        File file4 = this.mMemoryInfoFile;
        InterfaceC15306e uploader = getUploader();
        try {
            exceptionMessage.mCrashDetail = th.toString();
            if (this.mLogDir.exists() || this.mLogDir.mkdirs()) {
                z2 = true;
            } else {
                exceptionMessage.mErrorMessage += "create " + m69716Qs().mLogDir.getPath() + " failed!\n";
                z2 = false;
            }
            if (file == null || andIncrement != 0) {
                try {
                    file = new File(this.mLogDir, AbstractC15282b.FILE_NAME_BASE + "-" + andIncrement + ".dump");
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        exceptionMessage.mErrorMessage += th;
                        try {
                            String string = exceptionMessage.toJson().toString();
                            if (z2) {
                                C15325g.m69844a(file, string);
                                C15325g.m69833H(file3);
                                C15325g.m69831F(file2);
                                if (C15267e.m69696Qd().isDebug()) {
                                    backupLogFiles(this.mLogDir);
                                }
                                if (uploader != null) {
                                    exceptionMessage.toString();
                                    if (z) {
                                        CountDownLatch countDownLatch = new CountDownLatch(1);
                                        reportException(new File[]{file}, countDownLatch);
                                        try {
                                            countDownLatch.await(5L, TimeUnit.SECONDS);
                                        } catch (InterruptedException unused) {
                                        }
                                    } else {
                                        uploadRemainingExceptions();
                                    }
                                }
                                C15325g.m69834I(file4);
                            } else if (uploader != null) {
                                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "uploader.uploadEvent(message);");
                                CountDownLatch countDownLatch2 = z ? new CountDownLatch(1) : null;
                                uploader.mo69618a(exceptionMessage, countDownLatch2);
                                exceptionMessage.toString();
                                if (countDownLatch2 != null) {
                                    try {
                                        countDownLatch2.await(5L, TimeUnit.SECONDS);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                            }
                            C15441b.m70245TD().m70269hx(exceptionMessage.mCrashDetail);
                            return;
                        } catch (Throwable th3) {
                            if (uploader != null) {
                                try {
                                    C15325g.m69868x(th3);
                                    return;
                                } catch (Exception unused3) {
                                    return;
                                }
                            }
                            return;
                        }
                    } finally {
                    }
                }
            }
            if (file2 == null || andIncrement != 0) {
                file2 = new File(this.mLogDir, AbstractC15282b.FILE_NAME_BASE + "-" + andIncrement + ".log");
            }
            if (file3 == null || andIncrement != 0) {
                file3 = new File(this.mLogDir, AbstractC15282b.FILE_NAME_BASE + "-" + andIncrement + ".jtrace");
            }
            if (file4 == null || andIncrement != 0) {
                file4 = new File(this.mLogDir, AbstractC15282b.FILE_NAME_BASE + "-" + andIncrement + ".minfo");
            }
            C15325g.m69856b(th, exceptionMessage, context);
            C15325g.m69837a(exceptionMessage, getCrashType());
            InterfaceC15268f interfaceC15268f = this.mExceptionListener;
            if (interfaceC15268f != null) {
                interfaceC15268f.mo63085a(getCrashType(), exceptionMessage);
            }
            try {
                String string2 = exceptionMessage.toJson().toString();
                if (z2) {
                    C15325g.m69844a(file, string2);
                    C15325g.m69833H(file3);
                    C15325g.m69831F(file2);
                    if (C15267e.m69696Qd().isDebug()) {
                        backupLogFiles(this.mLogDir);
                    }
                    if (uploader != null) {
                        exceptionMessage.toString();
                        if (z) {
                            CountDownLatch countDownLatch3 = new CountDownLatch(1);
                            reportException(new File[]{file}, countDownLatch3);
                            try {
                                countDownLatch3.await(5L, TimeUnit.SECONDS);
                            } catch (InterruptedException unused4) {
                            }
                        } else {
                            uploadRemainingExceptions();
                        }
                    }
                    C15325g.m69834I(file4);
                } else if (uploader != null) {
                    C14994c.m68247d("AnrAndNativeAdExceptionCollector", "uploader.uploadEvent(message);");
                    CountDownLatch countDownLatch4 = z ? new CountDownLatch(1) : null;
                    uploader.mo69618a(exceptionMessage, countDownLatch4);
                    exceptionMessage.toString();
                    if (countDownLatch4 != null) {
                        try {
                            countDownLatch4.await(5L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused5) {
                        }
                    }
                }
                C15441b.m70245TD().m70269hx(exceptionMessage.mCrashDetail);
            } catch (Throwable th4) {
                if (uploader != null) {
                    try {
                        C15325g.m69868x(th4);
                    } catch (Exception unused6) {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            z2 = true;
        }
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final void reportException(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch) {
        C15307f c15307f = new C15307f();
        c15307f.m69780a(getUploader());
        for (File file : fileArr) {
            c15307f.mo69782a(file, countDownLatch);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.handler.c$a */
    public static class a {
        private static final C15283c bev = new C15283c(0);
    }
}
