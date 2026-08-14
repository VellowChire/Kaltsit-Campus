package com.ubix.ssp.p1504ad.p1505c.p1506c;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.c.c.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23140a extends AbstractViewOnClickListenerC23142c {

    /* JADX INFO: renamed from: j */
    private boolean f71680j;

    public C23140a(Context context, Bundle bundle) {
        super(context, bundle);
        this.f71680j = false;
    }

    @Override // com.ubix.ssp.p1504ad.p1505c.p1506c.AbstractViewOnClickListenerC23142c
    /* JADX INFO: renamed from: a */
    public boolean mo78859a(Bundle bundle) {
        try {
            this.f71680j = bundle.getBoolean("IS_DOWNLOAD");
            ImageView imageView = (ImageView) findViewById(100010);
            if (imageView != null) {
                imageView.setBackgroundDrawable(new BitmapDrawable(C23312c.m79994b(bundle.getStringArray("IMAGE_URL")[0])));
                AbstractC23206e.m79414b().mo79398a(bundle.getStringArray("IMAGE_URL")[0], imageView);
            }
            ImageView imageView2 = (ImageView) findViewById(100008);
            if (imageView2 != null) {
                imageView2.setBackground(C23180l.m79245a("ubix/ic_logo_dark_bg.webp"));
            }
            ImageView imageView3 = (ImageView) findViewById(100007);
            if (imageView3 != null) {
                imageView3.setBackground(C23180l.m79245a("ubix/ic_close_gray.webp"));
            }
            TextView textView = (TextView) findViewById(100009);
            if (textView != null && !TextUtils.isEmpty(bundle.getString("AD_SOURCE", ""))) {
                textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
                textView.setText(bundle.getString("AD_SOURCE", ""));
            }
            TextView textView2 = (TextView) findViewById(DXError.DX_ERROR_CODE_METHOD_NODE_EXECUTE_EXCEPTION);
            if (textView2 != null) {
                textView2.setText(bundle.getString("TITLE"));
            }
            TextView textView3 = (TextView) findViewById(DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION);
            if (textView3 == null) {
                return true;
            }
            String string = bundle.getString("BUTTON_TEXT");
            if (TextUtils.isEmpty(string)) {
                string = this.f71680j ? "立即下载" : "查看详情";
            }
            textView3.setText(string);
            textView3.setBackground(C23312c.m79972a(getContext(), Color.parseColor("#FA800F"), 120));
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int left;
        ViewGroup.LayoutParams layoutParams;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        this.f71691e.put("__WIDTH__", getWidth() + "");
        this.f71691e.put("__HEIGHT__", getHeight() + "");
        this.f71691e.put("__IMP_AREA__", getLeft() + "_" + getTop() + "_" + getRight() + "_" + getBottom());
        HashMap<String, String> map = this.f71691e;
        StringBuilder sb = new StringBuilder();
        sb.append(getLeft());
        sb.append("");
        map.put("adLeft", sb.toString());
        this.f71691e.put("adRight", getRight() + "");
        this.f71691e.put("adTop", getTop() + "");
        this.f71691e.put("adBottom", getBottom() + "");
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            if (id != 100002) {
                if (id == 100004) {
                    left = i3 / 4;
                    childAt.layout((i3 - left) + (this.f71687a * 2), (i4 - childAt.getMeasuredHeight()) / 2, i3 - (this.f71687a * 2), (childAt.getMeasuredHeight() + i4) / 2);
                    layoutParams = childAt.getLayoutParams();
                    i5 = this.f71687a * 4;
                } else if (id != 920101) {
                    switch (id) {
                        case 100007:
                            double d = i3;
                            int i7 = this.f71687a;
                            double d2 = ((double) i7) * 0.2d;
                            double d3 = ((double) (i7 * 4)) + d2;
                            childAt.layout((int) (d - d3), (int) d2, (int) (d - d2), (int) d3);
                            break;
                        case 100008:
                            int i8 = this.f71687a;
                            int i9 = this.f71689c;
                            childAt.layout(i3 - (i8 * 7), i9 - (i8 * 3), i3, i9);
                            break;
                        case 100009:
                            View viewFindViewById = findViewById(100008);
                            childAt.layout(viewFindViewById.getLeft() - childAt.getMeasuredWidth(), viewFindViewById.getTop(), viewFindViewById.getLeft(), viewFindViewById.getBottom());
                            break;
                        case 100010:
                            childAt.layout(0, 0, (i3 - i) / 4, i2 + this.f71689c);
                            break;
                    }
                } else {
                    View viewFindViewById2 = findViewById(100008);
                    childAt.layout(0, i4 - childAt.getMeasuredHeight(), viewFindViewById2.getLeft() - this.f71687a, i4);
                    layoutParams = childAt.getLayoutParams();
                    left = viewFindViewById2.getLeft();
                    i5 = this.f71687a;
                }
                layoutParams.width = left - i5;
            } else {
                int i10 = (i3 - i) / 4;
                childAt.layout(i10, 0, i10 * 3, i4);
                childAt.getLayoutParams().width = i3 / 2;
                childAt.setBackgroundColor(0);
                childAt.getLayoutParams().height = i4;
            }
        }
    }
}
