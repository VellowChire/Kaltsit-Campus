package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.varbto.utils.api.UtilConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24224ch;

/* JADX INFO: renamed from: com.xiaomi.push.cb */
/* JADX INFO: loaded from: classes8.dex */
public class C24219cb extends C24221cd {
    public C24219cb(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    /* JADX INFO: renamed from: a */
    public static C24219cb m84284a(Context context, String str, int i) {
        AbstractC24090b.m83716b("delete  messages when db size is too bigger");
        String strM84296a = C24224ch.m84294a(context).m84296a(str);
        if (TextUtils.isEmpty(strM84296a)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("rowDataId in (select ");
        sb.append("rowDataId from " + strM84296a);
        sb.append(" order by createTimeStamp asc");
        sb.append(" limit ?)");
        return new C24219cb(str, sb.toString(), new String[]{String.valueOf(i)}, "a job build to delete history message");
    }

    /* JADX INFO: renamed from: a */
    public final void m84285a(long j) {
        String[] strArr = ((C24224ch.d) this).f76220a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        strArr[0] = String.valueOf(j);
    }

    @Override // com.xiaomi.push.C24224ch.a
    /* JADX INFO: renamed from: a */
    public void mo84286a(Context context, Object obj) {
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            long jM84306a = C24228cn.m84306a(m84300a());
            long j = C24216bz.f76187a;
            if (jM84306a <= j) {
                AbstractC24090b.m83716b("db size is suitable");
                return;
            }
            long j2 = (long) ((((jM84306a - j) * 1.2d) / j) * jLongValue);
            m84285a(j2);
            C24212bv.m84222a(context).m84229a("begin delete " + j2 + "noUpload messages , because db size is " + jM84306a + UtilConst.CRASH_CAT_B);
            super.mo84286a(context, obj);
        }
    }
}
