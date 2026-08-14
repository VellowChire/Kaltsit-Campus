package com.ubixnow.ooooo;

/* JADX INFO: renamed from: com.ubixnow.ooooo.m */
/* JADX INFO: compiled from: AbsNetProcessor.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23650m implements InterfaceC23656q {
    private OooO0O0 OooO00o = OooO0O0.REQUESTAD;
    private C23659t OooO0O0 = null;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.m$OooO00o */
    /* JADX INFO: compiled from: AbsNetProcessor.java */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            OooO0O0.values();
            int[] iArr = new int[3];
            OooO00o = iArr;
            try {
                iArr[OooO0O0.REQUESTAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0O0.INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubixnow.ooooo.m$OooO0O0 */
    /* JADX INFO: compiled from: AbsNetProcessor.java */
    public enum OooO0O0 {
        REQUESTAD,
        TRACKING,
        INIT
    }

    public abstract AbstractC23651n OooO00o();

    public void OooO00o(C23659t c23659t) {
        this.OooO0O0 = c23659t;
    }

    public void OooO0O0() {
        AbstractC23651n abstractC23651nOooO00o = OooO00o();
        this.OooO00o = OooO0OO();
        abstractC23651nOooO00o.OooO00o(this);
        C23659t c23659t = this.OooO0O0;
        if (c23659t != null) {
            c23659t.OooO00o(abstractC23651nOooO00o);
            return;
        }
        int iOrdinal = this.OooO00o.ordinal();
        if (iOrdinal == 0) {
            C23660u.OooO0OO().OooO0OO(abstractC23651nOooO00o);
        } else if (iOrdinal != 2) {
            C23660u.OooO00o().OooO0OO(abstractC23651nOooO00o);
        } else {
            C23660u.OooO0o0().OooO0OO(abstractC23651nOooO00o);
        }
    }

    public abstract OooO0O0 OooO0OO();
}
