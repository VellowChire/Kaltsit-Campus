package com.amap.api.col.p094s;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.co */
/* JADX INFO: compiled from: AdiuStorageModel.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4185co {

    /* JADX INFO: renamed from: a */
    public static final String f8614a = C4174cd.m6167c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");

    /* JADX INFO: renamed from: f */
    public static C4185co f8615f;

    /* JADX INFO: renamed from: b */
    public List<String> f8616b;

    /* JADX INFO: renamed from: c */
    public String f8617c;

    /* JADX INFO: renamed from: d */
    public final Context f8618d;

    /* JADX INFO: renamed from: e */
    public final Handler f8619e;

    /* JADX INFO: renamed from: a */
    public static C4185co m6241a(Context context) {
        if (f8615f == null) {
            synchronized (C4185co.class) {
                try {
                    if (f8615f == null) {
                        f8615f = new C4185co(context);
                    }
                } finally {
                }
            }
        }
        return f8615f;
    }

    public C4185co(Context context) {
        this.f8618d = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.f8619e = new a(Looper.getMainLooper(), this);
        } else {
            this.f8619e = new a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6244a(String str) {
        this.f8617c = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m6246b(String str) {
        List<String> list = this.f8616b;
        if (list != null) {
            list.clear();
            this.f8616b.add(str);
        }
        m6245a(str, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6245a(final String str, final int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: com.amap.api.col.s.co.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    String strM6272b = C4191cu.m6272b(str);
                    if (TextUtils.isEmpty(strM6272b)) {
                        return;
                    }
                    if ((i & 1) > 0) {
                        try {
                            if (Settings.System.canWrite(C4185co.this.f8618d)) {
                                Settings.System.putString(C4185co.this.f8618d.getContentResolver(), C4185co.this.f8617c, strM6272b);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if ((i & 16) > 0) {
                        C4187cq.m6254a(C4185co.this.f8618d, C4185co.this.f8617c, strM6272b);
                    }
                    if ((i & 256) > 0) {
                        SharedPreferences.Editor editorEdit = C4185co.this.f8618d.getSharedPreferences(C4185co.f8614a, 0).edit();
                        editorEdit.putString(C4185co.this.f8617c, strM6272b);
                        editorEdit.apply();
                    }
                }
            }.start();
            return;
        }
        String strM6272b = C4191cu.m6272b(str);
        if (!TextUtils.isEmpty(strM6272b)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.f8618d.getContentResolver(), this.f8617c, strM6272b);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                C4187cq.m6254a(this.f8618d, this.f8617c, strM6272b);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor editorEdit = this.f8618d.getSharedPreferences(f8614a, 0).edit();
                editorEdit.putString(this.f8617c, strM6272b);
                editorEdit.apply();
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.co$a */
    /* JADX INFO: compiled from: AdiuStorageModel.java */
    public static final class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C4185co> f8623a;

        public a(C4185co c4185co) {
            this.f8623a = new WeakReference<>(c4185co);
        }

        public a(Looper looper, C4185co c4185co) {
            super(looper);
            this.f8623a = new WeakReference<>(c4185co);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            C4185co c4185co = this.f8623a.get();
            if (c4185co == null || message == null || (obj = message.obj) == null) {
                return;
            }
            c4185co.m6245a((String) obj, message.what);
        }
    }
}
