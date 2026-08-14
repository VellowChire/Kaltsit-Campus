package com.octopus.p1218ad;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p439il.AdBaseConstants;
import com.octopus.p1218ad.internal.p1260c.C17235c;
import com.octopus.p1218ad.internal.p1260c.C17246n;
import com.octopus.p1218ad.p1232d.C17171b;
import com.octopus.p1218ad.p1232d.C17181c;
import com.octopus.p1218ad.p1232d.p1256b.C17174c;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class DownloadService extends Service {

    /* JADX INFO: renamed from: f */
    private static C17235c.a f62261f;

    /* JADX INFO: renamed from: a */
    private long f62262a;

    /* JADX INFO: renamed from: b */
    private String f62263b;

    /* JADX INFO: renamed from: c */
    private DownloadManager f62264c;

    /* JADX INFO: renamed from: d */
    private C17076a f62265d;

    /* JADX INFO: renamed from: e */
    private C17077b f62266e;

    /* JADX INFO: renamed from: g */
    private HashMap<String, C17171b> f62267g;

    /* JADX INFO: renamed from: h */
    private HashMap<String, Boolean> f62268h;

    /* JADX INFO: renamed from: i */
    private HashMap<Long, String> f62269i;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onCreate()");
        this.f62264c = (DownloadManager) getSystemService(Constants.Stage.DOWNLOAD);
        this.f62265d = new C17076a(new Handler());
        this.f62266e = new C17077b();
        this.f62267g = new HashMap<>();
        this.f62268h = new HashMap<>();
        this.f62269i = new HashMap<>();
        m73424a();
    }

    @SuppressLint({"WrongConstant", "UnspecifiedRegisterReceiverFlag"})
    /* JADX INFO: renamed from: a */
    private void m73424a() {
        try {
            getContentResolver().registerContentObserver(Uri.parse("content://downloads/my_downloads"), true, this.f62265d);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
            registerReceiver(this.f62266e, intentFilter, 2);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m73433b() {
        if (this.f62265d != null) {
            getContentResolver().unregisterContentObserver(this.f62265d);
            this.f62265d = null;
            C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "unregisterContentObserver()");
        }
        C17077b c17077b = this.f62266e;
        if (c17077b != null) {
            unregisterReceiver(c17077b);
            this.f62266e = null;
            C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "unregisterReceiver()");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 1;
        }
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onStartCommand()");
        m73436c();
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: renamed from: c */
    private void m73436c() {
        C17171b c17171bM74500a = C17181c.m74498a(this).m74500a();
        if (c17171bM74500a == null) {
            return;
        }
        HashMap<String, C17171b> map = this.f62267g;
        if (map != null) {
            map.put(c17171bM74500a.m74429c(), c17171bM74500a);
        }
        HashMap<String, Boolean> map2 = this.f62268h;
        if (map2 != null && map2.get(c17171bM74500a.m74429c()) == null) {
            C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "not have package status...");
            this.f62268h.put(c17171bM74500a.m74429c(), Boolean.FALSE);
        }
        if (Octopus.getCustomController() != null && !TextUtils.isEmpty(Octopus.getCustomController().getAuthorities())) {
            this.f62263b = Octopus.getCustomController().getAuthorities();
        } else if (TextUtils.isEmpty(c17171bM74500a.m74433g())) {
            this.f62263b = getPackageName() + ".octopus.provider";
        } else {
            this.f62263b = c17171bM74500a.m74433g();
        }
        c17171bM74500a.m74427a(this.f62263b);
        C17174c.m74444a(c17171bM74500a.m74430d());
        m73430a(c17171bM74500a);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m73430a(C17171b c17171b) {
        HashMap<String, Boolean> map = this.f62268h;
        if (map != null && map.get(c17171b.m74429c()) != null && Boolean.TRUE.equals(this.f62268h.get(c17171b.m74429c()))) {
            C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "downloading..." + c17171b.m74429c() + "...please not repeat click");
            Toast.makeText(getApplicationContext(), "正在下载…请勿重复点击", 0).show();
            return;
        }
        File file = new File(c17171b.m74430d(), c17171b.m74428b());
        if (file.exists()) {
            try {
                C17181c.m74498a(this).m74510b(false);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setAction("android.intent.action.VIEW");
                Uri uriForFile = FileProvider.getUriForFile(this, c17171b.m74433g(), file);
                intent.addFlags(3);
                if (uriForFile != null) {
                    C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "uri......" + uriForFile);
                    intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                    startActivity(intent);
                    m73437c(c17171b);
                }
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(c17171b.m74426a()));
            request.setTitle(c17171b.m74431e());
            request.setDescription(c17171b.m74432f());
            request.setNotificationVisibility(1);
            request.setDestinationUri(Uri.fromFile(file));
            request.setMimeType(AdBaseConstants.MIME_APK);
            this.f62262a = this.f62264c.enqueue(request);
            C17177f.m74451b(com.ubix.ssp.open.comm.DownloadService.TAG, "mReqId:" + this.f62262a);
            HashMap<Long, String> map2 = this.f62269i;
            if (map2 != null) {
                map2.put(Long.valueOf(this.f62262a), c17171b.m74429c());
            }
            HashMap<String, Boolean> map3 = this.f62268h;
            if (map3 != null) {
                map3.put(c17171b.m74429c(), Boolean.TRUE);
            }
            Toast.makeText(getApplicationContext(), "已开始下载…", 0).show();
            C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "BEGIN_DOWNLOAD!");
            if (c17171b.m74434h() != null) {
                C17246n.m75135a(c17171b.m74434h().m73591a());
            }
        } catch (Exception e2) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
            try {
                if (!TextUtils.isEmpty(c17171b.m74426a()) && c17171b.m74426a().contains("http")) {
                    HashMap<String, Boolean> map4 = this.f62268h;
                    if (map4 != null) {
                        map4.put(c17171b.m74429c(), Boolean.TRUE);
                    }
                    Intent intent2 = new Intent();
                    intent2.setAction("android.intent.action.VIEW");
                    intent2.setData(Uri.parse(c17171b.m74426a()));
                    intent2.setFlags(268435456);
                    startActivity(intent2);
                }
            } catch (Exception e3) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onDestroy()");
        m73433b();
        m73438d();
    }

    /* JADX INFO: renamed from: a */
    public void m73439a(Long l) {
        try {
            HashMap<Long, String> map = this.f62269i;
            if (map != null) {
                String str = map.get(l);
                if (!TextUtils.isEmpty(str)) {
                    HashMap<String, Boolean> map2 = this.f62268h;
                    if (map2 != null) {
                        map2.put(str, Boolean.FALSE);
                    }
                    HashMap<String, C17171b> map3 = this.f62267g;
                    if (map3 != null) {
                        map3.remove(str);
                    }
                }
            }
            DownloadManager downloadManager = this.f62264c;
            if (downloadManager == null || l == null) {
                return;
            }
            downloadManager.remove(l.longValue());
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m73438d() {
        C17235c.a aVar = f62261f;
        if (aVar != null) {
            aVar.mo75057a();
        }
        if (this.f62268h != null) {
            this.f62268h = null;
        }
        if (this.f62267g != null) {
            this.f62267g = null;
        }
        if (this.f62269i != null) {
            this.f62269i = null;
        }
        C17181c.m74498a(this).m74514f();
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "releaseResources()");
    }

    /* JADX INFO: renamed from: com.octopus.ad.DownloadService$a */
    public class C17076a extends ContentObserver {
        public C17076a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            int[] iArr = {0, 0, 0};
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = DownloadService.this.f62264c.query(new DownloadManager.Query().setFilterById(DownloadService.this.f62262a));
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "onChange status：" + i);
                        if (i == 1) {
                            DownloadService.this.m73434b(C17181c.m74498a(DownloadService.this).m74500a());
                        }
                        iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("bytes_so_far"));
                        iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(C4594s.a.f12189f));
                        iArr[2] = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "progress：" + iArr[0] + "/" + iArr[1]);
                    }
                    if (cursorQuery == null) {
                        return;
                    }
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    if (cursorQuery == null) {
                        return;
                    }
                }
                cursorQuery.close();
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.DownloadService$b */
    public class C17077b extends BroadcastReceiver {
        private C17077b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                    long longExtra = intent.getLongExtra("extra_download_id", -1L);
                    DownloadManager downloadManager = (DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD);
                    DownloadManager.Query query = new DownloadManager.Query();
                    query.setFilterById(longExtra);
                    Cursor cursorQuery = downloadManager.query(query);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("status")) == 8) {
                            DownloadService.this.m73425a(context, longExtra);
                        }
                    } else {
                        DownloadService downloadService = DownloadService.this;
                        downloadService.m73439a(Long.valueOf(downloadService.f62262a));
                    }
                }
            } catch (Throwable th) {
                C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m73425a(Context context, long j) {
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "onReceived...download finish...begin install！");
        HashMap<Long, String> map = this.f62269i;
        if (map == null || this.f62267g == null) {
            return;
        }
        String str = map.get(Long.valueOf(j));
        HashMap<String, Boolean> map2 = this.f62268h;
        if (map2 != null) {
            map2.put(str, Boolean.FALSE);
        }
        C17171b c17171b = this.f62267g.get(str);
        if (c17171b != null) {
            if (c17171b.m74434h() != null) {
                C17246n.m75135a(c17171b.m74434h().m73593b());
            }
            m73426a(context, Long.valueOf(j), c17171b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m73426a(Context context, Long l, C17171b c17171b) {
        try {
            C17181c.m74498a(context).m74510b(false);
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setAction("android.intent.action.VIEW");
            Uri uriForFile = FileProvider.getUriForFile(context, this.f62263b, new File(c17171b.m74430d(), c17171b.m74428b()));
            intent.addFlags(3);
            if (uriForFile != null) {
                C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "uri......" + uriForFile);
                intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                context.startActivity(intent);
                m73437c(c17171b);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: b */
    private static File m73432b(Context context, long j) {
        Cursor cursorQuery;
        String path;
        DownloadManager downloadManager = (DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD);
        File file = null;
        if (j != -1) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(j);
            query.setFilterByStatus(8);
            if (downloadManager != null && (cursorQuery = downloadManager.query(query)) != null) {
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                    if (!TextUtils.isEmpty(string) && (path = Uri.parse(string).getPath()) != null) {
                        file = new File(path);
                    }
                }
                cursorQuery.close();
            }
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m73434b(final C17171b c17171b) {
        if (c17171b == null) {
            return;
        }
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk start--");
        C17235c.a aVarM75056a = C17235c.m75056a();
        f62261f = aVarM75056a;
        aVarM75056a.mo75058a(new C17235c.b() { // from class: com.octopus.ad.DownloadService.1
            @Override // com.octopus.p1218ad.internal.p1260c.C17235c.b
            /* JADX INFO: renamed from: a */
            public void mo73441a(long j, long j2) {
            }

            @Override // com.octopus.p1218ad.internal.p1260c.C17235c.b
            /* JADX INFO: renamed from: a */
            public boolean mo73442a(File file) {
                return true;
            }

            @Override // com.octopus.p1218ad.internal.p1260c.C17235c.b
            /* JADX INFO: renamed from: b */
            public void mo73443b(File file) {
                C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk onSuccess--");
                if (DownloadService.this.f62268h != null) {
                    DownloadService.this.f62268h.put(c17171b.m74429c(), Boolean.FALSE);
                }
                DownloadService.this.m73426a(DownloadService.this.getApplicationContext(), (Long) (-1L), c17171b);
            }

            @Override // com.octopus.p1218ad.internal.p1260c.C17235c.b
            /* JADX INFO: renamed from: a */
            public void mo73440a(int i) {
                C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk onFail--");
                try {
                    String strM74426a = c17171b.m74426a();
                    if (TextUtils.isEmpty(strM74426a) || !strM74426a.contains("http")) {
                        return;
                    }
                    if (DownloadService.this.f62268h != null) {
                        DownloadService.this.f62268h.put(c17171b.m74429c(), Boolean.TRUE);
                    }
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strM74426a));
                    intent.setFlags(268435456);
                    DownloadService.this.startActivity(intent);
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        });
        f62261f.mo75059a(new C17235c.d(c17171b.m74426a(), c17171b.m74430d(), c17171b.m74428b()));
    }

    /* JADX INFO: renamed from: c */
    private void m73437c(C17171b c17171b) {
        C17177f.m74449a(com.ubix.ssp.open.comm.DownloadService.TAG, "BEGIN_INSTALL!");
        if (c17171b.m74434h() != null) {
            C17246n.m75135a(c17171b.m74434h().m73595c());
        }
    }
}
