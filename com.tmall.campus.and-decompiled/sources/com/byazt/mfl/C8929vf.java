package com.byazt.mfl;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10897w;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.byazt.mfl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2439, 16})
public class C8929vf {
    /* JADX INFO: renamed from: vf */
    public static String[] m41755vf(File file) throws Throwable {
        String strM53195vf;
        String str;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(file);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement.getName().startsWith("META-INF/")) {
                    if (zipEntryNextElement.getName().endsWith("MANIFEST.MF")) {
                        z3 = true;
                    } else if (zipEntryNextElement.getName().endsWith(".SF")) {
                        z = true;
                    } else if (zipEntryNextElement.getName().endsWith(".RSA")) {
                        z2 = true;
                    }
                    arrayList.add(Long.valueOf(zipEntryNextElement.getCrc()));
                }
            }
            Collections.sort(arrayList, Collections.reverseOrder());
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((Long) it.next());
            }
            if (z3 && z && z2) {
                strM53195vf = C10897w.m53195vf(sb.toString());
                str = "";
            } else {
                str = "without v1 signature.";
                strM53195vf = "";
            }
            C8928t.m41753vf(zipFile);
        } catch (Exception unused2) {
            zipFile2 = zipFile;
            C8928t.m41753vf(zipFile2);
            strM53195vf = "";
            str = strM53195vf;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            C8928t.m41753vf(zipFile2);
            throw th;
        }
        String[] strArr = new String[3];
        strArr[0] = strM53195vf;
        strArr[1] = TextUtils.isEmpty(strM53195vf) ? "" : "V1";
        strArr[2] = str;
        return strArr;
    }
}
