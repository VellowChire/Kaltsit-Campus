package com.bytedance.sdk.openadsdk.core.activity.base;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.byazt.ckr.C7389w;
import com.byazt.ivl.C8456i;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p334dt.C7555a;
import com.byazt.p411hi.C8129a;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p452iz.BaseLandingPageActivity;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p624re.C9735a;
import com.byazt.p624re.C9736dt;
import com.byazt.p624re.C9737t;
import com.byazt.p624re.C9738vf;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11147xj;
import com.byazt.xtd.TTViewStub;

/* JADX INFO: loaded from: classes4.dex */
public class TTWebPageActivity extends BaseLandingPageActivity implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: po */
    private static final String f52228po = "TTWebPageActivity";

    /* JADX INFO: renamed from: ab */
    private ImageView f52229ab;

    /* JADX INFO: renamed from: bp */
    private final HandlerC8813gn f52230bp = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: f */
    private boolean f52231f;

    /* JADX INFO: renamed from: k */
    private int f52232k;

    /* JADX INFO: renamed from: m */
    private int f52233m;

    /* JADX INFO: renamed from: mp */
    private boolean f52234mp;

    /* JADX INFO: renamed from: z */
    public int mo55571z() {
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public LinearLayout mo55570l() {
        return new LinearLayout(this.f37312i);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: mj */
    public View mo38792mj() {
        Activity activity = this.f37312i;
        if (activity == null) {
            return null;
        }
        Resources resources = activity.getResources();
        LinearLayout linearLayoutMo55570l = mo55570l();
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayoutMo55570l.setOrientation(1);
        linearLayoutMo55570l.setLayoutParams(layoutParams);
        TTViewStub tTViewStub = new TTViewStub(this.f37312i, new C9735a());
        this.f37333w = tTViewStub;
        tTViewStub.setId(2114387770);
        linearLayoutMo55570l.addView(this.f37333w, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub2 = new TTViewStub(this.f37312i, new C9737t());
        this.f37319mj = tTViewStub2;
        tTViewStub2.setId(2114387792);
        linearLayoutMo55570l.addView(this.f37319mj, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub3 = new TTViewStub(this.f37312i, new C9736dt());
        this.f37336y = tTViewStub3;
        tTViewStub3.setId(2114387933);
        linearLayoutMo55570l.addView(this.f37336y, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(this.f37312i);
        linearLayoutMo55570l.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        SSWebView sSWebView = new SSWebView(this.f37312i);
        this.f37303cp = sSWebView;
        sSWebView.setMaterialMeta(C11147xj.m54690vf(this.f37357fj));
        this.f37303cp.setId(2114387733);
        this.f37303cp.setLayoutParams(new FrameLayout.LayoutParams(-1, mo55571z()));
        frameLayout.addView(this.f37303cp);
        try {
            this.f37303cp.setBackgroundColor(0);
            this.f37303cp.setBackgroundResource(R.color.transparent);
        } catch (Exception unused) {
        }
        TTViewStub tTViewStub4 = new TTViewStub(this.f37312i, new C9738vf());
        this.f37309g = tTViewStub4;
        tTViewStub4.setId(2114387956);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 81;
        frameLayout.addView(this.f37309g, layoutParams2);
        TTProgressBar tTProgressBar = new TTProgressBar(this.f37312i, null, R.style.Widget.ProgressBar.Horizontal);
        this.f37306e = tTProgressBar;
        tTProgressBar.setId(2114387922);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        layoutParams3.gravity = 49;
        this.f37306e.setLayoutParams(layoutParams3);
        this.f37306e.setProgress(1);
        this.f37306e.setProgressDrawable(C8456i.m38667vf());
        frameLayout.addView(this.f37306e);
        return linearLayoutMo55570l;
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: i */
    public void mo38791i() {
        m55605ju();
        boolean zM55606lg = m55606lg();
        m38798vf(new C7555a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.1
            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32271vf() {
                TTWebPageActivity.this.m55607qa();
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32272vf(int i, String str, boolean z) {
                TTWebPageActivity.this.m55603cz();
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: a */
            public void mo32270a() {
                TTWebPageActivity.this.m55603cz();
            }
        }, !zM55606lg);
        if (zM55606lg) {
            m55604h();
        }
        m38785a();
        m38800vf(false);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: w */
    public void mo38801w() {
        super.mo38801w();
        C8129a.m36552vf().m36560vf(this.f37357fj);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m55603cz();
        m55602a(true);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m55607qa();
        m55602a(false);
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8129a.m36552vf().m36558a(this.f37357fj);
    }

    /* JADX INFO: renamed from: a */
    private void m55602a(boolean z) {
        C9397gn c9397gn;
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || !c7088k.m28177dx() || (c9397gn = this.f37334ww) == null) {
            return;
        }
        c9397gn.m44631z(z);
    }

    /* JADX INFO: renamed from: ju */
    private void m55605ju() {
        TTViewStub tTViewStub;
        this.f52231f = C7116u.m28894tn(this.f37357fj);
        boolean z = C7116u.m28880jq(this.f37357fj) && !C7389w.f31117t;
        this.f52234mp = z;
        if (this.f52231f) {
            if (!C7389w.f31115dt) {
                this.f52234mp = false;
            } else if (z) {
                this.f52231f = false;
            }
        }
        if (this.f52234mp || this.f52231f) {
            TTViewStub tTViewStub2 = this.f37336y;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.f52229ab = (ImageView) findViewById(2114387843);
            return;
        }
        C7088k c7088k = this.f37357fj;
        if (c7088k != null && c7088k.m28127ab()) {
            TTViewStub tTViewStub3 = this.f37333w;
            if (tTViewStub3 != null) {
                tTViewStub3.setVisibility(8);
            }
            TTViewStub tTViewStub4 = this.f37319mj;
            if (tTViewStub4 != null) {
                tTViewStub4.setVisibility(8);
                return;
            }
            return;
        }
        int iM44971yz = C9420y.m44864qa().m44971yz();
        if (iM44971yz != 0) {
            if (iM44971yz == 1 && (tTViewStub = this.f37319mj) != null) {
                tTViewStub.setVisibility(0);
                return;
            }
            return;
        }
        TTViewStub tTViewStub5 = this.f37333w;
        if (tTViewStub5 != null) {
            tTViewStub5.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m55604h() {
        this.f52233m = 0;
        if (this.f52234mp) {
            this.f52233m = C7389w.f31118vf;
        } else if (this.f52231f && !C7389w.f31115dt) {
            this.f52233m = C7116u.m28878h(this.f37357fj);
        }
        m55600a(this.f52233m);
        if (this.f52233m > 0 && !this.f52230bp.hasMessages(10)) {
            if (this.f52234mp) {
                this.f52230bp.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.f52231f) {
                this.f52230bp.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 10 && m55606lg()) {
            int i = this.f52232k + 1;
            this.f52232k = i;
            if (this.f52234mp) {
                C7389w.f31114a = i;
            }
            int iMax = Math.max(0, this.f52233m - i);
            m55600a(iMax);
            if (iMax <= 0 && this.f52231f) {
                C7389w.f31115dt = true;
            }
            this.f52230bp.sendEmptyMessageDelayed(10, 1000L);
        }
    }

    /* JADX INFO: renamed from: lg */
    private boolean m55606lg() {
        return this.f52234mp || this.f52231f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public void m55607qa() {
        if (m55606lg()) {
            this.f52230bp.removeMessages(10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m55603cz() {
        if (!m55606lg() || this.f52230bp.hasMessages(10)) {
            return;
        }
        this.f52230bp.sendEmptyMessageDelayed(10, 1000L);
    }

    /* JADX INFO: renamed from: a */
    private void m55600a(int i) {
        if (i > 0) {
            if (this.f52234mp) {
                C11112ab.m54282vf(this.f37326qa, i + "s后可领取奖励");
                return;
            }
            if (this.f52231f) {
                SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
                spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
                C11112ab.m54282vf(this.f37326qa, spannableString);
                return;
            }
            return;
        }
        if (this.f52234mp) {
            C11112ab.m54282vf(this.f37326qa, "领取成功");
        } else if (this.f52231f) {
            C11112ab.m54270vf((View) this.f52229ab, 8);
            C11112ab.m54282vf(this.f37326qa, "恭喜你！福利已领取");
        }
    }
}
