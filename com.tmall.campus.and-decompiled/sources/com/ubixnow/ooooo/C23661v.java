package com.ubixnow.ooooo;

import android.os.Build;
import com.ubixnow.utils.BaseUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.ubixnow.ooooo.v */
/* JADX INFO: compiled from: ParamsProducer.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23661v {
    public static C23661v OooO00o;
    public String OooO0O0 = OooO00o(C23662w.OooO0o);
    public String OooO0OO = OooO00o(C23662w.OooO0oO);
    public String OooO0Oo = OooO00o(Build.MODEL);
    public int OooO0o0 = C23662w.OooOOO;
    public int OooO0o = C23662w.OooOOOO;
    public int OooO0oO = C23662w.OooOO0O();
    public int OooO0oo = 1;
    public String OooO = OooO00o(C23662w.OooO0o0());
    public String OooOO0 = OooO00o(Build.VERSION.RELEASE);
    public String OooOO0O = OooO00o(Build.MANUFACTURER);
    public String OooOO0o = OooO00o(Build.BRAND);
    public String OooOOO0 = OooO00o(Build.PRODUCT);
    public String OooOOO = OooO00o(Build.CPU_ABI);
    public String OooOOOO = OooO00o(Build.HARDWARE);
    public String OooOOOo = OooO00o(Locale.getDefault().getLanguage());
    public int OooOOo0 = C23662w.OooO0oo();
    public float OooOOo = C23662w.OooO0Oo();
    public String OooOOoo = OooO00o(Build.DEVICE);
    public int OooOo00 = C23662w.OooO();
    public String OooOo0 = OooO00o(C23662w.OooO0OO());
    public String OooOo0O = OooO00o(C23662w.OooOOOO());
    public String OooOo0o = OooO00o(BaseUtils.getContext().getPackageName());
    public String OooOo = OooO00o(C23662w.OooO0o());

    public static C23661v OooO00o() {
        if (OooO00o == null) {
            synchronized (C23661v.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new C23661v();
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }

    public String OooO00o(String str) {
        return str == null ? "" : str;
    }

    public C23661v OooO00o(boolean z) {
        this.OooO0OO = OooO00o(C23662w.OooO00o(z));
        this.OooO0O0 = OooO00o(C23662w.OooO0O0(z));
        return OooO00o;
    }
}
