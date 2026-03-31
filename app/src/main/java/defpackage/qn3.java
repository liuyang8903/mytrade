package defpackage;

import com.google.android.gms.common.api.Scope;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qn3 {
    public static final v5.g a;
    public static final v5.g b;
    public static final v5.a c;
    static final v5.a d;
    public static final Scope e;
    public static final Scope f;
    public static final v5 g;
    public static final v5 h;

    static {
        v5.g gVar = new v5.g();
        a = gVar;
        v5.g gVar2 = new v5.g();
        b = gVar2;
        xl3 xl3Var = new xl3();
        c = xl3Var;
        jm3 jm3Var = new jm3();
        d = jm3Var;
        e = new Scope("profile");
        f = new Scope("email");
        g = new v5("SignIn.API", xl3Var, gVar);
        h = new v5("SignIn.INTERNAL_API", jm3Var, gVar2);
    }
}
