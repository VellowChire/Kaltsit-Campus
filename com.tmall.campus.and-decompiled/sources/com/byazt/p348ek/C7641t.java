package com.byazt.p348ek;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.aze.C7131dt;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7144y;
import com.byazt.bhj.C7237t;
import com.byazt.chz.C7347vf;
import com.byazt.ohi.C9293a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p780xx.C10856vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ek.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 15})
public final class C7641t {

    /* JADX INFO: renamed from: vf */
    public Context f32567vf;

    public C7641t(Context context) {
        this.f32567vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m33113vf(boolean z) {
        m33111vf();
        if (z) {
            m33109a();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33111vf() {
        try {
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(this.f32567vf, "npth", 0);
            long j = sharedPreferencesM42942a.getLong("history_time", -1L);
            if (j < 0) {
                sharedPreferencesM42942a.edit().putLong("history_time", System.currentTimeMillis()).apply();
            } else if (System.currentTimeMillis() - j > 86400000) {
                C7131dt.m29141vf(C7144y.m29217a(this.f32567vf));
                sharedPreferencesM42942a.edit().putLong("history_time", System.currentTimeMillis()).apply();
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33109a() {
        File[] fileArrM33112vf = m33112vf(C7144y.m29220vf(this.f32567vf), ".npth");
        if (fileArrM33112vf == null) {
            return;
        }
        Arrays.sort(fileArrM33112vf, Collections.reverseOrder());
        for (int i = 0; i < fileArrM33112vf.length && i < 50; i++) {
            File file = fileArrM33112vf[i];
            try {
                if (C10856vf.m53007vf().m53010vf(file.getAbsolutePath())) {
                    C7131dt.m29141vf(file);
                } else {
                    C7237t c7237tM29135t = C7131dt.m29135t(file.getAbsolutePath());
                    if (c7237tM29135t != null && c7237tM29135t.m29886a() != null) {
                        JSONObject jSONObjectM29886a = c7237tM29135t.m29886a();
                        m33110vf(file.getName(), jSONObjectM29886a);
                        c7237tM29135t.m29886a().put("upload_scene", "launch_scan");
                        if (C9293a.m43908vf(c7237tM29135t.m29889vf(), jSONObjectM29886a.toString(), c7237tM29135t.m29888t()).m43933vf() && !C7131dt.m29141vf(file)) {
                            C10856vf.m53007vf().m53009vf(C7347vf.m31021vf(file.getAbsolutePath()));
                        }
                    }
                }
            } catch (Exception e) {
                C7132fo.m29143a(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private EnumC9451t m33110vf(String str, JSONObject jSONObject) {
        if (jSONObject == null && TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("launch_")) {
            return EnumC9451t.LAUNCH;
        }
        if (str.startsWith("anr_")) {
            return EnumC9451t.ANR;
        }
        if (str.startsWith("java_")) {
            if (jSONObject.optInt("is_dart") == 1) {
                return EnumC9451t.DART;
            }
            if (jSONObject.optInt("isJava") == 1) {
                return EnumC9451t.JAVA;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    private File[] m33112vf(File file, String str) {
        if (!file.exists()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return file.listFiles();
        }
        return file.listFiles(new FilenameFilter() { // from class: com.byazt.ek.t.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2 != null && str2.endsWith(".npth");
            }
        });
    }
}
