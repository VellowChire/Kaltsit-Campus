package com.bytedance.sdk.openadsdk.core.activity.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ivl.C8460w;
import com.byazt.izy.C8484vf;
import com.byazt.kmn.C8661a;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p334dt.C7555a;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p386gf.C7966vf;
import com.byazt.p440im.RoundImageView;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p452iz.BaseLandingPageActivity;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p465jp.InterfaceC8552vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p767xh.C10726dt;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.xtd.TTViewStub;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoWebPageActivity extends BaseLandingPageActivity {

    /* JADX INFO: renamed from: ab */
    protected InterfaceC8551t f52203ab;

    /* JADX INFO: renamed from: dd */
    private int f52207dd;

    /* JADX INFO: renamed from: em */
    private TextView f52208em;

    /* JADX INFO: renamed from: f */
    private FrameLayout f52209f;

    /* JADX INFO: renamed from: if */
    private RoundImageView f52210if;

    /* JADX INFO: renamed from: jr */
    private TextView f52211jr;

    /* JADX INFO: renamed from: m */
    private long f52213m;

    /* JADX INFO: renamed from: mp */
    private RelativeLayout f52214mp;

    /* JADX INFO: renamed from: po */
    protected NativeVideoTsView f52217po;

    /* JADX INFO: renamed from: tc */
    private C7966vf f52219tc;

    /* JADX INFO: renamed from: yq */
    private RelativeLayout f52222yq;

    /* JADX INFO: renamed from: k */
    private int f52212k = 0;

    /* JADX INFO: renamed from: bp */
    private int f52206bp = 0;

    /* JADX INFO: renamed from: oi */
    private int f52216oi = 0;

    /* JADX INFO: renamed from: sh */
    private int f52218sh = 0;

    /* JADX INFO: renamed from: b */
    private boolean f52205b = false;

    /* JADX INFO: renamed from: o */
    private final InterfaceC8551t.a f52215o = new InterfaceC8551t.a() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.1
        @Override // com.byazt.p465jp.InterfaceC8551t.a
        /* JADX INFO: renamed from: vf */
        public void mo39431vf(boolean z) {
            TTVideoWebPageActivity.this.f52205b = z;
            if (TTVideoWebPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                C11112ab.m54270vf((View) TTVideoWebPageActivity.this.f37303cp, 8);
                C11112ab.m54270vf((View) TTVideoWebPageActivity.this.f52214mp, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoWebPageActivity.this.f52209f.getLayoutParams();
                TTVideoWebPageActivity.this.f52206bp = marginLayoutParams.leftMargin;
                TTVideoWebPageActivity.this.f52212k = marginLayoutParams.topMargin;
                TTVideoWebPageActivity.this.f52216oi = marginLayoutParams.width;
                TTVideoWebPageActivity.this.f52218sh = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoWebPageActivity.this.f52209f.setLayoutParams(marginLayoutParams);
                return;
            }
            C11112ab.m54270vf((View) TTVideoWebPageActivity.this.f37303cp, 0);
            C11112ab.m54270vf((View) TTVideoWebPageActivity.this.f52214mp, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoWebPageActivity.this.f52209f.getLayoutParams();
            marginLayoutParams2.width = TTVideoWebPageActivity.this.f52216oi;
            marginLayoutParams2.height = TTVideoWebPageActivity.this.f52218sh;
            marginLayoutParams2.leftMargin = TTVideoWebPageActivity.this.f52206bp;
            marginLayoutParams2.topMargin = TTVideoWebPageActivity.this.f52212k;
            TTVideoWebPageActivity.this.f52209f.setLayoutParams(marginLayoutParams2);
        }
    };

    /* JADX INFO: renamed from: u */
    private boolean f52220u = false;

    /* JADX INFO: renamed from: au */
    private boolean f52204au = true;

    /* JADX INFO: renamed from: xp */
    private final InterfaceC7652t f52221xp = new InterfaceC7652t() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.2
        @Override // com.byazt.p350em.InterfaceC7652t
        public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                if (TTVideoWebPageActivity.this.f52207dd == 0 && i != 0) {
                    TTVideoWebPageActivity tTVideoWebPageActivity = TTVideoWebPageActivity.this;
                    if (tTVideoWebPageActivity.f37303cp != null && tTVideoWebPageActivity.f37308fo != null) {
                        C8811fo.m40998a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TTVideoWebPageActivity tTVideoWebPageActivity2 = TTVideoWebPageActivity.this;
                                SSWebView sSWebView = tTVideoWebPageActivity2.f37303cp;
                                if (sSWebView != null) {
                                    sSWebView.loadUrl(tTVideoWebPageActivity2.f37308fo);
                                }
                            }
                        });
                    }
                }
                NativeVideoTsView nativeVideoTsView = TTVideoWebPageActivity.this.f52217po;
                if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null && !TTVideoWebPageActivity.this.m55589tn() && TTVideoWebPageActivity.this.f52207dd != i) {
                    ((C10493dt) TTVideoWebPageActivity.this.f52217po.getNativeVideoController()).m51308vf(context, i);
                }
                TTVideoWebPageActivity.this.f52207dd = i;
            }
        }
    };

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: vf */
    public void mo38796vf(Bundle bundle) {
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        this.f52207dd = C8816jq.m41020t(getApplicationContext());
        Intent intent = getIntent();
        if (bundle != null && bundle.getLong("video_play_position") > 0) {
            this.f52213m = bundle.getLong("video_play_position", 0L);
        }
        String stringExtra = intent.getStringExtra("multi_process_data");
        if (stringExtra != null) {
            try {
                this.f52219tc = C7966vf.m35509vf(new JSONObject(stringExtra));
            } catch (Exception unused2) {
            }
            C7966vf c7966vf = this.f52219tc;
            if (c7966vf != null) {
                this.f52213m = c7966vf.f34338mj;
            }
        }
        if (bundle != null) {
            String string = bundle.getString("material_meta");
            if (this.f37357fj == null) {
                try {
                    this.f37357fj = C9416vf.m44827vf(new JSONObject(string));
                } catch (Throwable unused3) {
                }
            }
            long j = bundle.getLong("video_play_position");
            if (j > 0) {
                this.f52213m = j;
            }
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: mj */
    public View mo38792mj() {
        return C8460w.m38733vf(this.f37312i, this.f37357fj);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: w */
    public void mo38801w() {
        super.mo38801w();
        m55599z();
        m55583lg();
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: i */
    public void mo38791i() {
        this.f37306e = (TTProgressBar) findViewById(2114387922);
        this.f37303cp = (SSWebView) findViewById(2114387733);
        this.f37309g = (TTViewStub) findViewById(2114387956);
        m38798vf(new C7555a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.3
            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32271vf() {
                if (TTVideoWebPageActivity.this.m55597ju()) {
                    TTVideoWebPageActivity.this.f52203ab.mo34045w();
                }
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32272vf(int i, String str, boolean z) {
                if (TTVideoWebPageActivity.this.m55596h()) {
                    TTVideoWebPageActivity.this.f52203ab.mo34047y();
                }
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: a */
            public void mo32270a() {
                if (TTVideoWebPageActivity.this.m55596h()) {
                    TTVideoWebPageActivity.this.f52203ab.mo34047y();
                }
            }
        }, true);
        this.f52209f = (FrameLayout) findViewById(2114387708);
        this.f52214mp = (RelativeLayout) findViewById(2114387943);
        this.f52222yq = (RelativeLayout) findViewById(2114387655);
        this.f52208em = (TextView) findViewById(2114387957);
        this.f52211jr = (TextView) findViewById(2114387764);
        this.f37321n = (TextView) findViewById(2114387686);
        this.f52210if = (RoundImageView) findViewById(2114387664);
        m55582jq();
        m38785a();
        C7088k c7088k = this.f37357fj;
        if (c7088k != null && this.f52214mp != null && c7088k.m28127ab()) {
            this.f52214mp.setVisibility(8);
        }
        m38800vf(true);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: vf */
    public void mo38799vf(String str) {
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        C8567dt.m39490vf(this.f37357fj, C7555a.AD_TAG_FEED, str, m55586qa(), m55576cz(), (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) ? null : C11136po.m54562vf(this.f37357fj, this.f52217po.getNativeVideoController().mo33193l(), this.f52217po.getNativeVideoController().mo33183cz()));
    }

    /* JADX INFO: renamed from: lg */
    private void m55583lg() {
        if (C7088k.m28108t(this.f37357fj)) {
            try {
                if (this instanceof TTVideoScrollWebPageActivity) {
                    Activity activity = this.f37312i;
                    this.f52217po = new NativeVideoTsView(activity != null ? activity.getApplicationContext() : C9390c.getContext(), this.f37357fj, true, true);
                } else {
                    Activity activity2 = this.f37312i;
                    this.f52217po = new NativeVideoTsView(activity2 != null ? activity2.getApplicationContext() : C9390c.getContext(), this.f37357fj, true, false);
                }
                if (this.f52217po.getNativeVideoController() != null) {
                    this.f52217po.getNativeVideoController().mo33214vf(false);
                    if (this.f52219tc != null) {
                        this.f52217po.getNativeVideoController().mo33204t(this.f52219tc.f34340vf);
                    }
                }
                this.f52217po.setVideoAdInteractionListener(new C8484vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.4
                    @Override // com.byazt.izy.C8484vf, com.byazt.p465jp.InterfaceC8551t.t
                    public void onProgressUpdate(long j, long j2) {
                        if (TTVideoWebPageActivity.this.m55585ot()) {
                            C9420y.m44864qa().m44942vf(j);
                        }
                    }
                });
                if (!this.f37302c) {
                    this.f52213m = 0L;
                }
                if (this.f52219tc != null && this.f52217po.getNativeVideoController() != null) {
                    this.f52217po.getNativeVideoController().mo33201t(this.f52219tc.f34338mj);
                    this.f52217po.getNativeVideoController().mo33184dt(this.f52219tc.f34337i);
                }
                if (this.f52217po.getNativeVideoController() != null) {
                    this.f52217po.getNativeVideoController().mo33214vf(false);
                    this.f52217po.getNativeVideoController().mo34038vf(this.f52215o);
                    this.f52217po.setIsQuiet(this.f37357fj.m28388sz() == 1);
                }
                if (this.f52217po.mo50405vf(this.f52213m, this.f52204au, m55589tn())) {
                    this.f52209f.setVisibility(0);
                    this.f52209f.removeAllViews();
                    this.f52209f.addView(this.f52217po);
                }
                if (m55589tn()) {
                    this.f52217po.m51135dt(true);
                }
                this.f52203ab = this.f52217po.getNativeVideoController();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (C8816jq.m41020t(this.f37312i.getApplicationContext()) == 0) {
                try {
                    C8820mg.m41054vf(this.f37312i, "\"无网络，请稍后再试\"", 0);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: qa */
    private long m55586qa() {
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.f52217po.getNativeVideoController().mo33190h();
    }

    /* JADX INFO: renamed from: cz */
    private int m55576cz() {
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.f52217po.getNativeVideoController().mo34018lg();
    }

    /* JADX INFO: renamed from: jq */
    private void m55582jq() {
        String strM28340pe;
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || c7088k.mo28209g() != 4) {
            return;
        }
        C11112ab.m54270vf((View) this.f52222yq, 0);
        if (!TextUtils.isEmpty(this.f37357fj.mo28422v_())) {
            strM28340pe = this.f37357fj.mo28422v_();
        } else if (!TextUtils.isEmpty(this.f37357fj.m28345pr())) {
            strM28340pe = this.f37357fj.m28345pr();
        } else if (TextUtils.isEmpty(this.f37357fj.m28340pe())) {
            strM28340pe = "";
        } else {
            strM28340pe = this.f37357fj.m28340pe();
        }
        C7109r c7109rM28385su = this.f37357fj.m28385su();
        if (c7109rM28385su != null && c7109rM28385su.m28759vf() != null) {
            C11112ab.m54270vf((View) this.f52210if, 0);
            C11112ab.m54270vf((View) this.f52208em, 4);
            C8661a.m40082vf(c7109rM28385su).mo35633to(this.f52210if);
        } else if (!TextUtils.isEmpty(strM28340pe)) {
            C11112ab.m54270vf((View) this.f52210if, 4);
            C11112ab.m54270vf((View) this.f52208em, 0);
            this.f52208em.setText(strM28340pe.substring(0, 1));
        }
        if (this.f52211jr != null && !TextUtils.isEmpty(strM28340pe)) {
            this.f52211jr.setText(strM28340pe);
        }
        if (!TextUtils.isEmpty(this.f37357fj.m28526yr())) {
            this.f37321n.setText(this.f37357fj.m28526yr());
        }
        C11112ab.m54270vf((View) this.f52211jr, 0);
        if (m55585ot()) {
            C11112ab.m54270vf((View) this.f37321n, 8);
        } else {
            C11112ab.m54270vf((View) this.f37321n, 0);
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: y */
    public boolean mo38802y() {
        NativeVideoTsView nativeVideoTsView;
        if (super.mo38802y()) {
            return true;
        }
        if (this.f52205b && (nativeVideoTsView = this.f52217po) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((InterfaceC8552vf) this.f52217po.getNativeVideoController()).mo34014i(null, null);
            this.f52205b = false;
            return true;
        }
        mo38799vf("detail_back");
        return false;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        C7088k c7088k = this.f37357fj;
        bundle.putString("material_meta", c7088k != null ? c7088k.m28288ll().toString() : null);
        bundle.putLong("video_play_position", this.f52213m);
        bundle.putBoolean("is_complete", m55589tn());
        long jMo33219z = this.f52213m;
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            jMo33219z = this.f52217po.getNativeVideoController().mo33219z();
        }
        bundle.putLong("video_play_position", jMo33219z);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f52204au = false;
        if (this.f52220u && m55596h() && m55575c()) {
            this.f52220u = false;
            this.f52203ab.mo34047y();
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2;
        super.onPause();
        try {
            if (!this.f52220u && m55575c()) {
                this.f52220u = true;
                this.f52203ab.mo34045w();
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("BaseLandingPageActivity", "onPause throw Exception :" + th.getMessage());
        }
        if (m55589tn() || ((nativeVideoTsView2 = this.f52217po) != null && nativeVideoTsView2.getNativeVideoController() != null && this.f52217po.getNativeVideoController().mo33182c())) {
            C7088k c7088k = this.f37357fj;
            InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(c7088k == null ? null : c7088k.m28184el(), "sp_multi_native_video_data");
            interfaceC10751tM52709vf.put("key_video_is_update_flag", true);
            interfaceC10751tM52709vf.put("key_native_video_complete", true);
            interfaceC10751tM52709vf.put("key_video_isfromvideodetailpage", true);
        }
        if (m55589tn() || (nativeVideoTsView = this.f52217po) == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        m55592vf(this.f52217po.getNativeVideoController());
    }

    /* JADX INFO: renamed from: vf */
    private void m55592vf(InterfaceC8551t interfaceC8551t) {
        C8826qa.m41125dt("mutilproces", "initFeedNaitiveControllerData-isComplete=" + interfaceC8551t.mo33182c() + ",position=" + interfaceC8551t.mo33219z() + ",totalPlayDuration=" + (interfaceC8551t.mo33190h() + interfaceC8551t.mo33193l()) + ",duration=" + interfaceC8551t.mo33190h());
        C7088k c7088k = this.f37357fj;
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(c7088k == null ? null : c7088k.m28184el(), "sp_multi_native_video_data");
        interfaceC10751tM52709vf.put("key_video_is_update_flag", true);
        interfaceC10751tM52709vf.put("key_video_isfromvideodetailpage", true);
        interfaceC10751tM52709vf.put("key_native_video_complete", interfaceC8551t.mo33182c());
        interfaceC10751tM52709vf.put("key_video_current_play_position", interfaceC8551t.mo33219z());
        interfaceC10751tM52709vf.put("key_video_total_play_duration", interfaceC8551t.mo33190h() + interfaceC8551t.mo33193l());
        interfaceC10751tM52709vf.put("key_video_duration", interfaceC8551t.mo33190h());
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m55598l();
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.f52217po.getNativeVideoController().mo34011fo();
        }
        NativeVideoTsView nativeVideoTsView2 = this.f52217po;
        if (nativeVideoTsView2 != null) {
            nativeVideoTsView2.m51133c();
            this.f52217po = null;
        }
        this.f37357fj = null;
    }

    /* JADX INFO: renamed from: z */
    public void m55599z() {
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).registerNetworkMonitor(this.f52221xp);
    }

    /* JADX INFO: renamed from: l */
    public void m55598l() {
        try {
            ((InterfaceC9811ju) C9619dt.getService("device_info_new")).removeNetworkMonitor(this.f52221xp);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ju */
    public boolean m55597ju() {
        InterfaceC8551t interfaceC8551t = this.f52203ab;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f52203ab.mo33183cz().isPlaying()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m55596h() {
        InterfaceC8551t interfaceC8551t = this.f52203ab;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f52203ab.mo33183cz().isPaused()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public boolean m55589tn() {
        NativeVideoTsView nativeVideoTsView = this.f52217po;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return true;
        }
        return this.f52217po.getNativeVideoController().mo33182c();
    }

    /* JADX INFO: renamed from: c */
    private boolean m55575c() {
        C7555a c7555a = this.f37325pw;
        return c7555a == null || !c7555a.isShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ot */
    public boolean m55585ot() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null) {
            return false;
        }
        int iM28384st = c7088k.m28384st();
        return this.f37305dt == 1 && "embeded_ad_landingpage".equals(this.f37329t) && (iM28384st == 1 || iM28384st == 2);
    }
}
