package com.taobao.android.dinamic.tempate.p1453db;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Entry {
    public static final String[] ID_PROJECTION = {"_id"};

    /* JADX INFO: renamed from: id */
    @Column("_id")
    public long f71219id = 0;

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Column {
        String defaultValue() default "";

        boolean fullText() default false;

        boolean indexed() default false;

        String value();
    }

    public interface Columns {

        /* JADX INFO: renamed from: ID */
        public static final String f71220ID = "_id";
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Table {
        String value();
    }

    public void clear() {
        this.f71219id = 0L;
    }
}
