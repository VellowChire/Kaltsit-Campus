package com.byazt.p600qa;

import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qa.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 16})
public class C9556vf {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC9811ju m45828vf() {
        return (InterfaceC9811ju) C9619dt.getService("device_info_new");
    }

    /* JADX INFO: renamed from: a */
    public static String m45822a() {
        return m45828vf().getWifiMac(null);
    }

    /* JADX INFO: renamed from: t */
    public static int m45827t() {
        return m45828vf().getTimeZoneInt();
    }

    /* JADX INFO: renamed from: dt */
    public static String m45823dt() {
        return m45828vf().getRom();
    }

    /* JADX INFO: renamed from: i */
    public static String m45825i() {
        return m45828vf().getDeviceModel();
    }

    /* JADX INFO: renamed from: w */
    public static String m45829w() {
        return m45828vf().getVendor();
    }

    /* JADX INFO: renamed from: mj */
    public static int m45826mj() {
        return m45828vf().getDisplayDpi();
    }

    /* JADX INFO: renamed from: y */
    public static int m45830y() {
        return m45828vf().getScreenHeight();
    }

    /* JADX INFO: renamed from: g */
    public static int m45824g() {
        return m45828vf().getScreenWidth();
    }
}
