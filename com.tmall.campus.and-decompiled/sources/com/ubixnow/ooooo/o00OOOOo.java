package com.ubixnow.ooooo;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.ooooo.o00OOOO0;
import com.ubixnow.ooooo.o0O000Oo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: DialogHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OOOOo {
    public static o00OOOO0 OooO00o = null;
    private static String OooO0O0 = "-------WindowManager";
    private static ViewGroup OooO0OO = null;
    private static int OooO0Oo = 0;
    private static boolean OooO0o0 = false;

    /* JADX INFO: compiled from: DialogHelper.java */
    public static class OooO implements Runnable {
        public final /* synthetic */ long[] OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int[] OooO0OO;
        public final /* synthetic */ int OooO0Oo;
        public final /* synthetic */ View OooO0o;
        public final /* synthetic */ int[] OooO0o0;

        public OooO(long[] jArr, int i, int[] iArr, int i2, int[] iArr2, View view) {
            this.OooO00o = jArr;
            this.OooO0O0 = i;
            this.OooO0OO = iArr;
            this.OooO0Oo = i2;
            this.OooO0o0 = iArr2;
            this.OooO0o = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            long[] jArr = this.OooO00o;
            jArr[0] = jArr[0] + 5 + ((long) this.OooO0O0);
            int[] iArr = this.OooO0OO;
            int i = iArr[0];
            Random random = new Random();
            int i2 = this.OooO0Oo;
            int i3 = 5;
            iArr[0] = i + random.nextInt((i2 == 1 || i2 == 17) ? 5 : 20);
            int[] iArr2 = this.OooO0o0;
            int i4 = iArr2[0];
            Random random2 = new Random();
            int i5 = this.OooO0Oo;
            if (i5 != 1 && i5 != 17) {
                i3 = 20;
            }
            iArr2[0] = i4 + random2.nextInt(i3);
            long j = this.OooO00o[0];
            MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 1, this.OooO0OO[0], this.OooO0o0[0], 0);
            this.OooO0o.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    /* JADX INFO: compiled from: DialogHelper.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ ViewGroup OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ o000O00O OooO0OO;

        public OooO00o(ViewGroup viewGroup, String str, o000O00O o000o00o) {
            this.OooO00o = viewGroup;
            this.OooO0O0 = str;
            this.OooO0OO = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                o0OoOoOo o0oooooo = new o0OoOoOo();
                o0oooooo.OooOO0O = this.OooO00o;
                o0oooooo.OooOOO = this.OooO0O0;
                o0oooooo.OooOOO0 = 2;
                o0O000Oo.OooO oooO = o0O000Oo.OooO.LARGE;
                o0oooooo.OooOO0o = oooO;
                o000O00O o000o00o = this.OooO0OO;
                o0oooooo.OooOOOO = o0oOOo.OooO00o(o000o00o, o000o00o.feedbackImgUrl);
                o0oooooo.OooOO0o = oooO;
                new o0O000Oo().OooO00o(o0oooooo, o00OOOOo.OooO00o.OooO00o().get(0));
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: DialogHelper.java */
    public static class OooO0O0 implements View.OnTouchListener {
        public final /* synthetic */ HashMap OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        /* JADX INFO: compiled from: DialogHelper.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = OooO0O0.this.OooO0O0;
                ViewGroup viewGroup = o00OOOOo.OooO0OO;
                OooO0O0 oooO0O0 = OooO0O0.this;
                o00OOOOo.OooO0O0(i, viewGroup, oooO0O0.OooO0OO, oooO0O0.OooO0Oo, oooO0O0.OooO00o);
            }
        }

        public OooO0O0(HashMap map, int i, int i2, int i3) {
            this.OooO00o = map;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                this.OooO00o.put(o0O0o.o000ooO, motionEvent.getRawX() + "_" + motionEvent.getRawY());
                if (!o00OOOOo.OooO0o0) {
                    new Handler(Looper.getMainLooper()).postDelayed(new OooO00o(), 300L);
                    boolean unused = o00OOOOo.OooO0o0 = true;
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DialogHelper.java */
    public static class OooO0OO implements View.OnTouchListener {
        public final /* synthetic */ HashMap OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        /* JADX INFO: compiled from: DialogHelper.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = OooO0OO.this.OooO0O0;
                ViewGroup viewGroup = o00OOOOo.OooO0OO;
                OooO0OO oooO0OO = OooO0OO.this;
                o00OOOOo.OooO0O0(i, viewGroup, oooO0OO.OooO0OO, oooO0OO.OooO0Oo, oooO0OO.OooO00o);
            }
        }

        public OooO0OO(HashMap map, int i, int i2, int i3) {
            this.OooO00o = map;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                this.OooO00o.put(o0O0o.o000ooO, motionEvent.getRawX() + "_" + motionEvent.getRawY());
                if (!o00OOOOo.OooO0o0) {
                    new Handler(Looper.getMainLooper()).postDelayed(new OooO00o(), 300L);
                    boolean unused = o00OOOOo.OooO0o0 = true;
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DialogHelper.java */
    public static class OooO0o implements View.OnTouchListener {
        public final /* synthetic */ HashMap OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        /* JADX INFO: compiled from: DialogHelper.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = OooO0o.this.OooO0O0;
                ViewGroup viewGroup = o00OOOOo.OooO0OO;
                OooO0o oooO0o = OooO0o.this;
                o00OOOOo.OooO0O0(i, viewGroup, oooO0o.OooO0OO, oooO0o.OooO0Oo, oooO0o.OooO00o);
            }
        }

        public OooO0o(HashMap map, int i, int i2, int i3) {
            this.OooO00o = map;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            oO00o00O.OooO0O0("-------onTouch", "-----isClick View: " + o00OOOOo.OooO0o0 + " x:" + motionEvent.getX() + " Y:" + motionEvent.getY() + TextNode.PADDING_TEXT + motionEvent.getRawX() + o00OOOOo.OooO0OO.getClass());
            if (motionEvent.getAction() != 1) {
                return !o00OOOOo.OooO0o0;
            }
            if (o00OOOOo.OooO0o0) {
                this.OooO00o.clear();
                return false;
            }
            this.OooO00o.put(o0O0o.o000ooO, motionEvent.getRawX() + "_" + motionEvent.getRawY());
            new Handler(Looper.getMainLooper()).postDelayed(new OooO00o(), 300L);
            boolean unused = o00OOOOo.OooO0o0 = true;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void OooO0O0(int i, View view, int i2, int i3, HashMap<String, String> map) {
        long[] jArr = {SystemClock.uptimeMillis()};
        int[] iArr = {i2};
        int[] iArr2 = {i3};
        map.put(o0O0o.o000oooO, "1");
        oO00o00O.OooO0O0(OooO0O0, "-------clickEvent dispatchTouchEvent x " + iArr[0] + " Y:" + iArr2[0]);
        long j = jArr[0];
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 0, (float) iArr[0], (float) iArr2[0], 0);
        view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        int iNextInt = new Random().nextInt(20) + 5;
        oO00o00O.OooO0O0(OooO0O0, "------timeRandom: " + iNextInt);
        new Handler(Looper.getMainLooper()).postDelayed(new OooO(jArr, iNextInt, iArr, i, iArr2, view), (long) iNextInt);
    }

    public static void OooO00o(Application application) {
        o00OOOO0 o00oooo0 = new o00OOOO0();
        OooO00o = o00oooo0;
        application.registerActivityLifecycleCallbacks(o00oooo0);
    }

    public static void OooO00o(o00OOOO0.OooO0O0 oooO0O0) {
        o00OOOO0 o00oooo0 = OooO00o;
        if (o00oooo0 != null) {
            o00oooo0.OooO00o(oooO0O0);
        }
    }

    public static List<View> OooO00o(int i, int i2, int i3, int i4, HashMap<String, String> map) {
        OooO0Oo = i4;
        ArrayList arrayList = new ArrayList();
        oO00o00O.OooO0O0(OooO0O0, " getActivities size " + OooO00o.OooO00o().size());
        for (int i5 = 0; i5 < OooO00o.OooO00o().size(); i5++) {
            arrayList.add(OooO00o.OooO00o().get(i5).getWindow().getDecorView());
        }
        if (OooO00o.OooO00o().size() > 0) {
            oO00o00O.OooO0O0("-------ActLifecycle", i2 + " ---performC" + OooO00o.OooO00o().get(0).getLocalClassName());
            OooO00o(i, OooO00o.OooO00o().get(0), i2, i3, map);
            return null;
        }
        List<View> listOooO00o = o00Oo00.OooO00o(i, i2, i3, i4, map);
        oO00o00O.OooO0O0(OooO0O0, "------mViews " + listOooO00o.size() + TextNode.PADDING_TEXT + listOooO00o.getClass());
        return null;
    }

    public static void OooO00o(o000O00O o000o00o) {
        try {
            String str = o000o00o.getBaseAdConfig().OooOOOO.Oooo0oO;
            if (OooO00o.OooO00o().size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) OooO00o.OooO00o().get(0).getWindow().getDecorView();
            viewGroup.post(new OooO00o(viewGroup, str, o000o00o));
        } catch (Exception unused) {
        }
    }

    public static List<View> OooO00o(Activity activity) {
        try {
            oO00o00O.OooO0O0(OooO0O0, " getActivities size " + OooO00o.OooO00o().size());
            o00Oo00.OooO0O0(activity);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static void OooO00o(int i, Activity activity, int i2, int i3, HashMap<String, String> map) {
        OooO0OO = (ViewGroup) activity.getWindow().getDecorView();
        oO00o00O.OooO0O0(OooO0O0, "------mViews activityClick  " + OooO0Oo + " x:" + i2 + TextNode.PADDING_TEXT + i3);
        int i4 = OooO0Oo;
        if (i4 == 0) {
            if ((i == 18 ? OooO00o(i, OooO0OO, 0, i2, i3, map) : null) == null) {
                OooO0O0(i, OooO0OO, i2, i3, map);
            }
        } else if (i4 == 1) {
            OooO00o(i, OooO0OO, 0, i2, i3, map);
        }
    }

    public static View OooO00o(int i, View view, int i2, int i3, int i4, HashMap<String, String> map) {
        int i5 = 0;
        OooO0o0 = false;
        if (i == 18) {
            if (!view.getClass().toString().contains("MBRelativeLayout") && !view.getClass().toString().contains("WindVaneWebView")) {
                if (OooO0Oo == 0) {
                    OooO0O0(i, OooO0OO, i3, i4, map);
                    return OooO0OO;
                }
            } else {
                if (OooO0Oo == 1) {
                    view.setOnTouchListener(new OooO0O0(map, i, i3, i4));
                }
                return view;
            }
        }
        if (view instanceof ViewGroup) {
            int i6 = i2 + 1;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i5 >= viewGroup.getChildCount()) {
                    break;
                }
                OooO00o(i, viewGroup.getChildAt(i5), i6, i3, i4, map);
                i5++;
            }
            if ((i != 1 && i != 17) || view.getVisibility() != 0) {
                return null;
            }
            view.setOnTouchListener(new OooO0OO(map, i, i3, i4));
            return null;
        }
        if (view.getHeight() >= 150) {
            return null;
        }
        view.setOnTouchListener(new OooO0o(map, i, i3, i4));
        return null;
    }
}
