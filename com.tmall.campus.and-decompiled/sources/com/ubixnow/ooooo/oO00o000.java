package com.ubixnow.ooooo;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: ViewUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO00o000 {
    private static int OooO00o = 30;
    private static int OooO0O0 = 15;

    public static void OooO00o(ViewGroup viewGroup, int i) {
        if (viewGroup == null || i == 0) {
            return;
        }
        try {
            TextView textView = new TextView(viewGroup.getContext());
            oO00o00O.OooO0O0("-----addTagView", i + " name:" + viewGroup.getClass().getName());
            if (textView.getParent() == null) {
                textView.setText("UBIX");
                textView.setBackgroundColor(1431721558);
                textView.setTextColor(-3158065);
                textView.setPadding(10, 5, 10, 5);
                textView.setTextSize(1, 10.0f);
                if (viewGroup instanceof RelativeLayout) {
                    viewGroup.addView(textView);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams.topMargin = oO00Oo00.OooO00o(OooO00o);
                    layoutParams.leftMargin = oO00Oo00.OooO00o(OooO0O0);
                    layoutParams.rightMargin = oO00Oo00.OooO00o(OooO0O0);
                    layoutParams.bottomMargin = oO00Oo00.OooO00o(OooO00o);
                    if (i == 2) {
                        layoutParams.addRule(12);
                    } else if (i == 3) {
                        layoutParams.addRule(11);
                    } else if (i == 4) {
                        layoutParams.addRule(12);
                        layoutParams.addRule(11);
                    }
                    textView.setLayoutParams(layoutParams);
                    return;
                }
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(textView);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = oO00Oo00.OooO00o(OooO00o);
                    layoutParams2.leftMargin = oO00Oo00.OooO00o(OooO0O0);
                    layoutParams2.rightMargin = oO00Oo00.OooO00o(OooO0O0);
                    layoutParams2.bottomMargin = oO00Oo00.OooO00o(OooO00o);
                    if (i == 2) {
                        layoutParams2.gravity = 80;
                    } else if (i == 3) {
                        layoutParams2.gravity = 5;
                    } else if (i == 4) {
                        layoutParams2.gravity = 85;
                    }
                    textView.setLayoutParams(layoutParams2);
                }
            }
        } catch (Exception unused) {
        }
    }
}
