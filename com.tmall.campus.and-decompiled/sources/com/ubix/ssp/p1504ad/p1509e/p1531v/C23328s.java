package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.s */
/* JADX INFO: loaded from: classes7.dex */
public class C23328s {

    /* JADX INFO: renamed from: a */
    Calendar f73001a = null;

    /* JADX INFO: renamed from: b */
    int f73002b = 7;

    /* JADX INFO: renamed from: c */
    int f73003c = 10;

    /* JADX INFO: renamed from: a */
    private int m80207a(String str) {
        Date dateM80209a;
        for (int i = 0; i < this.f73002b; i++) {
            if (this.f73001a == null) {
                Calendar calendar = Calendar.getInstance();
                this.f73001a = calendar;
                dateM80209a = calendar.getTime();
            } else {
                dateM80209a = m80209a();
            }
            String strReplace = new String(Base64.decode("Y29tLnRhb2Jhby50YW9iYW9fe2RhdGV9LmRhdGEue251bX0=", 10)).replace("{date}", m80208a(dateM80209a));
            int i2 = 1;
            while (i2 < this.f73003c) {
                StringBuilder sb = new StringBuilder();
                int i3 = i2 + 1;
                sb.append(i2);
                sb.append("");
                File file = new File(str + "/" + strReplace.replace("{num}", sb.toString()));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("tblog=");
                sb2.append(file.getAbsolutePath());
                C23329t.m80222e(sb2.toString());
                if (file.exists()) {
                    return 0;
                }
                i2 = i3;
            }
        }
        return 4;
    }

    /* JADX INFO: renamed from: a */
    private String m80208a(Date date) {
        return new SimpleDateFormat("yyyyMMdd").format(date);
    }

    /* JADX INFO: renamed from: a */
    private Date m80209a() {
        this.f73001a.add(5, -1);
        return this.f73001a.getTime();
    }

    /* JADX INFO: renamed from: a */
    public int m80210a(Context context) {
        File parentFile;
        File fileM80106d = C23319j.m80106d(context);
        if (fileM80106d == null || (parentFile = fileM80106d.getParentFile()) == null) {
            return 5;
        }
        File parentFile2 = parentFile.getParentFile();
        if (parentFile2 == null || !parentFile2.exists()) {
            return 1;
        }
        String absolutePath = parentFile2.getAbsolutePath();
        if (!new File(absolutePath + "/" + new String(Base64.decode("Y29tLnRhb2Jhby50YW9iYW8=", 10))).exists()) {
            return 2;
        }
        File file = new File(absolutePath + new String(Base64.decode("L2NvbS50YW9iYW8udGFvYmFvL2ZpbGVzL3RkYXRhX3Y5Lw==", 10)));
        if (file.exists()) {
            return m80207a(file.getAbsolutePath());
        }
        return 3;
    }
}
