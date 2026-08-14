package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.kwad.components.p890ad.reward.monitor.FraudVerifyCode;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.c */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23264c extends AbstractViewOnClickListenerC23267f implements View.OnClickListener {

    /* JADX INFO: renamed from: g */
    private int f72624g;

    /* JADX INFO: renamed from: h */
    private int f72625h;

    /* JADX INFO: renamed from: i */
    private int f72626i;

    /* JADX INFO: renamed from: j */
    private int f72627j;

    /* JADX INFO: renamed from: k */
    private LinearLayout[] f72628k;

    /* JADX INFO: renamed from: l */
    private TextView[] f72629l;

    /* JADX INFO: renamed from: m */
    private TextView[] f72630m;

    /* JADX INFO: renamed from: n */
    private LinearLayout f72631n;

    /* JADX INFO: renamed from: o */
    private TextView f72632o;

    /* JADX INFO: renamed from: p */
    private int f72633p;

    /* JADX INFO: renamed from: q */
    private int f72634q;

    /* JADX INFO: renamed from: r */
    private boolean f72635r;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.c$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Dialog dialog;
            if (ViewOnClickListenerC23264c.this.f72635r || (dialog = ViewOnClickListenerC23264c.this.f72675d) == null || dialog.isShowing()) {
                return;
            }
            ViewOnClickListenerC23264c.this.f72675d.show();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.c$b */
    public class b implements AbstractViewOnClickListenerC23267f.a {
        public b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            Dialog dialog = ViewOnClickListenerC23264c.this.f72675d;
            if (dialog == null || dialog.isShowing()) {
                return;
            }
            ViewOnClickListenerC23264c.this.f72675d.show();
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            ViewOnClickListenerC23264c.this.f72635r = true;
            ViewOnClickListenerC23264c viewOnClickListenerC23264c = ViewOnClickListenerC23264c.this;
            AbstractViewOnClickListenerC23267f.a aVar = viewOnClickListenerC23264c.f72676e;
            if (aVar != null) {
                aVar.mo78771a(viewOnClickListenerC23264c, map);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }
    }

    public ViewOnClickListenerC23264c(Context context) {
        super(context);
        this.f72628k = new LinearLayout[6];
        this.f72629l = new TextView[6];
        this.f72630m = new TextView[4];
        this.f72635r = false;
        this.f72626i = C23326q.m80161a().m80174h(context);
        int iM80169c = C23326q.m80161a().m80169c(context) / 2;
        this.f72627j = iM80169c;
        int i = this.f72626i;
        this.f72624g = i / 20;
        this.f72625h = Math.max(iM80169c, i / 2) / 20;
        C23329t.m80222e("topMargin=" + this.f72625h);
        int i2 = (int) (((double) this.f72626i) / 2.5d);
        this.f72633p = i2;
        this.f72634q = (int) (((double) i2) / 3.8d);
        m79826c();
        setData(null);
        setBackgroundColor(-1);
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
    }

    /* JADX INFO: renamed from: a */
    private int m79823a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : this.f72626i;
    }

    /* JADX INFO: renamed from: c */
    private void m79826c() {
        C23329t.m80222e("child.getId()=" + this.f72626i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, 2);
        for (int i = 0; i < 6; i++) {
            this.f72628k[i] = new LinearLayout(getContext());
            this.f72629l[i] = new TextView(getContext());
            this.f72629l[i].setId(150001 + i);
            this.f72628k[i].addView(this.f72629l[i]);
            this.f72628k[i].setId(DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH + i);
            this.f72628k[i].setGravity(16);
            this.f72629l[i].setTextColor(-16777216);
            LinearLayout linearLayout = this.f72628k[i];
            int i2 = this.f72625h / 2;
            linearLayout.setPadding(0, i2, 0, i2);
            this.f72629l[i].setTextSize(12.0f);
            this.f72628k[i].setOnClickListener(this);
            addView(this.f72628k[i]);
            if (i < 5) {
                View view = new View(getContext());
                view.setId(DXError.V2_PRE_RENDER_FAIL + i);
                view.setBackgroundColor(-921103);
                addView(view, layoutParams);
            }
        }
        for (int i3 = 0; i3 < 4; i3++) {
            this.f72630m[i3] = new TextView(getContext());
            this.f72630m[i3].setId(130001 + i3);
            this.f72630m[i3].setBackgroundColor(-921103);
            this.f72630m[i3].setTextColor(-16777216);
            this.f72630m[i3].setPadding(20, 10, 20, 10);
            this.f72630m[i3].setTextSize(12.0f);
            this.f72630m[i3].setOnClickListener(this);
            addView(this.f72630m[i3]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(2, -921103);
        gradientDrawable.setCornerRadius(4.0f);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.f72631n = linearLayout2;
        linearLayout2.setGravity(16);
        TextView textView = new TextView(getContext());
        this.f72632o = textView;
        textView.setTextColor(-7829368);
        this.f72631n.addView(this.f72632o);
        this.f72631n.setId(140001);
        this.f72632o.setId(140002);
        this.f72631n.setBackground(gradientDrawable);
        this.f72631n.setPadding(5, 20, 5, 20);
        this.f72632o.setTextSize(12.0f);
        this.f72631n.setOnClickListener(this);
        addView(this.f72631n);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79815a(Dialog dialog, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72675d = dialog;
        this.f72676e = aVar;
        if (aVar != null) {
            aVar.mo78775c(this);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79816a(C23320k c23320k, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72674c = c23320k;
        this.f72676e = aVar;
        if (aVar != null) {
            aVar.mo78775c(this);
        }
    }

    public int getContentHeight() {
        return this.f72627j;
    }

    public int getContentWidth() {
        return this.f72626i;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        String str;
        int id = view.getId();
        if (id != 140001) {
            switch (id) {
                case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH /* 110001 */:
                    str = "601201";
                    break;
                case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH_2 /* 110002 */:
                    str = "601202";
                    break;
                case 110003:
                    str = "601203";
                    break;
                case 110004:
                    str = "601204";
                    break;
                case 110005:
                    str = "601205";
                    break;
                default:
                    switch (id) {
                        case 130001:
                            str = "601206";
                            break;
                        case 130002:
                            str = "601207";
                            break;
                        case 130003:
                            str = "601208";
                            break;
                        case 130004:
                            str = "601209";
                            break;
                    }
                    break;
            }
            if (TextUtils.isEmpty(str)) {
                HashMap<String, String> map = new HashMap<>();
                map.put("dislikeId", str);
                AbstractViewOnClickListenerC23267f.a aVar = this.f72676e;
                if (aVar != null) {
                    aVar.mo78771a(this, map);
                    return;
                }
                return;
            }
            return;
        }
        Dialog dialog = this.f72675d;
        if (dialog != null) {
            dialog.dismiss();
        }
        C23320k c23320k = this.f72674c;
        if (c23320k != null) {
            c23320k.m80116a();
        }
        Dialog dialog2 = new Dialog(getContext(), R.style.Theme.DeviceDefault.Light.Dialog.NoActionBar);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewOnClickListenerC23263b viewOnClickListenerC23263b = new ViewOnClickListenerC23263b(getContext());
        Window window = dialog2.getWindow();
        window.setLayout(-1, -2);
        window.setBackgroundDrawableResource(R.color.transparent);
        window.setDimAmount(0.3f);
        window.addFlags(2);
        window.setGravity(80);
        dialog2.setOnDismissListener(new a());
        viewOnClickListenerC23263b.mo79815a(dialog2, new b());
        linearLayout.addView(viewOnClickListenerC23263b);
        linearLayout.setGravity(GravityCompat.START);
        dialog2.setContentView(linearLayout);
        dialog2.show();
        str = "";
        if (TextUtils.isEmpty(str)) {
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int bottom;
        int i6;
        int bottom2;
        int i7;
        int i8;
        int i9;
        int i10;
        super.onLayout(z, i, i2, i3, i4);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            int id = childAt.getId();
            if (id != 140001) {
                switch (id) {
                    case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH /* 110001 */:
                        int i12 = this.f72626i;
                        int i13 = i12 / 20;
                        childAt.layout(i13, 0, i12 - i13, (this.f72625h / 10) + childAt.getMeasuredHeight());
                        childAt.getLayoutParams().height = childAt.getMeasuredHeight();
                        break;
                    case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH_2 /* 110002 */:
                        i5 = this.f72626i / 20;
                        i8 = DXError.V2_PRE_RENDER_FAIL;
                        bottom = findViewById(i8).getBottom();
                        int i14 = this.f72626i;
                        i6 = i14 - (i14 / 20);
                        bottom2 = findViewById(i8).getBottom();
                        i7 = this.f72625h / 10;
                        break;
                    case 110003:
                        i5 = this.f72626i / 20;
                        i8 = DXError.V2_PRE_RENDER_CRASH;
                        bottom = findViewById(i8).getBottom();
                        int i142 = this.f72626i;
                        i6 = i142 - (i142 / 20);
                        bottom2 = findViewById(i8).getBottom();
                        i7 = this.f72625h / 10;
                        break;
                    case 110004:
                        i5 = this.f72626i / 20;
                        i8 = DXError.V3_PRE_RENDER_CRASH;
                        bottom = findViewById(i8).getBottom();
                        int i1422 = this.f72626i;
                        i6 = i1422 - (i1422 / 20);
                        bottom2 = findViewById(i8).getBottom();
                        i7 = this.f72625h / 10;
                        break;
                    case 110005:
                        i5 = this.f72626i / 20;
                        i8 = DXError.V3_ASYNC_RENDER_INIT_CRASH;
                        bottom = findViewById(i8).getBottom();
                        int i14222 = this.f72626i;
                        i6 = i14222 - (i14222 / 20);
                        bottom2 = findViewById(i8).getBottom();
                        i7 = this.f72625h / 10;
                        break;
                    case 110006:
                        i5 = this.f72626i / 20;
                        i8 = 120005;
                        bottom = findViewById(i8).getBottom();
                        int i142222 = this.f72626i;
                        i6 = i142222 - (i142222 / 20);
                        bottom2 = findViewById(i8).getBottom();
                        i7 = this.f72625h / 10;
                        break;
                    default:
                        switch (id) {
                            case DXError.V2_PRE_RENDER_FAIL /* 120001 */:
                                i9 = this.f72626i / 20;
                                i10 = DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH;
                                int bottom3 = findViewById(i10).getBottom();
                                int i15 = this.f72626i;
                                childAt.layout(i9, bottom3, i15 - (i15 / 20), findViewById(i10).getBottom() + 2);
                                childAt.getLayoutParams().height = 2;
                                break;
                            case DXError.V2_PRE_RENDER_CRASH /* 120002 */:
                                i9 = this.f72626i / 20;
                                i10 = DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH_2;
                                int bottom32 = findViewById(i10).getBottom();
                                int i152 = this.f72626i;
                                childAt.layout(i9, bottom32, i152 - (i152 / 20), findViewById(i10).getBottom() + 2);
                                childAt.getLayoutParams().height = 2;
                                break;
                            case DXError.V3_PRE_RENDER_CRASH /* 120003 */:
                                i9 = this.f72626i / 20;
                                i10 = 110003;
                                int bottom322 = findViewById(i10).getBottom();
                                int i1522 = this.f72626i;
                                childAt.layout(i9, bottom322, i1522 - (i1522 / 20), findViewById(i10).getBottom() + 2);
                                childAt.getLayoutParams().height = 2;
                                break;
                            case DXError.V3_ASYNC_RENDER_INIT_CRASH /* 120004 */:
                                i9 = this.f72626i / 20;
                                i10 = 110004;
                                int bottom3222 = findViewById(i10).getBottom();
                                int i15222 = this.f72626i;
                                childAt.layout(i9, bottom3222, i15222 - (i15222 / 20), findViewById(i10).getBottom() + 2);
                                childAt.getLayoutParams().height = 2;
                                break;
                            case 120005:
                                i9 = this.f72626i / 20;
                                i10 = 110005;
                                int bottom32222 = findViewById(i10).getBottom();
                                int i152222 = this.f72626i;
                                childAt.layout(i9, bottom32222, i152222 - (i152222 / 20), findViewById(i10).getBottom() + 2);
                                childAt.getLayoutParams().height = 2;
                                break;
                            default:
                                switch (id) {
                                    case 130001:
                                        childAt.layout(this.f72626i / 20, findViewById(110006).getBottom(), (this.f72626i / 20) + childAt.getMeasuredWidth(), findViewById(110006).getBottom() + childAt.getMeasuredHeight());
                                        childAt.getLayoutParams().height = childAt.getMeasuredHeight();
                                        break;
                                    case 130002:
                                        childAt.layout(findViewById(130001).getRight() + (this.f72625h / 2), findViewById(110006).getBottom(), findViewById(130001).getRight() + (this.f72625h / 2) + childAt.getMeasuredWidth(), findViewById(110006).getBottom() + childAt.getMeasuredHeight());
                                        childAt.getLayoutParams().height = childAt.getMeasuredHeight();
                                        break;
                                    case 130003:
                                        childAt.layout(findViewById(130002).getRight() + (this.f72625h / 2), findViewById(110006).getBottom(), findViewById(130002).getRight() + (this.f72625h / 2) + childAt.getMeasuredWidth(), findViewById(110006).getBottom() + childAt.getMeasuredHeight());
                                        childAt.getLayoutParams().height = childAt.getMeasuredHeight();
                                        break;
                                    case 130004:
                                        if (this.f72626i - (findViewById(130003).getRight() + (this.f72626i / 20)) < childAt.getMeasuredWidth()) {
                                            childAt.layout(this.f72626i / 20, findViewById(130001).getBottom() + (this.f72625h / 5), (this.f72626i / 20) + childAt.getMeasuredWidth(), findViewById(130001).getBottom() + (this.f72625h / 5) + childAt.getMeasuredHeight());
                                        } else {
                                            childAt.layout(findViewById(130003).getRight() + (this.f72625h / 2), findViewById(110006).getBottom(), findViewById(130003).getRight() + (this.f72625h / 2) + childAt.getMeasuredWidth(), findViewById(110006).getBottom() + childAt.getMeasuredHeight());
                                        }
                                        childAt.getLayoutParams().height = childAt.getMeasuredHeight();
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                i5 = this.f72626i / 20;
                bottom = findViewById(130004).getBottom() + ((int) (((double) this.f72625h) / 1.5d));
                int i16 = this.f72626i;
                i6 = i16 - (i16 / 20);
                bottom2 = findViewById(130004).getBottom();
                i7 = (int) (((double) this.f72625h) / 1.5d);
            }
            childAt.layout(i5, bottom, i6, bottom2 + i7 + childAt.getMeasuredHeight());
            childAt.getLayoutParams().height = childAt.getMeasuredHeight();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f72627j = 0;
        this.f72626i = m79823a(i);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            if (id == 130001) {
                this.f72627j += this.f72625h / 5;
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                this.f72627j += childAt.getMeasuredHeight();
                C23329t.m80222e("child.getId()=" + childAt.getId() + ";h=" + this.f72627j);
                this.f72627j = this.f72627j + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            } else if (id != 140001) {
                switch (id) {
                    case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH /* 110001 */:
                    case DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH_2 /* 110002 */:
                    case 110003:
                    case 110004:
                    case 110005:
                    case 110006:
                        break;
                    default:
                        switch (id) {
                            case DXError.V2_PRE_RENDER_FAIL /* 120001 */:
                            case DXError.V2_PRE_RENDER_CRASH /* 120002 */:
                            case DXError.V3_PRE_RENDER_CRASH /* 120003 */:
                            case DXError.V3_ASYNC_RENDER_INIT_CRASH /* 120004 */:
                            case 120005:
                                break;
                            default:
                                continue;
                        }
                        break;
                }
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                this.f72627j += childAt.getMeasuredHeight();
                C23329t.m80222e("child.getId()=" + childAt.getId() + ";h=" + this.f72627j);
                this.f72627j = this.f72627j + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                this.f72627j += this.f72626i / 20;
                this.f72627j += this.f72625h / 5;
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams22 = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                this.f72627j += childAt.getMeasuredHeight();
                C23329t.m80222e("child.getId()=" + childAt.getId() + ";h=" + this.f72627j);
                this.f72627j = this.f72627j + marginLayoutParams22.topMargin + marginLayoutParams22.bottomMargin;
            }
        }
        this.f72627j += 20;
        C23329t.m80222e(" setMeasuredDimension(width, height)=" + this.f72627j);
        setMeasuredDimension(this.f72626i, this.f72627j);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    public void setData(Bundle bundle) {
        ((TextView) findViewById(150001)).setText("内容无法正常展示（卡顿、黑白屏）");
        ((TextView) findViewById(150002)).setText("不感兴趣");
        ((TextView) findViewById(150003)).setText("无法关闭广告");
        ((TextView) findViewById(150004)).setText("点击异常、频繁跳转");
        ((TextView) findViewById(150005)).setText("投放内容与用户年龄不符");
        ((TextView) findViewById(FraudVerifyCode.RerwardFraudRepeatRequest)).setText("反馈广告质量");
        ((TextView) findViewById(130001)).setText("低俗色情");
        ((TextView) findViewById(130002)).setText("诱导点击");
        ((TextView) findViewById(130003)).setText("违规违法");
        ((TextView) findViewById(130004)).setText("疑似抄袭");
        this.f72632o.setText("详细的描述有助于我们快速定位问题");
    }
}
