package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.a5.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17489a implements InterfaceC17496f {

    /* JADX INFO: renamed from: a */
    public AbstractC17852f f65028a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m76479a(InterfaceC17496f interfaceC17496f, String str, String str2, AdError adError) {
        byte b;
        if (interfaceC17496f == null) {
            return;
        }
        try {
            switch (str.hashCode()) {
                case -1746754611:
                    b = !str.equals("request_result") ? (byte) -1 : (byte) 0;
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        b = 4;
                        break;
                    }
                    break;
                case 94750088:
                    if (str.equals("click")) {
                        b = 2;
                        break;
                    }
                    break;
                case 94756344:
                    if (str.equals("close")) {
                        b = 3;
                        break;
                    }
                    break;
                case 120623625:
                    if (str.equals("impression")) {
                        b = 5;
                        break;
                    }
                    break;
                case 149999551:
                    if (str.equals("show_failed")) {
                        b = 1;
                        break;
                    }
                    break;
                case 629233382:
                    if (str.equals("deeplink")) {
                        b = 9;
                        break;
                    }
                    break;
                case 1879083344:
                    if (str.equals("play_end")) {
                        b = 7;
                        break;
                    }
                    break;
                case 1912965437:
                    if (str.equals("play_error")) {
                        b = 8;
                        break;
                    }
                    break;
                case 1925938071:
                    if (str.equals("play_start")) {
                        b = 6;
                        break;
                    }
                    break;
            }
            if (b != 0) {
                if (b == 1) {
                    ((C17489a) interfaceC17496f).m76480a(adError);
                    return;
                } else {
                    if (b != 9) {
                        return;
                    }
                    "success".equals(str2);
                    return;
                }
            }
            if ("success".equals(str2)) {
                return;
            }
            if (!"fail".equals(str2)) {
                "timeout".equals(str2);
            } else if (adError instanceof C17995a) {
                AbstractC19259w.m78359a(((C17995a) adError).f66557a, "request_result", "fail", adError.getErrorInfo());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76480a(AdError adError) {
        String code;
        String message;
        String str;
        String str2 = "";
        AbstractC17852f abstractC17852f = this.f65028a;
        if (abstractC17852f == null) {
            return;
        }
        try {
            C18240c c18240c = new C18240c("", null);
            c18240c.f67763a = "3000002";
            C18238a c18238a = abstractC17852f.f66037l;
            if (c18238a != null) {
                c18240c.m77298a(c18238a);
                C19185e c19185eM78071a = C19120m.m78070a().m78071a(c18238a.f67705a);
                if (c19185eM78071a == null) {
                    str = "";
                } else {
                    str = c19185eM78071a.f70700C;
                }
                c18240c.f67771i = str;
            }
            if (adError == null) {
                code = "";
            } else {
                code = adError.getCode();
            }
            c18240c.f67774l = code;
            if (adError == null) {
                message = "";
            } else {
                message = adError.getMessage();
            }
            c18240c.f67775m = message;
            C18073b c18073b = abstractC17852f.f66030e;
            if (c18073b != null) {
                str2 = c18073b.f66765a;
            }
            c18240c.f67776n = str2;
            if (c18073b instanceof C18073b) {
                c18240c.f67777o = c18073b.f67010o0;
            }
            AbstractC19029h.m77931a(c18240c);
        } catch (Throwable unused) {
        }
    }
}
