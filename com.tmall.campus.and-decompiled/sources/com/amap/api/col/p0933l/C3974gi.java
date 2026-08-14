package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.gi */
/* JADX INFO: compiled from: AdiuStorageModel.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3974gi {

    /* JADX INFO: renamed from: a */
    public static final String f7040a = C3957fs.m4543c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");

    /* JADX INFO: renamed from: f */
    public static C3974gi f7041f;

    /* JADX INFO: renamed from: b */
    public List<String> f7042b;

    /* JADX INFO: renamed from: c */
    public String f7043c;

    /* JADX INFO: renamed from: d */
    public final Context f7044d;

    /* JADX INFO: renamed from: e */
    public final Handler f7045e;

    /* JADX INFO: renamed from: a */
    public static C3974gi m4708a(Context context) {
        if (f7041f == null) {
            synchronized (C3974gi.class) {
                try {
                    if (f7041f == null) {
                        f7041f = new C3974gi(context);
                    }
                } finally {
                }
            }
        }
        return f7041f;
    }

    public C3974gi(Context context) {
        this.f7044d = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.f7045e = new a(Looper.getMainLooper(), this);
        } else {
            this.f7045e = new a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4711a(String str) {
        this.f7043c = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m4713b(String str) {
        List<String> list = this.f7042b;
        if (list != null) {
            list.clear();
            this.f7042b.add(str);
        }
        m4712a(str, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4712a(final String str, final int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: com.amap.api.col.3l.gi.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    String strM4739b = C3980go.m4739b(str);
                    if (TextUtils.isEmpty(strM4739b)) {
                        return;
                    }
                    if ((i & 1) > 0) {
                        try {
                            if (Settings.System.canWrite(C3974gi.this.f7044d)) {
                                Settings.System.putString(C3974gi.this.f7044d.getContentResolver(), C3974gi.this.f7043c, strM4739b);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if ((i & 16) > 0) {
                        C3976gk.m4721a(C3974gi.this.f7044d, C3974gi.this.f7043c, strM4739b);
                    }
                    if ((i & 256) > 0) {
                        SharedPreferences.Editor editorEdit = C3974gi.this.f7044d.getSharedPreferences(C3974gi.f7040a, 0).edit();
                        editorEdit.putString(C3974gi.this.f7043c, strM4739b);
                        editorEdit.apply();
                    }
                }
            }.start();
            return;
        }
        String strM4739b = C3980go.m4739b(str);
        if (!TextUtils.isEmpty(strM4739b)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.f7044d.getContentResolver(), this.f7043c, strM4739b);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                C3976gk.m4721a(this.f7044d, this.f7043c, strM4739b);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor editorEdit = this.f7044d.getSharedPreferences(f7040a, 0).edit();
                editorEdit.putString(this.f7043c, strM4739b);
                editorEdit.apply();
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.gi$a */
    /* JADX INFO: compiled from: AdiuStorageModel.java */
    public static final class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C3974gi> f7049a;

        public a(C3974gi c3974gi) {
            this.f7049a = new WeakReference<>(c3974gi);
        }

        public a(Looper looper, C3974gi c3974gi) {
            super(looper);
            this.f7049a = new WeakReference<>(c3974gi);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            C3974gi c3974gi = this.f7049a.get();
            if (c3974gi == null || message == null || (obj = message.obj) == null) {
                return;
            }
            c3974gi.m4712a((String) obj, message.what);
        }
    }
}
