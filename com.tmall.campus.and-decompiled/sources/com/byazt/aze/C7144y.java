package com.byazt.aze;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.aze.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7144y {
    /* JADX INFO: renamed from: vf */
    public static File m29220vf(@NonNull Context context) {
        return new File(m29219t(context), "CrashLogJava");
    }

    /* JADX INFO: renamed from: a */
    public static File m29217a(@NonNull Context context) {
        return new File(m29219t(context), "crash_history");
    }

    /* JADX INFO: renamed from: vf */
    public static String m29221vf() {
        return String.format("java_%s.npth", String.valueOf(System.nanoTime()));
    }

    /* JADX INFO: renamed from: a */
    public static String m29218a() {
        return String.format("anr_%s.npth", String.valueOf(System.nanoTime()));
    }

    @SuppressLint({"SdCardPath"})
    /* JADX INFO: renamed from: t */
    private static String m29219t(@NonNull Context context) {
        String path;
        try {
            if (C9151a.m42946vf(context) != null) {
                path = C9151a.m42946vf(context).getPath();
            } else {
                File fileM42948vf = C9151a.m42948vf(context, "/data/data/" + context.getPackageName() + "/files/", 0);
                path = fileM42948vf != null ? fileM42948vf.getPath() : null;
            }
            return path != null ? path : "/sdcard/";
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return "/sdcard/";
        }
    }
}
