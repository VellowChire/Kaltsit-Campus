package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.huawei.hms.hatool.c0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12618c0 {

    /* JADX INFO: renamed from: a */
    public String f53274a = AbstractC12614b.m56702f().getFilesDir().getPath();

    /* JADX INFO: renamed from: b */
    public static boolean m56729b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    C12672y.m57055c("hmsSdk", "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                m56729b(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m56730d() {
        return m56729b(new File(AbstractC12614b.m56702f().getFilesDir().getPath() + "/hms"));
    }

    /* JADX INFO: renamed from: a */
    public String m56731a() throws Throwable {
        String strM56736b;
        String strM56736b2;
        String strM56736b3;
        String strM56736b4;
        String strM56738c = m56738c();
        if (m56737b()) {
            C12672y.m57055c("hmsSdk", "refresh components");
            strM56736b = EncryptUtil.generateSecureRandomStr(128);
            m56733a("aprpap", strM56736b);
            strM56736b2 = EncryptUtil.generateSecureRandomStr(128);
            m56733a("febdoc", strM56736b2);
            strM56736b3 = EncryptUtil.generateSecureRandomStr(128);
            m56733a("marfil", strM56736b3);
            strM56736b4 = EncryptUtil.generateSecureRandomStr(128);
            m56733a("maywnj", strM56736b4);
            C12630g0.m56804b(AbstractC12614b.m56702f(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            strM56736b = m56736b("aprpap");
            strM56736b2 = m56736b("febdoc");
            strM56736b3 = m56736b("marfil");
            strM56736b4 = m56736b("maywnj");
        }
        return HexUtil.byteArray2HexStr(PBKDF2.pbkdf2(m56735a(strM56736b, strM56736b2, strM56736b3, strM56738c), HexUtil.hexStr2ByteArray(strM56736b4), 10000, 16));
    }

    /* JADX INFO: renamed from: a */
    public final String m56732a(String str) {
        return this.f53274a + "/hms/component/".replace("component", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m56733a(String str, String str2) throws Throwable {
        File file = new File(m56732a(str));
        File file2 = new File(m56732a(str), "hianalytics_" + str);
        if (!file.exists() && file.mkdirs()) {
            C12672y.m57055c("hmsSdk", "file directory is mkdirs");
        }
        if (m56734a(file2)) {
            C12659r0.m56985a(file2, str2);
        } else {
            C12672y.m57060f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56734a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            C12672y.m57060f("hmsSdk", "create new file error!");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final char[] m56735a(String str, String str2, String str3, String str4) {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        byte[] bArrHexStr2ByteArray4 = HexUtil.hexStr2ByteArray(str4);
        int length = bArrHexStr2ByteArray.length;
        if (length > bArrHexStr2ByteArray2.length) {
            length = bArrHexStr2ByteArray2.length;
        }
        if (length > bArrHexStr2ByteArray3.length) {
            length = bArrHexStr2ByteArray3.length;
        }
        if (length > bArrHexStr2ByteArray4.length) {
            length = bArrHexStr2ByteArray4.length;
        }
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (((bArrHexStr2ByteArray[i] ^ bArrHexStr2ByteArray2[i]) ^ bArrHexStr2ByteArray3[i]) ^ bArrHexStr2ByteArray4[i]);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: b */
    public final String m56736b(String str) throws Throwable {
        File file = new File(m56732a(str), "hianalytics_" + str);
        if (m56734a(file)) {
            return C12659r0.m56982a(file);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(128);
        C12659r0.m56985a(file, strGenerateSecureRandomStr);
        return strGenerateSecureRandomStr;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56737b() {
        long jM56799a = C12630g0.m56799a(AbstractC12614b.m56702f(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != jM56799a) {
            return System.currentTimeMillis() - jM56799a > 31536000000L;
        }
        C12672y.m57055c("hmsSdk", "First init components");
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final String m56738c() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }
}
