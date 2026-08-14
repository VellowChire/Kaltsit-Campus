package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface FileError {

    @NotNull
    public static final String ALREADY_EXIST = "ALREADY_EXIST";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DIGEST_COMPUTER_ERROR = "DIGEST_COMPUTER_ERROR";

    @NotNull
    public static final String DIR_NOT_EMPTY = "DIR_NOT_EMPTY";

    @NotNull
    public static final String DIR_NOT_EXIST = "DIR_NOT_EXIST";

    @NotNull
    public static final String FILE_NOT_EXIST = "FILE_NOT_EXIST";

    @NotNull
    public static final String ILLEGAL_PATH = "ILLEGAL_PATH";

    @NotNull
    public static final String NOT_DIR = "NOT_DIR";

    @NotNull
    public static final String NOT_FILE = "NOT_FILE";

    @NotNull
    public static final String NOT_ZIP_FILE = "NOT_ZIP_FILE";

    @NotNull
    public static final String OUT_OF_SPACE = "OUT_OF_SPACE";

    @NotNull
    public static final String SINGLE_FILE_OUT_OF_SPACE = "SINGLE_FILE_OUT_OF_SPACE";

    /* JADX INFO: compiled from: File.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ALREADY_EXIST = "ALREADY_EXIST";

        @NotNull
        public static final String DIGEST_COMPUTER_ERROR = "DIGEST_COMPUTER_ERROR";

        @NotNull
        public static final String DIR_NOT_EMPTY = "DIR_NOT_EMPTY";

        @NotNull
        public static final String DIR_NOT_EXIST = "DIR_NOT_EXIST";

        @NotNull
        public static final String FILE_NOT_EXIST = "FILE_NOT_EXIST";

        @NotNull
        public static final String ILLEGAL_PATH = "ILLEGAL_PATH";

        @NotNull
        public static final String NOT_DIR = "NOT_DIR";

        @NotNull
        public static final String NOT_FILE = "NOT_FILE";

        @NotNull
        public static final String NOT_ZIP_FILE = "NOT_ZIP_FILE";

        @NotNull
        public static final String OUT_OF_SPACE = "OUT_OF_SPACE";

        @NotNull
        public static final String SINGLE_FILE_OUT_OF_SPACE = "SINGLE_FILE_OUT_OF_SPACE";

        private Companion() {
        }
    }
}
