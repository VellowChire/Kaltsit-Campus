package com.google.common.p835io;

import com.google.common.base.Predicate;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
enum Files$FilePredicate implements Predicate<File> {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // com.google.common.p835io.Files$FilePredicate, com.google.common.base.Predicate
        public boolean apply(File file) {
            return file.isDirectory();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // com.google.common.p835io.Files$FilePredicate, com.google.common.base.Predicate
        public boolean apply(File file) {
            return file.isFile();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }
    };

    @Override // com.google.common.base.Predicate
    @CanIgnoreReturnValue
    public abstract /* synthetic */ boolean apply(File file);

    /* synthetic */ Files$FilePredicate(Files$1 files$1) {
        this();
    }
}
