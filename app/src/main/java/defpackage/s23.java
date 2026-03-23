package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class s23 {
    public static final s23 a = new s23();

    private s23() {
    }

    private final File c(Context context) {
        return new File(v5.a.a(context), "androidx.work.workdb");
    }

    public static final void d(Context context) {
        String str;
        String str2;
        String str3;
        v11.e(context, "context");
        s23 s23Var = a;
        File b = s23Var.b(context);
        if (Build.VERSION.SDK_INT < 23 || !b.exists()) {
            return;
        }
        e91 e = e91.e();
        str = t23.a;
        e.a(str, "Migrating WorkDatabase to the no-backup directory");
        for (Map.Entry entry : s23Var.e(context).entrySet()) {
            File file = (File) entry.getKey();
            File file2 = (File) entry.getValue();
            if (file.exists()) {
                if (file2.exists()) {
                    e91 e2 = e91.e();
                    str3 = t23.a;
                    e2.k(str3, "Over-writing contents of " + file2);
                }
                String str4 = file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed";
                e91 e3 = e91.e();
                str2 = t23.a;
                e3.a(str2, str4);
            }
        }
    }

    public final File a(Context context) {
        v11.e(context, "context");
        return Build.VERSION.SDK_INT < 23 ? b(context) : c(context);
    }

    public final File b(Context context) {
        v11.e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        v11.d(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final Map e(Context context) {
        String[] strArr;
        v11.e(context, "context");
        if (Build.VERSION.SDK_INT < 23) {
            return dc1.h();
        }
        File b = b(context);
        File a2 = a(context);
        strArr = t23.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z22.a(dc1.e(strArr.length), 16));
        for (String str : strArr) {
            it1 a3 = ms2.a(new File(b.getPath() + str), new File(a2.getPath() + str));
            linkedHashMap.put(a3.c(), a3.d());
        }
        return dc1.k(linkedHashMap, ms2.a(b, a2));
    }
}
