package com.byazt.p430ib;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.ib.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C8264y {

    /* JADX INFO: renamed from: a */
    public static final C8264y f36258a;

    /* JADX INFO: renamed from: dt */
    public static final C8264y f36259dt;

    /* JADX INFO: renamed from: fo */
    public static final C8264y f36260fo;

    /* JADX INFO: renamed from: g */
    public static final C8264y f36261g;

    /* JADX INFO: renamed from: h */
    public static final C8264y f36262h;

    /* JADX INFO: renamed from: i */
    public static final C8264y f36263i;

    /* JADX INFO: renamed from: jq */
    public static final Map<String, C8264y> f36264jq;

    /* JADX INFO: renamed from: ju */
    public static final C8264y f36265ju;

    /* JADX INFO: renamed from: l */
    public static final C8264y f36266l;

    /* JADX INFO: renamed from: lg */
    public static final C8264y f36267lg;

    /* JADX INFO: renamed from: mj */
    public static final C8264y f36268mj;

    /* JADX INFO: renamed from: qa */
    public static final C8264y f36269qa;

    /* JADX INFO: renamed from: t */
    public static final C8264y f36270t;

    /* JADX INFO: renamed from: vf */
    public static final Comparator<String> f36271vf;

    /* JADX INFO: renamed from: w */
    public static final C8264y f36272w;

    /* JADX INFO: renamed from: y */
    public static final C8264y f36273y;

    /* JADX INFO: renamed from: z */
    public static final C8264y f36274z;

    /* JADX INFO: renamed from: cz */
    public final String f36275cz;

    static {
        Comparator<String> comparator = new Comparator<String>() { // from class: com.byazt.ib.y.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(String str, String str2) {
                int iMin = Math.min(str.length(), str2.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str.charAt(i);
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt != cCharAt2) {
                        return cCharAt < cCharAt2 ? -1 : 1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length != length2) {
                    return length < length2 ? -1 : 1;
                }
                return 0;
            }
        };
        f36271vf = comparator;
        f36264jq = new TreeMap(comparator);
        f36258a = m37677vf("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        f36270t = m37677vf("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        f36259dt = m37677vf("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        f36263i = m37677vf("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        f36272w = m37677vf("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        f36268mj = m37677vf("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        f36273y = m37677vf("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        f36261g = m37677vf("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        f36260fo = m37677vf("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        f36274z = m37677vf("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        f36266l = m37677vf("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        f36265ju = m37677vf("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f36262h = m37677vf("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        f36267lg = m37677vf("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        f36269qa = m37677vf("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized C8264y m37676vf(String str) {
        C8264y c8264y;
        Map<String, C8264y> map = f36264jq;
        c8264y = map.get(str);
        if (c8264y == null) {
            c8264y = new C8264y(str);
            map.put(str, c8264y);
        }
        return c8264y;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C8264y> m37678vf(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m37676vf(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private C8264y(String str) {
        str.getClass();
        this.f36275cz = str;
    }

    /* JADX INFO: renamed from: vf */
    private static C8264y m37677vf(String str, int i) {
        return m37676vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public String m37679vf() {
        return this.f36275cz;
    }

    public String toString() {
        return this.f36275cz;
    }
}
