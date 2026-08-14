package com.kwad.components.p890ad.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.InterfaceC14208d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class KsPriceView extends TextView implements InterfaceC14208d {

    /* JADX INFO: renamed from: Ol */
    private static String f58426Ol = "¥%s 到手约 ¥%s";

    /* JADX INFO: renamed from: Om */
    private static String f58427Om = "¥%s  ¥%s";

    /* JADX INFO: renamed from: On */
    private static String f58428On = "¥%s";

    /* JADX INFO: renamed from: Ok */
    private C13564a f58429Ok;

    /* JADX INFO: renamed from: Oo */
    private String f58430Oo;

    /* JADX INFO: renamed from: Op */
    private String f58431Op;

    /* JADX INFO: renamed from: Oq */
    private boolean f58432Oq;

    public KsPriceView(Context context) {
        super(context);
        this.f58429Ok = new C13564a();
        m62938A(context);
    }

    public KsPriceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58429Ok = new C13564a();
        m62938A(context);
    }

    public KsPriceView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f58429Ok = new C13564a();
        m62938A(context);
    }

    @RequiresApi(api = 21)
    public KsPriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f58429Ok = new C13564a();
        m62938A(context);
    }

    /* JADX INFO: renamed from: A */
    private void m62938A(Context context) {
        setMaxLines(1);
        this.f58429Ok.f58435Ot = context.getResources().getColor(C14385R.color.ksad_reward_main_color);
        this.f58429Ok.f58436Ou = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_order_price_size);
        this.f58429Ok.f58437Ov = context.getResources().getColor(C14385R.color.ksad_reward_original_price);
        this.f58429Ok.f58438Ow = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_order_original_price_size);
        this.f58429Ok.f58433Or = context.getResources().getColor(C14385R.color.ksad_reward_main_color);
        this.f58429Ok.f58434Os = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_order_price_size);
    }

    @NonNull
    public C13564a getConfig() {
        return this.f58429Ok;
    }

    /* JADX INFO: renamed from: h */
    public final void m62941h(String str, String str2) {
        m62940d(str, str2, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m62940d(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        this.f58430Oo = str;
        this.f58431Op = str2;
        this.f58432Oq = z;
        SpannableString spannableStringM62939a = null;
        if (TextUtils.isEmpty(str2)) {
            this.f58431Op = null;
        }
        if (str != null && str.startsWith("¥")) {
            str = str.replaceFirst("¥", "");
        }
        setTextColor(this.f58429Ok.m62953ow());
        try {
            spannableStringM62939a = m62939a(str, this.f58431Op, z, this.f58429Ok);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        if (spannableStringM62939a != null) {
            setText(spannableStringM62939a);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static SpannableString m62939a(String str, @Nullable String str2, boolean z, C13564a c13564a) {
        String str3;
        if (str2 == null) {
            str3 = String.format(f58428On, str);
        } else {
            str3 = String.format(z ? f58427Om : f58426Ol, str, str2);
        }
        SpannableString spannableString = new SpannableString(str3);
        if (str3.startsWith("¥")) {
            spannableString.setSpan(new ForegroundColorSpan(c13564a.m62951oA()), 0, 1, 17);
            spannableString.setSpan(new AbsoluteSizeSpan(c13564a.m62952oB()), 0, 1, 17);
        }
        int iIndexOf = str3.indexOf(str);
        if (iIndexOf < 0) {
            return null;
        }
        int length = str.length() + iIndexOf;
        spannableString.setSpan(new ForegroundColorSpan(c13564a.m62953ow()), iIndexOf, length, 18);
        spannableString.setSpan(new AbsoluteSizeSpan(c13564a.m62955oy()), iIndexOf, length, 18);
        if (str2 != null) {
            int iLastIndexOf = str3.lastIndexOf(str2) - 1;
            int length2 = str2.length() + 1 + iLastIndexOf;
            spannableString.setSpan(new ForegroundColorSpan(c13564a.m62954ox()), iLastIndexOf, length2, 18);
            spannableString.setSpan(new AbsoluteSizeSpan(c13564a.m62956oz()), iLastIndexOf, length2, 18);
            spannableString.setSpan(new StrikethroughSpan(), iLastIndexOf, length2, 18);
        }
        return spannableString;
    }

    @Override // com.kwad.components.core.widget.InterfaceC14208d
    /* JADX INFO: renamed from: a */
    public final void mo62171a(C14209e c14209e) {
        this.f58429Ok.f58435Ot = c14209e.m65483zX();
        m62940d(this.f58430Oo, this.f58431Op, this.f58432Oq);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.widget.KsPriceView$a */
    public static class C13564a {

        /* JADX INFO: renamed from: Or */
        private int f58433Or;

        /* JADX INFO: renamed from: Os */
        private int f58434Os;

        /* JADX INFO: renamed from: Ot */
        private int f58435Ot;

        /* JADX INFO: renamed from: Ou */
        private int f58436Ou;

        /* JADX INFO: renamed from: Ov */
        private int f58437Ov;

        /* JADX INFO: renamed from: Ow */
        private int f58438Ow;

        /* JADX INFO: renamed from: ow */
        public final int m62953ow() {
            return this.f58435Ot;
        }

        /* JADX INFO: renamed from: ox */
        public final int m62954ox() {
            return this.f58437Ov;
        }

        /* JADX INFO: renamed from: oy */
        public final int m62955oy() {
            return this.f58436Ou;
        }

        /* JADX INFO: renamed from: oz */
        public final int m62956oz() {
            return this.f58438Ow;
        }

        /* JADX INFO: renamed from: oA */
        public final int m62951oA() {
            return this.f58433Or;
        }

        /* JADX INFO: renamed from: oB */
        public final int m62952oB() {
            return this.f58434Os;
        }

        /* JADX INFO: renamed from: aE */
        public final C13564a m62948aE(int i) {
            this.f58434Os = i;
            return this;
        }

        /* JADX INFO: renamed from: aF */
        public final C13564a m62949aF(int i) {
            this.f58437Ov = i;
            return this;
        }

        /* JADX INFO: renamed from: aG */
        public final C13564a m62950aG(int i) {
            this.f58438Ow = i;
            return this;
        }
    }
}
