package com.byazt.p361fa;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p433if.C8305h;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.fa.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 764, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7746y {

    /* JADX INFO: renamed from: vf */
    public static volatile C7746y f33042vf;

    /* JADX INFO: renamed from: t */
    public Context f33045t;

    /* JADX INFO: renamed from: dt */
    public int f33044dt = 30;

    /* JADX INFO: renamed from: a */
    public final C8305h<String, Boolean> f33043a = new C8305h<String, Boolean>(30) { // from class: com.byazt.fa.y.1
        @Override // com.byazt.p433if.C8305h
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int mo33885a(String str, Boolean bool) {
            return 1;
        }

        @Override // com.byazt.p433if.C8305h
        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo33887vf(boolean z, String str, Boolean bool, Boolean bool2) {
            super.mo33887vf(z, str, bool, bool2);
            if (z) {
                C7746y.this.m33875i(str);
            }
        }
    };

    private C7746y() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7746y m33877vf() {
        if (f33042vf == null) {
            synchronized (C7746y.class) {
                try {
                    if (f33042vf == null) {
                        f33042vf = new C7746y();
                    }
                } finally {
                }
            }
        }
        return f33042vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m33883vf(Context context) {
        if (context == null || this.f33045t != null) {
            return;
        }
        this.f33045t = context.getApplicationContext();
        C10182i.m49719a(new AbstractRunnableC10183mj("lotizipurl") { // from class: com.byazt.fa.y.2
            @Override // java.lang.Runnable
            public void run() {
                C7746y.this.m33876t();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m33882vf(int i) {
        if (i > 0) {
            this.f33044dt = i;
            this.f33043a.m37973vf(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33884vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM33874dt = m33874dt(str);
        if (this.f33043a.m37974vf(strM33874dt, 5)) {
            return;
        }
        this.f33043a.m37971vf(strM33874dt, Boolean.TRUE);
        m33873a();
    }

    /* JADX INFO: renamed from: a */
    public void m33880a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM33874dt = m33874dt(str);
        if (this.f33043a.m37974vf(strM33874dt, 5) || this.f33043a.m37970vf(strM33874dt) == null) {
            return;
        }
        this.f33043a.m37971vf(strM33874dt, Boolean.TRUE);
        m33873a();
    }

    /* JADX INFO: renamed from: t */
    public String m33881t(String str) {
        File fileM42943a;
        if (this.f33045t == null || TextUtils.isEmpty(str) || (fileM42943a = C9151a.m42943a(this.f33045t)) == null) {
            return null;
        }
        return new File(fileM42943a, "tt_lottie_imgcac" + File.separator + m33874dt(str)).getAbsolutePath();
    }

    /* JADX INFO: renamed from: dt */
    public static String m33874dt(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return C8832w.m41168a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m33875i(String str) {
        File fileM42943a;
        if (this.f33045t == null || TextUtils.isEmpty(str) || (fileM42943a = C9151a.m42943a(this.f33045t)) == null) {
            return;
        }
        File file = new File(fileM42943a, "tt_lottie_imgcac" + File.separator + str);
        if (file.exists() && file.isDirectory()) {
            C8834y.m41185t(file);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33873a() {
        InterfaceC7738a interfaceC7738aM33865a = C7745w.m33854vf().m33865a();
        if (interfaceC7738aM33865a == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f33043a.m37972vf().keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        interfaceC7738aM33865a.mo33826a("lottie_url_caches", "csj_lottie_zip_url_cache", TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m33876t() {
        String[] strArrSplit;
        InterfaceC7738a interfaceC7738aM33865a = C7745w.m33854vf().m33865a();
        if (interfaceC7738aM33865a == null) {
            return;
        }
        String strMo33827vf = interfaceC7738aM33865a.mo33827vf("lottie_url_caches", "csj_lottie_zip_url_cache", null);
        if (TextUtils.isEmpty(strMo33827vf) || (strArrSplit = strMo33827vf.split(SymbolExpUtil.SYMBOL_COMMA)) == null || strArrSplit.length <= 0) {
            return;
        }
        for (String str : strArrSplit) {
            if (!TextUtils.isEmpty(str)) {
                this.f33043a.m37971vf(str, Boolean.TRUE);
            }
        }
    }
}
