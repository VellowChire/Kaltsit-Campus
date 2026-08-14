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

/* JADX INFO: renamed from: com.beizi.fusion.e4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6159e4 extends AbstractC6382m3 {

    /* JADX INFO: renamed from: d1 */
    private RelativeLayout f23793d1;

    /* JADX INFO: renamed from: e1 */
    private TextView f23794e1;

    /* JADX INFO: renamed from: f1 */
    private TextView f23795f1;

    /* JADX INFO: renamed from: g1 */
    private TextView f23796g1;

    /* JADX INFO: renamed from: h1 */
    private ImageView f23797h1;

    /* JADX INFO: renamed from: i1 */
    private ImageView f23798i1;

    /* JADX INFO: renamed from: j1 */
    private CustomRoundImageView f23799j1;

    /* JADX INFO: renamed from: k1 */
    private RelativeLayout f23800k1;

    /* JADX INFO: renamed from: com.beizi.fusion.e4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6752x5.b {
        public a() {
        }

        @Override // com.beizi.fusion.C6752x5.b
        /* JADX INFO: renamed from: a */
        public void mo20978a(String str) {
            try {
                C6159e4 c6159e4 = C6159e4.this;
                AbstractC6236go.m21587b(c6159e4.f25102U, c6159e4.f25138v0, Long.valueOf(System.currentTimeMillis()));
                C6159e4.this.f23737b.setComplain(str);
                C6159e4.this.m20822I0();
                C6159e4.this.m20866d0();
                C6159e4.this.m20969i1();
                if (C6159e4.this.f23739d != null && C6159e4.this.f23739d.m23277z() != 2) {
                    C6159e4.this.f23739d.m23243a(C6159e4.this.mo20402x(), C6159e4.this.f25116b0);
                }
                C6159e4.this.m20863c0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            C6159e4.this.f25129m0 = motionEvent.getX();
            C6159e4.this.f25130n0 = motionEvent.getY();
            C6159e4.this.f25131o0 = motionEvent.getRawX();
            C6159e4.this.f25132p0 = motionEvent.getRawY();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (!C6159e4.this.m22978W0()) {
                    C6159e4.this.m22987f1();
                    return;
                }
                C6159e4 c6159e4 = C6159e4.this;
                c6159e4.f25095N0 = false;
                C6159e4.this.m22983a(new String[]{String.valueOf(c6159e4.f25129m0), String.valueOf(C6159e4.this.f25130n0), String.valueOf(C6159e4.this.f25131o0), String.valueOf(C6159e4.this.f25132p0)}, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements BZVideoView.InterfaceC6710i {
        public e() {
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20980a(int i, int i2) {
            C6159e4.this.m22979a(i, i2);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: b */
        public void mo20981b() {
            C6159e4 c6159e4 = C6159e4.this;
            if (c6159e4.f25111Y0) {
                return;
            }
            c6159e4.f25111Y0 = true;
            c6159e4.mo20858b(0);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20979a() {
            C6159e4 c6159e4 = C6159e4.this;
            if (c6159e4.f25119c1) {
                return;
            }
            c6159e4.f25119c1 = true;
            c6159e4.mo20858b(100);
        }
    }

    public C6159e4(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, float f, float f2) {
        super(context, str, j, j2, buyerBean, forwardBean, abstractC6426n3, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public void m20965g1() {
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
            this.f25114a0.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.setMargins(0, 0, 15, 15);
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m20967h1() {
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
    public void m20969i1() {
        try {
            LinearLayout linearLayout = new LinearLayout(this.f25102U);
            linearLayout.setOrientation(0);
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(20, 0, 0, 0);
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
    public void m20971j1() {
        try {
            AdSpacesBean.ComplainBean complainBean = this.f25137u0;
            if (complainBean != null && complainBean.getOpen() == 1) {
                C6752x5 c6752x5 = new C6752x5();
                c6752x5.m25695a(this.f25102U, this.f25114a0, "3");
                c6752x5.m25696a(new a());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m20973k1() {
        View viewM24492a;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi == null || interfaceC6497pi.mo20620p() == null || (viewM24492a = AbstractC6580si.m24492a(this.f25102U, this.f25134r0)) == null) {
                return;
            }
            this.f25114a0.measure(0, 0);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((this.f25114a0.getMeasuredWidth() * 2) / 3, -2);
            layoutParams.gravity = 83;
            this.f25114a0.addView(viewM24492a, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX INFO: renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20975l1() {
        int iM25097a;
        try {
            if (TextUtils.isEmpty(this.f25105V0) || this.f25103U0 == null) {
                return;
            }
            String strMo20611g = this.f25134r0.mo20611g();
            boolean zMo20612h = this.f25134r0.mo20612h();
            this.f25103U0.setPlayProgressCallback(new e());
            this.f25103U0.initVideoResource(this.f25105V0, strMo20611g, zMo20612h);
            this.f25103U0.setVisibility(0);
            int iM25097a2 = (int) (((double) AbstractC6670vo.m25097a(this.f25102U, this.f25110Y)) * 0.285d);
            float f = this.f25112Z;
            if (f > 0.0f) {
                iM25097a = AbstractC6670vo.m25097a(this.f25102U, f - 20.0f);
            } else {
                InterfaceC6497pi interfaceC6497pi = this.f25134r0;
                if (interfaceC6497pi != null) {
                    float fMo20617m = (float) ((((double) interfaceC6497pi.mo20617m()) * 1.0d) / ((double) this.f25134r0.mo20619o()));
                    if (fMo20617m <= 1.0f) {
                        fMo20617m = 1.7f;
                    }
                    iM25097a = ((int) (iM25097a2 / fMo20617m)) - AbstractC6670vo.m25097a(this.f25102U, 20.0f);
                }
            }
            ViewGroup.LayoutParams layoutParams = this.f25103U0.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iM25097a2;
                layoutParams.height = iM25097a;
                this.f25103U0.setLayoutParams(layoutParams);
            }
            RelativeLayout relativeLayout = this.f23800k1;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(Color.parseColor("#000000"));
            }
            m22981a((View) this.f25103U0);
            m20971j1();
            m20973k1();
            m20965g1();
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
            View viewInflate = LayoutInflater.from(this.f25102U).inflate(C5985R.layout.beizi_layout_native_left_text_right_picture_view, (ViewGroup) null);
            this.f25136t0 = viewInflate;
            this.f23793d1 = (RelativeLayout) viewInflate.findViewById(C5985R.id.native_ad_ltrg_content_rl);
            LinearLayout linearLayout = (LinearLayout) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_title_ll);
            this.f23794e1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_title_tv);
            RelativeLayout relativeLayout = (RelativeLayout) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_subtitle_rl);
            this.f23795f1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_subtitle_tv);
            this.f23796g1 = (TextView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_go_tv);
            this.f23797h1 = (ImageView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_go_iv);
            this.f23800k1 = (RelativeLayout) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_image_rl);
            this.f23799j1 = (CustomRoundImageView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_image_iv);
            this.f25103U0 = (BZVideoView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_video_iv);
            this.f23798i1 = (ImageView) this.f25136t0.findViewById(C5985R.id.native_ad_ltrg_ad_text_iv);
            RelativeLayout relativeLayout2 = this.f23793d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setPadding(0, AbstractC6670vo.m25097a(this.f25102U, 10.0f), AbstractC6670vo.m25097a(this.f25102U, 10.0f), 0);
            }
            if (linearLayout != null) {
                linearLayout.setPadding(AbstractC6670vo.m25097a(this.f25102U, 20.0f), AbstractC6670vo.m25097a(this.f25102U, 8.0f), AbstractC6670vo.m25097a(this.f25102U, 11.0f), 0);
            }
            String strMo20595b = this.f25134r0.mo20595b();
            if (this.f23794e1 != null && !TextUtils.isEmpty(strMo20595b)) {
                this.f23794e1.setText(strMo20595b);
            }
            if (relativeLayout != null) {
                relativeLayout.setPadding(0, AbstractC6670vo.m25097a(this.f25102U, 5.0f), 0, 0);
            }
            String strMo20604d = this.f25134r0.mo20604d();
            if (this.f23795f1 != null && !TextUtils.isEmpty(strMo20604d)) {
                this.f23795f1.setText(strMo20604d);
            }
            ImageView imageView = this.f23798i1;
            if (imageView != null) {
                imageView.setPadding(0, AbstractC6670vo.m25097a(this.f25102U, 10.0f), 0, 0);
            }
            TextView textView = this.f23796g1;
            if (textView != null) {
                AbstractC6798yn.m26179a(textView, "#71A0FF", 0, null, AbstractC6670vo.m25097a(this.f25102U, 10.0f));
            }
            m22982a(this.f23796g1, this.f23797h1);
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi != null) {
                String strMo20621q = interfaceC6497pi.mo20621q();
                this.f25105V0 = strMo20621q;
                if (TextUtils.isEmpty(strMo20621q)) {
                    m20967h1();
                } else {
                    m20975l1();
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
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(65, 65);
            imageView.setPadding(15, 8, 8, 15);
            imageView.setLayoutParams(layoutParams);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setVisibility(0);
            imageView.setImageResource(C5985R.drawable.beizi_close);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(65, 65);
            layoutParams2.gravity = 5;
            this.f25114a0.addView(imageView, layoutParams2);
            imageView.setOnTouchListener(new c());
            imageView.setOnClickListener(new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {
        public b() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            if (bitmap != null) {
                try {
                    if (C6159e4.this.f25102U == null) {
                        return;
                    }
                    Log.d("BeiZis", "showBeiZiUnifiedCustomAd onBitmapLoaded width:" + bitmap.getWidth() + ";height:" + bitmap.getHeight());
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    float f = (float) ((((double) width) * 1.0d) / ((double) height));
                    C6159e4 c6159e4 = C6159e4.this;
                    int iM25097a = (int) (((double) AbstractC6670vo.m25097a(c6159e4.f25102U, c6159e4.f25110Y)) * 0.285d);
                    C6159e4 c6159e42 = C6159e4.this;
                    float f2 = c6159e42.f25112Z;
                    int iM25097a2 = f2 > 0.0f ? AbstractC6670vo.m25097a(c6159e42.f25102U, f2) - AbstractC6670vo.m25097a(C6159e4.this.f25102U, 20.0f) : (int) (iM25097a / f);
                    C6159e4 c6159e43 = C6159e4.this;
                    c6159e43.f25082A0 = iM25097a;
                    c6159e43.f25083B0 = iM25097a2;
                    if (iM25097a2 < 0) {
                        c6159e43.f25083B0 = height;
                    }
                    if (c6159e43.f23799j1 != null) {
                        C6159e4.this.f23799j1.setVisibility(0);
                        ViewGroup.LayoutParams layoutParams = C6159e4.this.f23799j1.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iM25097a;
                            layoutParams.height = iM25097a2;
                            C6159e4.this.f23799j1.setLayoutParams(layoutParams);
                        }
                    }
                    if (C6159e4.this.f23799j1 != null) {
                        C6159e4.this.f23799j1.setRectRadius(AbstractC6670vo.m25097a(C6159e4.this.f25102U, 8.0f));
                        C6159e4 c6159e44 = C6159e4.this;
                        c6159e44.m22980a(iM25097a, iM25097a2, f, bitmap, c6159e44.f23799j1);
                        C6159e4.this.f23799j1.setImageBitmap(bitmap);
                    }
                    C6159e4 c6159e45 = C6159e4.this;
                    c6159e45.m22981a(c6159e45.f23799j1);
                    C6159e4.this.m20971j1();
                    C6159e4.this.m20973k1();
                    C6159e4.this.m20965g1();
                    C6159e4.this.m22984a1();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onBitmapLoadFailed");
            C6159e4.this.m20854a("sdk custom error ".concat("onBitmapLoadFailed"), 99991);
        }
    }
}
