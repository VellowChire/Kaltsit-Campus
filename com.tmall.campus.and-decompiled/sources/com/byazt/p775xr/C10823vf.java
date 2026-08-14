package com.byazt.p775xr;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.xr.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 607, 16})
public class C10823vf {

    /* JADX INFO: renamed from: a */
    public static a f49323a = vf.m52901vf();

    /* JADX INFO: renamed from: vf */
    public static int f49324vf = 6;

    /* JADX INFO: renamed from: vf */
    public static int m52892vf() {
        return f49324vf;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52889a() {
        return f49324vf <= 3;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52893vf(String str) {
        m52894vf("Logger", str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52894vf(String str, String str2) {
        if (str2 == null) {
            return;
        }
        f49323a.m52900vf(3);
    }

    /* JADX INFO: renamed from: a */
    public static void m52888a(String str, String str2) {
        if (str2 != null && f49323a.m52900vf(4)) {
            f49323a.mo52898vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m52891t(String str, String str2) {
        if (str2 != null && f49323a.m52900vf(5)) {
            f49323a.mo52897t(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m52887a(String str) {
        m52890dt("Logger", str);
    }

    /* JADX INFO: renamed from: dt */
    public static void m52890dt(String str, String str2) {
        if (str2 != null && f49323a.m52900vf(6)) {
            f49323a.mo52896a(str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52895vf(String str, String str2, Throwable th) {
        if (!(str2 == null && th == null) && f49323a.m52900vf(6)) {
            f49323a.mo52899vf(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.xr.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 607, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public void mo52896a(String str, String str2) {
        }

        /* JADX INFO: renamed from: t */
        public void mo52897t(String str, String str2) {
        }

        /* JADX INFO: renamed from: vf */
        public void mo52898vf(String str, String str2) {
        }

        /* JADX INFO: renamed from: vf */
        public void mo52899vf(String str, String str2, Throwable th) {
        }

        /* JADX INFO: renamed from: vf */
        public boolean m52900vf(int i) {
            return C10823vf.m52892vf() <= i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xr.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 607, 303})
    public static final class vf extends a {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public static vf m52901vf() {
            return C26070vf.f49325vf;
        }

        @Override // com.byazt.p775xr.C10823vf.a
        /* JADX INFO: renamed from: vf */
        public void mo52898vf(String str, String str2) {
            C8826qa.m41136vf(str, str2);
        }

        @Override // com.byazt.p775xr.C10823vf.a
        /* JADX INFO: renamed from: vf */
        public void mo52899vf(String str, String str2, Throwable th) {
            C8826qa.m41128t(str, str2, th);
        }

        @Override // com.byazt.p775xr.C10823vf.a
        /* JADX INFO: renamed from: a */
        public void mo52896a(String str, String str2) {
            C8826qa.m41125dt(str, str2);
        }

        @Override // com.byazt.p775xr.C10823vf.a
        /* JADX INFO: renamed from: t */
        public void mo52897t(String str, String str2) {
            C8826qa.m41121a(str, str2);
        }

        /* JADX INFO: renamed from: com.byazt.xr.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 607, 608})
        public static class C26070vf {

            /* JADX INFO: renamed from: vf */
            public static final vf f49325vf = new vf();
        }
    }
}
