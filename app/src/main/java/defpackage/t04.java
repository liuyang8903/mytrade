package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t04 extends e74 implements q84 {
    private static final t04 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = "";
    private k74 zzi = e74.q();
    private k74 zzj = e74.q();
    private k74 zzk = e74.q();
    private String zzl = "";
    private k74 zzn = e74.q();
    private k74 zzo = e74.q();
    private String zzp = "";

    static {
        t04 t04Var = new t04();
        zza = t04Var;
        e74.u(t04.class, t04Var);
    }

    private t04() {
    }

    public static s04 D() {
        return (s04) zza.v();
    }

    public static t04 F() {
        return zza;
    }

    static /* synthetic */ void M(t04 t04Var, int i, r04 r04Var) {
        r04Var.getClass();
        k74 k74Var = t04Var.zzj;
        if (!k74Var.c()) {
            t04Var.zzj = e74.r(k74Var);
        }
        t04Var.zzj.set(i, r04Var);
    }

    public final int A() {
        return this.zzj.size();
    }

    public final long B() {
        return this.zzf;
    }

    public final r04 C(int i) {
        return (r04) this.zzj.get(i);
    }

    public final String G() {
        return this.zzg;
    }

    public final String H() {
        return this.zzp;
    }

    public final List I() {
        return this.zzk;
    }

    public final List J() {
        return this.zzo;
    }

    public final List K() {
        return this.zzn;
    }

    public final List L() {
        return this.zzi;
    }

    public final boolean O() {
        return this.zzm;
    }

    public final boolean P() {
        return (this.zze & 2) != 0;
    }

    public final boolean Q() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", z04.class, "zzj", r04.class, "zzk", nz3.class, "zzl", "zzm", "zzn", s24.class, "zzo", p04.class, "zzp"});
        }
        if (i2 == 3) {
            return new t04();
        }
        g04 g04Var = null;
        if (i2 == 4) {
            return new s04(g04Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzn.size();
    }
}
