package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class om0 {
    public static void a(Throwable th, Throwable th2) {
        k61.e(th, "<this>");
        k61.e(th2, "exception");
        if (th != th2) {
            n22.a.a(th, th2);
        }
    }

    public static String b(Throwable th) {
        k61.e(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        k61.d(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}
