package com.kwad.sdk.core.download.p1112b;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.InterfaceC15329d;
import com.kwad.sdk.api.push.KsNotificationCompat;
import com.kwad.sdk.core.C14534a;
import com.kwad.sdk.core.download.DownloadParams;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15526d;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15567av;
import com.kwad.sdk.utils.C15577bc;
import com.kwad.sdk.utils.C15634v;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15008a implements InterfaceC15329d {
    private static c aSm;
    private boolean aSo = false;
    private boolean aSp = false;
    private int aSq = 0;
    private static HashMap<String, WeakReference<Bitmap>> aSl = new HashMap<>();
    private static final Handler aSn = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m68402a(int i, Notification notification) {
        m68400LE();
        NotificationManager notificationManager = (NotificationManager) ServiceProvider.m70651Ud().getSystemService(RemoteMessageConst.NOTIFICATION);
        try {
            NotificationChannel notificationChannel = new NotificationChannel("download_channel", "ksad", 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
            notificationManager.notify(i, notification);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: LE */
    private static void m68400LE() {
        if (aSm != null) {
            return;
        }
        aSm = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ksad.action.ACTION_NOTIFICATION_CLICK_CONTROL_BTN");
        intentFilter.addAction("com.ksad.action.ACTION_NOTIFICATION_REMOVED");
        if (Build.VERSION.SDK_INT >= 33) {
            ServiceProvider.m70651Ud().registerReceiver(aSm, intentFilter, 2);
        } else {
            ServiceProvider.m70651Ud().registerReceiver(aSm, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: P */
    public static String m68401P(long j) {
        return String.format("%.2fMB", Float.valueOf((j / 1000.0f) / 1000.0f));
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: i */
    public final void mo68419i(DownloadTask downloadTask) {
        Object tag = downloadTask.getTag();
        if (tag instanceof DownloadParams) {
            String str = ((DownloadParams) tag).mAppIcon;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File fileMo70098cO = ((InterfaceC15526d) ServiceProvider.get(InterfaceC15526d.class)).mo70098cO(str);
            if (fileMo70098cO == null || !fileMo70098cO.exists()) {
                ((InterfaceC15526d) ServiceProvider.get(InterfaceC15526d.class)).mo70097a(true, str, "", "");
            }
        }
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: a */
    public final void mo68415a(DownloadTask downloadTask, boolean z) {
        C15010c c15010cM68437a;
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud == null || downloadTask.isNotificationRemoved() || (c15010cM68437a = C15010c.m68437a(contextM70651Ud, downloadTask.getId(), downloadTask.downloadEnablePause)) == null) {
            return;
        }
        if (!this.aSo) {
            this.aSo = true;
            this.aSp = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70156Gi();
            this.aSq = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70157Gj();
        }
        C14994c.m68247d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadProgress");
        m68405a(contextM70651Ud, c15010cM68437a, b.m68423a(downloadTask, "正在下载", null, this.aSp, this.aSq));
        m68403a(contextM70651Ud, c15010cM68437a.build(), false, true, null, downloadTask.getId(), z ? 1 : 0, downloadTask.isCompleted() ? 1 : 0);
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: j */
    public final void mo68420j(DownloadTask downloadTask) {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud == null || downloadTask.isNotificationRemoved()) {
            return;
        }
        String str = (downloadTask.getSmallFileSoFarBytes() <= 0 || downloadTask.getSmallFileTotalBytes() <= 0) ? "准备下载" : "正在下载";
        if (!this.aSo) {
            this.aSo = true;
            this.aSp = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70156Gi();
            this.aSq = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70157Gj();
        }
        C14994c.m68247d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadError");
        b bVarM68423a = b.m68423a(downloadTask, str, null, this.aSp, this.aSq);
        C15010c c15010cM68437a = C15010c.m68437a(contextM70651Ud, downloadTask.getId(), downloadTask.downloadEnablePause);
        if (c15010cM68437a == null) {
            return;
        }
        m68405a(contextM70651Ud, c15010cM68437a, bVarM68423a);
        m68403a(contextM70651Ud, c15010cM68437a.build(), false, true, null, downloadTask.getId(), 1, downloadTask.isCompleted() ? 1 : 0);
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: k */
    public final void mo68421k(DownloadTask downloadTask) {
        DownloadParams downloadParamsM68413m;
        C15009b c15009bM68436bT;
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud == null || (downloadParamsM68413m = m68413m(downloadTask)) == null || (c15009bM68436bT = C15009b.m68436bT(contextM70651Ud)) == null) {
            return;
        }
        if (!this.aSo) {
            this.aSo = true;
            this.aSp = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70156Gi();
            this.aSq = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70157Gj();
        }
        C14994c.m68247d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadCompleted");
        m68404a(contextM70651Ud, c15009bM68436bT, b.m68423a(downloadTask, "下载完成", "立即安装", this.aSp, this.aSq));
        C14534a.m67025IH().m67026a(downloadTask.getTargetFilePath(), downloadParamsM68413m);
        C14534a.m67025IH().m67026a(downloadParamsM68413m.mPkgname, downloadParamsM68413m);
        m68403a(contextM70651Ud, c15009bM68436bT.build(), false, false, C15567av.m71046a(contextM70651Ud, new File(downloadTask.getTargetFilePath()), downloadParamsM68413m.mTaskId, downloadParamsM68413m.requestInstallPermission), downloadTask.getId(), 1, 1);
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: g */
    public final void mo68418g(File file) {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud == null) {
            return;
        }
        DownloadParams downloadParamsM67027dS = C14534a.m67025IH().m67027dS(file.getAbsolutePath());
        C14534a.m67025IH().m67028dT(file.getAbsolutePath());
        if (downloadParamsM67027dS == null) {
            return;
        }
        AdTemplate adTemplateM67029dU = C14534a.m67025IH().m67029dU(downloadParamsM67027dS.mDownloadid);
        if (adTemplateM67029dU != null) {
            adTemplateM67029dU.installFrom = "recall";
        }
        b bVarM68424a = b.m68424a(downloadParamsM67027dS, "下载完成", "立即安装");
        C15009b c15009bM68436bT = C15009b.m68436bT(contextM70651Ud);
        if (c15009bM68436bT == null) {
            return;
        }
        m68404a(contextM70651Ud, c15009bM68436bT, bVarM68424a);
        m68403a(contextM70651Ud, c15009bM68436bT.build(), false, false, C15567av.m71046a(contextM70651Ud, file, downloadParamsM67027dS.mTaskId, downloadParamsM67027dS.requestInstallPermission), downloadParamsM67027dS.mTaskId, 1, 2);
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: cM */
    public final void mo68416cM(String str) {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        DownloadParams downloadParamsM67027dS = C14534a.m67025IH().m67027dS(str);
        C14534a.m67025IH().m67028dT(str);
        if (contextM70651Ud == null || downloadParamsM67027dS == null) {
            return;
        }
        C14534a.m67025IH().m67028dT(downloadParamsM67027dS.filePath);
        b bVarM68424a = b.m68424a(downloadParamsM67027dS, "安装完成", "立刻打开");
        C15009b c15009bM68436bT = C15009b.m68436bT(contextM70651Ud);
        if (c15009bM68436bT == null) {
            return;
        }
        m68404a(contextM70651Ud, c15009bM68436bT, bVarM68424a);
        m68403a(contextM70651Ud, c15009bM68436bT.build(), false, false, C15567av.m71049d(contextM70651Ud, downloadParamsM67027dS.mPkgname, downloadParamsM67027dS.mTaskId), downloadParamsM67027dS.mTaskId, 1, 2);
    }

    /* JADX INFO: renamed from: m */
    private static DownloadParams m68413m(DownloadTask downloadTask) {
        DownloadParams downloadParams;
        if (downloadTask == null) {
            return null;
        }
        Object tag = downloadTask.getTag();
        if (tag instanceof DownloadParams) {
            downloadParams = (DownloadParams) tag;
        } else {
            downloadParams = new DownloadParams();
        }
        downloadParams.mAppSize = downloadTask.getSmallFileTotalBytes();
        downloadParams.mTaskId = downloadTask.getId();
        downloadParams.filePath = downloadTask.getTargetFilePath();
        return downloadParams;
    }

    /* JADX INFO: renamed from: a */
    private boolean m68410a(C15010c c15010c, File file) {
        try {
            c15010c.setIcon(m68414q(file));
            return true;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            C15535d.gatherException(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m68408a(Context context, C15010c c15010c, String str) {
        try {
            c15010c.setIcon(m68399J(context, str));
            return true;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            C15535d.gatherException(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m68409a(C15009b c15009b, File file) {
        try {
            c15009b.setIcon(m68414q(file));
            return true;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            C15535d.gatherException(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m68407a(Context context, C15009b c15009b, String str) {
        try {
            c15009b.setIcon(m68399J(context, str));
            return true;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            C15535d.gatherException(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private static Bitmap m68414q(File file) {
        String absolutePath = file.getAbsolutePath();
        WeakReference<Bitmap> weakReference = aSl.get(absolutePath);
        Bitmap bitmap = weakReference != null ? weakReference.get() : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath);
        aSl.put(absolutePath, new WeakReference<>(bitmapDecodeFile));
        return bitmapDecodeFile;
    }

    /* JADX INFO: renamed from: J */
    private static Bitmap m68399J(Context context, String str) {
        WeakReference<Bitmap> weakReference = aSl.get(str);
        Bitmap bitmap = weakReference != null ? weakReference.get() : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C15577bc.m71073dN(context), C15577bc.m71072aD(context, str));
        aSl.put(str, new WeakReference<>(bitmapDecodeResource));
        return bitmapDecodeResource;
    }

    @Override // com.kwad.sdk.InterfaceC15329d
    /* JADX INFO: renamed from: dn */
    public final void mo68417dn(int i) {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud == null) {
            return;
        }
        ((NotificationManager) contextM70651Ud.getSystemService(RemoteMessageConst.NOTIFICATION)).cancel(i);
    }

    /* JADX INFO: renamed from: a */
    private void m68403a(Context context, RemoteViews remoteViews, boolean z, boolean z2, @Nullable PendingIntent pendingIntent, int i, int i2, int i3) {
        KsNotificationCompat.Builder builder = new KsNotificationCompat.Builder(context, "download_channel");
        builder.setWhen(System.currentTimeMillis()).setOngoing(false).setAutoCancel(false).setOnlyAlertOnce(true).setPriority(-1).setContentIntent(pendingIntent).setSmallIcon(C15577bc.getAppIconId(context));
        m68406a(builder, remoteViews);
        if (z2) {
            Intent intent = new Intent("com.ksad.action.ACTION_NOTIFICATION_REMOVED");
            intent.putExtra("taskId", i);
            builder.setDeleteIntent(C15567av.m71045a(context, i, intent));
        }
        Handler handler = aSn;
        handler.removeMessages(i);
        handler.obtainMessage(i, i2, i3, builder.build()).sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    private static void m68406a(KsNotificationCompat.Builder builder, RemoteViews remoteViews) {
        try {
            builder.setDecoratedCustomStyle().setCustomBigContentView(remoteViews).setCustomContentView(remoteViews);
        } catch (Throwable unused) {
            builder.setContent(remoteViews);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.b.a$a */
    public static class a extends Handler {
        private final SparseArray<Long> aSr;

        public a() {
            super(Looper.getMainLooper());
            this.aSr = new SparseArray<>();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = message.arg1 == 1;
            int i = message.arg2;
            boolean z2 = i == 1;
            boolean z3 = i == 2;
            Long l = this.aSr.get(message.what);
            NotificationManager notificationManager = (NotificationManager) C14444c.m66614Ey().getContext().getSystemService(RemoteMessageConst.NOTIFICATION);
            if (notificationManager == null) {
                return;
            }
            if (C14444c.m66614Ey().m66625dk(message.what) == null && !z3) {
                removeMessages(message.what);
                notificationManager.cancel(message.what);
            } else {
                if (z || l == null || System.currentTimeMillis() - l.longValue() >= 110) {
                    if (z2) {
                        notificationManager.cancel(message.what);
                    }
                    C15008a.m68402a(message.what, (Notification) message.obj);
                    this.aSr.put(message.what, Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                sendMessageDelayed(Message.obtain(message), (l.longValue() + 110) - System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m68405a(Context context, C15010c c15010c, b bVar) {
        c15010c.setName(bVar.getName());
        File fileM68430LJ = bVar.m68430LJ();
        if (fileM68430LJ == null || !fileM68430LJ.exists() || !m68410a(c15010c, fileM68430LJ)) {
            m68408a(context, c15010c, b.m68422LF());
        }
        c15010c.setStatus(bVar.m68429LI());
        c15010c.setSize(bVar.m68427LG());
        c15010c.setPercentNum(bVar.m68431LK());
        c15010c.setProgress(100, bVar.getProgress(), false);
        c15010c.setControlBtnPaused(bVar.isPaused());
    }

    /* JADX INFO: renamed from: a */
    private void m68404a(Context context, C15009b c15009b, b bVar) {
        c15009b.setName(bVar.getName());
        File fileM68430LJ = bVar.m68430LJ();
        if (fileM68430LJ == null || !fileM68430LJ.exists() || !m68409a(c15009b, fileM68430LJ)) {
            m68407a(context, c15009b, b.m68422LF());
        }
        c15009b.setStatus(bVar.m68429LI());
        c15009b.setSize(bVar.m68428LH());
        c15009b.setInstallText(bVar.m68432LL());
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.b.a$b */
    public static class b {
        private static String aSs = "ksad_notification_default_icon";
        private String aSt;
        private String aSu;
        private String aSw;
        private String auA;
        private String name;
        private int progress;
        private File aSv = null;
        private boolean aSx = false;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static b m68423a(DownloadTask downloadTask, String str, String str2, boolean z, int i) {
            b bVar = new b();
            Object tag = downloadTask.getTag();
            if (tag instanceof DownloadParams) {
                DownloadParams downloadParams = (DownloadParams) tag;
                File fileMo70098cO = ((InterfaceC15526d) ServiceProvider.get(InterfaceC15526d.class)).mo70098cO(downloadParams.mAppIcon);
                if (fileMo70098cO != null && fileMo70098cO.exists()) {
                    bVar.aSv = fileMo70098cO;
                }
                bVar.name = downloadParams.mAppName;
            }
            bVar.aSx = downloadTask.isPaused();
            bVar.auA = str;
            bVar.aSw = str2;
            bVar.aSu = C15008a.m68401P(downloadTask.getSmallFileTotalBytes());
            int iM71436a = C15634v.m71436a(downloadTask.getSmallFileSoFarBytes(), downloadTask.getSmallFileTotalBytes(), z, i);
            bVar.progress = iM71436a;
            bVar.aSt = C15008a.m68401P((long) (((double) downloadTask.getSmallFileTotalBytes()) * ((((double) iM71436a) * 1.0d) / 100.0d))) + " / " + C15008a.m68401P(downloadTask.getSmallFileTotalBytes());
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static b m68424a(DownloadParams downloadParams, String str, String str2) {
            File fileMo70098cO;
            b bVar = new b();
            bVar.name = downloadParams.mAppName;
            if (!TextUtils.isEmpty(downloadParams.mAppIcon) && (fileMo70098cO = ((InterfaceC15526d) ServiceProvider.get(InterfaceC15526d.class)).mo70098cO(downloadParams.mAppIcon)) != null && fileMo70098cO.exists()) {
                bVar.aSv = fileMo70098cO;
            }
            bVar.auA = str;
            bVar.aSu = C15008a.m68401P(downloadParams.mAppSize);
            bVar.aSw = str2;
            return bVar;
        }

        /* JADX INFO: renamed from: LF */
        public static String m68422LF() {
            return aSs;
        }

        public final String getName() {
            String str = this.name;
            return str == null ? "" : str;
        }

        /* JADX INFO: renamed from: LG */
        public final String m68427LG() {
            return this.aSt;
        }

        /* JADX INFO: renamed from: LH */
        public final String m68428LH() {
            return this.aSu;
        }

        /* JADX INFO: renamed from: LI */
        public final String m68429LI() {
            return this.auA;
        }

        /* JADX INFO: renamed from: LJ */
        public final File m68430LJ() {
            return this.aSv;
        }

        /* JADX INFO: renamed from: LK */
        public final String m68431LK() {
            return "正在下载 " + this.progress + "%";
        }

        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: LL */
        public final String m68432LL() {
            return this.aSw;
        }

        public final boolean isPaused() {
            return this.aSx;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.b.a$c */
    public static class c extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            String action = intent.getAction();
            if ("com.ksad.action.ACTION_NOTIFICATION_CLICK_CONTROL_BTN".equals(action)) {
                m68433e(intent);
            } else if ("com.ksad.action.ACTION_NOTIFICATION_REMOVED".equals(action)) {
                m68434f(intent);
            }
        }

        /* JADX INFO: renamed from: e */
        private static void m68433e(@NonNull Intent intent) {
            DownloadTask downloadTaskM68435g = m68435g(intent);
            if (downloadTaskM68435g == null) {
                return;
            }
            C14444c.m66614Ey().m66626dm(downloadTaskM68435g.getId());
        }

        /* JADX INFO: renamed from: f */
        private static void m68434f(@NonNull Intent intent) {
            DownloadTask downloadTaskM68435g = m68435g(intent);
            if (downloadTaskM68435g == null) {
                return;
            }
            downloadTaskM68435g.setNotificationRemoved(true);
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        private static DownloadTask m68435g(Intent intent) {
            int i = intent.getExtras().getInt("taskId", 0);
            if (i == 0) {
                return null;
            }
            return C14444c.m66614Ey().m66625dk(i);
        }
    }
}
