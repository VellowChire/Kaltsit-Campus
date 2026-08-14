package com.byazt.p370fm;

import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.byazt.fm.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7831l implements InterfaceC7845z {

    /* JADX INFO: renamed from: a */
    public Queue<Runnable> f33509a = new LinkedList();

    /* JADX INFO: renamed from: vf */
    public WeakReference<InterfaceC7845z> f33510vf;

    /* JADX INFO: renamed from: z */
    public InterfaceC7845z m34553z() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m34552vf(InterfaceC7845z interfaceC7845z) {
        this.f33510vf = new WeakReference<>(interfaceC7845z);
        while (!this.f33509a.isEmpty()) {
            try {
                Runnable runnablePoll = this.f33509a.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(final boolean z) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30491vf(z);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30491vf(z);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30492w();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.11
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30492w();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30482mj();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.12
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30482mj();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30488vf(i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.13
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30488vf(i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference == null || weakReference.get() == null) {
            return 0L;
        }
        return this.f33510vf.get().mo30485vf();
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference == null || weakReference.get() == null) {
            return 0;
        }
        return this.f33510vf.get().mo30474a();
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30493y();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.14
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30493y();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public int mo30483t() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference == null || weakReference.get() == null) {
            return 0;
        }
        return this.f33510vf.get().mo30483t();
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30479g();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.15
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30479g();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30478fo();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.16
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30478fo();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30481i(i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.17
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30481i(i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(final float f, final float f2, final float f3, final float f4, final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30487vf(f, f2, f3, f4, i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.18
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30487vf(f, f2, f3, f4, i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30476dt() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30476dt();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30476dt();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public void mo30475a(final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30475a(i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30475a(i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30480i();
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30480i();
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(final int i, final String str) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30489vf(i, str);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30489vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    public void setPauseFromExpressView(final boolean z) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().setPauseFromExpressView(z);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.6
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).setPauseFromExpressView(z);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(final float f) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30486vf(f);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.7
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30486vf(f);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public void mo30484t(final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30484t(i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.8
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30484t(i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30477dt(final int i) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30477dt(i);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.9
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30477dt(i);
                }
            });
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(final C7088k c7088k) {
        WeakReference<InterfaceC7845z> weakReference = this.f33510vf;
        if (weakReference != null && weakReference.get() != null) {
            this.f33510vf.get().mo30490vf(c7088k);
        } else {
            this.f33509a.add(new Runnable() { // from class: com.byazt.fm.l.10
                @Override // java.lang.Runnable
                public void run() {
                    if (C7831l.this.f33510vf == null || C7831l.this.f33510vf.get() == null) {
                        return;
                    }
                    ((InterfaceC7845z) C7831l.this.f33510vf.get()).mo30490vf(c7088k);
                }
            });
        }
    }
}
