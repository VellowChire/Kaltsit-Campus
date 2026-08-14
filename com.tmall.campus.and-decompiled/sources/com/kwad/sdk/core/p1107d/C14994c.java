package com.kwad.sdk.core.p1107d;

import android.util.Log;
import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.sdk.commercial.p1094g.C14490a;
import com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.core.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14994c {
    public static boolean aSP = true;
    private static boolean aSQ = C14991a.f59609pe.booleanValue();
    private static final InterfaceC14992a aSR = new C14993b();
    private static final List<InterfaceC14992a> aSS = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.kwad.sdk.core.d.c$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo68258b(InterfaceC14992a interfaceC14992a);
    }

    @ForInvoker(methodId = "registerLogger")
    /* JADX INFO: renamed from: Me */
    private static void m68240Me() {
        C14490a.register();
    }

    /* JADX INFO: renamed from: a */
    public static void m68244a(InterfaceC14992a interfaceC14992a) {
        List<InterfaceC14992a> list = aSS;
        if (list.contains(interfaceC14992a)) {
            return;
        }
        list.add(interfaceC14992a);
    }

    public static void init(boolean z) {
        aSP = z;
        List<InterfaceC14992a> list = aSS;
        list.clear();
        list.add(aSR);
        m68240Me();
    }

    /* JADX INFO: renamed from: a */
    private static void m68245a(a aVar) {
        for (InterfaceC14992a interfaceC14992a : aSS) {
            if (interfaceC14992a != null) {
                try {
                    aVar.mo68258b(interfaceC14992a);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eI */
    public static String m68251eI(String str) {
        return "KSAd_" + str;
    }

    /* JADX INFO: renamed from: eJ */
    private static String m68252eJ(String str) {
        return str + TextNode.PADDING_TEXT + m68239DH();
    }

    /* JADX INFO: renamed from: d */
    public static void m68247d(String str, String str2) {
        m68242V(m68251eI(str), m68252eJ(str2));
    }

    /* JADX INFO: renamed from: d */
    public static void m68248d(String str, Throwable th) {
        m68247d(str, th.getMessage());
    }

    /* JADX INFO: renamed from: U */
    private static void m68241U(final String str, final String str2) {
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.1
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65523d(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    private static void m68242V(String str, String str2) {
        if (str2 != null && str2.length() > 4000) {
            m68241U(str, str2.substring(0, 4000));
            m68242V(str, str2.substring(4000));
        } else {
            m68241U(str, str2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m68255v(final String str, String str2) {
        final String strM68252eJ = m68252eJ(str2);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.4
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65526v(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public static void m68243W(final String str, String str2) {
        final String strM68252eJ = m68252eJ(str2);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.5
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65527v(C14994c.m68251eI(str), strM68252eJ, true);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static void m68254i(final String str, String str2) {
        final String strM68252eJ = m68252eJ(str2);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.6
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65525i(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static void m68256w(final String str, String str2) {
        final String strM68252eJ = m68252eJ(str2);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.7
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65528w(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static void m68257w(final String str, Throwable th) {
        final String strM68252eJ = m68252eJ(Log.getStackTraceString(th));
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.8
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65529w(C14994c.m68251eI(str), strM68252eJ, C14991a.f59609pe.booleanValue());
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static void m68249e(final String str, String str2) {
        final String strM68252eJ = m68252eJ(str2);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.9
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65524e(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m68246c(final String str, String str2, String str3) {
        final String strM68252eJ = m68252eJ(str2 + '\n' + str3);
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.10
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65524e(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static void m68250e(final String str, String str2, Throwable th) {
        final String strM68252eJ = m68252eJ(str2 + '\n' + Log.getStackTraceString(th));
        m68245a(new a() { // from class: com.kwad.sdk.core.d.c.11
            @Override // com.kwad.sdk.core.p1107d.C14994c.a
            /* JADX INFO: renamed from: b */
            public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                interfaceC14992a.mo65524e(C14994c.m68251eI(str), strM68252eJ);
            }
        });
    }

    public static void printStackTrace(final Throwable th) {
        if (th != null) {
            m68245a(new a() { // from class: com.kwad.sdk.core.d.c.2
                @Override // com.kwad.sdk.core.p1107d.C14994c.a
                /* JADX INFO: renamed from: b */
                public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                    interfaceC14992a.printStackTraceOnly(th);
                }
            });
        }
        if (C14991a.f59609pe.booleanValue()) {
            throw new RuntimeException(th);
        }
    }

    public static void printStackTraceOnly(final Throwable th) {
        if (th != null) {
            m68245a(new a() { // from class: com.kwad.sdk.core.d.c.3
                @Override // com.kwad.sdk.core.p1107d.C14994c.a
                /* JADX INFO: renamed from: b */
                public final void mo68258b(InterfaceC14992a interfaceC14992a) {
                    interfaceC14992a.printStackTraceOnly(th);
                }
            });
        }
    }

    /* JADX INFO: renamed from: DH */
    private static String m68239DH() {
        int lineNumber;
        String fileName;
        if (!aSQ) {
            return "";
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length <= 3) {
            lineNumber = -1;
            fileName = "unknown";
        } else {
            fileName = stackTrace[3].getFileName();
            lineNumber = stackTrace[3].getLineNumber();
        }
        return "(" + fileName + ':' + lineNumber + DinamicTokenizer.TokenRPR;
    }
}
