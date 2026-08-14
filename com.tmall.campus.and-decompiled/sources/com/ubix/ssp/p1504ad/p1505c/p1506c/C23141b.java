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
import com.ubix.ssp.p1504ad.p1509e.p1555w.C23361g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.c.c.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23141b extends AbstractViewOnClickListenerC23142c {

    /* JADX INFO: renamed from: j */
    private boolean f71681j;

    /* JADX INFO: renamed from: k */
    private boolean f71682k;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.c.c.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23361g f71683a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bundle f71684b;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.c.c.b$a$a, reason: collision with other inner class name */
        public class C26299a implements InterfaceC23420j {
            public C26299a() {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: a */
            public void mo78860a(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: a */
            public void mo78861a(int i, int i2) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: a */
            public void mo78862a(int i, long j, long j2) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: a */
            public void mo78863a(int i, Bundle bundle) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: a */
            public void mo78845a(int i, View view) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: a */
            public void mo78846a(int i, View view, HashMap<String, String> map) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: b */
            public void mo78850b(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: b */
            public void mo78864b(int i, int i2) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: c */
            public void mo78865c(int i) {
                View viewFindViewById = C23141b.this.findViewById(100010);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                try {
                    C23361g c23361g = a.this.f71683a;
                    if (c23361g != null) {
                        c23361g.setVisibility(8);
                        AbstractC23206e.m79414b().mo79398a(a.this.f71684b.getStringArray("IMAGE_URL")[0], (ImageView) C23141b.this.findViewById(100010));
                        a.this.f71683a.m80390p();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: e */
            public void mo78852e(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: f */
            public void mo78853f(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: g */
            public void mo78866g(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: h */
            public void mo78867h(int i) {
                View viewFindViewById = C23141b.this.findViewById(100011);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(4);
                }
                View viewFindViewById2 = C23141b.this.findViewById(100010);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(4);
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
            /* JADX INFO: renamed from: i */
            public void mo78854i(int i) {
            }

            @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
            /* JADX INFO: renamed from: j */
            public void mo78868j(int i) {
            }
        }

        public a(C23361g c23361g, Bundle bundle) {
            this.f71683a = c23361g;
            this.f71684b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71683a.m80359a(this.f71684b.getString("VIDEO_URL"), "");
            this.f71683a.setVideoViewListener(new C26299a());
        }
    }

    public C23141b(Context context, Bundle bundle) {
        super(context, bundle);
        boolean z = false;
        this.f71681j = false;
        this.f71682k = false;
        this.f71681j = bundle.getBoolean("IS_DOWNLOAD");
        int i = bundle.getInt("AUTO_PLAY", 2);
        if (i != 3 && (i != 2 ? i == 1 : C23312c.m80020i(getContext().getApplicationContext()))) {
            z = true;
        }
        this.f71682k = z;
        ImageView imageView = new ImageView(context);
        imageView.setId(100011);
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_auto_play.webp"));
        addView(imageView);
    }

    @Override // com.ubix.ssp.p1504ad.p1505c.p1506c.AbstractViewOnClickListenerC23142c
    /* JADX INFO: renamed from: a */
    public boolean mo78859a(Bundle bundle) {
        try {
            ImageView imageView = (ImageView) findViewById(100010);
            if (imageView != null) {
                imageView.setBackgroundDrawable(new BitmapDrawable(C23312c.m79994b(bundle.getStringArray("IMAGE_URL")[0])));
                AbstractC23206e.m79414b().mo79398a(bundle.getStringArray("IMAGE_URL")[0], imageView);
            }
            C23361g c23361g = (C23361g) findViewById(100006);
            if (c23361g != null) {
                if (this.f71682k) {
                    post(new a(c23361g, bundle));
                } else {
                    c23361g.setVisibility(4);
                }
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
                string = this.f71681j ? "立即下载" : "查看详情";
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
        ViewGroup.LayoutParams layoutParams;
        int i5;
        ViewGroup.LayoutParams layoutParams2;
        int left;
        int i6;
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
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            if (id != 100002) {
                if (id == 100004) {
                    int i8 = this.f71688b;
                    childAt.layout((i8 - (i8 / 4)) + (this.f71687a * 2), (i4 - childAt.getMeasuredHeight()) / 2, this.f71688b - (this.f71687a * 2), (childAt.getMeasuredHeight() + i4) / 2);
                    layoutParams2 = childAt.getLayoutParams();
                    left = this.f71688b / 4;
                    i6 = this.f71687a * 4;
                } else if (id != 920101) {
                    switch (id) {
                        case 100006:
                            childAt.layout(0, 0, this.f71688b / 4, this.f71689c + i2);
                            layoutParams = childAt.getLayoutParams();
                            i5 = this.f71688b / 4;
                            break;
                        case 100007:
                            double d = i3;
                            int i9 = this.f71687a;
                            double d2 = ((double) i9) * 0.2d;
                            double d3 = ((double) (i9 * 4)) + d2;
                            childAt.layout((int) (d - d3), (int) d2, (int) (d - d2), (int) d3);
                            continue;
                            break;
                        case 100008:
                            int i10 = this.f71687a;
                            int i11 = this.f71689c;
                            childAt.layout(i3 - (i10 * 7), i11 - (i10 * 3), i3, i11);
                            continue;
                            break;
                        case 100009:
                            View viewFindViewById = findViewById(100008);
                            childAt.layout(viewFindViewById.getLeft() - childAt.getMeasuredWidth(), viewFindViewById.getTop(), viewFindViewById.getLeft(), viewFindViewById.getBottom());
                            continue;
                            break;
                        case 100010:
                            childAt.layout(0, 0, this.f71688b / 4, this.f71689c + i2);
                            continue;
                            break;
                        case 100011:
                            int iMin = Math.min(this.f71688b / 4, this.f71689c);
                            int i12 = this.f71688b / 4;
                            int i13 = iMin / 2;
                            int i14 = this.f71689c;
                            childAt.layout((i12 - i13) / 2, (i14 - i13) / 2, (i12 + i13) / 2, (i14 + i13) / 2);
                            continue;
                            break;
                        default:
                            break;
                    }
                } else {
                    View viewFindViewById2 = findViewById(100008);
                    childAt.layout(0, i4 - childAt.getMeasuredHeight(), viewFindViewById2.getLeft() - this.f71687a, i4);
                    layoutParams2 = childAt.getLayoutParams();
                    left = viewFindViewById2.getLeft();
                    i6 = this.f71687a;
                }
                layoutParams2.width = left - i6;
            } else {
                int i15 = this.f71688b / 4;
                childAt.layout(i15, 0, i15 * 3, this.f71689c);
                childAt.setBackgroundColor(0);
                layoutParams = childAt.getLayoutParams();
                i5 = this.f71688b / 2;
            }
            layoutParams.width = i5;
            childAt.getLayoutParams().height = this.f71689c;
        }
    }
}
