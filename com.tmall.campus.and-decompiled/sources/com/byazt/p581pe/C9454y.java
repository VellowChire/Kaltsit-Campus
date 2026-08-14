package com.byazt.p581pe;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p348ek.C7637a;
import com.byazt.p348ek.C7642vf;
import com.byazt.p348ek.C7644y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.pe.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.PositionType.TYPE_PERCENT_Y, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9454y {

    /* JADX INFO: renamed from: a */
    public static long f42142a = 0;

    /* JADX INFO: renamed from: dt */
    public static boolean f42143dt = false;

    /* JADX INFO: renamed from: fo */
    public static volatile int f42144fo = 0;

    /* JADX INFO: renamed from: i */
    @SuppressLint({"StaticFieldLeak"})
    public static C7642vf f42146i = null;

    /* JADX INFO: renamed from: t */
    public static String f42148t = "default";

    /* JADX INFO: renamed from: vf */
    public static Context f42149vf;

    /* JADX INFO: renamed from: y */
    public static volatile ConcurrentHashMap<Integer, String> f42151y;

    /* JADX INFO: renamed from: z */
    public static volatile String f42152z;

    /* JADX INFO: renamed from: w */
    public static C7637a f42150w = new C7637a();

    /* JADX INFO: renamed from: mj */
    public static C9447a f42147mj = new C9447a();

    /* JADX INFO: renamed from: g */
    public static C7644y f42145g = null;

    /* JADX INFO: renamed from: vf */
    public static C7642vf m45125vf() {
        return f42146i;
    }

    /* JADX INFO: renamed from: a */
    public static C9447a m45118a() {
        return f42147mj;
    }

    /* JADX INFO: renamed from: t */
    public static C7644y m45124t() {
        if (f42145g == null) {
            synchronized (C9454y.class) {
                f42145g = new C7644y(f42149vf);
            }
        }
        return f42145g;
    }

    /* JADX INFO: renamed from: vf */
    public static void m45126vf(Context context, InterfaceC9449i interfaceC9449i) {
        f42142a = System.currentTimeMillis();
        f42149vf = context;
        f42146i = new C7642vf(context, interfaceC9449i);
    }

    /* JADX INFO: renamed from: dt */
    public static Context m45119dt() {
        return f42149vf;
    }

    /* JADX INFO: renamed from: i */
    public static C7637a m45122i() {
        return f42150w;
    }

    /* JADX INFO: renamed from: w */
    public static long m45127w() {
        return f42142a;
    }

    /* JADX INFO: renamed from: mj */
    public static String m45123mj() {
        return f42148t;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m45128y() {
        return f42143dt;
    }

    /* JADX INFO: renamed from: g */
    public static ConcurrentHashMap<Integer, String> m45121g() {
        return f42151y;
    }

    /* JADX INFO: renamed from: fo */
    public static int m45120fo() {
        return f42144fo;
    }

    /* JADX INFO: renamed from: z */
    public static String m45129z() {
        return f42152z;
    }
}
