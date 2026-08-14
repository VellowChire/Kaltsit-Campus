package com.byazt.qhs;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 677, 678})
public class TTCountdownViewForBtn extends LinearLayout implements InterfaceC9804fj.vf, InterfaceC9585dt {

    /* JADX INFO: renamed from: a */
    public Context f42964a;

    /* JADX INFO: renamed from: dt */
    public TextView f42965dt;

    /* JADX INFO: renamed from: g */
    public boolean f42966g;

    /* JADX INFO: renamed from: i */
    public InterfaceC9587vf f42967i;

    /* JADX INFO: renamed from: mj */
    public int f42968mj;

    /* JADX INFO: renamed from: t */
    public TextView f42969t;

    /* JADX INFO: renamed from: vf */
    public final HandlerC8813gn f42970vf;

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f42971w;

    /* JADX INFO: renamed from: y */
    public int f42972y;

    @Override // com.byazt.qhs.InterfaceC9585dt
    public View getView() {
        return this;
    }

    public TTCountdownViewForBtn(Context context) {
        super(context);
        this.f42971w = new AtomicBoolean(true);
        this.f42970vf = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f42968mj = 5;
        this.f42972y = 1;
        this.f42966g = false;
        this.f42964a = context;
        m45928dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m45928dt() {
        setOrientation(0);
        setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#99333333"));
        int iM54256t = C11112ab.m54256t(this.f42964a, 14.0f);
        gradientDrawable.setCornerRadius(iM54256t);
        int i = iM54256t * 2;
        gradientDrawable.setSize(i, i);
        setBackground(gradientDrawable);
        this.f42969t = new TextView(this.f42964a);
        int iM54256t2 = C11112ab.m54256t(this.f42964a, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.f42969t.setTextColor(-1);
        this.f42969t.setTextSize(2, 14.0f);
        addView(this.f42969t, layoutParams);
        View view = new View(this.f42964a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.width = C11112ab.m54256t(this.f42964a, 1.0f);
        layoutParams2.height = C11112ab.m54256t(this.f42964a, 12.0f);
        layoutParams2.leftMargin = iM54256t2;
        layoutParams2.rightMargin = iM54256t2;
        view.setBackgroundColor(-1);
        addView(view, layoutParams2);
        this.f42965dt = new TextView(this.f42964a);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        this.f42965dt.setTextColor(-1);
        this.f42965dt.setTextSize(2, 14.0f);
        this.f42965dt.setText("跳过");
        addView(this.f42965dt, layoutParams3);
    }

    /* JADX INFO: renamed from: i */
    private void m45929i() {
        HandlerC8813gn handlerC8813gn = this.f42970vf;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeMessages(1);
        }
        this.f42972y = 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m45929i();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.f42971w.set(z);
        if (this.f42966g) {
            return;
        }
        if (!this.f42971w.get()) {
            m45932a();
        } else {
            m45933t();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45932a() {
        try {
            HandlerC8813gn handlerC8813gn = this.f42970vf;
            if (handlerC8813gn != null) {
                handlerC8813gn.removeMessages(1);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m45933t() {
        try {
            m45931w();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    /* JADX INFO: renamed from: vf */
    public void mo45934vf() {
        if (this.f42966g) {
            return;
        }
        m45929i();
        m45931w();
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    /* JADX INFO: renamed from: vf */
    public void mo45935vf(boolean z) {
        this.f42966g = z;
        if (z) {
            m45929i();
        }
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    public void setCountdownListener(InterfaceC9587vf interfaceC9587vf) {
        this.f42967i = interfaceC9587vf;
        this.f42971w.get();
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    public void setCountDownTime(int i) {
        this.f42968mj = i;
        m45930mj();
        m45929i();
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 1) {
            m45931w();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m45931w() {
        try {
            if (this.f42966g || this.f42969t == null) {
                return;
            }
            m45930mj();
            int i = this.f42972y;
            if (i >= this.f42968mj + 1) {
                InterfaceC9587vf interfaceC9587vf = this.f42967i;
                if (interfaceC9587vf != null) {
                    interfaceC9587vf.mo35399vf();
                    return;
                }
                return;
            }
            this.f42972y = i + 1;
            this.f42970vf.sendEmptyMessageDelayed(1, 1000L);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m45930mj() {
        if (this.f42969t != null) {
            StringBuilder sb = new StringBuilder();
            int i = this.f42972y;
            int i2 = this.f42968mj;
            sb.append(i <= i2 ? i2 - i : 0);
            sb.append("s");
            this.f42969t.setText(sb.toString());
        }
    }
}
