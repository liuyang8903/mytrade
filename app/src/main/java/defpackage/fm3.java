package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fm3 extends br3 implements ns3 {
    private static final fm3 zza;
    private int zze;
    private int zzf;
    private gr3 zzg = br3.o();

    static {
        fm3 fm3Var = new fm3();
        zza = fm3Var;
        br3.u(fm3.class, fm3Var);
    }

    private fm3() {
    }

    public static em3 C() {
        return (em3) zza.v();
    }

    static /* synthetic */ void F(fm3 fm3Var, int i) {
        fm3Var.zze |= 1;
        fm3Var.zzf = i;
    }

    static /* synthetic */ void G(fm3 fm3Var, Iterable iterable) {
        gr3 gr3Var = fm3Var.zzg;
        if (!gr3Var.c()) {
            fm3Var.zzg = br3.p(gr3Var);
        }
        hp3.k(iterable, fm3Var.zzg);
    }

    public final int A() {
        return this.zzf;
    }

    public final long B(int i) {
        return this.zzg.a(i);
    }

    public final List E() {
        return this.zzg;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new fm3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new em3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzg.size();
    }
}
