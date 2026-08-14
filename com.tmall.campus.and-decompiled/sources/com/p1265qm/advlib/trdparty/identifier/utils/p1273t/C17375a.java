package com.p1265qm.advlib.trdparty.identifier.utils.p1273t;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ali.user.open.core.Site;
import com.p1265qm.advlib.trdparty.identifier.utils.p1269p.C17370a;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.t.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17375a {

    /* JADX INFO: renamed from: a */
    private int f64585a;

    /* JADX INFO: renamed from: b */
    private StringBuilder f64586b;

    /* JADX INFO: renamed from: c */
    private String f64587c;

    /* JADX INFO: renamed from: d */
    @SuppressLint({"SdCardPath"})
    private String[] f64588d;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.t.a$b */
    public enum b {
        INSTANCE;


        /* JADX INFO: renamed from: c */
        private C17375a f64591c = new C17375a();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public C17375a m76102a() {
            return this.f64591c;
        }
    }

    /* JADX INFO: renamed from: b */
    private C17377c m76083b() {
        String str = Build.BOARD;
        if (TextUtils.isEmpty(str) || str.contains("android")) {
            return new C17377c(0, "get null from ro.product.board");
        }
        String lowerCase = str.toLowerCase();
        return new C17377c((lowerCase.contains("goldfish") || lowerCase.contains("nox") || "unknown".equals(str)) ? 1 : 2, "board = " + str);
    }

    /* JADX INFO: renamed from: c */
    private C17377c m76085c() {
        String str = Build.BOOTLOADER;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.bootloader");
        }
        return new C17377c(str.toLowerCase().contains("nox") ? 1 : 2, "bootloader = " + str);
    }

    /* JADX INFO: renamed from: d */
    private C17377c m76087d() {
        return new C17377c(2, C17370a.m76047a("cat /proc/self/cgroup"));
    }

    /* JADX INFO: renamed from: e */
    private C17377c m76088e() {
        String str = Build.FINGERPRINT;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from fingerprint");
        }
        return new C17377c(str.startsWith("generic") ? 1 : 2, "fingerprint = " + str);
    }

    /* JADX INFO: renamed from: f */
    private C17377c m76089f() {
        String strM76048b = C17370a.m76048b("ro.build.flavor");
        if (TextUtils.isEmpty(strM76048b)) {
            return new C17377c(0, "get null from ro.build.flavor");
        }
        String lowerCase = strM76048b.toLowerCase();
        return new C17377c((lowerCase.contains("vbox") || lowerCase.contains("sdk_gphone")) ? 1 : 2, "flavor = " + strM76048b);
    }

    /* JADX INFO: renamed from: g */
    private C17377c m76090g() {
        int i;
        String str = Build.HARDWARE;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.hardware");
        }
        String lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        i = 2;
        switch (lowerCase) {
            case "cancro":
            case "vbox86":
            case "nox":
            case "ttvm":
            case "vbox":
            case "intel":
            case "android_x86":
            case "goldfish":
                i = 1;
                break;
        }
        return new C17377c(lowerCase.contains("nox") ? 1 : i, "hardware = " + str);
    }

    /* JADX INFO: renamed from: h */
    private C17377c m76091h() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.product.manufacturer");
        }
        String lowerCase = str.toLowerCase();
        return new C17377c((lowerCase.contains("genymotion") || lowerCase.contains(Site.NETEASE)) ? 1 : 2, "manufacturer = " + str);
    }

    /* JADX INFO: renamed from: i */
    private C17377c m76092i() {
        String str = Build.MODEL;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.product.model");
        }
        String lowerCase = str.toLowerCase();
        return new C17377c((lowerCase.contains("google_sdk") || lowerCase.contains("emulator") || lowerCase.contains("android sdk built for x86") || lowerCase.contains("droid4x") || "sdk".equals(str)) ? 1 : 2, "model = " + str);
    }

    /* JADX INFO: renamed from: j */
    private C17377c m76093j() {
        String str = Build.BRAND;
        String str2 = Build.DEVICE;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.product.brand");
        }
        if (TextUtils.isEmpty(str2)) {
            return new C17377c(0, "get null from ro.product.device");
        }
        return new C17377c((str.startsWith("generic") && str2.startsWith("generic")) ? 1 : 2, "brand:" + str + " device:" + str2);
    }

    /* JADX INFO: renamed from: k */
    private C17377c m76094k() {
        String strM76048b = C17370a.m76048b("ro.board.platform");
        if (TextUtils.isEmpty(strM76048b)) {
            return new C17377c(0, "get null from ro.board.platform");
        }
        return new C17377c(strM76048b.toLowerCase().contains("android") ? 0 : 2, "platform = " + strM76048b);
    }

    /* JADX INFO: renamed from: l */
    private C17377c m76095l() {
        String str = Build.PRODUCT;
        if (TextUtils.isEmpty(str)) {
            return new C17377c(0, "get null from ro.product.name");
        }
        String lowerCase = str.toLowerCase();
        return new C17377c((TextUtils.equals(lowerCase, "sdk") || TextUtils.equals(lowerCase, "google_sdk") || TextUtils.equals(lowerCase, "sdk_x86") || TextUtils.equals(lowerCase, "vbox86p") || lowerCase.contains("nox")) ? 1 : 2, "product = " + str);
    }

    /* JADX INFO: renamed from: o */
    public static C17375a m76096o() {
        return b.INSTANCE.m76102a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m76097a(Context context, InterfaceC17376b interfaceC17376b) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.f64585a = 0;
        this.f64586b = new StringBuilder();
        C17377c c17377cM76090g = m76090g();
        int iM76105a = c17377cM76090g.m76105a();
        if (iM76105a == 0) {
            this.f64585a++;
            StringBuilder sb = this.f64586b;
            sb.append(1);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76090g.m76106b());
            }
            this.f64587c = c17377cM76090g.m76106b();
            return true;
        }
        C17377c c17377cM76089f = m76089f();
        int iM76105a2 = c17377cM76089f.m76105a();
        if (iM76105a2 == 0) {
            this.f64585a++;
            StringBuilder sb2 = this.f64586b;
            sb2.append(2);
            sb2.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a2 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76089f.m76106b());
            }
            this.f64587c = c17377cM76089f.m76106b();
            return true;
        }
        C17377c c17377cM76092i = m76092i();
        int iM76105a3 = c17377cM76092i.m76105a();
        if (iM76105a3 == 0) {
            this.f64585a++;
            StringBuilder sb3 = this.f64586b;
            sb3.append(3);
            sb3.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a3 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76092i.m76106b());
            }
            this.f64587c = c17377cM76092i.m76106b();
            return true;
        }
        C17377c c17377cM76091h = m76091h();
        int iM76105a4 = c17377cM76091h.m76105a();
        if (iM76105a4 == 0) {
            this.f64585a++;
            StringBuilder sb4 = this.f64586b;
            sb4.append(4);
            sb4.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a4 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76091h.m76106b());
            }
            this.f64587c = c17377cM76091h.m76106b();
            return true;
        }
        C17377c c17377cM76083b = m76083b();
        int iM76105a5 = c17377cM76083b.m76105a();
        if (iM76105a5 == 0) {
            this.f64585a++;
            StringBuilder sb5 = this.f64586b;
            sb5.append(5);
            sb5.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a5 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76083b.m76106b());
            }
            this.f64587c = c17377cM76083b.m76106b();
            return true;
        }
        C17377c c17377cM76094k = m76094k();
        int iM76105a6 = c17377cM76094k.m76105a();
        if (iM76105a6 == 0) {
            this.f64585a++;
            StringBuilder sb6 = this.f64586b;
            sb6.append(6);
            sb6.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a6 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76094k.m76106b());
            }
            this.f64587c = c17377cM76094k.m76106b();
            return true;
        }
        C17377c c17377cM76081a = m76081a();
        int iM76105a7 = c17377cM76081a.m76105a();
        if (iM76105a7 == 0) {
            this.f64585a++;
            StringBuilder sb7 = this.f64586b;
            sb7.append(7);
            sb7.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a7 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76081a.m76106b());
            }
            this.f64587c = c17377cM76081a.m76106b();
            return true;
        }
        C17377c c17377cM76095l = m76095l();
        int iM76105a8 = c17377cM76095l.m76105a();
        if (iM76105a8 == 0) {
            this.f64585a++;
            StringBuilder sb8 = this.f64586b;
            sb8.append(8);
            sb8.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a8 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76095l.m76106b());
            }
            this.f64587c = c17377cM76095l.m76106b();
            return true;
        }
        C17377c c17377cM76085c = m76085c();
        int iM76105a9 = c17377cM76085c.m76105a();
        if (iM76105a9 == 0) {
            this.f64585a++;
            StringBuilder sb9 = this.f64586b;
            sb9.append(9);
            sb9.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a9 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76085c.m76106b());
            }
            this.f64587c = c17377cM76085c.m76106b();
            return true;
        }
        C17377c c17377cM76088e = m76088e();
        int iM76105a10 = c17377cM76088e.m76105a();
        if (iM76105a10 == 0) {
            this.f64585a++;
            StringBuilder sb10 = this.f64586b;
            sb10.append(10);
            sb10.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a10 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76088e.m76106b());
            }
            this.f64587c = c17377cM76088e.m76106b();
            return true;
        }
        C17377c c17377cM76093j = m76093j();
        int iM76105a11 = c17377cM76093j.m76105a();
        if (iM76105a11 == 0) {
            this.f64585a++;
            StringBuilder sb11 = this.f64586b;
            sb11.append(11);
            sb11.append(SymbolExpUtil.SYMBOL_COMMA);
        } else if (iM76105a11 == 1) {
            if (interfaceC17376b != null) {
                interfaceC17376b.m76104a(c17377cM76093j.m76106b());
            }
            this.f64587c = c17377cM76093j.m76106b();
            return true;
        }
        if (!m76086c(context)) {
            this.f64585a++;
            StringBuilder sb12 = this.f64586b;
            sb12.append(14);
            sb12.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (!m76084b(context)) {
            this.f64585a++;
            StringBuilder sb13 = this.f64586b;
            sb13.append(15);
            sb13.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (!m76082a(context)) {
            this.f64585a++;
            StringBuilder sb14 = this.f64586b;
            sb14.append(16);
            sb14.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (m76087d().m76105a() == 0) {
            this.f64585a++;
            StringBuilder sb15 = this.f64586b;
            sb15.append(18);
            sb15.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (interfaceC17376b != null) {
            if (this.f64586b.length() > 0) {
                if (this.f64586b.charAt(this.f64586b.length() - 1) == ',') {
                    StringBuilder sb16 = this.f64586b;
                    sb16.deleteCharAt(sb16.length() - 1);
                }
            }
            interfaceC17376b.m76104a(this.f64586b.toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public String m76098m() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f64588d) {
            if (new File(str).exists()) {
                sb.append(str);
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public String m76099n() {
        return this.f64587c;
    }

    /* JADX INFO: renamed from: p */
    public int m76100p() {
        return this.f64585a;
    }

    /* JADX INFO: renamed from: q */
    public String m76101q() {
        if (this.f64586b.length() > 0) {
            if (',' == this.f64586b.charAt(this.f64586b.length() - 1)) {
                this.f64586b.deleteCharAt(r0.length() - 1);
            }
        }
        return this.f64586b.toString();
    }

    private C17375a() {
        this.f64588d = new String[]{"/sys/qemu_trace", "/data/youwave_id", "/mnt/prebundledapps/propfiles/ics.bluestacks.prop.note", "/mnt/prebundledapps/propfiles/ics.bluestacks.prop.s2", "/mnt/prebundledapps/propfiles/ics.bluestacks.prop.s3", "/mnt/sdcard/bstfolder/InputMapper/com.bluestacks.appmart.cfg", "/mnt/sdcard/buildroid-gapps-ics-20120317-signed.tgz", "/mnt/sdcard/windows/InputMapper/com.bluestacks.appmart.cfg", "/proc/irq/9/vboxguest", "/sys/bus/platform/drivers/qemu_trace", "/sys/class/bdi/vboxsf-c", "/sys/class/misc/vboxguest", "/sys/class/misc/vboxuser", "/sys/devices/virtual/bdi/vboxsf-c", "/sys/module/vboxvideo", "/system/app/bluestacksHome.apk", "/system/bin/androVM-vbox-sf", "/system/bin/androVM_setprop", "/system/bin/get_androVM_host", "/system/bin/mount.vboxsf", "/system/etc/init.androVM.sh", "/system/etc/init.buildroid.sh", "/system/lib/hw/audio.primary.vbox86.so", "/system/lib/hw/camera.vbox86.so", "/system/lib/hw/gps.vbox86.so", "/system/lib/hw/gralloc.vbox86.so", "/system/lib/hw/sensors.vbox86.so", "/system/lib/modules/3.0.8-android-x86+/extra/vboxguest", "/system/lib/modules/3.0.8-android-x86+/extra/vboxguest/vboxguest.ko", "/system/lib/modules/3.0.8-android-x86+/extra/vboxsf", "/system/lib/modules/3.0.8-android-x86+/extra/vboxsf/vboxsf.ko", "/system/lib/vboxvideo.ko", "/system/usr/idc/androVM_Virtual_Input.idc", "/system/usr/keylayout/androVM_Virtual_Input.kl", "/system/xbin/mount.vboxsf", "/ueventd.android_x86.rc", "/ueventd.vbox86.rc", "/fstab.vbox86", "/init.vbox86.rc", "/sys/module/goldfish_audio", "/sys/module/goldfish_sync", "/data/data/com.microvirt.download", "/data/data/com.microvirt.guide", "/data/data/com.microvirt.installer", "/data/data/com.microvirt.memuime", "/data/data/com.mumu.launcher", "/data/data/com.mumu.store", "/data/data/com.netease.mumu.cloner"};
    }

    /* JADX INFO: renamed from: c */
    private boolean m76086c(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* JADX INFO: renamed from: b */
    private boolean m76084b(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    /* JADX INFO: renamed from: a */
    private C17377c m76081a() {
        String strM76048b = C17370a.m76048b("gsm.version.baseband");
        if (TextUtils.isEmpty(strM76048b)) {
            return new C17377c(0, "get null from gsm.version.baseband");
        }
        return new C17377c(strM76048b.contains("1.0.0.0") ? 0 : 2, "baseBand = " + strM76048b);
    }

    /* JADX INFO: renamed from: a */
    private boolean m76082a(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }
}
