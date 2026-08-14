package com.byazt.p370fm;

import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.fm.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 34})
public class C7836pw extends C7835p {
    public C7836pw(Context context, C7088k c7088k, C7762a c7762a, int i) {
        super(context, c7088k, c7762a, i);
    }

    @Override // com.byazt.p370fm.C7835p
    public void initExpressView(Context context, C7088k c7088k, C7762a c7762a) {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(context, c7088k, c7762a, C7555a.AD_TAG_FEED);
        ((C7835p) this).f33576vf = nativeExpressVideoView;
        m34592vf(nativeExpressVideoView, this.f33573t);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setVideoAdListener(final C10374t c10374t) {
        NativeExpressView nativeExpressView = ((C7835p) this).f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.setVideoAdListener(new InterfaceC8551t.dt() { // from class: com.byazt.fm.pw.1
                @Override // com.byazt.p465jp.InterfaceC8551t.dt
                public void onVideoLoad() {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39146vf();
                    }
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.dt
                public void onVideoError(int i, int i2) {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39147vf(i, i2);
                    }
                }
            });
            ((C7835p) this).f33576vf.setVideoAdInteractionListener(new InterfaceC8551t.t() { // from class: com.byazt.fm.pw.2
                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdStartPlay() {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39142a();
                    }
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdPaused() {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39145t();
                    }
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdContinuePlay() {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39143dt();
                    }
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onProgressUpdate(long j, long j2) {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39148vf(j, j2);
                    }
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoComplete() {
                    C10374t c10374t2 = c10374t;
                    if (c10374t2 != null) {
                        c10374t2.mo39144i();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    public C7966vf getVideoModel() {
        WeakReference<C7830ju> weakReference = this.f33563i;
        if (weakReference != null && weakReference.get() != null) {
            return this.f33563i.get().getVideoModel();
        }
        NativeExpressView nativeExpressView = ((C7835p) this).f33576vf;
        if (!(nativeExpressView instanceof NativeExpressVideoView)) {
            return null;
        }
        ((NativeExpressVideoView) nativeExpressView).m34382h();
        return ((NativeExpressVideoView) ((C7835p) this).f33576vf).getVideoModel();
    }
}
