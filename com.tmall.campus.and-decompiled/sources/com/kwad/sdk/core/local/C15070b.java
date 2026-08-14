package com.kwad.sdk.core.local;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.C15568aw;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.kwad.sdk.core.local.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15070b {
    /* JADX INFO: renamed from: a */
    public static LocalWriteResult m68561a(Context context, String str, byte[] bArr, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m68563b(context, str, bArr, str2);
        }
        return m68562a(context, bArr, str2 + "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: a */
    private static LocalWriteResult m68562a(Context context, byte[] bArr, String str) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        LocalWriteResult localWriteResult;
        if (C15568aw.m71051aA(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), (String) str));
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.flush();
                        localWriteResult = LocalWriteResult.SUCCESS;
                        C15320b.closeQuietly(fileOutputStream);
                        str = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        LocalWriteResult localWriteResult2 = LocalWriteResult.FAIL;
                        C14994c.printStackTraceOnly(e);
                        C15320b.closeQuietly(fileOutputStream);
                        localWriteResult = localWriteResult2;
                        str = fileOutputStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly((Closeable) str);
                    throw th;
                }
            } catch (Exception e3) {
                fileOutputStream = null;
                e = e3;
            } catch (Throwable th3) {
                str = 0;
                th = th3;
                C15320b.closeQuietly((Closeable) str);
                throw th;
            }
            return localWriteResult;
        }
        return LocalWriteResult.PERMISSION_DENIED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.ContentResolver] */
    /* JADX INFO: renamed from: b */
    private static LocalWriteResult m68563b(Context context, String str, byte[] bArr, String str2) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        LocalWriteResult localWriteResult = LocalWriteResult.FAIL;
        ?? r1 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        ?? contentResolver = context.getContentResolver();
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", str);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(r1, contentValues);
        if (uriInsert == null) {
            return localWriteResult;
        }
        ?? r0 = 0;
        try {
            try {
                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                try {
                    outputStreamOpenOutputStream.write(bArr);
                    outputStreamOpenOutputStream.flush();
                    outputStreamOpenOutputStream.close();
                    r1 = outputStreamOpenOutputStream;
                } catch (Exception e) {
                    e = e;
                    C14994c.printStackTraceOnly(e);
                    r1 = outputStreamOpenOutputStream;
                }
            } catch (Throwable th) {
                th = th;
                r0 = r1;
                C15320b.closeQuietly((Closeable) r0);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            outputStreamOpenOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly((Closeable) r0);
            throw th;
        }
        C15320b.closeQuietly((Closeable) r1);
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uriInsert, contentValues, null, null);
        return LocalWriteResult.SUCCESS;
    }
}
