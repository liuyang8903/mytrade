package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yx2 {
    private static final il2 a = new il2();

    public static final l80 a(tx2 tx2Var) {
        t00 t00Var;
        v11.e(tx2Var, "<this>");
        synchronized (a) {
            t00Var = (t00) tx2Var.k("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (t00Var == null) {
                t00Var = u00.a();
                tx2Var.h("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", t00Var);
            }
        }
        return t00Var;
    }
}
