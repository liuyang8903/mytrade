package defpackage;

import android.content.Context;
import java.io.File;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class eu2 {
    private static File a;

    public static boolean a(StringBuilder sb, String str) {
        if (str == null || sb == null) {
            return false;
        }
        if (sb.charAt(sb.length() - 1) != '/') {
            sb.append("/");
        }
        sb.append(str);
        File file = new File(sb.toString());
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            if (!file.delete()) {
                return false;
            }
        }
        if (file.mkdir()) {
            return true;
        }
        file.delete();
        return file.mkdir();
    }

    public static void b(File file) {
        if (!file.isDirectory()) {
            if (file.delete()) {
                return;
            }
            Journal.add("Storage", "Can't delete file %s", file.getName());
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                b(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        Journal.add("Storage", "Can't delete path %s", file.getName());
    }

    public static String c() {
        StringBuilder g = g();
        if (g == null) {
            return null;
        }
        g.append("/");
        g.append("analytics.dat");
        return g.toString();
    }

    public static StringBuilder d(String str, String str2) {
        StringBuilder g = g();
        if (!a(g, "bases") || !a(g, str) || !a(g, str2)) {
            return null;
        }
        g.append("/");
        return g;
    }

    public static String e() {
        StringBuilder g = g();
        if (!a(g, "calendar")) {
            return null;
        }
        g.append("/");
        g.append("alerts.dat");
        return g.toString();
    }

    public static StringBuilder f() {
        StringBuilder g = g();
        if (!a(g, "crash")) {
            return null;
        }
        g.append("/");
        return g;
    }

    public static StringBuilder g() {
        File file = a;
        if (file == null) {
            return null;
        }
        return new StringBuilder(file.toString());
    }

    public static StringBuilder h(String str) {
        return d(str, "history");
    }

    public static StringBuilder i() {
        StringBuilder g = g();
        if (!a(g, "logo")) {
            return null;
        }
        g.append("/");
        return g;
    }

    public static StringBuilder j() {
        StringBuilder g = g();
        if (!a(g, "logs")) {
            return null;
        }
        g.append("/");
        return g;
    }

    public static StringBuilder k(String str) {
        return d(str, "mail");
    }

    public static StringBuilder l(String str, long j) {
        StringBuilder d = d(str, "mail");
        if (d == null) {
            return null;
        }
        d.append(Long.toString(j));
        d.append(".dat");
        return d;
    }

    public static StringBuilder m(String str) {
        return d(str, "news");
    }

    public static StringBuilder n() {
        StringBuilder g = g();
        if (!a(g, "profile")) {
            return null;
        }
        g.append("/");
        return g;
    }

    public static StringBuilder o(Context context) {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        sb.append('/');
        File file = new File(sb.toString());
        if ((file.exists() || file.mkdir()) && file.isDirectory()) {
            return sb;
        }
        return null;
    }

    public static StringBuilder p(String str, long j) {
        StringBuilder d = d(str, "symbols");
        if (d == null || !a(d, Long.toString(j))) {
            return null;
        }
        d.append("/");
        return d;
    }

    public static StringBuilder q(String str, long j) {
        StringBuilder d = d(str, "trades");
        if (d == null || !a(d, Long.toString(j))) {
            return null;
        }
        d.append("/");
        return d;
    }

    public static boolean r(Context context) {
        File filesDir = context.getFilesDir();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null && externalFilesDir.exists() && externalFilesDir.canWrite()) {
            a = externalFilesDir;
        } else {
            a = filesDir;
        }
        if (a != null) {
            return true;
        }
        zs2.a("Unable to access any storage");
        return false;
    }
}
