package com.taobao.android.sopatch.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes6.dex */
public class Input2OutputUtils {
    private static final int PAGE_SIZE = 4096;

    public static String input2OutputReturnMd5(InputStream inputStream, OutputStream outputStream) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr, 0, 4096);
            if (i != -1) {
                messageDigest.update(bArr, 0, i);
                outputStream.write(bArr, 0, i);
            } else {
                return MD5Utils.getMd52String(messageDigest);
            }
        }
    }

    public static void input2Output(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr, 0, 4096);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }
}
