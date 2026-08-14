package p007cj.mobile;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _ox {
    /* JADX INFO: renamed from: _a */
    public static int m1073_a(View view) {
        if (view == null) {
            return 0;
        }
        Object tag = view.getTag(C1244R.id.fw_native_view_tag);
        if (tag instanceof _oc) {
            return ((_oc) tag).f2246_k;
        }
        return 0;
    }

    /* JADX INFO: renamed from: _b */
    public static void m1076_b(View view) {
        if (view != null) {
            Object tag = view.getTag(C1244R.id.fw_native_view_tag);
            if (tag instanceof _oc) {
                ((_oc) tag).f2246_k = 0;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1074_a(View view, int i) {
        if (view != null) {
            Object tag = view.getTag(C1244R.id.fw_native_view_tag);
            if (tag instanceof _oc) {
                ((_oc) tag).f2246_k = i;
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            int i4 = (width / 4) + i2;
            int i5 = ((width * 3) / 4) + i2;
            int i6 = (height / 4) + i3;
            int i7 = ((height * 3) / 4) + i3;
            int iNextInt = C1973_a.f2662_a.nextInt((i5 - i4) + 1) + i4;
            int iNextInt2 = C1973_a.f2662_a.nextInt((i7 - i6) + 1) + i6;
            int[] iArr2 = {iNextInt, iNextInt2, iNextInt, iNextInt2};
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            int i10 = iArr2[2];
            int i11 = iArr2[3];
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 0, i8, i9, 0);
            view.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            long jNextInt = new Random().nextInt(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
            _fv.f1043_a.postDelayed(new _ow(view, jUptimeMillis, jUptimeMillis2 + jNextInt, i10, i11), jNextInt);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1075_a(ImageView imageView) {
        _lv _lvVarLoad;
        int i = C1244R.drawable.fw_api_logo;
        try {
            int iDpToPx = ScreenUtils.dpToPx(PtgAdSdk.getContext(), 9.0f);
            int iDpToPx2 = ScreenUtils.dpToPx(PtgAdSdk.getContext(), 9.0f);
            if (imageView != null) {
                int sdkLogoId = PtgAdSdk.getConfig().getSdkLogoId();
                if (sdkLogoId != 0) {
                    AtomicBoolean atomicBoolean = _ev.f853_a;
                    if (sdkLogoId == 0) {
                        return;
                    }
                    _lvVarLoad = Doodle.load(sdkLogoId);
                    _lvVarLoad.f1820_d = iDpToPx;
                    _lvVarLoad.f1821_e = iDpToPx2;
                    _lvVarLoad.f1824_h = false;
                    _lvVarLoad.f1830_n = new _ew(imageView, sdkLogoId);
                } else {
                    String sdkLogoUrl = PtgAdSdk.getConfig().getSdkLogoUrl();
                    if (!TextUtils.isEmpty(sdkLogoUrl)) {
                        _ev.m634_a(imageView, sdkLogoUrl, iDpToPx, iDpToPx2);
                        return;
                    }
                    if (i == 0) {
                        return;
                    }
                    AtomicBoolean atomicBoolean2 = _ev.f853_a;
                    if (i == 0) {
                        return;
                    }
                    _lv _lvVarLoad2 = Doodle.load(i);
                    _lvVarLoad2.f1820_d = iDpToPx;
                    _lvVarLoad2.f1821_e = iDpToPx2;
                    _lvVarLoad2.f1824_h = false;
                    _lvVarLoad2.f1830_n = new _ew(imageView, i);
                    _lvVarLoad = _lvVarLoad2;
                }
                _lvVarLoad.m913_a(iDpToPx, iDpToPx2);
            }
        } catch (Exception unused) {
        }
    }
}
