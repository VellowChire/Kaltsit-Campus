package com.alibaba.wireless.security.open.middletier.p036fc.p037ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.middletier.C3511R;
import com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IBXWebview;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ContainerActivity extends Activity {

    /* JADX INFO: renamed from: B */
    private static ActivityManager f4598B;

    /* JADX INFO: renamed from: f */
    long f4605f;

    /* JADX INFO: renamed from: a */
    IBXWebview f4600a = null;

    /* JADX INFO: renamed from: b */
    Handler f4601b = null;

    /* JADX INFO: renamed from: c */
    long f4602c = 0;

    /* JADX INFO: renamed from: d */
    String f4603d = "";

    /* JADX INFO: renamed from: e */
    String f4604e = "?action=close";

    /* JADX INFO: renamed from: g */
    String f4606g = "";

    /* JADX INFO: renamed from: h */
    String f4607h = "";

    /* JADX INFO: renamed from: i */
    String f4608i = null;

    /* JADX INFO: renamed from: j */
    String f4609j = null;

    /* JADX INFO: renamed from: k */
    boolean f4610k = false;

    /* JADX INFO: renamed from: l */
    boolean f4611l = false;

    /* JADX INFO: renamed from: m */
    boolean f4612m = false;

    /* JADX INFO: renamed from: n */
    boolean f4613n = true;

    /* JADX INFO: renamed from: o */
    boolean f4614o = false;

    /* JADX INFO: renamed from: p */
    boolean f4615p = false;

    /* JADX INFO: renamed from: q */
    boolean f4616q = true;

    /* JADX INFO: renamed from: r */
    boolean f4617r = false;

    /* JADX INFO: renamed from: s */
    boolean f4618s = true;

    /* JADX INFO: renamed from: t */
    boolean f4619t = false;

    /* JADX INFO: renamed from: u */
    boolean f4620u = false;

    /* JADX INFO: renamed from: v */
    int f4621v = 0;

    /* JADX INFO: renamed from: w */
    volatile int f4622w = 0;

    /* JADX INFO: renamed from: x */
    volatile int f4623x = 0;

    /* JADX INFO: renamed from: y */
    volatile int f4624y = 0;

    /* JADX INFO: renamed from: z */
    volatile int f4625z = 0;

    /* JADX INFO: renamed from: A */
    private long f4599A = -1;

    public class DownloadCompleteReceiver extends BroadcastReceiver {
        private DownloadCompleteReceiver() {
        }

        /* JADX INFO: renamed from: a */
        private File m2121a(Context context, long j) {
            DownloadManager downloadManager = (DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD);
            File file = null;
            if (j != -1) {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(j);
                query.setFilterByStatus(8);
                Cursor cursorQuery = downloadManager.query(query);
                if (cursorQuery != null) {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                        if (!TextUtils.isEmpty(string)) {
                            file = new File(Uri.parse(string).getPath());
                        }
                    }
                    cursorQuery.close();
                }
            }
            return file;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intent intent2;
            if (intent != null) {
                try {
                    long longExtra = intent.getLongExtra("extra_download_id", -1L);
                    if (longExtra == ContainerActivity.this.f4599A && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        ContainerActivity containerActivity = ContainerActivity.this;
                        if (containerActivity.f4617r) {
                            intent2 = new Intent("android.intent.action.VIEW_DOWNLOADS");
                        } else if (containerActivity.f4619t) {
                            TextUtils.isEmpty(((DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD)).getMimeTypeForDownloadedFile(longExtra));
                            new Intent("android.intent.action.VIEW").addFlags(268435456);
                            containerActivity = ContainerActivity.this;
                            intent2 = new Intent("android.intent.action.VIEW_DOWNLOADS");
                        }
                        containerActivity.startActivity(intent2);
                    }
                } catch (Exception e) {
                    ContainerActivity.this.m2120a(true, 2305, "", 0L, e.getMessage(), "");
                }
            }
            ContainerActivity containerActivity2 = ContainerActivity.this;
            containerActivity2.m2120a(containerActivity2.f4610k, 0, "", 0L, "onReceive", "" + ContainerActivity.this.f4599A);
        }
    }

    public class DownloadSerice implements IBXWebview.IBXDownloadService {
        private DownloadSerice() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview.IBXDownloadService
        public long startDownload(String str, String str2) {
            int size;
            int i;
            ContainerActivity containerActivity;
            AlertDialog.Builder positiveButton;
            int iM2108a = 0;
            try {
                containerActivity = ContainerActivity.this;
                containerActivity.f4608i = str;
                containerActivity.f4609j = str2;
            } catch (Exception e) {
                e = e;
                size = 0;
            }
            if (!containerActivity.f4613n) {
                if (containerActivity.f4614o) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    ContainerActivity.this.startActivity(intent);
                } else if (containerActivity.f4615p) {
                    size = 0;
                }
                i = 0;
                ContainerActivity containerActivity2 = ContainerActivity.this;
                containerActivity2.m2120a(containerActivity2.f4610k, 0, "", 0L, "startDownload", ContainerActivity.this.f4599A + "|" + iM2108a + "|" + i + "|" + ContainerActivity.this.f4613n + "|" + ContainerActivity.this.f4614o + "|" + ContainerActivity.this.f4615p);
                return ContainerActivity.this.f4599A;
            }
            final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(containerActivity);
            size = installedMarketPackageName.size();
            try {
            } catch (Exception e2) {
                e = e2;
                ContainerActivity.this.m2120a(true, 2304, "", 0L, e.getMessage(), "");
            }
            if (installedMarketPackageName.size() > 1) {
                final String[] strArr = new String[installedMarketPackageName.size()];
                Iterator<String> it = installedMarketPackageName.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    strArr[i2] = it.next();
                    i2++;
                }
                positiveButton = new AlertDialog.Builder(ContainerActivity.this).setTitle(C3511R.string.sg_app_store_select).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.DownloadSerice.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        ContainerActivity containerActivity3 = ContainerActivity.this;
                        AppStoreUtils.toMarket(containerActivity3, ContainerActivity.getPackageNameWrapper(containerActivity3), (String) installedMarketPackageName.get(strArr[i3]));
                    }
                });
            } else {
                if (installedMarketPackageName.size() == 1) {
                    ContainerActivity containerActivity3 = ContainerActivity.this;
                    AppStoreUtils.toMarket(containerActivity3, ContainerActivity.getPackageNameWrapper(containerActivity3), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                    i = iM2108a;
                    iM2108a = size;
                    ContainerActivity containerActivity22 = ContainerActivity.this;
                    containerActivity22.m2120a(containerActivity22.f4610k, 0, "", 0L, "startDownload", ContainerActivity.this.f4599A + "|" + iM2108a + "|" + i + "|" + ContainerActivity.this.f4613n + "|" + ContainerActivity.this.f4614o + "|" + ContainerActivity.this.f4615p);
                    return ContainerActivity.this.f4599A;
                }
                containerActivity = ContainerActivity.this;
                if (!containerActivity.f4615p) {
                    positiveButton = new AlertDialog.Builder(ContainerActivity.this).setMessage(C3511R.string.sg_app_store_not_exist).setPositiveButton(C3511R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null);
                }
            }
            positiveButton.create().show();
            i = iM2108a;
            iM2108a = size;
            ContainerActivity containerActivity222 = ContainerActivity.this;
            containerActivity222.m2120a(containerActivity222.f4610k, 0, "", 0L, "startDownload", ContainerActivity.this.f4599A + "|" + iM2108a + "|" + i + "|" + ContainerActivity.this.f4613n + "|" + ContainerActivity.this.f4614o + "|" + ContainerActivity.this.f4615p);
            return ContainerActivity.this.f4599A;
            iM2108a = containerActivity.m2108a(str, str2);
            i = iM2108a;
            iM2108a = size;
            ContainerActivity containerActivity2222 = ContainerActivity.this;
            containerActivity2222.m2120a(containerActivity2222.f4610k, 0, "", 0L, "startDownload", ContainerActivity.this.f4599A + "|" + iM2108a + "|" + i + "|" + ContainerActivity.this.f4613n + "|" + ContainerActivity.this.f4614o + "|" + ContainerActivity.this.f4615p);
            return ContainerActivity.this.f4599A;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m2108a(String str, String str2) {
        if (ContextCompat.checkSelfPermission(getApplication(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m2113b(str, str2);
            return 1;
        }
        if (this.f4618s) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1139);
            return 2;
        }
        new AlertDialog.Builder(this).setMessage(C3511R.string.sg_permission_failed).setPositiveButton(C3511R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null).create().show();
        return 3;
    }

    /* JADX INFO: renamed from: a */
    private String m2110a(String str) throws MalformedURLException {
        String query = new URL(str).getQuery();
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(query)) {
            sb.append(str);
            if (!str.endsWith("?")) {
                sb.append("?");
            }
            sb.append("tmd_nc=1");
            return sb.toString();
        }
        String str2 = null;
        for (String str3 : query.split("&")) {
            if (str3.startsWith("http_referer=")) {
                this.f4603d = str3.substring(13);
                str2 = str3;
            } else if (!str3.equalsIgnoreCase("native=1")) {
                sb.append(str3);
                sb.append("&");
            }
        }
        sb.append("tmd_nc=1");
        if (str2 != null) {
            sb.append("&");
            sb.append(str2);
        }
        return str.replace(query, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2111a() {
        this.f4620u = true;
        if (isFinishing()) {
            return;
        }
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    /* JADX INFO: renamed from: b */
    private long m2113b(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setVisibleInDownloadsUi(true);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService(Constants.Stage.DOWNLOAD);
        if (this.f4616q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.f4599A = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m2114b() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m2116b(Context context) {
        try {
            if (f4598B == null) {
                f4598B = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = f4598B;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentName = runningTasks.get(0).topActivity;
                    if (!packageName.equals(componentName.getPackageName()) || !context.getPackageManager().getActivityInfo(componentName, 0).processName.equals(context.getApplicationInfo().processName)) {
                        return false;
                    }
                    if (!ContainerActivity.class.getName().equals(componentName.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String getMIMEType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static String getPackageNameWrapper(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2118a(int i, String str, String str2, String str3, boolean z, boolean z2, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f4605f;
        if (z2) {
            m2120a(z2, 0, str, jCurrentTimeMillis, str2, str3);
        }
        if (this.f4611l) {
            String str4 = "{mn:100158,ec:" + i + ",msg:" + str + ",tc:" + jCurrentTimeMillis + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + this.f4602c + ",bxuid:" + this.f4607h + C3781i.f5608d;
            Intent intent = new Intent(IUIBridge.INTENT_SEND_LOG);
            intent.setPackage(getApplicationContext().getPackageName());
            intent.putExtra(IUIBridge.KEY_UI_LOG, str4);
            intent.putExtra(IUIBridge.KEY_UI_LOG_WAY, 6);
            intent.putExtra(IUIBridge.KEY_UI_LOG_SEND, z);
            intent.putExtra(IUIBridge.KEY_UI_INFO, i2 + "&" + this.f4607h);
            intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f4611l);
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2119a(long j, String str, int i) {
        Intent intent = new Intent(str);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_SESSION_ID, j);
        intent.putExtra(IUIBridge.KEY_UI_RESULT, i);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f4611l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m2120a(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100158), i, 7, this.f4606g, j, str, str2, str3, "" + this.f4602c, this.f4607h);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f4611l && this.f4623x == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.f4624y == 0) {
                        this.f4624y = 1;
                    }
                } else if (this.f4623x == 0) {
                    this.f4623x = 1;
                    m2118a(0, "", "Dispatchtouchevent", "" + this.f4622w + "" + this.f4624y + "" + this.f4623x, false, true, 21);
                }
            } else if (this.f4622w == 0) {
                this.f4622w = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f4612m) {
            return;
        }
        super.onBackPressed();
        this.f4625z = 4;
        m2111a();
        m2119a(this.f4602c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        m2118a(0, "", "Onbackpressed", "" + this.f4612m, false, this.f4610k, 19);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String strM2110a;
        IBXWebview bXWebview;
        super.onCreate(bundle);
        setRequestedOrientation(1);
        this.f4605f = System.currentTimeMillis();
        this.f4620u = false;
        String str2 = "Oncreate";
        this.f4601b = new Handler(Looper.getMainLooper());
        try {
            Intent intent = getIntent();
            this.f4610k = intent.getBooleanExtra("needUT", false);
            this.f4611l = intent.getBooleanExtra("isSample", false);
            this.f4602c = intent.getLongExtra(ChannelProtocol.SessionId, 0L);
            this.f4606g = intent.getStringExtra("pluginVersion");
            this.f4607h = intent.getStringExtra("bxUUID");
            this.f4612m = intent.getBooleanExtra("hideCloseBtn", false);
            this.f4621v = intent.getIntExtra("apiTimeOut", 0);
            String[] strArrSplit = intent.getStringExtra("downloadConfig").split(SymbolExpUtil.SYMBOL_VERTICALBAR, -1);
            if (strArrSplit.length >= 7) {
                this.f4613n = Integer.valueOf(strArrSplit[0]).intValue() > 0;
                this.f4614o = Integer.valueOf(strArrSplit[1]).intValue() > 0;
                this.f4615p = Integer.valueOf(strArrSplit[2]).intValue() > 0;
                this.f4616q = Integer.valueOf(strArrSplit[3]).intValue() > 0;
                this.f4617r = Integer.valueOf(strArrSplit[4]).intValue() > 0;
                this.f4619t = Integer.valueOf(strArrSplit[5]).intValue() > 0;
                this.f4618s = Integer.valueOf(strArrSplit[6]).intValue() > 0;
            }
            strM2110a = m2110a(intent.getStringExtra("location"));
        } catch (Exception e) {
            e = e;
            str = "";
        }
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setContentView(linearLayout);
            try {
                int i = WVUCWebView.webviewIndentifier;
                bXWebview = new BXWVWebview(this, strM2110a);
            } catch (Exception unused) {
                bXWebview = new BXWebview(this, strM2110a);
            }
            this.f4600a = bXWebview;
            linearLayout.addView((View) this.f4600a, new ViewGroup.LayoutParams(-1, -1));
            BroadcastReceiver downloadCompleteReceiver = new DownloadCompleteReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
            getApplication().registerReceiver(downloadCompleteReceiver, intentFilter);
            this.f4600a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.1
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
                
                    if (r11.equalsIgnoreCase(r10.f4626a.f4603d + r10.f4626a.f4604e) != false) goto L16;
                 */
                @Override // com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IUrlVerifyCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean shouldOverrideUrlLoading(String str3) {
                    String str4;
                    int i2;
                    String str5;
                    int i3;
                    String strSubstring;
                    if (TextUtils.isEmpty(str3) || str3.length() <= 1000) {
                        str4 = str3;
                    } else {
                        try {
                            strSubstring = str3.substring(0, 1000);
                        } catch (Exception unused2) {
                            strSubstring = "";
                        }
                        str4 = strSubstring;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        if (!str3.equalsIgnoreCase(ContainerActivity.this.f4603d)) {
                        }
                        if (str3.equalsIgnoreCase(ContainerActivity.this.f4603d)) {
                            str5 = "Shouldoverrideurlloading|Uisuccess";
                            i3 = 15;
                            i2 = 1;
                        } else {
                            i2 = 4;
                            str5 = "Shouldoverrideurlloading|UICloseAction";
                            i3 = 16;
                        }
                        ContainerActivity containerActivity = ContainerActivity.this;
                        containerActivity.f4625z = 1;
                        containerActivity.m2111a();
                        ContainerActivity containerActivity2 = ContainerActivity.this;
                        containerActivity2.m2119a(containerActivity2.f4602c, IUIBridge.INTENT_ACTIVITY_RESULT, i2);
                        ContainerActivity containerActivity3 = ContainerActivity.this;
                        containerActivity3.m2118a(0, "", str5, str4, false, containerActivity3.f4610k, i3);
                        return true;
                    }
                    ContainerActivity containerActivity4 = ContainerActivity.this;
                    containerActivity4.m2118a(0, "", "Shouldoverrideurlloading|Uifail", str4, false, containerActivity4.f4610k, 17);
                    return false;
                }
            }, new DownloadSerice());
            this.f4600a.bxLoadUrl(strM2110a);
            String str3 = "Oncreate|Loadurl";
            try {
                m2118a(0, "", str3, strM2110a, false, this.f4610k, 11);
                if (this.f4621v > 0) {
                    this.f4601b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ContainerActivity containerActivity = ContainerActivity.this;
                            if (containerActivity.f4620u) {
                                return;
                            }
                            containerActivity.f4625z = 3;
                            containerActivity.m2111a();
                            ContainerActivity containerActivity2 = ContainerActivity.this;
                            containerActivity2.f4612m = false;
                            containerActivity2.m2119a(containerActivity2.f4602c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                            ContainerActivity containerActivity3 = ContainerActivity.this;
                            containerActivity3.m2118a(0, "", "Apitimeout", "onCreate", false, containerActivity3.f4610k, 18);
                        }
                    }, this.f4621v);
                }
            } catch (Exception e2) {
                e = e2;
                str = strM2110a;
                str2 = str3;
                this.f4610k = true;
                m2118a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", str, false, this.f4610k, 12);
                this.f4625z = 2;
                m2111a();
            }
        } catch (Exception e3) {
            e = e3;
            str = strM2110a;
            this.f4610k = true;
            m2118a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", str, false, this.f4610k, 12);
            this.f4625z = 2;
            m2111a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f4620u = true;
        super.onDestroy();
        IBXWebview iBXWebview = this.f4600a;
        if (iBXWebview != null) {
            try {
                iBXWebview.bxDestroy();
                this.f4600a = null;
            } catch (Exception unused) {
            }
        }
        m2118a(0, "", "", "Ondestroy" + this.f4625z, this.f4625z == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m2118a(0, "", MessageID.onPause, MessageID.onPause, false, this.f4610k, 14);
        this.f4601b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ContainerActivity containerActivity = ContainerActivity.this;
                if (!containerActivity.f4620u && ContainerActivity.m2116b((Context) containerActivity)) {
                    ContainerActivity containerActivity2 = ContainerActivity.this;
                    containerActivity2.f4625z = 5;
                    containerActivity2.m2119a(containerActivity2.f4602c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    ContainerActivity.this.m2114b();
                    ContainerActivity containerActivity3 = ContainerActivity.this;
                    containerActivity3.m2118a(0, "", MessageID.onPause, "", false, containerActivity3.f4610k, 20);
                }
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2;
        if (i == 1139) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m2113b(this.f4608i, this.f4609j);
                i2 = 1;
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create().show();
                i2 = 2;
            } else {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).create().show();
                i2 = 3;
            }
            m2120a(this.f4610k, 0, "", 0L, "onRequestPermissionsResult", "" + i2);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m2119a(this.f4602c, IUIBridge.INTENT_ACTIVITY_CREATE, 1);
        m2118a(0, "", "onResume", "onResume", false, this.f4610k, 13);
    }
}
