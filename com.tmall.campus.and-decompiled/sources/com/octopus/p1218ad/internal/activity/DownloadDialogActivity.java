package com.octopus.p1218ad.internal.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p439il.AdBaseConstants;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.p1260c.C17235c;
import com.octopus.p1218ad.internal.p1260c.C17246n;
import com.octopus.p1218ad.internal.utilities.ImageManager;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.model.ComplianceInfo;
import com.octopus.p1218ad.p1232d.C17171b;
import com.octopus.p1218ad.p1232d.C17181c;
import com.octopus.p1218ad.p1232d.p1256b.C17174c;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.ThreadUtils;
import com.octopus.p1218ad.widget.FlickerProgressBar;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadDialogActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private static final String f63235a = "DownloadDialogActivity";

    /* JADX INFO: renamed from: h */
    private static C17235c.a f63236h;

    /* JADX INFO: renamed from: b */
    private long f63237b;

    /* JADX INFO: renamed from: c */
    private String f63238c;

    /* JADX INFO: renamed from: d */
    private DownloadManager f63239d;

    /* JADX INFO: renamed from: e */
    private C17216a f63240e;

    /* JADX INFO: renamed from: f */
    private C17217b f63241f;

    /* JADX INFO: renamed from: g */
    private FlickerProgressBar f63242g;

    /* JADX INFO: renamed from: i */
    private HashMap<String, C17171b> f63243i;

    /* JADX INFO: renamed from: j */
    private HashMap<String, Boolean> f63244j;

    /* JADX INFO: renamed from: k */
    private HashMap<Long, String> f63245k;

    /* JADX INFO: renamed from: l */
    private C17181c f63246l;

    /* JADX INFO: renamed from: m */
    private ComplianceInfo f63247m;

    /* JADX INFO: renamed from: n */
    private boolean f63248n;

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C17181c c17181cM74498a = C17181c.m74498a(this);
        this.f63246l = c17181cM74498a;
        this.f63247m = c17181cM74498a.m74509b();
        m74659b();
    }

    /* JADX INFO: renamed from: b */
    private void m74659b() {
        try {
            if (this.f63246l != null && this.f63247m != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this, C17080R.style.OctopusAlertDialogStyle);
                View viewInflate = LayoutInflater.from(this).inflate(C17080R.layout.oct_dialog_download, (ViewGroup) null);
                builder.setView(viewInflate);
                final AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.setCanceledOnTouchOutside(false);
                ImageView imageView = (ImageView) viewInflate.findViewById(C17080R.id.iv_app_icon);
                TextView textView = (TextView) viewInflate.findViewById(C17080R.id.tv_app_name);
                TextView textView2 = (TextView) viewInflate.findViewById(C17080R.id.tv_app_version);
                TextView textView3 = (TextView) viewInflate.findViewById(C17080R.id.tv_app_developer);
                TextView textView4 = (TextView) viewInflate.findViewById(C17080R.id.tv_app_permission);
                TextView textView5 = (TextView) viewInflate.findViewById(C17080R.id.tv_app_privacy);
                TextView textView6 = (TextView) viewInflate.findViewById(C17080R.id.tv_app_function);
                this.f63242g = (FlickerProgressBar) viewInflate.findViewById(C17080R.id.btn_download);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(C17080R.id.iv_close);
                ImageManager.with(null).load(this.f63247m.getAppIconURL()).into(imageView);
                textView.setText(this.f63247m.getAppName());
                textView2.setText(String.format("版本号：%s", this.f63247m.getAppVersion()));
                textView3.setText(String.format("开发者：%s", this.f63247m.getDeveloperName()));
                C17171b c17171bM74500a = C17181c.m74498a(this).m74500a();
                if (c17171bM74500a != null && new File(c17171bM74500a.m74430d(), c17171bM74500a.m74428b()).exists()) {
                    this.f63242g.setProgress(100.0f);
                    this.f63242g.setStatus(8);
                }
                textView4.setPaintFlags(textView4.getPaintFlags() | 8);
                textView5.setPaintFlags(textView5.getPaintFlags() | 8);
                textView6.setPaintFlags(textView6.getPaintFlags() | 8);
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (DownloadDialogActivity.this.f63247m != null) {
                            ViewUtil.openLocalBrowser(DownloadDialogActivity.this.f63247m.getPermissionsUrl(), 0);
                        }
                    }
                });
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (DownloadDialogActivity.this.f63247m != null) {
                            ViewUtil.openLocalBrowser(DownloadDialogActivity.this.f63247m.getPrivacyUrl(), 0);
                        }
                    }
                });
                textView6.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (DownloadDialogActivity.this.f63247m != null) {
                            ViewUtil.openLocalBrowser(DownloadDialogActivity.this.f63247m.getFunctionDescUrl(), 0);
                        }
                    }
                });
                this.f63242g.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DownloadDialogActivity.this.m74664c();
                    }
                });
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        alertDialogCreate.cancel();
                        DownloadDialogActivity.this.finish();
                    }
                });
                alertDialogCreate.show();
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m74664c() {
        C17177f.m74453d(f63235a, "startDownload");
        this.f63239d = (DownloadManager) getSystemService(Constants.Stage.DOWNLOAD);
        this.f63240e = new C17216a(new Handler());
        this.f63241f = new C17217b();
        this.f63243i = new HashMap<>();
        this.f63244j = new HashMap<>();
        this.f63245k = new HashMap<>();
        m74667d();
        m74669e();
    }

    @SuppressLint({"WrongConstant", "UnspecifiedRegisterReceiverFlag"})
    /* JADX INFO: renamed from: d */
    private void m74667d() {
        try {
            getContentResolver().registerContentObserver(Uri.parse("content://downloads/my_downloads"), true, this.f63240e);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
            registerReceiver(this.f63241f, intentFilter, 2);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m74669e() {
        final C17171b c17171bM74500a = C17181c.m74498a(this).m74500a();
        if (c17171bM74500a == null) {
            return;
        }
        HashMap<String, C17171b> map = this.f63243i;
        if (map != null) {
            map.put(c17171bM74500a.m74429c(), c17171bM74500a);
        }
        HashMap<String, Boolean> map2 = this.f63244j;
        if (map2 != null && map2.get(c17171bM74500a.m74429c()) == null) {
            C17177f.m74449a(f63235a, "not have package status...");
            this.f63244j.put(c17171bM74500a.m74429c(), Boolean.FALSE);
        }
        if (Octopus.getCustomController() != null && !TextUtils.isEmpty(Octopus.getCustomController().getAuthorities())) {
            this.f63238c = Octopus.getCustomController().getAuthorities();
        } else if (TextUtils.isEmpty(c17171bM74500a.m74433g())) {
            this.f63238c = getPackageName() + ".octopus.provider";
        } else {
            this.f63238c = c17171bM74500a.m74433g();
        }
        c17171bM74500a.m74427a(this.f63238c);
        C17174c.m74444a(c17171bM74500a.m74430d());
        ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.6
            @Override // java.lang.Runnable
            public void run() {
                DownloadDialogActivity.this.m74653a(c17171bM74500a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m74657a(final String str) {
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.7
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(DownloadDialogActivity.this.getApplicationContext(), str, 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74653a(C17171b c17171b) {
        HashMap<String, Boolean> map = this.f63244j;
        if (map != null && map.get(c17171b.m74429c()) != null && Boolean.TRUE.equals(this.f63244j.get(c17171b.m74429c()))) {
            C17177f.m74449a(f63235a, "downloading..." + c17171b.m74429c() + "...please not repeat click");
            m74657a("正在下载…请勿重复点击");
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
                    C17177f.m74449a(f63235a, "uri......" + uriForFile);
                    intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                    startActivity(intent);
                    m74660b(c17171b);
                    return;
                }
                return;
            } catch (Exception e) {
                C17177f.m74453d(f63235a, "apkFile.exists():" + e);
                return;
            }
        }
        try {
            if (this.f63248n) {
                m74674a(Long.valueOf(this.f63237b));
                this.f63242g.m75734b();
                this.f63248n = false;
                m74657a("已取消下载");
                return;
            }
            this.f63248n = true;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(c17171b.m74426a()));
            request.setTitle(c17171b.m74431e());
            request.setDescription(c17171b.m74432f());
            request.setNotificationVisibility(1);
            request.setDestinationUri(Uri.fromFile(file));
            request.setMimeType(AdBaseConstants.MIME_APK);
            this.f63237b = this.f63239d.enqueue(request);
            String str = f63235a;
            C17177f.m74451b(str, "mReqId:" + this.f63237b);
            HashMap<Long, String> map2 = this.f63245k;
            if (map2 != null) {
                map2.put(Long.valueOf(this.f63237b), c17171b.m74429c());
            }
            HashMap<String, Boolean> map3 = this.f63244j;
            if (map3 != null) {
                map3.put(c17171b.m74429c(), Boolean.TRUE);
            }
            m74657a("已开始下载…");
            C17177f.m74449a(str, "BEGIN_DOWNLOAD!");
            if (c17171b.m74434h() != null) {
                C17246n.m75135a(c17171b.m74434h().m73591a());
            }
        } catch (Exception e2) {
            C17177f.m74449a(f63235a, "DownloadManager download fail:" + e2);
            try {
                if (TextUtils.isEmpty(c17171b.m74426a()) || !c17171b.m74426a().contains("http")) {
                    return;
                }
                HashMap<String, Boolean> map4 = this.f63244j;
                if (map4 != null) {
                    map4.put(c17171b.m74429c(), Boolean.TRUE);
                }
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.VIEW");
                intent2.setData(Uri.parse(c17171b.m74426a()));
                intent2.setFlags(268435456);
                startActivity(intent2);
            } catch (Exception e3) {
                C17177f.m74453d(f63235a, "skip browser fail:" + e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74660b(C17171b c17171b) {
        C17177f.m74449a(f63235a, "BEGIN_INSTALL!");
        if (c17171b.m74434h() != null) {
            C17246n.m75135a(c17171b.m74434h().m73595c());
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.activity.DownloadDialogActivity$a */
    public class C17216a extends ContentObserver {
        public C17216a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            int[] iArr = {0, 0, 0};
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = DownloadDialogActivity.this.f63239d.query(new DownloadManager.Query().setFilterById(DownloadDialogActivity.this.f63237b));
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("bytes_so_far"));
                        iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(C4594s.a.f12189f));
                        iArr[2] = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        C17177f.m74449a(DownloadDialogActivity.f63235a, "progress：" + iArr[0] + "/" + iArr[1]);
                        if (iArr[1] > 0) {
                            DecimalFormat decimalFormat = new DecimalFormat("#.#");
                            decimalFormat.setRoundingMode(RoundingMode.DOWN);
                            DownloadDialogActivity.this.f63242g.setProgress(Float.parseFloat(decimalFormat.format((iArr[0] * 100.0f) / iArr[1])));
                        }
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        C17177f.m74449a(DownloadDialogActivity.f63235a, "onChange status：" + i);
                        DownloadDialogActivity.this.f63242g.setStatus(i);
                        if (1 == i) {
                            DownloadDialogActivity.this.m74665c(C17181c.m74498a(DownloadDialogActivity.this).m74500a());
                        }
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

    /* JADX INFO: renamed from: com.octopus.ad.internal.activity.DownloadDialogActivity$b */
    public class C17217b extends BroadcastReceiver {
        private C17217b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                C17177f.m74453d(DownloadDialogActivity.f63235a, "action：" + action);
                if ("android.intent.action.DOWNLOAD_COMPLETE".equals(action)) {
                    long longExtra = intent.getLongExtra("extra_download_id", -1L);
                    DownloadManager downloadManager = (DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD);
                    DownloadManager.Query query = new DownloadManager.Query();
                    query.setFilterById(longExtra);
                    Cursor cursorQuery = downloadManager.query(query);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("status")) == 8) {
                            DownloadDialogActivity.this.m74651a(context, longExtra);
                        }
                    } else {
                        DownloadDialogActivity downloadDialogActivity = DownloadDialogActivity.this;
                        downloadDialogActivity.m74674a(Long.valueOf(downloadDialogActivity.f63237b));
                    }
                } else if ("android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED".equals(intent.getAction())) {
                    C17177f.m74449a(DownloadDialogActivity.f63235a, "NOTIFICATION_CLICKED");
                }
            } catch (Throwable th) {
                C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74651a(Context context, long j) {
        C17177f.m74449a(f63235a, "onReceived...download finish...begin install！");
        HashMap<Long, String> map = this.f63245k;
        if (map == null || this.f63243i == null) {
            return;
        }
        String str = map.get(Long.valueOf(j));
        HashMap<String, Boolean> map2 = this.f63244j;
        if (map2 != null) {
            map2.put(str, Boolean.FALSE);
        }
        C17171b c17171b = this.f63243i.get(str);
        if (c17171b != null) {
            if (c17171b.m74434h() != null) {
                C17246n.m75135a(c17171b.m74434h().m73593b());
            }
            m74652a(context, Long.valueOf(j), c17171b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74674a(Long l) {
        try {
            HashMap<Long, String> map = this.f63245k;
            if (map != null) {
                String str = map.get(l);
                if (!TextUtils.isEmpty(str)) {
                    HashMap<String, Boolean> map2 = this.f63244j;
                    if (map2 != null) {
                        map2.put(str, Boolean.FALSE);
                    }
                    HashMap<String, C17171b> map3 = this.f63243i;
                    if (map3 != null) {
                        map3.remove(str);
                    }
                }
            }
            DownloadManager downloadManager = this.f63239d;
            if (downloadManager == null || l == null) {
                return;
            }
            downloadManager.remove(l.longValue());
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m74671f();
    }

    /* JADX INFO: renamed from: f */
    private void m74671f() {
        try {
            HashMap<Long, String> map = this.f63245k;
            if (map == null || this.f63243i == null) {
                return;
            }
            String str = map.get(Long.valueOf(this.f63237b));
            if (C17180i.m74478d(this, str)) {
                C17171b c17171b = this.f63243i.get(str);
                if (c17171b != null) {
                    File file = new File(c17171b.m74430d(), c17171b.m74428b());
                    if (file.exists() && file.delete()) {
                        C17177f.m74449a(f63235a, "apkFile delete success");
                    }
                    C17181c.m74498a(this).m74510b(true);
                    if (c17171b.m74434h() != null) {
                        C17246n.m75135a(c17171b.m74434h().m73597d());
                    }
                    this.f63243i.remove(str);
                }
                HashMap<String, C17171b> map2 = this.f63243i;
                if (map2 == null || !map2.isEmpty()) {
                    return;
                }
                finish();
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74652a(Context context, Long l, C17171b c17171b) {
        try {
            C17181c.m74498a(context).m74510b(false);
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setAction("android.intent.action.VIEW");
            Uri uriForFile = FileProvider.getUriForFile(context, this.f63238c, new File(c17171b.m74430d(), c17171b.m74428b()));
            intent.addFlags(3);
            if (uriForFile != null) {
                C17177f.m74449a(f63235a, "uri......" + uriForFile);
                intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                context.startActivity(intent);
                m74660b(c17171b);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: b */
    private static File m74658b(Context context, long j) {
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
    /* JADX INFO: renamed from: c */
    public void m74665c(final C17171b c17171b) {
        if (c17171b == null) {
            return;
        }
        C17177f.m74449a(f63235a, "--appUpdate downloadApk start--");
        C17235c.a aVarM75056a = C17235c.m75056a();
        f63236h = aVarM75056a;
        aVarM75056a.mo75058a(new C17235c.b() { // from class: com.octopus.ad.internal.activity.DownloadDialogActivity.8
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
                C17177f.m74449a(DownloadDialogActivity.f63235a, "--appUpdate downloadApk onSuccess--");
                if (DownloadDialogActivity.this.f63244j != null) {
                    DownloadDialogActivity.this.f63244j.put(c17171b.m74429c(), Boolean.FALSE);
                }
                DownloadDialogActivity.this.m74652a(DownloadDialogActivity.this.getApplicationContext(), (Long) (-1L), c17171b);
            }

            @Override // com.octopus.p1218ad.internal.p1260c.C17235c.b
            /* JADX INFO: renamed from: a */
            public void mo73440a(int i) {
                C17177f.m74449a(DownloadDialogActivity.f63235a, "--appUpdate downloadApk onFail--");
                try {
                    String strM74426a = c17171b.m74426a();
                    if (TextUtils.isEmpty(strM74426a) || !strM74426a.contains("http")) {
                        return;
                    }
                    if (DownloadDialogActivity.this.f63244j != null) {
                        DownloadDialogActivity.this.f63244j.put(c17171b.m74429c(), Boolean.TRUE);
                    }
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strM74426a));
                    intent.setFlags(268435456);
                    DownloadDialogActivity.this.startActivity(intent);
                } catch (Exception e) {
                    C17177f.m74449a(DownloadDialogActivity.f63235a, "skip browser fail:" + e);
                }
            }
        });
        f63236h.mo75059a(new C17235c.d(c17171b.m74426a(), c17171b.m74430d(), c17171b.m74428b()));
    }

    /* JADX INFO: renamed from: g */
    private void m74672g() {
        if (this.f63240e != null) {
            getContentResolver().unregisterContentObserver(this.f63240e);
            this.f63240e = null;
            C17177f.m74449a(f63235a, "unregisterContentObserver()");
        }
        C17217b c17217b = this.f63241f;
        if (c17217b != null) {
            unregisterReceiver(c17217b);
            this.f63241f = null;
            C17177f.m74449a(f63235a, "unregisterReceiver()");
        }
    }

    /* JADX INFO: renamed from: h */
    private void m74673h() {
        C17235c.a aVar = f63236h;
        if (aVar != null) {
            aVar.mo75057a();
        }
        if (this.f63244j != null) {
            this.f63244j = null;
        }
        if (this.f63243i != null) {
            this.f63243i = null;
        }
        if (this.f63245k != null) {
            this.f63245k = null;
        }
        C17181c.m74498a(this).m74514f();
        C17177f.m74449a(f63235a, "releaseResources()");
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C17177f.m74449a(f63235a, "DownloadService onDestroy()");
        C17181c c17181c = this.f63246l;
        if (c17181c != null) {
            c17181c.m74512d();
        }
        try {
            m74672g();
            m74673h();
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }
}
