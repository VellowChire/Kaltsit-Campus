package com.byazt.p352eo;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.InterfaceC9392cz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.eo.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 80})
public class BinderC7665w extends InterfaceC9392cz.vf {

    /* JADX INFO: renamed from: a */
    public Handler f32685a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public volatile InterfaceC8942vf f32686vf;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m33282vf(InterfaceC8942vf interfaceC8942vf) {
        return interfaceC8942vf != null;
    }

    /* JADX INFO: renamed from: dt */
    private Handler m33279dt() {
        Handler handler = this.f32685a;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f32685a = handler2;
        return handler2;
    }

    public BinderC7665w(InterfaceC8942vf interfaceC8942vf) {
        this.f32686vf = interfaceC8942vf;
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: vf */
    public void mo33286vf() throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.1
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        interfaceC8942vf.mo29633vf();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: vf */
    public void mo33287vf(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.2
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        interfaceC8942vf.mo29634vf(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: a */
    public void mo33283a(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.3
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        interfaceC8942vf.mo29631a(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: t */
    public void mo33285t(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.4
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        interfaceC8942vf.mo29632t(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: vf */
    public void mo33288vf(final long j, final String str, final String str2) throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.5
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        interfaceC8942vf.mo29635vf(j, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9392cz
    /* JADX INFO: renamed from: vf */
    public void mo33289vf(final String str, final String str2) throws RemoteException {
        if (this.f32686vf != null) {
            m33279dt().post(new Runnable() { // from class: com.byazt.eo.w.6
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC8942vf interfaceC8942vf = BinderC7665w.this.f32686vf;
                    if (BinderC7665w.this.m33282vf(interfaceC8942vf)) {
                        String str3 = str;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str2;
                        interfaceC8942vf.mo29636vf(str3, str4 != null ? str4 : "");
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    public void m33284t() {
        this.f32686vf = null;
        this.f32685a = null;
    }
}
