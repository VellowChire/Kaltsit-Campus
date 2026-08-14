package com.ubix.ssp.p1504ad.p1505c.p1506c;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1555w.C23361g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23411a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.c.c.c */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC23142c extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    protected int f71687a;

    /* JADX INFO: renamed from: b */
    protected int f71688b;

    /* JADX INFO: renamed from: c */
    protected int f71689c;

    /* JADX INFO: renamed from: d */
    private double f71690d;

    /* JADX INFO: renamed from: e */
    protected HashMap<String, String> f71691e;

    /* JADX INFO: renamed from: f */
    private boolean f71692f;

    /* JADX INFO: renamed from: g */
    private boolean f71693g;

    /* JADX INFO: renamed from: h */
    private InterfaceC23411a f71694h;

    /* JADX INFO: renamed from: i */
    protected AnimatorSet f71695i;

    public AbstractViewOnClickListenerC23142c(Context context, Bundle bundle) {
        super(context);
        this.f71687a = 4;
        this.f71690d = 3.0d;
        this.f71691e = new HashMap<>();
        this.f71692f = true;
        this.f71693g = false;
        this.f71695i = new AnimatorSet();
        int i = bundle.getInt("AD_WIDTH");
        int i2 = bundle.getInt("AD_HEIGHT");
        boolean z = bundle.getBoolean("IS_DOWNLOAD", false);
        int i3 = bundle.getInt("VIDEO_RENDER_TYPE", 0);
        double dM80168a = C23326q.m80161a().m80168a(context);
        this.f71690d = dM80168a;
        this.f71688b = (int) (((double) i) * dM80168a);
        this.f71689c = (int) (((double) i2) * dM80168a);
        this.f71687a = (int) (((double) this.f71687a) * dM80168a);
        this.f71691e = (HashMap) bundle.getSerializable("CLICK_MAP");
        m78870a(bundle.getInt("TEMPLATE_ID"), z, i3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractViewOnClickListenerC23142c m78869a(Context context, Bundle bundle) {
        int i = bundle.getInt("TEMPLATE_ID");
        if (i == 4003) {
            return new C23140a(context, bundle);
        }
        if (i == 4004) {
            return new C23141b(context, bundle);
        }
        if (i != 99001) {
            return null;
        }
        return new C23143d(context, bundle);
    }

    /* JADX INFO: renamed from: a */
    private void m78870a(int i, boolean z, int i2) {
        C23361g c23361g;
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        TextView textView = new TextView(getContext());
        View imageView2 = new ImageView(getContext());
        View imageView3 = new ImageView(getContext());
        TextView textView2 = new TextView(getContext());
        TextView textView3 = new TextView(getContext());
        TextView textView4 = new TextView(getContext());
        if (i != 99001) {
            if (i == 4004) {
                c23361g = new C23361g(getContext(), i2 == 0 ? C23158b.f71782a.isUseTextureView() ? 2 : 1 : i2);
                c23361g.setId(100006);
                c23361g.setMute(true);
                c23361g.setVideoImageDisplayType(4);
                c23361g.setOnClickListener(this);
            } else {
                c23361g = null;
            }
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setId(100010);
            textView3.setId(DXError.DX_ERROR_CODE_METHOD_NODE_EXECUTE_EXCEPTION);
            imageView3.setId(100007);
            imageView2.setId(100008);
            textView.setId(100009);
            textView2.setId(DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION);
            textView.setTextSize(7.0f);
            textView.setTextColor(-1);
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView.setPadding(0, 0, 4, 0);
            textView2.setTextSize(10.0f);
            textView2.setPadding(4, 10, 4, 10);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            textView3.setTextColor(-16777216);
            textView3.setGravity(17);
            textView3.setMaxLines(2);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            imageView.setOnClickListener(this);
            if (c23361g != null) {
                addView(c23361g);
            }
            addView(imageView);
            addView(textView3);
            addView(imageView2);
            addView(textView2);
            addView(textView);
            addView(imageView3);
        } else {
            imageView.setId(500101);
            textView2.setId(500104);
            textView3.setId(500102);
            textView4.setId(500103);
            textView3.setGravity(16);
            textView4.setGravity(16);
            textView2.setGravity(17);
            textView3.setTextColor(-1);
            textView4.setTextColor(-1);
            textView2.setSingleLine();
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            textView3.setTextSize(TypedValue.applyDimension(0, 15.0f, getContext().getResources().getDisplayMetrics()));
            textView4.setTextSize(TypedValue.applyDimension(0, 14.0f, getContext().getResources().getDisplayMetrics()));
            textView2.setTextSize(TypedValue.applyDimension(0, 13.0f, getContext().getResources().getDisplayMetrics()));
            textView3.setSingleLine();
            textView4.setSingleLine();
            textView3.setEllipsize(truncateAt);
            textView4.setEllipsize(truncateAt);
            textView2.setTextColor(-1);
            textView2.setBackground(C23312c.m79972a(getContext(), -12542209, 6));
            textView2.setZ(this.f71687a);
            setZ(this.f71687a);
            addView(imageView);
            int i3 = this.f71688b;
            int i4 = this.f71689c;
            int i5 = this.f71687a;
            addView(textView3, new RelativeLayout.LayoutParams((i3 - (i4 * 2)) - (i5 * 2), (i4 / 2) - (i5 * 3)));
            int i6 = this.f71688b;
            int i7 = this.f71689c;
            int i8 = this.f71687a;
            addView(textView4, new RelativeLayout.LayoutParams((i6 - (i7 * 2)) - (i8 * 2), (i7 / 2) - (i8 * 3)));
            int i9 = this.f71689c;
            addView(textView2, new RelativeLayout.LayoutParams(i9, i9 - (this.f71687a * 16)));
        }
        if (z) {
            addView(C23173e.m79163a(getContext(), 2), new RelativeLayout.LayoutParams(-2, -2));
        }
        setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView3.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        textView2.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo78859a(Bundle bundle);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != 100007) {
            InterfaceC23411a interfaceC23411a = this.f71694h;
            if (interfaceC23411a != null) {
                interfaceC23411a.mo78846a(0, view, this.f71691e);
                return;
            }
            return;
        }
        InterfaceC23411a interfaceC23411a2 = this.f71694h;
        if (interfaceC23411a2 != null) {
            interfaceC23411a2.mo78852e(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f71688b <= 0) {
            this.f71688b = (int) (this.f71690d * 320.0d);
        }
        if (this.f71689c <= 0) {
            this.f71689c = (int) (((double) this.f71688b) / 6.4d);
        }
        setMeasuredDimension(this.f71688b, this.f71689c);
    }

    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f71694h = (InterfaceC23411a) interfaceC23412b;
    }
}
