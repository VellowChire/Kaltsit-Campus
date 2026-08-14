package com.beizi.p235ad.internal.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6177em;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6524qh;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6778y3;
import com.beizi.fusion.C6810z7;
import com.beizi.p235ad.DownloadService;
import com.beizi.p235ad.lance.ApkBean;
import com.beizi.p235ad.p236v2.activity.BeiZiLandingPageActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiDownloadDialogActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private FrameLayout f22096a;

    /* JADX INFO: renamed from: b */
    private TextView f22097b;

    /* JADX INFO: renamed from: c */
    private TextView f22098c;

    /* JADX INFO: renamed from: d */
    private TextView f22099d;

    /* JADX INFO: renamed from: e */
    private ImageView f22100e;

    /* JADX INFO: renamed from: f */
    private ImageView f22101f;

    /* JADX INFO: renamed from: g */
    private ExpandableListView f22102g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f22103h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f22104i;

    /* JADX INFO: renamed from: j */
    private TextView f22105j;

    /* JADX INFO: renamed from: k */
    private TextView f22106k;

    /* JADX INFO: renamed from: l */
    private ApkBean f22107l;

    /* JADX INFO: renamed from: m */
    private int f22108m = -1;

    /* JADX INFO: renamed from: n */
    private int f22109n = 1;

    /* JADX INFO: renamed from: o */
    private List f22110o;

    /* JADX INFO: renamed from: p */
    private String f22111p;

    /* JADX INFO: renamed from: q */
    private boolean f22112q;

    /* JADX INFO: renamed from: r */
    private boolean f22113r;

    /* JADX INFO: renamed from: s */
    private String f22114s;

    /* JADX INFO: renamed from: t */
    private int f22115t;

    /* JADX INFO: renamed from: u */
    private AbstractC6776y1.b.C25948b f22116u;

    /* JADX INFO: renamed from: v */
    private C6524qh f22117v;

    /* JADX INFO: renamed from: w */
    private boolean f22118w;

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5883a implements ExpandableListView.OnGroupClickListener {
        public C5883a() {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
            try {
                if (BeiZiDownloadDialogActivity.this.f22102g.isGroupExpanded(i)) {
                    BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(i);
                } else {
                    BeiZiDownloadDialogActivity.this.f22102g.expandGroup(i);
                    if (i == 0) {
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(1);
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(2);
                    } else if (i == 1) {
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(0);
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(2);
                    } else if (i == 2) {
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(0);
                        BeiZiDownloadDialogActivity.this.f22102g.collapseGroup(1);
                    }
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5884b implements View.OnClickListener {
        public ViewOnClickListenerC5884b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiDownloadDialogActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5885c implements View.OnClickListener {
        public ViewOnClickListenerC5885c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiDownloadDialogActivity.this.m18928a();
            BeiZiDownloadDialogActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5886d implements View.OnClickListener {
        public ViewOnClickListenerC5886d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiDownloadDialogActivity.this.m18934d();
            BeiZiDownloadDialogActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5887e implements View.OnClickListener {
        public ViewOnClickListenerC5887e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiDownloadDialogActivity.this.m18928a();
            BeiZiDownloadDialogActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5888f implements C6549rf.f {
        public C5888f() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                BeiZiDownloadDialogActivity.this.f22101f.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m18935e() {
        try {
            if (this.f22107l == null) {
                return;
            }
            if (this.f22109n == 1) {
                this.f22100e.setVisibility(0);
                this.f22100e.setOnClickListener(new ViewOnClickListenerC5884b());
                this.f22103h.setVisibility(0);
                this.f22103h.setOnClickListener(new ViewOnClickListenerC5885c());
                this.f22104i.setVisibility(8);
            } else {
                this.f22100e.setVisibility(8);
                this.f22103h.setVisibility(8);
                this.f22104i.setVisibility(0);
                this.f22105j.setOnClickListener(new ViewOnClickListenerC5886d());
                this.f22106k.setOnClickListener(new ViewOnClickListenerC5887e());
            }
            if (this.f22101f != null && !TextUtils.isEmpty(this.f22107l.getAppIconURL())) {
                try {
                    C6549rf.m24132a(this).m24138a(this.f22107l.getAppIconURL(), new C5888f());
                } catch (Exception unused) {
                }
            }
            if (this.f22097b != null && !TextUtils.isEmpty(this.f22107l.getApkTittleName())) {
                this.f22097b.setText(this.f22107l.getApkTittleName());
            }
            if (this.f22098c != null && !TextUtils.isEmpty(this.f22107l.getAppVersion())) {
                this.f22098c.setText("版本号 ：" + this.f22107l.getAppVersion());
            }
            if (this.f22099d != null && !TextUtils.isEmpty(this.f22107l.getAppDeveloper())) {
                this.f22099d.setText("开发者 ：" + this.f22107l.getAppDeveloper());
            }
            ArrayList arrayList = new ArrayList();
            C6810z7 c6810z7 = new C6810z7();
            c6810z7.m26300c("应用权限");
            if (!TextUtils.isEmpty(this.f22107l.getAppPermissionsUrl())) {
                c6810z7.m26296a(this.f22107l.getAppPermissionsUrl());
                c6810z7.m26298b("h5");
            } else if (!TextUtils.isEmpty(this.f22107l.getAppPermissionsDesc())) {
                c6810z7.m26296a(this.f22107l.getAppPermissionsDesc());
                c6810z7.m26298b("text");
            }
            arrayList.add(c6810z7);
            C6810z7 c6810z72 = new C6810z7();
            c6810z72.m26300c("隐私协议");
            String appPrivacyUrl = this.f22107l.getAppPrivacyUrl();
            if (!TextUtils.isEmpty(appPrivacyUrl)) {
                if (appPrivacyUrl.startsWith("http")) {
                    c6810z72.m26296a(appPrivacyUrl);
                    c6810z72.m26298b("h5");
                } else {
                    c6810z72.m26296a(appPrivacyUrl);
                    c6810z72.m26298b("text");
                }
            }
            arrayList.add(c6810z72);
            C6810z7 c6810z73 = new C6810z7();
            c6810z73.m26300c("产品功能介绍");
            String appintro = this.f22107l.getAppintro();
            if (!TextUtils.isEmpty(appintro)) {
                if (appintro.startsWith("http")) {
                    c6810z73.m26296a(appintro);
                    c6810z73.m26298b("h5");
                } else {
                    c6810z73.m26296a(appintro);
                    c6810z73.m26298b("text");
                }
            }
            arrayList.add(c6810z73);
            this.f22102g.setAdapter(new C6778y3(this, arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5985R.layout.beizi_download_dialog);
        setFinishOnTouchOutside(false);
        m18929b();
        m18931c();
        m18935e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18928a() {
        try {
            if (this.f22107l == null) {
                return;
            }
            if (this.f22109n != 2) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("apkBean", this.f22107l);
                Intent intent = new Intent(this, (Class<?>) DownloadService.class);
                intent.putExtra("data", bundle);
                startService(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(this.f22107l.getApkUrl()));
            intent2.setFlags(268435456);
            startActivity(intent2);
            List list = this.f22110o;
            if (list != null) {
                AbstractC6177em.m21088a(list);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18929b() {
        try {
            Bundle bundleExtra = getIntent().getBundleExtra("data");
            if (bundleExtra == null) {
                return;
            }
            if (bundleExtra.containsKey("apkBean")) {
                this.f22107l = (ApkBean) bundleExtra.getSerializable("apkBean");
            }
            if (bundleExtra.containsKey("type")) {
                this.f22109n = bundleExtra.getInt("type");
            }
            if (bundleExtra.containsKey("openList")) {
                this.f22110o = bundleExtra.getStringArrayList("openList");
            }
            if (bundleExtra.containsKey("landingPageUrl")) {
                this.f22111p = bundleExtra.getString("landingPageUrl");
            }
            if (bundleExtra.containsKey("isCanJump")) {
                this.f22112q = bundleExtra.getBoolean("isCanJump", false);
            }
            if (bundleExtra.containsKey("isDownload")) {
                this.f22113r = bundleExtra.getBoolean("isDownload", false);
            }
            if (bundleExtra.containsKey("deeplinkUrl")) {
                this.f22114s = bundleExtra.getString("deeplinkUrl");
            }
            if (bundleExtra.containsKey("webDeepLink")) {
                this.f22115t = bundleExtra.getInt("webDeepLink");
            }
            if (bundleExtra.containsKey("followTrackExt")) {
                this.f22116u = (AbstractC6776y1.b.C25948b) bundleExtra.getSerializable("followTrackExt");
            }
            if (bundleExtra.containsKey("lpOptimizeModule")) {
                this.f22117v = (C6524qh) bundleExtra.getSerializable("lpOptimizeModule");
            }
            if (bundleExtra.containsKey("isForbidOpenLandingPage")) {
                this.f22118w = bundleExtra.getBoolean("isForbidOpenLandingPage");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m18931c() {
        try {
            this.f22096a = (FrameLayout) findViewById(C5985R.id.beizi_download_dialog_container_fl);
            this.f22100e = (ImageView) findViewById(C5985R.id.beizi_download_dialog_close_iv);
            this.f22101f = (ImageView) findViewById(C5985R.id.beizi_download_dialog_icon_iv);
            this.f22097b = (TextView) findViewById(C5985R.id.beizi_download_dialog_name_tv);
            this.f22098c = (TextView) findViewById(C5985R.id.beizi_download_dialog_version_tv);
            this.f22099d = (TextView) findViewById(C5985R.id.beizi_download_dialog_developer_tv);
            this.f22102g = (ExpandableListView) findViewById(C5985R.id.beizi_download_dialog_expand_lv);
            this.f22103h = (LinearLayout) findViewById(C5985R.id.beizi_download_dialog_download_container_ll);
            this.f22104i = (LinearLayout) findViewById(C5985R.id.beizi_download_dialog_market_container_ll);
            this.f22105j = (TextView) findViewById(C5985R.id.beizi_download_dialog_market_cancel_tv);
            this.f22106k = (TextView) findViewById(C5985R.id.beizi_download_dialog_market_confirm_tv);
            this.f22102g.setOnGroupClickListener(new C5883a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m18934d() {
        if (this.f22109n == 2 && !this.f22118w && !TextUtils.isEmpty(this.f22111p) && this.f22111p.startsWith("http")) {
            try {
                Intent intent = new Intent(this, (Class<?>) BeiZiLandingPageActivity.class);
                Bundle bundle = new Bundle();
                bundle.putBoolean("isRedirectionCanJump", this.f22112q);
                bundle.putBoolean("isDownload", this.f22113r);
                if (!TextUtils.isEmpty(this.f22114s)) {
                    boolean z = true;
                    if (this.f22115t != 1) {
                        z = false;
                    }
                    bundle.putBoolean("webDeepLink", z);
                    bundle.putString("deeplinkUrl", this.f22114s);
                }
                if (!TextUtils.isEmpty(this.f22111p)) {
                    bundle.putString("landingPageUrl", this.f22111p);
                }
                AbstractC6776y1.b.C25948b c25948b = this.f22116u;
                if (c25948b != null) {
                    bundle.putSerializable("followTrackExt", c25948b);
                }
                C6524qh c6524qh = this.f22117v;
                if (c6524qh != null) {
                    bundle.putSerializable("lpOptimizeModule", c6524qh);
                }
                intent.putExtra("data", bundle);
                intent.setFlags(268435456);
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
