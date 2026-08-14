package com.smartdigimkt.sdk.api;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1305c4.RunnableC17614a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1441y3.C19233c;

/* JADX INFO: loaded from: classes6.dex */
public class SDMInitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            Context context = getContext();
            if (context != null) {
                C19233c.m78233a().m78241a((Application) context);
                C19229g.m78213f().m78215a(context.getApplicationContext());
            }
        } catch (Throwable unused) {
        }
        try {
            C17619f c17619fM76584a = C17619f.m76584a();
            Context context2 = getContext();
            c17619fM76584a.getClass();
            C19202e.m78157a().m78163a(new RunnableC17614a(c17619fM76584a, context2), 0L, 7);
            return true;
        } catch (Throwable unused2) {
            return true;
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
