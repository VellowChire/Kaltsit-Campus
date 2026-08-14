package com.byazt.bhf;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.bhf.C7226g;
import com.byazt.ckr.C7385dt;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7122x;
import com.byazt.p334dt.C7555a;
import com.byazt.p377fu.C7887t;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8154vf;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8825pw;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p823zt.C11192a;
import com.byazt.sto.C10012vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bhf.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 71})
public class ViewOnClickListenerC7224dt extends AbstractC7229t implements View.OnClickListener {

    /* JADX INFO: renamed from: c */
    public RelativeLayout f30145c;

    /* JADX INFO: renamed from: cp */
    public C8825pw f30146cp;

    /* JADX INFO: renamed from: cz */
    public RelativeLayout f30147cz;

    /* JADX INFO: renamed from: fo */
    public RelativeLayout f30148fo;

    /* JADX INFO: renamed from: g */
    public FrameLayout f30149g;

    /* JADX INFO: renamed from: h */
    public TextView f30150h;

    /* JADX INFO: renamed from: i */
    public AbstractC9904mj f30151i;

    /* JADX INFO: renamed from: jq */
    public TextView f30152jq;

    /* JADX INFO: renamed from: ju */
    public TextView f30153ju;

    /* JADX INFO: renamed from: l */
    public TextView f30154l;

    /* JADX INFO: renamed from: lg */
    public TextView f30155lg;

    /* JADX INFO: renamed from: mj */
    public ImageView f30156mj;

    /* JADX INFO: renamed from: ot */
    public TextView f30157ot;

    /* JADX INFO: renamed from: p */
    public View.OnClickListener f30158p;

    /* JADX INFO: renamed from: qa */
    public View f30159qa;

    /* JADX INFO: renamed from: tn */
    public TextView f30160tn;

    /* JADX INFO: renamed from: w */
    public RelativeLayout f30161w;

    /* JADX INFO: renamed from: y */
    public View f30162y;

    /* JADX INFO: renamed from: z */
    public ImageView f30163z;

