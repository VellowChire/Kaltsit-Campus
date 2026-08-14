package com.meishu.sdk.core.bquery;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.meishu.sdk.core.bquery.AbstractC15946e;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16073d0;
import com.meishu.sdk.core.utils.VideoLoadManager;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.e */
/* JADX INFO: compiled from: AbstractBQuery.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15946e<T extends AbstractC15946e<T>> {

    /* JADX INFO: renamed from: a */
    public Activity f59807a;

    /* JADX INFO: renamed from: b */
    public Constructor<T> f59808b;

    /* JADX INFO: renamed from: c */
    public View f59809c;

    /* JADX INFO: renamed from: d */
    public View f59810d;

    public AbstractC15946e(Activity activity) {
        this.f59807a = activity;
    }

    /* JADX INFO: renamed from: a */
    public T m71666a(int i) {
        View viewFindViewById;
        View view = this.f59809c;
        if (view != null) {
            viewFindViewById = view.findViewById(i);
        } else {
            Activity activity = this.f59807a;
            viewFindViewById = activity != null ? activity.findViewById(i) : null;
        }
        if (this.f59808b == null) {
            try {
                this.f59808b = (Constructor<T>) getClass().getConstructor(View.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            return this.f59808b.newInstance(viewFindViewById);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public T m71670b(int i) {
        View viewFindViewById;
        View view = this.f59809c;
        if (view != null) {
            viewFindViewById = view.findViewById(i);
        } else {
            Activity activity = this.f59807a;
            viewFindViewById = activity != null ? activity.findViewById(i) : null;
        }
        this.f59810d = viewFindViewById;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public T m71671c(int i) {
        View view = this.f59810d;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (i == 0) {
                imageView.setImageBitmap(null);
            } else {
                imageView.setImageResource(i);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public T m71672d(int i) {
        View view = this.f59810d;
        if (view != null && view.getVisibility() != i) {
            this.f59810d.setVisibility(i);
        }
        return this;
    }

    public AbstractC15946e(View view) {
        this.f59809c = view;
        this.f59810d = view;
    }

    public AbstractC15946e(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public T m71667a(CharSequence charSequence) {
        View view = this.f59810d;
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public T m71668a(String str, boolean z) {
        View view = this.f59810d;
        if (view instanceof ImageView) {
            try {
                ImageView imageView = (ImageView) view;
                OkHttpClient okHttpClient = C16063a0.f60102a;
                if (imageView != null && str != null) {
                    imageView.setTag(str);
                    C15953a.m71680a(str, new C16073d0(new SoftReference(imageView), str, z), false);
                }
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m71669a(String str, int i, boolean z, InterfaceC15949h<File> interfaceC15949h) {
        VideoLoadManager videoLoadManager;
        synchronized (VideoLoadManager.class) {
            try {
                if (VideoLoadManager.f60088b == null) {
                    VideoLoadManager.f60088b = new VideoLoadManager();
                }
                videoLoadManager = VideoLoadManager.f60088b;
            } catch (Throwable th) {
                throw th;
            }
        }
        videoLoadManager.m71808a(str, i, z, interfaceC15949h, false);
    }
}
