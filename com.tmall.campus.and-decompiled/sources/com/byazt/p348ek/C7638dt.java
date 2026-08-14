package com.byazt.p348ek;

import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.aze.C7143w;
import com.byazt.p403ha.C8099t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ek.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 71})
public class C7638dt {
    /* JADX INFO: renamed from: vf */
    public static List<String> m33095vf(int i, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        String[] strArr = {"logcat", "-t", String.valueOf(i), m33094vf(i2)};
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(strArr);
            new vf(processExec.getInputStream(), copyOnWriteArrayList).start();
            new vf(processExec.getErrorStream(), copyOnWriteArrayList).start();
            new a(processExec, C3774b.f5560a).start();
            processExec.waitFor(C3774b.f5560a, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            try {
                C8826qa.m41139vf(th);
                if (processExec != null) {
                }
                return copyOnWriteArrayList;
            } catch (Throwable th2) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th2;
            }
        }
        processExec.destroy();
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: com.byazt.ek.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 111})
    public static class vf extends C8099t {

        /* JADX INFO: renamed from: a */
        public List<String> f32550a;

        /* JADX INFO: renamed from: vf */
        public InputStream f32551vf;

        public vf(InputStream inputStream, List<String> list) {
            super("LogcatDump$LogDumperThread");
            this.f32551vf = inputStream;
            this.f32550a = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f32551vf));
            int length = 32768;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (!line.startsWith("---------")) {
                            length -= line.getBytes("UTF-8").length;
                            if (length < 0) {
                                break;
                            } else {
                                this.f32550a.add(line);
                            }
                        }
                    } else {
                        break;
                    }
                } catch (IOException unused) {
                    return;
                } finally {
                    C7143w.m29216vf(bufferedReader);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.ek.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 494})
    public static class a extends C8099t {

        /* JADX INFO: renamed from: a */
        public long f32548a;

        /* JADX INFO: renamed from: vf */
        public Process f32549vf;

        public a(Process process, long j) {
            super("LogcatDump$TimerThread");
            this.f32549vf = process;
            this.f32548a = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.f32548a);
            } catch (InterruptedException e) {
                C8826qa.m41139vf(e);
            }
            Process process = this.f32549vf;
            if (process != null) {
                process.destroy();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m33094vf(int i) {
        String[] strArr = {"*:V", "*:D", "*:I", "*:W", "*:E", "*:F"};
        if (i >= 0 && i < 6) {
            return strArr[i];
        }
        return "*:V";
    }
}
