package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.d */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23265d extends AbstractViewOnClickListenerC23267f implements View.OnClickListener {

    /* JADX INFO: renamed from: g */
    private TextView f72638g;

    /* JADX INFO: renamed from: h */
    private TextView f72639h;

    /* JADX INFO: renamed from: i */
    private TextView f72640i;

    /* JADX INFO: renamed from: j */
    private TextView f72641j;

    /* JADX INFO: renamed from: k */
    private ImageView f72642k;

    /* JADX INFO: renamed from: l */
    private ImageView f72643l;

    /* JADX INFO: renamed from: m */
    private a f72644m;

    /* JADX INFO: renamed from: n */
    private int f72645n;

    /* JADX INFO: renamed from: o */
    private int f72646o;

    /* JADX INFO: renamed from: p */
    private int f72647p;

    /* JADX INFO: renamed from: q */
    private int f72648q;

    /* JADX INFO: renamed from: r */
    private int f72649r;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.d$a */
    public class a extends TextView {

        /* JADX INFO: renamed from: a */
        private float f72650a;

        /* JADX INFO: renamed from: b */
        private Paint f72651b;

        /* JADX INFO: renamed from: c */
        private Paint f72652c;

        /* JADX INFO: renamed from: d */
        private RectF f72653d;

        /* JADX INFO: renamed from: e */
        private String f72654e;

        public a(Context context) {
            super(context);
            this.f72651b = new Paint(1);
            this.f72652c = new Paint(1);
            this.f72653d = new RectF();
            this.f72654e = "";
            setWillNotDraw(false);
            this.f72651b.setColor(Color.parseColor("#C3D8FF"));
            this.f72652c.setColor(Color.parseColor("#2E5BFF"));
            this.f72652c.setTextSize(C23326q.m80165d(14.0f));
            this.f72652c.setTextAlign(Paint.Align.CENTER);
        }

        /* JADX INFO: renamed from: a */
        public void m79830a(float f) {
            this.f72650a = f;
            this.f72653d.set(0.0f, 0.0f, (int) (getWidth() * f), getHeight());
            this.f72654e = "下载中" + ((int) (this.f72650a * 100.0f)) + "%";
            invalidate();
        }

        /* JADX INFO: renamed from: a */
        public void m79831a(String str) {
            this.f72654e = str;
            invalidate();
        }

        @Override // android.widget.TextView, android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawRoundRect(this.f72653d, 8.0f, 8.0f, this.f72651b);
            Paint.FontMetrics fontMetrics = this.f72652c.getFontMetrics();
            canvas.drawText(this.f72654e, getWidth() / 2.0f, ((getHeight() / 2) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f), this.f72652c);
        }
    }

    public ViewOnClickListenerC23265d(Context context) {
        super(context);
        this.f72647p = 0;
        this.f72648q = 0;
        this.f72649r = 0;
        this.f72647p = C23326q.m80161a().m80174h(context);
        int iM80169c = C23326q.m80161a().m80169c(context);
        this.f72648q = iM80169c;
        this.f72645n = (int) (((double) Math.min(this.f72647p, iM80169c)) * 0.8d);
        this.f72643l = new ImageView(getContext());
        this.f72642k = new ImageView(getContext());
        this.f72638g = new TextView(getContext());
        this.f72639h = new TextView(getContext());
        this.f72640i = new TextView(getContext());
        this.f72644m = new a(getContext());
        this.f72641j = new TextView(getContext());
        this.f72642k.setId(10001);
        this.f72638g.setId(10002);
        this.f72639h.setId(10003);
        this.f72640i.setId(10004);
        this.f72644m.setId(10006);
        this.f72643l.setId(876547);
        this.f72641j.setId(10008);
        setBackground(C23312c.m79972a(getContext(), -1, 14));
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f72643l.setOnClickListener(this);
        setOnClickListener(this);
        m79827c();
    }

    /* JADX INFO: renamed from: c */
    private void m79827c() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) this.f72645n) * 0.814d), -2);
        double d = ((double) this.f72645n) * 0.814d;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) d, (int) (d * 0.164d));
        double d2 = ((double) this.f72645n) * 0.814d;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) d2, (int) (d2 * 0.135d));
        addView(this.f72643l);
        addView(this.f72642k, layoutParams);
        addView(this.f72638g, layoutParams);
        addView(this.f72639h);
        addView(this.f72640i, layoutParams);
        addView(m79835b(), layoutParams3);
        addView(this.f72644m, layoutParams2);
        addView(this.f72641j, layoutParams);
        this.f72643l.setImageDrawable(C23180l.m79245a("ubix/ic_close.webp"));
        this.f72639h.setBackground(C23312c.m79974a(getContext(), -1, 48, Color.parseColor("#e0e0e0"), 1));
        this.f72644m.setOnClickListener(this);
        this.f72643l.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: d */
    private void m79828d() {
        try {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) this.f72645n) * 0.814d), -2);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (((double) this.f72645n) * 0.814d), -2);
            double d = ((double) this.f72645n) * 0.814d;
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) d, (int) (d * 0.164d));
            double d2 = ((double) this.f72645n) * 0.814d;
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) d2, (int) (d2 * 0.135d));
            ImageView imageView = this.f72642k;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            TextView textView = this.f72638g;
            if (textView != null) {
                textView.setLayoutParams(layoutParams2);
            }
            TextView textView2 = this.f72640i;
            if (textView2 != null) {
                textView2.setLayoutParams(layoutParams2);
            }
            TextView textView3 = this.f72641j;
            if (textView3 != null) {
                textView3.setLayoutParams(layoutParams2);
            }
            a aVar = this.f72644m;
            if (aVar != null) {
                aVar.setLayoutParams(layoutParams3);
            }
            if (findViewById(920101) != null) {
                findViewById(920101).setLayoutParams(layoutParams4);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79829a(int i) {
        try {
            a aVar = this.f72644m;
            if (aVar != null) {
                aVar.m79830a(i / 100.0f);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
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
        return this.f72646o;
    }

    public int getContentWidth() {
        return this.f72645n;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == 10006) {
            AbstractViewOnClickListenerC23267f.a aVar = this.f72676e;
            if (aVar != null) {
                aVar.mo78771a(this, null);
                return;
            }
            return;
        }
        if (id != 876547) {
            return;
        }
        C23320k c23320k = this.f72674c;
        if (c23320k != null && c23320k.m80119b()) {
            this.f72674c.m80116a();
        }
        Dialog dialog = this.f72675d;
        if (dialog != null && dialog.isShowing()) {
            this.f72675d.dismiss();
        }
        AbstractViewOnClickListenerC23267f.a aVar2 = this.f72676e;
        if (aVar2 != null) {
            aVar2.mo78770a(this);
        }
        AbstractViewOnClickListenerC23267f.a aVar3 = this.f72676e;
        if (aVar3 != null) {
            aVar3.mo78773b(this);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f72677f = false;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            if (id == 10006) {
                int i6 = (int) (((double) this.f72645n) * 0.093d);
                double top2 = findViewById(920101).getTop() - C23326q.m80160a(14.0f);
                double d = this.f72645n;
                childAt.layout(i6, (int) (top2 - ((0.814d * d) * 0.164d)), (int) (d * 0.907d), findViewById(920101).getTop() - C23326q.m80160a(14.0f));
            } else if (id == 10008) {
                double d2 = this.f72645n;
                int measuredWidth = ((int) (d2 * 0.093d)) + (((int) ((d2 * 0.814d) - ((double) childAt.getMeasuredWidth()))) / 2);
                int bottom = findViewById(10006).getBottom() + C23326q.m80160a(6.0f);
                double d3 = this.f72645n;
                childAt.layout(measuredWidth, bottom, ((int) (0.093d * d3)) + (((int) ((d3 * 0.814d) + ((double) childAt.getMeasuredWidth()))) / 2), findViewById(10006).getBottom() + C23326q.m80160a(6.0f) + childAt.getMeasuredHeight());
            } else if (id == 876547) {
                double d4 = ((double) this.f72645n) * 0.96d;
                double d5 = this.f72673b * 24.0d;
                double d6 = ((double) this.f72646o) * 0.04d;
                childAt.layout((int) (d4 - d5), (int) d6, (int) d4, (int) (d6 + d5));
            } else if (id != 920101) {
                switch (id) {
                    case 10001:
                        int i7 = this.f72645n;
                        int bottom2 = (int) (((double) findViewById(876547).getBottom()) - (this.f72673b * 4.0d));
                        int i8 = this.f72645n;
                        childAt.layout((i7 - (i7 / 5)) / 2, bottom2, (i8 + (i8 / 5)) / 2, (int) ((((double) findViewById(876547).getBottom()) - (this.f72673b * 4.0d)) + ((double) (this.f72645n / 5))));
                        break;
                    case 10002:
                        View viewFindViewById = findViewById(10001);
                        int bottom3 = viewFindViewById == null ? findViewById(876547).getBottom() - C23326q.m80160a(15.0f) : viewFindViewById.getBottom();
                        double d7 = this.f72645n;
                        int measuredWidth2 = ((int) (d7 * 0.093d)) + (((int) ((d7 * 0.814d) - ((double) childAt.getMeasuredWidth()))) / 2);
                        int iM80160a = C23326q.m80160a(14.0f) + bottom3;
                        double d8 = this.f72645n;
                        childAt.layout(measuredWidth2, iM80160a, ((int) (0.093d * d8)) + (((int) ((d8 * 0.814d) + ((double) childAt.getMeasuredWidth()))) / 2), bottom3 + C23326q.m80160a(14.0f) + childAt.getMeasuredHeight());
                        break;
                    case 10003:
                        childAt.layout((this.f72645n - childAt.getMeasuredWidth()) / 2, findViewById(10002).getBottom() + C23326q.m80160a(6.0f), (this.f72645n + childAt.getMeasuredWidth()) / 2, findViewById(10002).getBottom() + C23326q.m80160a(6.0f) + childAt.getMeasuredHeight());
                        break;
                    case 10004:
                        double d9 = this.f72645n;
                        int measuredWidth3 = ((int) (d9 * 0.093d)) + (((int) ((d9 * 0.814d) - ((double) childAt.getMeasuredWidth()))) / 2);
                        int bottom4 = findViewById(10003).getBottom() + C23326q.m80160a(6.0f);
                        double d10 = this.f72645n;
                        childAt.layout(measuredWidth3, bottom4, ((int) (0.093d * d10)) + (((int) ((d10 * 0.814d) + ((double) childAt.getMeasuredWidth()))) / 2), findViewById(10003).getBottom() + C23326q.m80160a(6.0f) + childAt.getMeasuredHeight());
                        break;
                }
            } else {
                double d11 = this.f72645n;
                int measuredWidth4 = ((int) (d11 * 0.093d)) + (((int) ((d11 * 0.814d) - ((double) childAt.getMeasuredWidth()))) / 2);
                int measuredHeight = (this.f72646o - childAt.getMeasuredHeight()) - C23326q.m80160a(2.0f);
                double d12 = this.f72645n;
                childAt.layout(measuredWidth4, measuredHeight, ((int) (0.093d * d12)) + (((int) ((d12 * 0.814d) + ((double) childAt.getMeasuredWidth()))) / 2), this.f72646o - C23326q.m80160a(2.0f));
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = (int) (((double) Math.min(this.f72647p, this.f72648q)) * 0.8d);
        if (C23312c.m80016h(getContext())) {
            iMin = Math.min(iMin, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME);
        }
        if (iMin != this.f72645n) {
            this.f72646o = 0;
        }
        this.f72645n = iMin;
        int i3 = this.f72646o;
        if (i3 == 0) {
            i3 = (int) (((double) iMin) * 1.0d);
            this.f72646o = i3;
        }
        setMeasuredDimension(iMin, i3);
        m79828d();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    public void setData(Bundle bundle) {
        String str;
        if (bundle.getBoolean("IS_DOWNLOAD", false)) {
            String string = bundle.getString("ICON_URL");
            String string2 = bundle.getString("DOWNLOAD_APP_NAME");
            String string3 = bundle.getString("DOWNLOAD_APP_VERSION");
            String string4 = bundle.getString("DOWNLOAD_APP_PUBLISHER");
            String string5 = bundle.getString("DOWNLOAD_APP_LCP_NUMBER");
            String string6 = bundle.getString("DOWNLOAD_APP_SUITABLE_AGE");
            long j = bundle.getLong("DOWNLOAD_APP_SIZE");
            if (TextUtils.isEmpty(string)) {
                int iMin = (int) (((double) Math.min(this.f72647p, this.f72648q)) * 0.8d);
                if (C23312c.m80016h(getContext())) {
                    iMin = Math.min(iMin, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME);
                }
                this.f72645n = iMin;
                this.f72646o = Math.max(iMin - (iMin / 4), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE);
                requestLayout();
                removeView(this.f72642k);
            }
            AbstractC23206e.m79414b().mo79399a(string, this.f72642k, -1, null);
            this.f72638g.setText(string2);
            this.f72639h.setText(string3);
            this.f72640i.setText(string4);
            Object[] objArr = new Object[3];
            String str2 = "";
            if (TextUtils.isEmpty(string5)) {
                str = "";
            } else {
                str = "备案号:" + string5;
            }
            objArr[0] = str;
            objArr[1] = TextUtils.isEmpty(string5) ? "" : "丨";
            if (!TextUtils.isEmpty(string6)) {
                str2 = "适用年龄:" + string6;
            }
            objArr[2] = str2;
            this.f72641j.setText(new C23173e(String.format("%s%s%s", objArr)).m79165a());
            this.f72644m.m79831a("立即下载");
            try {
                TextView textView = (TextView) findViewById(920101);
                if (textView == null) {
                    return;
                }
                if (j > 0) {
                    C23319j.m80097a(j);
                }
                textView.setText(new C23173e("权限丨隐私丨功能介绍").m79166a(this.f72676e));
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextColor(-8158333);
                textView.setGravity(17);
                textView.setTextSize(TypedValue.applyDimension(0, 10.0f, getContext().getResources().getDisplayMetrics()));
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f72638g.getPaint().setFakeBoldText(true);
            this.f72638g.setMaxLines(1);
            this.f72638g.setTextColor(-13421773);
            this.f72638g.setGravity(17);
            this.f72638g.setTextSize(TypedValue.applyDimension(0, 16.0f, getContext().getResources().getDisplayMetrics()));
            this.f72639h.setTextSize(12.0f);
            this.f72639h.setMaxLines(1);
            this.f72639h.setTextColor(-8158333);
            this.f72639h.setGravity(17);
            this.f72639h.setTextSize(TypedValue.applyDimension(0, 12.0f, getContext().getResources().getDisplayMetrics()));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f72639h.getLayoutParams();
            layoutParams.width = (int) (((double) ((int) this.f72639h.getPaint().measureText(string3))) + (this.f72673b * 19.0d));
            this.f72639h.setLayoutParams(layoutParams);
            this.f72640i.setMaxLines(2);
            TextView textView2 = this.f72640i;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.f72640i.setTextColor(-8158333);
            this.f72640i.setGravity(1);
            this.f72640i.setTextSize(12.0f);
            this.f72641j.setMaxLines(1);
            this.f72641j.setEllipsize(truncateAt);
            this.f72641j.setTextColor(-8158333);
            this.f72641j.setGravity(17);
            this.f72641j.setTextSize(TypedValue.applyDimension(0, 10.0f, getContext().getResources().getDisplayMetrics()));
            this.f72644m.setTextColor(Color.parseColor("#2E5BFF"));
            this.f72644m.setGravity(17);
            this.f72644m.setTextSize(14.0f);
            this.f72644m.setBackground(C23312c.m79972a(getContext(), Color.parseColor("#E8F1FF"), 8));
        }
    }

    public void setText(String str) {
        try {
            a aVar = this.f72644m;
            if (aVar != null) {
                aVar.m79831a(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
