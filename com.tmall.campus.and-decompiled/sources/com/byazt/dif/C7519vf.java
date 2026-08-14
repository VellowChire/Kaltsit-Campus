package com.byazt.dif;

import android.os.Bundle;
import android.os.RemoteException;
import com.byazt.p352eo.BinderC7661dt;
import com.byazt.p352eo.BinderC7662i;
import com.byazt.p352eo.BinderC7663t;
import com.byazt.p456jc.C8500vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10179a;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.byazt.p746wm.C10473a;
import com.byazt.p746wm.C10474vf;
import com.byazt.ygc.C10905vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.byazt.dif.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 16})
public class C7519vf {

    /* JADX INFO: renamed from: vf */
    public static HashMap<Integer, InterfaceC9398h> f31913vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f31912a = C10179a.m49673vf(new ThreadFactoryC10187y("RewardFullCallback"));

    /* JADX INFO: renamed from: vf */
    public static void m32175vf(final int i, final String str, final String str2, final Bundle bundle) {
        f31912a.execute(new AbstractRunnableC10183mj("executeMultiProcessCallback") { // from class: com.byazt.dif.vf.1
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC9398h interfaceC9398hM44647vf = C7519vf.f31913vf.get(Integer.valueOf(i));
                if (interfaceC9398hM44647vf == null) {
                    interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(i));
                    C7519vf.f31913vf.put(Integer.valueOf(i), interfaceC9398hM44647vf);
                }
                if (interfaceC9398hM44647vf == null) {
                    return;
                }
                try {
                    int i2 = i;
                    if (i2 == 0) {
                        interfaceC9398hM44647vf.mo44645vf(str, str2, bundle);
                    } else if (i2 == 1) {
                        interfaceC9398hM44647vf.mo44634a(str, str2, bundle);
                    } else {
                        if (i2 != 5) {
                            return;
                        }
                        interfaceC9398hM44647vf.mo44635t(str, str2, bundle);
                    }
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m32177vf(final String str, final C10474vf c10474vf) {
        f31912a.execute(new AbstractRunnableC10183mj("registerMultiProcessListener") { // from class: com.byazt.dif.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C8500vf c8500vfM38931vf = C8500vf.m38931vf(C9390c.getContext());
                if (c10474vf != null) {
                    BinderC7662i binderC7662i = new BinderC7662i(c10474vf);
                    InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(c8500vfM38931vf.m38934vf(0));
                    if (interfaceC9398hM44647vf != null) {
                        try {
                            interfaceC9398hM44647vf.mo44641vf(str, binderC7662i);
                        } catch (RemoteException e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m32176vf(final String str, final C10473a c10473a) {
        f31912a.execute(new AbstractRunnableC10183mj("registerMultiProcessListener") { // from class: com.byazt.dif.vf.3
            @Override // java.lang.Runnable
            public void run() {
                C8500vf c8500vfM38931vf = C8500vf.m38931vf(C9390c.getContext());
                if (c10473a != null) {
                    BinderC7661dt binderC7661dt = new BinderC7661dt(c10473a);
                    InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(c8500vfM38931vf.m38934vf(5));
                    if (interfaceC9398hM44647vf != null) {
                        try {
                            interfaceC9398hM44647vf.mo44640vf(str, binderC7661dt);
                        } catch (RemoteException e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m32178vf(final String str, final C10905vf c10905vf) {
        f31912a.execute(new AbstractRunnableC10183mj("registerMultiProcessListener") { // from class: com.byazt.dif.vf.4
            @Override // java.lang.Runnable
            public void run() {
                C8500vf c8500vfM38931vf = C8500vf.m38931vf(C9390c.getContext());
                if (c10905vf != null) {
                    BinderC7663t binderC7663t = new BinderC7663t(c10905vf);
                    InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(c8500vfM38931vf.m38934vf(1));
                    if (interfaceC9398hM44647vf != null) {
                        try {
                            interfaceC9398hM44647vf.mo44638vf(str, binderC7663t);
                        } catch (RemoteException e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }
            }
        });
    }
}
