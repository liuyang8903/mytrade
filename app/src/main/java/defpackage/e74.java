package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class e74 extends k54 {
    private static final Map zza = new ConcurrentHashMap();
    protected k94 zzc = k94.c();
    protected int zzd = -1;

    protected static i74 n() {
        return f74.f();
    }

    protected static j74 o() {
        return e84.d();
    }

    protected static j74 p(j74 j74Var) {
        int size = j74Var.size();
        return j74Var.l(size == 0 ? 10 : size + size);
    }

    protected static k74 q() {
        return y84.d();
    }

    protected static k74 r(k74 k74Var) {
        int size = k74Var.size();
        return k74Var.l(size == 0 ? 10 : size + size);
    }

    static Object s(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object t(p84 p84Var, String str, Object[] objArr) {
        return new z84(p84Var, str, objArr);
    }

    protected static void u(Class cls, e74 e74Var) {
        zza.put(cls, e74Var);
    }

    static e74 x(Class cls) {
        Map map = zza;
        e74 e74Var = (e74) map.get(cls);
        if (e74Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                e74Var = (e74) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (e74Var != null) {
            return e74Var;
        }
        e74 e74Var2 = (e74) ((e74) t94.j(cls)).y(6, null, null);
        if (e74Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, e74Var2);
        return e74Var2;
    }

    @Override // defpackage.q84
    public final /* synthetic */ p84 a() {
        return (e74) y(6, null, null);
    }

    @Override // defpackage.p84
    public final /* synthetic */ o84 d() {
        return (c74) y(5, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return x84.a().b(getClass()).i(this, (e74) obj);
        }
        return false;
    }

    @Override // defpackage.p84
    public final void f(m64 m64Var) {
        x84.a().b(getClass()).b(this, n64.K(m64Var));
    }

    @Override // defpackage.p84
    public final /* synthetic */ o84 g() {
        c74 c74Var = (c74) y(5, null, null);
        c74Var.p(this);
        return c74Var;
    }

    @Override // defpackage.p84
    public final int h() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int e = x84.a().b(getClass()).e(this);
        this.zzd = e;
        return e;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int d = x84.a().b(getClass()).d(this);
        this.zzb = d;
        return d;
    }

    @Override // defpackage.k54
    final int i() {
        return this.zzd;
    }

    @Override // defpackage.k54
    final void k(int i) {
        this.zzd = i;
    }

    public final String toString() {
        return r84.a(this, super.toString());
    }

    protected final c74 v() {
        return (c74) y(5, null, null);
    }

    public final c74 w() {
        c74 c74Var = (c74) y(5, null, null);
        c74Var.p(this);
        return c74Var;
    }

    protected abstract Object y(int i, Object obj, Object obj2);
}
