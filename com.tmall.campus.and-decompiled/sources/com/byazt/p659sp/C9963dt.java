package com.byazt.p659sp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.UUID;

/* JADX INFO: renamed from: com.byazt.sp.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 71})
public final class C9963dt {

    /* JADX INFO: renamed from: vf */
    public static AbstractC9959a<String> f44848vf = new AbstractC9959a<String>() { // from class: com.byazt.sp.dt.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public String mo48095vf(Object... objArr) {
            SharedPreferences sharedPreferences = (SharedPreferences) objArr[0];
            String string = sharedPreferences.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("cdid", string2).apply();
            return string2;
        }
    };

    /* JADX INFO: renamed from: vf */
    public static String m48106vf(SharedPreferences sharedPreferences) {
        return f44848vf.m48094a(sharedPreferences);
    }
}
