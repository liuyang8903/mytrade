package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j24 extends e74 implements q84 {
    private static final j24 zza;
    private int zze;
    private int zzf;
    private j74 zzg = e74.o();

    static {
        j24 j24Var = new j24();
        zza = j24Var;
        e74.u(j24.class, j24Var);
    }

    private j24() {
    }

    public static i24 C() {
        return (i24) zza.v();
    }

    static /* synthetic */ void F(j24 j24Var, int i) {
        j24Var.zze |= 1;
        j24Var.zzf = i;
    }

    static /* synthetic */ void G(j24 j24Var, Iterable iterable) {
        j74 j74Var = j24Var.zzg;
        if (!j74Var.c()) {
            j24Var.zzg = e74.p(j74Var);
        }
        k54.j(iterable, j24Var.zzg);
    }

    public final int A() {
        return this.zzf;
    }

    public final long B(int i) {
        return this.zzg.j(i);
    }

    public final List E() {
        return this.zzg;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new j24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new i24(a14Var);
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
