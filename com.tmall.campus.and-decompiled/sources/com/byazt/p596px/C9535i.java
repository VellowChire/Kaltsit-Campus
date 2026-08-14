package com.byazt.p596px;

import com.byazt.p505ln.C8826qa;
import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p653si.C9932a;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.px.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 73})
public class C9535i implements InterfaceC9651a, InterfaceC9654vf {

    /* JADX INFO: renamed from: a */
    public static Method f42817a = null;

    /* JADX INFO: renamed from: t */
    public static boolean f42818t = false;

    /* JADX INFO: renamed from: vf */
    public static Method f42819vf;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC9952t f42820dt;

    /* JADX INFO: renamed from: i */
    public final boolean f42821i;

    static {
        try {
            Class<?> cls = Class.forName("com.android.internal.util.XmlUtils");
            f42819vf = cls.getDeclaredMethod("readMapXml", InputStream.class);
            f42817a = cls.getDeclaredMethod("writeMapXml", Map.class, OutputStream.class);
            f42819vf.setAccessible(true);
            f42817a.setAccessible(true);
            f42818t = true;
        } catch (Exception unused) {
            f42818t = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45687vf() {
        return f42818t;
    }

    public C9535i(InterfaceC9952t interfaceC9952t) {
        this.f42820dt = interfaceC9952t;
        this.f42821i = false;
    }

    public C9535i(InterfaceC9952t interfaceC9952t, boolean z) {
        this.f42820dt = interfaceC9952t;
        this.f42821i = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.byazt.p613qr.InterfaceC9654vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> mo45685vf(File file) throws Throwable {
        Exception e;
        BufferedInputStream bufferedInputStream;
        if (f42818t && file.exists()) {
            BufferedInputStream bufferedInputStream2 = null;
            if (!file.canRead()) {
                C8826qa.m41121a("PropReaderWriter", "can't read file ".concat(String.valueOf(file)));
                return null;
            }
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 49152);
                try {
                    try {
                        Map<String, Object> mapM47920vf = new C9932a().m47920vf((Map) f42819vf.invoke(null, bufferedInputStream), this.f42820dt, this.f42821i);
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused) {
                        }
                        return mapM47920vf;
                    } catch (Exception e2) {
                        e = e2;
                        C8826qa.m41122a("XmlReader", "read file exception: ".concat(String.valueOf(file)), e);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return Collections.emptyMap();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedInputStream2 != null) {
                }
                throw th;
            }
        }
        return Collections.emptyMap();
    }

    @Override // com.byazt.p613qr.InterfaceC9651a
    /* JADX INFO: renamed from: vf */
    public void mo45686vf(Map<String, Object> map, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (!f42818t || file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (file.exists()) {
            file.delete();
        } else {
            file.getParentFile().mkdirs();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            f42817a.invoke(null, new C9932a().m47920vf(map, this.f42820dt, this.f42821i), fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            C8826qa.m41122a("XmlReader", "write: to file exception: ".concat(String.valueOf(file)), e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
