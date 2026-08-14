package com.didi.drouter.router;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.InterceptorHandler;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class Request extends DataExtras<Request> {
    public static final AtomicInteger counter = new AtomicInteger(0);
    public Context context;
    public long holdTimeout;
    public IRouterInterceptor.IInterceptor interceptor;
    public ActivityResultLauncher<Intent> launcher;
    public Lifecycle lifecycle;
    public int routerType;
    public Uri uri;
    public boolean canRedirect = true;
    public String serialNumber = String.valueOf(counter.getAndIncrement());

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtra(String key, int value) {
        return super.putExtra(key, value);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtra(String key, Parcelable value) {
        return super.putExtra(key, value);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtra(String key, Serializable value) {
        return super.putExtra(key, value);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtra(String key, String value) {
        return super.putExtra(key, value);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtra(String key, boolean value) {
        return super.putExtra(key, value);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.didi.drouter.router.Request, java.lang.Object] */
    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Request putExtras(Bundle bundle) {
        return super.putExtras(bundle);
    }

    @Override // com.didi.drouter.router.DataExtras
    @NonNull
    public /* bridge */ /* synthetic */ Bundle getExtra() {
        return super.getExtra();
    }

    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ int getInt(String key) {
        return super.getInt(key);
    }

    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ int[] getIntArray(String key) {
        return super.getIntArray(key);
    }

    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Parcelable getParcelable(String key) {
        return super.getParcelable(key);
    }

    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ Serializable getSerializable(String key) {
        return super.getSerializable(key);
    }

    @Override // com.didi.drouter.router.DataExtras
    public /* bridge */ /* synthetic */ String getString(String key) {
        return super.getString(key);
    }

    public Request(@NonNull Uri uri) {
        this.uri = uri;
        putExtra("router_request_build_uri", uri.toString());
    }

    public static Request build(String uri) {
        return new Request(uri == null ? Uri.EMPTY : Uri.parse(uri));
    }

    public void start() {
        start(null, null);
    }

    public void start(Context context) {
        start(context, null);
    }

    public void start(Context context, RouterCallback callback) {
        if (context == null) {
            context = DRouter.getContext();
        }
        this.context = context;
        RouterLoader.build(this, callback).start();
    }

    public Context getContext() {
        return this.context;
    }

    @NonNull
    public Uri getUri() {
        return this.uri;
    }

    public String getNumber() {
        return this.serialNumber;
    }

    public Request setRedirect(String uri) {
        if (this.canRedirect) {
            this.uri = uri == null ? Uri.EMPTY : Uri.parse(uri);
        }
        return this;
    }

    @NonNull
    public IRouterInterceptor.IInterceptor getInterceptor() {
        IRouterInterceptor.IInterceptor iInterceptor = this.interceptor;
        return iInterceptor == null ? new InterceptorHandler.Default() : iInterceptor;
    }
}
