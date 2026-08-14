package com.byazt.p442io;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.byazt.hel.C8116dt;
import com.byazt.p420hs.C8155a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p693ua.C10198vf;

/* JADX INFO: renamed from: com.byazt.io.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 829, 15})
public class C8389t implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public C10198vf f36935vf;

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "gromore_prime_rit_adn_perform";
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
        if (C8155a.getContext() != null) {
            this.f36935vf = new C10198vf(C8155a.getContext());
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, @Nullable String str, @Nullable String[] strArr2, String str2) {
        C10198vf c10198vf = this.f36935vf;
        if (c10198vf != null) {
            return c10198vf.m49823vf(str, strArr2);
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        C10198vf c10198vf = this.f36935vf;
        if (c10198vf == null) {
            return null;
        }
        c10198vf.m49824vf(contentValues);
        return uri;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        C10198vf c10198vf = this.f36935vf;
        if (c10198vf == null) {
            return 0;
        }
        c10198vf.m49822a(str, strArr);
        return 1;
    }
}
