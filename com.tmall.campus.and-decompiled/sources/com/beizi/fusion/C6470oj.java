package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.widget.CustomRoundImageView;

/* JADX INFO: renamed from: com.beizi.fusion.oj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6470oj {

    /* JADX INFO: renamed from: a */
    private ViewGroup f25569a;

    /* JADX INFO: renamed from: b */
    private View f25570b;

    /* JADX INFO: renamed from: c */
    private CustomRoundImageView f25571c;

    /* JADX INFO: renamed from: d */
    private TextView f25572d;

    /* JADX INFO: renamed from: e */
    private TextView f25573e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f25574f;

    /* JADX INFO: renamed from: g */
    private TextView f25575g;

    /* JADX INFO: renamed from: h */
    private e f25576h;

    /* JADX INFO: renamed from: i */
    private int f25577i;

    /* JADX INFO: renamed from: j */
    private int f25578j;

    /* JADX INFO: renamed from: k */
    private int f25579k;

    /* JADX INFO: renamed from: l */
    private int f25580l;

    /* JADX INFO: renamed from: m */
    private int f25581m;

    /* JADX INFO: renamed from: n */
    private int f25582n;

    /* JADX INFO: renamed from: o */
    private int f25583o;

    /* JADX INFO: renamed from: p */
    private int f25584p;

    /* JADX INFO: renamed from: q */
    private boolean f25585q;

    /* JADX INFO: renamed from: r */
    protected Handler f25586r = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.beizi.fusion.oj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    if (C6470oj.this.f25569a != null) {
                        try {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C6470oj.this.f25579k, C6470oj.this.f25580l);
                            C6470oj.this.f25570b.setPadding(C6470oj.this.f25584p, C6470oj.this.f25584p, C6470oj.this.f25584p, C6470oj.this.f25584p);
                            AbstractC6798yn.m26179a(C6470oj.this.f25570b, "#FFFFFF", 0, null, C6470oj.this.f25580l / 4);
                            C6470oj.this.f25569a.addView(C6470oj.this.f25570b, layoutParams);
                            AbstractC6191f7.m21177a(C6470oj.this.f25570b, C6470oj.this.f25579k, C6470oj.this.f25580l, C6470oj.this.f25577i, C6470oj.this.f25578j, C6470oj.this.f25581m, 300);
                            if (C6470oj.this.f25576h != null) {
                                C6470oj.this.f25576h.mo19103b();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                    }
                    break;
                case 1002:
                    C6470oj.this.m23532c();
                    break;
                case 1003:
                    C6470oj.this.m23518a();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.oj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f25588a;

        /* JADX INFO: renamed from: com.beizi.fusion.oj$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f25590a;

            /* JADX INFO: renamed from: com.beizi.fusion.oj$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25936a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ BitmapDrawable f25592a;

                public RunnableC25936a(BitmapDrawable bitmapDrawable) {
                    this.f25592a = bitmapDrawable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (this.f25592a == null || C6470oj.this.f25571c == null) {
                            return;
                        }
                        C6470oj.this.f25571c.setBackground(this.f25592a);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            public a(Bitmap bitmap) {
                this.f25590a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmap;
                try {
                    Context context = b.this.f25588a;
                    if (context == null || (bitmap = this.f25590a) == null) {
                        return;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6605tf.m24638a(context, bitmap, 20.0f));
                    Handler handler = C6470oj.this.f25586r;
                    if (handler != null) {
                        handler.post(new RunnableC25936a(bitmapDrawable));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public b(Context context) {
            this.f25588a = context;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                float fAbs = Math.abs(1.0f - ((float) ((((double) bitmap.getWidth()) * 1.0d) / ((double) bitmap.getHeight()))));
                if (fAbs > 0.1f) {
                    C6750x3.m25674c().m25679e().execute(new a(bitmap));
                } else if (fAbs > 0.07d) {
                    C6470oj.this.f25571c.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    C6470oj.this.f25571c.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                if (C6470oj.this.f25571c != null) {
                    C6470oj.this.f25571c.setVisibility(0);
                    C6470oj.this.f25571c.setImageBitmap(bitmap);
                    C6470oj.this.f25571c.setRectRadius(20.0f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.oj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25594a;

        public c(int i) {
            this.f25594a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Handler handler = C6470oj.this.f25586r;
                if (handler != null) {
                    if (this.f25594a == 0) {
                        handler.sendEmptyMessage(1003);
                    } else {
                        handler.sendEmptyMessage(1002);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.oj$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25596a;

        public d(int i) {
            this.f25596a = i;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Handler handler;
            try {
                if (motionEvent.getAction() == 0 && (handler = C6470oj.this.f25586r) != null) {
                    if (this.f25596a == 1) {
                        handler.sendEmptyMessage(1003);
                    } else {
                        handler.sendEmptyMessage(1002);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.oj$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo19102a();

        /* JADX INFO: renamed from: b */
        void mo19103b();
    }

    /* JADX INFO: renamed from: a */
    public void m23530a(ViewGroup viewGroup, int i, int i2, C6442nj c6442nj, e eVar) {
        Handler handler;
        Handler handler2;
        TextView textView;
        TextView textView2;
        if (viewGroup == null || c6442nj == null) {
            return;
        }
        try {
            this.f25576h = eVar;
            this.f25569a = viewGroup;
            Context context = viewGroup.getContext();
            this.f25581m = c6442nj.m23346a();
            View viewInflate = LayoutInflater.from(context).inflate(C5985R.layout.beizi_notification_window, (ViewGroup) null);
            this.f25570b = viewInflate;
            this.f25571c = (CustomRoundImageView) viewInflate.findViewById(C5985R.id.bz_notification_iv);
            this.f25572d = (TextView) this.f25570b.findViewById(C5985R.id.bz_notification_title_tv);
            this.f25573e = (TextView) this.f25570b.findViewById(C5985R.id.bz_notification_desc_tv);
            this.f25574f = (LinearLayout) this.f25570b.findViewById(C5985R.id.bz_notification_action_container_ll);
            this.f25575g = (TextView) this.f25570b.findViewById(C5985R.id.bz_notification_action_tv);
            m23519a(context, i, i2, c6442nj);
            String strM23363g = c6442nj.m23363g();
            this.f25584p = AbstractC6670vo.m25097a(context, 15.0f);
            if (TextUtils.isEmpty(strM23363g)) {
                CustomRoundImageView customRoundImageView = this.f25571c;
                if (customRoundImageView != null) {
                    customRoundImageView.setVisibility(8);
                }
            } else {
                int i3 = this.f25580l - (this.f25584p * 2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
                CustomRoundImageView customRoundImageView2 = this.f25571c;
                if (customRoundImageView2 != null) {
                    customRoundImageView2.setLayoutParams(layoutParams);
                    C6549rf.m24132a((Context) null).m24138a(strM23363g, new b(context));
                }
            }
            String strM23369l = c6442nj.m23369l();
            if (!TextUtils.isEmpty(strM23369l) && (textView2 = this.f25572d) != null) {
                textView2.setText(strM23369l);
            }
            String strM23359e = c6442nj.m23359e();
            if (!TextUtils.isEmpty(strM23359e) && (textView = this.f25573e) != null) {
                textView.setText(strM23359e);
            }
            String strM23353c = c6442nj.m23353c();
            if (TextUtils.isEmpty(strM23353c)) {
                LinearLayout linearLayout = this.f25574f;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                LinearLayout linearLayout2 = this.f25574f;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                    this.f25574f.setOnClickListener(new c(c6442nj.m23356d()));
                }
                TextView textView3 = this.f25575g;
                if (textView3 != null) {
                    AbstractC6798yn.m26179a(textView3, "#80000000", 0, null, (this.f25580l - (this.f25584p * 2)) / 2);
                    this.f25575g.setText(strM23353c);
                }
            }
            this.f25570b.setOnTouchListener(new d(c6442nj.m23368k()));
            int iM23367j = c6442nj.m23367j();
            Handler handler3 = this.f25586r;
            if (handler3 != null) {
                handler3.sendEmptyMessageDelayed(1001, iM23367j);
            }
            if (c6442nj.m23350b() > 0 && (handler2 = this.f25586r) != null) {
                handler2.sendEmptyMessageDelayed(1003, r5 + iM23367j);
            }
            if (c6442nj.m23361f() <= 0 || (handler = this.f25586r) == null) {
                return;
            }
            handler.sendEmptyMessageDelayed(1002, r5 + iM23367j);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23531b() {
        try {
            Handler handler = this.f25586r;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f25586r = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23532c() {
        try {
            AbstractC6191f7.m21176a(this.f25570b, this.f25582n, this.f25583o, this.f25581m, 300);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m23518a() {
        try {
            if (this.f25576h != null && !this.f25585q) {
                this.f25585q = true;
                View view = this.f25570b;
                if (view != null) {
                    if (view.getVisibility() != 8) {
                        m23532c();
                    }
                }
                this.f25576h.mo19102a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        } finally {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23519a(Context context, int i, int i2, C6442nj c6442nj) {
        if (context == null || c6442nj == null) {
            return;
        }
        try {
            C6205fl c6205flM23366i = c6442nj.m23366i();
            if (c6205flM23366i == null) {
                return;
            }
            String strM21220a = c6205flM23366i.m21220a();
            String strM21226d = c6205flM23366i.m21226d();
            String strM21228e = c6205flM23366i.m21228e();
            String strM21224c = c6205flM23366i.m21224c();
            if (TextUtils.isEmpty(strM21220a)) {
                strM21220a = "0";
            }
            if (TextUtils.isEmpty(strM21226d)) {
                strM21226d = "10%";
            }
            if (TextUtils.isEmpty(strM21228e) || "0".equals(strM21228e)) {
                strM21228e = "90%";
            }
            if (TextUtils.isEmpty(strM21224c) || "0".equals(strM21224c)) {
                strM21224c = "80";
            }
            if (strM21220a.endsWith("%")) {
                this.f25577i = (Integer.parseInt(strM21220a.substring(0, strM21220a.indexOf("%"))) * i) / 100;
            } else {
                this.f25577i = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21220a));
            }
            if (strM21226d.endsWith("%")) {
                this.f25578j = (Integer.parseInt(strM21226d.substring(0, strM21226d.indexOf("%"))) * i2) / 100;
            } else {
                this.f25578j = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21226d));
            }
            if (strM21228e.endsWith("%")) {
                this.f25579k = (Integer.parseInt(strM21228e.substring(0, strM21228e.indexOf("%"))) * i) / 100;
            } else {
                this.f25579k = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21228e));
            }
            if (strM21224c.endsWith("%")) {
                this.f25580l = (i2 * Integer.parseInt(strM21224c.substring(0, strM21224c.indexOf("%")))) / 100;
            } else {
                this.f25580l = AbstractC6670vo.m25097a(context, Integer.parseInt(strM21224c));
            }
            int iM25116j = AbstractC6670vo.m25116j(context);
            this.f25582n = iM25116j;
            if (this.f25579k > iM25116j) {
                this.f25579k = iM25116j;
            }
            int iM25113g = AbstractC6670vo.m25113g(context);
            this.f25583o = iM25113g;
            if (this.f25580l > iM25113g) {
                this.f25580l = iM25113g;
            }
            int i3 = this.f25577i;
            int i4 = this.f25579k;
            int i5 = i3 - (i4 / 2);
            this.f25577i = i5;
            if (i5 <= 0) {
                this.f25577i = (i - i4) / 2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
