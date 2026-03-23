package defpackage;

import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cd0 {
    private static final String a;

    static {
        String i = e91.i("DiagnosticsWrkr");
        v11.d(i, "tagWithPrefix(\"DiagnosticsWrkr\")");
        a = i;
    }

    private static final String c(a43 a43Var, String str, Integer num, String str2) {
        return '\n' + a43Var.a + "\t " + a43Var.c + "\t " + num + "\t " + a43Var.b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(p33 p33Var, j43 j43Var, ol2 ol2Var, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t " + (Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id") + "\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a43 a43Var = (a43) it.next();
            ml2 b = ol2Var.b(g43.a(a43Var));
            sb.append(c(a43Var, j10.X(p33Var.b(a43Var.a), ",", null, null, 0, null, null, 62, null), b != null ? Integer.valueOf(b.c) : null, j10.X(j43Var.b(a43Var.a), ",", null, null, 0, null, null, 62, null)));
        }
        String sb2 = sb.toString();
        v11.d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
