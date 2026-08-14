package com.ubixnow.adtype.nativead.api;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ubixnow.core.common.p1573ui.UMNFrameLayout;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o0O000Oo;
import com.ubixnow.ooooo.o0O00OO;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.o0OoOoOo;
import com.ubixnow.ooooo.o0oOO;
import com.ubixnow.ooooo.o0oOOo;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class UMNNativeAdView extends FrameLayout {
    private static final String TAG = "UMNNativeAdView";
    private FrameLayout innerLayout;
    private boolean isClicked;
    private o0OoOo0 mAbsUbixInfo;
    public View mAdView;
    public boolean mIsInWindow;
    private Rect rect;
    private HashMap<String, String> trackExtraMap;

    public UMNNativeAdView(Context context) {
        super(context);
        this.trackExtraMap = new HashMap<>();
        this.isClicked = false;
        this.rect = new Rect();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void changeHeight(o0OoOo0 o0oooo0) {
        int i;
        if (o0oooo0 != null) {
            try {
                i = (o0oooo0.getBaseAdConfig() == null || o0oooo0.getBaseAdConfig().OooOOOO == null) ? 0 : o0oooo0.getBaseAdConfig().OooOOOO.Oooo0o;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        String str = TAG;
        oO00o00O.OooO0O0(str, "---offset height:" + i + " platform " + o0oooo0.getBaseAdConfig().OooO00o.OooO0OO);
        if (i > 0) {
            int iOooO00o = oO00Oo00.OooO00o(i) + ((UMNNativeParams) o0oooo0.getBaseAdConfig().OooO0o0).height;
            oO00o00O.OooO0O0(str + "---change height:成功修改信息流模版高度" + iOooO00o);
            this.innerLayout.getLayoutParams().height = iOooO00o;
        }
    }

    private void handleCtrTracking() {
        o0OoOo0 o0oooo0 = this.mAbsUbixInfo;
        if (o0oooo0 != null) {
            o0oooo0.extraInfo = new HashMap<>();
            this.mAbsUbixInfo.extraInfo.put(o000O00O.trackingExtraInfo, this.trackExtraMap);
        }
    }

    private ViewGroup initFramLayout() {
        UMNFrameLayout uMNFrameLayout = new UMNFrameLayout(BaseUtils.getContext());
        uMNFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return uMNFrameLayout;
    }

    private void showFeedBackButton(String str) {
        try {
            if (TextUtils.isEmpty(str) || getContext() == null || !(getContext() instanceof Activity)) {
                return;
            }
            o0OoOoOo o0oooooo = new o0OoOoOo();
            o0oooooo.OooOO0O = this;
            o0oooooo.OooOOO = str;
            o0oooooo.OooOOO0 = 2;
            o0oooooo.OooOO0o = o0O000Oo.OooO.MIDDLE;
            o0oooooo.OooOOOO = o0oOOo.OooO00o(this.mAbsUbixInfo, this.mAbsUbixInfo.OooO00o.get(0).getMainImageUrl());
            new o0O000Oo().OooO00o(o0oooooo, (Activity) getContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showShakeView(final o0OOOO00 o0oooo00, final View view) {
        o0OOOO00.OooO00o oooO00o;
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("shakeView is null? ");
        sb.append(view == null);
        oO00o00O.OooO0O0(str, sb.toString());
        if (o0oooo00.OooO0OO != 2 && o0oooo00.OooOO0 == 1 && view != null && (oooO00o = o0oooo00.OooOOoo) != null && oooO00o.OooO0OO && oooO00o.OooO0o0 > 0 && oooO00o.OooO0Oo > 0) {
            post(new Runnable() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAdView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (oO00o00O.OooO00o) {
                        oO00o00O.OooO0O0(UMNNativeAdView.TAG, "measureHeight: " + UMNNativeAdView.this.getMeasuredHeight() + "measureWidth: " + UMNNativeAdView.this.getMeasuredWidth());
                    }
                    int[] iArrOooO00o = o0OO000o.OooO00o(o0OO000o.OooO00o(o0oooo00.OooOOoo.OooO0o0), o0OO000o.OooO00o(o0oooo00.OooOOoo.OooO0Oo), UMNNativeAdView.this.getMeasuredHeight(), UMNNativeAdView.this.getMeasuredWidth(), o0oooo00.OooO0OO == 6);
                    if (iArrOooO00o != null) {
                        if (oO00o00O.OooO00o) {
                            oO00o00O.OooO0O0(UMNNativeAdView.TAG, "add shake view! finalWidth: " + iArrOooO00o[0] + " finalHeigth: " + iArrOooO00o[1]);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iArrOooO00o[0], iArrOooO00o[1]);
                        layoutParams.gravity = 17;
                        UMNNativeAdView.this.addView(view, layoutParams);
                        View view2 = view;
                        if (view2 instanceof UMNNativeShakeView) {
                            ((UMNNativeShakeView) view2).changeSize(iArrOooO00o[0], iArrOooO00o[1]);
                        }
                    }
                }
            });
        }
    }

    private void unregisterView(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setOnClickListener(null);
            if (childAt instanceof ViewGroup) {
                unregisterView((ViewGroup) childAt);
            } else {
                childAt.setOnClickListener(null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (getChildAt(getChildCount() - 1) != null && (getChildAt(getChildCount() - 1) instanceof o0O00OO)) {
                ((ImageView) getChildAt(getChildCount() - 1)).getGlobalVisibleRect(this.rect);
                if (motionEvent.getRawX() >= this.rect.left && motionEvent.getRawX() <= this.rect.right && motionEvent.getRawY() >= this.rect.top && motionEvent.getRawY() <= this.rect.bottom) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (motionEvent.getAction() == 0) {
                if (this.mAbsUbixInfo == null) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                oO00o00O.OooO00o(oO00o00O.OooO0OO, "isExecute " + this.mAbsUbixInfo.OooO0OO);
                if (!this.mAbsUbixInfo.OooO0OO) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    o0OoOo0 o0oooo0 = this.mAbsUbixInfo;
                    if (jCurrentTimeMillis - o0oooo0.OooO0Oo > 50) {
                        o0oooo0.extraInfo.put(o0O0o.o000oooO, "2");
                        this.mAbsUbixInfo.OooO0Oo = System.currentTimeMillis();
                        oO00o00O.OooO00o(oO00o00O.OooO0OO, "check1");
                        o0OoOo0 o0oooo02 = this.mAbsUbixInfo;
                        if (o0oooo02.OooO0o0) {
                            o0oooo02.OooO0o0 = o0oOO.OooO00o(motionEvent, this.innerLayout, o0oooo02);
                            oO00o00O.OooO00o(oO00o00O.OooO0OO, "check2" + this.mAbsUbixInfo.OooO0o0);
                            o0OoOo0 o0oooo03 = this.mAbsUbixInfo;
                            if (o0oooo03.OooO0o0) {
                                if (!this.isClicked) {
                                    this.isClicked = true;
                                    o0oooo03.extraInfo.put(o0O0o.o000oooO, "1");
                                }
                                this.mAbsUbixInfo.OooO0OO = true;
                                return true;
                            }
                        } else {
                            oO00o00O.OooO00o(oO00o00O.OooO0OO, oO00o00O.OooO0OO("j10"));
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean isAttachInWindow() {
        return this.mIsInWindow;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsInWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsInWindow = false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    public void renderView(View view, o000O00O o000o00o, ViewGroup viewGroup, View view2) {
        try {
            if (o000o00o instanceof o0OoOo0) {
                this.mAbsUbixInfo = (o0OoOo0) o000o00o;
            }
            if (viewGroup == null || viewGroup.getParent() == null) {
                return;
            }
            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
            FrameLayout frameLayout = (FrameLayout) initFramLayout();
            this.innerLayout = frameLayout;
            frameLayout.addView(viewGroup, new ViewGroup.LayoutParams(-1, -2));
            addView(this.innerLayout);
            showShakeView(o000o00o.getBaseAdConfig().OooO00o, view2);
            showFeedBackButton(o000o00o.getBaseAdConfig().OooOOOO.Oooo0oO);
            handleCtrTracking();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public UMNNativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.trackExtraMap = new HashMap<>();
        this.isClicked = false;
        this.rect = new Rect();
    }

    public UMNNativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.trackExtraMap = new HashMap<>();
        this.isClicked = false;
        this.rect = new Rect();
    }

    public void renderView(View view, o000O00O o000o00o, View view2) {
        try {
            FrameLayout frameLayout = this.innerLayout;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                removeView(this.innerLayout);
            }
            if (o000o00o instanceof o0OoOo0) {
                this.mAbsUbixInfo = (o0OoOo0) o000o00o;
            }
            this.mAdView = view;
            this.innerLayout = (FrameLayout) initFramLayout();
            changeHeight(this.mAbsUbixInfo);
            this.innerLayout.addView(this.mAdView, new ViewGroup.LayoutParams(-1, -2));
            addView(this.innerLayout);
            showShakeView(o000o00o.getBaseAdConfig().OooO00o, view2);
            showFeedBackButton(o000o00o.getBaseAdConfig().OooOOOO.Oooo0oO);
            handleCtrTracking();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
