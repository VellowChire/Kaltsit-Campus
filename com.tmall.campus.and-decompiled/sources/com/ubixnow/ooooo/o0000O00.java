package com.ubixnow.ooooo;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubixnow.adtype.splash.api.UMNSplashParams;
import com.ubixnow.adtype.splash.common.CountdownView;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.C23485R;
import com.ubixnow.core.api.UMNAdConstant;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.common.p1573ui.UMNFrameLayout;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.core.utils.img.CustomImageView;
import com.ubixnow.ooooo.oo0oO0;
import com.ubixnow.utils.BaseUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o0000O00 extends UMNCustomSplashAdapter {
    private UMNFrameLayout OooO;
    public CustomImageView OooO00o;
    public TextView OooO0O0;
    public View OooO0OO;
    private CountdownView OooO0Oo;
    private Timer OooO0o;
    public boolean OooO0o0;
    public ViewGroup OooO0oo;
    private UMNSplashParams OooOO0;
    private ViewGroup OooOO0O;
    private TimerTask OooOO0o;
    public View OooOOO;
    public Bitmap OooOOO0;
    private View OooOOo;
    private int OooO0oO = 5;
    public List<View> OooOOOO = new ArrayList();
    public int OooOOOo = 2;
    public UMNNativeExtraInfo OooOOo0 = new UMNNativeExtraInfo();

    /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
    public class OooO extends TimerTask {

        /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    o0000O00 o0000o00 = o0000O00.this;
                    o0000o00.OooO0oO--;
                    if (o0000O00.this.OooO0oO != 0) {
                        TextView textView = o0000O00.this.OooO0O0;
                        if (textView != null) {
                            textView.setText("跳过" + o0000O00.this.OooO0oO);
                        }
                    } else if (o0000O00.this.eventListener != null) {
                        o0000O00.this.eventListener.onAdDismiss(o0000O00.this.splashInfo);
                        OooO.this.cancel();
                        if (o0000O00.this.OooO0o != null) {
                            o0000O00.this.OooO0o.cancel();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public OooO() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            BaseUtils.runInMainThread(new OooO00o());
        }
    }

    /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
    public class OooO00o implements oo0oO0.OooO0o {
        public final /* synthetic */ o000O00O OooO00o;

        public OooO00o(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // com.ubixnow.ooooo.oo0oO0.OooO0o
        public void OooO00o(Bitmap bitmap, byte[] bArr, String str, String str2) {
            o0000O00 o0000o00 = o0000O00.this;
            o0000o00.OooOOO0 = bitmap;
            if (bitmap == null || str2 == null) {
                o0000o00.showLog(o00O000o.TAG, " img download error ");
                o000O00 o000o00 = o0000O00.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_img_download_error, oO00o00.ubix_img_download_error_msg).setInfo((Object) o0000O00.this.splashInfo));
                    return;
                }
                return;
            }
            try {
                o0000o00.loadListener.onAdCacheSuccess(this.OooO00o);
            } catch (Exception e) {
                o000O00 o000o002 = o0000O00.this.loadListener;
                if (o000o002 != null) {
                    o000o002.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, BiddingConst.ADN_ID.OTHER, e.getMessage()).setInfo((Object) o0000O00.this.splashInfo));
                }
                o0000O00.this.showLog(o00O000o.TAG, "----loadImg--Exception  " + e.getMessage());
                e.printStackTrace();
            }
            o0000O00.this.showLog(o00O000o.TAG, "---imgUrl splashInfo hashcode  " + o0000O00.this.splashInfo.hashCode());
        }
    }

    /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0000O00.this.OooO0OO();
        }
    }

    /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0000O00.this.OooO0OO();
        }
    }

    /* JADX INFO: compiled from: UMNNativeSplashAdapter.java */
    public class OooO0o implements View.OnClickListener {
        public OooO0o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0000O00.this.OooO0OO();
        }
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            Bitmap bitmap = this.OooOOO0;
            if (bitmap != null) {
                bitmap.recycle();
                this.OooOOO0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ViewGroup getCustomView() {
        return null;
    }

    public void handleSkip() {
        try {
            OooO00o();
            this.OooO0O0 = (TextView) this.OooO0oo.findViewById(C23485R.id.timerTv);
            CountdownView countdownView = (CountdownView) this.OooO0oo.findViewById(C23485R.id.ubix_ctdv);
            this.OooO0Oo = countdownView;
            if (this.OooO0o0) {
                this.OooOOo = countdownView;
                countdownView.setVisibility(0);
                this.OooO0O0.setVisibility(4);
                this.OooO0Oo.OooO0OO();
                this.OooO0Oo.setOnClickListener(new OooO0O0());
            } else {
                TextView textView = this.OooO0O0;
                this.OooOOo = textView;
                textView.setVisibility(0);
                this.OooO0Oo.setVisibility(4);
                this.OooO0O0.setOnClickListener(new OooO0OO());
            }
            OooO0Oo();
            oO00o00O.OooO0O0(o00O000o.TAG, "-----skip ");
        } catch (Exception e) {
            oO00o00O.OooO0O0(o00O000o.TAG, "-----skip e: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void inflate(String str, UMNSplashParams uMNSplashParams) {
        o00O000o.TAG = "------" + getClass().getSimpleName();
        this.OooOO0 = uMNSplashParams;
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) BaseUtils.getContext().getSystemService("layout_inflater")).inflate(C23485R.layout.umn_custom_splash, (ViewGroup) null);
        this.OooO0oo = viewGroup;
        viewGroup.setTag("Root ViewGroup");
        UMNFrameLayout uMNFrameLayout = (UMNFrameLayout) this.OooO0oo.findViewById(C23485R.id.fl_container);
        this.OooO = uMNFrameLayout;
        uMNFrameLayout.setFlag(true);
        this.OooO00o = (CustomImageView) this.OooO0oo.findViewById(C23485R.id.splash_img);
        this.OooOOO = this.OooO0oo.findViewById(C23485R.id.ubix_iv_click_btn);
        ((TextView) this.OooO0oo.findViewById(C23485R.id.tv_logo)).setText(str);
    }

    public void loadImg(String str, o000O00O o000o00o) {
        if (!TextUtils.isEmpty(str)) {
            this.loadListener.onAdDataLoaded(o000o00o);
            o000o00o.feedbackImgUrl = str;
            oo0oO0.OooO00o(BaseUtils.getContext()).OooO00o(str, 10, new OooO00o(o000o00o));
        } else {
            o000O00 o000o00 = this.loadListener;
            if (o000o00 != null) {
                o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_img_download_error, oO00o00.ubix_img_download_error_msg).setInfo((Object) this.splashInfo));
            }
        }
    }

    public void regist(ViewGroup viewGroup) {
        o000O0o o000o0o;
        o0000O o0000o = this.mBaseAdConfig;
        if (o0000o != null && (o000o0o = o0000o.OooOOOO) != null) {
            this.OooOOOo = o000o0o.Oooo00o;
        }
        this.OooOOo0 = new UMNNativeExtraInfo();
        this.OooOOOO.add(this.OooOOO);
        if (this.OooO0o0) {
            this.OooOOo0.setCloseView(this.OooO0Oo);
        } else {
            this.OooOOo0.setCloseView(this.OooO0O0);
        }
        this.OooOOo0.setClickViewList(this.OooOOOO);
        if (this.splashInfo.getBaseAdConfig().OooO00o.OooO0OO == 4 || this.splashInfo.getBaseAdConfig().OooO00o.OooO0OO == 3) {
            this.OooO00o.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            this.OooO00o.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        Bitmap bitmap = this.OooOOO0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.OooO00o.setImageBitmap(this.OooOOO0);
    }

    public void resetSkip() {
        this.OooO0oo.removeView(this.OooOOo);
        this.OooO0oo.addView(this.OooOOo);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.OooOOo.getLayoutParams();
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        layoutParams.topMargin = oO00Oo00.OooO00o(35.0f);
        layoutParams.rightMargin = oO00Oo00.OooO00o(25.0f);
        this.OooOOo.setOnClickListener(new OooO0o());
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        try {
            this.OooOO0O = viewGroup;
            handleSkip();
            if (this.OooO0OO != null) {
                this.OooO00o.setVisibility(4);
                this.OooO.addView(this.OooO0OO);
            }
            ViewGroup customView = getCustomView();
            if (customView != null) {
                customView.addView(this.OooO0oo);
                if (customView.getParent() != null) {
                    ((ViewGroup) customView.getParent()).removeAllViews();
                }
                this.OooOO0O.addView(customView);
            } else {
                if (this.OooO0oo.getParent() != null) {
                    ((ViewGroup) this.OooO0oo.getParent()).removeAllViews();
                }
                this.OooOO0O.addView(this.OooO0oo);
            }
            regist(this.OooO0oo);
        } catch (Throwable th) {
            showLog(o00O000o.TAG, "  show  e " + th.getMessage());
            th.printStackTrace();
        }
    }

    private void OooO0O0() {
        this.OooOO0o = new OooO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0OO() {
        if (this.eventListener != null) {
            try {
                TimerTask timerTask = this.OooOO0o;
                if (timerTask != null) {
                    timerTask.cancel();
                }
                Timer timer = this.OooO0o;
                if (timer != null) {
                    timer.cancel();
                }
                this.splashInfo.OooO00o = true;
                showLog("------skip", "hashcode: " + this.splashInfo.hashCode());
                this.eventListener.onAdDismiss(this.splashInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void OooO0Oo() {
        try {
            TextView textView = this.OooO0O0;
            if (textView != null) {
                textView.setText("跳过" + this.OooO0oO);
                this.OooO0o = new Timer("umn_native_splash");
                OooO0O0();
                this.OooO0o.schedule(this.OooOO0o, 1000L, 1000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void OooO00o() {
        Map<String, Object> map;
        UMNSplashParams uMNSplashParams = this.OooOO0;
        if (uMNSplashParams == null || (map = uMNSplashParams.map) == null || !map.containsKey(UMNAdConstant.SplashConstant.NEW_SKIP_STYLE)) {
            return;
        }
        this.OooO0o0 = ((Boolean) this.OooOO0.map.get(UMNAdConstant.SplashConstant.NEW_SKIP_STYLE)).booleanValue();
    }
}
