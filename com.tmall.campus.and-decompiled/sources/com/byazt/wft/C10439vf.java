package com.byazt.wft;

import com.byazt.hel.C8118t;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.wft.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 832, 16})
public final class C10439vf implements C8118t.vf {

    /* JADX INFO: renamed from: a */
    public a f47469a = new a();

    /* JADX INFO: renamed from: vf */
    public final C8118t.vf f47470vf;

    /* JADX INFO: renamed from: com.byazt.wft.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo50967vf(String str, String str2);
    }

    public C10439vf(C8118t.vf vfVar) {
        this.f47470vf = vfVar;
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: vf */
    public void mo36512vf(String str, String str2) {
        if (str2 != null && str2.length() > 4096) {
            m50966vf(str, str2, new vf() { // from class: com.byazt.wft.vf.1
                @Override // com.byazt.wft.C10439vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo50967vf(String str3, String str4) {
                    C10439vf.this.f47470vf.mo36512vf(str3, str4);
                }
            });
        } else {
            this.f47470vf.mo36512vf(str, str2);
        }
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: a */
    public void mo36506a(String str, String str2) {
        if (str2 != null && str2.length() > 4096) {
            m50966vf(str, str2, new vf() { // from class: com.byazt.wft.vf.2
                @Override // com.byazt.wft.C10439vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo50967vf(String str3, String str4) {
                    C10439vf.this.f47470vf.mo36506a(str3, str4);
                }
            });
        } else {
            this.f47470vf.mo36506a(str, str2);
        }
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: t */
    public void mo36510t(String str, String str2) {
        if (str2 != null && str2.length() > 4096) {
            m50966vf(str, str2, new vf() { // from class: com.byazt.wft.vf.3
                @Override // com.byazt.wft.C10439vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo50967vf(String str3, String str4) {
                    C10439vf.this.f47470vf.mo36510t(str3, str4);
                }
            });
        } else {
            this.f47470vf.mo36510t(str, str2);
        }
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: dt */
    public void mo36508dt(String str, String str2) {
        if (str2 != null && str2.length() > 4096) {
            m50966vf(str, str2, new vf() { // from class: com.byazt.wft.vf.4
                @Override // com.byazt.wft.C10439vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo50967vf(String str3, String str4) {
                    C10439vf.this.f47470vf.mo36508dt(str3, str4);
                }
            });
        } else {
            this.f47470vf.mo36508dt(str, str2);
        }
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: vf */
    public void mo36513vf(String str, String str2, Throwable th) {
        this.f47470vf.mo36513vf(str, str2, th);
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: i */
    public void mo36509i(String str, String str2) {
        if (str2 != null && str2.length() > 4096) {
            m50966vf(str, str2, new vf() { // from class: com.byazt.wft.vf.5
                @Override // com.byazt.wft.C10439vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo50967vf(String str3, String str4) {
                    C10439vf.this.f47470vf.mo36509i(str3, str4);
                }
            });
        } else {
            this.f47470vf.mo36509i(str, str2);
        }
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: a */
    public void mo36507a(String str, String str2, Throwable th) {
        this.f47470vf.mo36507a(str, str2, th);
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: vf */
    public void mo36514vf(String str, Throwable th) {
        this.f47470vf.mo36514vf(str, th);
    }

    @Override // com.byazt.hel.C8118t.vf
    /* JADX INFO: renamed from: vf */
    public void mo36511vf() {
        this.f47470vf.mo36511vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m50966vf(final String str, final String str2, final vf vfVar) {
        try {
            if (C8075y.m36208vf()) {
                C8075y.m36200a(new Runnable() { // from class: com.byazt.wft.vf.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C10439vf.this.f47469a.m50969vf(str, str2, vfVar);
                    }
                });
            } else {
                this.f47469a.m50969vf(str, str2, vfVar);
            }
        } catch (Throwable th) {
            C8826qa.m41122a("", "print big Str failed!", th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.wft.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 832, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public class a {
        private a() {
        }

        /* JADX INFO: renamed from: vf */
        public void m50969vf(String str, String str2, vf vfVar) {
            String hexString = Integer.toHexString(str2.hashCode());
            int i = 0;
            while (i < str2.length()) {
                int iMin = Math.min(i + 4096, str2.length());
                vfVar.mo50967vf(m50968vf(str, hexString, i, iMin), str2.substring(i, iMin));
                i = iMin;
            }
        }

        /* JADX INFO: renamed from: vf */
        private String m50968vf(String str, String str2, int i, int i2) {
            return str + "_" + i + "_" + i2 + "_" + str2;
        }
    }
}
