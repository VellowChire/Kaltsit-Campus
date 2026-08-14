package com.xiaomi.push;

import android.content.Context;
import android.database.Cursor;
import com.xiaomi.push.C24224ch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.cc */
/* JADX INFO: loaded from: classes8.dex */
public class C24220cc extends C24224ch.b<Long> {

    /* JADX INFO: renamed from: a */
    public long f76195a;

    /* JADX INFO: renamed from: a */
    public String f76196a;

    public C24220cc(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i);
        this.f76195a = 0L;
        this.f76196a = str6;
    }

    /* JADX INFO: renamed from: a */
    public static C24220cc m84287a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new C24220cc(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xiaomi.push.C24224ch.b
    /* JADX INFO: renamed from: a */
    public Long mo84288a(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.xiaomi.push.C24224ch.a
    /* JADX INFO: renamed from: a */
    public Object mo84289a() {
        return Long.valueOf(this.f76195a);
    }

    @Override // com.xiaomi.push.C24224ch.b
    /* JADX INFO: renamed from: a */
    public void mo84290a(Context context, List<Long> list) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        this.f76195a = list.get(0).longValue();
    }
}
