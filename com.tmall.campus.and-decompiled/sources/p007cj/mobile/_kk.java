package p007cj.mobile;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class _kk {
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f A[Catch: Exception -> 0x009c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x009c, blocks: (B:5:0x0004, B:6:0x0008, B:8:0x000c, B:13:0x0016, B:18:0x0020, B:56:0x0099, B:27:0x003f, B:39:0x0068, B:44:0x0072, B:54:0x0096, B:53:0x0090, B:42:0x006e, B:16:0x001c, B:11:0x0012), top: B:73:0x0004 }] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean m850_a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        try {
            for (ViewParent parent = viewGroup.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup2 = (ViewGroup) parent;
                if (viewGroup2 == null || !(viewGroup2 instanceof ScrollView)) {
                    ViewGroup viewGroup3 = (ViewGroup) parent;
                    if (viewGroup3 == null || !(viewGroup3 instanceof HorizontalScrollView)) {
                        ViewGroup viewGroup4 = (ViewGroup) parent;
                        if (viewGroup4 == null) {
                            ViewGroup viewGroup5 = (ViewGroup) parent;
                            if (viewGroup5 != null) {
                                try {
                                    int i = ViewPager.SCROLL_STATE_IDLE;
                                } catch (Exception unused) {
                                }
                                if (!ViewPager.class.isInstance(viewGroup5)) {
                                    try {
                                        int i2 = ViewPager2.ORIENTATION_HORIZONTAL;
                                    } catch (Exception unused2) {
                                    }
                                    if (!ViewPager2.class.isInstance(viewGroup5)) {
                                        try {
                                            if (Class.forName("android.support.v4.view.ViewPager").isInstance(viewGroup5)) {
                                            }
                                        } catch (Exception unused3) {
                                        }
                                    }
                                }
                            }
                            ViewGroup viewGroup6 = (ViewGroup) parent;
                            if (viewGroup6 == null || !(viewGroup6 instanceof AbsListView)) {
                                ViewGroup viewGroup7 = (ViewGroup) parent;
                                if (viewGroup7 != null) {
                                    try {
                                        int i3 = RecyclerView.HORIZONTAL;
                                    } catch (Exception unused4) {
                                    }
                                    if (!RecyclerView.class.isInstance(viewGroup7)) {
                                        try {
                                            if (Class.forName("android.support.v7.widget.RecyclerView").isInstance(viewGroup7)) {
                                            }
                                        } catch (Exception unused5) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            return Boolean.FALSE;
                        }
                        try {
                            int i4 = NestedScrollView.$r8$clinit;
                        } catch (Exception unused6) {
                        }
                        if (!NestedScrollView.class.isInstance(viewGroup4)) {
                            try {
                                if (Class.forName("android.support.v4.widget.NestedScrollView").isInstance(viewGroup4)) {
                                }
                            } catch (Exception unused7) {
                            }
                        }
                    }
                }
                return Boolean.TRUE;
            }
        } catch (Exception unused8) {
        }
        return null;
    }
}
