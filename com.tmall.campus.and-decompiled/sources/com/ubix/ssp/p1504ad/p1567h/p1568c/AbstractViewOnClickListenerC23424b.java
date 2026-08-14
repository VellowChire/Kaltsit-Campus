package com.ubix.ssp.p1504ad.p1567h.p1568c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23174f;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1555w.C23361g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23415e;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC23424b extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    protected int f73331a;

    /* JADX INFO: renamed from: b */
    protected int f73332b;

    /* JADX INFO: renamed from: c */
    protected int f73333c;

    /* JADX INFO: renamed from: d */
    protected int f73334d;

    /* JADX INFO: renamed from: e */
    protected int f73335e;

    /* JADX INFO: renamed from: f */
    protected int f73336f;

    /* JADX INFO: renamed from: g */
    protected int f73337g;

    /* JADX INFO: renamed from: h */
    private int f73338h;

    /* JADX INFO: renamed from: i */
    protected HashMap<String, Integer> f73339i;

    /* JADX INFO: renamed from: j */
    protected int f73340j;

    /* JADX INFO: renamed from: k */
    protected int f73341k;

    /* JADX INFO: renamed from: l */
    protected HashMap<String, String> f73342l;

    /* JADX INFO: renamed from: m */
    protected int f73343m;

    /* JADX INFO: renamed from: n */
    protected String f73344n;

    /* JADX INFO: renamed from: o */
    protected double f73345o;

    /* JADX INFO: renamed from: p */
    private boolean f73346p;

    /* JADX INFO: renamed from: q */
    protected InterfaceC23415e f73347q;

    /* JADX INFO: renamed from: r */
    protected int f73348r;

    /* JADX INFO: renamed from: s */
    protected boolean f73349s;

    /* JADX INFO: renamed from: t */
    protected int f73350t;

    /* JADX INFO: renamed from: u */
    protected int f73351u;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.b$a */
    public class a implements InterfaceC23420j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f73352a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23361g f73353b;

        public a(String str, C23361g c23361g) {
            this.f73352a = str;
            this.f73353b = c23361g;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78860a(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78861a(int i, int i2) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78862a(int i, long j, long j2) {
            InterfaceC23415e interfaceC23415e = AbstractViewOnClickListenerC23424b.this.f73347q;
            if (interfaceC23415e != null) {
                interfaceC23415e.mo80543a(i, j, j2);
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
            AbstractViewOnClickListenerC23424b abstractViewOnClickListenerC23424b = AbstractViewOnClickListenerC23424b.this;
            InterfaceC23415e interfaceC23415e = abstractViewOnClickListenerC23424b.f73347q;
            if (interfaceC23415e != null) {
                interfaceC23415e.mo78846a(i, view, abstractViewOnClickListenerC23424b.f73342l);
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
            if (this.f73352a == null || AbstractViewOnClickListenerC23424b.this.findViewById(400004) == null) {
                return;
            }
            try {
                if (AbstractViewOnClickListenerC23424b.this.findViewById(400009) != null) {
                    AbstractViewOnClickListenerC23424b.this.findViewById(400009).setVisibility(4);
                }
                this.f73353b.setVisibility(4);
                AbstractViewOnClickListenerC23424b.this.findViewById(400004).setVisibility(0);
            } catch (Exception unused) {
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
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: h */
        public void mo78867h(int i) {
            if (this.f73352a == null || AbstractViewOnClickListenerC23424b.this.findViewById(400004) == null) {
                return;
            }
            try {
                AbstractViewOnClickListenerC23424b abstractViewOnClickListenerC23424b = AbstractViewOnClickListenerC23424b.this;
                if (abstractViewOnClickListenerC23424b.f73343m == 6014 && abstractViewOnClickListenerC23424b.findViewById(400009) != null) {
                    AbstractViewOnClickListenerC23424b.this.findViewById(400009).setBackgroundColor(-16777216);
                }
                AbstractViewOnClickListenerC23424b.this.findViewById(400004).setVisibility(8);
            } catch (Exception unused) {
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: i */
        public void mo78854i(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: j */
        public void mo78868j(int i) {
        }
    }

    public AbstractViewOnClickListenerC23424b(Context context, Bundle bundle) {
        super(context);
        this.f73336f = 0;
        this.f73338h = 0;
        this.f73340j = 4;
        this.f73341k = 0;
        this.f73344n = "";
        this.f73348r = 0;
        this.f73349s = false;
        this.f73350t = 0;
        this.f73351u = 5;
        this.f73348r = bundle.getInt("RENDER_MODE", 0);
        this.f73345o = C23326q.m80161a().m80168a(context);
        this.f73343m = bundle.getInt("TEMPLATE_ID");
        this.f73340j = (int) (this.f73340j * C23326q.m80161a().m80168a(context));
        this.f73341k = bundle.getInt("AD_INDEX");
        this.f73344n = bundle.getString("AD_SOURCE");
        this.f73339i = (HashMap) bundle.getSerializable("SIZE_MAP");
        this.f73342l = (HashMap) bundle.getSerializable("CLICK_MAP");
        this.f73349s = bundle.getBoolean("SUPPORT_FEED_BACK");
        this.f73331a = this.f73339i.get("instlWidth").intValue();
        this.f73332b = this.f73339i.get("instlHeight").intValue();
        this.f73333c = this.f73339i.get("drawingWidth").intValue();
        this.f73334d = this.f73339i.get("drawingHeight").intValue();
        this.f73350t = bundle.getInt("SKIP_VIEW_STYLE", 0);
        this.f73351u = bundle.getInt("SKIP_COUNT_TIME", 5);
        m80615a(bundle.getBoolean("IS_DOWNLOAD"), bundle.getInt("VIDEO_RENDER_TYPE", 0));
    }

    /* JADX INFO: renamed from: a */
    public static AbstractViewOnClickListenerC23424b m80614a(Context context, Bundle bundle) {
        int i = bundle.getInt("TEMPLATE_ID");
        switch (i) {
            case 6001:
            case 6002:
                return new C23423a(context, bundle);
            case 6003:
                return bundle.getInt("AD_WIDTH") >= bundle.getInt("AD_HEIGHT") ? new C23427e(context, bundle) : new C23423a(context, bundle);
            case 6004:
                return new C23425c(context, bundle);
            default:
                switch (i) {
                    case 6012:
                        return new C23429g(context, bundle);
                    case 6013:
                        return bundle.getInt("AD_WIDTH") >= bundle.getInt("AD_HEIGHT") ? new C23428f(context, bundle) : new C23429g(context, bundle);
                    case 6014:
                        return new C23426d(context, bundle);
                    default:
                        return null;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m80615a(boolean z, int i) {
        ViewGroup.LayoutParams layoutParams;
        View view;
        RelativeLayout relativeLayout;
        RelativeLayout.LayoutParams layoutParams2;
        int i2;
        C23361g c23361g;
        View imageView;
        int i3;
        removeAllViews();
        TextView textView = new TextView(getContext());
        View imageView2 = new ImageView(getContext());
        View imageView3 = new ImageView(getContext());
        View frameLayout = new FrameLayout(getContext());
        frameLayout.setId(400005);
        C23200e c23200e = new C23200e(getContext());
        c23200e.setScaleType(ImageView.ScaleType.FIT_XY);
        int i4 = this.f73348r;
        if (i4 != 1 && i4 == 2) {
            c23200e.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        c23200e.setId(400004);
        int i5 = this.f73343m;
        if (i5 == 6012 || i5 == 6013 || i5 == 6014) {
            c23200e.setSupportRound(false);
        } else {
            c23200e.setSupportRound(true);
        }
        c23200e.setOnClickListener(this);
        c23200e.setBackgroundColor(0);
        try {
            i3 = this.f73343m;
        } catch (Throwable th) {
            th.printStackTrace();
            imageView = new ImageView(getContext());
        }
        if (i3 == 6004 || i3 == 6014) {
            int i6 = this.f73350t;
            if (i6 != 1) {
                if (i6 == 2) {
                    C23174f c23174f = new C23174f(getContext());
                    c23174f.setTextSize(C23326q.m80160a(4.0f));
                    c23174f.setTextColor(-1);
                    c23174f.setText("跳过");
                    layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(24.0f), C23326q.m80163b(24.0f));
                    view = c23174f;
                } else if (i6 == 3 || i6 == 4) {
                    TextView textView2 = new TextView(getContext());
                    textView2.setBackground(C23312c.m79972a(getContext(), Integer.MIN_VALUE, 72));
                    textView2.setTextColor(-1);
                    textView2.setGravity(17);
                    layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(40.0f), C23326q.m80163b(16.0f));
                    view = textView2;
                } else {
                    View imageView4 = new ImageView(getContext());
                    layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(24.0f), C23326q.m80163b(24.0f));
                    view = imageView4;
                }
                View relativeLayout2 = new RelativeLayout(getContext());
                relativeLayout2.setId(400009);
                addView(relativeLayout2, new ViewGroup.LayoutParams(-1, -1));
                relativeLayout = new RelativeLayout(getContext());
                layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(13);
                relativeLayout.setId(400008);
                i2 = this.f73343m;
                if (i2 != 6012 || i2 == 6013 || i2 == 6014) {
                    c23361g = new C23361g(getContext(), i != 0 ? C23158b.f71782a.isUseTextureView() ? 2 : 1 : i);
                    c23361g.setId(400006);
                    relativeLayout.setVisibility(4);
                    c23361g.setVideoImageDisplayType(4);
                    if (this.f73343m == 6014 && this.f73348r != 1) {
                        c23361g.setVideoImageDisplayType(1);
                    }
                    imageView3.setOnClickListener(this);
                    relativeLayout.addView(c23361g, layoutParams2);
                    addView(relativeLayout, new ViewGroup.LayoutParams(this.f73331a, this.f73332b));
                }
                addView(c23200e);
                addView(frameLayout);
                if (view != null) {
                    view.setId(400001);
                }
                imageView2.setId(400002);
                textView.setId(400003);
                imageView3.setId(400007);
                if (z) {
                    m80616b();
                }
                addView(imageView2);
                addView(textView);
                addView(imageView3);
                if (view != null) {
                    if (layoutParams != null) {
                        addView(view, layoutParams);
                    } else {
                        addView(view);
                    }
                }
                if (!TextUtils.isEmpty(this.f73344n)) {
                    textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
                    textView.setTextColor(-1);
                    textView.setTextSize(6.0f);
                    textView.setText(this.f73344n);
                }
                if (this.f73349s) {
                    return;
                }
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C23326q.m80163b(20.0f), C23326q.m80163b(12.0f));
                TextView textView3 = new TextView(getContext());
                textView3.setGravity(17);
                textView3.setBackground(C23312c.m79972a(getContext(), Integer.MIN_VALUE, 72));
                textView3.setTextColor(-1);
                textView3.setTextSize(11.0f);
                textView3.setText("反馈");
                textView3.setId(920301);
                textView3.setLayoutParams(layoutParams3);
                addView(textView3);
                textView3.setOnClickListener(this);
                return;
            }
            imageView = null;
        } else {
            imageView = new ImageView(getContext());
        }
        layoutParams = null;
        view = imageView;
        View relativeLayout22 = new RelativeLayout(getContext());
        relativeLayout22.setId(400009);
        addView(relativeLayout22, new ViewGroup.LayoutParams(-1, -1));
        relativeLayout = new RelativeLayout(getContext());
        layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        relativeLayout.setId(400008);
        i2 = this.f73343m;
        if (i2 != 6012) {
            c23361g = new C23361g(getContext(), i != 0 ? C23158b.f71782a.isUseTextureView() ? 2 : 1 : i);
            c23361g.setId(400006);
            relativeLayout.setVisibility(4);
            c23361g.setVideoImageDisplayType(4);
            if (this.f73343m == 6014) {
                c23361g.setVideoImageDisplayType(1);
            }
            imageView3.setOnClickListener(this);
            relativeLayout.addView(c23361g, layoutParams2);
            addView(relativeLayout, new ViewGroup.LayoutParams(this.f73331a, this.f73332b));
        }
        addView(c23200e);
        addView(frameLayout);
        if (view != null) {
        }
        imageView2.setId(400002);
        textView.setId(400003);
        imageView3.setId(400007);
        if (z) {
        }
        addView(imageView2);
        addView(textView);
        addView(imageView3);
        if (view != null) {
        }
        if (!TextUtils.isEmpty(this.f73344n)) {
        }
        if (this.f73349s) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80616b() {
        addView(C23173e.m79162a(getContext()));
    }

    /* JADX INFO: renamed from: a */
    public void m80617a() {
        try {
            C23361g c23361g = (C23361g) findViewById(400006);
            if (c23361g != null) {
                c23361g.m80390p();
            }
            View viewFindViewById = findViewById(400001);
            if (viewFindViewById == null || !(viewFindViewById instanceof C23174f)) {
                return;
            }
            ((C23174f) viewFindViewById).m79184c();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80618a(String str, String str2) {
        try {
            AbstractC23206e.m79414b().mo79398a(str2, (ImageView) findViewById(400004));
        } catch (Exception e) {
            e.printStackTrace();
        }
        C23361g c23361g = (C23361g) findViewById(400006);
        String str3 = C23319j.m80108f(getContext()).getPath() + "/" + str.hashCode();
        File fileMo79420a = AbstractC23206e.m79415c().mo79420a(str);
        if (fileMo79420a != null && fileMo79420a.exists()) {
            str = str3;
        }
        c23361g.m80359a(str, (String) null);
        c23361g.setVideoViewListener(new a(str2, c23361g));
        setMuted(this.f73346p);
    }

    /* JADX INFO: renamed from: a */
    public void m80619a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        boolean z;
        String strM80097a;
        String str7;
        String str8;
        TextView textView = (TextView) findViewById(920101);
        if (textView == null) {
            return;
        }
        String str9 = "";
        if (j > 0) {
            strM80097a = C23319j.m80097a(j);
            z = true;
        } else {
            z = false;
            strM80097a = "";
        }
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        if (TextUtils.isEmpty(str5)) {
            str7 = "";
        } else {
            str7 = "丨备案号:" + str5;
        }
        objArr[3] = str7;
        if (TextUtils.isEmpty(str6)) {
            str8 = "";
        } else {
            str8 = "丨适用年龄:" + str6;
        }
        objArr[4] = str8;
        if (z) {
            str9 = "丨应用大小:" + strM80097a;
        }
        objArr[5] = str9;
        textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79167a(this.f73347q));
    }

    /* JADX INFO: renamed from: a */
    public void m80620a(HashMap<String, Integer> map) {
        this.f73339i = map;
        this.f73331a = map.get("instlWidth").intValue();
        this.f73332b = map.get("instlHeight").intValue();
        this.f73333c = map.get("drawingWidth").intValue();
        this.f73334d = map.get("drawingHeight").intValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m80621a(Bundle bundle) {
        Bitmap bitmapM79994b;
        try {
            this.f73346p = !bundle.getBoolean("AUTO_MUTE", true);
            int i = this.f73343m;
            if (i == 6013 || i == 6012 || i == 6014) {
                m80618a(bundle.getString("VIDEO_URL"), bundle.getStringArray("IMAGE_URL")[0]);
            } else {
                AbstractC23206e.m79414b().mo79398a(bundle.getStringArray("IMAGE_URL")[0], (ImageView) findViewById(400004));
            }
            m80622c();
            m80623d();
            int i2 = this.f73343m;
            if ((i2 == 6014 || i2 == 6004) && this.f73348r == 1 && (bitmapM79994b = C23312c.m79994b(bundle.getStringArray("IMAGE_URL")[0])) != null) {
                setBackground(new BitmapDrawable(bitmapM79994b));
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m80622c() {
        try {
            ImageView imageView = (ImageView) findViewById(400002);
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo.png"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m80623d() {
        View viewFindViewById = findViewById(400001);
        if (viewFindViewById != null) {
            if (viewFindViewById instanceof ImageView) {
                ((ImageView) viewFindViewById).setImageDrawable(C23180l.m79245a("ubix/ic_close_gray.webp"));
            }
            viewFindViewById.setOnClickListener(this);
        }
    }

    public int getAppInfoTop() {
        int iM80169c;
        int i;
        View viewFindViewById = findViewById(920101);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            iM80169c = (getRealTemplateId() == 6003 || getRealTemplateId() == 6013) ? ((C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext())) + this.f73334d) / 2 : findViewById(400004).getBottom();
            i = this.f73340j * 3;
        } else {
            iM80169c = viewFindViewById.getTop();
            i = this.f73340j * 2;
        }
        return iM80169c - i;
    }

    public abstract int getRealTemplateId();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC23415e interfaceC23415e;
        int id = view.getId();
        if (id == 400001) {
            InterfaceC23415e interfaceC23415e2 = this.f73347q;
            if (interfaceC23415e2 != null) {
                interfaceC23415e2.mo78852e(this.f73341k);
            }
            m80617a();
            return;
        }
        if (id == 400004) {
            this.f73342l.put("__CLICK_TRIGGER__", "");
            InterfaceC23415e interfaceC23415e3 = this.f73347q;
            if (interfaceC23415e3 != null) {
                interfaceC23415e3.mo78846a(this.f73341k, this, this.f73342l);
                return;
            }
            return;
        }
        if (id == 400007) {
            setMuted(!this.f73346p);
        } else if (id == 920301 && (interfaceC23415e = this.f73347q) != null) {
            interfaceC23415e.mo78860a(this.f73341k);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(C23326q.m80161a().m80174h(getContext()), C23326q.m80161a().m80169c(getContext()));
        this.f73336f = this.f73331a / 2;
        if (getResources().getConfiguration().orientation == 2) {
            this.f73336f = (int) (((double) this.f73331a) * 0.75d);
        }
        int i3 = this.f73337g;
        int i4 = this.f73336f;
        if (i3 > i4) {
            this.f73337g = i4;
        }
        this.f73335e = this.f73337g + (this.f73338h * 2);
    }

    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73347q = (InterfaceC23415e) interfaceC23412b;
    }

    public void setMuted(boolean z) {
        try {
            ImageView imageView = (ImageView) findViewById(400007);
            if (imageView != null) {
                imageView.setImageDrawable(C23180l.m79245a(z ? "ubix/ic_volume_off.webp" : "ubix/ic_volume_on.webp"));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            C23361g c23361g = (C23361g) findViewById(400006);
            if (c23361g != null) {
                c23361g.setMute(z);
            }
            this.f73346p = z;
        } catch (Throwable unused) {
        }
    }
}
