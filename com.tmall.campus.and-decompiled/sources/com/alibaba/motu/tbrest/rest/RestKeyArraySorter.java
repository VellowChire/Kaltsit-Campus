package com.alibaba.motu.tbrest.rest;

import com.alibaba.motu.tbrest.utils.StringUtils;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class RestKeyArraySorter {
    public static RestKeyArraySorter s_instance;
    public ResourcesASCComparator mASCComparator;
    public ResourcesDESCComparator mDESCComparator;

    public RestKeyArraySorter() {
        this.mDESCComparator = new ResourcesDESCComparator();
        this.mASCComparator = new ResourcesASCComparator();
    }

    public static synchronized RestKeyArraySorter getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new RestKeyArraySorter();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public String[] sortResourcesList(String[] strArr, boolean z) {
        Comparator comparator;
        if (z) {
            comparator = this.mASCComparator;
        } else {
            comparator = this.mDESCComparator;
        }
        if (comparator == null || strArr == null || strArr.length <= 0) {
            return null;
        }
        Arrays.sort(strArr, comparator);
        return strArr;
    }

    public class ResourcesDESCComparator implements Comparator<String> {
        public ResourcesDESCComparator() {
        }

        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
                return 0;
            }
            return str.compareTo(str2) * (-1);
        }
    }

    public class ResourcesASCComparator implements Comparator<String> {
        public ResourcesASCComparator() {
        }

        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
                return 0;
            }
            return str.compareTo(str2);
        }
    }
}
