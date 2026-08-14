package com.octopus.p1218ad.internal.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.C17300k;
import com.octopus.p1218ad.internal.utilities.ImageManager;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1220b.InterfaceC17096b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class StopoverDialogActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private String f63266a;

    /* JADX INFO: renamed from: b */
    private String f63267b;

    /* JADX INFO: renamed from: c */
    private String f63268c;

    /* JADX INFO: renamed from: d */
    private boolean f63269d;

    /* JADX INFO: renamed from: e */
    private boolean f63270e;

    /* JADX INFO: renamed from: f */
    private C17095a f63271f;

    /* JADX INFO: renamed from: g */
    private ImageView f63272g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f63273h;

    /* JADX INFO: renamed from: i */
    private RelativeLayout f63274i;

    /* JADX INFO: renamed from: j */
    private TextView f63275j;

    /* JADX INFO: renamed from: k */
    private TextView f63276k;

    /* JADX INFO: renamed from: l */
    private TextView f63277l;

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Map map;
        super.onCreate(bundle);
        try {
            Bundle bundleExtra = getIntent().getBundleExtra("bundleData");
            if (bundleExtra == null || (map = (Map) bundleExtra.getSerializable("mapData")) == null) {
                return;
            }
            this.f63266a = (String) map.get(RemoteMessageConst.Notification.ICON);
            this.f63267b = (String) map.get("title");
            this.f63268c = (String) map.get("description");
            m74675a();
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74675a() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this, C17080R.style.OctopusAlertDialogStyle);
            View viewInflate = LayoutInflater.from(this).inflate(C17080R.layout.oct_dialog_stopover, (ViewGroup) null);
            builder.setView(viewInflate);
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            this.f63272g = (ImageView) viewInflate.findViewById(C17080R.id.iv_gift);
            this.f63273h = (RelativeLayout) viewInflate.findViewById(C17080R.id.rl_tip_start);
            this.f63274i = (RelativeLayout) viewInflate.findViewById(C17080R.id.rl_tip_countdown);
            this.f63275j = (TextView) viewInflate.findViewById(C17080R.id.tv_tip_time);
            this.f63276k = (TextView) viewInflate.findViewById(C17080R.id.tv_tip_end);
            ImageView imageView = (ImageView) viewInflate.findViewById(C17080R.id.iv_app_icon);
            TextView textView = (TextView) viewInflate.findViewById(C17080R.id.tv_ad_title);
            TextView textView2 = (TextView) viewInflate.findViewById(C17080R.id.tv_ad_description);
            this.f63277l = (TextView) viewInflate.findViewById(C17080R.id.tv_button);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(C17080R.id.iv_click);
            ImageManager.with(this).load(this.f63266a).into(imageView);
            textView.setText(this.f63267b);
            textView2.setText(this.f63268c);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setRepeatCount(-1);
            alphaAnimation.setRepeatMode(2);
            imageView2.startAnimation(alphaAnimation);
            TextView textView3 = (TextView) viewInflate.findViewById(C17080R.id.tv_continue);
            textView3.setPaintFlags(textView3.getPaintFlags() | 8);
            this.f63277l.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.StopoverDialogActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (StopoverDialogActivity.this.f63270e) {
                        StopoverDialogActivity.this.finish();
                    } else {
                        C17300k.m75534a().m75536a("adClick");
                        StopoverDialogActivity.this.f63269d = true;
                    }
                }
            });
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.StopoverDialogActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    StopoverDialogActivity.this.finish();
                }
            });
            alertDialogCreate.show();
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74676a(int i) {
        if (i == 1) {
            this.f63272g.setVisibility(8);
            this.f63273h.setVisibility(8);
            this.f63276k.setVisibility(8);
            this.f63274i.setVisibility(0);
            this.f63277l.setText("返回页面");
            return;
        }
        if (i == 2) {
            this.f63272g.setVisibility(8);
            this.f63273h.setVisibility(8);
            this.f63274i.setVisibility(8);
            this.f63276k.setVisibility(0);
            this.f63277l.setText("返回视频");
            return;
        }
        this.f63274i.setVisibility(8);
        this.f63276k.setVisibility(8);
        this.f63272g.setVisibility(0);
        this.f63273h.setVisibility(0);
        this.f63277l.setText("立即前往");
    }

    /* JADX INFO: renamed from: b */
    private void m74681b() {
        C17095a c17095a = this.f63271f;
        if (c17095a == null) {
            C17095a c17095a2 = new C17095a(15800L, 500L);
            this.f63271f = c17095a2;
            c17095a2.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.activity.StopoverDialogActivity.3
                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: b */
                public void mo74103b() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74102a(long j) {
                    int i = (int) (j / 1000);
                    if (StopoverDialogActivity.this.f63275j != null) {
                        StopoverDialogActivity.this.f63275j.setText(String.format("%s秒", Integer.valueOf(i)));
                    }
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74101a() {
                    C17300k.m75534a().m75536a("getReward");
                    StopoverDialogActivity.this.f63270e = true;
                    StopoverDialogActivity.this.m74676a(2);
                }
            });
            this.f63271f.m74093a();
            return;
        }
        c17095a.m74096c();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C17095a c17095a = this.f63271f;
        if (c17095a != null) {
            c17095a.m74095b();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f63269d) {
            m74676a(1);
            m74681b();
            this.f63269d = false;
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C17300k.m75534a().m75536a("StopoverFinish");
        super.onDestroy();
    }
}
