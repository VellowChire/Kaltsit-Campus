package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.je */
/* JADX INFO: loaded from: classes8.dex */
public class C24404je {

    /* JADX INFO: renamed from: a */
    public static int f77768a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public static void m85832a(AbstractC24401jb abstractC24401jb, byte b) {
        m85833a(abstractC24401jb, b, f77768a);
    }

    /* JADX INFO: renamed from: a */
    public static void m85833a(AbstractC24401jb abstractC24401jb, byte b, int i) throws C24394iv {
        if (i <= 0) {
            throw new C24394iv("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b) {
            case 2:
                abstractC24401jb.mo85814a();
                return;
            case 3:
                abstractC24401jb.mo85788a();
                return;
            case 4:
                abstractC24401jb.mo85789a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                abstractC24401jb.mo85801a();
                return;
            case 8:
                abstractC24401jb.mo85790a();
                return;
            case 10:
                abstractC24401jb.mo85792a();
                return;
            case 11:
                abstractC24401jb.mo85800a();
                return;
            case 12:
                abstractC24401jb.mo85797a();
                while (true) {
                    byte b2 = abstractC24401jb.mo85793a().f77753a;
                    if (b2 == 0) {
                        abstractC24401jb.mo85821f();
                        return;
                    } else {
                        m85833a(abstractC24401jb, b2, i - 1);
                        abstractC24401jb.mo85822g();
                    }
                }
                break;
            case 13:
                C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                while (i2 < c24400jaMo85795a.f77764a) {
                    int i3 = i - 1;
                    m85833a(abstractC24401jb, c24400jaMo85795a.f77763a, i3);
                    m85833a(abstractC24401jb, c24400jaMo85795a.f77765b, i3);
                    i2++;
                }
                abstractC24401jb.mo85823h();
                return;
            case 14:
                C24405jf c24405jfMo85796a = abstractC24401jb.mo85796a();
                while (i2 < c24405jfMo85796a.f77770a) {
                    m85833a(abstractC24401jb, c24405jfMo85796a.f77769a, i - 1);
                    i2++;
                }
                abstractC24401jb.mo85825j();
                return;
            case 15:
                C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                while (i2 < c24398izMo85794a.f77757a) {
                    m85833a(abstractC24401jb, c24398izMo85794a.f77756a, i - 1);
                    i2++;
                }
                abstractC24401jb.mo85824i();
                return;
        }
    }
}
