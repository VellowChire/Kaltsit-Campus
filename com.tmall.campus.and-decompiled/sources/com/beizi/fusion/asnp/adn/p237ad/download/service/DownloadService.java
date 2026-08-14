package com.beizi.fusion.asnp.adn.p237ad.download.service;

import android.app.DownloadManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.beizi.fusion.AbstractC6192f8;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6607th;
import com.beizi.fusion.AbstractC6818zf;
import com.beizi.fusion.C6295j0;
import com.beizi.fusion.InterfaceC6655v9;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a;
import com.byazt.p439il.AdBaseConstants;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DownloadService extends Service implements InterfaceC6058a {

    /* JADX INFO: renamed from: a */
    private BinderC6054b f23056a;

    /* JADX INFO: renamed from: b */
    private C6056d f23057b;

    /* JADX INFO: renamed from: c */
    private C6055c f23058c;

    /* JADX INFO: renamed from: d */
    private Map f23059d;

    /* JADX INFO: renamed from: e */
    private Map f23060e;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.DownloadService$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6053a implements InterfaceC6058a.b {
        public C6053a() {
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a.b
        /* JADX INFO: renamed from: a */
        public void mo19882a(InterfaceC6058a.a aVar) {
            DownloadService.this.m19878a(aVar, InterfaceC6812z9.a.DOWNLOAD_CONTINUE);
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a.b
        /* JADX INFO: renamed from: b */
        public void mo19883b(InterfaceC6058a.a aVar) {
            DownloadService.this.m19878a(aVar, InterfaceC6812z9.a.DOWNLOAD_FAILED);
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a.b
        /* JADX INFO: renamed from: c */
        public void mo19884c(InterfaceC6058a.a aVar) {
            DownloadService.this.m19878a(aVar, InterfaceC6812z9.a.DOWNLOAD_PAUSE);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.DownloadService$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class BinderC6054b extends Binder {
        public BinderC6054b() {
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC6058a m19885a() {
            return DownloadService.this;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.DownloadService$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6055c extends ContentObserver {
        public C6055c(Handler handler) {
            super(handler);
        }

        /* JADX INFO: renamed from: a */
        private long[] m19886a(Map map) {
            if (map == null || map.isEmpty()) {
                return null;
            }
            Set setKeySet = map.keySet();
            long[] jArr = new long[setKeySet.size()];
            Iterator it = setKeySet.iterator();
            int i = 0;
            while (it.hasNext()) {
                jArr[i] = ((Long) it.next()).longValue();
                i++;
            }
            return jArr;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            InterfaceC6058a.a aVar;
            super.onChange(z);
            DownloadManager downloadManager = (DownloadManager) DownloadService.this.getApplicationContext().getSystemService(Constants.Stage.DOWNLOAD);
            Cursor cursorQuery = null;
            try {
                long[] jArrM19886a = m19886a(DownloadService.this.f23060e);
                if (jArrM19886a != null && jArrM19886a.length > 0) {
                    DownloadManager.Query query = new DownloadManager.Query();
                    query.setFilterById(jArrM19886a);
                    cursorQuery = downloadManager.query(query);
                    while (cursorQuery.moveToNext()) {
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("status"));
                        if (DownloadService.this.f23060e != null && DownloadService.this.f23060e.containsKey(Long.valueOf(j)) && (aVar = (InterfaceC6058a.a) DownloadService.this.f23060e.get(Long.valueOf(j))) != null) {
                            aVar.m19896a(i);
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (IllegalArgumentException unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.DownloadService$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6056d extends BroadcastReceiver {
        private C6056d() {
        }

        /* JADX INFO: renamed from: a */
        private boolean m19890a(Context context, Uri uri) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.addFlags(1);
            intent.setDataAndType(uri, AdBaseConstants.MIME_APK);
            return AbstractC6818zf.m26323c(context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            InterfaceC6058a.a aVarM19889a;
            Uri uriM19888a;
            if (intent != null) {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                if (longExtra <= 0 || (uriM19888a = m19888a(context, longExtra, (aVarM19889a = m19889a(longExtra)))) == null) {
                    return;
                }
                DownloadService.this.m19878a(aVarM19889a, InterfaceC6812z9.a.DOWNLOAD_COMPLETE);
                if (m19890a(context, uriM19888a)) {
                    DownloadService.this.m19878a(aVarM19889a, InterfaceC6812z9.a.INSTALL_START);
                }
            }
        }

        public /* synthetic */ C6056d(DownloadService downloadService, C6053a c6053a) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private InterfaceC6058a.a m19889a(long j) {
            if (DownloadService.this.f23060e == null || !DownloadService.this.f23060e.containsKey(Long.valueOf(j))) {
                return null;
            }
            return (InterfaceC6058a.a) DownloadService.this.f23060e.get(Long.valueOf(j));
        }

        /* JADX INFO: renamed from: a */
        private Uri m19888a(Context context, long j, InterfaceC6058a.a aVar) {
            if (aVar == null) {
                return null;
            }
            File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), AbstractC6531qo.m24038b(aVar.m19899b()));
            String strM19895a = aVar.m19895a();
            if (!file.exists() || !m19891a(file, strM19895a)) {
                return null;
            }
            try {
                return FileProvider.getUriForFile(context, String.format("%s.bz.fileprovider", context.getPackageName()), file);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m19891a(File file, String str) {
            if (file != null) {
                return TextUtils.isEmpty(str) || str.equalsIgnoreCase(AbstractC6192f8.m21178a(file));
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        private Uri m19887a(DownloadManager downloadManager, long j) {
            int columnIndexOrThrow;
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(j);
            query.setFilterByStatus(8);
            try {
                Cursor cursorQuery = downloadManager.query(query);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("local_uri")) >= 0) {
                            String string = cursorQuery.getString(columnIndexOrThrow);
                            if (!TextUtils.isEmpty(string)) {
                                Uri uri = Uri.parse(string);
                                cursorQuery.close();
                                return uri;
                            }
                        }
                    } finally {
                    }
                }
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.DownloadService$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class HandlerC6057e extends Handler {
        public /* synthetic */ HandlerC6057e(Looper looper, C6053a c6053a) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }

        private HandlerC6057e(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19880b() {
        ContentResolver contentResolver;
        if (this.f23057b != null) {
            getApplicationContext().unregisterReceiver(this.f23057b);
        }
        if (this.f23058c == null || (contentResolver = getApplicationContext().getContentResolver()) == null) {
            return;
        }
        contentResolver.unregisterContentObserver(this.f23058c);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f23056a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f23059d = new HashMap();
        this.f23060e = new HashMap();
        this.f23056a = new BinderC6054b();
        m19876a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m19880b();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    /* JADX INFO: renamed from: a */
    private void m19876a() {
        C6053a c6053a = null;
        this.f23057b = new C6056d(this, c6053a);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
        if (Build.VERSION.SDK_INT > 32) {
            getApplicationContext().registerReceiver(this.f23057b, intentFilter, 2);
        } else {
            getApplicationContext().registerReceiver(this.f23057b, intentFilter);
        }
        this.f23058c = new C6055c(new HandlerC6057e(getMainLooper(), c6053a));
        ContentResolver contentResolver = getApplicationContext().getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Uri.parse("content://downloads/my_downloads"), true, this.f23058c);
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a
    /* JADX INFO: renamed from: a */
    public void mo19881a(InterfaceC6058a.a aVar) {
        if (aVar == null || m19879a(aVar.m19899b())) {
            return;
        }
        aVar.m19898a(new C6053a());
        long jM19874a = m19874a(aVar.m19899b(), aVar.m19900c());
        if (jM19874a > 0) {
            m19878a(aVar, InterfaceC6812z9.a.DOWNLOAD_START);
            aVar.m19897a(jM19874a);
            this.f23059d.put(AbstractC6607th.m24641a(aVar.m19899b()), Long.valueOf(jM19874a));
            this.f23060e.put(Long.valueOf(jM19874a), aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m19879a(String str) {
        Long l;
        String strM24641a = AbstractC6607th.m24641a(str);
        return this.f23059d.containsKey(strM24641a) && (l = (Long) this.f23059d.get(strM24641a)) != null && l.longValue() > 0;
    }

    /* JADX INFO: renamed from: a */
    private long m19874a(String str, String str2) {
        DownloadManager downloadManager = (DownloadManager) getApplicationContext().getSystemService(Constants.Stage.DOWNLOAD);
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        if (TextUtils.isEmpty(str2)) {
            str2 = AbstractC6531qo.m24038b(str);
        }
        request.setTitle(str2);
        request.setVisibleInDownloadsUi(true);
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setDestinationInExternalFilesDir(getApplicationContext(), Environment.DIRECTORY_DOWNLOADS, AbstractC6531qo.m24038b(str));
        return downloadManager.enqueue(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19878a(InterfaceC6058a.a aVar, InterfaceC6812z9.a aVar2) {
        if (aVar != null) {
            ((InterfaceC6655v9) C6295j0.m22190a().m25701b(getApplicationContext())).mo21975a(aVar2, aVar.m19901d(), aVar.m19902e());
        }
    }
}
