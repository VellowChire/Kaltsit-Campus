package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6752x5;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BZVideoView;
import com.beizi.fusion.widget.CustomRoundImageView;

/* JADX INFO: renamed from: com.beizi.fusion.f4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6188f4 extends AbstractC6382m3 {

    /* JADX INFO: renamed from: d1 */
    private LinearLayout f23948d1;

    /* JADX INFO: renamed from: e1 */
    private LinearLayout f23949e1;

    /* JADX INFO: renamed from: f1 */
    private FrameLayout f23950f1;

    /* JADX INFO: renamed from: g1 */
    private CustomRoundImageView f23951g1;

    /* JADX INFO: renamed from: h1 */
    private TextView f23952h1;

    /* JADX INFO: renamed from: i1 */
    private TextView f23953i1;

    /* JADX INFO: renamed from: j1 */
    private TextView f23954j1;

    /* JADX INFO: renamed from: k1 */
    private ImageView f23955k1;

    /* JADX INFO: renamed from: com.beizi.fusion.f4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6752x5.b {
        public a() {
        }

        @Override // com.beizi.fusion.C6752x5.b
        /* JADX INFO: renamed from: a */
        public void mo20978a(String str) {
            try {
                C6188f4 c6188f4 = C6188f4.this;
                AbstractC6236go.m21587b(c6188f4.f25102U, c6188f4.f25138v0, Long.valueOf(System.currentTimeMillis()));
                C6188f4.this.f23737b.setComplain(str);
                C6188f4.this.m20822I0();
                C6188f4.this.m20866d0();
                C6188f4.this.m21152i1();
                if (C6188f4.this.f23739d != null && C6188f4.this.f23739d.m23277z() != 2) {
                    C6188f4.this.f23739d.m23243a(C6188f4.this.mo20402x(), C6188f4.this.f25116b0);
                }
                C6188f4.this.m20863c0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.f4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            C6188f4.this.f25129m0 = motionEvent.getX();
            C6188f4.this.f25130n0 = motionEvent.getY();
            C6188f4.this.f25131o0 = motionEvent.getRawX();
            C6188f4.this.f25132p0 = motionEvent.getRawY();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.f4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (!C6188f4.this.m22978W0()) {
                    C6188f4.this.m22987f1();
                    return;
                }
                C6188f4 c6188f4 = C6188f4.this;
                c6188f4.f25095N0 = false;
                C6188f4.this.m22983a(new String[]{String.valueOf(c6188f4.f25129m0), String.valueOf(C6188f4.this.f25130n0), String.valueOf(C6188f4.this.f25131o0), String.valueOf(C6188f4.this.f25132p0)}, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.f4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements BZVideoView.InterfaceC6710i {
        public e() {
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20980a(int i, int i2) {
            C6188f4.this.m22979a(i, i2);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: b */
        public void mo20981b() {
            C6188f4 c6188f4 = C6188f4.this;
            if (c6188f4.f25111Y0) {
                return;
            }
            c6188f4.f25111Y0 = true;
            c6188f4.mo20858b(0);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20979a() {
            C6188f4 c6188f4 = C6188f4.this;
            if (c6188f4.f25119c1) {
                return;
            }
            c6188f4.f25119c1 = true;
            c6188f4.mo20858b(100);
        }
    }

    public C6188f4(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, float f, float f2) {
        super(context, str, j, j2, buyerBean, forwardBean, abstractC6426n3, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public void m21148g1() {
        try {
            if (this.f25134r0 == null) {
                return;
            }
            LinearLayout linearLayout = new LinearLayout(this.f25102U);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this.f25102U, this.f25134r0.mo20618n());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this.f25102U, this.f25134r0.mo20576a());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            this.f25114a0.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 53));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            if (m22977V0()) {
                layoutParams2.setMargins(0, AbstractC6670vo.m25097a(this.f25102U, 16.0f), AbstractC6670vo.m25097a(this.f25102U, 40.0f), 0);
            } else {
                layoutParams2.setMargins(0, AbstractC6670vo.m25097a(this.f25102U, 16.0f), AbstractC6670vo.m25097a(this.f25102U, 16.0f), 0);
            }
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m21150h1() {
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi == null) {
                return;
            }
            C6549rf.m24132a((Context) null).m24138a(interfaceC6497pi.getImageUrl(), new b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public void m21152i1() {
        try {
            LinearLayout linearLayout = new LinearLayout(this.f25102U);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            ImageView imageView = new ImageView(this.f25102U);
            imageView.setImageResource(C5985R.drawable.beizi_icon_checkbox);
            imageView.setColorFilter(Color.parseColor("#000000"));
            linearLayout.addView(imageView);
            TextView textView = new TextView(this.f25102U);
            textView.setText("投诉成功，我们将重视您的反馈。");
            textView.setTextColor(Color.parseColor("#000000"));
            textView.setTextSize(2, 13.0f);
            textView.setGravity(17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 30, 0, 0);
            linearLayout.addView(textView, layoutParams);
            this.f25116b0.measure(0, 0);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f25116b0.getMeasuredWidth(), this.f25116b0.getMeasuredHeight());
            layoutParams2.gravity = 17;
            this.f25114a0.addView(linearLayout, layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public void m21154j1() {
        try {
            AdSpacesBean.ComplainBean complainBean = this.f25137u0;
            if (complainBean != null && complainBean.getOpen() == 1) {
                C6752x5 c6752x5 = new C6752x5();
                c6752x5.m25695a(this.f25102U, this.f25114a0, "2");
                c6752x5.m25696a(new a());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m21156k1() {
        View viewM24492a;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi == null || interfaceC6497pi.mo20620p() == null || (viewM24492a = AbstractC6580si.m24492a(this.f25102U, this.f25134r0)) == null) {
                return;
            }
            this.f23950f1.measure(0, 0);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((this.f23950f1.getMeasuredWidth() * 2) / 3, -2);
            layoutParams.gravity = 83;
            this.f23950f1.addView(viewM24492a, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX INFO: renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m21158l1() {
        float f;
        int iM25097a;
        try {
            if (TextUtils.isEmpty(this.f25105V0) || this.f25103U0 == null) {
                return;
            }
            String strMo20611g = this.f25134r0.mo20611g();
            boolean zMo20612h = this.f25134r0.mo20612h();
            this.f25103U0.setPlayProgressCallback(new e());
            this.f25103U0.initVideoResource(this.f25105V0, strMo20611g, zMo20612h);
            int measuredHeight = 0;
            this.f25103U0.setVisibility(0);
            int iM25097a2 = AbstractC6670vo.m25097a(this.f25102U, this.f25110Y - 16.0f);
            if (this.f25112Z > 0.0f) {
                LinearLayout linearLayout = this.f23949e1;
                if (linearLayout != null) {
                    linearLayout.measure(0, 0);
                    measuredHeight = this.f23949e1.getMeasuredHeight();
                }
                iM25097a = AbstractC6670vo.m25097a(this.f25102U, this.f25112Z - 16.0f);
                if (iM25097a > measuredHeight) {
                    iM25097a -= measuredHeight;
                }
            } else {
                InterfaceC6497pi interfaceC6497pi = this.f25134r0;
                if (interfaceC6497pi != null) {
                    int iMo20617m = interfaceC6497pi.mo20617m();
                    int iMo20619o = this.f25134r0.mo20619o();
                    if (iMo20617m <= 0 || iMo20619o <= 0) {
                        f = 1.7f;
                        iM25097a = (int) (iM25097a2 / f);
                    } else {
                        f = (float) ((((double) iMo20617m) * 1.0d) / ((double) iMo20619o));
                        if (f > 1.0f) {
                        }
                        iM25097a = (int) (iM25097a2 / f);
                    }
                }
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, iM25097a);
            FrameLayout frameLayout = this.f23950f1;
            if (frameLayout != null) {
                frameLayout.setLayoutParams(layoutParams);
                this.f23950f1.setBackgroundColor(Color.parseColor("#000000"));
            }
            m22981a((View) this.f25103U0);
            m21154j1();
            m21156k1();
            m21148g1();
            m22984a1();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6382m3
    /* JADX INFO: renamed from: c1 */
    public void mo20977c1() {
        try {
            if (this.f25134r0 == null) {
                m20842a(-991);
                return;
            }
            View viewInflate = LayoutInflater.from(this.f25102U).inflate(C5985R.layout.beizi_layout_native_top_picture_bottom_text_view, (ViewGroup) null);
            this.f25136t0 = viewInflate;
            this.f23948d1 = (LinearLayout) viewInflate.findViewById(C5985R.id.native_ad_tpbt_container_ll);
            this.f23950f1 = (FrameLayout) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_img_container_fl);
            this.f23951g1 = (CustomRoundImageView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_image_iv);
            this.f25103U0 = (BZVideoView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_video_iv);
            this.f23949e1 = (LinearLayout) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_content_ll);
            this.f23952h1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_title_tv);
            this.f23953i1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_subtitle_tv);
            this.f23954j1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_go_tv);
            this.f23955k1 = (ImageView) this.f25136t0.findViewById(C5985R.id.native_ad_tpbt_go_iv);
            int iM25097a = AbstractC6670vo.m25097a(this.f25102U, this.f25110Y);
            float f = this.f25112Z;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM25097a, f > 0.0f ? AbstractC6670vo.m25097a(this.f25102U, f) : -2);
            int iM25097a2 = AbstractC6670vo.m25097a(this.f25102U, 8.0f);
            LinearLayout linearLayout = this.f23948d1;
            if (linearLayout != null) {
                linearLayout.setPadding(iM25097a2, iM25097a2, iM25097a2, iM25097a2);
                this.f23948d1.setLayoutParams(layoutParams);
            }
            LinearLayout linearLayout2 = this.f23949e1;
            if (linearLayout2 != null) {
                linearLayout2.setPadding(0, AbstractC6670vo.m25097a(this.f25102U, 8.0f), 0, AbstractC6670vo.m25097a(this.f25102U, 8.0f));
            }
            String strMo20595b = this.f25134r0.mo20595b();
            if (this.f23952h1 != null && !TextUtils.isEmpty(strMo20595b)) {
                this.f23952h1.setText(strMo20595b);
            }
            String strMo20604d = this.f25134r0.mo20604d();
            if (this.f23953i1 != null && !TextUtils.isEmpty(strMo20604d)) {
                this.f23953i1.setText(strMo20604d);
            }
            TextView textView = this.f23954j1;
            if (textView != null) {
                textView.setBackground(this.f25102U.getDrawable(C5985R.drawable.beizi_bg_operate_button));
            }
            if (this.f23955k1 != null) {
                this.f23955k1.setLayoutParams(new RelativeLayout.LayoutParams(AbstractC6670vo.m25097a(this.f25102U, 63.0f), AbstractC6670vo.m25097a(this.f25102U, 24.0f)));
                this.f23955k1.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            m22982a(this.f23954j1, this.f23955k1);
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi != null) {
                String strMo20621q = interfaceC6497pi.mo20621q();
                this.f25105V0 = strMo20621q;
                if (TextUtils.isEmpty(strMo20621q)) {
                    m21150h1();
                } else {
                    m21158l1();
                }
            }
            m22985d1();
            m22986e1();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6382m3
    /* JADX INFO: renamed from: a */
    public void mo20976a(InterfaceC6497pi interfaceC6497pi) {
        try {
            ImageView imageView = new ImageView(this.f25102U);
            int iM25097a = AbstractC6670vo.m25097a(this.f25102U, 24.0f) + 42;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM25097a, iM25097a);
            int iM25097a2 = AbstractC6670vo.m25097a(this.f25102U, 16.0f);
            int iM25097a3 = AbstractC6670vo.m25097a(this.f25102U, 8.0f);
            imageView.setPadding(iM25097a3, iM25097a2, iM25097a2, iM25097a3);
            imageView.setLayoutParams(layoutParams);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setVisibility(0);
            imageView.setImageResource(C5985R.drawable.beizi_close_two);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM25097a, iM25097a);
            layoutParams2.gravity = 5;
            this.f25114a0.addView(imageView, layoutParams2);
            imageView.setOnTouchListener(new c());
            imageView.setOnClickListener(new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.f4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {
        public b() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            int measuredHeight;
            if (bitmap != null) {
                try {
                    if (C6188f4.this.f25102U == null) {
                        return;
                    }
                    Log.d("BeiZis", "showBeiZiNativeAd onBitmapLoaded width:" + bitmap.getWidth() + ";height:" + bitmap.getHeight());
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    float f = (float) ((((double) width) * 1.0d) / ((double) height));
                    C6188f4 c6188f4 = C6188f4.this;
                    int iM25097a = AbstractC6670vo.m25097a(c6188f4.f25102U, c6188f4.f25110Y - 16.0f);
                    int i = (int) (iM25097a / f);
                    C6188f4 c6188f42 = C6188f4.this;
                    if (c6188f42.f25112Z > 0.0f) {
                        if (c6188f42.f23949e1 != null) {
                            C6188f4.this.f23949e1.measure(0, 0);
                            measuredHeight = C6188f4.this.f23949e1.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        C6188f4 c6188f43 = C6188f4.this;
                        int iM25097a2 = AbstractC6670vo.m25097a(c6188f43.f25102U, c6188f43.f25112Z - 16.0f);
                        if (iM25097a2 > measuredHeight) {
                            i = iM25097a2 - measuredHeight;
                        }
                    }
                    C6188f4 c6188f44 = C6188f4.this;
                    c6188f44.f25082A0 = iM25097a;
                    c6188f44.f25083B0 = i;
                    if (i < 0) {
                        c6188f44.f25083B0 = height;
                    }
                    if (c6188f44.f23951g1 != null) {
                        C6188f4.this.f23951g1.setVisibility(0);
                        ViewGroup.LayoutParams layoutParams = C6188f4.this.f23951g1.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iM25097a;
                            layoutParams.height = i;
                            C6188f4.this.f23951g1.setLayoutParams(layoutParams);
                        }
                    }
                    if (C6188f4.this.f23951g1 != null) {
                        C6188f4.this.f23951g1.setRectRadius(AbstractC6670vo.m25097a(C6188f4.this.f25102U, 4.0f));
                        C6188f4 c6188f45 = C6188f4.this;
                        c6188f45.m22980a(iM25097a, i, f, bitmap, c6188f45.f23951g1);
                        C6188f4.this.f23951g1.setImageBitmap(bitmap);
                    }
                    C6188f4 c6188f46 = C6188f4.this;
                    c6188f46.m22981a(c6188f46.f23951g1);
                    C6188f4.this.m21154j1();
                    C6188f4.this.m21156k1();
                    C6188f4.this.m21148g1();
                    C6188f4.this.m22984a1();
                } catch (Exception e) {
                    e.printStackTrace();
                    C6188f4.this.m20854a("sdk custom error ".concat("onBitmapLoadFailed"), 99991);
                }
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            Log.d("BeiZis", "showBeiZiNativeAd onBitmapLoadFailed");
            C6188f4.this.m20854a("sdk custom error ".concat("onBitmapLoadFailed"), 99991);
        }
    }
}
