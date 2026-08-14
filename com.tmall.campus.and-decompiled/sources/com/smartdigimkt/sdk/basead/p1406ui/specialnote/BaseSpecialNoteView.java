package com.smartdigimkt.sdk.basead.p1406ui.specialnote;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.smartdigimkt.p1330g2.C17974x;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1366m2.C18235e;
import com.smartdigimkt.p1366m2.C18236f;
import com.smartdigimkt.p1366m2.InterfaceC18237g;
import com.smartdigimkt.p1366m2.RunnableC18231a;
import com.smartdigimkt.p1366m2.ViewOnClickListenerC18232b;
import com.smartdigimkt.p1366m2.ViewOnClickListenerC18233c;
import com.smartdigimkt.p1419v.C19062h0;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseSpecialNoteView extends LinearLayout {
    public static final long SEPECIAL_NOTE_INTERVAL_TIME = 500;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f69838o = 0;

    /* JADX INFO: renamed from: a */
    public long f69839a;

    /* JADX INFO: renamed from: b */
    public long f69840b;

    /* JADX INFO: renamed from: c */
    public long f69841c;

    /* JADX INFO: renamed from: d */
    public long f69842d;

    /* JADX INFO: renamed from: e */
    public View f69843e;

    /* JADX INFO: renamed from: f */
    public InterfaceC18237g f69844f;

    /* JADX INFO: renamed from: g */
    public RunnableC18231a f69845g;

    /* JADX INFO: renamed from: h */
    public C19175c f69846h;

    /* JADX INFO: renamed from: i */
    public C19178f f69847i;

    /* JADX INFO: renamed from: j */
    public TextView f69848j;

    /* JADX INFO: renamed from: k */
    public TextView f69849k;

    /* JADX INFO: renamed from: l */
    public String f69850l;

    /* JADX INFO: renamed from: m */
    public int f69851m;

    /* JADX INFO: renamed from: n */
    public boolean f69852n;

    public BaseSpecialNoteView(Context context) {
        super(context);
        this.f69850l = "";
        this.f69852n = false;
    }

    /* JADX INFO: renamed from: a */
    public void mo77845a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new C18235e(this));
        valueAnimatorOfFloat.addListener(new C18236f(this, valueAnimatorOfFloat));
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: b */
    public final void m77846b() {
        InterfaceC17953e interfaceC17953e;
        if (this.f69840b > 0) {
            if (getVisibility() == 0) {
                setVisibility(4);
                return;
            }
            return;
        }
        long j = this.f69842d;
        if (j > 0) {
            this.f69848j.setText(Html.fromHtml(String.format(this.f69850l, Integer.valueOf(((int) (j / 1000)) + 1))));
            if (getVisibility() != 0) {
                this.f69852n = true;
                mo77845a();
                return;
            }
            return;
        }
        if (this.f69843e == null) {
            return;
        }
        int i = this.f69851m;
        InterfaceC18237g interfaceC18237g = this.f69844f;
        if (interfaceC18237g != null && (interfaceC17953e = ((C17974x) interfaceC18237g).f66520a.f66524d.f66470h) != null) {
            interfaceC17953e.mo76567a(i, 4);
        }
        release();
    }

    /* JADX INFO: renamed from: c */
    public void mo77847c() {
        this.f69850l = getContext().getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_special_note_delay_click", "string"));
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo77848d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo77849e();

    public boolean hasBeenShow() {
        return this.f69852n;
    }

    public void initSetting(View view, int i, InterfaceC18237g interfaceC18237g, long j, long j2) {
        this.f69851m = i;
        mo77847c();
        mo77848d();
        setVisibility(4);
        this.f69846h = C19062h0.m77973a().f70282a;
        this.f69847i = C19062h0.m77973a().f70283b;
        this.f69843e = view;
        this.f69844f = interfaceC18237g;
        this.f69839a = j;
        this.f69841c = j2;
        this.f69840b = j;
        this.f69842d = j2;
        this.f69845g = new RunnableC18231a(this);
        setOnClickListener(new ViewOnClickListenerC18232b());
        TextView textView = this.f69849k;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC18233c(this));
        }
        TextView textView2 = this.f69848j;
        if (textView2 != null) {
            textView2.setText(Html.fromHtml(String.format(this.f69850l, Integer.valueOf(((int) (this.f69842d / 1000)) + 1))));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        resume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pause();
    }

    public void pause() {
        setVisibility(4);
        RunnableC18231a runnableC18231a = this.f69845g;
        if (runnableC18231a != null) {
            removeCallbacks(runnableC18231a);
        }
        View view = this.f69843e;
        if (view != null) {
            C19175c c19175c = this.f69846h;
            c19175c.f70608b.remove(view);
            c19175c.f70609c.remove(view);
            c19175c.f70607a.f70624d.remove(view);
        }
    }

    public void release() {
        if (this.f69844f != null) {
            pause();
            this.f69844f = null;
            this.f69843e = null;
        }
    }

    public void reset(int i, long j, long j2) {
        this.f69851m = i;
        this.f69839a = j;
        this.f69841c = j2;
        this.f69840b = j;
        this.f69842d = j2;
        setVisibility(4);
        this.f69852n = false;
    }

    public void resume() {
        View view = this.f69843e;
        if (view != null && view.getParent() != null) {
            Object parent = this.f69843e.getParent();
            if ((parent instanceof View) && this.f69847i.m78110a((View) parent, this.f69843e, 50, 0)) {
                m77846b();
            }
        }
        if (this.f69844f == null) {
            return;
        }
        postDelayed(this.f69845g, 500L);
    }

    public BaseSpecialNoteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69850l = "";
        this.f69852n = false;
    }
}
