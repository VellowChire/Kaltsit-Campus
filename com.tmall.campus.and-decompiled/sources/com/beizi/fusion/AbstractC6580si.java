package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.lance.ApkBean;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.si */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6580si {

    /* JADX INFO: renamed from: com.beizi.fusion.si$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6497pi f26369a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f26370b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC6397mi f26371c;

        public a(InterfaceC6497pi interfaceC6497pi, View view, InterfaceC6397mi interfaceC6397mi) {
            this.f26369a = interfaceC6497pi;
            this.f26370b = view;
            this.f26371c = interfaceC6397mi;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26369a.mo20592a(this.f26370b, this.f26371c)) {
                this.f26370b.setTag(C5985R.string.beizi_native_tag, new WeakReference(this.f26369a));
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.si$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6497pi f26372a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f26373b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f26374c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC6397mi f26375d;

        public b(InterfaceC6497pi interfaceC6497pi, View view, List list, InterfaceC6397mi interfaceC6397mi) {
            this.f26372a = interfaceC6497pi;
            this.f26373b = view;
            this.f26374c = list;
            this.f26375d = interfaceC6397mi;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26372a.mo20594a(this.f26373b, this.f26374c, this.f26375d)) {
                this.f26373b.setTag(C5985R.string.beizi_native_tag, new WeakReference(this.f26372a));
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.si$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26376a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f26377b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f26378c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f26379d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f26380e;

        public c(Context context, String str, String str2, String str3, String str4) {
            this.f26376a = context;
            this.f26377b = str;
            this.f26378c = str2;
            this.f26379d = str3;
            this.f26380e = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent(this.f26376a, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", this.f26377b);
                intent.putExtra("privacy_content_key", this.f26378c);
                intent.putExtra("permission_content_key", this.f26379d);
                intent.putExtra("intro_content_key", this.f26380e);
                intent.setFlags(268435456);
                this.f26376a.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24495a(InterfaceC6497pi interfaceC6497pi, View view, InterfaceC6397mi interfaceC6397mi) {
        if (!m24498a(interfaceC6497pi) || view == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new a(interfaceC6497pi, view, interfaceC6397mi));
    }

    /* JADX INFO: renamed from: a */
    public static void m24497a(InterfaceC6497pi interfaceC6497pi, View view, List list, InterfaceC6397mi interfaceC6397mi) {
        if (!m24498a(interfaceC6497pi) || view == null || list == null || list.isEmpty()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new b(interfaceC6497pi, view, list, interfaceC6397mi));
    }

    /* JADX INFO: renamed from: a */
    public static void m24496a(InterfaceC6497pi interfaceC6497pi, View view, String str, String str2, String str3, String str4, int i) {
        try {
            view.getContext();
            View rootView = view.getRootView();
            if (rootView != null) {
                rootView.getContext();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24498a(InterfaceC6497pi interfaceC6497pi) {
        return (interfaceC6497pi == null || interfaceC6497pi.mo20610f()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static FrameLayout m24494a(View view, InterfaceC6497pi interfaceC6497pi) {
        try {
            if (view.getTag(C5985R.drawable.beizi_button_close_background) != null && (view.getTag(C5985R.drawable.beizi_button_close_background) instanceof FrameLayout)) {
                AbstractC6181eq.m21115a((FrameLayout) view.getTag(C5985R.drawable.beizi_button_close_background));
                return (FrameLayout) view.getTag(C5985R.drawable.beizi_button_close_background);
            }
            view.getContext();
            AbstractC6181eq.m21115a(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(view.getContext(), interfaceC6497pi.mo20618n());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new FrameLayout.LayoutParams(-2, -2, 17));
            View viewM21114a = AbstractC6181eq.m21114a(view.getContext(), interfaceC6497pi.mo20576a());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new FrameLayout.LayoutParams(-2, -2, 17));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            int iM21113a = AbstractC6181eq.m21113a(view.getContext(), 20.0f);
            layoutParams2.setMargins(0, 0, iM21113a, iM21113a);
            linearLayout.setLayoutParams(layoutParams2);
            view.setTag(C5985R.drawable.beizi_button_close_background, frameLayout);
            return frameLayout;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static FrameLayout m24493a(Context context, Bitmap bitmap, InterfaceC6497pi interfaceC6497pi) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(0);
        imageView.setImageBitmap(bitmap);
        return m24494a(imageView, interfaceC6497pi);
    }

    /* JADX INFO: renamed from: a */
    public static View m24492a(Context context, InterfaceC6497pi interfaceC6497pi) {
        if (context != null && interfaceC6497pi != null) {
            try {
                ApkBean apkBeanMo20620p = interfaceC6497pi.mo20620p();
                if (apkBeanMo20620p == null) {
                    return null;
                }
                String apkName = apkBeanMo20620p.getApkName();
                String appDeveloper = apkBeanMo20620p.getAppDeveloper();
                String appVersion = apkBeanMo20620p.getAppVersion();
                String appPermissionsUrl = apkBeanMo20620p.getAppPermissionsUrl();
                String appPermissionsDesc = apkBeanMo20620p.getAppPermissionsDesc();
                if (!TextUtils.isEmpty(appPermissionsUrl)) {
                    appPermissionsDesc = appPermissionsUrl;
                }
                String appPrivacyUrl = apkBeanMo20620p.getAppPrivacyUrl();
                String appintro = apkBeanMo20620p.getAppintro();
                TextView textView = new TextView(context);
                textView.setText(Html.fromHtml("应用名称：" + apkName + " | 开发者：" + appDeveloper + " | 应用版本：" + appVersion + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
                textView.setTextSize(2, 6.0f);
                textView.setTextColor(Color.parseColor("#999999"));
                textView.setShadowLayer(1.0f, 1.0f, 1.0f, Color.parseColor("#333333"));
                textView.setPadding(10, 10, 10, 10);
                textView.setOnClickListener(new c(context, apkName, appPrivacyUrl, appPermissionsDesc, appintro));
                return textView;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
