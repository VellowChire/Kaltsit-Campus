package com.kwad.framework.filedownloader.p1068f;

import com.kwad.sdk.crash.utils.C15320b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.e */
/* JADX INFO: loaded from: classes5.dex */
public class C14293e {
    public final int aDs;
    public final long aDt;
    public final boolean aDu;
    public final boolean aDv;
    public final int aDw;
    public final boolean aDx;
    public final boolean aDy;

    public /* synthetic */ C14293e(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.e$a */
    public static class a {
        private static final C14293e aDz = new C14293e(0);
    }

    /* JADX INFO: renamed from: Dz */
    public static C14293e m65884Dz() {
        return a.aDz;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b A[Catch: all -> 0x0051, TryCatch #2 {all -> 0x0051, blocks: (B:7:0x002d, B:8:0x0034, B:9:0x003a, B:10:0x0040, B:11:0x0046, B:12:0x004a, B:34:0x0077, B:36:0x007b, B:38:0x007f, B:39:0x0087), top: B:92:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #2 {all -> 0x0051, blocks: (B:7:0x002d, B:8:0x0034, B:9:0x003a, B:10:0x0040, B:11:0x0046, B:12:0x004a, B:34:0x0077, B:36:0x007b, B:38:0x007f, B:39:0x0087), top: B:92:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C14293e() throws Throwable {
        InputStream inputStream;
        InputStream inputStreamOpen;
        String property;
        String property2;
        String property3;
        String property4;
        String property5;
        String str;
        String property6;
        int i;
        String str2;
        if (C14291c.m65867Dx() == null) {
            throw new IllegalStateException("Please invoke the 'FileDownloader#setup' before using FileDownloader. If you want to register some components on FileDownloader please invoke the 'FileDownloader#setupOnApplicationOnCreate' on the 'Application#onCreate' first.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Properties properties = new Properties();
        try {
            inputStreamOpen = C14291c.m65867Dx().getAssets().open("filedownloader.properties");
            if (inputStreamOpen != null) {
                try {
                    try {
                        properties.load(inputStreamOpen);
                        property = properties.getProperty("http.lenient");
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpen;
                        C15320b.closeQuietly(inputStream);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    property = null;
                    property2 = null;
                    property3 = null;
                    property4 = null;
                    property5 = null;
                    if (!(e instanceof FileNotFoundException)) {
                    }
                    C15320b.closeQuietly(inputStreamOpen);
                    str = property;
                    property6 = null;
                    if (str == null) {
                    }
                    this.aDv = true;
                    if (property2 == null) {
                    }
                    if (property3 != null) {
                    }
                    if (property4 == null) {
                    }
                    if (property5 == null) {
                    }
                    if (property6 == null) {
                    }
                    if (C14292d.aDr) {
                    }
                }
                try {
                    property2 = properties.getProperty("download.min-progress-step");
                } catch (IOException e2) {
                    e = e2;
                    property2 = null;
                    property3 = null;
                    property4 = null;
                    property5 = null;
                    if (!(e instanceof FileNotFoundException)) {
                    }
                    C15320b.closeQuietly(inputStreamOpen);
                    str = property;
                    property6 = null;
                    if (str == null) {
                    }
                    this.aDv = true;
                    if (property2 == null) {
                    }
                    if (property3 != null) {
                    }
                    if (property4 == null) {
                    }
                    if (property5 == null) {
                    }
                    if (property6 == null) {
                    }
                    if (C14292d.aDr) {
                    }
                }
                try {
                    property3 = properties.getProperty("download.min-progress-time");
                    try {
                        property4 = properties.getProperty("download.max-network-thread-count");
                    } catch (IOException e3) {
                        e = e3;
                        property4 = null;
                        property5 = null;
                        if (!(e instanceof FileNotFoundException)) {
                            if (C14292d.aDr) {
                                C14292d.m65880c(C14293e.class, "not found filedownloader.properties", new Object[0]);
                            }
                        } else {
                            e.printStackTrace();
                        }
                        C15320b.closeQuietly(inputStreamOpen);
                        str = property;
                        property6 = null;
                        if (str == null) {
                        }
                        this.aDv = true;
                        if (property2 == null) {
                        }
                        if (property3 != null) {
                        }
                        if (property4 == null) {
                        }
                        if (property5 == null) {
                        }
                        if (property6 == null) {
                        }
                        if (C14292d.aDr) {
                        }
                    }
                    try {
                        property5 = properties.getProperty("file.non-pre-allocation");
                    } catch (IOException e4) {
                        e = e4;
                        property5 = null;
                        if (!(e instanceof FileNotFoundException)) {
                        }
                        C15320b.closeQuietly(inputStreamOpen);
                        str = property;
                        property6 = null;
                        if (str == null) {
                        }
                        this.aDv = true;
                        if (property2 == null) {
                        }
                        if (property3 != null) {
                        }
                        if (property4 == null) {
                        }
                        if (property5 == null) {
                        }
                        if (property6 == null) {
                        }
                        if (C14292d.aDr) {
                        }
                    }
                    try {
                        property6 = properties.getProperty("broadcast.completed");
                        str = property;
                    } catch (IOException e5) {
                        e = e5;
                        if (!(e instanceof FileNotFoundException)) {
                        }
                        C15320b.closeQuietly(inputStreamOpen);
                        str = property;
                        property6 = null;
                    }
                } catch (IOException e6) {
                    e = e6;
                    property3 = null;
                    property4 = null;
                    property5 = null;
                    if (!(e instanceof FileNotFoundException)) {
                    }
                    C15320b.closeQuietly(inputStreamOpen);
                    str = property;
                    property6 = null;
                    if (str == null) {
                    }
                    this.aDv = true;
                    if (property2 == null) {
                    }
                    if (property3 != null) {
                    }
                    if (property4 == null) {
                    }
                    if (property5 == null) {
                    }
                    if (property6 == null) {
                    }
                    if (C14292d.aDr) {
                    }
                }
            } else {
                property6 = null;
                str = null;
                property2 = null;
                property3 = null;
                property4 = null;
                property5 = null;
            }
            C15320b.closeQuietly(inputStreamOpen);
        } catch (IOException e7) {
            e = e7;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
        if (str == null) {
            if (!str.equals("true") && !str.equals("false")) {
                throw new IllegalStateException(C14294f.m65906c("the value of '%s' must be '%s' or '%s'", "http.lenient", "true", "false"));
            }
            this.aDu = str.equals("true");
            i = 0;
        } else {
            i = 0;
            this.aDu = false;
        }
        this.aDv = true;
        if (property2 == null) {
            this.aDs = Math.max(i, Integer.valueOf(property2).intValue());
        } else {
            this.aDs = 65536;
        }
        if (property3 != null) {
            str2 = "the value of '%s' must be '%s' or '%s'";
            this.aDt = 2000L;
        } else {
            str2 = "the value of '%s' must be '%s' or '%s'";
            this.aDt = Math.max(0L, Long.valueOf(property3).longValue());
        }
        if (property4 == null) {
            this.aDw = m65885dd(Integer.valueOf(property4).intValue());
        } else {
            this.aDw = 3;
        }
        if (property5 == null) {
            if (!property5.equals("true") && !property5.equals("false")) {
                throw new IllegalStateException(C14294f.m65906c(str2, "file.non-pre-allocation", "true", "false"));
            }
            this.aDx = property5.equals("true");
        } else {
            this.aDx = false;
        }
        if (property6 == null) {
            if (!property6.equals("true") && !property6.equals("false")) {
                throw new IllegalStateException(C14294f.m65906c(str2, "broadcast.completed", "true", "false"));
            }
            this.aDy = property6.equals("true");
        } else {
            this.aDy = false;
        }
        if (C14292d.aDr) {
            return;
        }
        C14292d.m65879b(C14293e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "http.lenient", Boolean.valueOf(this.aDu), "process.non-separate", true, "download.min-progress-step", Integer.valueOf(this.aDs), "download.min-progress-time", Long.valueOf(this.aDt), "download.max-network-thread-count", Integer.valueOf(this.aDw));
    }

    /* JADX INFO: renamed from: dd */
    public static int m65885dd(int i) {
        if (i > 12) {
            C14292d.m65881d(C14293e.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i), 12, 12);
            return 12;
        }
        if (i > 0) {
            return i;
        }
        C14292d.m65881d(C14293e.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i), 1, 1);
        return 1;
    }
}
