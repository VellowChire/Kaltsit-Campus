package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23176h extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private LinearLayout f72138a;

    /* JADX INFO: renamed from: b */
    private String f72139b;

    /* JADX INFO: renamed from: c */
    private String f72140c;

    public C23176h(Context context, int i, boolean z, boolean z2) {
        this(context, i, z, z2, false, "", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23176h(Context context, int i, boolean z, boolean z2, boolean z3, String str, String str2) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout;
        Context context2;
        String str3;
        super(context);
        this.f72139b = "摇动手机";
        this.f72140c = "跳转详情页或第三方应用";
        setGravity(17);
        setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.f72138a = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f72138a.setGravity(17);
        ImageView imageView = new ImageView(getContext());
        TextView textView = new TextView(getContext());
        TextView textView2 = new TextView(getContext());
        imageView.setId(910101);
        textView.setId(910102);
        textView2.setId(910103);
        if (z3) {
            this.f72139b = str == null ? "" : str;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            if (!TextUtils.isEmpty(str)) {
                this.f72139b = str;
            }
            if (!TextUtils.isEmpty(str2)) {
            }
            textView.setText(this.f72139b);
            textView2.setText(this.f72140c);
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView.setTextColor(-1);
            textView.getPaint().setFakeBoldText(true);
            textView.setTextSize(16.0f);
            textView.setGravity(1);
            textView2.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView2.setTextColor(-1);
            textView2.setTextSize(12.0f);
            textView2.setGravity(1);
            if (i == -1) {
                imageView.setPadding(30, 30, 30, 30);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            int iM80168a = (int) (C23326q.m80161a().m80168a(getContext()) * 20.0f * 4.0f);
            if (z) {
                int i2 = (int) (((double) iM80168a) * 1.1d);
                layoutParams = new LinearLayout.LayoutParams(i2, i2);
            } else {
                int i3 = (int) (((double) iM80168a) * 0.8d);
                layoutParams = new LinearLayout.LayoutParams(i3, i3);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 20, 0, 20);
            if (i == 1) {
                if (i == 0) {
                    linearLayout = this.f72138a;
                    context2 = getContext();
                    str3 = "#40000000";
                }
                imageView.setImageDrawable(C23180l.m79245a("ubix/ic_hand_shake.webp"));
                imageView.setVisibility(0);
                this.f72138a.addView(imageView, layoutParams);
                addView(this.f72138a, layoutParams);
                if (z2) {
                    addView(textView, layoutParams2);
                    addView(textView2, layoutParams2);
                    return;
                }
                return;
            }
            linearLayout = this.f72138a;
            context2 = getContext();
            str3 = "#73ffffff";
            linearLayout.setBackground(C23312c.m79972a(context2, Color.parseColor(str3), MediaPlayer.MEDIA_PLAYER_OPTION_SPADE));
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_hand_shake.webp"));
            imageView.setVisibility(0);
            this.f72138a.addView(imageView, layoutParams);
            addView(this.f72138a, layoutParams);
            if (z2) {
            }
        }
        this.f72140c = str2;
        textView.setText(this.f72139b);
        textView2.setText(this.f72140c);
        textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
        textView.setTextColor(-1);
        textView.getPaint().setFakeBoldText(true);
        textView.setTextSize(16.0f);
        textView.setGravity(1);
        textView2.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
        textView2.setTextColor(-1);
        textView2.setTextSize(12.0f);
        textView2.setGravity(1);
        if (i == -1) {
        }
        int iM80168a2 = (int) (C23326q.m80161a().m80168a(getContext()) * 20.0f * 4.0f);
        if (z) {
        }
        LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams22.setMargins(0, 20, 0, 20);
        if (i == 1) {
        }
        linearLayout.setBackground(C23312c.m79972a(context2, Color.parseColor(str3), MediaPlayer.MEDIA_PLAYER_OPTION_SPADE));
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_hand_shake.webp"));
        imageView.setVisibility(0);
        this.f72138a.addView(imageView, layoutParams);
        addView(this.f72138a, layoutParams);
        if (z2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79227a(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        int iM80168a = (int) (C23326q.m80161a().m80168a(getContext()) * 20.0f * 4.0f);
        if (z) {
            int i = (int) (((double) iM80168a) * 0.8d);
            layoutParams = new LinearLayout.LayoutParams(i, i);
        } else {
            int i2 = (int) (((double) iM80168a) * 1.1d);
            layoutParams = new LinearLayout.LayoutParams(i2, i2);
        }
        findViewById(910101).setLayoutParams(layoutParams);
        this.f72138a.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public int[] m79228a(int i, int i2) {
        int i3 = (int) (((double) i2) * 0.5d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        findViewById(910101).setLayoutParams(layoutParams);
        this.f72138a.setLayoutParams(layoutParams);
        TextView textView = (TextView) findViewById(910102);
        TextView textView2 = (TextView) findViewById(910103);
        textView.getPaint().setFakeBoldText(false);
        int i4 = 12;
        float f = 12;
        textView.setTextSize(f);
        textView2.setTextSize(f);
        int iMax = (int) Math.max(textView.getPaint().measureText(((Object) textView.getText()) + ""), textView2.getPaint().measureText(((Object) textView2.getText()) + ""));
        if (iMax > i && i > 0) {
            int i5 = 5;
            while (iMax > i && i5 > 0) {
                i5--;
                i4--;
                float f2 = i4;
                textView.setTextSize(f2);
                textView2.setTextSize(f2);
                iMax = (int) Math.max(textView.getPaint().measureText(((Object) textView.getText()) + ""), textView2.getPaint().measureText(((Object) textView2.getText()) + ""));
            }
        }
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        return new int[]{iMax, i2};
    }
}
