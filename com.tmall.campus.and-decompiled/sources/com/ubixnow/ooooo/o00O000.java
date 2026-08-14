package com.ubixnow.ooooo;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ubixnow.ooooo.o0O000O;
import com.ubixnow.ooooo.oO00Oo0;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: AbsSplashBaseAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o00O000 extends o0O0ooO {
    private o000O00O absUbixInfo;
    private o000O0o confi;
    private o00O0O0 container;
    private WeakReference<Context> contextWeakReference;
    private boolean isJdShakeValid;
    private int[] result;
    private int screenX;
    private int screenY;
    private HashMap<String, String> trackingExtraInfo = new HashMap<>();

    /* JADX INFO: compiled from: AbsSplashBaseAdapter.java */
    public class OooO00o implements oO00Oo0.OooO00o {
        public final /* synthetic */ oO00Oo0 OooO00o;

        public OooO00o(oO00Oo0 oo00oo0) {
            this.OooO00o = oo00oo0;
        }

        @Override // com.ubixnow.ooooo.oO00Oo0.OooO00o
        public void OooO00o() {
            try {
                if (o00O000.this.contextWeakReference != null && o00O000.this.contextWeakReference.get() != null && (o00O000.this.contextWeakReference.get() instanceof Activity) && !((Activity) o00O000.this.contextWeakReference.get()).isFinishing()) {
                    o00O000.this.performClick();
                }
                this.OooO00o.OooO0O0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: AbsSplashBaseAdapter.java */
    public class OooO0O0 implements o0O000O.OooO00o {
        public final /* synthetic */ oO00Oo0 OooO00o;

        public OooO0O0(oO00Oo0 oo00oo0) {
            this.OooO00o = oo00oo0;
        }

        @Override // com.ubixnow.ooooo.o0O000O.OooO00o
        public void OooO00o(boolean z) {
            if (z) {
                return;
            }
            this.OooO00o.OooO0O0();
        }
    }

    /* JADX INFO: compiled from: AbsSplashBaseAdapter.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ oO00Oo0 OooO00o;

        public OooO0OO(oO00Oo0 oo00oo0) {
            this.OooO00o = oo00oo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.OooO00o.OooO0O0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: AbsSplashBaseAdapter.java */
    public class OooO0o implements o000OOo0 {
        public final /* synthetic */ o000O0o OooO00o;
        public final /* synthetic */ o00O0O0 OooO0O0;

        public OooO0o(o000O0o o000o0o, o00O0O0 o00o0o0) {
            this.OooO00o = o000o0o;
            this.OooO0O0 = o00o0o0;
        }

        @Override // com.ubixnow.ooooo.o000OOo0
        public boolean OooO00o(MotionEvent motionEvent, View view) {
            o000O0o o000o0o = this.OooO00o;
            if (!o000o0o.OooOoO0) {
                o00O000.this.absUbixInfo.extraInfo.put(o0O0o.o000oooO, "2");
                return false;
            }
            if (o000o0o.OooOOo == 1 && o00O000.this.isInSkipRegion(o000o0o, motionEvent.getRawX(), motionEvent.getRawY())) {
                return false;
            }
            if (o00O000.this.result != null) {
                return o00O000.this.setClickRegion(this.OooO00o, this.OooO0O0, motionEvent, r3.result[0], o00O000.this.result[1]);
            }
            o00O000 o00o000 = o00O000.this;
            o00o000.result = o00o000.calculateRegion(this.OooO00o.OooOo0o.get(0).intValue(), this.OooO00o.OooOo0o.get(1).intValue(), this.OooO00o.OooOo0o.get(2).intValue(), this.OooO00o.OooOo0o.get(3).intValue());
            if (o00O000.this.result == null || o00O000.this.result[0] <= 0 || o00O000.this.result[1] <= 0) {
                return false;
            }
            return o00O000.this.setClickRegion(this.OooO00o, this.OooO0O0, motionEvent, r3.result[0], o00O000.this.result[1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] calculateRegion(int i, int i2, int i3, int i4) {
        try {
            if (i >= i2 || i < 0 || i2 > 360) {
                showLog(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j7"));
                return null;
            }
            if (i3 >= i4 || i3 < 0 || i4 > 640) {
                showLog(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j8"));
                return null;
            }
            int i5 = this.screenX;
            float f = (i * i5) / 360.0f;
            float f2 = (i5 * i2) / 360.0f;
            int i6 = this.screenY;
            float f3 = (i3 * i6) / 640.0f;
            float f4 = (i6 * i4) / 640.0f;
            float f5 = f4 - f3;
            int iNextInt = new Random().nextInt((int) (f2 - f)) + ((int) f);
            int iNextInt2 = new Random().nextInt((int) f5) + ((int) f3);
            oO00o00O.OooO0O0(oO00o00O.OooO0OO, " yStart " + f3 + " yend " + f4 + " yresult " + iNextInt2 + " yscope " + f5 + " y " + this.screenY);
            return new int[]{iNextInt, iNextInt2};
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void handleCtrTracking() {
        o000O00O ubixInfo = getUbixInfo();
        this.absUbixInfo = ubixInfo;
        if (ubixInfo != null) {
            ubixInfo.adType = "1";
            ubixInfo.extraInfo = new HashMap<>();
            this.absUbixInfo.extraInfo.put(o000O00O.trackingExtraInfo, this.trackingExtraInfo);
        }
    }

    private void handleTrackingCtrInfo(o000O0o o000o0o) {
        if (o000o0o.OooOoO0 || o000o0o.OooOoO) {
            oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j3"));
        } else {
            oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j4"));
        }
    }

    private void handleViewGroup(o00O0O0 o00o0o0, o000O0o o000o0o) {
        try {
            if (o00o0o0.OooO0O0() != null) {
                ((o0O000O) o00o0o0.OooO0OO()).setDispatchListener(new OooO0o(o000o0o, o00o0o0));
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInSkipRegion(o000O0o o000o0o, float f, float f2) {
        float fIntValue = (this.screenX * o000o0o.OooOo.get(0).intValue()) / 360.0f;
        float fIntValue2 = (this.screenX * o000o0o.OooOo.get(1).intValue()) / 360.0f;
        float fIntValue3 = (this.screenY * o000o0o.OooOo.get(2).intValue()) / 640.0f;
        float fIntValue4 = (this.screenY * o000o0o.OooOo.get(3).intValue()) / 640.0f;
        if (f <= fIntValue || f >= fIntValue2 || f2 <= fIntValue3 || f2 >= fIntValue4) {
            return false;
        }
        oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j6") + fIntValue + ", " + fIntValue2 + ", " + fIntValue3 + ", " + fIntValue4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[Catch: Exception -> 0x0061, TryCatch #1 {Exception -> 0x0061, blocks: (B:7:0x0013, B:10:0x001f, B:15:0x0048, B:18:0x0063, B:20:0x0071, B:24:0x007a, B:25:0x009e), top: B:34:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean setClickRegion(o000O0o o000o0o, o00O0O0 o00o0o0, MotionEvent motionEvent, float f, float f2) {
        if (o00o0o0 != null) {
            try {
                ViewGroup viewGroupOooO0O0 = o00o0o0.OooO0O0();
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (viewGroupOooO0O0 != null) {
                    try {
                        if (this.mBaseAdConfig.OooO00o.OooO0OO != 2) {
                            int action = motionEvent.getAction();
                            if (action == 0) {
                                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f, f2, 0);
                                viewGroupOooO0O0.dispatchTouchEvent(motionEventObtain);
                                motionEventObtain.recycle();
                            } else if (action == 1) {
                                long j = jUptimeMillis + 500;
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(j, j, 1, f, f2, 0);
                                viewGroupOooO0O0.dispatchTouchEvent(motionEventObtain2);
                                motionEventObtain2.recycle();
                                o000o0o.OooOoO0 = false;
                                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j9"));
                            }
                            return true;
                        }
                        float fNextInt = (f + new Random().nextInt(10)) - 5.0f;
                        float fNextInt2 = (f2 + new Random().nextInt(10)) - 5.0f;
                        int action2 = motionEvent.getAction();
                        if (action2 == 0) {
                            motionEvent.setLocation(fNextInt, fNextInt2);
                            MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                            viewGroupOooO0O0.dispatchTouchEvent(motionEventObtain3);
                            motionEventObtain3.recycle();
                        } else if (action2 == 1) {
                            motionEvent.setLocation(fNextInt, fNextInt2);
                            MotionEvent motionEventObtain4 = MotionEvent.obtain(motionEvent);
                            viewGroupOooO0O0.dispatchTouchEvent(motionEventObtain4);
                            motionEventObtain4.recycle();
                            o000o0o.OooOoO0 = false;
                            oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j9"));
                        } else if (action2 != 2) {
                        }
                        return true;
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        return false;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return false;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public abstract void destory();

    public void handle(o00O0O0 o00o0o0) {
        o0000O o0000o = this.mBaseAdConfig;
        o000O0o o000o0o = o0000o.OooOOOO;
        boolean zOooO00o = oo00oO.OooO00o(o0000o.OooO00o, o000o0o);
        this.isJdShakeValid = oo00oO.OooO0O0(this.mBaseAdConfig.OooO00o, o000o0o);
        handleTrackingCtrInfo(o000o0o);
        this.absUbixInfo.extraInfo.put(o0O0o.o000oooO, "2");
        if (zOooO00o) {
            showLog(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j1"));
            this.absUbixInfo.extraInfo.put(o0O0o.o000oooO, "1");
            handleViewGroup(o00o0o0, o000o0o);
        } else if (!this.isJdShakeValid) {
            showLog(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j2"));
        } else {
            this.confi = o000o0o;
            this.container = o00o0o0;
        }
    }

    public void handleJdShake() {
        if (this.isJdShakeValid) {
            showLog(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j5"));
            this.absUbixInfo.extraInfo.put(o0O0o.o000oooO, "1");
            oO00Oo0 oo00oo0 = new oO00Oo0(BaseUtils.getContext(), this.confi.OooOoo);
            oo00oo0.OooO00o(new OooO00o(oo00oo0));
            o0O000O o0o000o = (o0O000O) this.container.OooO0OO();
            if (o0o000o != null) {
                o0o000o.setVisibleChangeListener(new OooO0O0(oo00oo0));
            }
            BaseUtils.postDelayed(new OooO0OO(oo00oo0), 4000L);
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void innerLoad(Context context, o0000O o0000o, Object... objArr) {
        super.innerLoad(context, o0000o, objArr);
        this.screenX = oO00Oo00.OooO0o0(context);
        this.screenY = oO00Oo00.OooO0OO(context);
        this.contextWeakReference = new WeakReference<>(context);
        loadSplashAd(context, o0000o);
        handleCtrTracking();
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
    }

    public abstract void loadSplashAd(Context context, o0000O o0000o);

    public void performClick() {
    }

    public abstract void show(ViewGroup viewGroup);
}
