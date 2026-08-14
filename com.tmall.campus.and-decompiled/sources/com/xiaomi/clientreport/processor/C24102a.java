package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Base64;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.C24091a;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.manager.C24093a;
import com.xiaomi.push.C24167ad;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24208br;
import com.xiaomi.push.C24345h;
import com.xiaomi.push.C24532z;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.clientreport.processor.a */
/* JADX INFO: loaded from: classes8.dex */
public class C24102a implements IEventProcessor {

    /* JADX INFO: renamed from: a */
    public Context f75897a;

    /* JADX INFO: renamed from: a */
    public HashMap<String, ArrayList<C24091a>> f75898a;

    public C24102a(Context context) {
        m83751a(context);
    }

    /* JADX INFO: renamed from: a */
    public static String m83748a(C24091a c24091a) {
        return String.valueOf(c24091a.production);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        com.xiaomi.channel.commonutils.logger.AbstractC24090b.m83718d("eventData read from cache file failed because magicNumber error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        r9 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K";
        r4 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> m83749a(String str) throws Throwable {
        ?? r4;
        String str2;
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        ?? r42 = 0;
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(str));
                while (true) {
                    try {
                        int i = fileInputStream2.read(bArr);
                        r4 = -1;
                        r4 = -1;
                        r4 = -1;
                        r4 = -1;
                        if (i == -1) {
                            break;
                        }
                        if (i == 4 && C24167ad.m84019a(bArr) == -573785174) {
                            int i2 = fileInputStream2.read(bArr2);
                            if (i2 == -1) {
                                break;
                            }
                            if (i2 == 4) {
                                int iM84019a = C24167ad.m84019a(bArr2);
                                char c = 1;
                                if (iM84019a < 1) {
                                    break;
                                }
                                c = 4096;
                                if (iM84019a > 4096) {
                                    break;
                                }
                                byte[] bArr3 = new byte[iM84019a];
                                if (fileInputStream2.read(bArr3) != iM84019a) {
                                    str2 = "eventData read from cache file failed cause buffer size not equal length";
                                    r4 = bArr3;
                                    break;
                                }
                                String strBytesToString = bytesToString(bArr3);
                                if (!TextUtils.isEmpty(strBytesToString)) {
                                    arrayList.add(strBytesToString);
                                }
                            } else {
                                str2 = "eventData read from cache file failed cause lengthBuffer error";
                                break;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        AbstractC24090b.m83713a(e);
                        C24532z.m86369a(fileInputStream);
                        r42 = fileInputStream;
                    } catch (Throwable th) {
                        th = th;
                        r42 = fileInputStream2;
                        C24532z.m86369a((Closeable) r42);
                        throw th;
                    }
                }
                AbstractC24090b.m83718d(str2);
                C24532z.m86369a(fileInputStream2);
                r42 = r4;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[PHI: r2 r3 r4
  0x0037: PHI (r2v11 java.nio.channels.FileLock) = (r2v4 java.nio.channels.FileLock), (r2v2 java.nio.channels.FileLock), (r2v2 java.nio.channels.FileLock) binds: [B:68:0x010b, B:32:0x0092, B:19:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0037: PHI (r3v15 java.io.RandomAccessFile) = (r3v4 java.io.RandomAccessFile), (r3v2 java.io.RandomAccessFile), (r3v2 java.io.RandomAccessFile) binds: [B:68:0x010b, B:32:0x0092, B:19:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0037: PHI (r4v9 java.io.File) = (r4v3 java.io.File), (r4v1 java.io.File), (r4v1 java.io.File) binds: [B:68:0x010b, B:32:0x0092, B:19:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.xiaomi.clientreport.processor.InterfaceC24104c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo83750a() throws Throwable {
        RandomAccessFile randomAccessFile;
        C24208br.m84212a(this.f75897a, "event", "eventUploading");
        File[] fileArrM84215a = C24208br.m84215a(this.f75897a, "eventUploading");
        if (fileArrM84215a == null || fileArrM84215a.length <= 0) {
            return;
        }
        FileLock fileLockLock = null;
        File file = null;
        RandomAccessFile randomAccessFile2 = null;
        for (File file2 : fileArrM84215a) {
            if (file2 == null) {
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e) {
                        AbstractC24090b.m83713a(e);
                    }
                }
                C24532z.m86369a(randomAccessFile2);
                if (file != null) {
                    file.delete();
                }
            } else {
                try {
                    try {
                        if (file2.length() > 5242880) {
                            AbstractC24090b.m83718d("eventData read from cache file failed because " + file2.getName() + " is too big, length " + file2.length());
                            m83754a(file2.getName(), Formatter.formatFileSize(this.f75897a, file2.length()));
                            file2.delete();
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e2) {
                                    AbstractC24090b.m83713a(e2);
                                }
                            }
                            C24532z.m86369a(randomAccessFile2);
                            if (file != null) {
                            }
                        } else {
                            String absolutePath = file2.getAbsolutePath();
                            File file3 = new File(absolutePath + ".lock");
                            try {
                                C24532z.m86374a(file3);
                                randomAccessFile = new RandomAccessFile(file3, "rw");
                            } catch (Exception e3) {
                                e = e3;
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                fileLockLock = randomAccessFile.getChannel().lock();
                                mo83755a(m83749a(absolutePath));
                                file2.delete();
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e4) {
                                        AbstractC24090b.m83713a(e4);
                                    }
                                }
                                C24532z.m86369a(randomAccessFile);
                                file3.delete();
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                            } catch (Exception e5) {
                                e = e5;
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                                AbstractC24090b.m83713a(e);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e6) {
                                        AbstractC24090b.m83713a(e6);
                                    }
                                }
                                C24532z.m86369a(randomAccessFile2);
                                if (file != null) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e7) {
                                        AbstractC24090b.m83713a(e7);
                                    }
                                }
                                C24532z.m86369a(randomAccessFile2);
                                if (file == null) {
                                    throw th;
                                }
                                file.delete();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83751a(Context context) {
        this.f75897a = context;
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC24105d
    /* JADX INFO: renamed from: a */
    public void mo83752a(C24091a c24091a) {
        if ((c24091a instanceof EventClientReport) && this.f75898a != null) {
            EventClientReport eventClientReport = (EventClientReport) c24091a;
            String strM83748a = m83748a((C24091a) eventClientReport);
            ArrayList<C24091a> arrayList = this.f75898a.get(strM83748a);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(eventClientReport);
            this.f75898a.put(strM83748a, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83753a(RandomAccessFile randomAccessFile, FileLock fileLock) {
        if (fileLock != null && fileLock.isValid()) {
            try {
                fileLock.release();
            } catch (IOException e) {
                AbstractC24090b.m83713a(e);
            }
        }
        C24532z.m86369a(randomAccessFile);
    }

    /* JADX INFO: renamed from: a */
    public final void m83754a(String str, String str2) {
        EventClientReport eventClientReportM83730a = C24093a.m83721a(this.f75897a).m83730a(5001, "24:" + str + SymbolExpUtil.SYMBOL_COMMA + str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(eventClientReportM83730a.toJsonString());
        mo83755a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void mo83755a(List<String> list) {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m83756a(C24091a[] c24091aArr) throws Throwable {
        if (c24091aArr == null || c24091aArr.length == 0 || c24091aArr[0] == null) {
            AbstractC24090b.m83710a("event data write to cache file failed because data null");
            return;
        }
        do {
            c24091aArr = m83757a(c24091aArr);
            if (c24091aArr == null || c24091aArr.length <= 0) {
                return;
            }
        } while (c24091aArr[0] != null);
    }

    /* JADX INFO: renamed from: a */
    public final C24091a[] m83757a(C24091a[] c24091aArr) throws Throwable {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        int i;
        int i2;
        String strM83758b = m83758b(c24091aArr[0]);
        BufferedOutputStream bufferedOutputStream2 = null;
        if (TextUtils.isEmpty(strM83758b)) {
            return null;
        }
        try {
            File file = new File(strM83758b + ".lock");
            C24532z.m86374a(file);
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(strM83758b), true));
                    try {
                        try {
                            i2 = 0;
                        } catch (Exception e) {
                            e = e;
                            AbstractC24090b.m83712a("event data write to cache file failed cause exception", e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream2 = bufferedOutputStream;
                        C24532z.m86369a(bufferedOutputStream2);
                        m83753a(randomAccessFile, fileLockLock);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    bufferedOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    C24532z.m86369a(bufferedOutputStream2);
                    m83753a(randomAccessFile, fileLockLock);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileLockLock = null;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileLockLock = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileLockLock = null;
            randomAccessFile = null;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileLockLock = null;
            randomAccessFile = null;
        }
        for (C24091a c24091a : c24091aArr) {
            if (c24091a != null) {
                byte[] bArrStringToBytes = stringToBytes(c24091a.toJsonString());
                if (bArrStringToBytes != null && bArrStringToBytes.length >= 1 && bArrStringToBytes.length <= 4096) {
                    if (!C24208br.m84213a(this.f75897a, strM83758b)) {
                        int length = c24091aArr.length - i2;
                        C24091a[] c24091aArr2 = new C24091a[length];
                        System.arraycopy(c24091aArr, i2, c24091aArr2, 0, length);
                        C24532z.m86369a(bufferedOutputStream);
                        m83753a(randomAccessFile, fileLockLock);
                        return c24091aArr2;
                    }
                    bufferedOutputStream.write(C24167ad.m84020a(-573785174));
                    bufferedOutputStream.write(C24167ad.m84020a(bArrStringToBytes.length));
                    bufferedOutputStream.write(bArrStringToBytes);
                    bufferedOutputStream.flush();
                    i2++;
                    C24532z.m86369a(bufferedOutputStream);
                    m83753a(randomAccessFile, fileLockLock);
                    return null;
                }
                AbstractC24090b.m83718d("event data throw a invalid item ");
            }
        }
        C24532z.m86369a(bufferedOutputStream);
        m83753a(randomAccessFile, fileLockLock);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m83758b(C24091a c24091a) {
        File externalFilesDir = this.f75897a.getExternalFilesDir("event");
        String strM83748a = m83748a(c24091a);
        if (externalFilesDir == null) {
            return null;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + strM83748a;
        for (int i = 0; i < 100; i++) {
            String str2 = str + i;
            if (C24208br.m84213a(this.f75897a, str2)) {
                return str2;
            }
        }
        return null;
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC24105d
    /* JADX INFO: renamed from: b */
    public void mo83759b() throws Throwable {
        HashMap<String, ArrayList<C24091a>> map = this.f75898a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f75898a.keySet().iterator();
            while (it.hasNext()) {
                ArrayList<C24091a> arrayList = this.f75898a.get(it.next());
                if (arrayList != null && arrayList.size() > 0) {
                    C24091a[] c24091aArr = new C24091a[arrayList.size()];
                    arrayList.toArray(c24091aArr);
                    m83756a(c24091aArr);
                }
            }
        }
        this.f75898a.clear();
    }

    public String bytesToString(byte[] bArr) {
        byte[] bArrM84214a;
        if (bArr != null && bArr.length >= 1) {
            if (!C24093a.m83721a(this.f75897a).m83729a().isEventEncrypted()) {
                return C24204bn.m84198a(bArr);
            }
            String strM84211a = C24208br.m84211a(this.f75897a);
            if (!TextUtils.isEmpty(strM84211a) && (bArrM84214a = C24208br.m84214a(strM84211a)) != null && bArrM84214a.length > 0) {
                try {
                    return C24204bn.m84198a(Base64.decode(C24345h.m85112a(bArrM84214a, bArr), 2));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    AbstractC24090b.m83713a(e);
                }
            }
        }
        return null;
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public void setEventMap(HashMap<String, ArrayList<C24091a>> map) {
        this.f75898a = map;
    }

    public byte[] stringToBytes(String str) {
        byte[] bArrM84214a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!C24093a.m83721a(this.f75897a).m83729a().isEventEncrypted()) {
            return C24204bn.m84202a(str);
        }
        String strM84211a = C24208br.m84211a(this.f75897a);
        byte[] bArrM84202a = C24204bn.m84202a(str);
        if (!TextUtils.isEmpty(strM84211a) && bArrM84202a != null && bArrM84202a.length > 1 && (bArrM84214a = C24208br.m84214a(strM84211a)) != null) {
            try {
                if (bArrM84214a.length > 1) {
                    return C24345h.m85113b(bArrM84214a, Base64.encode(bArrM84202a, 2));
                }
            } catch (Exception e) {
                AbstractC24090b.m83713a(e);
            }
        }
        return null;
    }
}
