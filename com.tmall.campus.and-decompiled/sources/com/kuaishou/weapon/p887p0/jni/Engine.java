package com.kuaishou.weapon.p887p0.jni;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p115b.C4541e;
import com.kuaishou.weapon.p887p0.C12929bf;
import com.kuaishou.weapon.p887p0.C12937bn;
import com.kuaishou.weapon.p887p0.C12938bo;
import com.kuaishou.weapon.p887p0.C12959ci;
import com.kuaishou.weapon.p887p0.C12981dd;
import com.kuaishou.weapon.p887p0.C12996h;
import java.lang.reflect.Member;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Engine {
    private static volatile Engine instance = null;
    public static volatile int loadSoCount = 0;
    public static volatile boolean loadSuccess = false;
    public static volatile String soPath;
    public static volatile String soVersion;

    public static native String abc();

    public static native String bcd();

    public static native int mmo(Member member, int i, int i2);

    public static native int mqc(Member member, int i);

    public static native int off();

    public static native String tao(int i, long j, Object obj);

    /* JADX INFO: renamed from: ac */
    public native byte[] m58624ac(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: ar */
    public native byte[] m58625ar(byte[] bArr, byte[] bArr2);

    public native String cde();

    /* JADX INFO: renamed from: dc */
    public native byte[] m58626dc(byte[] bArr, byte[] bArr2);

    public native String def();

    /* JADX INFO: renamed from: dr */
    public native byte[] m58627dr(byte[] bArr, byte[] bArr2);

    public native String efg();

    public native String eopq(int i, int i2, int i3, String str);

    public native String fgh();

    public native String ghi();

    public native String hij();

    public native String klm(int i, String str);

    public native String nop();

    public native String pqr(int i, int i2, int i3, String str);

    public native String qrs();

    public native String stu(int i, int i2, int i3, int i4, String str);

    public static synchronized Engine getInstance(Context context) {
        try {
            if (!TextUtils.isEmpty(soVersion) && !loadSuccess && instance == null) {
                if (instance == null) {
                    instance = new Engine();
                }
                C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
                try {
                } catch (Throwable th) {
                    loadSuccess = false;
                    try {
                        HashMap map = new HashMap();
                        map.put(C4541e.f11120a, th.getMessage());
                        map.put("v", soVersion);
                        map.put("l", C12959ci.f54373k);
                        C12929bf.m58214a(context, C12959ci.f54364b, map);
                    } catch (Exception unused) {
                    }
                }
                if (!C12937bn.m58334a(context, C12938bo.f54296d + soVersion.replace(".", "") + ".so")) {
                    loadSuccess = false;
                    return instance;
                }
                String strM58603b = c12996hM58591a.m58603b(C12981dd.f54591f, "");
                if (TextUtils.isEmpty(strM58603b)) {
                    strM58603b = soVersion;
                    c12996hM58591a.m58610c(C12981dd.f54591f, strM58603b, false);
                }
                loadSoCount = c12996hM58591a.m58606c(C12981dd.f54572bg);
                if (!TextUtils.equals(strM58603b, soVersion)) {
                    String str = soVersion;
                    loadSoCount = 0;
                    c12996hM58591a.m58610c(C12981dd.f54591f, str, false);
                }
                if (loadSoCount + 1 < 10) {
                    loadSoCount++;
                    c12996hM58591a.m58612d(C12981dd.f54572bg, loadSoCount);
                    System.loadLibrary(C12938bo.f54296d + soVersion.replace(".", ""));
                    bcd();
                    loadSoCount = 0;
                    loadSuccess = true;
                }
                c12996hM58591a.m58612d(C12981dd.f54572bg, loadSoCount);
            }
            return instance;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
