package com.taobao.slide.compare;

import com.taobao.slide.util.CommonUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class HashCompare extends DefCompare {

    /* JADX INFO: renamed from: p */
    public static Pattern f71302p = Pattern.compile("\\d+");

    @Override // com.taobao.slide.compare.ICompare
    public boolean equals(String str, String str2) {
        Matcher matcher = f71302p.matcher(str2);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(matcher.group())));
        }
        if (arrayList.size() != 3) {
            throw new IllegalArgumentException("did_hash exp format is illegal");
        }
        long jHash = CommonUtil.hash(str) % ((long) ((Integer) arrayList.get(0)).intValue());
        return jHash >= ((long) ((Integer) arrayList.get(1)).intValue()) && jHash <= ((long) ((Integer) arrayList.get(2)).intValue());
    }
}
