package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.if.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 527})
public class C8300c {

    /* JADX INFO: renamed from: a */
    public final LottieAnimationView f36530a;

    /* JADX INFO: renamed from: dt */
    public boolean f36531dt;

    /* JADX INFO: renamed from: t */
    public final C8318y f36532t;

    /* JADX INFO: renamed from: vf */
    public final Map<String, String> f36533vf;

    /* JADX INFO: renamed from: vf */
    public String mo30647vf(String str) {
        return str;
    }

    public C8300c() {
        this.f36533vf = new HashMap();
        this.f36531dt = true;
        this.f36530a = null;
        this.f36532t = null;
    }

    public C8300c(LottieAnimationView lottieAnimationView) {
        this.f36533vf = new HashMap();
        this.f36531dt = true;
        this.f36530a = lottieAnimationView;
        this.f36532t = null;
    }

    /* JADX INFO: renamed from: vf */
    public String m37948vf(String str, String str2) {
        return mo30647vf(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m37946a(String str, String str2) {
        this.f36533vf.put(str, str2);
        m37945vf();
    }

    /* JADX INFO: renamed from: t */
    public final String m37947t(String str, String str2) {
        if (this.f36531dt && this.f36533vf.containsKey(str2)) {
            return this.f36533vf.get(str2);
        }
        String strM37948vf = m37948vf(str, str2);
        if (this.f36531dt) {
            this.f36533vf.put(str2, strM37948vf);
        }
        return strM37948vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m37945vf() {
        LottieAnimationView lottieAnimationView = this.f36530a;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        C8318y c8318y = this.f36532t;
        if (c8318y != null) {
            c8318y.invalidateSelf();
        }
    }
}
