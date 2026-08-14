package com.byazt.oap;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p801yy.C11026vf;
import com.bytedance.sdk.openadsdk.ITTProvider;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 945, 946})
public class TTMultiProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (m43799vf(uri) != null) {
            return m43799vf(uri).query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return m43799vf(uri) != null ? m43799vf(uri).getType(uri) : "";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (m43799vf(uri) != null) {
            return m43799vf(uri).insert(uri, contentValues);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (m43799vf(uri) != null) {
            return m43799vf(uri).delete(uri, str, strArr);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (m43799vf(uri) != null) {
            return m43799vf(uri).update(uri, contentValues, str, strArr);
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    private ITTProvider m43799vf(Uri uri) {
        if (TTAdSdk.getAdManager() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proto2_ittprovider", true);
        bundle.putInt("layerType", m43798a(uri));
        return new C11026vf(TTAdSdk.getAdManager().getExtra(Function.class, bundle));
    }

    /* JADX INFO: renamed from: a */
    private int m43798a(Uri uri) {
        try {
            return Integer.parseInt(uri.getQueryParameter("layerType"));
        } catch (Exception unused) {
            return 0;
        }
    }
}
