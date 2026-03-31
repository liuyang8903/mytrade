package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qb3 {
    private static final kx2 a = new kx2();

    public static final w90 a(lb3 lb3Var) {
        o10 o10Var;
        k61.e(lb3Var, "<this>");
        synchronized (a) {
            o10Var = (o10) lb3Var.e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (o10Var == null) {
                o10Var = p10.a();
                lb3Var.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", o10Var);
            }
        }
        return o10Var;
    }
}
