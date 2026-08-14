package com.byazt.p749wp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.byazt.enx.C7659vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10242h;
import com.byazt.p703uo.C10246lg;
import com.byazt.p817zn.C11112ab;
import com.byazt.wuj.C10554vf;
import com.byazt.xtd.C10845a;
import com.byazt.xtd.TTViewStub;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;
import java.util.Locale;

/* JADX INFO: renamed from: com.byazt.wp.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 82, 73})
public class C10494i extends C10498w {

    /* JADX INFO: renamed from: ab */
    public ImageView f47830ab;

    /* JADX INFO: renamed from: au */
    public boolean f47831au;

    /* JADX INFO: renamed from: b */
    public TextView f47832b;

    /* JADX INFO: renamed from: bp */
    public ImageView f47833bp;

    /* JADX INFO: renamed from: ce */
    public ColorStateList f47834ce;

    /* JADX INFO: renamed from: d */
    public ColorStateList f47835d;

    /* JADX INFO: renamed from: da */
    public float f47836da;

    /* JADX INFO: renamed from: dd */
    public boolean f47837dd;

    /* JADX INFO: renamed from: dg */
    public int f47838dg;

    /* JADX INFO: renamed from: dh */
    public final Rect f47839dh;

    /* JADX INFO: renamed from: em */
    public View f47840em;

    /* JADX INFO: renamed from: f */
    public TextView f47841f;

    /* JADX INFO: renamed from: fc */
    public final Rect f47842fc;

    /* JADX INFO: renamed from: fk */
    public boolean f47843fk;

    /* JADX INFO: renamed from: gq */
    public int f47844gq;

    /* JADX INFO: renamed from: gt */
    public int f47845gt;

    /* JADX INFO: renamed from: hz */
    public boolean f47846hz;

    /* JADX INFO: renamed from: if */
    public SeekBar f47847if;

    /* JADX INFO: renamed from: jr */
    public TextView f47848jr;

    /* JADX INFO: renamed from: k */
    public TextView f47849k;

    /* JADX INFO: renamed from: kn */
    public int f47850kn;

    /* JADX INFO: renamed from: ls */
    public int f47851ls;

    /* JADX INFO: renamed from: lz */
    public boolean f47852lz;

    /* JADX INFO: renamed from: m */
    public TextView f47853m;

    /* JADX INFO: renamed from: mp */
    public View f47854mp;

    /* JADX INFO: renamed from: mq */
    public boolean f47855mq;

    /* JADX INFO: renamed from: my */
    public C10242h f47856my;

    /* JADX INFO: renamed from: o */
    public ImageView f47857o;

    /* JADX INFO: renamed from: oi */
    public View f47858oi;

    /* JADX INFO: renamed from: or */
    public float f47859or;

    /* JADX INFO: renamed from: ox */
    public ColorStateList f47860ox;

    /* JADX INFO: renamed from: po */
    public TextView f47861po;

    /* JADX INFO: renamed from: sh */
    public ImageView f47862sh;

    /* JADX INFO: renamed from: sx */
    public float f47863sx;

    /* JADX INFO: renamed from: tc */
    public int f47864tc;

    /* JADX INFO: renamed from: u */
    public final HandlerC8813gn f47865u;

    /* JADX INFO: renamed from: uh */
    public final Rect f47866uh;

    /* JADX INFO: renamed from: vc */
    public final View.OnTouchListener f47867vc;

    /* JADX INFO: renamed from: wh */
    public float f47868wh;

    /* JADX INFO: renamed from: x */
    public int f47869x;

    /* JADX INFO: renamed from: xp */
    public int f47870xp;

    /* JADX INFO: renamed from: xz */
    public float f47871xz;

    /* JADX INFO: renamed from: yb */
    public final Rect f47872yb;

    /* JADX INFO: renamed from: yf */
    public final Rect f47873yf;

    /* JADX INFO: renamed from: yq */
    public TextView f47874yq;

    @Override // com.byazt.p749wp.C10498w, com.byazt.p465jp.InterfaceC8550a
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public /* bridge */ /* synthetic */ void mo39429vf(C7088k c7088k, WeakReference weakReference, boolean z) {
        mo51339vf(c7088k, (WeakReference<Context>) weakReference, z);
    }

    public C10494i(Context context, View view, boolean z, EnumSet<InterfaceC8550a.vf> enumSet, C7088k c7088k, InterfaceC8551t interfaceC8551t, boolean z2) {
        super(context, view, z, enumSet, c7088k, interfaceC8551t, z2, null);
        this.f47865u = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f47831au = false;
        this.f47837dd = false;
        this.f47870xp = 0;
        this.f47864tc = 0;
        this.f47838dg = 0;
        this.f47851ls = 0;
        this.f47869x = 0;
        this.f47873yf = new Rect();
        this.f47839dh = new Rect();
        this.f47850kn = 0;
        this.f47845gt = 0;
        this.f47844gq = 0;
        this.f47856my = null;
        this.f47855mq = false;
        this.f47867vc = new View.OnTouchListener() { // from class: com.byazt.wp.i.8

            /* JADX INFO: renamed from: a */
            public float f47882a;

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                float x = motionEvent.getX();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        C10494i.this.f47855mq = Math.abs(this.f47882a - motionEvent.getX()) < 10.0f;
                    } else if (actionMasked == 2) {
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (actionMasked == 3) {
                        view2.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    this.f47882a = x;
                }
                return false;
            }
        };
        this.f47842fc = new Rect();
        this.f47866uh = new Rect();
        this.f47872yb = new Rect();
        this.f47935ww = C9390c.getContext().getApplicationContext();
        m51379dt(z2);
        this.f47933vf = view;
        this.f47920ot = z;
        C10242h c10242h = new C10242h(this);
        this.f47856my = c10242h;
        c10242h.m50013vf(this.f47920ot);
        DisplayMetrics displayMetrics = this.f47935ww.getResources().getDisplayMetrics();
        this.f47845gt = displayMetrics.widthPixels;
        this.f47844gq = displayMetrics.heightPixels;
        this.f47896e = enumSet == null ? EnumSet.noneOf(InterfaceC8550a.vf.class) : enumSet;
        this.f47917n = interfaceC8551t;
        this.f47923pw = c7088k;
        mo51328dt(8);
        mo51337vf(context, this.f47933vf, c7088k);
        mo51327dt();
        m51387qa();
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51337vf(Context context, View view, C7088k c7088k) {
        super.mo51337vf(context, view, c7088k);
        this.f47861po = (TextView) view.findViewById(2114387759);
        this.f47830ab = (ImageView) view.findViewById(2114387678);
        this.f47854mp = view.findViewById(2114387605);
        this.f47833bp = (ImageView) view.findViewById(2114387897);
        this.f47841f = (TextView) view.findViewById(2114387730);
        this.f47853m = (TextView) view.findViewById(2114387706);
        this.f47849k = (TextView) view.findViewById(2114387846);
        this.f47858oi = view.findViewById(2114387823);
        this.f47862sh = (ImageView) view.findViewById(2114387618);
        this.f47874yq = (TextView) view.findViewById(2114387860);
        this.f47847if = (SeekBar) view.findViewById(2114387872);
        this.f47848jr = (TextView) view.findViewById(2114387668);
        this.f47832b = (TextView) view.findViewById(2114387811);
        this.f47840em = view.findViewById(2114387628);
        this.f47857o = (ImageView) view.findViewById(2114387661);
        this.f47915mj = (TTViewStub) view.findViewById(2114387744);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: dt */
    public void mo51327dt() {
        super.mo51327dt();
        this.f47856my.m50012vf(this.f47933vf);
        C11112ab.m54270vf((View) this.f47830ab, (this.f47920ot || this.f47896e.contains(InterfaceC8550a.vf.hideCloseBtn)) ? 8 : 0);
        this.f47830ab.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10494i.this.m51384ot()) {
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34027t(c10494i, view);
                }
            }
        });
        C11112ab.m54270vf((View) this.f47861po, (!this.f47920ot || this.f47896e.contains(InterfaceC8550a.vf.alwayShowBackBtn)) ? 0 : 8);
        this.f47861po.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.i.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10494i.this.m51384ot()) {
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34007dt(c10494i, view);
                }
            }
        });
        this.f47833bp.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.i.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10494i.this.m51384ot()) {
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34014i(c10494i, view);
                }
            }
        });
        this.f47862sh.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.i.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10494i.this.m51375a(false, true);
                C10494i.this.mo51344y();
                C10494i.this.mo51332mj();
                C10494i.this.m51384ot();
            }
        });
        this.f47857o.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.i.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10494i.this.m51384ot()) {
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34001a(c10494i, view);
                }
            }
        });
        this.f47847if.setThumbOffset(0);
        this.f47847if.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.byazt.wp.i.7
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!C10494i.this.f47831au && C10494i.this.f47935ww != null) {
                    seekBar.setThumb(C10494i.m51316a(15, "#1E000000"));
                }
                if (C10494i.this.m51384ot()) {
                    seekBar.setThumbOffset(0);
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34034vf(c10494i, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!C10494i.this.f47831au && C10494i.this.f47935ww != null) {
                    seekBar.setThumb(C10494i.m51316a(22, "#1E000000"));
                }
                if (C10494i.this.m51384ot()) {
                    seekBar.setThumbOffset(0);
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34000a(c10494i, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (C10494i.this.m51384ot()) {
                    C10494i c10494i = C10494i.this;
                    c10494i.f47942yz.mo34035vf(c10494i, i, z);
                }
            }
        });
        this.f47847if.setOnTouchListener(this.f47867vc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static ShapeDrawable m51316a(int i, String str) {
        Context context = C9390c.getContext();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(Color.parseColor("#FFFFFFFF"));
        int iM54256t = C11112ab.m54256t(context, i);
        shapeDrawable.setIntrinsicWidth(iM54256t);
        shapeDrawable.setIntrinsicHeight(iM54256t);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C11112ab.m54256t(context, 1.0f));
        paint.setColor(Color.parseColor(str));
        return shapeDrawable;
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: i */
    public void mo51330i() {
        this.f47865u.removeMessages(1);
        this.f47865u.sendMessageDelayed(this.f47865u.obtainMessage(1), 2000L);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: w */
    public void mo51343w() {
        this.f47865u.removeMessages(1);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: a */
    public void mo51326a(boolean z) {
        int i = mo50055fo() ? this.f47844gq : this.f47892cz;
        int i2 = mo50055fo() ? this.f47845gt : this.f47906jq;
        if (this.f47890c <= 0 || this.f47931tn <= 0 || i <= 0) {
            return;
        }
        if (!mo51345z() && !mo50055fo() && !this.f47896e.contains(InterfaceC8550a.vf.fixedSize)) {
            i2 = C10845a.vf.f49389a;
        }
        int i3 = this.f47931tn;
        int i4 = this.f47890c;
        int i5 = (int) (i4 * ((i * 1.0f) / i3));
        if (i5 > i2) {
            i = (int) (i3 * ((i2 * 1.0f) / i4));
        } else {
            i2 = i5;
        }
        if (!z && !mo50055fo()) {
            i = this.f47892cz;
            i2 = this.f47906jq;
        }
        this.f47885a.mo44078vf(i, i2);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51340vf(String str) {
        TextView textView = this.f47841f;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f47853m;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: a */
    public void mo51324a(int i) {
        View view = this.f47840em;
        if (view != null && view.getVisibility() == 0) {
            C11112ab.m54270vf((View) this.f47911lg, 8);
            return;
        }
        C11112ab.m54270vf((View) this.f47911lg, 0);
        this.f47847if.setProgress(i);
        this.f47911lg.setProgress(i);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51336vf(long j, long j2) {
        this.f47848jr.setText(C7659vf.m33246vf(j2));
        this.f47832b.setText(C7659vf.m33246vf(j));
        this.f47847if.setProgress(C7659vf.m33245vf(j, j2));
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: mj */
    public void mo51332mj() {
        C7088k c7088k;
        if (C10554vf.m51549vf(this.f47923pw)) {
            m51377cp();
            return;
        }
        C11112ab.m54290w(this.f47895dt);
        C11112ab.m54290w(this.f47904i);
        C11112ab.m54246i(this.f47858oi);
        if (this.f47934w != null && (c7088k = this.f47923pw) != null && !TextUtils.isEmpty(C7104ox.m28709a(c7088k))) {
            C11112ab.m54290w(this.f47934w);
            C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47934w);
            m51395vf(this.f47934w, C7104ox.m28709a(this.f47923pw));
        }
        if (this.f47928t.getVisibility() == 0) {
            C11112ab.m54270vf((View) this.f47928t, 8);
        }
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: vf */
    public void mo39426vf() {
        mo51341vf(false, this.f47920ot);
        m51386pw();
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51335vf(long j) {
        this.f47832b.setText(C7659vf.m33246vf(j));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p749wp.C10498w
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public void mo51339vf(C7088k c7088k, WeakReference<Context> weakReference, boolean z) {
        C7088k c7088k2;
        if (c7088k == null) {
            return;
        }
        if (C10554vf.m51549vf(c7088k)) {
            m51393vf(C9390c.getContext(), this.f47933vf);
            m51383jq();
            return;
        }
        m51394vf(this.f47933vf, C9390c.getContext());
        mo51341vf(false, this.f47920ot);
        C11112ab.m54270vf(this.f47939y, 0);
        C11112ab.m54270vf((View) this.f47901g, 0);
        C11112ab.m54270vf(this.f47900fo, 0);
        if (this.f47901g != null && (c7088k2 = this.f47923pw) != null && !TextUtils.isEmpty(C7104ox.m28709a(c7088k2))) {
            C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47901g);
            m51395vf(this.f47901g, C7104ox.m28709a(this.f47923pw));
        }
        C11112ab.m54270vf((View) this.f47903h, 0);
        C11112ab.m54270vf((View) this.f47943z, 8);
        C11112ab.m54270vf((View) this.f47910l, 8);
        C11112ab.m54270vf((View) this.f47908ju, 8);
        C11112ab.m54282vf(this.f47903h, "重新播放");
        C11112ab.m54272vf(this.f47903h, new View.OnClickListener() { // from class: com.byazt.wp.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterfaceC10492a interfaceC10492a = C10494i.this.f47942yz;
                if (interfaceC10492a != null) {
                    interfaceC10492a.mo34029vf();
                }
            }
        }, "video_ad_button");
        C11112ab.m54273vf(this.f47903h, (View.OnTouchListener) null, "video_ad_button");
        if (m51319n()) {
            C11112ab.m54270vf(this.f47900fo, 8);
        }
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: y */
    public void mo51344y() {
        C11112ab.m54246i(this.f47895dt);
        C11112ab.m54246i(this.f47858oi);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: g */
    public void mo51329g() {
        this.f47847if.setProgress(0);
        this.f47847if.setSecondaryProgress(0);
        this.f47911lg.setProgress(0);
        this.f47911lg.setSecondaryProgress(0);
        this.f47848jr.setText("00:00");
        this.f47832b.setText("00:00");
        mo51328dt(8);
        if (m51404yz()) {
            this.f47885a.setVisibility(8);
        }
        ImageView imageView = this.f47934w;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.f47934w.setBackground(null);
        }
        mo51328dt(8);
        C11112ab.m54270vf(this.f47840em, 8);
        C11112ab.m54270vf(this.f47939y, 8);
        C11112ab.m54270vf((View) this.f47901g, 8);
        C11112ab.m54270vf(this.f47900fo, 8);
        C11112ab.m54270vf((View) this.f47943z, 8);
        C11112ab.m54270vf((View) this.f47910l, 8);
        C11112ab.m54270vf((View) this.f47908ju, 8);
        C10246lg c10246lg = this.f47930td;
        if (c10246lg != null) {
            c10246lg.m50052vf(true);
        }
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p703uo.C10246lg.a
    /* JADX INFO: renamed from: fo */
    public boolean mo50055fo() {
        return this.f47831au;
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: z */
    public boolean mo51345z() {
        return this.f47920ot;
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51338vf(ViewGroup viewGroup) {
        if (viewGroup != null && (this.f47933vf.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.f47831au = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f47933vf.getLayoutParams();
            this.f47864tc = marginLayoutParams.leftMargin;
            this.f47870xp = marginLayoutParams.topMargin;
            this.f47838dg = marginLayoutParams.width;
            this.f47851ls = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.f47933vf.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.f47869x = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f47873yf.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                C11112ab.m54229a(viewGroup, 0, 0, 0, 0);
            }
            mo51326a(true);
            C8819lg.m41042vf(this.f47935ww, "tt_shrink_video", this.f47857o, 320);
            this.f47847if.setThumb(m51316a(18, "#00000000"));
            this.f47847if.setThumbOffset(0);
            C7659vf.m33247vf(this.f47933vf, false);
            m51323w(this.f47831au);
            C11112ab.m54270vf(this.f47854mp, 8);
            if (!this.f47920ot) {
                C11112ab.m54270vf((View) this.f47830ab, 8);
                C11112ab.m54270vf((View) this.f47861po, 8);
            } else if (this.f47896e.contains(InterfaceC8550a.vf.hideCloseBtn)) {
                C11112ab.m54270vf((View) this.f47830ab, 8);
            }
        }
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: a */
    public void mo51325a(ViewGroup viewGroup) {
        View view;
        C8826qa.m41125dt("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || (view = this.f47933vf) == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.f47831au = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f47933vf.getLayoutParams();
        marginLayoutParams.width = this.f47838dg;
        marginLayoutParams.height = this.f47851ls;
        marginLayoutParams.leftMargin = this.f47864tc;
        marginLayoutParams.topMargin = this.f47870xp;
        this.f47933vf.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.f47869x);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.f47873yf;
            C11112ab.m54229a(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        mo51326a(true);
        C8819lg.m41042vf(this.f47935ww, "tt_enlarge_video", this.f47857o, 320);
        this.f47847if.setThumb(m51316a(15, "#1E000000"));
        this.f47847if.setThumbOffset(0);
        C7659vf.m33247vf(this.f47933vf, true);
        m51323w(this.f47831au);
        C11112ab.m54270vf(this.f47854mp, 8);
        if (this.f47896e.contains(InterfaceC8550a.vf.alwayShowBackBtn)) {
            C11112ab.m54270vf((View) this.f47861po, 0);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m51323w(boolean z) {
        if (z) {
            m51318mg();
        } else {
            m51317gn();
        }
    }

    /* JADX INFO: renamed from: mg */
    private void m51318mg() {
        DisplayMetrics displayMetrics = this.f47935ww.getResources().getDisplayMetrics();
        TextView textView = this.f47832b;
        if (textView != null) {
            this.f47836da = textView.getTextSize();
            this.f47832b.setTextSize(2, 14.0f);
            ColorStateList textColors = this.f47832b.getTextColors();
            this.f47860ox = textColors;
            if (textColors != null) {
                this.f47832b.setTextColor(16777215);
            }
            this.f47868wh = this.f47832b.getAlpha();
            this.f47832b.setAlpha(0.85f);
            this.f47832b.setShadowLayer(0.0f, C11112ab.m54256t(this.f47935ww, 0.5f), C11112ab.m54256t(this.f47935ww, 0.5f), -1308622848);
            ViewGroup.LayoutParams layoutParams = this.f47832b.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f47842fc.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                C11112ab.m54229a(this.f47832b, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.f47842fc.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.f47842fc.bottom);
            }
        }
        TextView textView2 = this.f47848jr;
        if (textView2 != null) {
            this.f47871xz = textView2.getTextSize();
            this.f47848jr.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.f47848jr.getTextColors();
            this.f47834ce = textColors2;
            if (textColors2 != null) {
                this.f47848jr.setTextColor(16777215);
            }
            this.f47863sx = this.f47848jr.getAlpha();
            this.f47848jr.setAlpha(0.85f);
            this.f47848jr.setShadowLayer(0.0f, C11112ab.m54256t(this.f47935ww, 0.5f), C11112ab.m54256t(this.f47935ww, 0.5f), -1308622848);
            ViewGroup.LayoutParams layoutParams2 = this.f47848jr.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.f47866uh.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.f47848jr;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.f47866uh;
                C11112ab.m54229a(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.f47857o;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.f47872yb.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.f47857o;
                Rect rect2 = this.f47872yb;
                C11112ab.m54229a(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.f47872yb.bottom);
            }
        }
        ImageView imageView3 = this.f47857o;
        if (imageView3 != null) {
            C8819lg.m41042vf(this.f47935ww, "tt_shrink_fullscreen", imageView3, 320);
        }
        TextView textView4 = this.f47853m;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.f47835d = textColors3;
            if (textColors3 != null) {
                this.f47853m.setTextColor(16777215);
            }
            this.f47859or = this.f47853m.getAlpha();
            this.f47853m.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.f47853m.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.f47839dh.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.f47853m;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.f47866uh;
                C11112ab.m54229a(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.f47854mp;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.f47850kn = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.f47854mp.setLayoutParams(layoutParams5);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{Color.parseColor("#66000000"), Color.parseColor("#00000000")});
            this.f47854mp.setBackground(gradientDrawable);
        }
        m51375a(this.f47846hz, true);
    }

    /* JADX INFO: renamed from: gn */
    private void m51317gn() {
        TextView textView = this.f47832b;
        if (textView != null) {
            textView.setTextSize(0, this.f47836da);
            ColorStateList colorStateList = this.f47860ox;
            if (colorStateList != null) {
                this.f47832b.setTextColor(colorStateList);
            }
            this.f47832b.setAlpha(this.f47868wh);
            this.f47832b.setShadowLayer(C11112ab.m54256t(this.f47935ww, 1.0f), 0.0f, 0.0f, 1912602624);
            TextView textView2 = this.f47832b;
            Rect rect = this.f47842fc;
            C11112ab.m54229a(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.f47848jr;
        if (textView3 != null) {
            textView3.setTextSize(0, this.f47871xz);
            ColorStateList colorStateList2 = this.f47834ce;
            if (colorStateList2 != null) {
                this.f47848jr.setTextColor(colorStateList2);
            }
            this.f47848jr.setAlpha(this.f47863sx);
            this.f47848jr.setShadowLayer(C11112ab.m54256t(this.f47935ww, 1.0f), 0.0f, 0.0f, 1912602624);
            TextView textView4 = this.f47848jr;
            Rect rect2 = this.f47866uh;
            C11112ab.m54229a(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.f47857o;
        if (imageView != null) {
            Rect rect3 = this.f47872yb;
            C11112ab.m54229a(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.f47857o;
        if (imageView2 != null) {
            C8819lg.m41042vf(this.f47935ww, "tt_enlarge_video", imageView2, 320);
        }
        TextView textView5 = this.f47853m;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.f47835d;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.f47853m.setAlpha(this.f47859or);
            TextView textView6 = this.f47853m;
            Rect rect4 = this.f47866uh;
            C11112ab.m54229a(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.f47854mp;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.f47850kn;
            this.f47854mp.setLayoutParams(layoutParams);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{Color.parseColor("#FF1A1A1A"), Color.parseColor("#00000000")});
            this.f47854mp.setBackground(gradientDrawable);
        }
        m51375a(this.f47846hz, true);
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 1) {
            return;
        }
        mo50056l();
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51342vf(boolean z, boolean z2, boolean z3) {
        C11112ab.m54270vf(this.f47840em, 0);
        C11112ab.m54270vf((View) this.f47911lg, 0);
        if (this.f47831au) {
            C11112ab.m54270vf(this.f47854mp, 0);
            C11112ab.m54270vf((View) this.f47853m, 0);
        } else if (z3) {
            C11112ab.m54270vf(this.f47854mp, 8);
        }
        C11112ab.m54270vf((View) this.f47928t, (!z || this.f47895dt.getVisibility() == 0) ? 8 : 0);
        if (!this.f47920ot && !this.f47831au) {
            if (!this.f47896e.contains(InterfaceC8550a.vf.hideCloseBtn) && !z3) {
                C11112ab.m54270vf((View) this.f47830ab, 0);
            }
            C11112ab.m54270vf((View) this.f47861po, z3 ? 8 : 0);
        }
        C11112ab.m54270vf((View) this.f47848jr, 0);
        C11112ab.m54270vf((View) this.f47832b, 0);
        if (m51319n()) {
            C11112ab.m54270vf((View) this.f47847if, 8);
        } else {
            C11112ab.m54270vf((View) this.f47847if, 0);
        }
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: vf */
    public void mo51341vf(boolean z, boolean z2) {
        C11112ab.m54270vf(this.f47840em, 8);
        C11112ab.m54270vf(this.f47854mp, 8);
        C11112ab.m54270vf((View) this.f47911lg, z ? 0 : 8);
        C11112ab.m54270vf((View) this.f47928t, 8);
        if (!this.f47920ot && !this.f47831au) {
            C11112ab.m54270vf((View) this.f47830ab, 8);
            if (!this.f47896e.contains(InterfaceC8550a.vf.alwayShowBackBtn)) {
                C11112ab.m54270vf((View) this.f47861po, 8);
            }
        } else if (this.f47896e.contains(InterfaceC8550a.vf.hideCloseBtn)) {
            C11112ab.m54270vf((View) this.f47830ab, 8);
        }
        if (z2) {
            C11112ab.m54270vf((View) this.f47830ab, 8);
            C11112ab.m54270vf((View) this.f47861po, 8);
        }
        mo51333t(false);
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p703uo.C10246lg.a
    /* JADX INFO: renamed from: l */
    public void mo50056l() {
        mo51341vf(true, false);
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: t */
    public boolean mo51334t(int i) {
        SeekBar seekBar = this.f47847if;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: t */
    public void mo51333t(boolean z) {
        TextView textView = this.f47841f;
        if (textView != null) {
            C11112ab.m54270vf((View) textView, (!this.f47920ot && z) ? 0 : 8);
        }
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: ju */
    public boolean mo51331ju() {
        return this.f47891cp;
    }

    @Override // com.byazt.p749wp.C10498w
    /* JADX INFO: renamed from: dt */
    public void mo51328dt(int i) {
        this.f47921p = i;
        C11112ab.m54270vf(this.f47933vf, i);
        if (i != 0) {
            this.f47843fk = false;
        } else if (this.f47852lz) {
            this.f47843fk = true;
        }
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p703uo.C10242h.vf
    /* JADX INFO: renamed from: vf */
    public void mo50016vf(View view, boolean z) {
        if (mo50055fo()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            C7088k c7088k = this.f47923pw;
            if (c7088k != null && !TextUtils.isEmpty(c7088k.mo28422v_())) {
                mo51340vf(this.f47923pw.mo28422v_());
            }
            this.f47849k.setText(str);
        } else {
            mo51340vf("");
            this.f47849k.setText("");
        }
        if (this.f47914mg) {
            return;
        }
        mo51333t(this.f47920ot && !this.f47831au);
        if (m51384ot()) {
            this.f47942yz.mo34037vf(this, view, true, this.f47895dt.getVisibility() != 0);
        }
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p703uo.C10242h.vf
    /* JADX INFO: renamed from: h */
    public void mo50014h() {
        mo50056l();
        mo51333t(false);
    }

    @Override // com.byazt.p749wp.C10498w, com.byazt.p703uo.C10242h.vf
    /* JADX INFO: renamed from: lg */
    public boolean mo50015lg() {
        C10246lg c10246lg = this.f47930td;
        return c10246lg != null && c10246lg.m50053vf();
    }

    /* JADX INFO: renamed from: n */
    private boolean m51319n() {
        C7088k c7088k = this.f47923pw;
        if (c7088k == null) {
            return false;
        }
        int iM28384st = c7088k.m28384st();
        return iM28384st == 1 || iM28384st == 2;
    }
}
