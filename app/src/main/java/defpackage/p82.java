package defpackage;

import android.os.Bundle;
import defpackage.l32;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p82 {
    private final t82 a;
    private l32.b b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(u82 u82Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        Bundle a();
    }

    public p82(t82 t82Var) {
        v11.e(t82Var, "impl");
        this.a = t82Var;
    }

    public final Bundle a(String str) {
        v11.e(str, "key");
        return this.a.c(str);
    }

    public final b b(String str) {
        v11.e(str, "key");
        return this.a.d(str);
    }

    public final void c(String str, b bVar) {
        v11.e(str, "key");
        v11.e(bVar, "provider");
        this.a.j(str, bVar);
    }

    public final void d(Class cls) {
        v11.e(cls, "clazz");
        if (!this.a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        l32.b bVar = this.b;
        if (bVar == null) {
            bVar = new l32.b(this);
        }
        this.b = bVar;
        try {
            cls.getDeclaredConstructor(null);
            l32.b bVar2 = this.b;
            if (bVar2 != null) {
                String name = cls.getName();
                v11.d(name, "getName(...)");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
