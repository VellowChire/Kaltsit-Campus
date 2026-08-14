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
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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
public class ExtContainerActivity extends Activity {

    /* JADX INFO: renamed from: C */
    private static ActivityManager f4634C;

    /* JADX INFO: renamed from: f */
    long f4642f;

    /* JADX INFO: renamed from: a */
    IBXWebview f4637a = null;

    /* JADX INFO: renamed from: b */
    Handler f4638b = null;

    /* JADX INFO: renamed from: c */
    long f4639c = 0;

    /* JADX INFO: renamed from: d */
    String f4640d = "";

    /* JADX INFO: renamed from: e */
    String f4641e = "?action=close";

    /* JADX INFO: renamed from: g */
    String f4643g = "";

    /* JADX INFO: renamed from: h */
    String f4644h = "";

    /* JADX INFO: renamed from: i */
    String f4645i = null;

    /* JADX INFO: renamed from: j */
    String f4646j = null;

    /* JADX INFO: renamed from: k */
    boolean f4647k = false;

    /* JADX INFO: renamed from: l */
    boolean f4648l = false;

    /* JADX INFO: renamed from: m */
    boolean f4649m = false;

    /* JADX INFO: renamed from: n */
    boolean f4650n = true;

    /* JADX INFO: renamed from: o */
    boolean f4651o = false;

    /* JADX INFO: renamed from: p */
    boolean f4652p = false;

    /* JADX INFO: renamed from: q */
    boolean f4653q = true;

    /* JADX INFO: renamed from: r */
    boolean f4654r = false;

    /* JADX INFO: renamed from: s */
    boolean f4655s = true;

    /* JADX INFO: renamed from: t */
    boolean f4656t = false;

    /* JADX INFO: renamed from: u */
    boolean f4657u = false;

    /* JADX INFO: renamed from: v */
    float f4658v = 1.0f;

    /* JADX INFO: renamed from: w */
    int f4659w = 0;

    /* JADX INFO: renamed from: x */
    volatile int f4660x = 0;

    /* JADX INFO: renamed from: y */
    volatile int f4661y = 0;

    /* JADX INFO: renamed from: z */
    volatile int f4662z = 0;

    /* JADX INFO: renamed from: A */
    volatile int f4635A = 0;

    /* JADX INFO: renamed from: B */
    private long f4636B = -1;

    public class DownloadCompleteReceiver extends BroadcastReceiver {
        private DownloadCompleteReceiver() {
        }

