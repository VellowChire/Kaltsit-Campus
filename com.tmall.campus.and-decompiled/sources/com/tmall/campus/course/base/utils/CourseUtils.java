package com.tmall.campus.course.base.utils;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CourseUtils {
    public static String getWeekWithNum(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("一");
        arrayList.add("二");
        arrayList.add("三");
        arrayList.add("四");
        arrayList.add("五");
        arrayList.add("六");
        arrayList.add("日");
        return (String) arrayList.get(i - 1);
    }

    public static String getWeeks(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return TextNode.PADDING_TEXT;
        }
        if (str.equals("1 3 5 7 9 11 13 15 17 19 21 23 25")) {
            return "第1-25周（单周）";
        }
        if (str.equals("2 4 6 8 10 12 14 16 18 20 22 24")) {
            return "第1-25周（双周）";
        }
        if (str.equals("1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25")) {
            return "第1-25周";
        }
        new ArrayList();
        List listAsList = Arrays.asList(str.split(TextNode.PADDING_TEXT));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < listAsList.size(); i++) {
            if (arrayList2.isEmpty()) {
                arrayList2.add((String) listAsList.get(i));
            } else {
                int i2 = Integer.parseInt((String) arrayList2.get(arrayList2.size() - 1));
                String str2 = (String) listAsList.get(i);
                if (i2 + 1 == Integer.parseInt(str2)) {
                    arrayList2.add(str2);
                } else {
                    if (!arrayList2.isEmpty()) {
                        if (arrayList2.size() > 1) {
                            arrayList.add("第" + ((String) arrayList2.get(0)) + "-" + ((String) arrayList2.get(arrayList2.size() - 1)) + "周");
                        } else {
                            arrayList.add("第" + ((String) arrayList2.get(0)) + "周");
                        }
                    }
                    arrayList2.clear();
                    arrayList2.add(str2);
                }
            }
        }
        if (arrayList2.size() > 1) {
            arrayList.add("第" + ((String) arrayList2.get(0)) + "-" + ((String) arrayList2.get(arrayList2.size() - 1)) + "周");
        } else if (arrayList2.size() == 1) {
            arrayList.add("第" + ((String) arrayList2.get(0)) + "周");
        }
        return String.join(" | ", arrayList);
    }
}
