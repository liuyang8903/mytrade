package defpackage;

import com.google.android.gms.common.api.Scope;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class m73 {
    public static final u5.g a;
    public static final u5.g b;
    public static final u5.a c;
    static final u5.a d;
    public static final Scope e;
    public static final Scope f;
    public static final u5 g;
    public static final u5 h;

    static {
        u5.g gVar = new u5.g();
        a = gVar;
        u5.g gVar2 = new u5.g();
        b = gVar2;
        t53 t53Var = new t53();
        c = t53Var;
        f63 f63Var = new f63();
        d = f63Var;
        e = new Scope("profile");
        f = new Scope("email");
        g = new u5("SignIn.API", t53Var, gVar);
        h = new u5("SignIn.INTERNAL_API", f63Var, gVar2);
    }
}
