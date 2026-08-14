package com.smartdigimkt.p1339i;

import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.i.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18022a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66623a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f66624b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f66625c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f66626d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18030i f66627e;

    public RunnableC18022a(long j, long j2, C17892r c17892r, C18030i c18030i, boolean z) {
        this.f66627e = c18030i;
        this.f66623a = c17892r;
        this.f66624b = j;
        this.f66625c = j2;
        this.f66626d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017b A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0016, B:8:0x000d, B:12:0x001c, B:16:0x0039, B:19:0x0046, B:48:0x0173, B:50:0x017b, B:51:0x0180, B:53:0x0192, B:55:0x01a5, B:54:0x019c, B:21:0x005f, B:23:0x0067, B:24:0x0082, B:26:0x008a, B:28:0x00a6, B:32:0x00c0, B:34:0x00ca, B:36:0x00d0, B:38:0x00eb, B:39:0x0103, B:41:0x010b, B:42:0x0124, B:44:0x012c, B:46:0x0132, B:47:0x0152), top: B:59:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0192 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0016, B:8:0x000d, B:12:0x001c, B:16:0x0039, B:19:0x0046, B:48:0x0173, B:50:0x017b, B:51:0x0180, B:53:0x0192, B:55:0x01a5, B:54:0x019c, B:21:0x005f, B:23:0x0067, B:24:0x0082, B:26:0x008a, B:28:0x00a6, B:32:0x00c0, B:34:0x00ca, B:36:0x00d0, B:38:0x00eb, B:39:0x0103, B:41:0x010b, B:42:0x0124, B:44:0x012c, B:46:0x0132, B:47:0x0152), top: B:59:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019c A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0016, B:8:0x000d, B:12:0x001c, B:16:0x0039, B:19:0x0046, B:48:0x0173, B:50:0x017b, B:51:0x0180, B:53:0x0192, B:55:0x01a5, B:54:0x019c, B:21:0x005f, B:23:0x0067, B:24:0x0082, B:26:0x008a, B:28:0x00a6, B:32:0x00c0, B:34:0x00ca, B:36:0x00d0, B:38:0x00eb, B:39:0x0103, B:41:0x010b, B:42:0x0124, B:44:0x012c, B:46:0x0132, B:47:0x0152), top: B:59:0x0001 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String string;
        String string2;
        try {
            C18030i c18030i = this.f66627e;
            if (c18030i.f66645a == null) {
                Context context = c18030i.f66647c;
                c18030i.f66645a = context == null ? null : (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            }
            C18031j c18031jM77031a = C18030i.m77031a(this.f66627e, this.f66623a);
            NotificationCompat.Builder progress = c18031jM77031a.f66650b;
            C18030i.m77032a(this.f66627e, this.f66623a, progress, c18031jM77031a);
            int i2 = c18031jM77031a.f66651c;
            C17892r c17892r = this.f66623a;
            boolean z = c17892r.f66154q == 2;
            String string3 = "default";
            if (c17892r.f66156s != EnumC17875c.INSTALLED) {
                if (this.f66623a.f66156s == EnumC17875c.FINISH) {
                    string3 = this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_click_to_install", "string"));
                    i = 100;
                } else if (this.f66623a.f66156s == EnumC17875c.FAIL) {
                    string2 = this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_click_to_retry", "string"));
                } else {
                    C18030i c18030i2 = this.f66627e;
                    long j = this.f66624b;
                    long j2 = this.f66625c;
                    c18030i2.getClass();
                    i = (int) (((j * 1.0f) / j2) * 100.0f);
                    if (!this.f66626d && i2 == i) {
                        return;
                    }
                    c18031jM77031a.f66651c = i;
                    if (this.f66623a.f66156s == EnumC17875c.IDLE) {
                        string = this.f66623a.f66155r == 2 ? this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_waiting_for_download", "string")) : this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_waiting_for_download_or_pause", "string"));
                    } else if (this.f66623a.f66156s == EnumC17875c.PAUSE) {
                        string3 = this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_continue_to_download", "string"));
                    } else if (this.f66623a.f66156s == EnumC17875c.LOADING) {
                        string = this.f66623a.f66155r == 2 ? this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_in_download", "string"), String.valueOf(i)) : this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_in_download_or_pause", "string"), String.valueOf(i));
                    }
                    string3 = string;
                    z = false;
                }
                if (this.f66623a.f66156s == EnumC17875c.LOADING) {
                    progress = progress.setProgress(100, i, false);
                }
                progress.setContentText(string3).setStyle(new NotificationCompat.BigTextStyle().bigText(string3));
                if (z) {
                    progress.setOngoing(true).setAutoCancel(false);
                } else {
                    progress.setOngoing(false).setAutoCancel(true);
                }
                this.f66627e.f66645a.notify(c18031jM77031a.f66649a, progress.build());
            }
            string2 = this.f66627e.f66647c.getResources().getString(AbstractC19247k.m78322a(this.f66627e.f66647c, "notification_click_to_open", "string"));
            string3 = string2;
            i = 0;
            z = true;
            if (this.f66623a.f66156s == EnumC17875c.LOADING) {
            }
            progress.setContentText(string3).setStyle(new NotificationCompat.BigTextStyle().bigText(string3));
            if (z) {
            }
            this.f66627e.f66645a.notify(c18031jM77031a.f66649a, progress.build());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
