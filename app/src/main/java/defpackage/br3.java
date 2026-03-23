package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class br3 extends hp3 {
    private static final Map zza = new ConcurrentHashMap();
    protected ht3 zzc = ht3.c();
    protected int zzd = -1;

    protected static fr3 n() {
        return cr3.h();
    }

    protected static gr3 o() {
        return bs3.f();
    }

    protected static gr3 p(gr3 gr3Var) {
        int size = gr3Var.size();
        return gr3Var.j(size == 0 ? 10 : size + size);
    }

    protected static hr3 q() {
        return vs3.f();
    }

    protected static hr3 r(hr3 hr3Var) {
        int size = hr3Var.size();
        return hr3Var.j(size == 0 ? 10 : size + size);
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

    protected static Object t(ms3 ms3Var, String str, Object[] objArr) {
        return new ws3(ms3Var, str, objArr);
    }

    protected static void u(Class cls, br3 br3Var) {
        zza.put(cls, br3Var);
    }

    static br3 x(Class cls) {
        Map map = zza;
        br3 br3Var = (br3) map.get(cls);
        if (br3Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                br3Var = (br3) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (br3Var != null) {
            return br3Var;
        }
        br3 br3Var2 = (br3) ((br3) qt3.j(cls)).y(6, null, null);
        if (br3Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, br3Var2);
        return br3Var2;
    }

    @Override // defpackage.ns3
    public final /* synthetic */ ms3 b() {
        return (br3) y(6, null, null);
    }

    @Override // defpackage.ms3
    public final /* synthetic */ ls3 d() {
        return (zq3) y(5, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return us3.a().b(getClass()).i(this, (br3) obj);
        }
        return false;
    }

    @Override // defpackage.ms3
    public final void f(jq3 jq3Var) {
        us3.a().b(getClass()).b(this, kq3.K(jq3Var));
    }

    @Override // defpackage.ms3
    public final /* synthetic */ ls3 g() {
        zq3 zq3Var = (zq3) y(5, null, null);
        zq3Var.o(this);
        return zq3Var;
    }

    @Override // defpackage.ms3
    public final int h() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int e = us3.a().b(getClass()).e(this);
        this.zzd = e;
        return e;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int d = us3.a().b(getClass()).d(this);
        this.zzb = d;
        return d;
    }

    @Override // defpackage.hp3
    final int j() {
        return this.zzd;
    }

    @Override // defpackage.hp3
    final void l(int i) {
        this.zzd = i;
    }

    public final String toString() {
        return os3.a(this, super.toString());
    }

    protected final zq3 v() {
        return (zq3) y(5, null, null);
    }

    public final zq3 w() {
        zq3 zq3Var = (zq3) y(5, null, null);
        zq3Var.o(this);
        return zq3Var;
    }

    protected abstract Object y(int i, Object obj, Object obj2);
}
