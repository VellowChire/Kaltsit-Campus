package com.byazt.p368fk;

import android.content.Context;
import android.util.Pair;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8309l;
import com.byazt.p433if.C8311mj;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.byazt.fk.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7788y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7787w f33267a;

    /* JADX INFO: renamed from: vf */
    public final C7784mj f33268vf;

    public C7788y(C7784mj c7784mj, InterfaceC7787w interfaceC7787w) {
        this.f33268vf = c7784mj;
        this.f33267a = interfaceC7787w;
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public C8309l<C8317w> m34307vf(Context context, String str, String str2) {
        C8317w c8317wM34302a = m34302a(context, str, str2);
        if (c8317wM34302a != null) {
            return new C8309l<>(c8317wM34302a);
        }
        C8090w.m36332vf("Animation for " + str + " not found in cache. Fetching from network.");
        return m34303t(context, str, str2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    private C8317w m34302a(Context context, String str, String str2) {
        C7784mj c7784mj;
        Pair<EnumC7785t, InputStream> pairM34297vf;
        C8309l<C8317w> c8309lM38014a;
        if (str2 == null || (c7784mj = this.f33268vf) == null || (pairM34297vf = c7784mj.m34297vf(str2)) == null) {
            return null;
        }
        EnumC7785t enumC7785t = (EnumC7785t) pairM34297vf.first;
        InputStream inputStream = (InputStream) pairM34297vf.second;
        if (enumC7785t == EnumC7785t.ZIP) {
            c8309lM38014a = C8311mj.m38026vf(context, new ZipInputStream(inputStream), str2);
        } else {
            c8309lM38014a = C8311mj.m38014a(inputStream, str2);
        }
        if (c8309lM38014a.m37995vf() != null) {
            return c8309lM38014a.m37995vf();
        }
        return null;
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    private C8309l<C8317w> m34303t(Context context, String str, String str2) {
        C8090w.m36332vf("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC7782dt interfaceC7782dtMo34288vf = this.f33267a.mo34288vf(str);
                if (!interfaceC7782dtMo34288vf.mo34292vf()) {
                    C8309l<C8317w> c8309l = new C8309l<>(new IllegalArgumentException(interfaceC7782dtMo34288vf.mo34290dt()));
                    try {
                        interfaceC7782dtMo34288vf.close();
                    } catch (IOException e) {
                        C8090w.m36333vf("LottieFetchResult close failed ", e);
                    }
                    return c8309l;
                }
                C8309l<C8317w> c8309lM34305vf = m34305vf(context, str, interfaceC7782dtMo34288vf.mo34289a(), interfaceC7782dtMo34288vf.mo34291t(), str2);
                StringBuilder sb = new StringBuilder("Completed fetch from network. Success: ");
                sb.append(c8309lM34305vf.m37995vf() != null);
                C8090w.m36332vf(sb.toString());
                try {
                    interfaceC7782dtMo34288vf.close();
                } catch (IOException e2) {
                    C8090w.m36333vf("LottieFetchResult close failed ", e2);
                }
                return c8309lM34305vf;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e3) {
                        C8090w.m36333vf("LottieFetchResult close failed ", e3);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            C8309l<C8317w> c8309l2 = new C8309l<>(e4);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    C8090w.m36333vf("LottieFetchResult close failed ", e5);
                }
            }
            return c8309l2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private C8309l<C8317w> m34305vf(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        C8309l<C8317w> c8309lM34304vf;
        EnumC7785t enumC7785t;
        C7784mj c7784mj;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C8090w.m36332vf("Handling zip response.");
            EnumC7785t enumC7785t2 = EnumC7785t.ZIP;
            c8309lM34304vf = m34304vf(context, str, inputStream, str3);
            enumC7785t = enumC7785t2;
        } else {
            C8090w.m36332vf("Received json response.");
            enumC7785t = EnumC7785t.JSON;
            c8309lM34304vf = m34306vf(str, inputStream, str3);
        }
        if (str3 != null && c8309lM34304vf.m37995vf() != null && (c7784mj = this.f33268vf) != null) {
            c7784mj.m34299vf(str3, enumC7785t);
        }
        return c8309lM34304vf;
    }

    /* JADX INFO: renamed from: vf */
    private C8309l<C8317w> m34304vf(Context context, String str, InputStream inputStream, String str2) throws IOException {
        C7784mj c7784mj;
        if (str2 == null || (c7784mj = this.f33268vf) == null) {
            return C8311mj.m38026vf(context, new ZipInputStream(inputStream), (String) null);
        }
        return C8311mj.m38026vf(context, new ZipInputStream(new FileInputStream(c7784mj.m34298vf(str2, inputStream, EnumC7785t.ZIP))), str);
    }

    /* JADX INFO: renamed from: vf */
    private C8309l<C8317w> m34306vf(String str, InputStream inputStream, String str2) throws IOException {
        C7784mj c7784mj;
        if (str2 == null || (c7784mj = this.f33268vf) == null) {
            return C8311mj.m38014a(inputStream, (String) null);
        }
        return C8311mj.m38014a(new FileInputStream(c7784mj.m34298vf(str2, inputStream, EnumC7785t.JSON).getAbsolutePath()), str);
    }
}
