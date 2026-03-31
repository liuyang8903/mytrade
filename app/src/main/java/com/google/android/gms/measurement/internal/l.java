package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r0 == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[Catch: SQLiteException -> 0x00a4, TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[Catch: SQLiteException -> 0x00a4, LOOP:1: B:28:0x00a9->B:34:0x00bb, LOOP_START, PHI: r0
      0x00a9: PHI (r0v11 int) = (r0v10 int), (r0v12 int) binds: [B:27:0x00a7, B:34:0x00bb] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: SQLiteException -> 0x00a4, TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void a(com.google.android.gms.measurement.internal.j3 r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l.a(com.google.android.gms.measurement.internal.j3, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    static void b(j3 j3Var, SQLiteDatabase sQLiteDatabase) {
        if (j3Var == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            j3Var.w().a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            j3Var.w().a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            j3Var.w().a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        j3Var.w().a("Failed to turn on database write permission for owner");
    }
}
