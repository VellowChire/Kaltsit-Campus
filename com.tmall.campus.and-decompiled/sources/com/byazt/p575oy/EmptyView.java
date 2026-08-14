package com.byazt.p575oy;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ali.user.mobile.app.constant.UTConstant;
import com.byazt.p256af.C6965a;
import com.byazt.p256af.C6966dt;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8817ju;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 38})
public class EmptyView extends View implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public volatile boolean f41577a;

    /* JADX INFO: renamed from: cz */
    public final AtomicBoolean f41578cz;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9386vf f41579dt;

    /* JADX INFO: renamed from: fo */
    public final Handler f41580fo;

    /* JADX INFO: renamed from: g */
    public int f41581g;

    /* JADX INFO: renamed from: h */
    public String f41582h;

    /* JADX INFO: renamed from: i */
    public View f41583i;

    /* JADX INFO: renamed from: jq */
    public int f41584jq;

    /* JADX INFO: renamed from: ju */
    public C7088k f41585ju;

    /* JADX INFO: renamed from: l */
    public int f41586l;

    /* JADX INFO: renamed from: lg */
    public boolean f41587lg;

    /* JADX INFO: renamed from: mj */
    public List<View> f41588mj;

    /* JADX INFO: renamed from: qa */
    public boolean f41589qa;

    /* JADX INFO: renamed from: t */
    public volatile boolean f41590t;

    /* JADX INFO: renamed from: tn */
    public boolean f41591tn;

    /* JADX INFO: renamed from: vf */
    public C11144vf.a f41592vf;

    /* JADX INFO: renamed from: w */
    public List<View> f41593w;

    /* JADX INFO: renamed from: y */
    public List<View> f41594y;

    /* JADX INFO: renamed from: z */
    public final AtomicBoolean f41595z;

    /* JADX INFO: renamed from: com.byazt.oy.EmptyView$vf */
    public interface InterfaceC9386vf {
        /* JADX INFO: renamed from: a */
        void mo29627a();

        /* JADX INFO: renamed from: vf */
        void mo29628vf();

        /* JADX INFO: renamed from: vf */
        void mo29629vf(View view, Map<String, Object> map);

        /* JADX INFO: renamed from: vf */
        void mo29630vf(boolean z);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int m44341w(EmptyView emptyView) {
        int i = emptyView.f41584jq;
        emptyView.f41584jq = i + 1;
        return i;
    }

    public EmptyView(Context context, View view) {
        super(C9390c.getContext());
        this.f41590t = true;
        this.f41595z = new AtomicBoolean(true);
        this.f41586l = 1000;
        this.f41587lg = false;
        this.f41589qa = false;
        this.f41578cz = new AtomicBoolean(false);
        this.f41584jq = 0;
        this.f41591tn = false;
        this.f41592vf = new C11144vf.a() { // from class: com.byazt.oy.EmptyView.6
            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppExit() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppStart() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppBackground() {
                if (!C9420y.m44864qa().m44899gn() && EmptyView.this.f41591tn) {
                    EmptyView.this.f41591tn = false;
                    if (EmptyView.this.m44342w()) {
                        C6965a.m26584a(EmptyView.this.getLifecycleId(), 1);
                    }
                    C6966dt.m26600dt(EmptyView.this.getLifecycleId());
                }
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppForeground() {
                if (C9420y.m44864qa().m44899gn() || EmptyView.this.f41591tn) {
                    return;
                }
                EmptyView emptyView = EmptyView.this;
                if (emptyView.m44338vf(emptyView.f41583i)) {
                    EmptyView.this.f41591tn = true;
                    if (EmptyView.this.m44342w()) {
                        C6965a.m26593vf(EmptyView.this.getLifecycleId(), 1);
                    }
                    C6966dt.m26602t(EmptyView.this.getLifecycleId());
                }
            }
        };
        this.f41583i = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.f41580fo = new HandlerC8813gn(C8075y.m36199a(), this);
        this.f41587lg = C9390c.m44357a().m52253el();
        this.f41589qa = C9390c.m44357a().m52221ay();
    }

    public EmptyView(Context context, View view, int i) {
        this(context, view);
        this.f41586l = i;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        View view;
        super.onWindowFocusChanged(z);
        C6966dt.m26606vf(getLifecycleId(), z ? 1 : 2);
        InterfaceC9386vf interfaceC9386vf = this.f41579dt;
        if (interfaceC9386vf != null) {
            interfaceC9386vf.mo29630vf(z);
        }
        if (z) {
            if (this.f41591tn || !m44338vf(this.f41583i)) {
                return;
            }
            this.f41591tn = true;
            C6966dt.m26602t(getLifecycleId());
            return;
        }
        if (!this.f41591tn || (view = this.f41583i) == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.byazt.oy.EmptyView.1
            @Override // java.lang.Runnable
            public void run() {
                if (C9411r.m44710a(EmptyView.this.f41583i, 20, EmptyView.this.f41581g)) {
                    return;
                }
                EmptyView.this.f41591tn = false;
                C6966dt.m26600dt(EmptyView.this.getLifecycleId());
            }
        }, 500L);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f41578cz.set(false);
        m44322dt();
        if (this.f41587lg) {
            m44347vf("checkWhenAddToWindow");
        }
        if (!this.f41591tn && m44330mj()) {
            this.f41591tn = true;
            C6966dt.m26602t(getLifecycleId());
        }
        m44320a();
        C9420y.m44864qa().m44932t().m54668vf(this.f41592vf);
    }

    /* JADX INFO: renamed from: a */
    private void m44320a() {
        if (this.f41595z.getAndSet(false)) {
            C6966dt.m26598a(getLifecycleId());
            InterfaceC9386vf interfaceC9386vf = this.f41579dt;
            if (interfaceC9386vf != null) {
                interfaceC9386vf.mo29628vf();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m44332t() {
        if (this.f41595z.getAndSet(true)) {
            return;
        }
        C6966dt.m26601i(getLifecycleId());
        InterfaceC9386vf interfaceC9386vf = this.f41579dt;
        if (interfaceC9386vf != null) {
            interfaceC9386vf.mo29627a();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f41578cz.set(false);
        m44326i();
        if (this.f41591tn) {
            this.f41591tn = false;
            if (m44342w()) {
                C6965a.m26584a(getLifecycleId(), 0);
            }
            C6966dt.m26600dt(getLifecycleId());
        }
        m44332t();
        C9420y.m44864qa().m44932t().m54658a(this.f41592vf);
    }

    public void setRefClickViews(List<View> list) {
        this.f41593w = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.f41588mj = list;
    }

    public void setRefDirectDownloadViews(List<View> list) {
        this.f41594y = list;
    }

    /* JADX INFO: renamed from: vf */
    public void m44345vf() {
        m44348vf(this.f41593w, (AbstractViewOnClickListenerC10009dt) null);
        m44348vf(this.f41588mj, (AbstractViewOnClickListenerC10009dt) null);
        m44348vf(this.f41594y, (AbstractViewOnClickListenerC10009dt) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m44348vf(List<View> list, AbstractViewOnClickListenerC10009dt abstractViewOnClickListenerC10009dt) {
        if (C8817ju.m41024a(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(abstractViewOnClickListenerC10009dt);
                    view.setOnTouchListener(abstractViewOnClickListenerC10009dt);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m44322dt() {
        this.f41580fo.post(new Runnable() { // from class: com.byazt.oy.EmptyView.2
            @Override // java.lang.Runnable
            public void run() {
                if (!EmptyView.this.f41590t || EmptyView.this.f41577a) {
                    return;
                }
                EmptyView.this.f41577a = true;
                EmptyView.m44341w(EmptyView.this);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                EmptyView.this.f41580fo.handleMessage(messageObtain);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m44347vf(final String str) {
        this.f41580fo.post(new Runnable() { // from class: com.byazt.oy.EmptyView.3
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.equals(str, "checkWhenClicked")) {
                    if (!EmptyView.this.f41590t) {
                        EmptyView.this.m44336vf(8, (String) null);
                    }
                    if (!EmptyView.this.f41577a) {
                        EmptyView.this.m44336vf(EmptyView.this.f41578cz.get() ? 10 : 9, (String) null);
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = str;
                EmptyView.this.f41580fo.handleMessage(messageObtain);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m44326i() {
        this.f41580fo.post(new Runnable() { // from class: com.byazt.oy.EmptyView.4
            @Override // java.lang.Runnable
            public void run() {
                EmptyView.this.f41577a = false;
                EmptyView.this.f41580fo.removeMessages(1);
            }
        });
    }

    public void setNeedCheckingShow(final boolean z) {
        this.f41578cz.set(false);
        this.f41580fo.post(new Runnable() { // from class: com.byazt.oy.EmptyView.5
            @Override // java.lang.Runnable
            public void run() {
                EmptyView.this.f41590t = z;
                if (!z && EmptyView.this.f41577a) {
                    EmptyView.this.m44326i();
                } else {
                    if (!z || EmptyView.this.f41577a) {
                        return;
                    }
                    EmptyView.this.m44322dt();
                }
            }
        });
    }

    public void setCallback(InterfaceC9386vf interfaceC9386vf) {
        this.f41579dt = new C9385a(interfaceC9386vf);
    }

    public void setAdType(int i) {
        this.f41581g = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m44346vf(C7088k c7088k, String str) {
        this.f41585ju = c7088k;
        this.f41582h = str;
        if (c7088k != null) {
            String strValueOf = String.valueOf(C11136po.m54514l(c7088k));
            int iM54586z = C11136po.m54586z(c7088k);
            if (this.f41581g == 0) {
                this.f41581g = iM54586z;
            }
            C6966dt.m26604vf(c7088k, strValueOf, iM54586z, getLifecycleId());
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int iM44714vf;
        boolean z = this.f41587lg || this.f41589qa;
        Object obj = message.obj;
        boolean z2 = (obj instanceof String) && (TextUtils.equals("checkWhenAddToWindow", obj.toString()) || TextUtils.equals("checkWhenClicked", message.obj.toString()));
        if (message.what != 1) {
            return;
        }
        if (this.f41577a || (z && z2)) {
            if (!this.f41591tn && m44338vf(this.f41583i)) {
                this.f41591tn = true;
                if (m44342w()) {
                    C6965a.m26593vf(getLifecycleId(), 0);
                }
                if (!m44330mj()) {
                    C6966dt.m26602t(getLifecycleId());
                }
            }
            String message2 = null;
            if (!z) {
                if (C9411r.m44710a(this.f41583i, 20, this.f41581g)) {
                    m44326i();
                    InterfaceC9386vf interfaceC9386vf = this.f41579dt;
                    if (interfaceC9386vf != null) {
                        interfaceC9386vf.mo29629vf(this.f41583i, null);
                        return;
                    }
                    return;
                }
                this.f41580fo.sendEmptyMessageDelayed(1, this.f41586l);
                return;
            }
            try {
                iM44714vf = C9411r.m44714vf(this.f41583i, 20, this.f41581g);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                message2 = th.getMessage();
                iM44714vf = 7;
            }
            if (iM44714vf == 0) {
                m44326i();
                if (this.f41579dt != null && !this.f41578cz.get()) {
                    this.f41578cz.set(true);
                    this.f41579dt.mo29629vf(this.f41583i, m44335vf(z2, message));
                }
            } else if (!z2) {
                this.f41580fo.sendEmptyMessageDelayed(1, this.f41586l);
            }
            Object obj2 = message.obj;
            if ((obj2 instanceof String) && TextUtils.equals("checkWhenClicked", obj2.toString())) {
                m44336vf(iM44714vf, message2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, Object> m44335vf(boolean z, Message message) {
        if (!z) {
            return null;
        }
        HashMap map = new HashMap();
        if (TextUtils.equals("checkWhenAddToWindow", message.obj.toString())) {
            map.put("show_send_type", 2);
        } else if (TextUtils.equals("checkWhenClicked", message.obj.toString())) {
            map.put("show_send_type", 1);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44336vf(int i, String str) {
        HashMap map = new HashMap();
        if (i == 0) {
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, Boolean.TRUE);
        } else {
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, Boolean.FALSE);
            if (i != 7) {
                str = C9411r.m44715vf(i);
            }
            map.put("error_code", Integer.valueOf(i));
            map.put("error_message", str);
        }
        map.put("checking_cnt", Integer.valueOf(this.f41584jq));
        C8567dt.m39499vf(this.f41585ju, this.f41582h, map);
    }

    /* JADX INFO: renamed from: com.byazt.oy.EmptyView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, AVMDLDataLoader.KeyIsEnablePreconnect})
    public static final class C9385a implements InterfaceC9386vf {

        /* JADX INFO: renamed from: vf */
        public final InterfaceC9386vf f41604vf;

        public C9385a(InterfaceC9386vf interfaceC9386vf) {
            this.f41604vf = interfaceC9386vf;
        }

        @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
        /* JADX INFO: renamed from: vf */
        public void mo29630vf(final boolean z) {
            if (this.f41604vf != null) {
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.EmptyView.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C9385a.this.f41604vf.mo29630vf(z);
                    }
                });
            }
        }

        @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
        /* JADX INFO: renamed from: vf */
        public void mo29628vf() {
            if (this.f41604vf != null) {
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.EmptyView.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C9385a.this.f41604vf.mo29628vf();
                    }
                });
            }
        }

        @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
        /* JADX INFO: renamed from: a */
        public void mo29627a() {
            if (this.f41604vf != null) {
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.EmptyView.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C9385a.this.f41604vf.mo29627a();
                    }
                });
            }
        }

        @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
        /* JADX INFO: renamed from: vf */
        public void mo29629vf(final View view, final Map<String, Object> map) {
            if (this.f41604vf != null) {
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.EmptyView.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C9385a.this.f41604vf.mo29629vf(view, map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public boolean m44342w() {
        int i = this.f41581g;
        return i == 1 || i == 5 || i == 9;
    }

    /* JADX INFO: renamed from: mj */
    private boolean m44330mj() {
        int i = this.f41581g;
        return i == 7 || i == 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getLifecycleId() {
        C7088k c7088k = this.f41585ju;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6966dt.m26599a(getLifecycleId(), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m44338vf(View view) {
        try {
            if (DeviceUtils.m54193vf() && view != null) {
                if (view.isShown()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
