package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: renamed from: com.huawei.hms.base.log.c */
/* JADX INFO: compiled from: LogRecord.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12534c {

    /* JADX INFO: renamed from: b */
    public String f53094b;

    /* JADX INFO: renamed from: c */
    public String f53095c;

    /* JADX INFO: renamed from: d */
    public int f53096d;

    /* JADX INFO: renamed from: g */
    public String f53099g;

    /* JADX INFO: renamed from: h */
    public int f53100h;

    /* JADX INFO: renamed from: i */
    public int f53101i;

    /* JADX INFO: renamed from: j */
    public int f53102j;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f53093a = new StringBuilder();

    /* JADX INFO: renamed from: e */
    public long f53097e = 0;

    /* JADX INFO: renamed from: f */
    public long f53098f = 0;

    public C12534c(int i, String str, int i2, String str2) {
        this.f53095c = "HMS";
        this.f53102j = i;
        this.f53094b = str;
        this.f53096d = i2;
        if (str2 != null) {
            this.f53095c = str2;
        }
        m56397b();
    }

    /* JADX INFO: renamed from: a */
    public static String m56392a(int i) {
        return i != 3 ? i != 4 ? i != 5 ? i != 6 ? String.valueOf(i) : ExifInterface.LONGITUDE_EAST : ExifInterface.LONGITUDE_WEST : "I" : "D";
    }

    /* JADX INFO: renamed from: b */
    public final C12534c m56397b() {
        this.f53097e = System.currentTimeMillis();
        Thread threadCurrentThread = Thread.currentThread();
        this.f53098f = threadCurrentThread.getId();
        this.f53100h = Process.myPid();
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        int length = stackTrace.length;
        int i = this.f53102j;
        if (length > i) {
            StackTraceElement stackTraceElement = stackTrace[i];
            this.f53099g = stackTraceElement.getFileName();
            this.f53101i = stackTraceElement.getLineNumber();
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m56399c() {
        StringBuilder sb = new StringBuilder();
        m56398b(sb);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        m56398b(sb);
        m56396a(sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public <T> C12534c m56393a(T t) {
        this.f53093a.append(t);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C12534c m56394a(Throwable th) {
        m56393a('\n').m56393a(Log.getStackTraceString(th));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m56395a() {
        StringBuilder sb = new StringBuilder();
        m56396a(sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final StringBuilder m56396a(StringBuilder sb) {
        sb.append(' ');
        sb.append(this.f53093a.toString());
        return sb;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m56398b(StringBuilder sb) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb.append('[');
        sb.append(simpleDateFormat.format(Long.valueOf(this.f53097e)));
        String strM56392a = m56392a(this.f53096d);
        sb.append(' ');
        sb.append(strM56392a);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(this.f53095c);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(this.f53094b);
        sb.append(' ');
        sb.append(this.f53100h);
        sb.append(':');
        sb.append(this.f53098f);
        sb.append(' ');
        sb.append(this.f53099g);
        sb.append(':');
        sb.append(this.f53101i);
        sb.append(']');
        return sb;
    }
}
