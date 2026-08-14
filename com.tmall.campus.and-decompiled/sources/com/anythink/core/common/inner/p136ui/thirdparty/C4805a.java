package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.anythink.core.common.p202v.p203a.C5169f;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4805a {

    /* JADX INFO: renamed from: a */
    private Timer f14533a;

    /* JADX INFO: renamed from: b */
    private long f14534b;

    /* JADX INFO: renamed from: c */
    private a f14535c;

    /* JADX INFO: renamed from: d */
    private View f14536d;

    /* JADX INFO: renamed from: e */
    private TextView f14537e;

    /* JADX INFO: renamed from: f */
    private C5169f.b f14538f = new C5169f.b(1);

    /* JADX INFO: renamed from: g */
    private String f14539g;

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10929a(int i);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m11363b(C4805a c4805a, long j) {
        long j2 = c4805a.f14534b - j;
        c4805a.f14534b = j2;
        return j2;
    }

    public C4805a(Context context, View view, long j, a aVar) {
        this.f14539g = "";
        this.f14536d = view;
        TextView textView = new TextView(context);
        textView.setHeight(m11356a(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(m11356a(context, 14.0f), 0, m11356a(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fM11356a = m11356a(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fM11356a);
        textView.setBackground(gradientDrawable);
        this.f14537e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.thirdparty.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C4805a.m11361a(C4805a.this, 2);
            }
        });
        this.f14535c = aVar;
        this.f14534b = j;
        this.f14539g = Locale.getDefault().getLanguage().equals("zh") ? "跳过" : "Skip";
    }

    /* JADX INFO: renamed from: a */
    private static TextView m11358a(Context context) {
        TextView textView = new TextView(context);
        textView.setHeight(m11356a(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(m11356a(context, 14.0f), 0, m11356a(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fM11356a = m11356a(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fM11356a);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    /* JADX INFO: renamed from: a */
    public final TextView m11368a() {
        return this.f14537e;
    }

    /* JADX INFO: renamed from: b */
    public final void m11369b() {
        if (this.f14533a == null) {
            Timer timer = new Timer();
            this.f14533a = timer;
            timer.schedule(new TimerTask() { // from class: com.anythink.core.common.inner.ui.thirdparty.a.2

                /* JADX INFO: renamed from: a */
                final /* synthetic */ long f14541a = 1000;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    C4805a.this.f14536d.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.thirdparty.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C4805a.this.f14536d.getParent() != null && (C4805a.this.f14536d.getParent() instanceof View) && C4805a.this.f14538f.m14273a((View) C4805a.this.f14536d.getParent(), C4805a.this.f14536d, 80, 0)) {
                                if (C4805a.this.f14534b <= 0) {
                                    C4805a.m11361a(C4805a.this, 3);
                                } else {
                                    C4805a c4805a = C4805a.this;
                                    C4805a.m11362a(c4805a, c4805a.f14534b);
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                C4805a.m11363b(C4805a.this, anonymousClass2.f14541a);
                            }
                        }
                    });
                }
            }, 1000L, 1000L);
            this.f14536d.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.thirdparty.a.3

                /* JADX INFO: renamed from: a */
                final /* synthetic */ long f14544a = 1000;

                @Override // java.lang.Runnable
                public final void run() {
                    C4805a c4805a = C4805a.this;
                    C4805a.m11362a(c4805a, c4805a.f14534b);
                    C4805a.m11363b(C4805a.this, this.f14544a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11360a(long j) {
        int i = (int) (j / 1000);
        TextView textView = this.f14537e;
        if (textView != null) {
            textView.setText(i + "s | " + this.f14539g);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11359a(int i) {
        a aVar = this.f14535c;
        if (aVar != null) {
            aVar.mo10929a(i);
        }
        TextView textView = this.f14537e;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = this.f14533a;
        if (timer != null) {
            timer.cancel();
            this.f14533a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11366c() {
        Timer timer = this.f14533a;
        if (timer != null) {
            timer.cancel();
            this.f14533a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m11356a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m11367d() {
        return Locale.getDefault().getLanguage().equals("zh");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11361a(C4805a c4805a, int i) {
        a aVar = c4805a.f14535c;
        if (aVar != null) {
            aVar.mo10929a(i);
        }
        TextView textView = c4805a.f14537e;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = c4805a.f14533a;
        if (timer != null) {
            timer.cancel();
            c4805a.f14533a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11362a(C4805a c4805a, long j) {
        int i = (int) (j / 1000);
        TextView textView = c4805a.f14537e;
        if (textView != null) {
            textView.setText(i + "s | " + c4805a.f14539g);
        }
    }
}
