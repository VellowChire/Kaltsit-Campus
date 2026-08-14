package com.kwad.sdk.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15537a {
    @Nullable
    @WorkerThread
    public static byte[] getFileMD5Digest(File file) {
        MessageDigest messageDigest;
        byte[] bArr;
        if (file == null) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                bArr = new byte[4096];
            } catch (Exception e) {
                C14994c.m68250e("FileMD5Utils", "getting file md5 digest error.", e);
                C15320b.closeQuietly(fileInputStream);
                return null;
            }
        } catch (Throwable th) {
            C15320b.closeQuietly(fileInputStream);
            throw th;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                messageDigest.update(bArr, 0, i);
            } else {
                byte[] bArrDigest = messageDigest.digest();
                C15320b.closeQuietly(fileInputStream);
                return bArrDigest;
            }
            C15320b.closeQuietly(fileInputStream);
            throw th;
        }
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: hD */
    public static byte[] m70679hD(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getFileMD5Digest(new File(str));
    }

    @Nullable
    @WorkerThread
    public static String getFileMD5(File file) {
        try {
            byte[] fileMD5Digest = getFileMD5Digest(file);
            if (fileMD5Digest != null && fileMD5Digest.length != 0) {
                return C15559an.toHexString(fileMD5Digest, 0, fileMD5Digest.length);
            }
            return null;
        } catch (IOException e) {
            C14994c.m68250e("FileMD5Utils", "cannot calculate md5 of file", e);
            return null;
        }
    }
}
