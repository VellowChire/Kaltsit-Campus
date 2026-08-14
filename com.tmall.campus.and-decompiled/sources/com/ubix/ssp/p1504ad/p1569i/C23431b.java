package com.ubix.ssp.p1504ad.p1569i;

import android.os.Bundle;
import android.view.View;
import com.p1274qq.p1275e.comm.constants.ErrorCode;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXNativeInteractionListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener;
import com.ubix.ssp.p1504ad.AbstractC23136a;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23431b {

    /* JADX INFO: renamed from: a */
    private SoftReference<C23432c> f73386a;

    /* JADX INFO: renamed from: b */
    private SoftReference<NativeAd> f73387b;

    /* JADX INFO: renamed from: c */
    private SoftReference<ViewOnClickListenerC23430a> f73388c;

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<Integer, HashMap<String, Object>> f73389d;

    /* JADX INFO: renamed from: e */
    private int f73390e = 0;

    /* JADX INFO: renamed from: f */
    private C23168l f73391f;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.b$a */
    public class a implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeExpressInteractionListener f73392a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f73393b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ArrayList f73394c;

        public a(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener, ArrayList arrayList, ArrayList arrayList2) {
            this.f73392a = uBiXNativeExpressInteractionListener;
            this.f73393b = arrayList;
            this.f73394c = arrayList2;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (C23431b.this.m80647a() == null) {
                AdError adErrorM80317e = C23353a.m80317e(2, "内容加载失败");
                if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                    ((C23432c) C23431b.this.f73386a.get()).mo78729c(adErrorM80317e);
                }
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73392a;
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e);
                    return;
                }
                return;
            }
            this.f73393b.add(str);
            if (C23431b.this.m80647a() != null && C23431b.this.m80647a().getCustomizeVideo() != null) {
                this.f73394c.add(((NativeAd) C23431b.this.f73387b.get()).getCustomizeVideo().getVideoUrl());
            }
            C23431b c23431b = C23431b.this;
            c23431b.m80649a(((NativeAd) c23431b.f73387b.get()).hashCode());
            if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                ((C23432c) C23431b.this.f73386a.get()).mo78755r();
            }
            try {
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener2 = this.f73392a;
                if (uBiXNativeExpressInteractionListener2 != null) {
                    uBiXNativeExpressInteractionListener2.onAdRenderSucceed((View) C23431b.this.f73388c.get());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C23431b.this.m80664a(this.f73392a);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                ((C23432c) C23431b.this.f73386a.get()).mo78729c(adError);
            }
            UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73392a;
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adError);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.b$b */
    public class b implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f73396a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UBiXNativeExpressInteractionListener f73397b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AtomicInteger f73398c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AtomicInteger f73399d;

        public b(ArrayList arrayList, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener, AtomicInteger atomicInteger, AtomicInteger atomicInteger2) {
            this.f73396a = arrayList;
            this.f73397b = uBiXNativeExpressInteractionListener;
            this.f73398c = atomicInteger;
            this.f73399d = atomicInteger2;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            this.f73396a.add(str);
            if (C23431b.this.m80655c() == null) {
                AdError adErrorM80317e = C23353a.m80317e(2, "广告View为空");
                if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                    ((C23432c) C23431b.this.f73386a.get()).mo78729c(adErrorM80317e);
                }
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73397b;
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e);
                    return;
                }
                return;
            }
            if (this.f73398c.decrementAndGet() + this.f73399d.get() != ((NativeAd) C23431b.this.f73387b.get()).getImageList().size() || this.f73398c.get() >= ((NativeAd) C23431b.this.f73387b.get()).getImageList().size()) {
                return;
            }
            if (C23431b.this.m80647a() == null) {
                AdError adErrorM80317e2 = C23353a.m80317e(2, "广告View为空");
                if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                    ((C23432c) C23431b.this.f73386a.get()).mo78729c(adErrorM80317e2);
                }
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener2 = this.f73397b;
                if (uBiXNativeExpressInteractionListener2 != null) {
                    uBiXNativeExpressInteractionListener2.onAdRenderFailed(adErrorM80317e2);
                    return;
                }
                return;
            }
            C23431b c23431b = C23431b.this;
            c23431b.m80649a(((NativeAd) c23431b.f73387b.get()).hashCode());
            if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                ((C23432c) C23431b.this.f73386a.get()).mo78755r();
            }
            try {
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener3 = this.f73397b;
                if (uBiXNativeExpressInteractionListener3 != null) {
                    uBiXNativeExpressInteractionListener3.onAdRenderSucceed((View) C23431b.this.f73388c.get());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C23431b.this.m80664a(this.f73397b);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            if (this.f73399d.decrementAndGet() == 0) {
                if (C23431b.this.f73386a != null && C23431b.this.f73386a.get() != null) {
                    ((C23432c) C23431b.this.f73386a.get()).mo78729c(adError);
                }
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73397b;
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(adError);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.b$c */
    public class c extends C23417g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23432c f73401a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UBiXNativeExpressInteractionListener f73402b;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.i.b$c$a */
        public class a implements AbstractC23136a.r {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f73404a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C23157a f73405b;

            public a(int i, C23157a c23157a) {
                this.f73404a = i;
                this.f73405b = c23157a;
            }

            @Override // com.ubix.ssp.p1504ad.AbstractC23136a.r
            /* JADX INFO: renamed from: a */
            public void mo78786a() {
                if (C23431b.this.f73388c == null || C23431b.this.f73388c.get() == null) {
                    return;
                }
                ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).f73383q = true;
            }

            @Override // com.ubix.ssp.p1504ad.AbstractC23136a.r
            /* JADX INFO: renamed from: a */
            public boolean mo78787a(boolean z) {
                ViewOnClickListenerC23430a viewOnClickListenerC23430a;
                if (z) {
                    int i = this.f73404a;
                    if (i == 44) {
                        C23183b.m79260b().mo79264a(((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getContext(), this.f73405b.f71773n);
                    } else if (i == 45) {
                        C23183b.m79260b().mo79269b(((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getContext(), this.f73405b.f71773n);
                    } else {
                        int i2 = 46;
                        if (i == 46) {
                            if (C23431b.this.f73388c != null && C23431b.this.f73388c.get() != null) {
                                viewOnClickListenerC23430a = (ViewOnClickListenerC23430a) C23431b.this.f73388c.get();
                                viewOnClickListenerC23430a.m80645c(i2, 0);
                            }
                        } else if (C23431b.this.f73388c != null && C23431b.this.f73388c.get() != null) {
                            viewOnClickListenerC23430a = (ViewOnClickListenerC23430a) C23431b.this.f73388c.get();
                            i2 = 42;
                            viewOnClickListenerC23430a.m80645c(i2, 0);
                        }
                    }
                    c.this.m80667d();
                    return false;
                }
                c.this.m80667d();
                return true;
            }
        }

        public c(C23432c c23432c, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
            this.f73401a = c23432c;
            this.f73402b = uBiXNativeExpressInteractionListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m80667d() {
            if (C23431b.this.f73388c == null || C23431b.this.f73388c.get() == null) {
                return;
            }
            ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).f73383q = false;
            ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).setShakeSensor(null);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80545a(int i, long j, long j2) {
            UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener;
            C23432c c23432c;
            C23157a c23157aM80709m;
            int i2;
            if (C23431b.this.m80647a() == null || C23431b.this.m80647a().getCustomizeVideo() == null) {
                return;
            }
            if (j2 > 0 && ((int) ((100 * j) / j2)) >= C23431b.this.f73390e * 25) {
                if (C23431b.this.f73390e == 0) {
                    ((NativeAd) C23431b.this.f73387b.get()).getCustomizeVideo().reportVideoStart();
                } else {
                    if (C23431b.this.f73390e == 1) {
                        c23432c = this.f73401a;
                        c23157aM80709m = c23432c.m80709m(i);
                        i2 = ErrorCode.NO_AD_FILL_FOR_LIST_EMPTY;
                    } else if (C23431b.this.f73390e == 2) {
                        c23432c = this.f73401a;
                        c23157aM80709m = c23432c.m80709m(i);
                        i2 = 5050;
                    } else if (C23431b.this.f73390e == 3) {
                        c23432c = this.f73401a;
                        c23157aM80709m = c23432c.m80709m(i);
                        i2 = 5075;
                    }
                    c23432c.m80693a(c23157aM80709m, i2);
                }
                C23431b.m80661i(C23431b.this);
            }
            if (C23431b.this.f73389d.get(Integer.valueOf(((NativeAd) C23431b.this.f73387b.get()).hashCode())) == null || (uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(((NativeAd) C23431b.this.f73387b.get()).hashCode()))).get("video_listener_key")) == null) {
                return;
            }
            uBiXNativeExpressVideoListener.onVideoProgressUpdate(j, j2);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78863a(int i, Bundle bundle) {
            if (C23431b.this.m80655c() != null) {
                C23431b.this.m80655c().m78696a(bundle);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            C23432c c23432cM80655c = C23431b.this.m80655c();
            if (c23432cM80655c == null) {
                return;
            }
            if (map == null) {
                if (C23431b.this.m80652b() == null) {
                    return;
                } else {
                    map = ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getClickMap();
                }
            }
            C23157a c23157aM80709m = c23432cM80655c.m80709m(i);
            int iMo79268b = C23183b.m79260b().mo79268b(c23157aM80709m.f71773n);
            if (iMo79268b == 46) {
                try {
                    if (!map.containsKey("__NO_CLICK_CONFIRM_KEY__")) {
                        map.put("__NO_CLICK_CONFIRM_KEY__", "TRUE");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            c23432cM80655c.m80696a(c23432cM80655c.m80709m(i), new a(iMo79268b, c23157aM80709m));
            if (c23432cM80655c.m80701a(c23432cM80655c.m80709m(i), view, map, (UBiXNativeInteractionListener) null, this.f73402b)) {
                c23157aM80709m.f71777r = true;
                ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).m78819g();
                ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).m80646o();
                if (map.get("__CLICK_AREA__").equals(AgooConstants.ACK_PACK_NULL)) {
                    ((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).setSlideTrigger(true);
                    c23157aM80709m.f71778s = true;
                }
                map.put("__MULTI_CLICK_KEY__", "TRUE");
                if (this.f73402b == null || C23431b.this.f73391f.m79038M()) {
                    return;
                }
                this.f73402b.onAdClicked(view);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80546a(int i, AdError adError) {
            if (C23431b.this.m80647a() == null || C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode())) == null) {
                return;
            }
            C23432c c23432c = this.f73401a;
            c23432c.m80693a(c23432c.m80709m(i), 5200);
            UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode()))).get("video_listener_key");
            if (uBiXNativeExpressVideoListener != null) {
                uBiXNativeExpressVideoListener.onVideoError(adError);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: b */
        public void mo78850b(int i) {
            try {
                if (C23431b.this.f73387b == null || C23431b.this.f73387b.get() == null) {
                    return;
                }
                C23315f.m80071a(((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getContext().getApplicationContext(), ((NativeAd) C23431b.this.f73387b.get()).getAppIntroduceLink(), 0, "", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: c */
        public void mo80547c(int i) {
            if (C23431b.this.m80647a() != null) {
                if (C23431b.this.m80647a().getCustomizeVideo() != null) {
                    C23431b.this.m80647a().getCustomizeVideo().reportVideoComplete();
                }
                if (C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode())) != null) {
                    C23432c c23432c = this.f73401a;
                    c23432c.m80693a(c23432c.m80709m(i), 5200);
                    UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode()))).get("video_listener_key");
                    if (uBiXNativeExpressVideoListener != null) {
                        uBiXNativeExpressVideoListener.onVideoComplete();
                    }
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23416f
        /* JADX INFO: renamed from: d */
        public void mo80544d(int i) {
            if (C23431b.this.f73387b == null || C23431b.this.f73387b.get() == null) {
                return;
            }
            C23431b c23431b = C23431b.this;
            c23431b.m80649a(((NativeAd) c23431b.f73387b.get()).hashCode());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: e */
        public void mo78852e(int i) {
            try {
                C23157a c23157aM80709m = this.f73401a.m80709m(i);
                if (c23157aM80709m.f71760a.ubixFeedbackSwitch) {
                    this.f73401a.m80699a(c23157aM80709m, this.f73402b);
                } else {
                    UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73402b;
                    if (uBiXNativeExpressInteractionListener != null) {
                        uBiXNativeExpressInteractionListener.onAdClosed();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener2 = this.f73402b;
                if (uBiXNativeExpressInteractionListener2 != null) {
                    uBiXNativeExpressInteractionListener2.onAdClosed();
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: f */
        public void mo78853f(int i) {
            try {
                if (C23431b.this.f73387b == null || C23431b.this.f73387b.get() == null) {
                    return;
                }
                C23315f.m80071a(((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getContext().getApplicationContext(), ((NativeAd) C23431b.this.f73387b.get()).getAppPermissionLink(), 0, "", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: g */
        public void mo80548g(int i) {
            UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener;
            if (C23431b.this.m80647a() == null || C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode())) == null || (uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode()))).get("video_listener_key")) == null) {
                return;
            }
            uBiXNativeExpressVideoListener.onVideoPause();
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: h */
        public void mo80549h(int i) {
            UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener;
            if (C23431b.this.m80647a() == null || C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode())) == null || (uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode()))).get("video_listener_key")) == null) {
                return;
            }
            uBiXNativeExpressVideoListener.onVideoStart();
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: i */
        public void mo78854i(int i) {
            try {
                if (C23431b.this.f73387b == null || C23431b.this.f73387b.get() == null) {
                    return;
                }
                C23315f.m80071a(((ViewOnClickListenerC23430a) C23431b.this.f73388c.get()).getContext().getApplicationContext(), ((NativeAd) C23431b.this.f73387b.get()).getAppPrivacyLink(), 0, "", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: j */
        public void mo80550j(int i) {
            UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener;
            if (C23431b.this.m80647a() == null || C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode())) == null || (uBiXNativeExpressVideoListener = (UBiXNativeExpressVideoListener) ((HashMap) C23431b.this.f73389d.get(Integer.valueOf(C23431b.this.m80647a().hashCode()))).get("video_listener_key")) == null) {
                return;
            }
            uBiXNativeExpressVideoListener.onVideoResume();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.b$d */
    public class d implements UBiXNativeInteractionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeExpressInteractionListener f73407a;

        public d(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
            this.f73407a = uBiXNativeExpressInteractionListener;
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdClicked(View view) {
            if (this.f73407a == null || C23431b.this.f73391f.m79038M()) {
                return;
            }
            this.f73407a.onAdClicked(view);
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdClosed() {
            UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73407a;
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdClosed();
            }
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdExposeFailed(AdError adError) {
            UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73407a;
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdExposeFailed(adError);
            }
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdExposed() {
            UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73407a;
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdExposed();
            }
        }
    }

    public C23431b(C23432c c23432c, NativeAd nativeAd, ViewOnClickListenerC23430a viewOnClickListenerC23430a, C23168l c23168l, ConcurrentHashMap<Integer, HashMap<String, Object>> concurrentHashMap) {
        this.f73389d = new ConcurrentHashMap<>();
        this.f73386a = new SoftReference<>(c23432c);
        this.f73387b = new SoftReference<>(nativeAd);
        this.f73388c = new SoftReference<>(viewOnClickListenerC23430a);
        this.f73389d = concurrentHashMap;
        this.f73391f = c23168l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public NativeAd m80647a() {
        SoftReference<NativeAd> softReference = this.f73387b;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a6  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m80649a(int i) {
        ArrayList arrayList;
        int i2;
        C23241a.a.f fVar;
        int i3;
        HashMap<String, Object> map = this.f73389d.get(Integer.valueOf(i));
        if (map != null) {
            NativeAd nativeAd = (NativeAd) map.get("native_ad_bean_key");
            int iM80651b = m80651b(i);
            if (iM80651b == -1) {
                return;
            }
            C23157a c23157aM80709m = this.f73386a.get().m80709m(iM80651b);
            if (map.containsKey("native_core_view") && map.containsKey("native_images_array_key") && map.containsKey("native_videos_array_key")) {
                Bundle bundle = new Bundle();
                AbstractC23137b abstractC23137b = (AbstractC23137b) map.get("native_core_view");
                Object obj = map.get("native_images_array_key");
                Object obj2 = map.get("native_videos_array_key");
                if (nativeAd == null || abstractC23137b == null) {
                    return;
                }
                ArrayList arrayList2 = null;
                if (obj != null) {
                    try {
                        arrayList = (ArrayList) obj;
                    } catch (Exception e) {
                        e = e;
                        arrayList = null;
                        e.printStackTrace();
                        i2 = c23157aM80709m.f71774o;
                        if (i2 != 2005) {
                        }
                        fVar = c23157aM80709m.f71760a.ubixCreative.ubixRenderModel;
                        if (fVar != null) {
                            bundle.putInt("RENDER_MODE", i3);
                            bundle.putFloat("SCALE_IGNORE_PERCENT", (c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixIngorePercent * 1.0f) / 100.0f);
                            bundle.putInt("SCALE_HORIZONTAL_MARGIN", c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixHorizontalMargin);
                            bundle.putInt("SCALE_VERTICAL_MARGIN", c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixVerticalMargin);
                        }
                        if (abstractC23137b.mo78813a(bundle)) {
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (obj2 != null) {
                    try {
                        arrayList2 = (ArrayList) obj2;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
                i2 = c23157aM80709m.f71774o;
                if (i2 != 2005) {
                    if (arrayList == null || arrayList.isEmpty()) {
                        return;
                    }
                    String[] strArr = new String[3];
                    int size = arrayList.size();
                    if (size == 1) {
                        strArr[0] = (String) arrayList.get(0);
                        strArr[1] = (String) arrayList.get(0);
                        strArr[2] = (String) arrayList.get(0);
                    } else if (size != 2) {
                        strArr[0] = (String) arrayList.get(0);
                        strArr[1] = (String) arrayList.get(1);
                        strArr[2] = (String) arrayList.get(2);
                    } else {
                        strArr[0] = (String) arrayList.get(0);
                        strArr[1] = (String) arrayList.get(1);
                        strArr[2] = (String) arrayList.get(0);
                    }
                    bundle.putStringArray("IMAGE_URL", strArr);
                } else if (i2 == 2013 || i2 == 2012 || i2 == 2014 || i2 == 2011) {
                    if (arrayList != null && arrayList.size() > 0) {
                        bundle.putStringArray("IMAGE_URL", new String[]{(String) arrayList.get(0)});
                    }
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        bundle.putStringArray("VIDEO_URL", new String[]{(String) arrayList2.get(0)});
                    }
                    if (bundle.getStringArray("IMAGE_URL") == null) {
                        bundle.putStringArray("IMAGE_URL", new String[0]);
                    }
                    if (bundle.getStringArray("VIDEO_URL") == null) {
                        bundle.putStringArray("VIDEO_URL", new String[0]);
                    }
                } else if (arrayList != null && arrayList.size() > 0) {
                    bundle.putStringArray("IMAGE_URL", new String[]{(String) arrayList.get(0)});
                }
                fVar = c23157aM80709m.f71760a.ubixCreative.ubixRenderModel;
                if (fVar != null && (i3 = fVar.ubixRenderMode) != 0) {
                    bundle.putInt("RENDER_MODE", i3);
                    bundle.putFloat("SCALE_IGNORE_PERCENT", (c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixIngorePercent * 1.0f) / 100.0f);
                    bundle.putInt("SCALE_HORIZONTAL_MARGIN", c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixHorizontalMargin);
                    bundle.putInt("SCALE_VERTICAL_MARGIN", c23157aM80709m.f71760a.ubixCreative.ubixRenderModel.ubixVerticalMargin);
                }
                if (abstractC23137b.mo78813a(bundle)) {
                    UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = (UBiXNativeExpressInteractionListener) map.get("interaction_listener_key");
                    if (uBiXNativeExpressInteractionListener != null) {
                        uBiXNativeExpressInteractionListener.onAdRenderFailed(C23353a.m80317e(2, "内容加载失败"));
                        return;
                    }
                    return;
                }
                if (m80655c() != null) {
                    m80655c().m80692a(iM80651b, abstractC23137b);
                }
                if (nativeAd.isDownloadAd()) {
                    abstractC23137b.mo78809a(nativeAd.getAppName(), nativeAd.getAppVersion(), nativeAd.getAppPublisher(), nativeAd.getAppPackageName(), nativeAd.getAppICPNumber(), nativeAd.getAppSuitableAge(), nativeAd.getAppDownloadSize());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private int m80651b(int i) {
        HashMap<String, Object> map = this.f73389d.get(Integer.valueOf(i));
        if (map != null && map.get("native_ad_index_key") != null) {
            try {
                return Integer.parseInt(map.get("native_ad_index_key") + "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public ViewOnClickListenerC23430a m80652b() {
        SoftReference<ViewOnClickListenerC23430a> softReference = this.f73388c;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public C23432c m80655c() {
        SoftReference<C23432c> softReference = this.f73386a;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m80661i(C23431b c23431b) {
        int i = c23431b.f73390e;
        c23431b.f73390e = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m80663a(C23157a c23157a, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        if (m80647a() == null) {
            AdError adErrorM80317e = C23353a.m80317e(2, "广告View为空");
            SoftReference<C23432c> softReference = this.f73386a;
            if (softReference != null && softReference.get() != null) {
                this.f73386a.get().mo78729c(adErrorM80317e);
            }
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e);
                return;
            }
            return;
        }
        SoftReference<ViewOnClickListenerC23430a> softReference2 = this.f73388c;
        if (softReference2 != null && softReference2.get() != null && c23157a.f71777r) {
            this.f73388c.get().m78819g();
        }
        int i = c23157a.f71774o;
        if (i == 2013 || i == 2012 || i == 2014 || i == 2011) {
            if (this.f73387b.get().getCustomizeVideo() != null) {
                AbstractC23206e.m79414b().mo79397a(this.f73387b.get().getCustomizeVideo().getCoverUrl(), -1, new a(uBiXNativeExpressInteractionListener, arrayList, arrayList2));
                return;
            }
            AdError adErrorM80317e2 = C23353a.m80317e(2, "Custom视频内容为空");
            SoftReference<C23432c> softReference3 = this.f73386a;
            if (softReference3 != null && softReference3.get() != null) {
                this.f73386a.get().mo78729c(adErrorM80317e2);
            }
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e2);
                return;
            }
            return;
        }
        if (m80647a().getImageList() == null) {
            AdError adErrorM80317e3 = C23353a.m80317e(2, "广告View为空");
            SoftReference<C23432c> softReference4 = this.f73386a;
            if (softReference4 != null && softReference4.get() != null) {
                this.f73386a.get().mo78729c(adErrorM80317e3);
            }
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e3);
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger(this.f73387b.get().getImageList().size());
        AtomicInteger atomicInteger2 = new AtomicInteger(this.f73387b.get().getImageList().size());
        for (int i2 = 0; i2 < this.f73387b.get().getImageList().size(); i2++) {
            AbstractC23206e.m79414b().mo79400a(this.f73387b.get().getImageList().get(i2).getUrl(), new b(arrayList, uBiXNativeExpressInteractionListener, atomicInteger, atomicInteger2));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80664a(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        this.f73387b.get().registerViews(this.f73388c.get(), new ArrayList(), null, new d(uBiXNativeExpressInteractionListener));
    }

    /* JADX INFO: renamed from: b */
    public void m80665b(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        C23432c c23432cM80655c = m80655c();
        SoftReference<ViewOnClickListenerC23430a> softReference = this.f73388c;
        if (softReference == null || softReference.get() == null || c23432cM80655c == null) {
            return;
        }
        this.f73388c.get().setInnerListener(new c(c23432cM80655c, uBiXNativeExpressInteractionListener));
    }
}
