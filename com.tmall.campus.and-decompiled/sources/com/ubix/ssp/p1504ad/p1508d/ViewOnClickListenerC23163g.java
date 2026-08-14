package com.ubix.ssp.p1504ad.p1508d;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.nativee.UBiXVideoInteractionListener;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.C23358d;
import com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.util.HashMap;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.g */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23163g extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private C23358d f71837a;

    /* JADX INFO: renamed from: b */
    private C23200e f71838b;

    /* JADX INFO: renamed from: c */
    private ImageView f71839c;

    /* JADX INFO: renamed from: d */
    private ImageView f71840d;

    /* JADX INFO: renamed from: e */
    private long f71841e;

    /* JADX INFO: renamed from: f */
    private long f71842f;

    /* JADX INFO: renamed from: g */
    private boolean f71843g;

    /* JADX INFO: renamed from: h */
    private UBiXVideoInteractionListener f71844h;

    /* JADX INFO: renamed from: i */
    private boolean f71845i;

    /* JADX INFO: renamed from: j */
    private double f71846j;

    /* JADX INFO: renamed from: k */
    private boolean f71847k;

    /* JADX INFO: renamed from: l */
    private boolean f71848l;

    /* JADX INFO: renamed from: m */
    private Rect f71849m;

    /* JADX INFO: renamed from: n */
    private Rect f71850n;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.d.g$a */
    public class a implements InterfaceC23420j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23417g f71851a;

        public a(C23417g c23417g) {
            this.f71851a = c23417g;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78860a(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78861a(int i, int i2) {
            AdError adErrorM80318f = C23353a.m80318f(3, "缓冲超时");
            C23417g c23417g = this.f71851a;
            if (c23417g != null) {
                c23417g.mo80546a(i, adErrorM80318f);
            }
            if (ViewOnClickListenerC23163g.this.f71844h != null) {
                ViewOnClickListenerC23163g.this.f71844h.onVideoError(adErrorM80318f);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78862a(int i, long j, long j2) {
            ViewOnClickListenerC23163g.this.f71841e = j2;
            ViewOnClickListenerC23163g.this.f71842f = j;
            if (ViewOnClickListenerC23163g.this.f71843g) {
                C23417g c23417g = this.f71851a;
                if (c23417g != null) {
                    c23417g.mo80545a(i, j, j2);
                }
                if (ViewOnClickListenerC23163g.this.f71844h != null) {
                    ViewOnClickListenerC23163g.this.f71844h.onVideoProgressUpdate(j, j2);
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78863a(int i, Bundle bundle) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78845a(int i, View view) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            C23329t.m80216b("view=" + view);
            C23417g c23417g = this.f71851a;
            if (c23417g != null) {
                c23417g.mo78846a(i, ViewOnClickListenerC23163g.this, map);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: b */
        public void mo78850b(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: b */
        public void mo78864b(int i, int i2) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: c */
        public void mo78865c(int i) {
            RelativeLayout relativeLayout = (RelativeLayout) ViewOnClickListenerC23163g.this.findViewById(2020001);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            if (ViewOnClickListenerC23163g.this.f71838b != null) {
                ViewOnClickListenerC23163g.this.f71838b.setVisibility(0);
            }
            C23417g c23417g = this.f71851a;
            if (c23417g != null) {
                c23417g.mo80547c(i);
            }
            if (ViewOnClickListenerC23163g.this.f71844h != null) {
                ViewOnClickListenerC23163g.this.f71844h.onVideoComplete();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: e */
        public void mo78852e(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: f */
        public void mo78853f(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: g */
        public void mo78866g(int i) {
            if (ViewOnClickListenerC23163g.this.f71843g) {
                C23417g c23417g = this.f71851a;
                if (c23417g != null) {
                    c23417g.mo80548g(i);
                }
                if (ViewOnClickListenerC23163g.this.f71844h != null) {
                    ViewOnClickListenerC23163g.this.f71844h.onVideoPause();
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: h */
        public void mo78867h(int i) {
            if (ViewOnClickListenerC23163g.this.f71839c != null) {
                ViewOnClickListenerC23163g.this.f71839c.setVisibility(8);
            }
            if (ViewOnClickListenerC23163g.this.f71838b != null) {
                ViewOnClickListenerC23163g.this.f71838b.setVisibility(8);
            }
            if (ViewOnClickListenerC23163g.this.f71840d != null) {
                ViewOnClickListenerC23163g.this.f71840d.setVisibility(0);
            }
            if (ViewOnClickListenerC23163g.this.f71848l) {
                ViewOnClickListenerC23163g.this.f71848l = false;
                ViewOnClickListenerC23163g viewOnClickListenerC23163g = ViewOnClickListenerC23163g.this;
                viewOnClickListenerC23163g.setVideoMute(viewOnClickListenerC23163g.f71847k);
            }
            ViewOnClickListenerC23163g.this.f71843g = true;
            C23417g c23417g = this.f71851a;
            if (c23417g != null) {
                c23417g.mo80549h(i);
            }
            if (ViewOnClickListenerC23163g.this.f71844h != null) {
                ViewOnClickListenerC23163g.this.f71844h.onVideoStart();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: i */
        public void mo78854i(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: j */
        public void mo78868j(int i) {
            if (ViewOnClickListenerC23163g.this.f71843g) {
                C23417g c23417g = this.f71851a;
                if (c23417g != null) {
                    c23417g.mo80550j(i);
                }
                if (ViewOnClickListenerC23163g.this.f71844h != null) {
                    ViewOnClickListenerC23163g.this.f71844h.onVideoResume();
                }
            }
        }
    }

    public ViewOnClickListenerC23163g(Context context, Bundle bundle) {
        super(context);
        this.f71841e = 0L;
        this.f71842f = 0L;
        this.f71843g = false;
        this.f71845i = true;
        this.f71846j = 4.0d;
        this.f71847k = true;
        this.f71848l = true;
        this.f71849m = new Rect();
        this.f71850n = new Rect();
        this.f71846j = C23326q.m80161a().m80168a(context);
        int i = 2;
        int i2 = bundle.getInt("AUTO_PLAY", 2);
        this.f71845i = bundle.getBoolean("DO_NOT_RESTRICT_SIZE", false);
        int i3 = bundle.getInt("VIDEO_RENDER_TYPE", 0);
        boolean z = i2 != 3 && (i2 != 2 ? i2 == 1 : C23312c.m80020i(getContext().getApplicationContext()));
        if (i3 != 0) {
            i = i3;
        } else if (!C23158b.f71782a.isUseTextureView()) {
            i = 1;
        }
        this.f71837a = new C23358d(context, z, i);
        this.f71840d = new ImageView(context);
        this.f71838b = new C23200e(context);
        this.f71839c = new ImageView(context);
        this.f71838b.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f71837a.setId(200015);
        this.f71838b.setId(200024);
        this.f71839c.setId(2000017);
        this.f71840d.setId(ErrorInfo.Code.WM_200019);
        this.f71839c.setBackground(C23180l.m79245a("ubix/ic_auto_play.webp"));
        this.f71847k = !bundle.getBoolean("AUTO_MUTE", true);
        this.f71840d.setOnClickListener(this);
        this.f71840d.setVisibility(4);
        addView(this.f71837a);
        addView(this.f71838b);
        addView(this.f71839c);
        addView(this.f71840d);
        String string = bundle.getString("BUTTON_TEXT", bundle.getBoolean("IS_DOWNLOAD", false) ? "立即下载" : "查看详情");
        addView(m78982a(TextUtils.isEmpty(string) ? "查看详情" : string, bundle.getInt("TEXT_SIZE", 10)));
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m78982a(String str, int i) {
        double dM80168a = C23326q.m80161a().m80168a(getContext());
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2020001);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(getContext());
        textView.setId(2000016);
        textView.setGravity(17);
        textView.setTextSize(i);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setText(str);
        int i2 = (int) (dM80168a * 6.0d);
        textView.setPadding(i2, i2, i2, i2);
        textView.setBackgroundColor(-12542209);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.setBackgroundColor(Color.parseColor("#99000000"));
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public void m78983a() {
        removeAllViews();
    }

    /* JADX INFO: renamed from: a */
    public void m78984a(String str, C23417g c23417g) {
        C23358d c23358d = this.f71837a;
        if (c23358d != null) {
            c23358d.m80360a(str, "", 1);
            this.f71837a.setVideoImageDisplayType(4);
            this.f71841e = this.f71837a.getDuration();
            this.f71837a.setVideoViewListener(new a(c23417g));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m78985b() {
        if (this.f71837a != null) {
            setAutoPlay(true);
            this.f71837a.m80343a(1);
            this.f71837a.m80364j();
        }
    }

    public ImageView getCoverImage() {
        return this.f71838b;
    }

    public long getCurrentDuration() {
        return this.f71842f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != 200019) {
            return;
        }
        this.f71840d.setImageDrawable(C23180l.m79245a(!this.f71837a.f73168t ? "ubix/ic_volume_off.webp" : "ubix/ic_volume_on.webp"));
        setVideoMute(!this.f71837a.f73168t);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int height = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            switch (childAt.getId()) {
                case DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL /* 200001 */:
                    measuredHeight = childAt.getMeasuredHeight();
                    break;
                case 200015:
                case 200024:
                case 2020001:
                    childAt.layout(i, i2, i3, i4);
                    continue;
                    break;
                case ErrorInfo.Code.WM_200019 /* 200019 */:
                    int iMin = Math.min(i3 - i, i4 - i2);
                    View viewFindViewById = findViewById(2030001);
                    View viewFindViewById2 = findViewById(ErrorInfo.Code.WM_200025);
                    int iMax = (int) Math.max(i3 / 14, this.f71846j * 24.0d);
                    if (viewFindViewById != null) {
                        if (viewFindViewById2 != null) {
                            height = viewFindViewById2.getHeight();
                        }
                        int i6 = i3 - (iMin / 16);
                        childAt.layout(i6 - iMax, viewFindViewById.getTop() - height, i6, viewFindViewById.getBottom() - height);
                        continue;
                    } else {
                        int i7 = iMin / 16;
                        int i8 = i3 - i7;
                        int i9 = (i4 - i7) - (iMin / 28);
                        childAt.layout(i8 - iMax, i9 - iMax, i8, i9);
                    }
                    break;
                case ErrorInfo.Code.WM_200025 /* 200025 */:
                    measuredHeight = C23326q.m80163b(8.0f);
                    break;
                case 2000017:
                    int iMin2 = Math.min(i3 - i, i4 - i2) / 5;
                    childAt.layout((i3 - iMin2) / 2, (i4 - iMin2) / 2, (i3 + iMin2) / 2, (iMin2 + i4) / 2);
                    continue;
                    break;
                case 2050001:
                    View viewFindViewById3 = findViewById(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
                    View viewFindViewById4 = findViewById(ErrorInfo.Code.WM_200025);
                    if (viewFindViewById3 != null) {
                        childAt.layout(i, viewFindViewById3.getTop() - childAt.getMeasuredHeight(), i3, viewFindViewById3.getTop());
                        continue;
                    } else {
                        if (viewFindViewById4 != null) {
                            height = viewFindViewById4.getHeight();
                        }
                        childAt.layout(i, (i4 - childAt.getMeasuredHeight()) - height, i3, i4 - height);
                    }
                    break;
                default:
                    break;
            }
            childAt.layout(i, i4 - measuredHeight, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.f71845i && View.MeasureSpec.getMode(i2) == 0) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), (View.MeasureSpec.getSize(i) * 9) / 16);
            C23358d c23358d = this.f71837a;
            if (c23358d == null || c23358d.getLayoutParams() == null) {
                return;
            }
            this.f71837a.getLayoutParams().width = -1;
            this.f71837a.getLayoutParams().height = (View.MeasureSpec.getSize(i) * 9) / 16;
        }
    }

    public void setAutoPlay(boolean z) {
        C23358d c23358d = this.f71837a;
        if (c23358d != null) {
            c23358d.setAutoPlay(z);
            if (z) {
                this.f71837a.m80364j();
            }
        }
    }

    public void setListener(UBiXVideoInteractionListener uBiXVideoInteractionListener) {
        this.f71844h = uBiXVideoInteractionListener;
    }

    public void setVideoMute(boolean z) {
        C23358d c23358d = this.f71837a;
        if (c23358d != null) {
            c23358d.setMute(z);
        }
        ImageView imageView = this.f71840d;
        if (imageView != null) {
            imageView.setImageDrawable(C23180l.m79245a(z ? "ubix/ic_volume_off.webp" : "ubix/ic_volume_on.webp"));
        }
    }
}
