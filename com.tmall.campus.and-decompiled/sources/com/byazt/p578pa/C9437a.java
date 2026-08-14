package com.byazt.p578pa;

import com.byazt.p482kj.AbstractC8632cz;
import com.byazt.p482kj.C8629a;
import com.byazt.p482kj.C8633dt;
import com.byazt.p482kj.C8635g;
import com.byazt.p482kj.C8636h;
import com.byazt.p482kj.C8637i;
import com.byazt.p482kj.C8638jq;
import com.byazt.p482kj.C8639ju;
import com.byazt.p482kj.C8640l;
import com.byazt.p482kj.C8645t;
import com.byazt.p482kj.C8646tn;
import com.byazt.p482kj.C8647vf;
import com.byazt.p482kj.C8648w;
import com.byazt.p482kj.C8649y;
import com.byazt.p482kj.C8650z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10368dt;
import com.byazt.p729vv.EnumC10370t;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.pa.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 574, 63})
public class C9437a {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC10322vf m45084vf(List<InterfaceC10322vf> list, String str, int i) {
        m45082t(list, str, i);
        Deque<InterfaceC10322vf> dequeM45085vf = m45085vf(m45081a(list, str, i));
        if (dequeM45085vf.size() != 1) {
            throw new IllegalStateException();
        }
        return dequeM45085vf.getFirst();
    }

    /* JADX INFO: renamed from: vf */
    private static Deque<InterfaceC10322vf> m45085vf(Deque<InterfaceC10322vf> deque) {
        LinkedList linkedList = new LinkedList();
        for (InterfaceC10322vf interfaceC10322vf : deque) {
            if (!linkedList.isEmpty() && ((InterfaceC10322vf) linkedList.peekLast()).mo39987vf() == EnumC10370t.COLON) {
                linkedList.pollLast();
                InterfaceC10322vf interfaceC10322vf2 = (InterfaceC10322vf) linkedList.pollLast();
                if (((InterfaceC10322vf) linkedList.pollLast()).mo39987vf() != EnumC10370t.QUESTION) {
                    throw new IllegalStateException();
                }
                InterfaceC10322vf interfaceC10322vf3 = (InterfaceC10322vf) linkedList.pollLast();
                C8646tn c8646tn = new C8646tn();
                c8646tn.mo39998vf(interfaceC10322vf3);
                c8646tn.mo39996a(interfaceC10322vf2);
                c8646tn.mo39997t(interfaceC10322vf);
                linkedList.addLast(c8646tn);
            } else {
                linkedList.addLast(interfaceC10322vf);
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: a */
    private static Deque<InterfaceC10322vf> m45081a(List<InterfaceC10322vf> list, String str, int i) {
        LinkedList<InterfaceC10322vf> linkedList = new LinkedList(list);
        int i2 = 5;
        while (i2 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (InterfaceC10322vf interfaceC10322vf : linkedList) {
                if (!linkedList2.isEmpty() && EnumC10370t.m50626vf(((InterfaceC10322vf) linkedList2.peekLast()).mo39987vf()) && ((EnumC10370t) ((InterfaceC10322vf) linkedList2.peekLast()).mo39987vf()).m50627a() == i2) {
                    InterfaceC10322vf interfaceC10322vf2 = (InterfaceC10322vf) linkedList2.pollLast();
                    InterfaceC10322vf interfaceC10322vf3 = (InterfaceC10322vf) linkedList2.pollLast();
                    if (!EnumC10370t.m50626vf(interfaceC10322vf3.mo39987vf()) && !EnumC10370t.m50626vf(interfaceC10322vf.mo39987vf())) {
                        linkedList2.addLast(m45083vf(interfaceC10322vf3, interfaceC10322vf2, interfaceC10322vf));
                    } else {
                        throw new IllegalArgumentException(str.substring(0, i));
                    }
                } else {
                    linkedList2.addLast(interfaceC10322vf);
                }
            }
            i2--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: t */
    private static void m45082t(List<InterfaceC10322vf> list, String str, int i) {
        Iterator<InterfaceC10322vf> it = list.iterator();
        while (it.hasNext()) {
            if (EnumC10368dt.m50622vf(it.next().mo39987vf())) {
                throw new IllegalArgumentException(str.substring(0, i));
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.pa.a$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 574, 125})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f42102vf;

        static {
            int[] iArr = new int[EnumC10370t.values().length];
            f42102vf = iArr;
            try {
                iArr[EnumC10370t.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42102vf[EnumC10370t.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42102vf[EnumC10370t.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42102vf[EnumC10370t.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42102vf[EnumC10370t.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42102vf[EnumC10370t.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42102vf[EnumC10370t.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f42102vf[EnumC10370t.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f42102vf[EnumC10370t.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f42102vf[EnumC10370t.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f42102vf[EnumC10370t.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f42102vf[EnumC10370t.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f42102vf[EnumC10370t.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC10322vf m45083vf(InterfaceC10322vf interfaceC10322vf, InterfaceC10322vf interfaceC10322vf2, InterfaceC10322vf interfaceC10322vf3) {
        AbstractC8632cz c8650z;
        switch (AnonymousClass1.f42102vf[((EnumC10370t) interfaceC10322vf2.mo39987vf()).ordinal()]) {
            case 1:
                c8650z = new C8650z();
                break;
            case 2:
                c8650z = new C8638jq();
                break;
            case 3:
                c8650z = new C8647vf();
                break;
            case 4:
                c8650z = new C8639ju();
                break;
            case 5:
                c8650z = new C8640l();
                break;
            case 6:
                c8650z = new C8633dt();
                break;
            case 7:
                c8650z = new C8636h();
                break;
            case 8:
                c8650z = new C8648w();
                break;
            case 9:
                c8650z = new C8635g();
                break;
            case 10:
                c8650z = new C8637i();
                break;
            case 11:
                c8650z = new C8649y();
                break;
            case 12:
                c8650z = new C8629a();
                break;
            case 13:
                c8650z = new C8645t();
                break;
            default:
                throw new UnsupportedOperationException(interfaceC10322vf2.mo39987vf().toString());
        }
        c8650z.m39991vf(interfaceC10322vf);
        c8650z.m39990a(interfaceC10322vf3);
        return c8650z;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45086vf(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
