package defpackage;

import android.os.Bundle;
import defpackage.cd2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fj2 {
    private final jj2 a;
    private cd2.b b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(kj2 kj2Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        Bundle a();
    }

    public fj2(jj2 jj2Var) {
        k61.e(jj2Var, "impl");
        this.a = jj2Var;
    }

    public final Bundle a(String str) {
        k61.e(str, "key");
        return this.a.c(str);
    }

    public final b b(String str) {
        k61.e(str, "key");
        return this.a.d(str);
    }

    public final void c(String str, b bVar) {
        k61.e(str, "key");
        k61.e(bVar, "provider");
        this.a.j(str, bVar);
    }

    public final void d(Class cls) {
        k61.e(cls, "clazz");
        if (!this.a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        cd2.b bVar = this.b;
        if (bVar == null) {
            bVar = new cd2.b(this);
        }
        this.b = bVar;
        try {
            cls.getDeclaredConstructor(null);
            cd2.b bVar2 = this.b;
            if (bVar2 != null) {
                String name = cls.getName();
                k61.d(name, "getName(...)");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
