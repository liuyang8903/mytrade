package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nt2 {
    private static final sw2 a = new sw2("NONE");
    private static final sw2 b = new sw2("PENDING");

    public static final mo1 a(Object obj) {
        if (obj == null) {
            obj = nw1.a;
        }
        return new mt2(obj);
    }

    public static final nr0 d(lt2 lt2Var, f90 f90Var, int i, th thVar) {
        return (((i < 0 || i >= 2) && i != -2) || thVar != th.n) ? wp2.e(lt2Var, f90Var, i, thVar) : lt2Var;
    }
}
