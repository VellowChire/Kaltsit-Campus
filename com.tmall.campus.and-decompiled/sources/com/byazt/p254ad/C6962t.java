package com.byazt.p254ad;

import android.text.TextUtils;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8998vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ad.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 15})
public class C6962t {
    /* JADX INFO: renamed from: vf */
    private static boolean m26532vf(String str) {
        InterfaceC7874dt interfaceC7874dtMo34785dt;
        InterfaceC7877i interfaceC7877iM26525t = m26525t(str);
        if (interfaceC7877iM26525t == null || (interfaceC7874dtMo34785dt = interfaceC7877iM26525t.mo34785dt()) == null) {
            return false;
        }
        return interfaceC7874dtMo34785dt.mo34775vf();
    }

    /* JADX INFO: renamed from: a */
    private static String m26521a(String str) {
        InterfaceC7874dt interfaceC7874dtMo34785dt;
        InterfaceC7877i interfaceC7877iM26525t = m26525t(str);
        if (interfaceC7877iM26525t == null || (interfaceC7874dtMo34785dt = interfaceC7877iM26525t.mo34785dt()) == null) {
            return null;
        }
        return interfaceC7874dtMo34785dt.mo34760a();
    }

    /* JADX INFO: renamed from: t */
    private static InterfaceC7877i m26525t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C8998vf.m42105dt(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26528vf(String str, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(null, str, interfaceC7877i.mo34788i(), 4);
    }

    /* JADX INFO: renamed from: a */
    public static void m26522a(String str, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(null, str, interfaceC7877i.mo34788i(), 5);
    }

    /* JADX INFO: renamed from: t */
    public static void m26526t(String str, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(null, str, interfaceC7877i.mo34788i(), 6);
    }

    /* JADX INFO: renamed from: dt */
    public static void m26524dt(String str, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(null, str, interfaceC7877i.mo34788i(), 100);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26529vf(String str, String str2, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(str, str2, interfaceC7877i.mo34788i(), 4);
    }

    /* JADX INFO: renamed from: a */
    public static void m26523a(String str, String str2, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(str, str2, interfaceC7877i.mo34788i(), 5);
    }

    /* JADX INFO: renamed from: t */
    public static void m26527t(String str, String str2, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null) {
            return;
        }
        m26531vf(str, str2, interfaceC7877i.mo34788i(), 6);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26530vf(String str, String str2, String str3) {
        m26531vf(str, str2, str3, 4);
    }

    /* JADX INFO: renamed from: vf */
    private static void m26531vf(String str, String str2, String str3, int i) {
        try {
            if (m26532vf(str3) || i == 100) {
                String strM26521a = m26521a(str3);
                if (strM26521a == null) {
                    strM26521a = "";
                }
                String str4 = strM26521a + "log";
                if (!TextUtils.isEmpty(str)) {
                    str4 = str4 + str;
                }
                if (i == 4) {
                    C8826qa.m41136vf(str4, str2);
                    return;
                }
                if (i == 5) {
                    C8826qa.m41121a(str4, str2);
                } else if (i == 6 || i == 100) {
                    C8826qa.m41125dt(str4, str2);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
