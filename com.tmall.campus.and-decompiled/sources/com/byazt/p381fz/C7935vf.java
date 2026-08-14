package com.byazt.p381fz;

import android.content.pm.Signature;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10888dt;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.concurrent.atomic.AtomicReference;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: renamed from: com.byazt.fz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 16})
public class C7935vf {

    /* JADX INFO: renamed from: vf */
    public static final AtomicReference<byte[]> f34020vf = new AtomicReference<>();

    /* JADX INFO: renamed from: vf */
    public static C7930lg m35172vf(String str, boolean z) throws Throwable {
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            try {
                jarFile = new JarFile(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        } catch (RuntimeException e2) {
            e = e2;
        } catch (GeneralSecurityException e3) {
            e = e3;
        }
        try {
            ArrayList<JarEntry> arrayList = new ArrayList();
            JarEntry jarEntry = jarFile.getJarEntry("AndroidManifest.xml");
            if (jarEntry == null) {
                throw new C7921cz(1, "Package " + str + " has no manifest");
            }
            Certificate[][] certificateArrM35174vf = m35174vf(jarFile, jarEntry);
            if (C10888dt.m53115vf(certificateArrM35174vf)) {
                throw new C7921cz(4, "Package " + str + " has no certificates at entry AndroidManifest.xml");
            }
            Signature[] signatureArrM35130vf = C7922dt.m35130vf(certificateArrM35174vf);
            if (z) {
                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                    if (!jarEntryNextElement.isDirectory()) {
                        String name = jarEntryNextElement.getName();
                        if (!name.startsWith("META-INF/") && !name.equals("AndroidManifest.xml")) {
                            arrayList.add(jarEntryNextElement);
                        }
                    }
                }
                for (JarEntry jarEntry2 : arrayList) {
                    Certificate[][] certificateArrM35174vf2 = m35174vf(jarFile, jarEntry2);
                    if (C10888dt.m53115vf(certificateArrM35174vf2)) {
                        throw new C7921cz(4, "Package " + str + " has no certificates at entry " + jarEntry2.getName());
                    }
                    if (!C7930lg.m35138vf(signatureArrM35130vf, C7922dt.m35130vf(certificateArrM35174vf2))) {
                        throw new C7921cz(3, "Package " + str + " has mismatched certificates at entry " + jarEntry2.getName());
                    }
                }
            }
            C7930lg c7930lg = new C7930lg(signatureArrM35130vf, 1, null, null, null);
            try {
                jarFile.close();
            } catch (Exception unused) {
            }
            return c7930lg;
        } catch (IOException e4) {
            e = e4;
            throw new C7921cz(4, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (RuntimeException e5) {
            e = e5;
            throw new C7921cz(4, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (GeneralSecurityException e6) {
            e = e6;
            throw new C7921cz(2, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (Throwable th2) {
            th = th2;
            jarFile2 = jarFile;
            if (jarFile2 != null) {
                try {
                    jarFile2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Certificate[][] m35174vf(JarFile jarFile, JarEntry jarEntry) throws C7921cz {
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStream2 = jarFile.getInputStream(jarEntry);
                m35173vf(inputStream2);
                Certificate[][] certificateArr = {jarEntry.getCertificates()};
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                return certificateArr;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException | RuntimeException e3) {
            throw new C7921cz(5, "Failed reading " + jarEntry.getName() + " in " + jarFile, e3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35173vf(InputStream inputStream) throws IOException {
        byte[] andSet = f34020vf.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (inputStream.read(andSet, 0, andSet.length) != -1) {
        }
        f34020vf.set(andSet);
    }
}
