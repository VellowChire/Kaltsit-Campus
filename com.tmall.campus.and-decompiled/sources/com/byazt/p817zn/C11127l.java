package com.byazt.p817zn;

import android.content.Intent;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C11127l {

    /* JADX INFO: renamed from: vf */
    public static volatile C11127l f51022vf;

    /* JADX INFO: renamed from: a */
    public InterfaceSharedPreferencesC9951i f51023a;

    /* JADX INFO: renamed from: vf */
    public static C11127l m54403vf() {
        if (f51022vf == null) {
            synchronized (C11127l.class) {
                try {
                    if (f51022vf == null) {
                        f51022vf = new C11127l();
                    }
                } finally {
                }
            }
        }
        return f51022vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m54406vf(Intent intent) {
        if (intent == null) {
            return;
        }
        final boolean z = (intent.getFlags() & 8388608) == 8388608;
        C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.l.1
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                int i2 = C11127l.this.m54401a().get("all_activity_count", 0) + 1;
                if (z) {
                    int i3 = C11127l.this.m54401a().get("hide_activity_count", 0) + 1;
                    if (i3 >= 10) {
                        C11127l.this.m54404vf(i2);
                        i2 = 0;
                    } else {
                        i = i3;
                    }
                    C11127l.this.m54401a().put("hide_activity_count", i);
                }
                C11127l.this.m54401a().put("all_activity_count", i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public InterfaceSharedPreferencesC9951i m54401a() {
        if (this.f51023a == null) {
            this.f51023a = C11133n.m54445vf("hide_recent_activity_recorder");
        }
        return this.f51023a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54404vf(final int i) {
        try {
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.l.2
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ac", i);
                    return C10935a.m53374a().m53397vf("hide_activity_record").m53378a(jSONObject.toString());
                }
            }, "hide_activity_record");
        } catch (Throwable unused) {
        }
    }
}
