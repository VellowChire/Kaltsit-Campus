package p007cj.mobile;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _ie {

    /* JADX INFO: renamed from: _a */
    public final ConcurrentHashMap f1391_a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: cj.mobile._ie$_a */
    public interface InterfaceC1590_a {
        /* JADX INFO: renamed from: _a */
        void mo781_a();

        /* JADX INFO: renamed from: _b */
        void mo782_b();
    }

    /* JADX INFO: renamed from: cj.mobile._ie$_b */
    public static class C1591_b {

        /* JADX INFO: renamed from: _a */
        public static final _ie f1392_a = new _ie();
    }

    /* JADX INFO: renamed from: _a */
    public final void m780_a(String str, InterfaceC1590_a interfaceC1590_a) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f1391_a) {
            String strM1220_c = C1973_a.m1220_c(str);
            if (!this.f1391_a.containsKey(strM1220_c)) {
                this.f1391_a.put(strM1220_c, Boolean.TRUE);
                try {
                    _ev.m636_a(str, new _id(interfaceC1590_a));
                } catch (Exception unused) {
                    if (interfaceC1590_a != null) {
                        interfaceC1590_a.mo781_a();
                    }
                }
            } else if (interfaceC1590_a != null) {
                interfaceC1590_a.mo782_b();
            }
        }
    }
}
