package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.e */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23266e extends AbstractViewOnClickListenerC23267f implements View.OnClickListener {

    /* JADX INFO: renamed from: g */
    private TextView f72656g;

    /* JADX INFO: renamed from: h */
    private TextView f72657h;

    /* JADX INFO: renamed from: i */
    private TextView f72658i;

    /* JADX INFO: renamed from: j */
    private TextView f72659j;

    /* JADX INFO: renamed from: k */
    private ImageView f72660k;

    /* JADX INFO: renamed from: l */
    private String f72661l;

    /* JADX INFO: renamed from: m */
    private String f72662m;

    /* JADX INFO: renamed from: n */
    private String f72663n;

    /* JADX INFO: renamed from: o */
    private String f72664o;

    /* JADX INFO: renamed from: p */
    private String f72665p;

    /* JADX INFO: renamed from: q */
    private String f72666q;

    /* JADX INFO: renamed from: r */
    private String f72667r;

    /* JADX INFO: renamed from: s */
    private String f72668s;

    /* JADX INFO: renamed from: t */
    private String f72669t;

    /* JADX INFO: renamed from: u */
    private int f72670u;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC23266e.this.m79833c();
        }
    }

    public ViewOnClickListenerC23266e(Context context) {
        super(context);
        this.f72661l = "再看%s秒，即可获取奖励";
        this.f72662m = "仅需再浏览%s秒，并点击一下广告，即可获取奖励";
        this.f72663n = "只需点击一下广告，即可获取奖励";
        this.f72664o = "仅需再浏览%s秒，点击并跳转广告，即可获取奖励";
        this.f72665p = "只需点击并跳转广告，即可获取奖励";
        this.f72666q = "再浏览%s秒或%s秒后点击一下广告，即可获取奖励";
        this.f72667r = "再浏览%s秒或%s秒后点击并跳转广告，即可获取奖励";
        this.f72668s = "再浏览%s秒或点击一下广告，即可获取奖励";
        this.f72669t = "再浏览%s秒或点击并跳转广告，即可获取奖励";
        this.f72670u = (int) (((double) Math.min(C23326q.m80161a().m80174h(context), C23326q.m80161a().m80169c(context))) * 0.75d);
        this.f72656g = new TextView(getContext());
        this.f72657h = new TextView(getContext());
        this.f72658i = new TextView(getContext());
        this.f72659j = new TextView(getContext());
        this.f72660k = new ImageView(getContext());
        this.f72656g.setId(10002);
        this.f72657h.setId(10003);
        this.f72658i.setId(10004);
        this.f72659j.setId(10005);
        this.f72660k.setId(10006);
        this.f72660k.setVisibility(4);
        this.f72658i.setTextColor(-1);
        this.f72658i.setBackground(C23312c.m79972a(getContext(), -12542209, 6));
        this.f72659j.setTextColor(-8158333);
        setBackground(C23312c.m79972a(getContext(), -1, 32));
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m79833c() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) this.f72670u) * 0.9d), -2);
        int i = this.f72670u;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (((double) i) * 0.9d), i / 6);
        this.f72658i.setZ(4.0f);
        addView(this.f72656g, layoutParams);
        addView(this.f72658i, layoutParams2);
        addView(this.f72659j, layoutParams2);
        addView(this.f72660k);
        this.f72660k.setOnClickListener(this);
        this.f72658i.setOnClickListener(this);
        this.f72659j.setOnClickListener(this);
        setOnClickListener(this);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79815a(Dialog dialog, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72675d = dialog;
        this.f72676e = aVar;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79816a(C23320k c23320k, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72674c = c23320k;
        this.f72676e = aVar;
    }

    public int getContentHeight() {
        return this.f72670u;
    }

    public int getContentWidth() {
        return this.f72670u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new a(), 50L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractViewOnClickListenerC23267f.a aVar;
        switch (view.getId()) {
            case 10004:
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
                    aVar2.mo78771a(null, null);
                }
                aVar = this.f72676e;
                if (aVar == null) {
                    return;
                }
                break;
            case 10005:
                C23320k c23320k2 = this.f72674c;
                if (c23320k2 != null && c23320k2.m80119b()) {
                    this.f72674c.m80116a();
                }
                Dialog dialog2 = this.f72675d;
                if (dialog2 != null && dialog2.isShowing()) {
                    this.f72675d.dismiss();
                }
                AbstractViewOnClickListenerC23267f.a aVar3 = this.f72676e;
                if (aVar3 != null) {
                    aVar3.mo78770a(null);
                }
                aVar = this.f72676e;
                if (aVar == null) {
                    return;
                }
                break;
            case 10006:
                C23320k c23320k3 = this.f72674c;
                if (c23320k3 != null && c23320k3.m80119b()) {
                    this.f72674c.m80116a();
                }
                Dialog dialog3 = this.f72675d;
                if (dialog3 != null && dialog3.isShowing()) {
                    this.f72675d.dismiss();
                }
                aVar = this.f72676e;
                if (aVar == null) {
                    return;
                }
                break;
            default:
                return;
        }
        aVar.mo78773b(null);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int bottom;
        int i10;
        int i11;
        int bottom2;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            switch (childAt.getId()) {
                case 10002:
                    if (this.f72656g.getLineCount() == 1) {
                        int i13 = this.f72670u;
                        double d = i13;
                        i5 = (int) (0.05d * d);
                        i6 = i13 / 6;
                        i7 = (int) (d * 0.95d);
                        i8 = (i13 / 8) + i6;
                    } else {
                        int i14 = this.f72670u;
                        double d2 = i14;
                        i5 = (int) (0.05d * d2);
                        i6 = i14 / 8;
                        i7 = (int) (d2 * 0.95d);
                        i8 = (i14 / 6) + i6;
                    }
                    childAt.layout(i5, i6, i7, i8);
                    continue;
                    break;
                case 10003:
                default:
                    break;
                case 10004:
                    double d3 = this.f72670u;
                    i9 = (int) ((d3 - (d3 * 0.9d)) / 2.0d);
                    int bottom3 = findViewById(10002).getBottom();
                    int i15 = this.f72670u;
                    bottom = bottom3 + (i15 / 12);
                    double d4 = i15;
                    i10 = (int) ((d4 + (0.9d * d4)) / 2.0d);
                    int bottom4 = findViewById(10002).getBottom();
                    i11 = this.f72670u;
                    bottom2 = bottom4 + (i11 / 12);
                    break;
                case 10005:
                    double d5 = this.f72670u;
                    i9 = (int) ((d5 - (d5 * 0.9d)) / 2.0d);
                    bottom = findViewById(10004).getBottom();
                    double d6 = this.f72670u;
                    i10 = (int) ((d6 + (0.9d * d6)) / 2.0d);
                    bottom2 = findViewById(10004).getBottom();
                    i11 = this.f72670u;
                    break;
                case 10006:
                    int i16 = this.f72670u;
                    int i17 = i16 / 30;
                    int i18 = i16 - i17;
                    int i19 = i16 / 11;
                    childAt.layout(i18 - i19, i17, i18, i19 + i17);
                    continue;
                    break;
            }
            childAt.layout(i9, bottom, i10, bottom2 + (i11 / 6));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f72670u;
        setMeasuredDimension(i3, (int) (((double) i3) * 0.75d));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x002a. Please report as an issue. */
    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    public void setData(Bundle bundle) {
        TextView textView;
        String str;
        StringBuilder sb;
        String string;
        TextView textView2;
        String str2;
        String str3;
        SpannableStringBuilder spannableStringBuilderM79977a;
        SpannableStringBuilder spannableStringBuilderM79977a2;
        String str4;
        String str5;
        String str6;
        StringBuilder sb2;
        String string2 = bundle.getString("TITLE");
        String string3 = bundle.getString("TITLE2");
        int i = bundle.getInt("TITLE_TEMP");
        this.f72658i.setText("继续观看");
        switch (i) {
            case 0:
                textView = this.f72656g;
                str = String.format(this.f72661l, string2);
                sb = new StringBuilder();
                sb.append("((");
                sb.append(string2);
                sb.append(")|(奖励))");
                string = sb.toString();
                spannableStringBuilderM79977a = C23312c.m79977a(str, string, "#EE0000");
                textView.setText(spannableStringBuilderM79977a);
                break;
            case 1:
                textView = this.f72656g;
                str = String.format(this.f72662m, string2);
                sb = new StringBuilder();
                sb.append("((");
                sb.append(string2);
                sb.append(")|(奖励))");
                string = sb.toString();
                spannableStringBuilderM79977a = C23312c.m79977a(str, string, "#EE0000");
                textView.setText(spannableStringBuilderM79977a);
                break;
            case 2:
                textView2 = this.f72656g;
                str2 = this.f72663n;
                str3 = "((点击)|(奖励))";
                spannableStringBuilderM79977a2 = C23312c.m79977a(str2, str3, "#EE0000");
                textView2.setText(spannableStringBuilderM79977a2);
                this.f72658i.setText("查看详情");
                break;
            case 3:
                textView = this.f72656g;
                str = String.format(this.f72664o, string2);
                string = "((" + string2 + ")|(点击)|(跳转)|(奖励))";
                spannableStringBuilderM79977a = C23312c.m79977a(str, string, "#EE0000");
                textView.setText(spannableStringBuilderM79977a);
                break;
            case 4:
                textView2 = this.f72656g;
                str2 = this.f72665p;
                str3 = "((点击)|(跳转)|(奖励))";
                spannableStringBuilderM79977a2 = C23312c.m79977a(str2, str3, "#EE0000");
                textView2.setText(spannableStringBuilderM79977a2);
                this.f72658i.setText("查看详情");
                break;
            case 5:
                this.f72660k.setVisibility(0);
                textView = this.f72656g;
                str4 = String.format(this.f72666q, string2, string3);
                str5 = "((" + string2 + ")|(" + string3 + ")|(点击)|(奖励))";
                spannableStringBuilderM79977a = C23312c.m79977a(str4, str5, "#EE0000");
                textView.setText(spannableStringBuilderM79977a);
                break;
            case 6:
                this.f72660k.setVisibility(0);
                textView2 = this.f72656g;
                str6 = String.format(this.f72668s, string2);
                sb2 = new StringBuilder();
                sb2.append("((");
                sb2.append(string2);
                sb2.append(")|(点击)|(奖励))");
                spannableStringBuilderM79977a2 = C23312c.m79977a(str6, sb2.toString(), "#EE0000");
                textView2.setText(spannableStringBuilderM79977a2);
                this.f72658i.setText("查看详情");
                break;
            case 7:
                this.f72660k.setVisibility(0);
                textView = this.f72656g;
                str4 = String.format(this.f72667r, string2, string3);
                str5 = "((" + string2 + ")|(" + string3 + ")|(点击)|(跳转)|(奖励))";
                spannableStringBuilderM79977a = C23312c.m79977a(str4, str5, "#EE0000");
                textView.setText(spannableStringBuilderM79977a);
                break;
            case 8:
                this.f72660k.setVisibility(0);
                textView2 = this.f72656g;
                str6 = String.format(this.f72669t, string2);
                sb2 = new StringBuilder();
                sb2.append("((");
                sb2.append(string2);
                sb2.append(")|(点击)|(奖励))");
                spannableStringBuilderM79977a2 = C23312c.m79977a(str6, sb2.toString(), "#EE0000");
                textView2.setText(spannableStringBuilderM79977a2);
                this.f72658i.setText("查看详情");
                break;
        }
        this.f72659j.setText("坚持退出");
        this.f72658i.setSingleLine();
        TextView textView3 = this.f72658i;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.f72656g.setEllipsize(truncateAt);
        this.f72657h.setEllipsize(truncateAt);
        this.f72658i.setGravity(17);
        this.f72659j.setGravity(17);
        this.f72656g.setMaxLines(2);
        this.f72657h.setMaxLines(3);
        this.f72656g.setTextColor(-13421773);
        this.f72657h.setTextColor(-8158333);
        this.f72656g.setGravity(17);
        this.f72657h.setGravity(17);
        this.f72656g.setTextSize(17.0f);
        this.f72658i.setTextSize(18.0f);
        this.f72659j.setTextSize(18.0f);
        this.f72660k.setImageDrawable(C23180l.m79245a("ubix/ic_close.webp"));
    }
}
