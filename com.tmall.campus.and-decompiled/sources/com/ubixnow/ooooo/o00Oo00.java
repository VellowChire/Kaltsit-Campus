package com.ubixnow.ooooo;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.ubixnow.ooooo.o0O000Oo;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: DialogWindow.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00Oo00 {
    private static boolean OooO = false;
    private static String OooO00o = "------UMNWindow";
    private static View OooO0O0 = null;
    private static int OooO0OO = 0;
    private static int OooO0Oo = 0;
    private static int OooO0o = 1;
    private static int OooO0o0 = 1;
    private static int OooO0oO;
    private static int OooO0oo;

    /* JADX INFO: compiled from: DialogWindow.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ ViewGroup OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ o000O00O OooO0OO;
        public final /* synthetic */ Activity OooO0Oo;

        public OooO00o(ViewGroup viewGroup, String str, o000O00O o000o00o, Activity activity) {
            this.OooO00o = viewGroup;
            this.OooO0O0 = str;
            this.OooO0OO = o000o00o;
            this.OooO0Oo = activity;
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
                o0O000Oo o0o000oo = new o0O000Oo();
                o0oooooo.OooOO0o = oooO;
                o0o000oo.OooO00o(o0oooooo, this.OooO0Oo);
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: DialogWindow.java */
    public static class OooO0O0 implements View.OnTouchListener {
        public final /* synthetic */ View OooO00o;

        public OooO0O0(View view) {
            this.OooO00o = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            o00Oo00.OooO0OO(this.OooO00o);
            oO00o00O.OooO0O0("-------onTouch", o00Oo00.OooO0o0 + " ---isClick: " + o00Oo00.OooO + this.OooO00o.getClass().getSimpleName() + " pl:" + ((View) this.OooO00o.getParent()).getLeft() + " rawy" + motionEvent.getRawY() + " pt:" + (o00Oo00.OooO0oO + this.OooO00o.getTop() + this.OooO00o.getMeasuredHeight()) + "rawx: " + motionEvent.getRawX() + " left:" + (o00Oo00.OooO0oo + this.OooO00o.getLeft() + this.OooO00o.getMeasuredWidth()));
            return !o00Oo00.OooO;
        }
    }

    /* JADX INFO: compiled from: DialogWindow.java */
    public static class OooO0OO implements View.OnTouchListener {
        public final /* synthetic */ HashMap OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;

        /* JADX INFO: compiled from: DialogWindow.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View view = o00Oo00.OooO0O0;
                OooO0OO oooO0OO = OooO0OO.this;
                o00Oo00.OooO0O0(view, oooO0OO.OooO0O0, oooO0OO.OooO0OO, oooO0OO.OooO00o);
            }
        }

        public OooO0OO(HashMap map, int i, int i2) {
            this.OooO00o = map;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            oO00o00O.OooO0O0("-------onTouch", "-----isClick: " + o00Oo00.OooO + o00Oo00.OooO0O0.getClass());
            if (motionEvent.getAction() != 1) {
                return !o00Oo00.OooO;
            }
            if (o00Oo00.OooO) {
                return false;
            }
            this.OooO00o.put(o0O0o.o000ooO, motionEvent.getRawX() + "_" + motionEvent.getRawY());
            new Handler(Looper.getMainLooper()).postDelayed(new OooO00o(), 300L);
            boolean unused = o00Oo00.OooO = true;
            return true;
        }
    }

    /* JADX INFO: compiled from: DialogWindow.java */
    public static class OooO0o implements Runnable {
        public final /* synthetic */ long[] OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int[] OooO0OO;
        public final /* synthetic */ int[] OooO0Oo;
        public final /* synthetic */ View OooO0o0;

        public OooO0o(long[] jArr, int i, int[] iArr, int[] iArr2, View view) {
            this.OooO00o = jArr;
            this.OooO0O0 = i;
            this.OooO0OO = iArr;
            this.OooO0Oo = iArr2;
            this.OooO0o0 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            long[] jArr = this.OooO00o;
            jArr[0] = jArr[0] + 5 + ((long) this.OooO0O0);
            int[] iArr = this.OooO0OO;
            iArr[0] = iArr[0] + new Random().nextInt(20);
            int[] iArr2 = this.OooO0Oo;
            iArr2[0] = iArr2[0] + new Random().nextInt(20);
            long j = this.OooO00o[0];
            MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 1, this.OooO0OO[0], this.OooO0Oo[0], 0);
            this.OooO0o0.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    public static Object OooO() {
        try {
            return OooOO0().getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            oO00o00O.OooO0O0(OooO00o, "----getWindowManager e " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private void OooO0o() {
        try {
            ArrayList arrayList = (ArrayList) OooO0oO().get(OooO());
            for (int i = 0; i < arrayList.size(); i++) {
                oO00o00O.OooO0O0(OooO00o, "---paramsArrayList token: " + ((WindowManager.LayoutParams) arrayList.get(i)).token.toString());
            }
            oO00o00O.OooO0O0(OooO00o, "---paramsArrayList " + arrayList.size());
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public static Field OooO0oO() {
        try {
            Field declaredField = OooOO0().getDeclaredField("mParams");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Field OooO0oo() {
        try {
            Field declaredField = OooOO0().getDeclaredField("mViews");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Class OooOO0() {
        try {
            return Class.forName("android.view.WindowManagerGlobal");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void OooO0O0(Activity activity) {
        try {
            List list = (List) OooO0oo().get(OooO());
            oO00o00O.OooO0O0("-------windowViews ", "size: " + list.size());
            if (list.size() <= 0 || list.get(list.size() - 1) == activity.getWindow().getDecorView()) {
                return;
            }
            activity.getWindowManager().removeView((View) list.get(list.size() - 1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int OooO0OO(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            OooO0o++;
            OooO0OO((View) view.getParent());
            OooO0oO += ((View) view.getParent()).getTop();
            OooO0oo += ((View) view.getParent()).getTop();
        }
        return OooO0o;
    }

    public static List<View> OooO00o(int i, int i2, int i3, int i4, HashMap<String, String> map) {
        OooO0OO = i4;
        OooO0Oo = i;
        OooO();
        ArrayList arrayList = new ArrayList();
        try {
            List list = (List) OooO0oo().get(OooO());
            arrayList.addAll(list);
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (i5 == list.size() - 1) {
                    OooO = false;
                    int i6 = OooO0OO;
                    if (i6 == 0) {
                        if (OooO0Oo != 4) {
                            OooO0O0((View) list.get(i5), i2, i3, map);
                        } else {
                            OooO00o((View) list.get(i5), 0, i2, i3, map);
                        }
                    } else if (i6 == 1) {
                        OooO0O0 = (View) list.get(i5);
                        OooO00o((View) list.get(i5), 0, i2, i3, map);
                    }
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0(OooO00o, "-------getViews e " + e.getMessage());
            e.printStackTrace();
        }
        return arrayList;
    }

    public static void OooO0O0(View view) {
        if (view instanceof ViewGroup) {
            OooO0o0++;
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    return;
                }
                OooO0O0(viewGroup.getChildAt(i));
                i++;
            }
        } else if (view.getHeight() < 120) {
            view.setOnTouchListener(new OooO0O0(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void OooO0O0(View view, int i, int i2, HashMap<String, String> map) {
        long[] jArr = {SystemClock.uptimeMillis()};
        int[] iArr = {i};
        int[] iArr2 = {i2};
        map.put(o0O0o.o000oooO, "1");
        oO00o00O.OooO0O0(OooO00o, "-------getViews dispatchTE x " + iArr[0] + " Y:" + iArr2[0]);
        long j = jArr[0];
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 0, (float) iArr[0], (float) iArr2[0], 0);
        view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        int iNextInt = new Random().nextInt(25) + 5;
        oO00o00O.OooO0O0(OooO00o, "------timeRandom: " + iNextInt);
        new Handler(Looper.getMainLooper()).postDelayed(new OooO0o(jArr, iNextInt, iArr, iArr2, view), (long) iNextInt);
    }

    public static void OooO00o(Activity activity, o000O00O o000o00o) {
        ViewGroup viewGroup;
        try {
            List list = (List) OooO0oo().get(OooO());
            String str = o000o00o.getBaseAdConfig().OooOOOO.Oooo0oO;
            if (list == null || TextUtils.isEmpty(str) || list.size() <= 0) {
                return;
            }
            if (o000o00o.getBaseAdConfig().OooO00o.OooO0OO != 6 && o000o00o.getBaseAdConfig().OooO00o.OooO0OO != 28 && o000o00o.getBaseAdConfig().OooO00o.OooO0OO != 29 && o000o00o.getBaseAdConfig().OooO00o.OooO0OO != 24) {
                if (o000o00o.getBaseAdConfig().OooO00o.OooO0OO == 1 || o000o00o.getBaseAdConfig().OooO00o.OooO0OO == 17 || o000o00o.getBaseAdConfig().OooO00o.OooO0OO == 3) {
                    if (o00OOOOo.OooO00o.OooO00o().size() > 0 && (o00OOOOo.OooO00o.OooO00o().get(0).getLocalClassName().contains("Stub_Standard_Portrait_Activity") || o00OOOOo.OooO00o.OooO00o().get(0).getLocalClassName().contains("Stub_Standard_Landscape_Activity") || o00OOOOo.OooO00o.OooO00o().get(0).getLocalClassName().contains("app.FeedDownloadActivity"))) {
                        o00OOOOo.OooO00o(o000o00o);
                        return;
                    }
                }
                if (o000o00o.getBaseAdConfig().OooO00o.OooO0OO == 2 && !o00OOOOo.OooO00o.OooO00o().isEmpty() && (o00OOOOo.OooO00o.OooO00o().get(0).getLocalClassName().contains("PortraitADActivity") || o00OOOOo.OooO00o.OooO00o().get(0).getLocalClassName().contains("LandscapeADActivity"))) {
                    o00OOOOo.OooO00o(o000o00o);
                    return;
                }
                if (((WindowManager.LayoutParams) ((View) list.get(list.size() - 1)).getLayoutParams()).type != 2005) {
                    viewGroup = (ViewGroup) list.get(list.size() - 1);
                } else {
                    viewGroup = ((WindowManager.LayoutParams) ((View) list.get(list.size() - 2)).getLayoutParams()).type != 2005 ? (ViewGroup) list.get(list.size() - 2) : null;
                }
                if (viewGroup != null) {
                    viewGroup.post(new OooO00o(viewGroup, str, o000o00o, activity));
                    return;
                }
                return;
            }
            o00OOOOo.OooO00o(o000o00o);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public static void OooO00o(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.getWindowToken();
        oO00o00O.OooO0O0("------decorView", "-----decorView " + decorView.getClass());
    }

    public static void OooO00o(View view, int i, int i2, int i3, HashMap<String, String> map) {
        if (!(view instanceof ViewGroup)) {
            if (view.getWidth() > 200 && OooO0Oo == 4) {
                if (OooO0OO == 0) {
                    OooO0O0(view, i2, i3, map);
                } else {
                    OooO0O0 = view;
                    oO00o00O.OooO0O0("-------onTouch", "----JD--img-getWidth: " + view.getWidth() + OooO0O0.getClass());
                }
            }
            if (view.getHeight() >= 120 || OooO0OO != 1) {
                return;
            }
            view.setOnTouchListener(new OooO0OO(map, i2, i3));
            return;
        }
        int i4 = i + 1;
        int i5 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i5 >= viewGroup.getChildCount()) {
                return;
            }
            OooO00o(viewGroup.getChildAt(i5), i4, i2, i3, map);
            i5++;
        }
    }
}
