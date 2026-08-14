package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23173e {

    /* JADX INFO: renamed from: a */
    private int f72073a = 1;

    /* JADX INFO: renamed from: b */
    private String f72074b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo79168a();

        /* JADX INFO: renamed from: b */
        void mo79169b();

        /* JADX INFO: renamed from: c */
        void mo79170c();

        /* JADX INFO: renamed from: d */
        void mo79171d();
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.e$b */
    public class b implements a {

        /* JADX INFO: renamed from: a */
        private InterfaceC23412b f72075a;

        /* JADX INFO: renamed from: b */
        private AbstractViewOnClickListenerC23267f.a f72076b;

        public b() {
        }

        public b(AbstractViewOnClickListenerC23267f.a aVar) {
            this.f72076b = aVar;
        }

        public b(InterfaceC23412b interfaceC23412b) {
            this.f72075a = interfaceC23412b;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.C23173e.a
        /* JADX INFO: renamed from: a */
        public void mo79168a() {
            InterfaceC23412b interfaceC23412b = this.f72075a;
            if (interfaceC23412b != null) {
                interfaceC23412b.mo78854i(0);
            }
            AbstractViewOnClickListenerC23267f.a aVar = this.f72076b;
            if (aVar != null) {
                aVar.mo78769a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.C23173e.a
        /* JADX INFO: renamed from: b */
        public void mo79169b() {
            InterfaceC23412b interfaceC23412b = this.f72075a;
            if (interfaceC23412b != null) {
                interfaceC23412b.mo78850b(0);
            }
            AbstractViewOnClickListenerC23267f.a aVar = this.f72076b;
            if (aVar != null) {
                aVar.mo78772b();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.C23173e.a
        /* JADX INFO: renamed from: c */
        public void mo79170c() {
            InterfaceC23412b interfaceC23412b = this.f72075a;
            if (interfaceC23412b != null) {
                interfaceC23412b.mo78853f(0);
            }
            AbstractViewOnClickListenerC23267f.a aVar = this.f72076b;
            if (aVar != null) {
                aVar.mo78774c();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.C23173e.a
        /* JADX INFO: renamed from: d */
        public void mo79171d() {
            InterfaceC23412b interfaceC23412b = this.f72075a;
            if (interfaceC23412b != null) {
                interfaceC23412b.mo78846a(0, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.e$c */
    public static class c extends ClickableSpan {

        /* JADX INFO: renamed from: a */
        private int f72078a;

        /* JADX INFO: renamed from: b */
        private InterfaceC23412b f72079b;

        /* JADX INFO: renamed from: c */
        private a f72080c;

        /* JADX INFO: renamed from: d */
        private AbstractViewOnClickListenerC23267f.a f72081d;

        public c(int i) {
            this.f72078a = i;
        }

        public c(int i, a aVar) {
            this.f72078a = i;
            this.f72080c = aVar;
        }

        public c(int i, AbstractViewOnClickListenerC23267f.a aVar) {
            this.f72078a = i;
            this.f72081d = aVar;
        }

        public c(int i, InterfaceC23412b interfaceC23412b) {
            this.f72078a = i;
            this.f72079b = interfaceC23412b;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            a aVar;
            int i = this.f72078a;
            if (i == 1) {
                a aVar2 = this.f72080c;
                if (aVar2 != null) {
                    aVar2.mo79170c();
                    return;
                }
                return;
            }
            if (i == 2) {
                a aVar3 = this.f72080c;
                if (aVar3 != null) {
                    aVar3.mo79168a();
                    return;
                }
                return;
            }
            if (i == 3) {
                a aVar4 = this.f72080c;
                if (aVar4 != null) {
                    aVar4.mo79169b();
                    return;
                }
                return;
            }
            if (i != 0 || (aVar = this.f72080c) == null) {
                return;
            }
            aVar.mo79171d();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }
    }

    public C23173e(String str) {
        this.f72074b = str;
    }

    /* JADX INFO: renamed from: a */
    private SpannableStringBuilder m79161a(b bVar) {
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(this.f72074b);
        int iIndexOf = this.f72074b.indexOf("权限丨");
        int iIndexOf2 = this.f72074b.indexOf("丨隐私丨");
        int iIndexOf3 = this.f72074b.indexOf("丨功能介绍");
        spannableStringBuilderValueOf.setSpan(new c(1, bVar), iIndexOf, iIndexOf + 1, 33);
        spannableStringBuilderValueOf.setSpan(new c(2, bVar), iIndexOf2 + 1, iIndexOf2 + 3, 33);
        spannableStringBuilderValueOf.setSpan(new c(3, bVar), iIndexOf3 + 1, iIndexOf3 + 4, 33);
        int iIndexOf4 = 0;
        spannableStringBuilderValueOf.setSpan(new c(0, bVar), 0, iIndexOf, 33);
        int i = 10;
        while (true) {
            if (iIndexOf4 == -1 && i >= 0) {
                return spannableStringBuilderValueOf;
            }
            i--;
            iIndexOf4 = this.f72074b.indexOf("丨", iIndexOf4 + 1);
            if (iIndexOf4 != -1) {
                spannableStringBuilderValueOf.setSpan(new StyleSpan(1), iIndexOf4, iIndexOf4 + 1, 18);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static TextView m79162a(Context context) {
        return m79163a(context, 0);
    }

    /* JADX INFO: renamed from: a */
    public static TextView m79163a(Context context, int i) {
        int iM80173g = C23326q.m80161a().m80173g(context);
        double dM80168a = C23326q.m80161a().m80168a(context);
        float f = context.getApplicationContext().getResources().getConfiguration().fontScale;
        if (f < 1.0f) {
            f = 1.0f;
        }
        int iMin = (int) Math.min(((((double) iM80173g) / Math.sqrt(Math.exp(dM80168a))) / ((double) f)) / 28.0d, 12.0f / f);
        if (i > 0) {
            iMin -= i;
        }
        TextView textView = new TextView(context);
        textView.setId(920101);
        textView.setGravity(80);
        textView.setTextSize(iMin);
        textView.setTextColor(-1);
        textView.setMaxLines(6);
        textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        if (i == 0) {
            textView.setLetterSpacing(0.1f);
            textView.setLineSpacing(2.0f, 1.2f);
        }
        return textView;
    }

    /* JADX INFO: renamed from: b */
    private SpannableStringBuilder m79164b() {
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(this.f72074b);
        int iIndexOf = 0;
        int i = 10;
        while (true) {
            if (iIndexOf == -1 && i >= 0) {
                return spannableStringBuilderValueOf;
            }
            i--;
            iIndexOf = this.f72074b.indexOf("丨", iIndexOf + 1);
            if (iIndexOf != -1) {
                spannableStringBuilderValueOf.setSpan(new StyleSpan(1), iIndexOf, iIndexOf + 1, 18);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public SpannableStringBuilder m79165a() {
        new b();
        return m79164b();
    }

    /* JADX INFO: renamed from: a */
    public SpannableStringBuilder m79166a(AbstractViewOnClickListenerC23267f.a aVar) {
        return m79161a(new b(aVar));
    }

    /* JADX INFO: renamed from: a */
    public SpannableStringBuilder m79167a(InterfaceC23412b interfaceC23412b) {
        return m79161a(new b(interfaceC23412b));
    }
}
