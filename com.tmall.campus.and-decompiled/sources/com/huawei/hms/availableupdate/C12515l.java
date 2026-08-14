package com.huawei.hms.availableupdate;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.utils.Checker;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.l */
/* JADX INFO: compiled from: ContentUriHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12515l {

    /* JADX INFO: renamed from: a */
    public Context f53066a;

    /* JADX INFO: renamed from: b */
    public String f53067b;

    /* JADX INFO: renamed from: a */
    public static File m56345a(File file) {
        if (file == null) {
            return null;
        }
        try {
            return file.getCanonicalFile();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m56346b(File file) {
        if (file == null) {
            return null;
        }
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m56353c(String str) {
        int iIndexOf;
        String strM56346b;
        String strM56350a = m56350a();
        if (strM56350a != null && (iIndexOf = str.indexOf(47, 1)) >= 0 && "ContentUriHelper".equals(Uri.decode(str.substring(1, iIndexOf))) && (strM56346b = m56346b(new File(strM56350a, Uri.decode(str.substring(iIndexOf + 1))))) != null && strM56346b.startsWith(strM56350a)) {
            return strM56346b;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m56351a(Context context) {
        if (this.f53066a == null) {
            Checker.checkNonNull(context, "context must not be null.");
            this.f53066a = context;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m56352b(String str) {
        String strM56350a = m56350a();
        if (strM56350a == null || !str.startsWith(strM56350a)) {
            return null;
        }
        return Uri.encode("ContentUriHelper") + DXTemplateNamePathUtil.DIR + str.substring(strM56350a.endsWith("/") ? strM56350a.length() : strM56350a.length() + 1);
    }

    /* JADX INFO: renamed from: a */
    public File m56349a(String str) {
        String strM56350a = m56350a();
        if (strM56350a == null) {
            return null;
        }
        return m56345a(new File(strM56350a, str));
    }

    /* JADX INFO: renamed from: a */
    public final String m56350a() {
        String str;
        Context context = (Context) Checker.assertNonNull(this.f53066a, "mContext is null, call setContext first.");
        synchronized (this) {
            try {
                if (this.f53067b == null) {
                    if (context.getExternalCacheDir() != null) {
                        this.f53067b = m56346b(context.getExternalCacheDir());
                    } else {
                        this.f53067b = m56346b(context.getFilesDir());
                    }
                }
                str = this.f53067b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public Uri m56347a(File file, String str) {
        String strM56352b;
        String strM56346b = m56346b(file);
        if (strM56346b == null || (strM56352b = m56352b(strM56346b)) == null) {
            return null;
        }
        return new Uri.Builder().scheme("content").authority(str).encodedPath(strM56352b).build();
    }

    /* JADX INFO: renamed from: a */
    public File m56348a(Uri uri) {
        String strM56353c;
        String encodedPath = uri.getEncodedPath();
        if (encodedPath == null || (strM56353c = m56353c(encodedPath)) == null) {
            return null;
        }
        return m56345a(new File(strM56353c));
    }
}
