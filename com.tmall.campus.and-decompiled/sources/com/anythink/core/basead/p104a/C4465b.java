package com.anythink.core.basead.p104a;

import android.util.Log;
import com.anythink.core.basead.adx.api.IATAdxHandler;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p109c.p113d.C4515c;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.basead.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4465b implements IATAdxHandler {

    /* JADX INFO: renamed from: a */
    public static String f10407a = "anythink_adx_handler";

    /* JADX INFO: renamed from: b */
    private C4605ad f10408b;

    /* JADX INFO: renamed from: c */
    private C4652bx f10409c;

    /* JADX INFO: renamed from: d */
    private C4672n f10410d;

    /* JADX INFO: renamed from: e */
    private boolean f10411e;

    /* JADX INFO: renamed from: f */
    private boolean f10412f;

    public C4465b(C4605ad c4605ad, C4652bx c4652bx, C4672n c4672n) {
        this.f10408b = c4605ad;
        this.f10409c = c4652bx;
        this.f10410d = c4672n;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:17:0x002d, B:19:0x0036, B:27:0x0052, B:29:0x005c, B:30:0x0060, B:32:0x006a, B:24:0x004c, B:34:0x007b, B:35:0x0085, B:37:0x0089, B:38:0x008c, B:21:0x003e), top: B:48:0x002d, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:17:0x002d, B:19:0x0036, B:27:0x0052, B:29:0x005c, B:30:0x0060, B:32:0x006a, B:24:0x004c, B:34:0x007b, B:35:0x0085, B:37:0x0089, B:38:0x008c, B:21:0x003e), top: B:48:0x002d, outer: #2, inners: #1 }] */
    @Override // com.anythink.core.basead.adx.api.IATAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void notifyWin(Map<String, Object> map) {
        C4661cf c4661cf;
        if (this.f10411e) {
            Log.e(f10407a, "notifyWin: win or loss has been sent, do anything");
            return;
        }
        this.f10411e = true;
        if (this.f10408b != null && this.f10409c != null) {
            Log.i(f10407a, "notifyWin, extraMap: ".concat(String.valueOf(map)));
            try {
                C4605ad c4605ad = this.f10408b;
                C4652bx c4652bx = this.f10409c;
                String string = "";
                Double dValueOf = null;
                if (map != null) {
                    Object obj = map.get("second_price");
                    if (obj != null) {
                        try {
                            dValueOf = Double.valueOf(Double.parseDouble(obj.toString()));
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    Object obj2 = map.get("bidding_name");
                    if (obj2 instanceof String) {
                        string = obj2.toString();
                    }
                    Object obj3 = map.get("waterfall_info");
                    if (obj3 instanceof String) {
                        C4550d.m8063a().m8067a(this.f10410d.m9532aO(), (String) obj3);
                    }
                    if (dValueOf == null) {
                    }
                    c4661cf = c4605ad.f12472v;
                    if (c4661cf != null) {
                    }
                    C4515c.m7691a(c4605ad, c4652bx, 4);
                    return;
                }
                if (dValueOf == null) {
                    dValueOf = Double.valueOf(C5201o.m14603a(c4652bx));
                    string = "TopOn";
                }
                c4661cf = c4605ad.f12472v;
                if (c4661cf != null) {
                    c4661cf.m9938a(dValueOf, string);
                }
                C4515c.m7691a(c4605ad, c4652bx, 4);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6 A[Catch: all -> 0x0071, PHI: r2
  0x00d6: PHI (r2v7 java.lang.String) = (r2v6 java.lang.String), (r2v5 java.lang.String), (r2v8 java.lang.String), (r2v8 java.lang.String) binds: [B:45:0x00d3, B:39:0x00b0, B:41:0x00cc, B:42:0x00ce] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:22:0x0061, B:30:0x0078, B:32:0x0087, B:34:0x0091, B:35:0x0095, B:37:0x009f, B:46:0x00d6, B:45:0x00d3, B:38:0x00ae, B:40:0x00b2, B:42:0x00ce), top: B:56:0x0061, outer: #2, inners: #1 }] */
    @Override // com.anythink.core.basead.adx.api.IATAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void notifyLose(IATAdxHandler.LOSS_REASON loss_reason, double d, Map<String, Object> map) {
        String str;
        if (this.f10411e) {
            Log.e(f10407a, "notifyWin: win or loss has been sent, do anything");
            return;
        }
        this.f10411e = true;
        if (this.f10408b != null && this.f10409c != null) {
            if (d <= 0.0d) {
                Log.e(f10407a, "notifyLose, winnerPrice: " + d + " <= 0, do nothing");
                return;
            }
            Log.i(f10407a, "notifyLose, lossCode: " + loss_reason + ", winnerPrice: " + d + ", extraMap: " + map);
            try {
                int i = AnonymousClass1.f10413a[loss_reason.ordinal()];
                if (i == 1) {
                    str = "100";
                } else if (i == 2) {
                    str = "102";
                } else {
                    str = "103";
                }
                C4605ad c4605ad = this.f10408b;
                C4625ax c4625ax = new C4625ax(2, this.f10409c, this.f10410d);
                String string = "";
                if (map != null) {
                    Object obj = map.get("bidding_name");
                    if (obj instanceof String) {
                        string = obj.toString();
                    }
                    Object obj2 = map.get("waterfall_info");
                    if (obj2 instanceof String) {
                        C4550d.m8063a().m8067a(this.f10410d.m9532aO(), (String) obj2);
                    }
                }
                try {
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (loss_reason == IATAdxHandler.LOSS_REASON.LOSS_TO_AUCTION_FLOOR) {
                    string = "";
                    C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8317g(), this.f10410d.m9532aO(), this.f10410d.m9534aQ());
                    if (c4575fM8382a != null) {
                        c4575fM8382a.m8454d();
                        c4625ax.m9130a(d, string, str);
                        C4515c.m7690a(c4605ad, c4625ax, false, 28);
                        return;
                    } else {
                        c4625ax.m9130a(d, string, str);
                        C4515c.m7690a(c4605ad, c4625ax, false, 28);
                        return;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.a.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f10413a;

        static {
            int[] iArr = new int[IATAdxHandler.LOSS_REASON.values().length];
            f10413a = iArr;
            try {
                iArr[IATAdxHandler.LOSS_REASON.LOSS_TO_AUCTION_FLOOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10413a[IATAdxHandler.LOSS_REASON.LOSS_TO_HIGHER_BID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10413a[IATAdxHandler.LOSS_REASON.LOSS_TO_NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.anythink.core.basead.adx.api.IATAdxHandler
    public final synchronized void destroy() {
        if (this.f10412f) {
            Log.e(f10407a, "destroy: has call destroy(), do nothing");
            return;
        }
        this.f10412f = true;
        Log.i(f10407a, "destroy, placementId: " + this.f10410d.m9532aO() + ", adSourceId: " + this.f10409c.m9576G());
        try {
            C4520a.m7776a().m7801a(this.f10410d.m9532aO(), this.f10409c, this.f10410d.m9533aP());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
