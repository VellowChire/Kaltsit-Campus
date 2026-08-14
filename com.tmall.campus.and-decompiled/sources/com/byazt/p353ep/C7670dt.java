package com.byazt.p353ep;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.byazt.lrx.InterfaceC8863vf;
import com.byazt.p323dg.C7503a;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p613qr.C9653t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p827zz.MultiWebview;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.DXRenderPipeline;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileLock;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ep.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 71})
public class C7670dt {
    /* JADX INFO: renamed from: vf */
    public static void m33297vf(final Context context) {
        if (context == null) {
            return;
        }
        MultiWebview.f51555dt = new InterfaceC8863vf() { // from class: com.byazt.ep.dt.1
            @Override // com.byazt.lrx.InterfaceC8863vf
            /* JADX INFO: renamed from: vf */
            public void mo33300vf(String str, Throwable th) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(DXRenderPipeline.THREAD_NAME, str);
                    jSONObject.put("record", Arrays.toString(th.getStackTrace()));
                } catch (Exception unused) {
                }
                C10944h.m53426vf().m53489vf("webview_init_failed", jSONObject, th);
            }
        };
        C9653t.m46174vf(context.getApplicationContext());
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                if (C8806c.m40980vf(context)) {
                    C8075y.m36204vf(new AbstractRunnableC10183mj("tt_webview_file_path") { // from class: com.byazt.ep.dt.2
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            C7670dt.m33295t(context);
                        }
                    });
                    return;
                }
                String strM40977a = C8806c.m40977a(context);
                try {
                    if (TextUtils.isEmpty(strM40977a)) {
                        strM40977a = context.getPackageName() + Process.myPid();
                    }
                    WebView.setDataDirectorySuffix(strM40977a);
                } catch (IllegalStateException unused) {
                    m33299vf(strM40977a);
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m33299vf(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m33295t(Context context) throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        String strM33296vf = m33296vf();
        File file = new File(C9151a.m42948vf(context, TextUtils.isEmpty(strM33296vf) ? "webview" : "webview_".concat(String.valueOf(strM33296vf)), 0).getPath(), "webview_data.lock");
        C8826qa.m41136vf("TTMultiInitHelper", file.getAbsolutePath());
        if (file.exists()) {
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                randomAccessFile = randomAccessFile2;
                th = th2;
            }
            try {
                FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
                if (fileLockTryLock != null) {
                    fileLockTryLock.close();
                } else {
                    m33298vf(file, file.delete());
                }
                C7503a.m32099vf(randomAccessFile);
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                m33298vf(file, file.exists() ? file.delete() : false);
                C7503a.m32099vf(randomAccessFile2);
            } catch (Throwable th3) {
                th = th3;
                C7503a.m32099vf(randomAccessFile);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m33298vf(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m33296vf() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
