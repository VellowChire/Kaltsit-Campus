package com.bytedance.sdk.openadsdk.core.activity.base;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.ckr.C7389w;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p326dk.C7521vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p411hi.C8129a;
import com.byazt.p452iz.BaseLandingPageActivity;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9420y;
import com.byazt.p587pl.C9488fo;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p759wz.AbstractC10629dt;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sql.C9989a;
import com.byazt.sql.C9990dt;
import com.byazt.wac.C10402vf;
import com.byazt.wwl.C10582vf;
import com.byazt.xtd.TTViewStub;
import com.byazt.ymt.InterfaceC10937vf;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTNativePageActivity extends BaseLandingPageActivity implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: po */
    private static WeakReference<AbstractC10629dt> f52121po;

    /* JADX INFO: renamed from: ab */
    private TTViewStub f52122ab;

    /* JADX INFO: renamed from: b */
    private boolean f52124b;

    /* JADX INFO: renamed from: bp */
    private FrameLayout f52125bp;

    /* JADX INFO: renamed from: dd */
    private long f52126dd;

    /* JADX INFO: renamed from: em */
    private boolean f52127em;

    /* JADX INFO: renamed from: f */
    private TTViewStub f52128f;

    /* JADX INFO: renamed from: if */
    private FrameLayout f52129if;

    /* JADX INFO: renamed from: jr */
    private boolean f52130jr;

    /* JADX INFO: renamed from: k */
    private C8571mj f52131k;

    /* JADX INFO: renamed from: m */
    private ImageView f52132m;

    /* JADX INFO: renamed from: mp */
    private TTViewStub f52133mp;

    /* JADX INFO: renamed from: o */
    private int f52134o;

    /* JADX INFO: renamed from: oi */
    private C9990dt f52135oi;

    /* JADX INFO: renamed from: sh */
    private C9989a f52136sh;

    /* JADX INFO: renamed from: u */
    private int f52137u;

    /* JADX INFO: renamed from: yq */
    private C10402vf f52139yq;

    /* JADX INFO: renamed from: au */
    private boolean f52123au = true;

    /* JADX INFO: renamed from: xp */
    private final HandlerC8813gn f52138xp = new HandlerC8813gn(Looper.getMainLooper(), this);

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: vf */
    public void mo38796vf(Bundle bundle) {
        setRequestedOrientation(1);
        getWindow().addFlags(1024);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: mj */
    public View mo38792mj() {
        return C8460w.m38720po(this.f37312i);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: i */
    public void mo38791i() {
        TTViewStub tTViewStub;
        this.f52129if = (FrameLayout) findViewById(2114387634);
        this.f52125bp = (FrameLayout) findViewById(2114387720);
        this.f37309g = (TTViewStub) findViewById(2114387956);
        this.f52122ab = (TTViewStub) findViewById(2114387770);
        this.f52133mp = (TTViewStub) findViewById(2114387792);
        this.f52128f = (TTViewStub) findViewById(2114387933);
        m55515h();
        C7088k c7088k = this.f37357fj;
        if (c7088k != null && c7088k.m28319nn() != null) {
            this.f37357fj.m28319nn().m44045vf("landing_page");
        }
        if (this.f52130jr || this.f52124b) {
            TTViewStub tTViewStub2 = this.f52128f;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.f52132m = (ImageView) findViewById(2114387843);
        } else {
            int iM44971yz = C9420y.m44864qa().m44971yz();
            if (iM44971yz == 0) {
                TTViewStub tTViewStub3 = this.f52122ab;
                if (tTViewStub3 != null) {
                    tTViewStub3.setVisibility(0);
                }
            } else if (iM44971yz == 1 && (tTViewStub = this.f52133mp) != null) {
                tTViewStub.setVisibility(0);
            }
        }
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.f37311h = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.f37316lg = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        this.f37326qa = (TextView) findViewById(2114387952);
        this.f37304cz = (TextView) findViewById(2114387627);
        TextView textView = this.f37326qa;
        if (textView != null && !this.f52130jr && !this.f52124b) {
            textView.setText(TextUtils.isEmpty(this.f37314ju) ? "广告" : this.f37314ju);
        }
        TextView textView2 = this.f37304cz;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.m38797vf(new C7555a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.3.1
                        @Override // com.byazt.p334dt.C7555a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32271vf() {
                            TTNativePageActivity.this.m55527z();
                        }

                        @Override // com.byazt.p334dt.C7555a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32272vf(int i, String str, boolean z) {
                            TTNativePageActivity.this.m55526l();
                        }

                        @Override // com.byazt.p334dt.C7555a.vf
                        /* JADX INFO: renamed from: a */
                        public void mo32270a() {
                            TTNativePageActivity.this.m55526l();
                        }
                    });
                }
            });
        }
        m55518lg();
        mo38795vf(4);
        if (this.f52130jr || this.f52124b) {
            m55513c();
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: w */
    public void mo38801w() {
        C8567dt.m39481vf(this.f37357fj, getClass().getName());
        m55517ju();
    }

    /* JADX INFO: renamed from: ju */
    private void m55517ju() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || c7088k.m28165dg() == null || this.f37357fj.m28165dg().m32185dt() != 3) {
            return;
        }
        C8129a.m36552vf().m36560vf(this.f37357fj);
    }

    /* JADX INFO: renamed from: h */
    private void m55515h() {
        this.f52124b = C7116u.m28894tn(this.f37357fj);
        boolean zM28880jq = C7116u.m28880jq(this.f37357fj);
        this.f52130jr = zM28880jq;
        if (this.f52124b) {
            if (!C7389w.f31115dt) {
                this.f52130jr = false;
            } else if (zM28880jq) {
                this.f52124b = false;
            }
        }
    }

    /* JADX INFO: renamed from: lg */
    private void m55518lg() {
        this.f52126dd = System.currentTimeMillis();
        C8571mj c8571mj = new C8571mj(this.f37357fj);
        this.f52131k = c8571mj;
        c8571mj.m39595vf(true);
        this.f52131k.m39596vf();
        if (C9488fo.m45378y(this.f37357fj)) {
            C10402vf c10402vf = new C10402vf(this, this.f52125bp, this.f52131k, this.f37357fj, this.f37329t, this.f37305dt, m55519qa());
            this.f52139yq = c10402vf;
            c10402vf.m50849vf(new InterfaceC10937vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.4
                @Override // com.byazt.ymt.InterfaceC10937vf
                /* JADX INFO: renamed from: vf */
                public void mo40238vf(View view) {
                }

                @Override // com.byazt.ymt.InterfaceC10937vf
                /* JADX INFO: renamed from: vf */
                public void mo40237vf(int i) {
                    TTNativePageActivity.this.m55512a(i);
                }
            });
            this.f52139yq.m50848vf();
            return;
        }
        m55514cz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m55512a(int i) {
        Intent intent;
        WeakReference<AbstractC10629dt> weakReference;
        Intent intent2 = getIntent();
        if (intent2 == null) {
            return;
        }
        if (intent2.getBooleanExtra("is_replace_dialog", false) && (weakReference = f52121po) != null && weakReference.get() != null) {
            f52121po.get().mo41822vf(false);
            f52121po.get().mo41821vf(C11136po.m54482cp(this.f37357fj), false);
            f52121po = null;
        } else {
            if (C7088k.m28108t(this.f37357fj) && C11136po.m54523mj(this.f37357fj)) {
                intent = new Intent(this, (Class<?>) TTVideoWebPageActivity.class);
            } else {
                intent = new Intent(this, (Class<?>) TTWebPageActivity.class);
            }
            intent.putExtras(intent2);
            try {
                C8805a.m40974vf(this.f37312i, intent, null);
            } catch (Throwable th) {
                C8826qa.m41123a("TTNativePageActivity", th);
            }
        }
        finish();
    }

    /* JADX INFO: renamed from: qa */
    private C7966vf m55519qa() {
        String stringExtra = getIntent().getStringExtra("multi_process_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        try {
            return C7966vf.m35509vf(new JSONObject(stringExtra));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: cz */
    private void m55514cz() {
        C7521vf c7521vfM28165dg = this.f37357fj.m28165dg();
        if (c7521vfM28165dg == null) {
            return;
        }
        int iM32185dt = c7521vfM28165dg.m32185dt();
        if (iM32185dt == 2) {
            C9990dt c9990dt = new C9990dt(this.f37312i, this.f52125bp, this.f52131k, this.f37357fj, this.f37329t, this.f37305dt);
            this.f52135oi = c9990dt;
            c9990dt.mo48216l();
            return;
        }
        if (iM32185dt == 3) {
            C9989a c9989a = new C9989a(this.f37312i, this.f52125bp, this.f52131k, this.f37357fj, this.f37329t, this.f37305dt);
            this.f52136sh = c9989a;
            c9989a.m48307a(false);
            this.f52136sh.mo48216l();
            if (TextUtils.equals(c7521vfM28165dg.m32188vf(), "3")) {
                return;
            }
            final ImageView imageView = new ImageView(this.f37312i);
            float fM54256t = C11112ab.m54256t(this.f37312i, 18.0f);
            float fM54256t2 = C11112ab.m54256t(this.f37312i, 18.0f);
            int i = (int) fM54256t;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
            layoutParams.gravity = 53;
            int i2 = (int) fM54256t2;
            layoutParams.setMargins(i2, i2, i2, i2);
            this.f52129if.addView(imageView, layoutParams);
            C8819lg.m41042vf((Context) this.f37312i, "tt_unmute", imageView, 320);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.f52127em = !r4.f52127em;
                    TTNativePageActivity tTNativePageActivity = TTNativePageActivity.this;
                    C8819lg.m41042vf((Context) tTNativePageActivity.f37312i, tTNativePageActivity.f52127em ? "tt_mute" : "tt_unmute", imageView, 320);
                    TTNativePageActivity.this.f52136sh.m48220t(TTNativePageActivity.this.f52127em);
                }
            });
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: renamed from: jq */
    private boolean m55516jq() {
        return this.f52130jr || this.f52124b;
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C8571mj c8571mj = this.f52131k;
        if (c8571mj != null) {
            c8571mj.m39594t();
        }
        m55526l();
        C10402vf c10402vf = this.f52139yq;
        if (c10402vf != null) {
            c10402vf.m50847t();
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        C8571mj c8571mj = this.f52131k;
        if (c8571mj != null) {
            c8571mj.m39597vf(0);
        }
        if (this.f52123au) {
            this.f52123au = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.f52126dd);
                jSONObject.put("end", System.currentTimeMillis());
                C10582vf.m51640vf(jSONObject, this.f37357fj);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            C8567dt.m39492vf(this.f37357fj, "landingpage", "agg_stay_page", new InterfaceC10342vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.6
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C10402vf c10402vf = this.f52139yq;
        if (c10402vf != null) {
            c10402vf.m50846a();
        }
        m55527z();
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX INFO: renamed from: tn */
    private boolean m55521tn() {
        return C7088k.m28103dt(this.f37357fj);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: vf */
    public void mo38795vf(int i) {
        if (m55521tn()) {
            C11112ab.m54270vf((View) this.f37316lg, 4);
        } else {
            if (this.f37316lg == null || !m55521tn()) {
                return;
            }
            C11112ab.m54270vf((View) this.f37316lg, i);
        }
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        C10402vf c10402vf = this.f52139yq;
        if (c10402vf != null) {
            c10402vf.mo50814dt();
        }
        C9989a c9989a = this.f52136sh;
        if (c9989a != null) {
            c9989a.mo48217lg();
        }
        C8571mj c8571mj = this.f52131k;
        if (c8571mj != null) {
            c8571mj.m39593dt();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m55513c() {
        this.f52134o = 0;
        if (this.f52130jr) {
            this.f52134o = C7389w.f31118vf;
        } else if (this.f52124b && !C7389w.f31115dt) {
            this.f52134o = C7116u.m28878h(this.f37357fj);
        }
        m55520t(this.f52134o);
        if (this.f52134o > 0 && !this.f52138xp.hasMessages(10)) {
            if (this.f52130jr) {
                this.f52138xp.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.f52124b) {
                this.f52138xp.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55520t(int i) {
        if (i > 0) {
            if (this.f52130jr) {
                C11112ab.m54282vf(this.f37326qa, i + "s后可领取奖励");
                return;
            }
            if (this.f52124b) {
                SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
                spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
                C11112ab.m54282vf(this.f37326qa, spannableString);
                return;
            }
            return;
        }
        if (this.f52130jr) {
            C11112ab.m54282vf(this.f37326qa, "领取成功");
        } else if (this.f52124b) {
            C11112ab.m54270vf((View) this.f52132m, 8);
            C11112ab.m54282vf(this.f37326qa, "恭喜你！福利已领取");
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 10 && m55516jq()) {
            int i = this.f52137u + 1;
            this.f52137u = i;
            if (this.f52130jr) {
                C7389w.f31114a = i;
            }
            int iMax = Math.max(0, this.f52134o - i);
            m55520t(iMax);
            if (iMax <= 0 && this.f52124b) {
                C7389w.f31115dt = true;
            }
            this.f52138xp.sendEmptyMessageDelayed(10, 1000L);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m55527z() {
        if (m55516jq()) {
            this.f52138xp.removeMessages(10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m55526l() {
        if (!m55516jq() || this.f52138xp.hasMessages(10)) {
            return;
        }
        this.f52138xp.sendEmptyMessageDelayed(10, 1000L);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55522vf(AbstractC10629dt abstractC10629dt) {
        f52121po = new WeakReference<>(abstractC10629dt);
    }
}
