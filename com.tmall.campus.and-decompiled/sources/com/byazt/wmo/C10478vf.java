package com.byazt.wmo;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wmo.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 433, 16})
public class C10478vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C10478vf f47669vf;

    private C10478vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10478vf m51089vf() {
        if (f47669vf == null) {
            synchronized (C10478vf.class) {
                try {
                    if (f47669vf == null) {
                        f47669vf = new C10478vf();
                    }
                } finally {
                }
            }
        }
        return f47669vf;
    }

    /* JADX INFO: renamed from: a */
    private void m51088a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("com.bytedance.minigame.preload.action");
            C10476dt c10476dtM51084vf = C10475a.m51081vf().m51084vf(context);
            intent.putExtra("key_preload_info", C10477t.m51087vf(c10476dtM51084vf.f47666a, c10476dtM51084vf.f47668vf, str));
            intent.putExtra("key_preload_code", c10476dtM51084vf.f47667t);
            context.sendBroadcast(intent);
            C8826qa.m41125dt("onPreloadFinish", "tryPreload finish1");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51090vf(Context context, String str) {
        if (!C9390c.m44357a().m52247dt() || TextUtils.isEmpty(str)) {
            return;
        }
        m51089vf().m51088a(context, str);
    }
}
