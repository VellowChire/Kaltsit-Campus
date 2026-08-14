package com.byazt.p338dy;

import android.text.TextUtils;
import com.byazt.p260al.AbstractC7010vf;
import com.byazt.p287br.C7268vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.kuaishou.weapon.p887p0.C13009t;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dy.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1560, 80})
public class C7586w {
    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private static String m32445vf(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m32449vf(JSONObject jSONObject, String str, List<String> list, boolean z) {
        if (jSONObject == null || list == null || list.isEmpty()) {
            return;
        }
        if (z) {
            try {
                jSONObject.put(str + "Size", list.size());
            } catch (JSONException unused) {
                return;
            }
        }
        jSONObject.put(str, C7583i.m32438vf(list));
    }

    /* JADX INFO: renamed from: vf */
    private static JSONObject m32447vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : list) {
            if (str.endsWith(PictureMimeType.PNG)) {
                arrayList2.add(str.substring(0, str.lastIndexOf(PictureMimeType.PNG)));
            } else if (str.endsWith(".xml")) {
                arrayList.add(str.substring(0, str.lastIndexOf(".xml")));
            } else {
                arrayList3.add(str);
            }
        }
        m32449vf(jSONObject, "xml", arrayList, true);
        m32449vf(jSONObject, "png", arrayList2, true);
        m32449vf(jSONObject, "other", arrayList3, true);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m32443a(List<C7585vf> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        for (C7585vf c7585vf : list) {
            if (c7585vf != null) {
                arrayList.add(m32445vf(c7585vf.m32441a()));
                arrayList2.add(String.valueOf(c7585vf.m32442vf()));
            }
        }
        m32449vf(jSONObject, "sign", arrayList, false);
        m32449vf(jSONObject, "subject", arrayList2, false);
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static long m32444vf(long j, InputStream inputStream) throws IOException {
        if (j != -1) {
            return j;
        }
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j2;
            }
            j2 += (long) i;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m32448vf(File file, List<C7585vf> list) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
            try {
                InterfaceC7581a interfaceC7581aM32439vf = AbstractC7584t.m32439vf(randomAccessFile, 0L, randomAccessFile.length());
                list.addAll(C7268vf.m30106vf(interfaceC7581aM32439vf, AbstractC7010vf.m26953vf(interfaceC7581aM32439vf)));
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static JSONObject m32446vf(File file) {
        JSONObject jSONObject;
        ZipFile zipFile;
        long jM32444vf;
        JSONObject jSONObject2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Enumeration<? extends ZipEntry> enumeration;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        JSONObject jSONObject3 = new JSONObject();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        JSONObject jSONObject4 = new JSONObject();
        m32448vf(file, arrayList12);
        try {
            zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                jM32444vf = 0;
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement != null) {
                        String name = zipEntryNextElement.getName();
                        if (TextUtils.isEmpty(name) && zipEntryNextElement.isDirectory()) {
                        }
                        String[] strArrSplit = name.split("/");
                        ArrayList arrayList13 = arrayList11;
                        ArrayList arrayList14 = arrayList12;
                        long size = zipEntryNextElement.getSize();
                        enumeration = enumerationEntries;
                        jSONObject2 = jSONObject3;
                        if (name.startsWith("res/drawable/")) {
                            try {
                                arrayList5 = arrayList10;
                                if (name.length() > 13) {
                                    arrayList7.add(strArrSplit[2]);
                                }
                                arrayList4 = arrayList13;
                                arrayList3 = arrayList14;
                                arrayList10 = arrayList5;
                                arrayList12 = arrayList3;
                                enumerationEntries = enumeration;
                                arrayList11 = arrayList4;
                                jSONObject3 = jSONObject2;
                            } catch (Throwable unused) {
                                jSONObject = jSONObject2;
                                if (zipFile != null) {
                                    zipFile.close();
                                }
                                return jSONObject;
                            }
                        } else {
                            arrayList5 = arrayList10;
                        }
                        if (name.startsWith("res/") && strArrSplit.length == 2) {
                            arrayList8.add(strArrSplit[1]);
                        } else if (name.startsWith("classes") && name.endsWith(".dex")) {
                            jM32444vf += m32444vf(size, zipFile.getInputStream(zipEntryNextElement));
                            arrayList11 = arrayList13;
                            arrayList12 = arrayList14;
                            enumerationEntries = enumeration;
                            jSONObject3 = jSONObject2;
                            arrayList10 = arrayList5;
                        } else if (name.startsWith("assets/") && strArrSplit.length >= 2) {
                            arrayList6.add(strArrSplit[1]);
                            if (name.startsWith("assets/assets/resources/native/") && strArrSplit.length >= 6 && jSONObject4.length() < 10) {
                                if (!TextUtils.isEmpty(strArrSplit[4]) && !jSONObject4.has(strArrSplit[4])) {
                                    jSONObject4.put(strArrSplit[4], m32444vf(size, zipFile.getInputStream(zipEntryNextElement)));
                                } else if (jSONObject4.has(strArrSplit[4])) {
                                    jSONObject4.put(strArrSplit[4], jSONObject4.getLong(strArrSplit[4]) + m32444vf(size, zipFile.getInputStream(zipEntryNextElement)));
                                }
                            }
                        } else if (name.startsWith("lib/armeabi/") && name.length() > 12) {
                            arrayList9.add(strArrSplit[2]);
                        } else {
                            if (name.startsWith("lib/armeabi-v7a/") && name.length() > 16) {
                                arrayList10 = arrayList5;
                                arrayList10.add(strArrSplit[2]);
                                arrayList4 = arrayList13;
                            } else {
                                arrayList10 = arrayList5;
                                if (name.startsWith("lib/arm64-v8a/") && name.length() > 14) {
                                    arrayList4 = arrayList13;
                                    arrayList4.add(strArrSplit[2]);
                                } else {
                                    arrayList4 = arrayList13;
                                    if (((name.startsWith("META-INF/") && name.endsWith(".RSA")) || name.endsWith(".DSA") || name.endsWith(".EC")) && arrayList14.isEmpty()) {
                                        try {
                                            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                                            if (certificateFactory != null) {
                                                for (Certificate certificate : certificateFactory.generateCertificates(zipFile.getInputStream(zipEntryNextElement))) {
                                                    if (certificate instanceof X509Certificate) {
                                                        C7585vf c7585vf = new C7585vf(String.valueOf(((X509Certificate) certificate).getSubjectDN()), ((X509Certificate) certificate).getEncoded());
                                                        arrayList3 = arrayList14;
                                                        try {
                                                            arrayList3.add(c7585vf);
                                                        } catch (CertificateException unused2) {
                                                        }
                                                    } else {
                                                        arrayList3 = arrayList14;
                                                    }
                                                    arrayList14 = arrayList3;
                                                }
                                            }
                                        } catch (CertificateException unused3) {
                                        }
                                    }
                                }
                            }
                            arrayList3 = arrayList14;
                            arrayList12 = arrayList3;
                            enumerationEntries = enumeration;
                            arrayList11 = arrayList4;
                            jSONObject3 = jSONObject2;
                        }
                        arrayList4 = arrayList13;
                        arrayList3 = arrayList14;
                        arrayList10 = arrayList5;
                        arrayList12 = arrayList3;
                        enumerationEntries = enumeration;
                        arrayList11 = arrayList4;
                        jSONObject3 = jSONObject2;
                    }
                    jSONObject2 = jSONObject3;
                    arrayList4 = arrayList11;
                    arrayList3 = arrayList12;
                    enumeration = enumerationEntries;
                    arrayList12 = arrayList3;
                    enumerationEntries = enumeration;
                    arrayList11 = arrayList4;
                    jSONObject3 = jSONObject2;
                }
                jSONObject2 = jSONObject3;
                arrayList = arrayList11;
                arrayList2 = arrayList12;
                jSONObject = jSONObject2;
            } catch (Throwable unused4) {
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused5) {
            jSONObject = jSONObject3;
            zipFile = null;
        }
        try {
            jSONObject.put("apkSize", file.length());
            jSONObject.put("dexSize", jM32444vf);
            if (jSONObject4.length() > 0) {
                jSONObject.put("cocos", jSONObject4);
            }
            m32449vf(jSONObject, "assets", arrayList6, false);
            JSONObject jSONObject5 = new JSONObject();
            m32449vf(jSONObject5, "eabi", arrayList9, false);
            m32449vf(jSONObject5, "v7a", arrayList10, false);
            m32449vf(jSONObject5, "v8a", arrayList, false);
            if (jSONObject5.length() > 0) {
                jSONObject.put("lib", jSONObject5);
            }
            JSONObject jSONObjectM32447vf = m32447vf(arrayList7);
            if (jSONObjectM32447vf != null && jSONObjectM32447vf.length() > 0) {
                jSONObject.put("drawable", jSONObjectM32447vf);
            }
            JSONObject jSONObjectM32447vf2 = m32447vf(arrayList8);
            if (jSONObjectM32447vf2 != null && jSONObjectM32447vf2.length() > 0) {
                jSONObject.put(Constants.SEND_TYPE_RES, jSONObjectM32447vf2);
            }
            JSONObject jSONObjectM32443a = m32443a(arrayList2);
            if (jSONObjectM32443a.length() > 0) {
                jSONObject.put("signInfo", jSONObjectM32443a);
            }
        } catch (Throwable unused6) {
            if (zipFile != null) {
            }
            return jSONObject;
        }
        try {
            zipFile.close();
        } catch (IOException unused7) {
        }
        return jSONObject;
    }
}
