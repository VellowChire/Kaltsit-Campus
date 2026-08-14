package com.byazt.p661sr;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p518me.AbstractC8921a;
import com.byazt.p518me.ViewPager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p739wf.C10432a;
import com.byazt.p739wf.C10433dt;
import com.byazt.p739wf.C10434t;
import com.byazt.p739wf.C10435vf;
import com.byazt.p748wo.BaseIndicator;
import com.byazt.p748wo.DotIndicator;
import com.byazt.p748wo.RectangleIndicator;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 864, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_HARDWARE_DECODE})
public abstract class BaseSwiper<T> extends FrameLayout implements ViewPager.InterfaceC8914dt {

    /* JADX INFO: renamed from: mg */
    public static final Interpolator f44964mg = new Interpolator() { // from class: com.byazt.sr.BaseSwiper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: a */
    public ViewPager f44965a;

    /* JADX INFO: renamed from: c */
    public int f44966c;

    /* JADX INFO: renamed from: cp */
    public int f44967cp;

    /* JADX INFO: renamed from: cz */
    public boolean f44968cz;

    /* JADX INFO: renamed from: dt */
    public int f44969dt;

    /* JADX INFO: renamed from: e */
    public BaseIndicator f44970e;

    /* JADX INFO: renamed from: fo */
    public int f44971fo;

    /* JADX INFO: renamed from: g */
    public int f44972g;

    /* JADX INFO: renamed from: gn */
    public final Runnable f44973gn;

    /* JADX INFO: renamed from: h */
    public boolean f44974h;

    /* JADX INFO: renamed from: i */
    public int f44975i;

    /* JADX INFO: renamed from: jq */
    public boolean f44976jq;

    /* JADX INFO: renamed from: ju */
    public boolean f44977ju;

    /* JADX INFO: renamed from: l */
    public float f44978l;

    /* JADX INFO: renamed from: lg */
    public boolean f44979lg;

    /* JADX INFO: renamed from: mj */
    public int f44980mj;

    /* JADX INFO: renamed from: n */
    public final Runnable f44981n;

    /* JADX INFO: renamed from: ot */
    public int f44982ot;

    /* JADX INFO: renamed from: p */
    public FrameLayout f44983p;

    /* JADX INFO: renamed from: pw */
    public C9997vf f44984pw;

    /* JADX INFO: renamed from: qa */
    public boolean f44985qa;

    /* JADX INFO: renamed from: t */
    public Context f44986t;

    /* JADX INFO: renamed from: td */
    public Scroller f44987td;

    /* JADX INFO: renamed from: tn */
    public int f44988tn;

    /* JADX INFO: renamed from: vf */
    public List<T> f44989vf;

    /* JADX INFO: renamed from: w */
    public int f44990w;

    /* JADX INFO: renamed from: ww */
    public InterfaceC9999vf f44991ww;

    /* JADX INFO: renamed from: y */
    public int f44992y;

    /* JADX INFO: renamed from: yz */
    public boolean f44993yz;

    /* JADX INFO: renamed from: z */
    public String f44994z;

    /* JADX INFO: renamed from: z */
    public abstract View mo47135z(int i);

    public BaseSwiper(Context context) {
        super(context);
        this.f44989vf = new CopyOnWriteArrayList();
        this.f44969dt = -1;
        this.f44975i = 2000;
        this.f44990w = 500;
        this.f44980mj = 500;
        this.f44992y = 0;
        this.f44972g = -1;
        this.f44971fo = -1;
        this.f44994z = "normal";
        this.f44978l = 1.0f;
        this.f44977ju = true;
        this.f44974h = true;
        this.f44979lg = true;
        this.f44985qa = true;
        this.f44988tn = 0;
        this.f44966c = 0;
        this.f44982ot = 0;
        this.f44967cp = 0;
        this.f44993yz = true;
        this.f44973gn = new Runnable() { // from class: com.byazt.sr.BaseSwiper.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = BaseSwiper.this.f44965a.getCurrentItem() + 1;
                if (BaseSwiper.this.f44979lg) {
                    if (currentItem >= 1024) {
                        BaseSwiper.this.f44965a.m41646vf(512, false);
                        return;
                    } else {
                        BaseSwiper.this.f44965a.m41646vf(currentItem, true);
                        return;
                    }
                }
                AbstractC8921a adapter = BaseSwiper.this.f44965a.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.mo41666vf()) {
                        BaseSwiper.this.f44965a.m41646vf(0, false);
                    } else {
                        BaseSwiper.this.f44965a.m41646vf(currentItem, true);
                    }
                }
            }
        };
        this.f44981n = new Runnable() { // from class: com.byazt.sr.BaseSwiper.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseSwiper.this.f44974h) {
                    BaseSwiper.this.f44993yz = false;
                    int currentItem = BaseSwiper.this.f44965a.getCurrentItem() + 1;
                    if (BaseSwiper.this.f44979lg) {
                        if (currentItem >= 1024) {
                            BaseSwiper.this.f44965a.m41646vf(512, false);
                        } else {
                            BaseSwiper.this.f44965a.m41646vf(currentItem, true);
                        }
                        BaseSwiper baseSwiper = BaseSwiper.this;
                        baseSwiper.postDelayed(baseSwiper.f44981n, BaseSwiper.this.f44975i);
                        return;
                    }
                    AbstractC8921a adapter = BaseSwiper.this.f44965a.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.mo41666vf()) {
                            BaseSwiper.this.f44965a.m41646vf(0, false);
                            BaseSwiper baseSwiper2 = BaseSwiper.this;
                            baseSwiper2.postDelayed(baseSwiper2.f44981n, BaseSwiper.this.f44975i);
                        } else {
                            BaseSwiper.this.f44965a.m41646vf(currentItem, true);
                            BaseSwiper baseSwiper3 = BaseSwiper.this;
                            baseSwiper3.postDelayed(baseSwiper3.f44981n, BaseSwiper.this.f44975i);
                        }
                    }
                }
            }
        };
        this.f44986t = context;
        this.f44983p = new FrameLayout(context);
        this.f44965a = m48281vf();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f44983p.addView(this.f44965a, layoutParams);
        addView(this.f44983p);
    }

    /* JADX INFO: renamed from: vf */
    public ViewPager m48281vf() {
        return new SwiperViewPager(getContext());
    }

    /* JADX INFO: renamed from: vf */
    public BaseSwiper m48285vf(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.f44970e = new RectangleIndicator(this.f44986t);
        } else {
            this.f44970e = new DotIndicator(this.f44986t);
        }
        addView(this.f44970e, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public BaseSwiper m48282vf(float f) {
        this.f44970e.setIndicatorWidth((int) f);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public BaseSwiper m48258a(float f) {
        this.f44970e.setIndicatorHeight((int) f);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public BaseSwiper m48276t(float f) {
        this.f44970e.setIndicatorX(f);
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public BaseSwiper m48262dt(float f) {
        this.f44970e.setIndicatorY(f);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public BaseSwiper m48257a() {
        this.f44970e.m51096vf();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public BaseSwiper m48260a(String str) {
        this.f44970e.setIndicatorDirection(str);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public BaseSwiper m48283vf(int i) {
        this.f44967cp = i;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public BaseSwiper m48286vf(boolean z) {
        this.f44974h = z;
        m48265dt();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public BaseSwiper m48259a(int i) {
        this.f44990w = i;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public BaseSwiper m48277t(int i) {
        this.f44980mj = i;
        if (this.f44987td == null) {
            this.f44987td = new C9996a(this.f44986t, f44964mg);
        }
        this.f44965a.setScroller(this.f44987td);
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public BaseSwiper m48263dt(int i) {
        this.f44975i = i;
        m48265dt();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public BaseSwiper m48270i(int i) {
        if (i < 0) {
            i = this.f44975i;
        }
        this.f44969dt = i;
        m48265dt();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public BaseSwiper m48261a(boolean z) {
        this.f44985qa = z;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public BaseSwiper m48279t(boolean z) {
        this.f44977ju = z;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public BaseSwiper m48288w(int i) {
        this.f44970e.setSelectedColor(i);
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public BaseSwiper m48274mj(int i) {
        this.f44970e.setUnSelectedColor(i);
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public BaseSwiper m48264dt(boolean z) {
        this.f44970e.setLoop(z);
        if (this.f44979lg != z) {
            int iM48293vf = C9998a.m48293vf(z, this.f44965a.getCurrentItem(), this.f44989vf.size());
            this.f44979lg = z;
            C9997vf c9997vf = this.f44984pw;
            if (c9997vf != null) {
                c9997vf.m41664t();
                this.f44965a.setCurrentItem(iM48293vf);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public BaseSwiper m48269i(float f) {
        this.f44978l = f;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public BaseSwiper m48278t(String str) {
        this.f44994z = str;
        m48287vf(str, this.f44992y, this.f44972g, this.f44971fo, true);
        return this;
    }

    /* JADX INFO: renamed from: y */
    public BaseSwiper m48290y(int i) {
        this.f44992y = i;
        m48287vf(this.f44994z, i, this.f44972g, this.f44971fo, true);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public BaseSwiper<T> m48267g(int i) {
        this.f44972g = i;
        m48287vf(this.f44994z, this.f44992y, i, this.f44971fo, true);
        return this;
    }

    /* JADX INFO: renamed from: fo */
    public BaseSwiper m48266fo(int i) {
        this.f44971fo = i;
        m48287vf(this.f44994z, this.f44992y, this.f44972g, i, true);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public BaseSwiper m48271i(boolean z) {
        this.f44968cz = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m48287vf(String str, int i, int i2, int i3, boolean z) {
        C9997vf c9997vf = this.f44984pw;
        if (c9997vf != null) {
            c9997vf.m41664t();
        }
        this.f44965a.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.f44967cp == 1) {
                this.f44965a.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.f44965a.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.f44983p.setClipChildren(false);
            this.f44965a.setClipChildren(false);
            this.f44965a.setClipToPadding(false);
        }
        if (this.f44967cp == 1) {
            C10433dt c10433dt = new C10433dt();
            c10433dt.m50944vf(str);
            this.f44965a.m41650vf(true, (ViewPager.InterfaceC8915i) c10433dt);
            this.f44965a.setOverScrollMode(2);
        } else if (TextUtils.equals(str, MUSConstants.LINEAR)) {
            this.f44965a.m41650vf(false, (ViewPager.InterfaceC8915i) new C10434t());
        } else if (TextUtils.equals(str, "cube")) {
            this.f44965a.m41650vf(false, (ViewPager.InterfaceC8915i) new C10435vf());
        } else if (TextUtils.equals(str, "fade")) {
            this.f44965a.m41650vf(false, (ViewPager.InterfaceC8915i) new C10432a());
        } else {
            this.f44965a.m41650vf(false, (ViewPager.InterfaceC8915i) null);
        }
        this.f44965a.setOffscreenPageLimit((int) this.f44978l);
    }

    /* JADX INFO: renamed from: t */
    public void m48280t() {
        int i;
        m48287vf(this.f44994z, this.f44992y, this.f44972g, this.f44971fo, true);
        if (this.f44984pw == null) {
            this.f44984pw = new C9997vf();
            this.f44965a.m41649vf((ViewPager.InterfaceC8914dt) this);
            this.f44965a.setAdapter(this.f44984pw);
        }
        int i2 = this.f44988tn;
        if (i2 < 0 || i2 >= this.f44989vf.size()) {
            this.f44988tn = 0;
        }
        if (this.f44979lg) {
            i = this.f44988tn + 512;
        } else {
            i = this.f44988tn;
        }
        this.f44965a.m41646vf(i, true);
        if (!this.f44979lg) {
            mo41656l(i);
        }
        if (this.f44974h) {
            m48265dt();
        }
    }

    public void setTwoItems(boolean z) {
        this.f44976jq = z;
    }

    /* JADX INFO: renamed from: vf */
    public View mo47134vf(int i, int i2) {
        if (this.f44989vf.size() == 0) {
            return new View(getContext());
        }
        View viewMo47135z = mo47135z(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewMo47135z instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (m48256y()) {
            viewMo47135z.setTag("two_items_tag");
        }
        if (viewMo47135z.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewMo47135z.getParent()).removeView(viewMo47135z);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewMo47135z, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (m48256y()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    /* JADX INFO: renamed from: vf */
    public BaseSwiper<T> m48284vf(T t) {
        if (t != null) {
            this.f44989vf.add(t);
            if (this.f44977ju) {
                this.f44970e.m51095a();
            }
        }
        C9997vf c9997vf = this.f44984pw;
        if (c9997vf != null) {
            c9997vf.m41664t();
            this.f44970e.m51098vf(this.f44988tn, this.f44965a.getCurrentItem());
        }
        return this;
    }

    @Override // com.byazt.p518me.ViewPager.InterfaceC8914dt
    /* JADX INFO: renamed from: vf */
    public void mo41657vf(int i, float f, int i2) {
        InterfaceC9999vf interfaceC9999vf = this.f44991ww;
        if (interfaceC9999vf != null) {
            boolean z = this.f44979lg;
            interfaceC9999vf.mo29942vf(z, C9998a.m48293vf(z, i, this.f44989vf.size()), f, i2);
        }
        if (m48256y()) {
            m48251vf(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                m48251vf(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo41656l(int i) {
        if (this.f44991ww != null) {
            int iM48293vf = C9998a.m48293vf(this.f44979lg, i, this.f44989vf.size());
            this.f44991ww.mo29943vf(this.f44979lg, iM48293vf, i, iM48293vf == 0, iM48293vf == this.f44989vf.size() - 1);
        }
        if (this.f44977ju) {
            this.f44970e.m51097vf(i);
        }
    }

    /* JADX INFO: renamed from: ju */
    public void mo41655ju(int i) {
        if (i == 1 && this.f44968cz) {
            m48272i();
        }
        InterfaceC9999vf interfaceC9999vf = this.f44991ww;
        if (interfaceC9999vf != null) {
            interfaceC9999vf.mo29941vf(this.f44979lg, i);
        }
    }

    /* JADX INFO: renamed from: com.byazt.sr.BaseSwiper$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 864, 865})
    public class C9997vf extends AbstractC8921a {
        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public int mo41667vf(Object obj) {
            return -2;
        }

        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public boolean mo41673vf(View view, Object obj) {
            return view == obj;
        }

        public C9997vf() {
        }

        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public int mo41666vf() {
            if (BaseSwiper.this.f44979lg) {
                return 1024;
            }
            return BaseSwiper.this.f44989vf.size();
        }

        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public Object mo41669vf(ViewGroup viewGroup, int i) {
            View viewMo47134vf = BaseSwiper.this.mo47134vf(i, C9998a.m48293vf(BaseSwiper.this.f44979lg, i, BaseSwiper.this.f44989vf.size()));
            viewGroup.addView(viewMo47134vf);
            return viewMo47134vf;
        }

        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public void mo41672vf(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.byazt.p518me.AbstractC8921a
        /* JADX INFO: renamed from: vf */
        public float mo41665vf(int i) {
            if (BaseSwiper.this.f44978l <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / BaseSwiper.this.f44978l;
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m48265dt() {
        int i;
        removeCallbacks(this.f44981n);
        int i2 = this.f44975i;
        if (this.f44993yz && (i = this.f44969dt) > 0) {
            i2 = i;
        }
        postDelayed(this.f44981n, i2);
    }

    /* JADX INFO: renamed from: i */
    public void m48272i() {
        removeCallbacks(this.f44981n);
    }

    /* JADX INFO: renamed from: w */
    public void m48289w() {
        int i;
        m48287vf(this.f44994z, this.f44992y, this.f44972g, this.f44971fo, true);
        if (this.f44984pw == null) {
            this.f44984pw = new C9997vf();
            this.f44965a.m41649vf((ViewPager.InterfaceC8914dt) this);
            this.f44965a.setAdapter(this.f44984pw);
        }
        int i2 = this.f44988tn;
        if (i2 < 0 || i2 >= this.f44989vf.size()) {
            this.f44988tn = 0;
        }
        if (this.f44979lg) {
            i = this.f44988tn + 512;
        } else {
            i = this.f44988tn;
        }
        this.f44965a.m41646vf(i, true);
    }

    /* JADX INFO: renamed from: h */
    public void m48268h(int i) {
        m48287vf(this.f44994z, this.f44992y, this.f44972g, this.f44971fo, true);
        if (this.f44984pw == null) {
            this.f44984pw = new C9997vf();
            this.f44965a.m41649vf((ViewPager.InterfaceC8914dt) this);
            this.f44965a.setAdapter(this.f44984pw);
        }
        if (this.f44979lg) {
            if (i >= 1024) {
                this.f44965a.m41646vf(512, false);
                return;
            } else {
                this.f44965a.m41646vf(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.f44989vf.size()) {
            return;
        }
        this.f44965a.m41646vf(i, true);
    }

    /* JADX INFO: renamed from: lg */
    public void m48273lg(int i) {
        removeCallbacks(this.f44973gn);
        postDelayed(this.f44973gn, i);
    }

    /* JADX INFO: renamed from: mj */
    public void m48275mj() {
        removeCallbacks(this.f44973gn);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f44974h) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.f44968cz) {
                    m48265dt();
                }
            } else if (action == 0) {
                m48272i();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentItem() {
        return this.f44965a.getCurrentItem();
    }

    public AbstractC8921a getAdapter() {
        return this.f44965a.getAdapter();
    }

    public ViewPager getViewPager() {
        return this.f44965a;
    }

    public void setOnPageChangeListener(InterfaceC9999vf interfaceC9999vf) {
        this.f44991ww = interfaceC9999vf;
    }

    @InterfaceC10114vf(m49241vf = {0, 1, 864, 1724})
    public class SwiperViewPager extends ViewPager {
        public SwiperViewPager(Context context) {
            super(context);
        }

        @Override // com.byazt.p518me.ViewPager, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.f44985qa) {
                return false;
            }
            try {
                if (BaseSwiper.this.f44967cp == 1) {
                    boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(m48291vf(motionEvent));
                    m48291vf(motionEvent);
                    return zOnInterceptTouchEvent;
                }
                return super.onInterceptTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                C8826qa.m41139vf(e);
                return false;
            }
        }

        @Override // com.byazt.p518me.ViewPager, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.f44985qa) {
                return false;
            }
            try {
                if (BaseSwiper.this.f44967cp == 1) {
                    return super.onTouchEvent(m48291vf(motionEvent));
                }
                return super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                C8826qa.m41139vf(e);
                return false;
            }
        }

        /* JADX INFO: renamed from: vf */
        private MotionEvent m48291vf(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sr.BaseSwiper$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 864, 2220})
    public class C9996a extends Scroller {
        public C9996a(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, BaseSwiper.this.f44980mj);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, BaseSwiper.this.f44980mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48251vf(int i, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.f44989vf.get(C9998a.m48293vf(true, i, this.f44989vf.size()));
            if (t == null) {
                return;
            }
            if (t instanceof AbstractViewOnTouchListenerC8137t) {
                viewFindViewWithTag = ((AbstractViewOnTouchListenerC8137t) t).m36677g();
            } else if (t instanceof View) {
                viewFindViewWithTag = (View) t;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m48256y() {
        return this.f44989vf.size() <= 2 && this.f44979lg;
    }
}
