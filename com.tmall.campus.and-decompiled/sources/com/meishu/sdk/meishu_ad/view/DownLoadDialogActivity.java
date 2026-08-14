package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.activity.MeishuDownloadDetailActivity;
import com.meishu.sdk.activity.MeishuWebviewActivity;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.safe.SafeAppCompatActivity;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16097l0;
import com.meishu.sdk.core.utils.DownloadDialogBean;
import com.meishu.sdk.core.utils.DownloadUtils;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class DownLoadDialogActivity extends SafeAppCompatActivity {

    /* JADX INFO: renamed from: y */
    public static InterfaceC16465c f60951y;

    /* JADX INFO: renamed from: a */
    public ImageView f60952a;

    /* JADX INFO: renamed from: b */
    public TextView f60953b;

    /* JADX INFO: renamed from: c */
    public TextView f60954c;

    /* JADX INFO: renamed from: d */
    public TextView f60955d;

    /* JADX INFO: renamed from: e */
    public TextView f60956e;

    /* JADX INFO: renamed from: f */
    public TextView f60957f;

    /* JADX INFO: renamed from: g */
    public TextView f60958g;

    /* JADX INFO: renamed from: h */
    public TextView f60959h;

    /* JADX INFO: renamed from: i */
    public String f60960i;

    /* JADX INFO: renamed from: j */
    public String f60961j;

    /* JADX INFO: renamed from: k */
    public String f60962k;

    /* JADX INFO: renamed from: l */
    public String f60963l;

    /* JADX INFO: renamed from: m */
    public String f60964m;

    /* JADX INFO: renamed from: n */
    public String f60965n;

    /* JADX INFO: renamed from: o */
    public String f60966o;

    /* JADX INFO: renamed from: p */
    public String f60967p;

    /* JADX INFO: renamed from: q */
    public String f60968q;

    /* JADX INFO: renamed from: r */
    public String f60969r;

    /* JADX INFO: renamed from: s */
    public View f60970s;

    /* JADX INFO: renamed from: t */
    public List<MeishuAdInfo.PermissionBean> f60971t;

    /* JADX INFO: renamed from: u */
    public String f60972u;

    /* JADX INFO: renamed from: v */
    public String f60973v;

    /* JADX INFO: renamed from: w */
    public TextView f60974w;

    /* JADX INFO: renamed from: x */
    public TextView f60975x;

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnClick(View view) {
        try {
            if (view.getId() == C15841R.id.ms_dialog_meishu_download_appdetail) {
                if (!TextUtils.isEmpty(this.f60973v)) {
                    try {
                        String str = this.f60973v;
                        Intent intent = new Intent(this, (Class<?>) MeishuWebviewActivity.class);
                        intent.putExtra(MeishuWebviewActivity.EXTRA_AD_DURL_KEY, new String[]{str});
                        startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (!TextUtils.isEmpty(this.f60964m)) {
                    DownloadDialogBean downloadDialogBean = new DownloadDialogBean();
                    downloadDialogBean.setApp_intro(this.f60964m);
                    MeishuDownloadDetailActivity.startActivity(this, downloadDialogBean);
                }
            } else if (view.getId() == C15841R.id.ms_dialog_meishu_download_permission) {
                if (!TextUtils.isEmpty(this.f60972u)) {
                    try {
                        String str2 = this.f60972u;
                        Intent intent2 = new Intent(this, (Class<?>) MeishuWebviewActivity.class);
                        intent2.putExtra(MeishuWebviewActivity.EXTRA_AD_DURL_KEY, new String[]{str2});
                        startActivity(intent2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (this.f60971t != null) {
                    DownloadDialogBean downloadDialogBean2 = new DownloadDialogBean();
                    downloadDialogBean2.setApp_permission(this.f60971t);
                    MeishuDownloadDetailActivity.startActivity(this, downloadDialogBean2);
                }
            } else if (view.getId() == C15841R.id.ms_dialog_meishu_download_privacy) {
                try {
                    String str3 = this.f60969r;
                    Intent intent3 = new Intent(this, (Class<?>) MeishuWebviewActivity.class);
                    intent3.putExtra(MeishuWebviewActivity.EXTRA_AD_DURL_KEY, new String[]{str3});
                    startActivity(intent3);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else if (view.getId() == C15841R.id.ms_dialog_meishu_download_downloadBtn) {
                String[] strArrM71871a = C16078f.m71871a(f60951y.mo72070a().getDn_start(), f60951y);
                String[] strArrM71871a2 = C16078f.m71871a(f60951y.mo72070a().getDn_succ(), f60951y);
                String[] strArrM71871a3 = C16078f.m71871a(f60951y.mo72070a().getDn_inst_start(), f60951y);
                String[] strArrM71871a4 = C16078f.m71871a(f60951y.mo72070a().getDn_inst_succ(), f60951y);
                String appName = f60951y.mo72070a().getAppName();
                if (appName == null) {
                    appName = "";
                }
                String str4 = appName;
                Map<Integer, C16097l0> map = DownloadUtils.f60038h;
                DownloadUtils.C16052c.f60068a.m71799a(getApplicationContext(), f60951y.mo72070a().getdUrl()[0], str4, this.f60960i, strArrM71871a, strArrM71871a2, strArrM71871a3, strArrM71871a4);
                Toast.makeText(this, "开始下载", 0).show();
                finish();
            } else if (view.getId() == C15841R.id.ms_dialog_meishu_download_cancel) {
                finish();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnCreate(Bundle bundle) {
        AdSlot adSlotMo72070a;
        super.safeOnCreate(bundle);
        if (getResources().getConfiguration().orientation == 2) {
            setContentView(C15841R.layout.ms_dialog_meishu_download_landscape);
        } else {
            setContentView(C15841R.layout.ms_dialog_meishu_download);
        }
        this.f60952a = (ImageView) findViewById(C15841R.id.ms_dialog_meishu_download_imageview);
        this.f60953b = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_title);
        this.f60954c = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_version);
        this.f60974w = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_size);
        this.f60955d = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_owner);
        this.f60956e = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_appdetail);
        this.f60970s = findViewById(C15841R.id.ms_dialog_meishu_download_divider);
        this.f60975x = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_permission);
        this.f60957f = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_privacy);
        this.f60958g = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_downloadBtn);
        this.f60959h = (TextView) findViewById(C15841R.id.ms_dialog_meishu_download_cancel);
        this.f60956e.setOnClickListener(this);
        this.f60975x.setOnClickListener(this);
        this.f60957f.setOnClickListener(this);
        this.f60958g.setOnClickListener(this);
        this.f60959h.setOnClickListener(this);
        InterfaceC16465c interfaceC16465c = f60951y;
        if (interfaceC16465c != null && (adSlotMo72070a = interfaceC16465c.mo72070a()) != null) {
            try {
                this.f60961j = adSlotMo72070a.getAppName();
                this.f60960i = adSlotMo72070a.getPackageName();
                this.f60962k = adSlotMo72070a.getIcon();
                this.f60963l = adSlotMo72070a.getDeveloper();
                this.f60964m = adSlotMo72070a.getApp_intro();
                this.f60965n = adSlotMo72070a.getApp_feature();
                this.f60966o = adSlotMo72070a.getPayment_types();
                this.f60967p = adSlotMo72070a.getApp_ver();
                this.f60968q = adSlotMo72070a.getApp_size();
                adSlotMo72070a.getApp_privacy();
                this.f60969r = adSlotMo72070a.getPrivacy_agreement();
                if (adSlotMo72070a instanceof BaseAdSlot) {
                    this.f60971t = ((BaseAdSlot) adSlotMo72070a).getApp_permission();
                    this.f60972u = ((BaseAdSlot) adSlotMo72070a).getApp_permission_url();
                    this.f60973v = ((BaseAdSlot) adSlotMo72070a).getApp_intor_url();
                }
            } catch (Exception e) {
                StringBuilder sbM71655a = C15897a.m71655a("DownLoadDialog: ");
                sbM71655a.append(e.getMessage());
                Log.e("DownLoadDialog", sbM71655a.toString());
                e.printStackTrace();
            }
        }
        try {
            if (!TextUtils.isEmpty(this.f60962k)) {
                C15950i c15950i = new C15950i((Context) null);
                c15950i.f59810d = this.f60952a;
                c15950i.m71668a(this.f60962k, false);
            }
            if (TextUtils.isEmpty(this.f60961j)) {
                this.f60953b.setVisibility(8);
            } else {
                this.f60953b.setText(this.f60961j);
            }
            if (TextUtils.isEmpty(this.f60967p)) {
                this.f60954c.setVisibility(8);
            } else {
                this.f60954c.setText("版本号 ：" + this.f60967p);
            }
            if (TextUtils.isEmpty(this.f60968q)) {
                this.f60974w.setVisibility(8);
            } else {
                this.f60974w.setText("大小 ：" + this.f60968q);
            }
            if (TextUtils.isEmpty(this.f60963l)) {
                this.f60955d.setVisibility(8);
            } else {
                this.f60955d.setText(this.f60963l);
            }
            if (TextUtils.isEmpty(this.f60969r)) {
                this.f60970s.setVisibility(8);
                this.f60957f.setVisibility(8);
            }
            if (TextUtils.isEmpty(this.f60961j) && TextUtils.isEmpty(this.f60965n) && TextUtils.isEmpty(this.f60964m) && TextUtils.isEmpty(this.f60968q) && TextUtils.isEmpty(this.f60963l) && TextUtils.isEmpty(this.f60966o)) {
                this.f60970s.setVisibility(8);
                this.f60956e.setVisibility(8);
            }
        } catch (Exception e2) {
            StringBuilder sbM71655a2 = C15897a.m71655a("initData: ");
            sbM71655a2.append(e2.getMessage());
            Log.e("DownLoadDialog", sbM71655a2.toString());
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnDestroy() {
        super.safeOnDestroy();
        f60951y = null;
    }
}
