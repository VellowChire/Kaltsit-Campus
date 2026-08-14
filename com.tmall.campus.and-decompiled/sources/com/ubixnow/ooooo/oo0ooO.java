package com.ubixnow.ooooo;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: LoaderImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo0ooO {
    private LruCache<String, Bitmap> OooO00o;
    private LruCache<String, byte[]> OooO0O0;
    private String OooO0OO = "";
    private final int OooO0Oo = 10000;

    public oo0ooO(LruCache<String, Bitmap> lruCache, LruCache<String, byte[]> lruCache2) {
        this.OooO00o = lruCache;
        this.OooO0O0 = lruCache2;
    }

    public String OooO00o() {
        return this.OooO0OO;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:119|(8:35|(2:37|(2:114|39))|53|54|(1:56)|117|57|61)(2:49|(1:51))|52|53|54|(0)|117|57|61) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a1, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023e A[Catch: IOException -> 0x023a, TRY_LEAVE, TryCatch #2 {IOException -> 0x023a, blocks: (B:103:0x0236, B:107:0x023e), top: B:112:0x0236 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3 A[Catch: all -> 0x015a, TryCatch #10 {all -> 0x015a, blocks: (B:39:0x0154, B:53:0x0188, B:81:0x01d6, B:83:0x01f3, B:85:0x01f9), top: B:114:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0221 A[Catch: IOException -> 0x021d, TRY_LEAVE, TryCatch #15 {IOException -> 0x021d, blocks: (B:90:0x0219, B:94:0x0221), top: B:121:0x0219 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] OooO0O0(String str, boolean z) throws Throwable {
        byte[] bArr;
        InputStream inputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        File file;
        HttpURLConnection httpURLConnection;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArrOooO0OO = new byte[0];
        try {
            URL url = new URL(str);
            oO00o00O.OooO00o("-----getByteFromUrl-https:---", str);
            boolean z2 = true;
            if (str.startsWith("https")) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new C23657r());
                httpsURLConnection.setInstanceFollowRedirects(true);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setReadTimeout(100);
                httpURLConnection = httpsURLConnection;
            } else {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setConnectTimeout(100);
                httpURLConnection2.setReadTimeout(100);
                httpURLConnection = httpURLConnection2;
            }
            inputStream = httpURLConnection.getInputStream();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("");
                if (inputStream != null) {
                    z2 = false;
                }
                sb.append(z2);
                oO00o00O.OooO00o("-----getByteFromUrl-https:---", sb.toString());
            } catch (Exception e) {
                e = e;
                bArr = bArrOooO0OO;
            } catch (Throwable th2) {
                th = th2;
                bArr = bArrOooO0OO;
            }
        } catch (Exception e2) {
            e = e2;
            bArr = bArrOooO0OO;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bArr = bArrOooO0OO;
            inputStream = null;
        }
        if (inputStream != null) {
            String strOooO0Oo = o0OO000o.OooO0Oo(str);
            String str2 = this.OooO0OO;
            if (!new File(str2).exists()) {
                oO00o00O.OooO00o("mkdirs" + new File(str2).mkdirs());
            }
            fileOutputStream = new FileOutputStream(str2 + "/" + strOooO0Oo + ".tmp");
            try {
                bArr3 = new byte[1024];
            } catch (Exception e3) {
                e = e3;
                bArr2 = bArrOooO0OO;
            } catch (Throwable th4) {
                th = th4;
            }
            while (true) {
                int i = inputStream.read(bArr3);
                if (i == -1) {
                    break;
                }
                bArr2 = bArrOooO0OO;
                try {
                    try {
                        fileOutputStream.write(bArr3, 0, i);
                        bArrOooO0OO = bArr2;
                    } catch (Throwable th5) {
                        th = th5;
                        bArrOooO0OO = bArr2;
                        th = th;
                        oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                        if (bArrOooO0OO != null) {
                            System.gc();
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                                throw th;
                            }
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        fileOutputStream.close();
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    bArrOooO0OO = bArr2;
                    file = null;
                    oO00o00O.OooO00o("getByteFromUrl:", "Exception " + e.getMessage());
                    e.printStackTrace();
                    if (file != null) {
                    }
                    oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                    if (bArrOooO0OO != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
                e = e5;
                bArrOooO0OO = bArr2;
                file = null;
                oO00o00O.OooO00o("getByteFromUrl:", "Exception " + e.getMessage());
                e.printStackTrace();
                if (file != null && file.exists()) {
                    oO00o00O.OooO00o("delete:" + file.delete());
                }
                oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                if (bArrOooO0OO != null) {
                    System.gc();
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                        return null;
                    }
                }
                if (fileOutputStream != null) {
                    return null;
                }
                fileOutputStream.close();
                return null;
            }
            long size = fileOutputStream.getChannel().size();
            bArr2 = bArrOooO0OO;
            file = new File(str2 + "/" + strOooO0Oo + ".tmp");
            try {
                if (size > 0) {
                    if (file.exists()) {
                        File file2 = new File(str2 + "/" + strOooO0Oo);
                        oO00o00O.OooO00o("rename:" + file.renameTo(file2));
                        oO00o00O.OooO00o("read file to cache:" + file2.getAbsolutePath());
                        bArrOooO0OO = OooO0OO(str);
                        if (z) {
                            try {
                                try {
                                    this.OooO0O0.put(str, bArrOooO0OO);
                                } catch (Exception e7) {
                                    e = e7;
                                    oO00o00O.OooO00o("getByteFromUrl:", "Exception " + e.getMessage());
                                    e.printStackTrace();
                                    if (file != null) {
                                    }
                                    oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                                    if (bArrOooO0OO != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                th = th;
                                oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                                if (bArrOooO0OO != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (fileOutputStream == null) {
                                }
                            }
                        }
                    }
                    inputStream.close();
                    httpURLConnection.disconnect();
                    fileOutputStream.close();
                    oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                    if (bArrOooO0OO != null) {
                        System.gc();
                    }
                    inputStream.close();
                    fileOutputStream.close();
                    return bArrOooO0OO;
                }
                if (file.exists()) {
                    oO00o00O.OooO00o("delete:" + file.delete());
                }
                bArrOooO0OO = bArr2;
                inputStream.close();
                httpURLConnection.disconnect();
                fileOutputStream.close();
                oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                if (bArrOooO0OO != null) {
                }
                inputStream.close();
                fileOutputStream.close();
                return bArrOooO0OO;
            } catch (Exception e8) {
                e = e8;
                bArrOooO0OO = bArr2;
            }
        } else {
            bArr = bArrOooO0OO;
            try {
                throw new RuntimeException("stream is null");
            } catch (Exception e9) {
                e = e9;
            } catch (Throwable th7) {
                th = th7;
                th = th;
                bArrOooO0OO = bArr;
                fileOutputStream = null;
                oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
                if (bArrOooO0OO != null) {
                }
                if (inputStream != null) {
                }
                if (fileOutputStream == null) {
                }
            }
        }
        bArrOooO0OO = bArr;
        file = null;
        fileOutputStream = null;
        oO00o00O.OooO00o("getByteFromUrl:", "Exception " + e.getMessage());
        e.printStackTrace();
        if (file != null) {
            oO00o00O.OooO00o("delete:" + file.delete());
        }
        oO00o00O.OooO00o("getByteFromUrl:", AtomString.ATOM_finally);
        if (bArrOooO0OO != null) {
        }
        if (inputStream != null) {
        }
        if (fileOutputStream != null) {
        }
    }

    public byte[] OooO0OO(String str) {
        synchronized (this.OooO0O0) {
            try {
                byte[] bArr = this.OooO0O0.get(str);
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrOooO0Oo = OooO0Oo(str);
                if (bArrOooO0Oo != null) {
                    this.OooO0O0.put(str, bArrOooO0Oo);
                }
                return bArrOooO0Oo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public byte[] OooO0Oo(String str) {
        String str2 = this.OooO0OO + "/" + o0OO000o.OooO0Oo(str);
        try {
            if (!new File(str2).exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(str2);
            byte[] bArrOooO00o = OooO00o(fileInputStream);
            fileInputStream.close();
            return bArrOooO00o;
        } catch (Exception unused) {
            return null;
        }
    }

    public void OooO0o0(String str) {
        this.OooO0OO = str;
    }

    public void OooO00o(String str, Bitmap bitmap) throws Throwable {
        String strOooO0Oo;
        String str2;
        String str3;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    oO00o00O.OooO00o("Save BitmapReady to save picture");
                    strOooO0Oo = o0OO000o.OooO0Oo(str);
                    str2 = this.OooO0OO;
                    if (!new File(str2).exists()) {
                        oO00o00O.OooO00o("file mkdirs:" + new File(str2).mkdirs());
                    }
                    str3 = str2 + "/" + strOooO0Oo + ".tmp";
                    fileOutputStream = new FileOutputStream(str3);
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            long size = fileOutputStream.getChannel().size();
            File file = new File(str3);
            if (file.exists() && size > 0) {
                boolean zRenameTo = file.renameTo(new File(str2 + "/" + strOooO0Oo));
                StringBuilder sb = new StringBuilder();
                sb.append("file rename:");
                sb.append(zRenameTo);
                oO00o00O.OooO00o(sb.toString());
            } else if (file.exists()) {
                oO00o00O.OooO00o("file delete:" + file.delete());
            }
            fileOutputStream.close();
            fileOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 == null) {
            } else {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(7:112|19|(1:21)|26|27|98|28)|(8:29|(1:114)(2:62|63)|68|(1:72)|(1:74)|(2:100|76)|(1:80)|83)|31|32|99|(7:34|(2:36|(2:104|38))|52|(1:54)|102|55|59)(2:48|(1:50))|51|52|(0)|102|55|59) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x019d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019e, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e3 A[Catch: IOException -> 0x01df, TRY_LEAVE, TryCatch #7 {IOException -> 0x01df, blocks: (B:76:0x01db, B:80:0x01e3), top: B:100:0x01db }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fb A[Catch: IOException -> 0x01f7, TRY_LEAVE, TryCatch #0 {IOException -> 0x01f7, blocks: (B:88:0x01f3, B:92:0x01fb), top: B:96:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap OooO00o(String str, boolean z) throws Throwable {
        InputStream inputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Bitmap bitmapOooO0O0;
        File file;
        Throwable th2;
        HttpURLConnection httpURLConnection;
        String strOooO0Oo;
        String str2;
        byte[] bArr;
        Bitmap bitmap = null;
        try {
            URL url = new URL(str);
            if (str.startsWith("https")) {
                oO00o00O.OooO00o("---https:---" + str);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new C23657r());
                httpsURLConnection.setInstanceFollowRedirects(true);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setReadTimeout(10000);
                httpURLConnection = httpsURLConnection;
            } else {
                oO00o00O.OooO00o("---http:---" + str);
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(10000);
                httpURLConnection = httpURLConnection2;
            }
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception e) {
            e = e;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        if (inputStream == null) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        }
        try {
            strOooO0Oo = o0OO000o.OooO0Oo(str);
            str2 = this.OooO0OO;
            if (!new File(str2).exists()) {
                oO00o00O.OooO00o("file mkdirs:" + new File(str2).mkdirs());
            }
            fileOutputStream = new FileOutputStream(str2 + "/" + strOooO0Oo + ".tmp");
            try {
                try {
                    bArr = new byte[1024];
                } catch (Throwable th4) {
                    th2 = th4;
                    th = th2;
                    if (bitmap != null) {
                        System.gc();
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                bitmapOooO0O0 = null;
                file = null;
            }
        } catch (Exception e5) {
            e = e5;
            bitmapOooO0O0 = null;
            fileOutputStream = null;
            file = null;
        } catch (Throwable th5) {
            th = th5;
            th = th;
            fileOutputStream = null;
            if (bitmap != null) {
            }
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            fileOutputStream.write(bArr, 0, i);
            e.printStackTrace();
            if (file != null && file.exists()) {
                oO00o00O.OooO00o("delete:" + file.delete());
            }
            if (bitmapOooO0O0 != null) {
                System.gc();
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return null;
        }
        long size = fileOutputStream.getChannel().size();
        file = new File(str2 + "/" + strOooO0Oo + ".tmp");
        try {
            if (size > 0) {
                if (file.exists()) {
                    File file2 = new File(str2 + "/" + strOooO0Oo);
                    oO00o00O.OooO00o("rename:" + file.renameTo(file2));
                    oO00o00O.OooO00o("read file to cache:" + file2.getAbsolutePath());
                    bitmapOooO0O0 = OooO0O0(str);
                    if (z) {
                        try {
                            try {
                                this.OooO00o.put(str, bitmapOooO0O0);
                            } catch (Exception e7) {
                                e = e7;
                                e.printStackTrace();
                                if (file != null) {
                                    oO00o00O.OooO00o("delete:" + file.delete());
                                }
                                if (bitmapOooO0O0 != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                return null;
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            bitmap = bitmapOooO0O0;
                            th = th2;
                            if (bitmap != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                        }
                    }
                }
                inputStream.close();
                httpURLConnection.disconnect();
                fileOutputStream.close();
                if (bitmapOooO0O0 != null) {
                    System.gc();
                }
                inputStream.close();
                fileOutputStream.close();
                return bitmapOooO0O0;
            }
            if (file.exists()) {
                oO00o00O.OooO00o("delete:" + file.delete());
            }
            bitmapOooO0O0 = null;
            inputStream.close();
            httpURLConnection.disconnect();
            fileOutputStream.close();
            if (bitmapOooO0O0 != null) {
            }
            inputStream.close();
            fileOutputStream.close();
            return bitmapOooO0O0;
        } catch (Exception e8) {
            e = e8;
            bitmapOooO0O0 = null;
        }
    }

    public Bitmap OooO0O0(String str) {
        synchronized (this.OooO00o) {
            try {
                Bitmap bitmap = this.OooO00o.get(str);
                return (bitmap == null || bitmap.isRecycled()) ? OooO00o(str) : bitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Bitmap OooO00o(String str) {
        String str2 = this.OooO0OO + "/" + o0OO000o.OooO0Oo(str);
        oO00o00O.OooO00o("cache file path :" + str2);
        try {
            if (!new File(str2).exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(str2);
            Bitmap bitmapOooO00o = OooO00o(OooO00o(fileInputStream));
            fileInputStream.close();
            return bitmapOooO00o;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] OooO00o(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private Bitmap OooO00o(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        int iMin = Math.min(i, i2);
        float f = i / i2;
        if (Math.round(f) > 0) {
            options.inSampleSize = OooO00o(options, iMin, iMin / Math.round(f));
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }

    private int OooO00o(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int iMin = Math.min(Math.round(i3 / i2), Math.round(i4 / i));
        while ((i4 * i3) / (iMin * iMin) > i * i2 * 2) {
            iMin++;
        }
        return iMin;
    }
}
