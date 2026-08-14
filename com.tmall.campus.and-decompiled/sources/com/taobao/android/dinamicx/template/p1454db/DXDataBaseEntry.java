package com.taobao.android.dinamicx.template.p1454db;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public abstract class DXDataBaseEntry {
    public static final String[] ID_PROJECTION = {"_id"};

    /* JADX INFO: renamed from: id */
    @Column("_id")
    public long f71231id = 0;

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Column {
        String defaultValue() default "";

        boolean indexed() default false;

        boolean notNull() default false;

        boolean primaryKey() default false;

        String value();
    }

    public interface Columns {

        /* JADX INFO: renamed from: ID */
        public static final String f71232ID = "_id";
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Table {
        String value();
    }

    public void clear() {
        this.f71231id = 0L;
    }
}
