package com.ubixnow.ooooo;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import com.ubixnow.core.C23485R;
import com.ubixnow.core.common.p1573ui.UMNAdActivity;
import com.ubixnow.ooooo.o0O00000;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: FbSwitchManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O000Oo {
    public static Set<String> OooO00o = new HashSet();
    public boolean OooO0O0;
    public boolean OooO0OO;
    private WeakReference<Activity> OooO0Oo;

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public enum OooO {
        LARGE,
        MIDDLE,
        SMALL,
        TINY
    }

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o0OoOoOo OooO00o;
        public final /* synthetic */ Activity OooO0O0;

        public OooO00o(o0OoOoOo o0oooooo, Activity activity) {
            this.OooO00o = o0oooooo;
            this.OooO0O0 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            DisplayMetrics displayMetrics = BaseUtils.getContext().getResources().getDisplayMetrics();
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            if (TextUtils.isEmpty(this.OooO00o.OooOOO)) {
                return;
            }
            String[] strArrSplit = this.OooO00o.OooOOO.split("_");
            if (i3 > i4) {
                i = Integer.parseInt(strArrSplit[1]);
                i2 = Integer.parseInt(strArrSplit[0]);
            } else {
                i = Integer.parseInt(strArrSplit[0]);
                i2 = Integer.parseInt(strArrSplit[1]);
            }
            if (this.OooO0O0 != null) {
                o0O000Oo.this.OooO0Oo = new WeakReference(this.OooO0O0);
            }
            o0O000Oo o0o000oo = o0O000Oo.this;
            o0o000oo.OooO0O0 = i <= 50;
            o0o000oo.OooO0OO = i2 <= 50;
            o0o000oo.OooO00o(this.OooO00o, i, i2);
        }
    }

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o0OoOoOo OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ int OooO0OO;

        public OooO0O0(o0OoOoOo o0oooooo, int i, int i2) {
            this.OooO00o = o0oooooo;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            float f2;
            float f3;
            try {
                int measuredHeight = this.OooO00o.OooOO0O.getMeasuredHeight();
                int measuredWidth = this.OooO00o.OooOO0O.getMeasuredWidth();
                if (measuredWidth < BaseUtils.getContext().getResources().getDisplayMetrics().widthPixels / 3) {
                    oO00o00O.OooO0O0("----feedback:", "容器宽度小于屏幕宽度的1/3");
                    return;
                }
                float fOooO0O0 = o0O000Oo.OooO0O0(this.OooO00o.OooOO0o);
                float fOooO00o = o0O000Oo.OooO00o(this.OooO00o.OooOO0o);
                if (measuredHeight <= 0 || measuredWidth <= 0) {
                    return;
                }
                float f4 = measuredWidth;
                float f5 = measuredHeight;
                float f6 = f5 / 100.0f;
                int i = this.OooO0O0;
                float f7 = i * (f4 / 100.0f);
                float f8 = fOooO0O0 / 2.0f;
                float f9 = 0.0f;
                if (f7 < f8 || f7 + f8 > f4) {
                    f = 0.0f;
                    f2 = 0.0f;
                } else if (i <= 50) {
                    f2 = f7 - f8;
                    f = 0.0f;
                } else {
                    f = (f4 - f7) - f8;
                    f2 = 0.0f;
                }
                int i2 = this.OooO0OO;
                float f10 = i2 * f6;
                float f11 = fOooO00o / 2.0f;
                if (f10 < f11 || f10 + f11 > f5) {
                    f3 = 0.0f;
                } else if (i2 <= 50) {
                    f3 = f10 - f11;
                } else {
                    float f12 = (f5 - f10) - f11;
                    f3 = 0.0f;
                    f9 = f12;
                }
                o0O000Oo.this.OooO00o(this.OooO00o, (int) f2, (int) f, (int) f3, (int) f9);
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public class OooO0OO implements View.OnClickListener {
        public final /* synthetic */ o0OoOoOo OooO00o;

        public OooO0OO(o0OoOoOo o0oooooo) {
            this.OooO00o = o0oooooo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (o0O000Oo.OooO00o.contains(this.OooO00o.OooOOOO.get(o0O0o.o000OOo0))) {
                    o0O00O.OooO00o("您已成功提交反馈，请勿重复提交哦！");
                } else {
                    o0OoOoOo o0oooooo = this.OooO00o;
                    if (o0oooooo.OooOOO0 == 1) {
                        o0O000Oo.this.OooO0O0(o0oooooo);
                    } else {
                        o0O000Oo.this.OooO00o(o0oooooo);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public static /* synthetic */ class OooO0o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            OooO.values();
            int[] iArr = new int[4];
            OooO00o = iArr;
            try {
                iArr[OooO.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO.TINY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: FbSwitchManager.java */
    public interface OooOO0 {
        void OooO00o(Activity activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(o0OoOoOo o0oooooo) {
        Intent intent = new Intent(BaseUtils.getContext(), (Class<?>) UMNAdActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("trackInfo", o0oooooo.OooOOOO);
        BaseUtils.getContext().startActivity(intent);
    }

    public static float OooO0O0(OooO oooO) {
        int iOrdinal = oooO.ordinal();
        return oO00Oo00.OooO00o(iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? 40.0f : 15.0f : 20.0f : 51.0f);
    }

    public void OooO00o(o0OoOoOo o0oooooo, Activity activity) {
        try {
            BaseUtils.runInMainThread(new OooO00o(o0oooooo, activity));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(o0OoOoOo o0oooooo, int i, int i2) {
        ViewGroup viewGroup = o0oooooo.OooOO0O;
        if (viewGroup != null) {
            viewGroup.post(new OooO0O0(o0oooooo, i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(o0OoOoOo o0oooooo, int i, int i2, int i3, int i4) {
        try {
            o0O00OO o0o00oo = new o0O00OO(o0oooooo.OooOO0O.getContext());
            o0o00oo.setImageResource(C23485R.drawable.ubixnow_dislike);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) OooO0O0(o0oooooo.OooOO0o), (int) OooO00o(o0oooooo.OooOO0o));
            if (this.OooO0O0) {
                layoutParams.gravity = GravityCompat.START;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.gravity = GravityCompat.END;
                layoutParams.rightMargin = i2;
            }
            if (this.OooO0OO) {
                layoutParams.topMargin = i3;
                layoutParams.gravity |= 48;
            } else {
                layoutParams.bottomMargin = i4;
                layoutParams.gravity |= 80;
            }
            o0oooooo.OooOO0O.addView(o0o00oo, layoutParams);
            o0o00oo.setOnClickListener(new OooO0OO(o0oooooo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OooO00o(o0OoOoOo o0oooooo) {
        if (this.OooO0Oo.get() == null || this.OooO0Oo.get().isFinishing()) {
            return;
        }
        new o0O00000.OooO0O0(this.OooO0Oo.get()).OooO00o(1, o0oooooo.OooOOOO).show();
    }

    public static float OooO00o(OooO oooO) {
        int iOrdinal = oooO.ordinal();
        return oO00Oo00.OooO00o(iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? 18.0f : 7.0f : 9.0f : 23.0f);
    }
}