        /* JADX INFO: renamed from: a */
        private File m2137a(Context context, long j) {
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
                    if (longExtra == ExtContainerActivity.this.f4636B && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        if (extContainerActivity.f4654r) {
                            intent2 = new Intent("android.intent.action.VIEW_DOWNLOADS");
                        } else if (extContainerActivity.f4656t) {
                            TextUtils.isEmpty(((DownloadManager) context.getSystemService(Constants.Stage.DOWNLOAD)).getMimeTypeForDownloadedFile(longExtra));
                            new Intent("android.intent.action.VIEW").addFlags(268435456);
                            extContainerActivity = ExtContainerActivity.this;
                            intent2 = new Intent("android.intent.action.VIEW_DOWNLOADS");
                        }
                        extContainerActivity.startActivity(intent2);
                    }
                } catch (Exception e) {
                    ExtContainerActivity.this.m2135a(true, 2305, "", 0L, e.getMessage(), "");
                }
            }
            ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
            extContainerActivity2.m2135a(extContainerActivity2.f4647k, 0, "", 0L, "onReceive", "" + ExtContainerActivity.this.f4636B);
        }
    }

    public class DownloadSerice implements IBXWebview.IBXDownloadService {
        private DownloadSerice() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview.IBXDownloadService
        public long startDownload(String str, String str2) {
            int size;
            int i;
            ExtContainerActivity extContainerActivity;
            AlertDialog.Builder positiveButton;
            int iM2123a = 0;
            try {
                extContainerActivity = ExtContainerActivity.this;
                extContainerActivity.f4645i = str;
                extContainerActivity.f4646j = str2;
            } catch (Exception e) {
                e = e;
                size = 0;
            }
            if (!extContainerActivity.f4650n) {
                if (extContainerActivity.f4651o) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    ExtContainerActivity.this.startActivity(intent);
                } else if (extContainerActivity.f4652p) {
                    size = 0;
                }
                i = 0;
                ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                extContainerActivity2.m2135a(extContainerActivity2.f4647k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f4636B + "|" + iM2123a + "|" + i + "|" + ExtContainerActivity.this.f4650n + "|" + ExtContainerActivity.this.f4651o + "|" + ExtContainerActivity.this.f4652p);
                return ExtContainerActivity.this.f4636B;
            }
            final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(extContainerActivity);
            size = installedMarketPackageName.size();
            try {
            } catch (Exception e2) {
                e = e2;
                ExtContainerActivity.this.m2135a(true, 2304, "", 0L, e.getMessage(), "");
            }
            if (installedMarketPackageName.size() > 1) {
                final String[] strArr = new String[installedMarketPackageName.size()];
                Iterator<String> it = installedMarketPackageName.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    strArr[i2] = it.next();
                    i2++;
                }
                positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setTitle(C3511R.string.sg_app_store_select).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.DownloadSerice.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                        AppStoreUtils.toMarket(extContainerActivity3, ExtContainerActivity.getPackageNameWrapper(extContainerActivity3), (String) installedMarketPackageName.get(strArr[i3]));
                    }
                });
            } else {
                if (installedMarketPackageName.size() == 1) {
                    ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                    AppStoreUtils.toMarket(extContainerActivity3, ExtContainerActivity.getPackageNameWrapper(extContainerActivity3), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                    i = iM2123a;
                    iM2123a = size;
                    ExtContainerActivity extContainerActivity22 = ExtContainerActivity.this;
                    extContainerActivity22.m2135a(extContainerActivity22.f4647k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f4636B + "|" + iM2123a + "|" + i + "|" + ExtContainerActivity.this.f4650n + "|" + ExtContainerActivity.this.f4651o + "|" + ExtContainerActivity.this.f4652p);
                    return ExtContainerActivity.this.f4636B;
                }
                extContainerActivity = ExtContainerActivity.this;
                if (!extContainerActivity.f4652p) {
                    positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setMessage(C3511R.string.sg_app_store_not_exist).setPositiveButton(C3511R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null);
                }
            }
            positiveButton.create().show();
            i = iM2123a;
            iM2123a = size;
            ExtContainerActivity extContainerActivity222 = ExtContainerActivity.this;
            extContainerActivity222.m2135a(extContainerActivity222.f4647k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f4636B + "|" + iM2123a + "|" + i + "|" + ExtContainerActivity.this.f4650n + "|" + ExtContainerActivity.this.f4651o + "|" + ExtContainerActivity.this.f4652p);
            return ExtContainerActivity.this.f4636B;
            iM2123a = extContainerActivity.m2123a(str, str2);
            i = iM2123a;
            iM2123a = size;
            ExtContainerActivity extContainerActivity2222 = ExtContainerActivity.this;
            extContainerActivity2222.m2135a(extContainerActivity2222.f4647k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f4636B + "|" + iM2123a + "|" + i + "|" + ExtContainerActivity.this.f4650n + "|" + ExtContainerActivity.this.f4651o + "|" + ExtContainerActivity.this.f4652p);
            return ExtContainerActivity.this.f4636B;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m2123a(String str, String str2) {
        if (ContextCompat.checkSelfPermission(getApplication(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m2128b(str, str2);
            return 1;
        }
        if (this.f4655s) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1139);
            return 2;
        }
        new AlertDialog.Builder(this).setMessage(C3511R.string.sg_permission_failed).setPositiveButton(C3511R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null).create().show();
        return 3;
    }

    /* JADX INFO: renamed from: a */
    private String m2125a(String str) throws MalformedURLException {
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
                this.f4640d = str3.substring(13);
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
    public void m2126a() {
        this.f4657u = true;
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
    private long m2128b(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setVisibleInDownloadsUi(true);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService(Constants.Stage.DOWNLOAD);
        if (this.f4653q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.f4636B = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m2129b() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m2131b(Context context) {
        try {
            if (f4634C == null) {
                f4634C = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = f4634C;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentName = runningTasks.get(0).topActivity;
                    if (!packageName.equals(componentName.getPackageName()) || !context.getPackageManager().getActivityInfo(componentName, 0).processName.equals(context.getApplicationInfo().processName)) {
                        return false;
                    }
                    if (!ExtContainerActivity.class.getName().equals(componentName.getClassName())) {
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
    public void m2133a(int i, String str, String str2, String str3, boolean z, boolean z2, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f4642f;
        if (z2) {
            m2135a(z2, 0, str, jCurrentTimeMillis, str2, str3);
        }
        if (this.f4648l) {
            String str4 = "{mn:100155,ec:" + i + ",msg:" + str + ",tc:" + jCurrentTimeMillis + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + this.f4639c + ",bxuid:" + this.f4644h + C3781i.f5608d;
            Intent intent = new Intent(IUIBridge.INTENT_SEND_LOG);
            intent.setPackage(getApplicationContext().getPackageName());
            intent.putExtra(IUIBridge.KEY_UI_LOG, str4);
            intent.putExtra(IUIBridge.KEY_UI_LOG_WAY, 6);
            intent.putExtra(IUIBridge.KEY_UI_LOG_SEND, z);
            intent.putExtra(IUIBridge.KEY_UI_INFO, i2 + "&" + this.f4644h);
            intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f4648l);
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2134a(long j, String str, int i) {
        Intent intent = new Intent(str);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_SESSION_ID, j);
        intent.putExtra(IUIBridge.KEY_UI_RESULT, i);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f4648l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m2135a(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100155), i, 7, this.f4643g, j, str, str2, str3, "" + this.f4639c, this.f4644h);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2136b(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100169), i, 7, this.f4643g, j, str, str2, str3, "" + this.f4639c, this.f4644h);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f4648l && this.f4661y == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.f4662z == 0) {
                        this.f4662z = 1;
                    }
                } else if (this.f4661y == 0) {
                    this.f4661y = 1;
                    m2133a(0, "", "Dispatchtouchevent", "" + this.f4660x + "" + this.f4662z + "" + this.f4661y, false, true, 21);
                }
            } else if (this.f4660x == 0) {
                this.f4660x = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f4649m) {
            return;
        }
        super.onBackPressed();
        this.f4635A = 4;
        m2126a();
        m2134a(this.f4639c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        m2133a(0, "", "Onbackpressed", "" + this.f4649m, false, this.f4647k, 19);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        int i;
        String strM2125a;
        IBXWebview bXWebview;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        setFinishOnTouchOutside(false);
        this.f4642f = System.currentTimeMillis();
        this.f4657u = false;
        this.f4638b = new Handler(Looper.getMainLooper());
        try {
            Intent intent = getIntent();
            this.f4647k = intent.getBooleanExtra("needUT", false);
            this.f4648l = intent.getBooleanExtra("isSample", false);
            this.f4639c = intent.getLongExtra(ChannelProtocol.SessionId, 0L);
            this.f4643g = intent.getStringExtra("pluginVersion");
            this.f4644h = intent.getStringExtra("bxUUID");
            this.f4649m = intent.getBooleanExtra("hideCloseBtn", false);
            this.f4659w = intent.getIntExtra("apiTimeOut", 0);
            this.f4658v = intent.getFloatExtra("windowHeight", 1.0f);
            try {
                Display defaultDisplay = getWindowManager().getDefaultDisplay();
                Window window = getWindow();
                window.getDecorView().setPadding(0, 0, 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = (int) (defaultDisplay.getHeight() * this.f4658v);
                attributes.gravity = 80;
                window.setAttributes(attributes);
                i = -1;
            } catch (Exception e) {
                i = -1;
                m2136b(true, 2306, "", 0L, e.getMessage(), "");
            }
            String[] strArrSplit = intent.getStringExtra("downloadConfig").split(SymbolExpUtil.SYMBOL_VERTICALBAR, i);
            if (strArrSplit.length >= 7) {
                this.f4650n = Integer.valueOf(strArrSplit[0]).intValue() > 0;
                this.f4651o = Integer.valueOf(strArrSplit[1]).intValue() > 0;
                this.f4652p = Integer.valueOf(strArrSplit[2]).intValue() > 0;
                this.f4653q = Integer.valueOf(strArrSplit[3]).intValue() > 0;
                this.f4654r = Integer.valueOf(strArrSplit[4]).intValue() > 0;
                this.f4656t = Integer.valueOf(strArrSplit[5]).intValue() > 0;
                this.f4655s = Integer.valueOf(strArrSplit[6]).intValue() > 0;
            }
            strM2125a = m2125a(intent.getStringExtra("location"));
        } catch (Exception e2) {
            e = e2;
            str = "";
            this.f4647k = true;
            m2133a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), "Oncreate|Exception", str, false, this.f4647k, 12);
            this.f4635A = 2;
            m2126a();
        }
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(i, i));
            setContentView(linearLayout);
            try {
                int i2 = WVUCWebView.webviewIndentifier;
                bXWebview = new BXWVWebview(this, strM2125a);
            } catch (Exception unused) {
                bXWebview = new BXWebview(this, strM2125a);
            }
            this.f4637a = bXWebview;
            linearLayout.addView((View) this.f4637a, new ViewGroup.LayoutParams(i, i));
            BroadcastReceiver downloadCompleteReceiver = new DownloadCompleteReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
            getApplication().registerReceiver(downloadCompleteReceiver, intentFilter);
            this.f4637a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.1
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
                
                    if (r11.equalsIgnoreCase(r10.f4663a.f4640d + r10.f4663a.f4641e) != false) goto L16;
                 */
                @Override // com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IUrlVerifyCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean shouldOverrideUrlLoading(String str2) {
                    String str3;
                    int i3;
                    String str4;
                    int i4;
                    String strSubstring;
                    if (TextUtils.isEmpty(str2) || str2.length() <= 1000) {
                        str3 = str2;
                    } else {
                        try {
                            strSubstring = str2.substring(0, 1000);
                        } catch (Exception unused2) {
                            strSubstring = "";
                        }
                        str3 = strSubstring;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (!str2.equalsIgnoreCase(ExtContainerActivity.this.f4640d)) {
                        }
                        if (str2.equalsIgnoreCase(ExtContainerActivity.this.f4640d)) {
                            str4 = "Shouldoverrideurlloading|Uisuccess";
                            i4 = 15;
                            i3 = 1;
                        } else {
                            i3 = 4;
                            str4 = "Shouldoverrideurlloading|UICloseAction";
                            i4 = 16;
                        }
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        extContainerActivity.f4635A = 1;
                        extContainerActivity.m2126a();
                        ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                        extContainerActivity2.m2134a(extContainerActivity2.f4639c, IUIBridge.INTENT_ACTIVITY_RESULT, i3);
                        ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                        extContainerActivity3.m2133a(0, "", str4, str3, false, extContainerActivity3.f4647k, i4);
                        return true;
                    }
                    ExtContainerActivity extContainerActivity4 = ExtContainerActivity.this;
                    extContainerActivity4.m2133a(0, "", "Shouldoverrideurlloading|Uifail", str3, false, extContainerActivity4.f4647k, 17);
                    return false;
                }
            }, new DownloadSerice());
            this.f4637a.bxLoadUrl(strM2125a);
            m2133a(0, "", "Oncreate|Loadurl", strM2125a, false, this.f4647k, 11);
            if (this.f4659w > 0) {
                this.f4638b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        if (extContainerActivity.f4657u) {
                            return;
                        }
                        extContainerActivity.f4635A = 3;
                        extContainerActivity.m2126a();
                        ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                        extContainerActivity2.f4649m = false;
                        extContainerActivity2.m2134a(extContainerActivity2.f4639c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                        ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                        extContainerActivity3.m2133a(0, "", "Apitimeout", "onCreate", false, extContainerActivity3.f4647k, 18);
                    }
                }, this.f4659w);
            }
        } catch (Exception e3) {
            e = e3;
            str = strM2125a;
            this.f4647k = true;
            m2133a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), "Oncreate|Exception", str, false, this.f4647k, 12);
            this.f4635A = 2;
            m2126a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f4657u = true;
        super.onDestroy();
        IBXWebview iBXWebview = this.f4637a;
        if (iBXWebview != null) {
            try {
                iBXWebview.bxDestroy();
                this.f4637a = null;
            } catch (Exception unused) {
            }
        }
        m2133a(0, "", "", "Ondestroy" + this.f4635A, this.f4635A == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m2133a(0, "", MessageID.onPause, MessageID.onPause, false, this.f4647k, 14);
        this.f4638b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                if (!extContainerActivity.f4657u && ExtContainerActivity.m2131b((Context) extContainerActivity)) {
                    ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                    extContainerActivity2.f4635A = 5;
                    extContainerActivity2.m2134a(extContainerActivity2.f4639c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    ExtContainerActivity.this.m2129b();
                    ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                    extContainerActivity3.m2133a(0, "", MessageID.onPause, "", false, extContainerActivity3.f4647k, 20);
                }
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2;
        if (i == 1139) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m2128b(this.f4645i, this.f4646j);
                i2 = 1;
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create().show();
                i2 = 2;
            } else {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).create().show();
                i2 = 3;
            }
            m2135a(this.f4647k, 0, "", 0L, "onRequestPermissionsResult", "" + i2);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m2134a(this.f4639c, IUIBridge.INTENT_ACTIVITY_CREATE, 1);
        m2133a(0, "", "onResume", "onResume", false, this.f4647k, 13);
    }
}
