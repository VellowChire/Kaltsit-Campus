package com.taobao.android.virtual_thread.stub;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.SOURCE)
public @interface Exchange {
    Class[] value();
}
