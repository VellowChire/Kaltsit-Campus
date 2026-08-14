package com.octopus.p1218ad.p1221c;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.octopus.p1218ad.p1221c.p1222a.C17100a;
import com.octopus.p1218ad.p1221c.p1223b.C17103a;
import com.octopus.p1218ad.p1221c.p1224c.C17107a;
import com.octopus.p1218ad.p1221c.p1225d.C17110b;
import com.octopus.p1218ad.p1221c.p1226e.C17113a;
import com.octopus.p1218ad.p1221c.p1227f.C17122b;
import com.octopus.p1218ad.p1221c.p1228g.C17123a;
import com.octopus.p1218ad.p1221c.p1229h.C17129f;
import com.octopus.p1218ad.p1221c.p1230i.C17132b;
import com.octopus.p1218ad.p1221c.p1231j.C17137e;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.octopus.ad.c.a */
/* JADX INFO: compiled from: DeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17099a {
    @SuppressLint({"SuspiciousIndentation"})
    /* JADX INFO: renamed from: a */
    public static InterfaceC17106c m74120a() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (C17102b.m74140b()) {
            return new C17103a();
        }
        if (C17102b.m74141c()) {
            return new C17107a();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C17122b();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C17137e();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C17129f();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C17110b();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C17123a();
        }
        if (str.equalsIgnoreCase("samsung")) {
            return new C17132b();
        }
        if (str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU) || str.equalsIgnoreCase("mblu") || C17102b.m74139a()) {
            return new C17113a();
        }
        if (C17102b.m74142d()) {
            return new C17100a();
        }
        return null;
    }
}
