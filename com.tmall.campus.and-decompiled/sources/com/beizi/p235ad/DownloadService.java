package com.beizi.p235ad;

import android.app.DownloadManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.anythink.core.common.p119f.C4594s;
import com.beizi.fusion.AbstractC6108c8;
import com.beizi.fusion.AbstractC6177em;
import com.beizi.fusion.AbstractC6220g8;
import com.beizi.fusion.AbstractC6275i7;
import com.beizi.fusion.AbstractC6440nh;
import com.beizi.fusion.C6284ih;
import com.beizi.p235ad.lance.ApkBean;
import com.byazt.p439il.AdBaseConstants;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public final class DownloadService extends Service {

    /* JADX INFO: renamed from: j */
    private static AbstractC6275i7.a f22082j;

    /* JADX INFO: renamed from: a */
    private long f22083a;

    /* JADX INFO: renamed from: b */
    private String f22084b;

    /* JADX INFO: renamed from: c */
    private DownloadManager f22085c;

    /* JADX INFO: renamed from: d */
    private C5881b f22086d;

    /* JADX INFO: renamed from: e */
    private C5882c f22087e;

    /* JADX INFO: renamed from: f */
    private HashMap f22088f;

    /* JADX INFO: renamed from: g */
    private HashMap f22089g;

    /* JADX INFO: renamed from: h */
    private HashMap f22090h;

    /* JADX INFO: renamed from: i */
    private ApkBean f22091i;

    /* JADX INFO: renamed from: com.beizi.ad.DownloadService$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5880a implements AbstractC6275i7.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ApkBean f22092a;

        public C5880a(ApkBean apkBean) {
            this.f22092a = apkBean;
        }

        @Override // com.beizi.fusion.AbstractC6275i7.b
        /* JADX INFO: renamed from: a */
        public void mo18924a(long j, long j2) {
        }

        @Override // com.beizi.fusion.AbstractC6275i7.b
        /* JADX INFO: renamed from: b */
        public boolean mo18926b(File file) {
            return true;
        }

        @Override // com.beizi.fusion.AbstractC6275i7.b
        /* JADX INFO: renamed from: a */
        public void mo18925a(File file) {
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk onSuccess--");
            if (DownloadService.this.f22089g != null) {
                DownloadService.this.f22089g.put(this.f22092a.getPkgName(), Boolean.FALSE);
            }
            DownloadService.this.m18907a(DownloadService.this.getApplicationContext(), -1L, this.f22092a);
        }

        @Override // com.beizi.fusion.AbstractC6275i7.b
        /* JADX INFO: renamed from: a */
        public void mo18923a(int i) {
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk onFail--");
            try {
                String apkUrl = this.f22092a.getApkUrl();
                if (TextUtils.isEmpty(apkUrl) || !apkUrl.contains("http")) {
                    return;
                }
                if (DownloadService.this.f22089g != null) {
                    DownloadService.this.f22089g.put(this.f22092a.getPkgName(), Boolean.TRUE);
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(apkUrl));
                intent.setFlags(268435456);
                DownloadService.this.startActivity(intent);
            } catch (Exception e) {
                AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "skip browser fail:" + e);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.DownloadService$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5881b extends ContentObserver {
        public C5881b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            int[] iArr = {0, 0, 0};
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = DownloadService.this.f22085c.query(new DownloadManager.Query().setFilterById(DownloadService.this.f22083a));
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "onChange status：" + i);
                        if (i == 1) {
                            DownloadService downloadService = DownloadService.this;
                            downloadService.m18914b(downloadService.f22091i);
                        }
                        iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("bytes_so_far"));
                        iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(C4594s.a.f12189f));
                        iArr[2] = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "progress：" + iArr[0] + "/" + iArr[1] + "");
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.DownloadService$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5882c extends BroadcastReceiver {
        public C5882c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "onReceived...download finish...begin install！");
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                if (DownloadService.this.f22090h != null && DownloadService.this.f22088f != null) {
                    String str = (String) DownloadService.this.f22090h.get(Long.valueOf(longExtra));
                    if (DownloadService.this.f22089g != null) {
                        DownloadService.this.f22089g.put(str, Boolean.FALSE);
                    }
                    ApkBean apkBean = (ApkBean) DownloadService.this.f22088f.get(str);
                    if (apkBean != null) {
                        if (apkBean.getmFollowTrackExt() != null) {
                            AbstractC6177em.m21088a(apkBean.getmFollowTrackExt().m25869e());
                        }
                        if (context.getPackageManager().canRequestPackageInstalls()) {
                            DownloadService.this.m18907a(context, Long.valueOf(longExtra), apkBean);
                        } else {
                            DownloadService.this.m18907a(context, Long.valueOf(longExtra), apkBean);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18911a(String str) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onCreate()");
        this.f22085c = (DownloadManager) getSystemService(Constants.Stage.DOWNLOAD);
        this.f22086d = new C5881b(new Handler());
        this.f22087e = new C5882c();
        this.f22088f = new HashMap();
        this.f22089g = new HashMap();
        this.f22090h = new HashMap();
        m18906a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onDestroy()");
        m18916c();
        m18913b();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Bundle bundleExtra;
        if (intent == null) {
            return 2;
        }
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "DownloadService onStartCommand()");
        try {
            if (intent.getExtras() != null && (bundleExtra = intent.getBundleExtra("data")) != null && bundleExtra.containsKey("apkBean")) {
                this.f22091i = (ApkBean) bundleExtra.getSerializable("apkBean");
            }
            m18917c(this.f22091i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 2;
    }

    /* JADX INFO: renamed from: b */
    private void m18913b() {
        AbstractC6275i7.a aVar = f22082j;
        if (aVar != null) {
            aVar.destroy();
        }
        if (this.f22089g != null) {
            this.f22089g = null;
        }
        if (this.f22088f != null) {
            this.f22088f = null;
        }
        if (this.f22090h != null) {
            this.f22090h = null;
        }
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "releaseResources()");
    }

    /* JADX INFO: renamed from: c */
    private void m18916c() {
        getContentResolver().unregisterContentObserver(this.f22086d);
        unregisterReceiver(this.f22087e);
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "unregister()");
    }

    /* JADX INFO: renamed from: d */
    private void m18919d(ApkBean apkBean) {
        if (apkBean == null) {
            return;
        }
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "BEGIN_INSTALL!");
        if (apkBean.getmFollowTrackExt() != null) {
            AbstractC6177em.m21088a(apkBean.getmFollowTrackExt().m25863b());
        }
        if (!TextUtils.isEmpty(apkBean.getPkgName()) && apkBean.isSendLocalBroadcast()) {
            m18911a(apkBean.getPkgName());
        }
    }

    /* JADX INFO: renamed from: e */
    private void m18921e(ApkBean apkBean) {
        try {
            if (!TextUtils.isEmpty(apkBean.getPkgName()) && apkBean.isSendLocalBroadcast()) {
                C6284ih c6284ihM22101a = C6284ih.m22101a(this);
                Intent intent = new Intent("com.beizi.fusion.download.receiver");
                intent.putExtra("pkName", apkBean.getPkgName());
                c6284ihM22101a.m22106a(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18906a() {
        getContentResolver().registerContentObserver(Uri.parse("content://downloads/my_downloads"), true, this.f22086d);
        if (Build.VERSION.SDK_INT >= 31) {
            registerReceiver(this.f22087e, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
        } else {
            registerReceiver(this.f22087e, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m18917c(ApkBean apkBean) {
        if (apkBean == null) {
            return;
        }
        HashMap map = this.f22088f;
        if (map != null) {
            map.put(apkBean.getPkgName(), apkBean);
        }
        HashMap map2 = this.f22089g;
        if (map2 != null && map2.get(apkBean.getPkgName()) == null) {
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "not have package status...");
            this.f22089g.put(apkBean.getPkgName(), Boolean.FALSE);
        }
        if (TextUtils.isEmpty(apkBean.getAuthorities())) {
            this.f22084b = getPackageName() + ".bz.fileprovider";
        } else {
            this.f22084b = apkBean.getAuthorities();
        }
        AbstractC6108c8.m20424a(apkBean.getDownloadPath());
        m18910a(apkBean);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m18910a(ApkBean apkBean) {
        m18921e(apkBean);
        HashMap map = this.f22089g;
        if (map != null && map.get(apkBean.getPkgName()) != null && ((Boolean) this.f22089g.get(apkBean.getPkgName())).booleanValue()) {
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "downloading..." + apkBean.getPkgName() + "...please not repeat click");
            return;
        }
        File file = new File(apkBean.getDownloadPath(), apkBean.getPkgName() + ".zip");
        if (file.exists()) {
            file.delete();
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "apkCacheFile......remove:" + file.exists());
        }
        File file2 = new File(apkBean.getDownloadPath(), apkBean.getApkName());
        if (file2.exists()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setAction("android.intent.action.VIEW");
                Uri uriForFile = FileProvider.getUriForFile(this, apkBean.getAuthorities(), file2);
                intent.addFlags(3);
                if (uriForFile != null) {
                    intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                    startActivity(intent);
                    m18919d(apkBean);
                    return;
                }
            } catch (Exception e) {
                Log.d("lance", "apkFile.exists():" + e);
            }
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(apkBean.getApkUrl()));
            request.setTitle(apkBean.getApkTittleName());
            request.setDescription(apkBean.getApkDesc());
            request.setNotificationVisibility(1);
            request.setDestinationUri(Uri.fromFile(file));
            request.setMimeType(AdBaseConstants.MIME_APK);
            this.f22083a = this.f22085c.enqueue(request);
            AbstractC6440nh.m23345d(com.ubix.ssp.open.comm.DownloadService.TAG, "mReqId:" + this.f22083a);
            HashMap map2 = this.f22090h;
            if (map2 != null) {
                map2.put(Long.valueOf(this.f22083a), apkBean.getPkgName());
            }
            HashMap map3 = this.f22089g;
            if (map3 != null) {
                map3.put(apkBean.getPkgName(), Boolean.TRUE);
            }
            Toast.makeText(this, "已开始下载…", 0).show();
            AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "BEGIN_DOWNLOAD!");
            if (apkBean.getmFollowTrackExt() != null) {
                AbstractC6177em.m21088a(apkBean.getmFollowTrackExt().m25861a());
            }
        } catch (Exception e2) {
            Log.d("lance", "DownloadManager download fail:" + e2);
            try {
                if (!TextUtils.isEmpty(apkBean.getApkUrl()) && apkBean.getApkUrl().contains("http")) {
                    HashMap map4 = this.f22089g;
                    if (map4 != null) {
                        map4.put(apkBean.getPkgName(), Boolean.TRUE);
                    }
                    Intent intent2 = new Intent();
                    intent2.setAction("android.intent.action.VIEW");
                    intent2.setData(Uri.parse(apkBean.getApkUrl()));
                    intent2.setFlags(268435456);
                    startActivity(intent2);
                }
            } catch (Exception e3) {
                Log.d("lance", "skip browser fail:" + e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18914b(ApkBean apkBean) {
        if (apkBean == null) {
            return;
        }
        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "--appUpdate downloadApk start--");
        AbstractC6275i7.a aVarM22071a = AbstractC6275i7.m22071a();
        f22082j = aVarM22071a;
        aVarM22071a.mo22072a(new C5880a(apkBean));
        f22082j.mo22073a(new AbstractC6275i7.d(apkBean.getApkUrl(), apkBean.getDownloadPath(), apkBean.getApkName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18907a(Context context, Long l, ApkBean apkBean) {
        try {
            File file = new File(apkBean.getDownloadPath(), apkBean.getPkgName() + ".zip");
            if (file.exists()) {
                String fileMD5 = apkBean.getFileMD5();
                String strM21474a = AbstractC6220g8.m21474a(file.getAbsolutePath());
                if (TextUtils.isEmpty(fileMD5) || fileMD5.equals(strM21474a)) {
                    if (file.exists()) {
                        File file2 = new File(apkBean.getDownloadPath(), apkBean.getApkName());
                        file.renameTo(file2);
                        AbstractC6440nh.m23342a(com.ubix.ssp.open.comm.DownloadService.TAG, "apkFile......raName:" + file2.exists());
                    }
                    Intent intent = new Intent();
                    intent.addFlags(268435456);
                    intent.setAction("android.intent.action.VIEW");
                    Uri uriForFile = FileProvider.getUriForFile(context, this.f22084b, new File(apkBean.getDownloadPath(), apkBean.getApkName()));
                    intent.addFlags(3);
                    if (uriForFile != null) {
                        intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                        context.startActivity(intent);
                        m18919d(apkBean);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static File m18905a(Context context, long j) {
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
}
