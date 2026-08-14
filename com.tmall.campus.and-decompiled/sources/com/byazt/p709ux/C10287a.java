package com.byazt.p709ux;

import android.text.TextUtils;
import com.byazt.aka.C6997a;
import com.byazt.p551nt.C9238n;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ux.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, 63})
public class C10287a {

    /* JADX INFO: renamed from: vf */
    public static final String f46706vf = C9238n.m43550dt();

    /* JADX INFO: renamed from: a */
    public static boolean f46705a = true;

    /* JADX INFO: renamed from: vf */
    public static int m50325vf() {
        return Integer.parseInt(m50322a().replace(".", ""));
    }

    /* JADX INFO: renamed from: a */
    public static String m50322a() {
        return C6997a.m26888t();
    }

    /* JADX INFO: renamed from: t */
    public static String m50324t() {
        if (!TextUtils.isEmpty(m50322a())) {
            String[] strArrSplit = m50322a().split("\\.");
            if (strArrSplit.length >= 4) {
                return strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2];
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: dt */
    public static String m50323dt() {
        return C6997a.m26886dt();
    }
}