    /* JADX INFO: renamed from: vf */
    private View m29597vf(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout.setBackgroundColor(Color.parseColor("#B3000000"));
        relativeLayout.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.f30161w = relativeLayout2;
        relativeLayout2.setId(2114387562);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics()), -2);
        layoutParams2.addRule(13);
        this.f30161w.setClipChildren(false);
        this.f30161w.setVisibility(4);
        this.f30161w.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.f30161w);
        ImageView imageView = new ImageView(context);
        this.f30162y = imageView;
        imageView.setId(2114387561);
        this.f30162y.setLayoutParams(new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 370.0f, resources.getDisplayMetrics())));
        this.f30161w.addView(this.f30162y);
        RelativeLayout relativeLayout3 = new RelativeLayout(context);
        relativeLayout3.setId(2114387560);
        relativeLayout3.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 130.0f, resources.getDisplayMetrics())));
        this.f30161w.addView(relativeLayout3);
        TextView textView = new TextView(context);
        this.f30150h = textView;
        textView.setId(2114387559);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()));
        layoutParams3.addRule(10);
        layoutParams3.addRule(21);
        layoutParams3.topMargin = C11112ab.m54256t(context, 8.0f);
        layoutParams3.bottomMargin = C11112ab.m54256t(context, 10.0f);
        layoutParams3.rightMargin = C11112ab.m54256t(context, 4.0f);
        this.f30150h.setLayoutParams(layoutParams3);
        C8819lg.m41041vf(this.f30203vf, "tt_splash_card_feedback_bg", this.f30150h, 320);
        this.f30150h.setGravity(17);
        this.f30150h.setText("反馈");
        this.f30150h.setTextColor(Color.parseColor("#99FFFFFF"));
        this.f30150h.setTextSize(2, 12.0f);
        relativeLayout3.addView(this.f30150h);
        RelativeLayout relativeLayout4 = new RelativeLayout(context);
        this.f30148fo = relativeLayout4;
        relativeLayout4.setId(2114387558);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 240.0f, resources.getDisplayMetrics()));
        layoutParams4.addRule(3, 2114387560);
        this.f30148fo.setLayoutParams(layoutParams4);
        this.f30148fo.setBackgroundColor(Color.parseColor("#D9FFFFFF"));
        this.f30161w.addView(this.f30148fo);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f30149g = frameLayout;
        frameLayout.setId(2114387557);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 84.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 84.0f, resources.getDisplayMetrics()));
        layoutParams5.addRule(14);
        layoutParams5.topMargin = C11112ab.m54256t(context, -42.0f);
        this.f30149g.setElevation(C11112ab.m54256t(context, 3.0f));
        this.f30149g.setLayoutParams(layoutParams5);
        this.f30148fo.addView(this.f30149g);
        ImageView imageView2 = new ImageView(context);
        this.f30163z = imageView2;
        imageView2.setId(2114387556);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.setMargins(C11112ab.m54256t(context, 2.0f), C11112ab.m54256t(context, 2.0f), C11112ab.m54256t(context, 2.0f), C11112ab.m54256t(context, 2.0f));
        this.f30163z.setLayoutParams(layoutParams6);
        this.f30149g.addView(this.f30163z);
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        int iM54256t = C11112ab.m54256t(context, 6.0f);
        gradientDrawable.setCornerRadius(iM54256t);
        gradientDrawable.setStroke(iM54256t / 3, -1);
        view.setBackground(gradientDrawable);
        this.f30149g.addView(view);
        TextView textView2 = new TextView(context);
        this.f30154l = textView2;
        textView2.setId(2114387555);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(3, 2114387557);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = C11112ab.m54256t(context, 16.0f);
        this.f30154l.setLayoutParams(layoutParams7);
        TextView textView3 = this.f30154l;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.f30154l.setMaxLines(1);
        this.f30154l.setTextColor(Color.parseColor("#161823"));
        this.f30154l.setTextSize(2, 20.0f);
        this.f30148fo.addView(this.f30154l);
        TextView textView4 = new TextView(context);
        this.f30153ju = textView4;
        textView4.setId(2114387554);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(3, 2114387555);
        layoutParams8.addRule(14);
        layoutParams8.setMarginStart(C11112ab.m54256t(context, 42.0f));
        layoutParams8.setMarginEnd(C11112ab.m54256t(context, 42.0f));
        layoutParams8.topMargin = C11112ab.m54256t(context, 8.0f);
        this.f30153ju.setLayoutParams(layoutParams8);
        this.f30153ju.setEllipsize(truncateAt);
        this.f30153ju.setGravity(1);
        this.f30153ju.setMaxLines(2);
        this.f30153ju.setTextColor(Color.parseColor("#90161823"));
        this.f30153ju.setTextSize(2, 14.0f);
        this.f30148fo.addView(this.f30153ju);
        RelativeLayout relativeLayout5 = new RelativeLayout(context);
        this.f30147cz = relativeLayout5;
        relativeLayout5.setId(2114387553);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 192.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()));
        layoutParams9.addRule(3, 2114387554);
        layoutParams9.addRule(14);
        layoutParams9.topMargin = C11112ab.m54256t(context, 36.0f);
        this.f30147cz.setLayoutParams(layoutParams9);
        C8819lg.m41041vf(this.f30203vf, "tt_splash_card_btn_bg", this.f30147cz, 320);
        this.f30147cz.setGravity(17);
        this.f30148fo.addView(this.f30147cz);
        TextView textView5 = new TextView(context);
        this.f30152jq = textView5;
        textView5.setId(2114387552);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(14);
        this.f30152jq.setLayoutParams(layoutParams10);
        this.f30152jq.setEllipsize(truncateAt);
        this.f30152jq.setMaxLines(1);
        this.f30152jq.setTextColor(Color.parseColor("#FFFFFF"));
        this.f30152jq.setTextSize(2, 14.0f);
        this.f30152jq.setTypeface(Typeface.defaultFromStyle(1));
        this.f30147cz.addView(this.f30152jq);
        TextView textView6 = new TextView(context);
        this.f30160tn = textView6;
        textView6.setId(2114387551);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(3, 2114387552);
        layoutParams11.addRule(14);
        this.f30160tn.setLayoutParams(layoutParams11);
        this.f30160tn.setEllipsize(truncateAt);
        this.f30160tn.setMaxLines(1);
        this.f30160tn.setTextColor(Color.parseColor("#AAFFFFFF"));
        this.f30160tn.setTextSize(2, 11.0f);
        this.f30147cz.addView(this.f30160tn);
        RelativeLayout relativeLayout6 = new RelativeLayout(context);
        this.f30145c = relativeLayout6;
        relativeLayout6.setId(2114387550);
        RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 192.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()));
        layoutParams12.addRule(3, 2114387554);
        layoutParams12.addRule(14);
        layoutParams12.topMargin = C11112ab.m54256t(context, 36.0f);
        this.f30145c.setLayoutParams(layoutParams12);
        C8819lg.m41041vf(this.f30203vf, "tt_splash_card_btn_bg", this.f30145c, 320);
        this.f30145c.setVisibility(8);
        this.f30148fo.addView(this.f30145c);
        RelativeLayout relativeLayout7 = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams13.addRule(13);
        relativeLayout7.setLayoutParams(layoutParams13);
        this.f30145c.addView(relativeLayout7);
        View imageView3 = new ImageView(context);
        imageView3.setId(2114387549);
        RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()));
        layoutParams14.addRule(9);
        layoutParams14.addRule(15);
        imageView3.setLayoutParams(layoutParams14);
        C8819lg.m41041vf(this.f30203vf, "tt_splash_card_shake", imageView3, 160);
        relativeLayout7.addView(imageView3);
        TextView textView7 = new TextView(context);
        this.f30157ot = textView7;
        textView7.setId(2114387548);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams15.leftMargin = C11112ab.m54256t(context, 8.0f);
        layoutParams15.addRule(1, 2114387549);
        layoutParams15.addRule(15);
        this.f30157ot.setLayoutParams(layoutParams15);
        this.f30157ot.setEllipsize(truncateAt);
        this.f30157ot.setTypeface(Typeface.defaultFromStyle(1));
        this.f30157ot.setMaxLines(1);
        this.f30157ot.setTextColor(Color.parseColor("#FFFFFF"));
        this.f30157ot.setTextSize(2, 13.0f);
        relativeLayout7.addView(this.f30157ot);
        TextView textView8 = new TextView(context);
        this.f30155lg = textView8;
        textView8.setId(2114387546);
        RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams16.addRule(20);
        layoutParams16.addRule(12);
        layoutParams16.setMarginStart(C11112ab.m54256t(context, 8.0f));
        layoutParams16.bottomMargin = C11112ab.m54256t(context, 8.0f);
        this.f30155lg.setLayoutParams(layoutParams16);
        C7385dt.m31130vf(this.f30203vf, 1, this.f30155lg);
        this.f30148fo.addView(this.f30155lg);
        ImageView imageView4 = new ImageView(context);
        this.f30159qa = imageView4;
        imageView4.setId(2114387547);
        RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        layoutParams17.addRule(3, 2114387562);
        layoutParams17.addRule(14);
        layoutParams17.topMargin = C11112ab.m54256t(context, 48.0f);
        this.f30159qa.setLayoutParams(layoutParams17);
        C8819lg.m41041vf(this.f30203vf, "tt_splash_card_close", this.f30159qa, 320);
        relativeLayout.addView(this.f30159qa);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f30156mj = tTRoundRectImageView;
        tTRoundRectImageView.setId(2114387545);
        this.f30156mj.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f30156mj.setScaleType(ImageView.ScaleType.CENTER_CROP);
        relativeLayout.addView(this.f30156mj);
        return relativeLayout;
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: vf */
    public void mo29608vf(Context context, ViewGroup viewGroup, C7088k c7088k) {
        super.mo29608vf(context, viewGroup, c7088k);
        View viewM29597vf = m29597vf(this.f30203vf);
        if (viewM29597vf == null) {
            return;
        }
        this.f30200a.addView(viewM29597vf);
        this.f30161w.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.bhf.dt.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C11112ab.m54256t(C9390c.getContext(), 18.0f));
            }
        });
        this.f30161w.setClipToOutline(true);
        this.f30156mj.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.bhf.dt.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C11112ab.m54256t(C9390c.getContext(), 28.0f));
            }
        });
        this.f30156mj.setClipToOutline(true);
        C11112ab.m54280vf(this.f30155lg, this.f30202t);
        List<C7109r> listM28346pv = this.f30202t.m28346pv();
        if (listM28346pv != null && listM28346pv.size() > 0) {
            C8661a.m40082vf(listM28346pv.get(0)).type(2).config(Bitmap.Config.ARGB_8888).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.bhf.dt.3
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap result = interfaceC10800qa.getResult();
                    if (result == null) {
                        return;
                    }
                    try {
                        if (result.getConfig() == Bitmap.Config.RGB_565) {
                            result = result.copy(Bitmap.Config.ARGB_8888, true);
                        }
                    } catch (Throwable unused) {
                    }
                    Bitmap bitmapM54927vf = C11192a.m54927vf(ViewOnClickListenerC7224dt.this.f30203vf, result, 10);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(ViewOnClickListenerC7224dt.this.f30203vf.getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.dt.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ViewOnClickListenerC7224dt.this.f30162y != null) {
                                ViewOnClickListenerC7224dt.this.f30162y.setBackground(bitmapDrawable);
                            }
                            if (ViewOnClickListenerC7224dt.this.f30156mj != null) {
                                ViewOnClickListenerC7224dt.this.f30156mj.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
        C8661a.m40082vf(this.f30202t.m28385su()).mo35633to(this.f30163z);
        this.f30154l.setText(m29606t());
        this.f30153ju.setText(m29604dt());
        this.f30150h.setVisibility(this.f30202t.m28492wj() ? 0 : 8);
        this.f30150h.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.bhf.dt.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewOnClickListenerC7224dt.this.m29605i();
            }
        });
        this.f30152jq.setText(C7122x.m28977dt(this.f30202t));
        this.f30160tn.setText(C7122x.m28984t(this.f30202t));
        m29599vf(this.f30202t);
    }

    /* JADX INFO: renamed from: vf */
    private void m29599vf(C7088k c7088k) {
        if (c7088k == null || this.f30161w == null || C7122x.m28980i(c7088k) != 1) {
            return;
        }
        C11112ab.m54270vf((View) this.f30145c, 0);
        C11112ab.m54270vf((View) this.f30147cz, 8);
        TextView textView = this.f30157ot;
        if (textView != null) {
            textView.setText(C7122x.m28977dt(c7088k));
        }
        if (this.f30146cp == null) {
            this.f30146cp = new C8825pw(C9390c.getContext(), 1, C9420y.m44864qa().m44888dt());
        }
        this.f30146cp.m41100a(this.f30202t.m28207fx());
        this.f30146cp.m41112vf(this.f30202t.m28508xn());
        this.f30146cp.m41102a(this.f30202t.m28250iu());
        this.f30146cp.m41116w(this.f30202t.m28338pb());
        this.f30146cp.m41108vf(c7088k.m28193fb());
        this.f30146cp.m41107t(c7088k.m28130am());
        this.f30146cp.m41104i(c7088k.m28137bh());
        this.f30146cp.m41111vf(new C8825pw.vf() { // from class: com.byazt.bhf.dt.5
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i) {
                if (ViewOnClickListenerC7224dt.this.f30158p == null || !ViewOnClickListenerC7224dt.this.f30161w.isShown() || i != 1 || ViewOnClickListenerC7224dt.this.f30158p == null) {
                    return;
                }
                if (ViewOnClickListenerC7224dt.this.f30158p instanceof C10012vf) {
                    ((C8154vf) ((C10012vf) ViewOnClickListenerC7224dt.this.f30158p).m48344vf(C8154vf.class)).m36849vf();
                }
                ViewOnClickListenerC7224dt.this.f30158p.onClick(ViewOnClickListenerC7224dt.this.f30161w);
            }
        });
        C8825pw c8825pw = this.f30146cp;
        C7088k c7088k2 = this.f30202t;
        c8825pw.m41115vf(c7088k2 != null ? c7088k2.m28315n() : 0);
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: vf */
    public void mo29609vf(C10012vf c10012vf) {
        if (c10012vf == null) {
            return;
        }
        this.f30158p = c10012vf;
        if (C7122x.m28983mj(this.f30202t)) {
            this.f30161w.setOnClickListener(this);
            this.f30162y.setOnClickListener(this);
            this.f30163z.setOnClickListener(this);
            this.f30154l.setOnClickListener(this);
            this.f30153ju.setOnClickListener(this);
            this.f30148fo.setOnClickListener(this);
        }
        this.f30147cz.setOnClickListener(this);
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: vf */
    public void mo29610vf(C10493dt c10493dt, C7226g.vf vfVar) {
        super.mo29610vf(c10493dt, vfVar);
        this.f30200a.post(new Runnable() { // from class: com.byazt.bhf.dt.6
            @Override // java.lang.Runnable
            public void run() {
                if (ViewOnClickListenerC7224dt.this.f30161w.isAttachedToWindow()) {
                    ViewOnClickListenerC7224dt.this.m29601w().run();
                } else {
                    ViewOnClickListenerC7224dt viewOnClickListenerC7224dt = ViewOnClickListenerC7224dt.this;
                    viewOnClickListenerC7224dt.f30200a.postDelayed(viewOnClickListenerC7224dt.m29601w(), 20L);
                }
            }
        });
        if (this.f30201dt != null) {
            this.f30159qa.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.bhf.dt.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("splash_card_close_type", 1);
                        C8567dt.m39456a(ViewOnClickListenerC7224dt.this.f30202t, "splash_ad", "splash_card_close", jSONObject);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                    ViewOnClickListenerC7224dt.this.f30201dt.mo29640a();
                }
            });
        }
        C7122x.m28979g(this.f30202t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public Runnable m29601w() {
        return new Runnable() { // from class: com.byazt.bhf.dt.8
            @Override // java.lang.Runnable
            public void run() {
                if (ViewOnClickListenerC7224dt.this.f30156mj.getWidth() == 0 || ViewOnClickListenerC7224dt.this.f30156mj.getHeight() == 0) {
                    return;
                }
                ViewOnClickListenerC7224dt.this.f30156mj.animate().scaleX(ViewOnClickListenerC7224dt.this.f30161w.getWidth() / ViewOnClickListenerC7224dt.this.f30156mj.getWidth()).scaleY(ViewOnClickListenerC7224dt.this.f30161w.getHeight() / ViewOnClickListenerC7224dt.this.f30156mj.getHeight()).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(500L).setListener(new Animator.AnimatorListener() { // from class: com.byazt.bhf.dt.8.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewOnClickListenerC7224dt.this.f30156mj.setVisibility(8);
                        ViewOnClickListenerC7224dt.this.f30161w.setVisibility(0);
                        ViewOnClickListenerC7224dt.this.f30149g.setScaleX(0.0f);
                        ViewOnClickListenerC7224dt.this.f30149g.setScaleY(0.0f);
                        ViewOnClickListenerC7224dt.this.f30149g.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        ViewOnClickListenerC7224dt.this.f30154l.setScaleX(0.0f);
                        ViewOnClickListenerC7224dt.this.f30154l.setScaleY(0.0f);
                        ViewOnClickListenerC7224dt.this.f30154l.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        ViewOnClickListenerC7224dt.this.f30153ju.setScaleX(0.0f);
                        ViewOnClickListenerC7224dt.this.f30153ju.setScaleY(0.0f);
                        ViewOnClickListenerC7224dt.this.f30153ju.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        ViewOnClickListenerC7224dt.this.f30147cz.setScaleX(0.0f);
                        ViewOnClickListenerC7224dt.this.f30147cz.setScaleY(0.0f);
                        ViewOnClickListenerC7224dt.this.f30147cz.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        C7226g.vf vfVar = ViewOnClickListenerC7224dt.this.f30201dt;
                        if (vfVar != null) {
                            vfVar.mo29642vf(C7122x.m28986w(r5.f30202t));
                        }
                    }
                });
            }
        };
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: vf */
    public String mo29607vf() {
        return "splash_card_show";
    }

    /* JADX INFO: renamed from: t */
    public String m29606t() {
        C7088k c7088k = this.f30202t;
        if (c7088k == null) {
            return "";
        }
        if (TextUtils.isEmpty(c7088k.m28340pe())) {
            return (this.f30202t.mo28284lg() == null || TextUtils.isEmpty(this.f30202t.mo28284lg().m28041t())) ? "" : this.f30202t.mo28284lg().m28041t();
        }
        return this.f30202t.m28340pe();
    }

    /* JADX INFO: renamed from: dt */
    public String m29604dt() {
        C7088k c7088k = this.f30202t;
        return (c7088k == null || TextUtils.isEmpty(c7088k.mo28422v_())) ? "" : this.f30202t.mo28422v_();
    }

    /* JADX INFO: renamed from: i */
    public void m29605i() {
        C7226g.vf vfVar = this.f30201dt;
        if (vfVar == null) {
            return;
        }
        if (this.f30151i == null) {
            this.f30151i = new C7555a(vfVar.getActivity(), this.f30202t.m28319nn(), "splash_ad", true, C8661a.m40081vf());
            C7887t.m34887vf(this.f30201dt.getActivity(), this.f30202t, (C7555a) this.f30151i);
        }
        this.f30151i.setDislikeSource("splash_card");
        this.f30151i.showDislikeDialog();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        if (view.getId() == 2114387553) {
            i = 0;
        } else if (view.getId() == 2114387561) {
            i = 1;
        } else if (view.getId() == 2114387556) {
            i = 2;
        } else if (view.getId() == 2114387555) {
            i = 3;
        } else {
            i = view.getId() == 2114387554 ? 4 : 5;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("splash_card_click_type", i);
            C8567dt.m39456a(this.f30202t, "splash_ad", "splash_card_click", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        View.OnClickListener onClickListener = this.f30158p;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: a */
    public void mo29603a() {
        if (C7122x.m28987y(this.f30202t)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("splash_card_close_type", 2);
                C8567dt.m39456a(this.f30202t, "splash_ad", "splash_card_close", jSONObject);
                C7226g.vf vfVar = this.f30201dt;
                if (vfVar != null) {
                    vfVar.mo29640a();
                }
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    @Override // com.byazt.bhf.AbstractC7229t
    /* JADX INFO: renamed from: vf */
    public void mo29611vf(boolean z) {
        super.mo29611vf(z);
        C7226g.vf vfVar = this.f30201dt;
        if (vfVar == null) {
            return;
        }
        if (z) {
            vfVar.mo29642vf(-1L);
        } else {
            vfVar.mo29641vf();
        }
        C8825pw c8825pw = this.f30146cp;
        if (c8825pw != null) {
            if (z) {
                C7088k c7088k = this.f30202t;
                c8825pw.m41115vf(c7088k != null ? c7088k.m28315n() : 0);
            } else {
                C7088k c7088k2 = this.f30202t;
                c8825pw.m41101a(c7088k2 != null ? c7088k2.m28315n() : 0);
            }
        }
    }
}
