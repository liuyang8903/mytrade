package defpackage;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yg3 {
    public static final yg3 a = new yg3();

    private yg3() {
    }

    public static final void c(Context context) {
        String str;
        String str2;
        String str3;
        k61.e(context, "context");
        yg3 yg3Var = a;
        if (yg3Var.b(context).exists()) {
            ge1 e = ge1.e();
            str = zg3.a;
            e.a(str, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry entry : yg3Var.d(context).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        ge1 e2 = ge1.e();
                        str3 = zg3.a;
                        e2.k(str3, "Over-writing contents of " + file2);
                    }
                    String str4 = file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed";
                    ge1 e3 = ge1.e();
                    str2 = zg3.a;
                    e3.a(str2, str4);
                }
            }
        }
    }

    public final File a(Context context) {
        k61.e(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        k61.d(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }

    public final File b(Context context) {
        k61.e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        k61.d(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    public final Map d(Context context) {
        String[] strArr;
        k61.e(context, "context");
        File b = b(context);
        File a2 = a(context);
        strArr = zg3.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(jc2.a(lh1.e(strArr.length), 16));
        for (String str : strArr) {
            i12 a3 = f53.a(new File(b.getPath() + str), new File(a2.getPath() + str));
            linkedHashMap.put(a3.c(), a3.d());
        }
        return lh1.l(linkedHashMap, f53.a(b, a2));
    }
}
