package com.taobao.android.sopatch.utils;

import android.text.TextUtils;
import com.taobao.android.sopatch.logger.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes6.dex */
public class MD5Utils {
    public static String getFileMD5(File file) {
        byte[] bArr;
        FileInputStream fileInputStream;
        if (file != null) {
            try {
                if (file.exists() && file.isFile() && file.length() > 0) {
                    try {
                        bArr = new byte[1024];
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        fileInputStream = new FileInputStream(file);
                        while (true) {
                            try {
                                int i = fileInputStream.read(bArr, 0, 1024);
                                if (i != -1) {
                                    messageDigest.update(bArr, 0, i);
                                } else {
                                    String md52String = getMd52String(messageDigest);
                                    CloseableUtils.close(fileInputStream);
                                    return md52String;
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                CloseableUtils.close(fileInputStream);
                                return null;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableUtils.close(null);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                Logger.printThrowable(th3);
            }
        }
        return null;
    }

    public static String getStringMD5(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes();
            messageDigest.update(bytes, 0, bytes.length);
            return getMd52String(messageDigest);
        } catch (Exception e) {
            Logger.printThrowable(e);
            return null;
        }
    }

    public static String getMd52String(MessageDigest messageDigest) {
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        int length = bArrDigest.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArrDigest[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append(0);
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString().toLowerCase();
    }
}
